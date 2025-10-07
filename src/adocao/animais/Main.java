package adocao.animais;

import java.util.List;

public class Main {
    public static void main(String[] args) {


        Pessoa ana  = new Pessoa("Ana",  List.of("RATO", "BOLA", "LASER", "CAIXA", "NOVELO", "SKATE"));
        Pessoa joao = new Pessoa("João", List.of("BOLA", "LASER", "RATO", "CAIXA", "NOVELO", "SKATE"));


        Animal rex  = new Animal("Rex", "cão", List.of("RATO", "BOLA"));
        Animal mimi = new Animal("Mimi", "gato", List.of("BOLA", "LASER"));
        Animal fofo = new Animal("Fofo", "gato", List.of("BOLA", "RATO", "LASER"));
        Animal zero = new Animal("Zero", "gato", List.of("RATO", "BOLA"));
        Animal bola = new Animal("Bola", "cão", List.of("CAIXA", "NOVELO"));
        Animal bebe = new Animal("Bebe", "cão", List.of("LASER", "RATO", "BOLA"));
        Animal loco = new Animal("Loco", "jabuti", List.of("SKATE", "RATO"));

        Animal[] animais = {rex, mimi, fofo, zero, bola, bebe, loco};

        for (Animal animal : animais) {
            Animal.decidirAdocao(animal, ana, joao);
        }

 
        System.out.println("Animais adotados por Ana: ");
        for (Animal a : ana.getAnimaisAdotados()) {
            System.out.println("- " + a);
        }

        System.out.println("Animais adotados por João:");
        for (Animal a : joao.getAnimaisAdotados()) {
            System.out.println("- " + a);
        }
    }
}
