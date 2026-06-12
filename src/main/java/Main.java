import com.google.common.collect.ImmutableList;
import java.net.URL;
import java.security.CodeSource;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Dependency Eviction Verification ---");

        // 1. Use a Guava class to trigger loading
        ImmutableList<String> list = ImmutableList.of("A", "B", "C");
        System.out.println("List created: " + list);

        // 2. Inspect the physical location of the loaded class
        // This is the definitive way to see which Jar version won the conflict
        try {
            CodeSource codeSource = ImmutableList.class.getProtectionDomain().getCodeSource();
            if (codeSource != null) {
                URL jarLocation = codeSource.getLocation();
                String jarPath = jarLocation.getFile();
                
                System.out.println("Loaded Guava JAR: " + jarPath);
                
                // Parse the version from the filename
                if (jarPath.contains("guava-30.1")) {
                    System.out.println("RESULT: Version 27.0 was EVICTED in favor of 30.1");
                } else if (jarPath.contains("guava-27.0")) {
                    System.out.println("RESULT: Version 27.0 is effectively loaded.");
                } else {
                    System.out.println("RESULT: Loaded an unexpected version (check path above).");
                }
            } else {
                System.out.println("Could not determine code source location.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

