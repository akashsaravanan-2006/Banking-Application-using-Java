import java.util.*;
class Account
{
protected int accnumber;
protected double balance;

Account()
{
accnumber=0;
balance=0;
}
Account(int accnumber,double balance)
{
this.accnumber=accnumber;
this.balance=balance;
}
}


class SBAccount extends Account
{
SBAccount()
{
super();
}
SBAccount(int accnumber,double balance)
{
super(accnumber,balance);
}
void deposite(double amount)
{
if(amount>0)
{
balance=balance+amount;
System.out.println("Your Deposite Amount : "+amount);
System.out.println("Your Current Balance : "+balance);
}
else
System.out.println("Invalid Deposite Amount : "+amount);
}
void withdraw(double amount)
{
if((balance-amount)>=1000)
{
balance=balance-amount;
System.out.println("Your Withdraw Amount : "+amount);
System.out.println("Your Current Balance : "+balance);
}
else
System.out.println("Not Able To Withdraw");
}
void calc_interest()
{
double x=(balance*4/100)*12;
balance=balance+x;
System.out.println("Your Interest Amount : "+x);
System.out.println("Your Current Balance : "+balance);
}
}


class FDAccount extends Account
{
int period;
FDAccount()
{
super();
period=0;
}
FDAccount(int accnumber,double balance,int period)
{
super(accnumber,balance);
this.period=period;
}
double calc_interest()
{
return balance*(8.25/100)*period; 
}
void close()
{
System.out.println("Your Interest Amount in given "+period+" : "+calc_interest());
balance=balance+calc_interest();
System.out.println("Your Current Balance : "+balance);
}
}

class Customer
{
int cust_id;
String name;
String address;
SBAccount sb;
FDAccount fd;
static int sacc=0001;
static int facc=0001;
Scanner sc=new Scanner(System.in);
Customer()
{
cust_id=0;
name=null;
address=null;
sb=null;
fd=null;
}
Customer(int cust_id,String name,String address)
{
this.cust_id=cust_id;
this.name=name;
this.address=address;
}
void createAccount(int type)
{
if(type==1)
{
System.out.println("Enter Initial Amount To Open  SB Account : ");
double amount=sc.nextDouble();
sb=new SBAccount(sacc++,amount);
}
else if(type==2)
{
System.out.println("Enter Initial Amount To Open FD Account : ");
double amount=sc.nextDouble();
System.out.println("Enter Period Time                       : ");
int period =sc.nextInt();
fd=new FDAccount(facc++,amount,period);
}
}
void transaction(int type)
{
if(type==1)
{
System.out.println("Enter Deposite Amount : ");
double amount=sc.nextDouble();
sb.deposite(amount);
}
else if(type==2)
{
System.out.println("Enter Withdraw Amount : ");
double amount=sc.nextDouble();
sb.withdraw(amount);
}
else if(type==3)
{
sb.calc_interest();
}
else if(type==4)
{
fd.close();
}
}
}

class BankDemo
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
Customer c[]=new Customer[5];
int ch1,ch2,ch3,i=0,id;
do
{
System.out.println("Welcome To Bank");
System.out.println("---------------");
System.out.println("");
System.out.println("SB Account--------->1");
System.out.println("FD Account--------->2");
System.out.println("Exit      --------->3");
System.out.println("Enter Your Choice : ");
ch1=sc.nextInt();
switch(ch1)
{
case 1:
do
{
System.out.println("SB Account");
System.out.println("----------");
System.out.println("");
System.out.println("New Account        -->1");
System.out.println("Deposite           -->2");
System.out.println("Withdraw           -->3");
System.out.println("calculate Interst  -->4");
System.out.println("Exit               -->5");
System.out.println("Enter Your Choice : ");
ch2=sc.nextInt();
switch(ch2)
{
case 1:
System.out.println("Enter Your Name : ");
String name=sc.next();
System.out.println("Enter Address   : ");
String address=sc.next();
c[i]=new Customer(i,name,address);
c[i].createAccount(1);
System.out.println("ACCOUNT SUCCESSFULLY CREATED !!!");
System.out.println("Your CUSTOMER ID -->"+i);
i++;
break;

case 2:
System.out.println("Enter Customer ID : ");
id=sc.nextInt();
c[id].transaction(1);
break;

case 3:
System.out.println("Enter Customer ID : ");
id=sc.nextInt();
c[id].transaction(2);
break;

case 4:
System.out.println("Enter Customer ID : ");
id=sc.nextInt();
c[id].transaction(3);
break;

case 5:
break;

default:
System.out.println("Invalid Choice");
}
}while(ch2!=5);
break;

case 2:
do
{
System.out.println("FD Account");
System.out.println("----------");
System.out.println("");
System.out.println("New Account        -->1");
System.out.println("close              -->2");
System.out.println("Exit               -->3");
System.out.println("Enter Your Choice : ");
ch3=sc.nextInt();
switch(ch3)
{
case 1:
System.out.println("Enter Name : ");
String name=sc.next();
System.out.println("Enter Address : ");
String address=sc.next();
c[i]=new Customer(i,name,address);
c[i].createAccount(2);
System.out.println("ACCOUNT SUCCESSFULLY CREATED !!!");
System.out.println("Your CUSTOMER ID -->"+i);
i++;
break;

case 2:
System.out.println("Enter Customer ID : ");
id=sc.nextInt();
c[id].transaction(4);
break;

case 3:
break;

default:
System.out.println("Invalid Choice");
}
}while(ch3!=3);
break;

case 3:
break;

default:
System.out.println("Invalid Choice");
}
}while(ch1!=3);
}
}




