class CollegeRunner{

public static void main(String[] args){

	College.checkStudentDeatils();
	
	College.checkFees(150000l);
	
	int vmark=College.studentMarks();
	System.out.println(vmark);
	
	boolean grade=College.doesHaveBacklog(false);
	System.out.println(grade);




}


}