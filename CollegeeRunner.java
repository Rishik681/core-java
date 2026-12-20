class CollegeeRunner{

public static void main(String[] args){

	Collegee.checkStudentDeatils();
	
	Collegee.checkFees(150000l);
	
	int vmark=College.studentMarks();
	System.out.println(vmark);
	
	boolean grade=College.doesHaveBacklog(false);
	System.out.println(grade);




}


}