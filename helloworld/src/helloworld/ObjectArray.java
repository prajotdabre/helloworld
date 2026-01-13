package helloworld;


class Student{
	int rollno,marks;
	String name;
}
public class ObjectArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Student s1 = new Student();
        s1.rollno=1;
        s1.name="ABC";
        s1.marks=10;
        
        Student s2 = new Student();
        s2.rollno=1;
        s2.name="TBC";
        s2.marks=90;
        
        Student students[]=new Student[2];
        students[0]=s1;
        students[1]=s2;
        
        for (Student stud:students) {
        	System.out.println(stud.name + ":" + stud.marks);
        }
	}

}
