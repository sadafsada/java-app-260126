import java.util.Scanner;
//MainProgram1 and MainProgram3 are same in ouput but differ in code
class MainProgram3 {
	static int numberOfSubjects = 5;
	static int subject1Marks, subject2Marks, subject3Marks, subject4Marks, subject5Marks;
	static int[] subjectsMarks;
	
	static void takeInputs(){
		
		Scanner scanner= new Scanner(System.in);
		
		System.out.print("Enter Subject 1 Marks: ");
		subject1Marks=scanner.nextInt();
		System.out.print("Enter Subject 2 Marks: ");
		subject2Marks=scanner.nextInt();
		System.out.print("Enter Subject 3 Marks: ");
		subject3Marks=scanner.nextInt();
		System.out.print("Enter Subject 4 Marks: ");
		subject4Marks=scanner.nextInt();
		System.out.print("Enter Subject 5 Marks: ");
		subject5Marks=scanner.nextInt();
	}
	static void storeMarks(){
		subjectsMarks=new int[numberOfSubjects];
		subjectsMarks[0]=subject1Marks;
		subjectsMarks[1]=subject2Marks;
		subjectsMarks[2]=subject3Marks;
		subjectsMarks[3]=subject4Marks;
		subjectsMarks[4]=subject5Marks;
	}
	static void printMarks(){
		int marks1=subjectsMarks[0];
		int marks2=subjectsMarks[1];
		int marks3=subjectsMarks[2];
		int marks4=subjectsMarks[3];
		int marks5=subjectsMarks[4];

		System.out.println("Subject 1 marks: "+marks1);
		System.out.println("Subject 2 marks: "+marks2);
		System.out.println("Subject 3 marks: "+marks3);
		System.out.println("Subject 4 marks: "+marks4);
		System.out.println("Subject 5 marks: "+marks5);
	}
	public static void main(String args[]){
		takeInputs();
		storeMarks();
		printMarks();
	}
}



