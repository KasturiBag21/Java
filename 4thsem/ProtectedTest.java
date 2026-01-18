class Parent {
    protected void showMessage() {
        System.out.println("Protected method in Parent class");
    }
}

class Child extends Parent {
    void display() {
        showMessage(); // Accessing protected method
    }
}

public class ProtectedTest {
    public static void main(String[] args) {
        Child child = new Child();
        child.display();
    }
}

