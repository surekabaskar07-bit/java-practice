public class Main{
public static void main(String[] args){
int a=3;
int b=7;
int c=7;
if(a>=b && a>=c){
System.out.println("Largest = "+a);
}
else if(b>=c && b>=a){
System.out.println("Largest = "+b);
}
else{
System.out.println("Largest = "+c);
}
}
}
