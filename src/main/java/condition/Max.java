package condition;

public class Max {
    public static int max(int left, int right) {
        return  right > left ? right : left;

    }

    public static void main(String[] args) {

        System.out.println(max(2, 2));
    }
}
