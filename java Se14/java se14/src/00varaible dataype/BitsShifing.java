public class BitsShifing {
    public static void main(String[]args){
        Integer red = 204;
        Integer green = 51;

        // Left bit shift == Multiplication of bit

        Integer shiftedRed = red <<2; //Bits : 11001100 00

        //204 * 2n = 204 * 4 = 816
        System.out.println(shiftedRed);

        //Right bit shifting == Division of Bits

        Integer rightShiftedInt= green >>3;// 000 0011 0011
        System.out.println(rightShiftedInt);
}
}