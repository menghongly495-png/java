public class BitMerging {

    public static void main(String[]args){
        //bit merging
        Integer a = 5;
        int b = 3;

        int merged = (a<<8 ) | b;
        System.out.println("merged:" + merged);

        //Extract it into a and b each stroring 8bit
        int aExtract = (merged>>8)& 0xFF;
        int bExtract = (merged& 0xFF);

        System.out.print("a:"+aExtract + "b:"+ bExtract);
    }
}