import java.util.Scanner;

public class ProofViewer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Proof Techniques");
        System.out.println("1. Direct Proof");
        System.out.println("2. Contradiction");
        System.out.println("3. Contraposition");
        System.out.println("4. Induction");
        System.out.print("Choose a number: ");

        int choice = sc.nextInt();

        System.out.println();

        switch (choice) {
            case 1:
                System.out.println("Direct Proof:");
                System.out.println("Assume p is true, then prove q.");
                break;

            case 2:
                System.out.println("Contradiction:");
                System.out.println("Assume the opposite is true, then find contradiction.");
                break;

            case 3:
                System.out.println("Contraposition:");
                System.out.println("Prove if not q, then not p.");
                break;

            case 4:
                System.out.println("Induction:");
                System.out.println("Use base case and inductive step.");
                break;

            default:
                System.out.println("Invalid choice.");
        }

        sc.close();
    }
}
