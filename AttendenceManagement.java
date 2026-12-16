public class AttendenceManagement {
public static void main(String[]args){
Scanner sc = new Scanner(System.in);
int[] attendance = new int[5z];
for (int i=0;i<5;i++) {
System.out.print("enter attendance for student " + (i+1) + " :");
attendence[i] = sc.nextInt();
System.out.println("\n);
for (int i =0; i < 5;i++){
System.out.print("student"+(i+1)+":");
if(attendence[i] == 0){
System.out.println("present");
}else if (attendance[i]==0){
System.out.println("absent");
}
else{
System.out.println("invalid attendance");
}
}
sc.close();
}
}