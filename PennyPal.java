import java.util.*;

public class PennyPal {

    static Scanner sc = new Scanner(System.in);

    static String[] id = new String[100];
    static String[] description = new String[100];
    static long[] amount = new long[100];

    static int count = 0;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== PENNYPAL =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Find Two Expenses for Target Budget");
            System.out.println("4. Reverse Transaction Reference");
            System.out.println("5. Check Palindrome Transaction Code");
            System.out.println("6. Find Closest Expense Pair");
            System.out.println("7. Remove Duplicate Transaction IDs");
            System.out.println("8. Move Zero Expenses to End");
            System.out.println("9. Remove Cancelled Expense");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            while (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                System.out.print("Enter your choice: ");
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    findPair();
                    break;
                case 4:
                    reverseReference();
                    break;
                case 5:
                    checkPalindrome();
                    break;
                case 6:
                    closestPair();
                    break;
                case 7:
                    removeDuplicates();
                    break;
                case 8:
                    moveZeros();
                    break;
                case 9:
                    removeExpense();
                    break;
                case 10:
                    System.out.println("Thank you for using PennyPal!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 10);
    }

    static void addExpense() {

        if (count == 100) {
            System.out.println("Expense list is full.");
            return;
        }

        System.out.print("Enter transaction ID: ");
        String newId = sc.nextLine().trim();

        if (newId.isEmpty()) {
            System.out.println("Transaction ID cannot be empty.");
            return;
        }

        

        System.out.print("Enter description: ");
        String newDescription = sc.nextLine().trim();

        if (newDescription.isEmpty()) {
            System.out.println("Description cannot be empty.");
            return;
        }

        System.out.print("Enter amount: ");
        while (!sc.hasNextLong()) {
            System.out.println("Please enter a valid amount.");
            sc.nextLine();
            System.out.print("Enter amount: ");
        }
        long newAmount = sc.nextLong();
        sc.nextLine();

        if (newAmount < 0) {
            System.out.println("Amount cannot be negative.");
            return;
        }

        id[count] = newId;
        description[count] = newDescription;
        amount[count] = newAmount;
        count++;

        System.out.println("Expense added successfully.");
    }

    static void viewExpenses() {

        if (count == 0) {
            System.out.println("No expenses available.");
            return;
        }

        System.out.println("\nID\t\tDescription\t\tAmount");

        for (int i = 0; i < count; i++) {
            System.out.println(id[i] + "\t\t" + description[i] + "\t\t" + amount[i]);
        }
    }

    static void findPair() {

        if (count < 2) {
            System.out.println("Add at least two expenses first.");
            return;
        }

        System.out.print("Enter target budget: ");
        while (!sc.hasNextLong()) {
            System.out.println("Please enter a valid amount.");
            sc.nextLine();
            System.out.print("Enter target budget: ");
        }
        long target = sc.nextLong();
        sc.nextLine();

        long[] temp = new long[count];

        for (int i = 0; i < count; i++) {
            temp[i] = amount[i];
        }

        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (temp[i] > temp[j]) {
                    long t = temp[i];
                    temp[i] = temp[j];
                    temp[j] = t;
                }
            }
        }

        int left = 0;
        int right = count - 1;
        boolean found = false;

