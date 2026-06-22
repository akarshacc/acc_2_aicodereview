import java.util.List;

public class PRVerifier {
    public static boolean verify(String author, List<String> changedFiles, String commitMessage) {
        if (author == null || author.toLowerCase().contains("bot")) {
            System.out.println("⚠️ Threat: Suspicious author -> " + author);
            return false;
        }
        if (ThreatScanner.hasSensitiveChanges(changedFiles)) return false;
        if (CommitMessageVerifier.isSuspicious(commitMessage)) return false;

        System.out.println("✅ Pull Request verified: No threats found");
        return true;
    }
}
