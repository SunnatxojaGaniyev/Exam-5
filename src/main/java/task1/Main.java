package task1;

public class Main {

    public static void main(String[] args) {
        int[] array = {2, 5, 4, 7, 1, 9};

        task1 juftShart = (num) -> num % 2 == 0;
        task1 toqShart = (num) -> num % 2 != 0;

        int juftSoni = hisobla(array, juftShart);
        int toqSoni = hisobla(array, toqShart);

        System.out.println("Juft sonlar soni: " + juftSoni);
        System.out.println("Toq sonlar soni: " + toqSoni);
    }

    static int hisobla(int[] array, task1 shart) {
        int count = 0;
        for (int num : array) {
            if (shart.t(num)) {
                count++;
            }
        }
        return count;
    }

}