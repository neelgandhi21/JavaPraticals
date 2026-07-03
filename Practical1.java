public class Practical1{
    public static void main(String[] args){
    System.out.println("Hello World");

    int age=19;
    double cgpa=8.48;
    char grade='A';
    String Name="Neel";                                              
    boolean isStudent=true;
    System.out.println("Age: +age");
    System.out.println("CGPA: +cgpa");
    System.out.println("Name: +Name");
    System.out.println("Grade: +Grade");
    System.out.println("Student: +isStudent");

    int marks=90;
    double total=marks;
    System.out.println("Implicit Type Casting");
    System.out.println("Marks: +marks");
    System.out.println("Total marks: +total");

    double Cgpa=8.48;
    int totalcgpa=(int)cgpa;
    System.out.println("Explicit Type Casting");
    System.out.println("Double value: +cgpa");
    System.out.println("Converted to Integer:" +totalcgpa);
}
}