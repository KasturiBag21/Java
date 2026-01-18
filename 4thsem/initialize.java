public class initialize {
        int a;
        String b;
    
        // Default constructor
        initialize() {
            a = 10;
            b = "Default";
        }
    
        // Parameterized constructor
        initialize(int paramA, String paramB) {
            a = paramA;
            b = paramB;
        }
    
        void display() {
            System.out.println("a:"+ a + " , b:" + b);
        }
    
        public static void main(String[] args) {
            initialize obj1 = new initialize(); // Default constructor
            initialize obj2 = new initialize(25, "Parameterized"); // Parameterized constructor
    
            obj1.display();
            obj2.display();
        }
    }
