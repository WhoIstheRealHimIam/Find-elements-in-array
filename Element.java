import java.util.Scanner;

public class Element {

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);


        System.out.print("Enter the number to find: ");
        int d = scn.nextInt();

        System.out.print("Enter number of elements in array: ");
        int n = scn.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter the " + n + " elements of the array: ");


        for(int i = 0; i < n ; i++) {
           arr[i] = scn.nextInt();
        }

        int find114 = find(arr, d);

        System.out.println(" The number has been found on index : "+ find114);
    }

    public static int find(int[] arr,int d) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == d) {
                return i;
            }
        }
        return -1;
    }
}





        

    
