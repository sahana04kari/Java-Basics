class App {
    static String version;
    static String author;

    static {
        version = "1.0";
        author = "John Doe";
    }

    public static void main(String[] args) {
        System.out.println("App Version: " + version);
        System.out.println("Author: " + author);
    }
}
