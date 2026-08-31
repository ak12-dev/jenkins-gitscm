public class test {
   public static void main(String[] args) {
       int a = 5, b = 7;
       int sum = a + b;
       System.out.println(a + " + " + b + " = " + sum);
      
       String text = "Welcome to Java";
       // From index 8 to end
       System.out.println(text.substring(8)); // Output: to Java
       // From index 0 to 7 (end index excluded)
       System.out.println(text.substring(0, 7)); // Output: Welcome
   
}
}
