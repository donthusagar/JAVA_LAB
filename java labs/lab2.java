class Student{



String name;

int id;

String branch;

Student(String n,int i,String b){



void display(){


name=n;

id=i;

branch=b;

System.out.println("student name:"+name); System.out.println("student id="+id); System.out.println("student branch="+branch); System.out.println("



public static void main(String[] args){ Student s1=new Student ("sagar", 113, "cse"); Student s2=new Student("Vinay ",146, "DS"); Student s3=new Student("Abhi", 103,"aiml"); s1.display();



s2.display();

s3.display();


}