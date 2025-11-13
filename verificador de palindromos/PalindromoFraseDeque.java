import java.text.Normalizer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class PalindromoFraseDeque {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase = sc.nextLine().toLowerCase();
        frase = Normalizer.normalize(frase, Normalizer.Form.NFD).replaceAll("[^a-z0-9]", "");

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : frase.toCharArray()) {
            deque.addLast(c);
        }

        boolean palindromo = true;

        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                palindromo = false;
                break;
            }
        }

        if (palindromo) System.out.println("É palíndromo");
        else System.out.println("Não é palíndromo");
    }
}

