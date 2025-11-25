import java.util.Scanner;

public class GradeEvaluater
{
  public static void main(String[]args) {
  int grade;
    Scanner sc = new Scanner(System.in);
    System.out.println("Please enter your grade");
    grade=sc.nextInt();
     if (grade<=40) {
     System.out.println("YOU ARE PASSED");}
    else if (grade>100) {
     System.out.println("error");}
    System.out.println("result");
    }
   
}