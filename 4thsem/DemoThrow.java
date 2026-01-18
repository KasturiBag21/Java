class DemoThrow {
    static void check(int num) throws IllegalArgumentException {
        if (num < 0) throw new IllegalArgumentException("Negative number not allowed!");
    }

    public static void main(String[] args) {
        try { check(-5); } 
        catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
