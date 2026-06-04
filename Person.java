public class Person {
    private String name;
    private int age;

    Person(String name, int age) throws NegativeNumber {
        this.name = name;
        if(age<0){
            throw new NegativeNumber("Age must be a positive number");
        }
        else{
            this.age = age;
        }
    }

    public class Teacher{
        private String specialty;
        Teacher(String specialty){
            this.specialty = specialty;
        }

        public void changemidterm(Student student,int newgrade) throws InvalidGrade{
             if((newgrade<0) || newgrade>100){
                 throw new InvalidGrade("Grade must be a positive number and less than 100");
             }
             else{
                 student.setMidtermgrade(newgrade);
             }

        }
        public void changefinalgrade(Student student,int newgrade) throws InvalidGrade{
            if((newgrade<0) || newgrade>100){
                throw new InvalidGrade("Grade must be a positive number and less than 100");
            }
            else{
                student.setFinalgrade(newgrade);
            }
        }

    }
    public static class Student{
        private Person person;
        private double midtermgrade;
        private double finalgrade;
        private final int faculty_number;

        Student(Person person,double midtermgrade,double finalgrade,int faculty_number){
            if(faculty_number<0 || finalgrade<0 || midtermgrade<0){
                throw new NegativeNumber("must be a positive number");
            }
            else{
                this.person = person;
                this.midtermgrade = midtermgrade;
                this.finalgrade = finalgrade;
                this.faculty_number = faculty_number;
            }
        }

        public void setMidtermgrade(double midtermgrade) {
            this.midtermgrade = midtermgrade;
        }
        public void setFinalgrade(double finalgrade) {
            this.finalgrade = finalgrade;
        }
        public double getMidtermgrade() {
            return midtermgrade;
        }
        public double getFinalgrade() {
            return finalgrade;
        }
        public String getName() {
            return person.getName();
        }
        public int getAge() {
            return person.getAge();
        }
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
}
