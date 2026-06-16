public class rgbmerging {

    public static void main(String[] args) {
        
    int r=3; 
    int g=169;
    int b=244;
  // 8 bit
    // merging
    int rgb =(r<<16)|(g<<8) | b; //24bit
    System.out.println("Merged:"+rgb);
    System.out.println("RGB" + String.format("#%06X", rgb));
    }
}
