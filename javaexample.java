import java.util.List;

public class ThreatScanner {
    private static final List<String> SENSITIVE_PATHS = List.of("config/", "secrets/", "credentials/");

    public static boolean hasSensitiveChanges(List<String> changedFiles) {
        for (String file : changedFiles) {
            for (String sensitive : SENSITIVE_PATHS) {
                if (file.toLowerCase().contains(sensitive)) {
                    System.out.println("⚠️ Threat: Sensitive file modified -> " + file);
                    return true;
                }
            }
        }
        return false;
    }
}
