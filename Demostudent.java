import java.util.*;
class student {
    int m1,m2,m3,roll,total;
    double per;
    String name;

    public void getData(int r, String nm, int mr1, int mr2, int mr3) {
        roll = r;
        name = nm;
        m1 = mr1;
        m2 = mr2;
        m3 = mr3;
    }
    public void calculateTotal() {
        total = m1 + m2 + m3;
        per = total / 3.0;
    }
    public void display() {
        System.out.println("Roll No: " + roll);
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + per + "%");

        if (per >= 90) 
            System.out.println("Grade: A");
        else if (per >= 80) 
        System.out.println("Grade: B");
        else if (per >= 70)
        System.out.println("Grade: C");
        else if (per >= 60)
        System.out.println("Grade: D");
        else if (per >= 40)
        System.out.println("Grade: E");
        else
        System.out.println("Grade: F");
    }
}

public class Demostudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        student std = new student();
        System.out.println("Enter Roll No:");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Name:");
        String name = sc.nextLine();
        System.out.println("Enter Marks in subject 1:");
        int m1 = sc.nextInt();
        System.out.println("Enter Marks in Subject 2: ");
        int m2 = sc.nextInt();
        System.out.println("Enter Marks in Subject 3:");
        int m3 = sc.nextInt();

        std.getData(roll, name, m1, m2, m3);
        std.calculateTotal();
        std.display();
    }
}