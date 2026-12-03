import java.nio.file.Files;
import java.nio.file.Path;

/** Export the Java shader constants consumed by VFX for the DynamisGPU shader checker. */
class ExportGraphicsShaders {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) throw new IllegalArgumentException("Expected a shader source directory and output directory");
        Path destination = Files.createDirectories(Path.of(args[1]));
        try (var entries = Files.list(Path.of(args[0]))) {
            var shaders = entries.filter(p -> p.getFileName().toString().endsWith("ShaderSource.java")).sorted().toList();
            if (shaders.isEmpty()) throw new IllegalArgumentException("No VFX shaders in " + args[0]);
            for (Path file : shaders) {
                String name = file.getFileName().toString().replace(".java", "");
                var owner = Class.forName("org.dynamisengine.vfx.vulkan.shader." + name);
                String source = (String) owner.getField("GLSL").get(null);
                String extension;
                if (name.endsWith("VertexShaderSource")) extension = ".vert";
                else if (name.endsWith("FragmentShaderSource")) extension = ".frag";
                else if (source.contains("local_size_x")) extension = ".comp";
                else throw new IllegalArgumentException("Unknown shader stage for " + name);
                Files.writeString(destination.resolve(name + extension), source);
            }
        }
    }
}
