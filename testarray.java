import java.util.Scanner;

class testarray {
    public static void main(String[] args) {
        int s;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements in array: ");
        s = sc.nextInt();

        int[] arr = new int[s];

        System.out.println("Enter elements of the array:");
        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The elements of the array are:");
        for (int i = 0; i < s; i++) {
            System.out.println("Element " + (i + 1) + ": " + arr[i]);
        }
    }
}