        while (left < right) {

            long sum = temp[left] + temp[right];

            if (sum == target) {
                System.out.println("Pair found: " + temp[left] + " and " + temp[right]);
                found = true;
                break;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        if (!found) {
            System.out.println("No pair found for the target budget.");
        }
    }

    static void reverseReference() {

        System.out.print("Enter transaction reference: ");
        String ref = sc.nextLine();

        String[] letters = ref.split(" ");

        int left = 0;
        int right = letters.length - 1;

        while (left < right) {
            String temp = letters[left];
            letters[left] = letters[right];
            letters[right] = temp;

            left++;
            right--;
        }
        for(int i=0;i<letters.length;i++){
            System.out.print(letters[i]+" ");
        }
        //System.out.println("Reversed reference: " + new String(letters));
    }

    static void checkPalindrome() {

        System.out.print("Enter transaction code: ");
        String code = sc.nextLine();

        int left = 0;
        int right = code.length() - 1;
        boolean palindrome = true;

        while (left < right) {

            char first = Character.toLowerCase(code.charAt(left));
            char last = Character.toLowerCase(code.charAt(right));

            if (first != last) {
                palindrome = false;
                break;
            }

            left++;
            right--;
        }

        if (palindrome) {
            System.out.println("The transaction code is a palindrome.");
        } else {
            System.out.println("The transaction code is not a palindrome.");
        }
    }

    static void closestPair() {

        if (count < 2) {
            System.out.println("Add at least two expenses first.");
            return;
        }

        System.out.print("Enter target amount: ");
        while (!sc.hasNextLong()) {
            System.out.println("Please enter a valid amount.");
            sc.nextLine();
            System.out.print("Enter target amount: ");
        }
        long target = sc.nextLong();
        sc.nextLine();

        long[] temp = new long[count];
        int[] position = new int[count];

        for (int i = 0; i < count; i++) {
            temp[i] = amount[i];
            position[i] = i;
        }

        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (temp[i] > temp[j]) {
                    long t = temp[i];
                    temp[i] = temp[j];
                    temp[j] = t;

                    int p = position[i];
                    position[i] = position[j];
                    position[j] = p;
                }
            }
        }

        int left = 0;
        int right = count - 1;

        long bestDifference = Long.MAX_VALUE;
        int bestLeft = 0;
        int bestRight = count - 1;

        while (left < right) {

            long sum = temp[left] + temp[right];
            long difference = Math.abs(target - sum);

            if (difference < bestDifference) {
                bestDifference = difference;
                bestLeft = left;
                bestRight = right;
            }

            if (sum == target) {
                break;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        int first = position[bestLeft];
        int second = position[bestRight];

        System.out.println("Closest pair:");
        System.out.println(id[first] + " - " + description[first] + " - " + amount[first]);
        System.out.println(id[second] + " - " + description[second] + " - " + amount[second]);
        System.out.println("Difference from target: " + bestDifference);
    }

    static void removeDuplicates() {

        if (count < 2) {
            System.out.println("Not enough expenses to check duplicates.");
            return;
        }

        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (id[i].compareToIgnoreCase(id[j]) > 0) {
                    String tempId = id[i];
                    id[i] = id[j];
                    id[j] = tempId;

                    String tempDescription = description[i];
                    description[i] = description[j];
                    description[j] = tempDescription;

                    long tempAmount = amount[i];
                    amount[i] = amount[j];
                    amount[j] = tempAmount;
                }
            }
        }

        int slow = 0;

        for (int fast = 1; fast < count; fast++) {

            if (!id[fast].equalsIgnoreCase(id[slow])) {
                slow++;

                id[slow] = id[fast];
                description[slow] = description[fast];
                amount[slow] = amount[fast];
            }
        }

        int oldCount = count;
        count = slow + 1;

        System.out.println((oldCount - count) + " duplicate expense(s) removed.");
    }

    static void moveZeros() {

        int slow = 0;

        for (int fast = 0; fast < count; fast++) {

            if (amount[fast] != 0) {

                String tempId = id[slow];
                id[slow] = id[fast];
                id[fast] = tempId;

                String tempDescription = description[slow];
                description[slow] = description[fast];
                description[fast] = tempDescription;

                long tempAmount = amount[slow];
                amount[slow] = amount[fast];
                amount[fast] = tempAmount;

                slow++;
            }
        }

        System.out.println("Zero-value expenses moved to the end.");
    }

    static void removeExpense() {

        if (count == 0) {
            System.out.println("No expenses available.");
            return;
        }

        System.out.print("Enter cancelled transaction ID: ");
        String removeId = sc.nextLine().trim();

        int found = -1;

        for (int i = 0; i < count; i++) {
            if (id[i].equalsIgnoreCase(removeId)) {
                found = i;
                break;
            }
        }

        if (found == -1) {
            System.out.println("Transaction ID not found.");
            return;
        }

        int slow = found;
        int fast = found + 1;

        while (fast < count) {
            id[slow] = id[fast];
            description[slow] = description[fast];
            amount[slow] = amount[fast];

            slow++;
            fast++;
        }

        count--;

        System.out.println("Cancelled expense removed successfully.");
    }

}
