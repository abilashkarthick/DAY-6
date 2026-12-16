import java.util.Scanner;
class NumberAnalysis {
static int fact(int n) {
if (n <= 1)
return 1;
return n * fact(n - 1);
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n = sc.nextInt(), t = n;
int sum = 0, rev = 0, count = 0, arm = 0;
while (t > 0) {
int d = t % 10;
sum += d;
rev = rev * 10 + d;
count++;
t /= 10;
}
t = n;
while (t > 0) {
int d = t % 10, p = 1;
for (int i = 0; i < count; i++)
p *= d;
arm += p;
t /= 10;
}
boolean prime = n > 1;
for (int i = 2; i <= n / i; i++)
if (n % i == 0)
prime = false;
System.out.println("===== NUMBER ANALYSIS =====");
System.out.println("Original Number: " + n);
System.out.println("Sum of Digits: " + sum);
System.out.println("Reverse Number: " + rev);
System.out.println("Digit Count: " + count);
System.out.println("Palindrome: " + (n == rev ? "Yes" : "No"));
System.out.println("Armstrong: " + (n == arm ? "Yes" : "No"));
System.out.println("Prime: " + (prime ? "Yes" : "No"));
System.out.println("Factorial of Digit Sum: " + fact(sum));
sc.close();
}
}