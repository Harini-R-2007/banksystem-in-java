import java.util.Scanner;
class accountholder{
String name;
String accountnumber;
String email;
String contactnumber;
double balance;
public void getinput(Scanner sc){
System.out.print("Enter Name;");
name=sc.nextLine();
System.out.print("Enteraccount number:");
accountnumber=sc.nextLine();
System.out.print("Enter email:");
email=sc.nextLine();
System.out.print("Enter balance:$");
balance=sc.nextDouble();
sc.nextLine();
}
public void displayministatement(){
System.out.println("\n-----ministatement----");
System.out.println("Account number:"+accountnumber);
System.out.println("Email"+email);
System.out.println("contact:"+contactnumber);
System.out.println("Balance:$"+balance);
}
}
class savingsaccount extends accountholder{
double interestrate=4.0;
public void computeinterest(){
double interest=(balance*interestrate)/100;
balance+=interest;
System.out.println("Interest added:$"+interest);
}
public void detuctmaintenancecharge(){
double charge=100;
balance-=charge;
System.out.println("Maintenance charge:$"+charge);
}
}
class currentaccount extends accountholder{
public void detuctmaintenancecharge(){
double charge=200;
balance-=charge;
System.out.println("Maintenance charge:$"+charge);
}
}
class fixedepositaccount extends accountholder{
double interestrate=7.0;
public void computeinterest(){
double interest=(balance*interestrate)/100;
balance+=interest;
System.out.println("Fd interest added:$"+interest);
}
}
public class banksystem{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("----Savings Account---");
savingsaccount sa=new savingsaccount();
sa.getinput(sc);
sa.computeinterest();
sa.detuctmaintenancecharge();
sa.displayministatement();
System.out.println("\n----current account-----");
currentaccount ca=new currentaccount();
ca.getinput(sc);
ca.detuctmaintenancecharge();
ca.displayministatement();
System.out.println("\n---fixed deposit account----");
fixedepositaccount fda=new fixedepositaccount();
fda.computeinterest();
fda.displayministatement();
sc.close();
}
}


