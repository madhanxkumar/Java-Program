class StaticBlock {
    static String env;

    static { 
        env = "production";
        System.out.println("Static block executed: Config ready");
    }

    public static void main(String[] args) {
        System.out.println("Main method running in: " + env);
    }
}
