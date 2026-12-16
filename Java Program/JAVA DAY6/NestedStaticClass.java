class NestedStatic {
    static int i = 10;

    static class Helper { // nested static class inside a class
        void show() {
            System.out.println("Nested static class reading Main.i = " + i);
        }
    }

    public static void main(String[] args) {
        Main.Helper h = new Main.Helper(); // no 'new Main()' needed
        h.show();
    }
}
