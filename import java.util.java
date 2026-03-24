import java.util.Scanner;

public class DNAMatcher {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter DNA Sequence 1: ");
        String seq1 = sc.nextLine().toUpperCase();

        System.out.print("Enter DNA Sequence 2: ");
        String seq2 = sc.nextLine().toUpperCase();

        if (!isValidDNA(seq1) || !isValidDNA(seq2)) {
            System.out.println("Invalid DNA Sequence! Only A, T, G, C allowed.");
            return;
        }

        int minLength = Math.min(seq1.length(), seq2.length());
        int matchCount = 0;

        System.out.println("\nComparison:");

        for (int i = 0; i < minLength; i++) {
            if (seq1.charAt(i) == seq2.charAt(i)) {
                System.out.print("| ");
                matchCount++;
            } else {
                System.out.print("X ");
            }
        }

        double similarity = (double) matchCount / minLength * 100;

        System.out.println("\n\nSimilarity: " + similarity + "%");
    }

    public static boolean isValidDNA(String seq) {
        return seq.matches("[ATGC]+");
    }
}