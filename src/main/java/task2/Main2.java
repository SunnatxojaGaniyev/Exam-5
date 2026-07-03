package task2;

public class Main2 {

    public static void main(String[] args) {
        task2 lamb = (text) -> Integer.parseInt(text);
        int res = lamb.conventer("34");
        System.out.println("lamb natija: " + res);
        task2 ref = Main2::parseString;
        int res2 = ref.conventer("45");
        System.out.println("res natija: " + res2);
    }

    static int parseString(String text) {
        return Integer.parseInt(text);
    }

}
