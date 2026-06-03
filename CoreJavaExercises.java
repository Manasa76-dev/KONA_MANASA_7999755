// ======================================================
// CORE JAVA EXERCISES - ALL 41 PROGRAMS IN ONE FILE
// Save as: CoreJavaExercises.java
// Run:
// javac CoreJavaExercises.java
// java CoreJavaExercises
// ======================================================

import java.util.*;
import java.io.*;
import java.sql.*;
import java.net.*;
import java.net.http.*;
import java.time.Duration;
import java.util.concurrent.*;
import java.util.stream.*;

public class CoreJavaExercises {

    // ======================================================
    // MAIN METHOD
    // ======================================================

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========= CORE JAVA EXERCISES =========");
            System.out.println("1. Hello World");
            System.out.println("2. Simple Calculator");
            System.out.println("3. Even or Odd");
            System.out.println("4. Leap Year");
            System.out.println("5. Multiplication Table");
            System.out.println("6. Data Types");
            System.out.println("7. Type Casting");
            System.out.println("8. Operator Precedence");
            System.out.println("9. Grade Calculator");
            System.out.println("10. Number Guessing Game");
            System.out.println("11. Factorial");
            System.out.println("12. Method Overloading");
            System.out.println("13. Recursive Fibonacci");
            System.out.println("14. Array Sum and Average");
            System.out.println("15. String Reversal");
            System.out.println("16. Palindrome Checker");
            System.out.println("17. Class and Object");
            System.out.println("18. Inheritance");
            System.out.println("19. Interface");
            System.out.println("20. Try Catch");
            System.out.println("21. Custom Exception");
            System.out.println("22. File Writing");
            System.out.println("23. File Reading");
            System.out.println("24. ArrayList");
            System.out.println("25. HashMap");
            System.out.println("26. Thread Creation");
            System.out.println("27. Lambda Expressions");
            System.out.println("28. Stream API");
            System.out.println("29. Records");
            System.out.println("30. Pattern Matching Switch");
            System.out.println("31. JDBC Connection");
            System.out.println("32. JDBC Insert Update");
            System.out.println("33. JDBC Transaction");
            System.out.println("34. Java Modules");
            System.out.println("35. TCP Client Server");
            System.out.println("36. HTTP Client API");
            System.out.println("37. javap");
            System.out.println("38. Decompile Class");
            System.out.println("39. Reflection");
            System.out.println("40. Virtual Threads");
            System.out.println("41. Executor Service");
            System.out.println("0. Exit");

