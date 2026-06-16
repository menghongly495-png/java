package stringpratice;

public class stringObject {
    
    //string vs stringbuffer vs stringbuilder
  // String object alone can not edit but other 2 can edite
    //string is datatype which use to hold value in form of sequences of charactor[a^-zA-Z0-9 + all special symbols]
       // + String Pbject here is Immutable.
    private static String code = "Java program";
    public static void main(String[]args){


        // sting buffer is also String object but it is able to mutat after we created.
        // string buffer object is mutable string

        StringBuffer stringBuffer = new StringBuffer("Hello");
        stringBuffer.append("Wold");
        System.out.println(stringBuffer);
        //stringbuilder is also string object in context but it is able to matate.
        //the defferent between stringbuilder vs stringbuffer 
        //stringbuffer is able to exist multi-thread env.

        StringBuilder greeStringBuilder = new StringBuilder("Welcome");
        greeStringBuilder.append(" to kirirom tenology");
        System.out.println("String builder");
        System.out.println(greeStringBuilder);

        //thread is a task that execute on a HW env

        //muti-thread is a collection of multi-thread a.ka multiple tasks that excute(run) parrarelly within a hardware inviroment.
        // ie you listen to music on spotify while write code on vs code.

    }
}


