package array;

public class ArrayDefinition {
    public static void main(String[] args) {
        short[] ages = new short[10];
        String[] surname = new String[100500];
        float[] prices = new float[40];
        String[] name = new String[4];
        name[0] = "g";
        name[1] = "t";
        name[2] = "y";
        name[3] = "u";
        for (int i = 0; i < name.length; i++) {
            System.out.println(name[i]);
        }
        System.out.println(surname.length + " " + ages.length + " " + prices.length);
    }
}
