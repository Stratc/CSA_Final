public class Utils {
    public static String byteToBinary(byte data) {

        return String.format("%8s", Integer.toBinaryString(data & 0xFF)).replace(' ', '0');
    }
}
