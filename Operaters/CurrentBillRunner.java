class CurrentBillRunner{
public static void main(String[] a){

CurrentBill objte1=new CurrentBill();//con
System.out.println(objte1.billNo);
System.out.println(objte1.houseNo);
System.out.println(objte1.price);
System.out.println(objte1.unit);

System.out.println(objte1.billName);
objte1.houseNo = "kjh854";
objte1.billNo = "852lijugfghikjhghjhgviuy";
objte1.price = 250;
objte1.unit = 10;
objte1.billName = "GCOM";
System.out.println(CurrentBill.billName);


System.out.println(objte1.billNo);
System.out.println(objte1.houseNo);
System.out.println(objte1.price);
System.out.println(objte1.unit);

System.out.println("-----------------------------");
CurrentBill objte2=new CurrentBill();//con
System.out.println(objte2.houseNo);
System.out.println("----------bf ini-------------------");

objte2.houseNo = "kjhgfcx";
System.out.println(objte2.billName);
objte2.houseNo = "kjdsh854";
objte2.billNo = "8asdfg52iuy";
objte2.price = 2250;
objte2.unit = 210;
System.out.println("-----------after ini------------------");

System.out.println(objte2.billName);

System.out.println(objte2.billNo);
System.out.println(objte2.houseNo);
System.out.println(objte2.price);
System.out.println(objte2.unit);
CurrentBill objte3=new CurrentBill();//con
System.out.println(objte3.houseNo);



}
//allocate meemory insd heap
//copy all variables from class
//inisli thir defult value
//call const
//refe object
}


/*create 15 class and in each class declare one static variable and 6 non static variable
and create 4 objects 
first print defult vaules 
then initilize values and after print 
then re-initilize satatic variable print useing one object refer*/