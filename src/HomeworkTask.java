class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

@FunctionalInterface
interface StringOperation {
    String apply(String s);
}

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

public class HomeworkTask {

    // Method that tries to swap two numbers
    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("Inside swap method: a=" + a + ", b=" + b);
    }

    // Method that updates a Person's name
    public static void updatePerson(Person p) {
        p.name = "Updated " + p.name;
    }

    public static void main(String[] args) {
        // 1. Swap demo
        int x = 5;
        int y = 10;
        System.out.println("Before swap: x=" + x + ", y=" + y);
        swap(x, y);
        System.out.println("After swap (in main): x=" + x + ", y=" + y);

        // 2. Update person demo
        Person p = new Person("Alice");
        System.out.println("Before update: " + p.name);
        updatePerson(p);
        System.out.println("After update: " + p.name);

        // 3. StringOperation with lambdas
        StringOperation toUpper = s -> s.toUpperCase();
        StringOperation reverse = s -> new StringBuilder(s).reverse().toString();
        StringOperation addPrefix = s -> "Hello " + s;

        String word = "java";
        System.out.println("Uppercase: " + toUpper.apply(word));
        System.out.println("Reversed: " + reverse.apply(word));
        System.out.println("With prefix: " + addPrefix.apply(word));

        // 4. MathOperation with lambdas
        MathOperation add = (a, b) -> a + b;
        MathOperation subtract = (a, b) -> a - b;
        MathOperation multiply = (a, b) -> a * b;
        MathOperation divide = (a, b) -> (b != 0 ? a / b : 0);

        int a = 20, b = 5;
        System.out.println("Addition: " + add.operate(a, b));
        System.out.println("Subtraction: " + subtract.operate(a, b));
        System.out.println("Multiplication: " + multiply.operate(a, b));
        System.out.println("Division: " + divide.operate(a, b));
    }
}
