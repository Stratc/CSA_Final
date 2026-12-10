public class Utils {

    // Converts the byte given to a binary string
    public static String byteToBinary(byte data)
    {
        return String.format("%8s", Integer.toBinaryString(data & 0xFF)).replace(' ', '0');
    }

    // Checks if a string of bits is valid binary returns if so
    public static boolean isValidBinaryByte(String binary) {

        // Checks if its valid already or not
        if (binary == null || (binary.length() != 8 && binary.length() != 9))
        {
            return false;
        }

        for (int i = 0; i < binary.length(); i++) {

            char c = binary.charAt(i);

            // Allow underscore only between the two nibbles
            if (i == 4 && binary.length() == 9) {
                if (c != '_')
                {
                    return false;
                }
            }
            else if (c != '0' && c != '1') {
                return false;
            }
        }

        return true;
    }

    // Converts and returns the given binary string to a byte
    public static byte binaryStringToByte(String binary) {

        // Prevents any invalid binary from trying to be parsed
        if (!isValidBinaryByte(binary))
        {
            throw new IllegalArgumentException("Invalid binary byte: " + binary);
        }

        int value = 0;

        // Binary reads left to right so to multiply the accumulated value
        for (int i = 0; i < binary.length(); i++) {

            char c = binary.charAt(i);

            if (c == '_')
                continue;

            value = (value * 2) + (c == '1' ? 1 : 0);
        }

        return (byte) value;
    }

    // Removes the underscore from binary string
    public static String cleanBinaryString(String binary)
    {
        if(binary.contains("_") && isValidBinaryByte(binary))
        {
            return binary.substring(0,binary.indexOf("_")) + binary.substring(binary.indexOf("_") + 1);
        }

        return binary;
    }
}
