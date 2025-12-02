public class StringsInJava{
    public static void main(String[] args) {
        /*
        //string creating methods
         int a = 5; //stores in stack memory
        String s1 = "Hello"; //string literal stores in heap memory (string pool)
        String s3 = "Hello";
        String s2 = new String("Hello");//using constructor

        System.out.println(s1 == s3); // same reference in pool
        System.out.println(s1==s2); // false different objects
        System.out.println(s1.equals(s2));// true(same content)
*/

        //string immutability

        String a = "Pritam Patil";
        a = a.toLowerCase();
        String b =a.toUpperCase();
        System.out.println(a);
        System.out.println(b);

        System.out.println(a.length()); // to find length of string
        System.out.println(a.charAt(6)); //find char at index
        System.out.println(a.substring(0, 5)); //print  substring 
        System.out.println(a.contains("tdam")); // find item contains in string 

        String newtext = a.replace("pritam","Hello");// replace string with other string
       System.out.println(newtext);



    }
}