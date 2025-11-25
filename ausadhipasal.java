import java.util.*;
public class ausadhipasal
{
            public static void main(String args[]){
    String name;
    String medicinename;
    int price;
    int dose;
    int stock;
    Scanner sc = new Scanner(System.in);
    System.out.println("please enter your name:");
    name=sc.next();
    sc.nextLine();//clears the buffer 
    System.out.println("please enter your desired medicine:");
    medicinename=sc.next();
    System.out.println("please enter your medicine price:");
    price=sc.nextInt();
    System.out.println("please enter your desired medicine dose:");
    dose=sc.nextInt();
    if (dose>500){ 
            System.out.println("Sorry this medicine cannot be prescribed");  
    } else {System.out.println("the prescription is ready");
            System.out.println("full name:" + name);
            System.out.println("medicine name:" + medicinename);
}
}   
}