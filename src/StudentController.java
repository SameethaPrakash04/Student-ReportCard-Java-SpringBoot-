import java.util.ArrayList;
import java.util.Scanner;

public class StudentController {

	public static void main(String[] args) {
		ArrayList<Student> stud=new ArrayList<>();
		Scanner sc=new Scanner(System.in);
		int choice=0;
		do {
			
			System.out.println("\n1. Add Student\n2. View Student Records\n3. Search Student\n4. Update Student\n5. Delete Student\n6. Exit\n------------------------------------\n");
			System.out.print("Enter Your Choice: ");
			choice=sc.nextInt();
			
			switch(choice){
			case 1:
				System.out.println("-------------------------------------------");
				System.out.print("Enter How many Student You Add:");
				int count=sc.nextInt();
				for(int i=0;i<count;i++) {
					System.out.print("Enter Rollno:");
					int rollNo=sc.nextInt();
					System.out.print("Enter Name:");
					String name=sc.next();
					sc.nextLine();
					System.out.print("Enter Mark1:");
					int m1=sc.nextInt();
					System.out.print("Enter Mark2:");
					int m2=sc.nextInt();
					System.out.print("Enter Mark3:");
					int m3=sc.nextInt();
					System.out.print("Enter Mark4:");
					int m4=sc.nextInt();
					System.out.print("Enter Mark5:");
					int m5=sc.nextInt();
					
					stud.add(new Student(rollNo,name,m1,m2,m3,m4,m5));
					stud.get(i).calcResult();
					System.out.println("-----------------------------------------------");
				}
				break;
				
			case 2:
				System.out.println("-------------------------------------------------------");
				System.out.println("View Student Data:");
				for(Student s:stud) {
					System.out.println(s.toString());
				}
				System.out.println("-------------------------------------------------------------------------------");
				break;
				
			case 3:
				System.out.println("-----------------------------------------------------");
				System.out.println("Search Student:");
				System.out.print("Enter a RollNo:");
				int rollno=sc.nextInt();
				
				boolean flag=false;
				
				for(Student s:stud) {
					if(s.getRollNo()==rollno) {
						flag=true;
						System.out.println("Student Found.....");
						System.out.println(s.toString());
					}
				}
				if(!flag){
					System.out.println("Not Found....");
				}
				
				System.out.println("---------------------------------------------------");
				break;
				
			case 4:
				System.out.println("--------------------------------------------------------------------");
				System.out.print("Enter a rollNo:");
				int rollNo=sc.nextInt();
				
				boolean status=false;
				
				for(Student s:stud) {
					
					if(s.getRollNo()==rollNo) {
						status=true;
						System.out.println("Student Found...");

						System.out.println("--------------------");
						
						System.out.println("\n1.RollNo \n2.Name \n3.Mark1 \n4.Mark2 \n5.Mark3 \n6.Mark4 \n7.Mark5 \n");
						System.out.print("Enter Option : ");
						int option=sc.nextInt();
						switch(option) {
						case 1:
							System.out.println("-----------------------\n");
							System.out.println("Enter RollNo:");
							int roll=sc.nextInt();
							s.setRollNo(roll);
							System.out.println("Successfully Updated RollNo...!");
							break;
							
						case 2:
							System.out.println("-----------------------\n");
							System.out.println("Enter Name:");
							String name=sc.next();
							sc.nextLine();
							s.setName(name);
							System.out.println("Successfully Updated Name...!");
							break;
							
						case 3:
							System.out.println("-----------------------\n");
							System.out.println("Enter Mark1:");
							int m1=sc.nextInt();
							s.setM1(m1);
							System.out.println("Successfully Updated Mark1...!");
							break;
							
						case 4:
							System.out.println("-----------------------\n");
							System.out.println("Enter Mark2:");
							int m2=sc.nextInt();
							s.setM2(m2);
							System.out.println("Successfully Updated Mark2...!");
							break;
							
						case 5:
							System.out.println("-----------------------\n");
							System.out.println("Enter Mark3:");
							int m3=sc.nextInt();
							s.setM3(m3);
							System.out.println("Successfully Updated Mark3...!");
							break;
							
						case 6:
							System.out.println("-----------------------\n");
							System.out.println("Enter Mark4:");
							int m4=sc.nextInt();
							s.setM4(m4);
							System.out.println("Successfully Updated Mark4...!");
							break;
							
						case 7:
							System.out.println("-----------------------\n");
							System.out.println("Enter Mark5:");
							int m5=sc.nextInt();
							s.setM5(m5);
							System.out.println("Successfully Updated Mark5...!");
							break;
						}
					}
					
					System.out.println(s.toString());	
				}
				
				if(!status) {
					System.out.println("Not Found...");
				}
				break;
				
			case 5:
				System.out.println("--------------------------------------");
				System.out.print("Enter RollNo:");
				int roll=sc.nextInt();
				boolean data=false;
				for(int i=0;i<stud.size();i++){
					if(stud.get(i).getRollNo()==roll) {
						data=true;
						stud.remove(i);
						System.out.println("Successfully Deleted...!");
					}
				}
				if(!data) {
					System.out.println("Not Found....!");
				}
				break;
			}
			
			
		}
		while(choice!=6);

	}

}