            System.out.print("\nEnter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> helloWorld();
                case 2 -> simpleCalculator(sc);
                case 3 -> evenOdd(sc);
                case 4 -> leapYear(sc);
                case 5 -> multiplicationTable(sc);
                case 6 -> dataTypes();
                case 7 -> typeCasting();
                case 8 -> operatorPrecedence();
                case 9 -> gradeCalculator(sc);
                case 10 -> numberGuessingGame(sc);
                case 11 -> factorial(sc);
                case 12 -> methodOverloading();
                case 13 -> recursiveFibonacci(sc);
                case 14 -> arraySumAverage(sc);
                case 15 -> stringReversal(sc);
                case 16 -> palindromeChecker(sc);
                case 17 -> classAndObject();
                case 18 -> inheritanceExample();
                case 19 -> interfaceExample();
                case 20 -> tryCatchExample(sc);
                case 21 -> customExceptionExample(sc);
                case 22 -> fileWriting(sc);
                case 23 -> fileReading();
                case 24 -> arrayListExample(sc);
                case 25 -> hashMapExample(sc);
                case 26 -> threadCreation();
                case 27 -> lambdaExample();
                case 28 -> streamAPI();
                case 29 -> recordsExample();
                case 30 -> patternMatching();
                case 31 -> jdbcConnection();
                case 32 -> jdbcInsertUpdate();
                case 33 -> jdbcTransaction();
                case 34 -> javaModules();
                case 35 -> tcpClientServer();
                case 36 -> httpClientAPI();
                case 37 -> javapExample();
                case 38 -> decompileExample();
                case 39 -> reflectionExample();
                case 40 -> virtualThreads();
                case 41 -> executorServiceExample();
                case 0 -> {
                    System.out.println("Program Ended");
                    System.exit(0);
                }

                default -> System.out.println("Invalid Choice");
            }
        }
    }

    // ======================================================
    // 1. HELLO WORLD
    // ======================================================

    static void helloWorld() {
        System.out.println("Hello, World!");
    }

    // ======================================================
    // 2. SIMPLE CALCULATOR
    // ======================================================

    static void simpleCalculator(Scanner sc) {

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.print("Choose (+ - * /): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+' -> System.out.println("Result = " + (a + b));
            case '-' -> System.out.println("Result = " + (a - b));
            case '*' -> System.out.println("Result = " + (a * b));
            case '/' -> System.out.println("Result = " + (a / b));
            default -> System.out.println("Invalid Operation");
        }
    }

    // ======================================================
    // 3. EVEN OR ODD
    // ======================================================

    static void evenOdd(Scanner sc) {

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (n % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }

    // ======================================================
    // 4. LEAP YEAR
    // ======================================================

    static void leapYear(Scanner sc) {

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0)
                || (year % 400 == 0))
            System.out.println("Leap Year");
        else
            System.out.println("Not Leap Year");
    }

    // ======================================================
    // 5. MULTIPLICATION TABLE
    // ======================================================

    static void multiplicationTable(Scanner sc) {

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    // ======================================================
    // 6. DATA TYPES
    // ======================================================

    static void dataTypes() {

        int a = 10;
        float b = 5.5f;
        double c = 100.555;
        char d = 'A';
        boolean e = true;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
    }

    // ======================================================
    // 7. TYPE CASTING
    // ======================================================

    static void typeCasting() {

        double d = 99.99;
        int i = (int) d;

        int x = 50;
        double y = x;

        System.out.println("Double to Int: " + i);
        System.out.println("Int to Double: " + y);
    }

    // ======================================================
    // 8. OPERATOR PRECEDENCE
    // ======================================================

    static void operatorPrecedence() {

        int result = 10 + 5 * 2;

        System.out.println("10 + 5 * 2 = " + result);
        System.out.println("* has higher precedence than +");
    }

    // ======================================================
    // 9. GRADE CALCULATOR
    // ======================================================

    static void gradeCalculator(Scanner sc) {

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        if (marks >= 90)
            System.out.println("Grade A");
        else if (marks >= 80)
            System.out.println("Grade B");
        else if (marks >= 70)
            System.out.println("Grade C");
        else if (marks >= 60)
            System.out.println("Grade D");
        else
            System.out.println("Grade F");
    }

    // ======================================================
    // 10. NUMBER GUESSING GAME
    // ======================================================

    static void numberGuessingGame(Scanner sc) {

        Random r = new Random();
        int number = r.nextInt(100) + 1;

        int guess;

        do {

            System.out.print("Guess Number (1-100): ");
            guess = sc.nextInt();

            if (guess > number)
                System.out.println("Too High");
            else if (guess < number)
                System.out.println("Too Low");
            else
                System.out.println("Correct!");

        } while (guess != number);
    }

    // ======================================================
    // 11. FACTORIAL
    // ======================================================

    static void factorial(Scanner sc) {

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        long fact = 1;

        for (int i = 1; i <= n; i++)
            fact *= i;

        System.out.println("Factorial = " + fact);
    }

    // ======================================================
    // 12. METHOD OVERLOADING
    // ======================================================

    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static void methodOverloading() {

        System.out.println(add(10, 20));
        System.out.println(add(5.5, 6.6));
        System.out.println(add(1, 2, 3));
    }

    // ======================================================
    // 13. RECURSIVE FIBONACCI
    // ======================================================

    static int fibonacci(int n) {

        if (n <= 1)
            return n;

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    static void recursiveFibonacci(Scanner sc) {

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println("Fibonacci = " + fibonacci(n));
    }

    // ======================================================
    // 14. ARRAY SUM AVERAGE
    // ======================================================

    static void arraySumAverage(Scanner sc) {

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        int sum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        double avg = (double) sum / n;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);
    }

    // ======================================================
    // 15. STRING REVERSAL
    // ======================================================

    static void stringReversal(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter string: ");
        String str = sc.nextLine();

        StringBuilder sb = new StringBuilder(str);

        System.out.println("Reversed = " + sb.reverse());
    }

    // ======================================================
    // 16. PALINDROME CHECKER
    // ======================================================

    static void palindromeChecker(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter string: ");
        String str = sc.nextLine();

        str = str.replaceAll("[^a-zA-Z0-9]", "")
                .toLowerCase();

        String rev = new StringBuilder(str)
                .reverse()
                .toString();

        if (str.equals(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }

    // ======================================================
    // 17. CLASS AND OBJECT
    // ======================================================

    static void classAndObject() {

        Car c1 = new Car("Toyota", "Camry", 2020);
        c1.displayDetails();
    }

    // ======================================================
    // 18. INHERITANCE
    // ======================================================

    static void inheritanceExample() {

        Animal a = new Animal();
        Dog d = new Dog();

        a.makeSound();
        d.makeSound();
    }

    // ======================================================
    // 19. INTERFACE
    // ======================================================

    static void interfaceExample() {

        Playable g = new Guitar();
        Playable p = new Piano();

        g.play();
        p.play();
    }

    // ======================================================
    // 20. TRY CATCH
    // ======================================================

    static void tryCatchExample(Scanner sc) {

        try {

            System.out.print("Enter a: ");
            int a = sc.nextInt();

            System.out.print("Enter b: ");
            int b = sc.nextInt();

            System.out.println(a / b);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }

    // ======================================================
    // 21. CUSTOM EXCEPTION
    // ======================================================

    static void customExceptionExample(Scanner sc) {

        try {

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            if (age < 18)
                throw new InvalidAgeException("Age less than 18");

            System.out.println("Eligible");

        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }

    // ======================================================
    // 22. FILE WRITING
    // ======================================================

    static void fileWriting(Scanner sc) throws Exception {

        sc.nextLine();

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        FileWriter fw = new FileWriter("output.txt");

        fw.write(text);

        fw.close();

        System.out.println("Written to file");
    }

    // ======================================================
    // 23. FILE READING
    // ======================================================

    static void fileReading() throws Exception {

        BufferedReader br =
                new BufferedReader(
                        new FileReader("output.txt"));

        String line;

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }

    // ======================================================
    // 24. ARRAYLIST
    // ======================================================

    static void arrayListExample(Scanner sc) {

        sc.nextLine();

        ArrayList<String> list = new ArrayList<>();

        System.out.println("Enter 3 names:");

        for (int i = 0; i < 3; i++) {
            list.add(sc.nextLine());
        }

        System.out.println(list);
    }

    // ======================================================
    // 25. HASHMAP
    // ======================================================

    static void hashMapExample(Scanner sc) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Ram");
        map.put(2, "Sam");

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.println(map.get(id));
    }

    // ======================================================
    // 26. THREAD CREATION
    // ======================================================

    static void threadCreation() {

        MyThread t1 = new MyThread("Thread 1");
        MyThread t2 = new MyThread("Thread 2");

        t1.start();
        t2.start();
    }

    // ======================================================
    // 27. LAMBDA EXPRESSIONS
    // ======================================================

    static void lambdaExample() {

        List<String> list =
                Arrays.asList("Banana", "Apple", "Orange");

        Collections.sort(list,
                (a, b) -> a.compareTo(b));

        System.out.println(list);
    }

    // ======================================================
    // 28. STREAM API
    // ======================================================

    static void streamAPI() {

        List<Integer> nums =
                Arrays.asList(1,2,3,4,5,6);

        List<Integer> even =
                nums.stream()
                        .filter(n -> n % 2 == 0)
                        .collect(Collectors.toList());

        System.out.println(even);
    }

    // ======================================================
    // 29. RECORDS
    // ======================================================

    static void recordsExample() {

        List<Person> list = List.of(
                new Person("Ram", 20),
                new Person("Sam", 15)
        );

        list.stream()
                .filter(p -> p.age() >= 18)
                .forEach(System.out::println);
    }

    // ======================================================
    // 30. PATTERN MATCHING SWITCH
    // ======================================================

    static void patternMatching() {

        checkType(10);
        checkType("Hello");
        checkType(10.5);
    }

    static void checkType(Object obj) {

        switch (obj) {

            case Integer i ->
                    System.out.println("Integer: " + i);

            case String s ->
                    System.out.println("String: " + s);

            case Double d ->
                    System.out.println("Double: " + d);

            default ->
                    System.out.println("Unknown");
        }
    }

    // ======================================================
    // 31. JDBC CONNECTION
    // ======================================================

    static void jdbcConnection() {

        System.out.println("JDBC Example");

        System.out.println("""
                Example:
                Connection con =
                DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test",
                "root",
                "password");
                """);
    }

    // ======================================================
    // 32. JDBC INSERT UPDATE
    // ======================================================

    static void jdbcInsertUpdate() {

        System.out.println("""
                INSERT INTO students VALUES(1,'Ram');

                UPDATE students
                SET name='Sam'
                WHERE id=1;
                """);
    }

    // ======================================================
    // 33. JDBC TRANSACTION
    // ======================================================

    static void jdbcTransaction() {

        System.out.println("""
                con.setAutoCommit(false);

                debit();
                credit();

                con.commit();
                """);
    }

    // ======================================================
    // 34. JAVA MODULES
    // ======================================================

    static void javaModules() {

        System.out.println("""
                module-info.java example:

                module com.utils {
                    exports com.utils;
                }
                """);
    }

    // ======================================================
    // 35. TCP CLIENT SERVER
    // ======================================================

    static void tcpClientServer() {

        System.out.println("""
                Server:
                ServerSocket server =
                new ServerSocket(5000);

                Client:
                Socket s =
                new Socket("localhost",5000);
                """);
    }

    // ======================================================
    // 36. HTTP CLIENT API
    // ======================================================

    static void httpClientAPI() throws Exception {

        HttpClient client =
                HttpClient.newBuilder()
                        .connectTimeout(Duration.ofSeconds(10))
                        .build();

        HttpRequest request =
                HttpRequest.newBuilder()
                        .uri(URI.create("https://api.github.com"))
                        .build();

        HttpResponse<String> response =
                client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString());

        System.out.println(response.statusCode());
        System.out.println(response.body());
    }

    // ======================================================
    // 37. JAVAP
    // ======================================================

    static void javapExample() {

        System.out.println("""
                Compile:
                javac Test.java

                Inspect Bytecode:
                javap -c Test
                """);
    }

    // ======================================================
    // 38. DECOMPILE CLASS
    // ======================================================

    static void decompileExample() {

        System.out.println("""
                Use tools:
                1. JD-GUI
                2. CFR

                Open .class file
                """);
    }

    // ======================================================
    // 39. REFLECTION
    // ======================================================

    static void reflectionExample() throws Exception {

        Class<?> cls = Class.forName("Car");

        java.lang.reflect.Method[] methods =
                cls.getDeclaredMethods();

        for (java.lang.reflect.Method m : methods) {
            System.out.println(m.getName());
        }
    }

    // ======================================================
    // 40. VIRTUAL THREADS
    // ======================================================

    static void virtualThreads() {

        for (int i = 0; i < 10; i++) {

            Thread.startVirtualThread(() -> {
                System.out.println(
                        "Virtual Thread: "
                                + Thread.currentThread());
            });
        }
    }

    // ======================================================
    // 41. EXECUTOR SERVICE
    // ======================================================

    static void executorServiceExample() throws Exception {

        ExecutorService service =
                Executors.newFixedThreadPool(2);

        Callable<Integer> task1 = () -> 10;
        Callable<Integer> task2 = () -> 20;

        Future<Integer> f1 = service.submit(task1);
        Future<Integer> f2 = service.submit(task2);

        System.out.println(f1.get());
        System.out.println(f2.get());

        service.shutdown();
    }
}

// ======================================================
// SUPPORTING CLASSES
// ======================================================

class Car {

    String make;
    String model;
    int year;

    Car(String make, String model, int year) {

        this.make = make;
        this.model = model;
        this.year = year;
    }

    void displayDetails() {

        System.out.println(make + " "
                + model + " "
                + year);
    }
}

class Animal {

    void makeSound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}

interface Playable {

    void play();
}

class Guitar implements Playable {

    public void play() {
        System.out.println("Playing Guitar");
    }
}

class Piano implements Playable {

    public void play() {
        System.out.println("Playing Piano");
    }
}

class InvalidAgeException extends Exception {

    InvalidAgeException(String msg) {
        super(msg);
    }
}

class MyThread extends Thread {

    String name;

    MyThread(String name) {
        this.name = name;
    }

    public void run() {

        for (int i = 1; i <= 5; i++) {
            System.out.println(name + " : " + i);
        }
    }
}

// ======================================================
// RECORD
// ======================================================

record Person(String name, int age) {
}