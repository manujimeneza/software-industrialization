import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.FileWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * Generador de código MDE.
 *
 * Lee un archivo XMI exportado por PlantUML (domain.xmi), itera las clases UML
 * y aplica la plantilla Velocity (Entity.java.vm) para generar una clase Java
 * por cada entidad del dominio.
 *
 * Uso:
 *   java CodeGenerator <xmi-file> <template-file> <output-dir> <package-name>
 *
 * Ejemplo:
 *   java CodeGenerator model/domain.xmi codegen/templates/Entity.java.vm \
 *        src/main/java/com/demo/taskmanager/model com.demo.taskmanager.model
 */
public class CodeGenerator {

    public static void main(String[] args) throws Exception {
        if (args.length != 4) {
            System.err.println("Uso: CodeGenerator <xmi-file> <template-file> <output-dir> <package-name>");
            System.exit(1);
        }

        String xmiPath      = args[0];
        String templatePath = args[1];
        String outputDir    = args[2];
        String packageName  = args[3];

        System.out.println("[CodeGenerator] Leyendo XMI: " + xmiPath);
        System.out.println("[CodeGenerator] Plantilla:   " + templatePath);
        System.out.println("[CodeGenerator] Salida:      " + outputDir);
        System.out.println("[CodeGenerator] Paquete:     " + packageName);

        // --- 1. Parsear el XMI con DOM ---
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(false);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new File(xmiPath));
        doc.getDocumentElement().normalize();

        // --- 2. Inicializar Velocity ---
        VelocityEngine velocity = new VelocityEngine();
        Properties props = new Properties();
        props.setProperty("resource.loaders", "file");
        props.setProperty("resource.loader.file.class",
                "org.apache.velocity.runtime.resource.loader.FileResourceLoader");
        props.setProperty("resource.loader.file.path", new File(templatePath).getParent());
        velocity.init(props);
        Template template = velocity.getTemplate(new File(templatePath).getName(), "UTF-8");

        // --- 3. Crear directorio de salida ---
        File outDir = new File(outputDir);
        outDir.mkdirs();

        // --- 4. Iterar clases UML y generar una clase Java por cada una ---
        NodeList classes = doc.getElementsByTagName("UML:Class");
        int generated = 0;

        for (int i = 0; i < classes.getLength(); i++) {
            Element cls = (Element) classes.item(i);
            String className = cls.getAttribute("name");
            if (className == null || className.isBlank()) continue;

            List<FieldInfo> fields = extractFields(cls, doc);

            // Preparar contexto Velocity
            VelocityContext context = new VelocityContext();
            context.put("packageName", packageName);
            context.put("className",   className);
            context.put("fields",      fields);

            // Renderizar plantilla
            StringWriter writer = new StringWriter();
            template.merge(context, writer);

            // Escribir archivo .java
            File outFile = new File(outDir, className + ".java");
            try (FileWriter fw = new FileWriter(outFile)) {
                fw.write(writer.toString());
            }

            System.out.println("[CodeGenerator] Generado: " + outFile.getPath());
            generated++;
        }

        if (generated == 0) {
            System.err.println("[CodeGenerator] ADVERTENCIA: No se encontraron clases UML en el XMI.");
        } else {
            System.out.println("[CodeGenerator] Completado. " + generated + " clase(s) generada(s).");
        }
    }

    /**
     * Extrae los atributos de una clase UML del XMI y los convierte en FieldInfo.
     * Resuelve las referencias a tipos de datos (DataType/Enumeration) por nombre.
     */
    private static List<FieldInfo> extractFields(Element cls, Document doc) {
    List<FieldInfo> fields = new ArrayList<>();

    NodeList attributes = cls.getElementsByTagName("UML:Attribute");
    for (int j = 0; j < attributes.getLength(); j++) {
        Element attr = (Element) attributes.item(j);
        String fieldName = attr.getAttribute("name");
        if (fieldName == null || fieldName.isBlank()) continue;

        String typeName;
        if (fieldName.contains(":")) {
            String[] parts = fieldName.split(":");
            fieldName = parts[0].trim();
            typeName = parts[1].trim();
        } else {
            typeName = resolveType(attr, doc);
        }

        fields.add(new FieldInfo(fieldName, typeName));
    }

    return fields;
}

    /**
     * Resuelve el tipo de un atributo buscando la referencia xmi.idref en el documento.
     */
    private static String resolveType(Element attr, Document doc) {
        // Buscar DataType referenciado
        NodeList dataTypes = attr.getElementsByTagName("UML:DataType");
        if (dataTypes.getLength() > 0) {
            Element dt = (Element) dataTypes.item(0);
            String idref = dt.getAttribute("xmi.idref");
            if (idref != null && !idref.isBlank()) {
                String resolved = findNameById(doc, "UML:DataType", idref);
                if (resolved != null) return resolved;
            }
            String name = dt.getAttribute("name");
            if (name != null && !name.isBlank()) return name;
        }

        // Buscar Enumeration referenciada
        NodeList enums = attr.getElementsByTagName("UML:Enumeration");
        if (enums.getLength() > 0) {
            Element en = (Element) enums.item(0);
            String idref = en.getAttribute("xmi.idref");
            if (idref != null && !idref.isBlank()) {
                String resolved = findNameById(doc, "UML:Enumeration", idref);
                if (resolved != null) return resolved;
            }
        }

        return "Object";
    }

    /** Busca el atributo `name` de un elemento con `xmi.id` == id en todo el documento. */
    private static String findNameById(Document doc, String tagName, String id) {
        NodeList nodes = doc.getElementsByTagName(tagName);
        for (int i = 0; i < nodes.getLength(); i++) {
            Element el = (Element) nodes.item(i);
            if (id.equals(el.getAttribute("xmi.id"))) {
                return el.getAttribute("name");
            }
        }
        return null;
    }

    // -------------------------------------------------------------------------
    // FieldInfo: datos de un campo para la plantilla Velocity
    // -------------------------------------------------------------------------

    public static class FieldInfo {
        private final String name;
        private final String type;
        private final String capitalName;

        public FieldInfo(String name, String type) {
            this.name = name;
            this.type = type;
            this.capitalName = name.isEmpty() ? name
                    : Character.toUpperCase(name.charAt(0)) + name.substring(1);
        }

        public String getName()        { return name; }
        public String getType()        { return type; }
        public String getCapitalName() { return capitalName; }
    }
}
