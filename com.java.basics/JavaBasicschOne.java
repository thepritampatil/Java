public class JavaBasicschOne {
    public static void main(String[] args) {
        // System.out.println("Pritam patil");

        // byte a =12;
        // System.out.println("a = " + a);
        // boolean isAdult = false;
        // isAdult = true;
        // System.outprintln(isAdult);

        /* 
        System.out.println("Character Ranges :");
        System.out.println("-------------------------------");

        System.out.println("Minimum value : "+ (int)Character.MIN_VALUE);
       System.out.println("Maximum Value : " + (int)Character.MAX_VALUE);

       //COMMON ASCHII EXAMPLES (0 -127 range)

       System.out.println((char)10084);
*/
       //widening conversion implict  automatically done 
    //    by the java 

       byte byteValue = 10; // 1 byte //cup
       short shortValue = byteValue; // 2 byte //glasss
       int intValue = shortValue; // 4 byte // mug
       long longValue = intValue; // 8 byte // bucket
       float floatValue = longValue ;// 4 byte
       double doubleValue = floatValue; //8 bytes

       System.out.println("int : "+ intValue);
       System.out.println("long :"+  longValue);
       System.out.println("float :"+floatValue);
       System.out.println("double :"+doubleValue);
       System.out.println();


       // narrowing conversion explict conversion
       System.out.println("Narrowing conversion Example ");
       System.out.println("------------------------------------------------");

       double doubleValue1 = 123.456;
       float floatValue1 = (float) doubleValue1; // narrowing conversion from double to float
       long longValue1 = (long) floatValue1; // narrowing conversion from float to long
       int intValue1 = (int) longValue1; // narrowing conversion from long to int

    
   
       System.out.println("double :"+ doubleValue1);
       System.out.println("float :"+ floatValue1);
       System.out.println("long :"+ longValue1);
       System.out.println("int : "+ intValue1);
       System.out.println();










        

        

         

        



        


    }
    
}
