class StaticMethod {
    static int i = 10;

    public void display() { // non-static method
        i += 5;
        System.out.println("Inside display(), i = " + i);
    }

    static void call(Main o) { // static method
        o.display();
    }

    public static void main(String[] args) {
        Main o1 = new Main();
        Main.call(o1); // calling static method without an object
    }
}
