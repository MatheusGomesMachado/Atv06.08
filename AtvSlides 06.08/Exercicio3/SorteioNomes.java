package Exercicio3;

import java.util.ArrayList;
import java.util.Random;

public class SorteioNomes {
    public static void main(String[] args) {

        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Carla");
        nomes.add("Diego");
        nomes.add("Fernanda");

        Random random = new Random();

        int indiceSorteado = random.nextInt(nomes.size());

        System.out.println("Nome sorteado: " + nomes.get(indiceSorteado));
    }
}
