class StaticDataMember {
    static int i;

    public void display() {
        i += 1;
        System.out.println(i);
    }

    public static void main(String[] args) {
        Main o1 = new Main();
        Main o2 = new Main();
        o1.display();
        o2.display();
    }
}
