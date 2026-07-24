/* public class string {
    public static void main(String[] args) {
        string a = new string();
        String str = "Hello, World!";
        System.out.println(" String: " + str);
    }
} */
/* 
    public class string {
    public static void main(String[] args) {
        String name="Hello, World!";
        System.out.println(name.toUpperCase());
    }
} */

   /*  public class Strings {
    public static void main(String[] args) {
        String txt = "Find the character in this text";

        System.out.println(txt.startsWith("F"));
         System.out.println(txt.endsWith("r"));
    }
} 

 */
   /*  public class Strings {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = "World";

        boolean isEqual1 = str1.equals(str2);
        boolean isEqual2 = str1.equals(str3);

        System.out.println(isEqual1);
        System.out.println(isEqual2);
    }
}
 */
/* 
*/

/* public class Strings {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "hello";

        boolean isEqualIgnoreCase = str1.equalsIgnoreCase(str2);

        System.out.println(isEqualIgnoreCase);
    }
}
 */
/* public class Methods {

    static void myMethod(String fname) {
        System.out.println(fname + " Refsnes");
    }

    public static void main(String[] args) {
        myMethod("Liam");
        myMethod("Jenny");
        myMethod("Anja");
    }
} */
/* public class Methods {

    static void checkLeapYear(int year) {
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is Not a Leap Year");
        }
    }

    public static void main(String[] args) {
        checkLeapYear(2024);
        checkLeapYear(2023);
        checkLeapYear(1900);
        checkLeapYear(2000);
    }
}
 */
/* 
public class Main {

    static int getSalary(String person) {
        if (person.equals("Owner")) {
            return 100000;
        } else if (person.equals("Manager")) {
            return 60000;
        } else {
            return 30000;
        }
    }

    public static void main(String[] args) {

        System.out.println("Owner Salary: " + getSalary("Owner"));
        System.out.println("Manager Salary: " + getSalary("Manager"));
        System.out.println("Employee Salary: " + getSalary("Employee"));
    }
} */

/*   public class Main {
   void display(double a){
    System.out.println("Double: " + a);
   }
   public static void main(String[] args) {

    Main obj = new Main();
    obj.display(10.5);
   }
} */
/* 
   public class Main {

    static void display() {
        System.out.println("No parameters");
    }

    static void display(String name) {
        System.out.println("Name: " + name);
    }

    static void display(String name, int age) {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        display();
        display("Varun");
        display("Varun", 21);
    }
} */
/* 
   public class Main {
    import java.util.HashSet;



    // Method to remove duplicate characters
    public static String removeDuplicates(String str) {

        HashSet<Character> set = new HashSet<>();
        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (!set.contains(ch)) {
                set.add(ch);
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        String str = "java to java";

        System.out.println("Original String : " + str);
        System.out.println("After Removing Duplicates : " + removeDuplicates(str));
    
}
} */

public class Main{
    int name   ;
    int age;
    float salary;
    public Main(int name, int age, float salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    public static void main(String[] args) {
        inheritance obj1 = new inheritance(1, 25, 50.567f);
       
        System.out.println("Object 1: Name: " + obj1.name + ", Age: " + obj1.age + ", Salary: " + obj1.salary);
            }

}