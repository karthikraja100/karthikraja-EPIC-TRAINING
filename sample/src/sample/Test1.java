package sample;

interface A {
    void A1();
}

interface B {
    void B1();
}

public class Test1 implements A, B {
    public void A1() {
        System.out.println("A from A");
    }

    public void B1() {
        System.out.println("B from B");
    }
}
