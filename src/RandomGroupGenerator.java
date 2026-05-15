
import java.util.Random;

public class RandomGroupGenerator {
    public static void main(String[] args) {

        String colorReset = "\u001B[0m";
        String colorRed = "\u001B[31m";
        String colorBlue = "\u001B[34m";
        String[][] groups = {
                { "Abdul Wasay", "Asaad Nadeem", "Mubeen Zafar" },
                { "Ahmad Albash Zia", "Asra", "Eshal Naeem Raja" },
                { "Talal Munir", "Zeeshan Qureshi", "Abdul Moiz" },
                { "Hanan Ahmed", "Dawood Shabbir", "Fizza Aamer", "Mehreen Mitha" },
                { "Manahil Aimen", "Hamza Mukhtiar", "Anas Ali" },
                { "Iman Fatima", "M.Haris Amanat", "M.Soban Raza" },
                { "Asma Ahmad", "Aiza Shahzadi", "Anqa Rani", "Eman Bibi" },
                { "Ayaan Ali Khan", "Hamza Sajid", "Ifra" },
                { "Saif Tariq", "Afrasayab Saeed", "Hamza Asif" },
                { "Syed Saifullah Imam", "Rubab Zahra", "Nimra Nadeem" },
                { "Majid", "Hamza Bin Amjad", "Anas Khan", "Aqa Noori" },
                { "Hiba Arif", "Inshirah Hussain", "Maria Aali" },
                { "Abbas", "Alveena naz", "Lavizah Gul", "Mahnoor Majid" },
                { "Rabbia Munir", "Syeda Urwah Nisar", "Taha Umer" },
                { "AbdurRaffih", "Masroor Gul", "FarhanUllah" },
                { "Abrar Ali", "Hassan Rehman", "Awais Zaib", "Moiz Hassan" },
                { "Muzammil Jamil", "Asfand Arif" }
        };
        Random random = new Random();

        int[] luckyGroupNumbers = new int[4];
        for (int i = 0; i < luckyGroupNumbers.length; i++) {
            int num;
            do {
                num = random.nextInt(0, 18); // Generate a random number between 1 and 17
            } while (contains(luckyGroupNumbers, num));// make sure the number is unique
            luckyGroupNumbers[i] = num;
        }

        System.out.println("Lucky Groups:");
        for (int number : luckyGroupNumbers) {
            System.out.println(colorRed + "Group " + number + ": " + colorReset);
            System.out.println(colorBlue + "Members: " + String.join(", ", groups[number - 1]) + colorReset);
        }
    }

    // Helper method to check if an array contains a specific value
    private static boolean contains(int[] array, int value) {

        for (int num : array) {
            if (num == value) {
                return true;
            }
        }
        return false;
    }
}
