import java.util.Map;
import java.util.HashMap;

public class Ram {

    private final Map<Integer, String > data = new HashMap<>();

    // Constructors
    public Ram()
    {
        for(int i = 0; i < 4; i++)
        {
            data.put(i,"00000000");
        }
    }

    public Ram(int maxBytes)
    {
        for(int i = 0; i < maxBytes; i++)
        {
            data.put(i,"00000000");
        }
    }

    // Getters
    // Returns the data at specified address
    public String getData(int address)
    {
        return data.get(address);
    }

    // Setters
    // Loads the specified address with the new data
    public void loadRam(int address, String newData)
    {
        data.replace(address,newData);
    }

    // Methods
    public String toString(int index)
    {
        String output = "";

        for (int address : data.keySet())
        {
            output += "Ram (" + index + ") (address,data,binary): " + address + " , " + data.get(address) + " , " + Utils.binaryStringToByte(data.get((address))) + "\n";
        }

        return output;    }
}