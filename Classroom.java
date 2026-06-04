public class Classroom {
    private String classroomName;
    Person.Student[] student;

    Classroom(Person.Student[] student,String classroomName) {
        this.classroomName=classroomName;
        this.student = student;
    }

    public static class calculategrade{
        public static double averagemidterm(Person.Student[] student) throws InvalidPerson{
            double sum = 0;
            for(Person.Student s : student){
                sum+=s.getMidtermgrade();
            }
            if(student.length==0){
                throw new InvalidPerson("Please enter at least one student");
            }
            else {
                return sum / student.length;
            }
        }

        public static double averagefinal(Person.Student[] student) throws InvalidPerson {
            double sum = 0;
            for(Person.Student s : student){
                sum+=s.getFinalgrade();
            }
            if(student.length==0){
                throw new InvalidPerson("Please enter at least one student");
            }
            else {
                return sum / student.length;
            }
        }

    }
}
