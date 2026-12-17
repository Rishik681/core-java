class StudenttRunner{

    public static void main(String[] args){

        Studentt.StudentName();

        Studentt.StudentClass("Class 9");

        int marks = Studentt.StudentMarks();
        System.out.println(marks);

        String grade = Studentt.StudentGrade("A");
        System.out.println(grade);

    }
}