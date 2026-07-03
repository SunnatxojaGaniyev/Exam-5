package Nazariy;

public class Task5 {


        interface Converter {
            int conventer(String t);
        }

        public class Main {
            public static void main(String[] args) {
                Converter lamb = (text) -> Integer.parseInt(text);
                int res = lamb.conventer("123");
                System.out.println("natija: " + res);
            }
        }

}
