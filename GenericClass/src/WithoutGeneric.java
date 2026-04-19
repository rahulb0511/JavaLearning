class Boxy {
    private Object value;

    public void set(Object value) {
        this.value = value;
    }

    public Object get() {
        return value;
    }
}

public class WithoutGeneric {
    public static void main(String[] args) {
        Boxy b = new Boxy();
        b.set(100); // int auto-boxed into Integer

        int val = (int) b.get(); // ✅ Works but needs typecasting
        System.out.println(val);
    }
}
