
public class Student {
	private int rollNo;
	private String name;
	private int m1;
	private int m2;
	private int m3;
	private int m4;
	private int m5;
	private float avg;
	private int total;
	private String grade;
	
	
	public Student(int rollNo, String name, int m1, int m2, int m3, int m4, int m5) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		this.m4 = m4;
		this.m5 = m5;
	}


	public int getRollNo() {
		return rollNo;
	}


	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getM1() {
		return m1;
	}


	public void setM1(int m1) {
		this.m1 = m1;
	}


	public int getM2() {
		return m2;
	}


	public void setM2(int m2) {
		this.m2 = m2;
	}


	public int getM3() {
		return m3;
	}


	public void setM3(int m3) {
		this.m3 = m3;
	}


	public int getM4() {
		return m4;
	}


	public void setM4(int m4) {
		this.m4 = m4;
	}


	public int getM5() {
		return m5;
	}


	public void setM5(int m5) {
		this.m5 = m5;
	}
	
	public void calcResult() {
		total=m1+m2+m3+m4+m5;
		avg=total/5;
		
		if(avg>90) {
			grade="A++";
		}
		else if(avg<=90 && avg>80) {
			grade="A";
		}
		else if(avg<=80 && avg>70) {
			grade="B++";
		}
		else if(avg<=70 && avg>60) {
			grade="B";
		}
		else if(avg<=60 && avg>50) {
			grade="C";
		}
		else if(avg<=50 && avg>40) {
			grade="D";
		}
		else if(avg<=40 && avg>30) {
			grade="E";
		}
		else {
			grade="Fail";
		}
		
		
	}


	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", name=" + name + ", m1=" + m1 + ", m2=" + m2 + ", m3=" + m3 + ", m4="
				+ m4 + ", m5=" + m5 + ", avg=" + avg + ", total=" + total + ", grade=" + grade + "]";
	}
	
	
	
	
	
}
