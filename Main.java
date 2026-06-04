//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            Person person1 = new Person("Efe", 19);
            Person person2 = new Person("Ahmet", 26);
            Person person3 = new Person("Hüseyin", 24);
            Person person4 = new Person("Ayşe", 21);
            Person person5 = new Person("Demi", 40);
            Person.Student s1 =new Person.Student(person1,49, 59, 24221019);
            Person.Student s2 = new Person.Student(person2,59, 19, 24221020);
            Person.Student s3 = new Person.Student(person3,78, 89, 24221021);
            Person.Student s4 = new Person.Student(person4,14, 65, 24221022);
            Person.Teacher t1 = person5.new Teacher("math");
            System.out.println(s1.getFinalgrade());
            t1.changefinalgrade(s1,98);
            System.out.println(s1.getFinalgrade());
            Person.Student[] student1={s1,s2};
            Person.Student[] student2={s3,s4};
            Person.Student[] student3={};
            Classroom room1=new Classroom(student1,"A");
            Classroom room2=new Classroom(student2,"B");
            Classroom room3=new Classroom(student3,"C");
            System.out.println("A class average final grade : "+Classroom.calculategrade.averagefinal(student1));
            System.out.println("B class average final grade : "+Classroom.calculategrade.averagefinal(student2));
            System.out.println("C class average final grade : "+Classroom.calculategrade.averagefinal(student3));
        }
        catch (NegativeNumber e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidGrade e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidPerson e) {
            System.out.println(e.getMessage());
        }


    }
}