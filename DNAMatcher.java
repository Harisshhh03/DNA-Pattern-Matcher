import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class DNAMatcher {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n=====================================");
            System.out.println("      DNA ANALYSIS SYSTEM");
            System.out.println("=====================================");
            System.out.println("1. Compare DNA Sequences");
            System.out.println("2. Calculate GC Content");
            System.out.println("3. Reverse DNA Sequence");
            System.out.println("4. Save Result to File");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    compareDNASequences();
                    break;
                case 2:
                    calculateGCContent();
                    break;
                case 3:
                    reverseDNA();
                    break;
                case 4:
                    saveToFile();
                    break;
                case 5:
                    System.out.println("Exiting program... 👋");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // ================= VALIDATION =================
    public static boolean isValidDNA(String seq) {
        if (seq.length() == 0) return false;

        for (char c : seq.toCharArray()) {
            if (c != 'A' && c != 'T' && c != 'G' && c != 'C') {
                return false;
            }
        }
        return true;
    }

    // ================= COMPARE =================
    public static void compareDNASequences() {
        System.out.print("\nEnter DNA Sequence 1: ");
        String seq1 = sc.nextLine().toUpperCase().trim();

        System.out.print("Enter DNA Sequence 2: ");
        String seq2 = sc.nextLine().toUpperCase().trim();

        if (!isValidDNA(seq1) || !isValidDNA(seq2)) {
            System.out.println("❌ Invalid DNA input!");
            return;
        }

        int minLength = Math.min(seq1.length(), seq2.length());
        int matchCount = 0;

        System.out.println("\n🔍 Comparison Result:");
        System.out.println("Seq1: " + seq1);
        System.out.println("Seq2: " + seq2);

        System.out.print("     ");

        for (int i = 0; i < minLength; i++) {
            if (seq1.charAt(i) == seq2.charAt(i)) {
                System.out.print("| ");
                matchCount++;
            } else {
                System.out.print("X ");
            }
        }

        System.out.println();

        double similarity = (double) matchCount / minLength * 100;

        System.out.printf("Similarity: %.2f%%\n", similarity);

        showMismatchPositions(seq1, seq2, minLength);
    }

    // ================= MISMATCH =================
    public static void showMismatchPositions(String s1, String s2, int len) {
        System.out.println("\nMismatch Positions:");
        boolean found = false;

        for (int i = 0; i < len; i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                System.out.println("Position " + (i + 1) +
                        ": " + s1.charAt(i) + " ≠ " + s2.charAt(i));
                found = true;
            }
        }

        if (!found) {
            System.out.println("Perfect match 🎉");
        }
    }

    // ================= GC CONTENT =================
    public static void calculateGCContent() {
        System.out.print("\nEnter DNA Sequence: ");
        String seq = sc.nextLine().toUpperCase().trim();

        if (!isValidDNA(seq)) {
            System.out.println("❌ Invalid DNA!");
            return;
        }

        int count = 0;

        for (char c : seq.toCharArray()) {
            if (c == 'G' || c == 'C') count++;
        }

        double gc = (double) count / seq.length() * 100;

        System.out.printf("GC Content: %.2f%%\n", gc);
    }

    // ================= REVERSE =================
    public static void reverseDNA() {
        System.out.print("\nEnter DNA Sequence: ");
        String seq = sc.nextLine().toUpperCase().trim();

        if (!isValidDNA(seq)) {
            System.out.println("❌ Invalid DNA!");
            return;
        }

        String reversed = "";

        for (int i = seq.length() - 1; i >= 0; i--) {
            reversed += seq.charAt(i);
        }

        System.out.println("Reversed DNA: " + reversed);
    }

    // ================= SAVE TO FILE =================
    public static void saveToFile() {
        System.out.print("\nEnter DNA Sequence to save: ");
        String seq = sc.nextLine().toUpperCase().trim();

        if (!isValidDNA(seq)) {
            System.out.println("❌ Invalid DNA!");
            return;
        }

        try {
            FileWriter writer = new FileWriter("dna_output.txt", true);
            writer.write("Saved DNA: " + seq + "\n");
            writer.close();

            System.out.println("✅ Saved to dna_output.txt");
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }
}