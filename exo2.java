package ds;

import java.io.*;
import java.util.*;

abstract class Element implements Serializable {
    int id;
    String name ;

    public Element(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    abstract void display();
    abstract void validate() throws Exception;
}


class Employee extends Element {
    double salary;

    public Employee(int id, String name, double salary) {
        super(id, name);
        this.salary = salary;
    }

    void validate() throws Exception {
        if (salary < 0) throw new Exception("Invalid salary!");
    }

    void display() {
        System.out.println("Employee: " + id + " " + name + " " + salary);
    }
}

class Product extends Element {
    double price;

    public Product(int id, String name, double price) {
        super(id, name);
        this.price=price;
    }

    void validate() throws Exception {
        if (price < 0) throw new Exception("Invalid price!");
    }

    void display() {
        System.out.println("Product: " + id + " " + name + " " + price);
    }
}

class Client extends Element {
    String email;

    public Client(int id, String name, String email) {
       super(id,name);
       this.email=email;
       
    }

    void validate() throws Exception {
        if (!email.contains("@")) throw new Exception("Invalid email!");
    }

    void display() {
        System.out.println("Client: " + id + " " + name + " " + email);
    }
}


public class MainSystem {
 
    static ArrayList<Element> list = new ArrayList<>();

    static void checkID(int id) throws Exception {
        for (Element e : list) {
            if (e.getId() == id) throw new Exception("Duplicate ID!");
        }
    }

    static void add(Scanner sc) {
        try {
            System.out.println("1.Employee 2.Product 3.Client");
            int c = sc.nextInt();

            System.out.print("ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            checkID(id);

            System.out.print("Name: ");
            String name = sc.nextLine();

            Element e = null;

            if (c == 1) {
                System.out.print("Salary: ");
                e = new Employee(id, name, sc.nextDouble());
            } else if (c == 2) {
                System.out.print("Price: ");
                e = new Product(id, name, sc.nextDouble());
            } else if (c == 3) {
                System.out.print("Email: ");
                e = new Client(id, name, sc.next());
            }

            e.validate();
            list.add(e);

            System.out.println("Added!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            sc.nextLine();
        }
    }

    static void display() {
        for (Element e : list) {
            e.display();
        }
    }

    static void save() {
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("data.obj"))) {
            o.writeObject(list);
            System.out.println("Saved!");
        } catch (IOException e) {
            System.out.println("File error!");
        }
    }

    static void load() {
        try (ObjectInputStream o = new ObjectInputStream(new FileInputStream("data.obj"))) {
            list = (ArrayList<Element>) o.readObject();
            System.out.println("Loaded!");
        } catch (Exception e) {
            System.out.println("Load error!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add 2.Display 3.Save 4.Load 0.Exit");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> add(sc);
                case 2 -> display();
                case 3 -> save();
                case 4 -> load();
                case 0 -> {
                    System.out.println("Bye!");
                    return;
                }
            }
        }
    }
}