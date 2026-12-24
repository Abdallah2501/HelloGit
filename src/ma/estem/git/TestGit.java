package ma.estem.git;

public class TestGit {
    public static void main(String[] args) {
        if (!"Hello Git !".equals(HelloGit.message())) {
            throw new AssertionError("Salutation inattendue");
        }
        HelloGit.main(args);
    }
}
