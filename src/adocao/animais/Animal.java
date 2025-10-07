package adocao.animais;

import java.util.List;

public class Animal implements InteracaoAnimal {
    private String nome;
    private String especie;
    private List<String> brinquedosFavoritos;
    private Pessoa adotadoPor;

    public Animal(String nome, String especie, List<String> brinquedosFavoritos) {
        this.nome = nome;
        this.especie = especie;
        this.brinquedosFavoritos = brinquedosFavoritos;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public List<String> getBrinquedosFavoritos() {
        return brinquedosFavoritos;
    }

    public Pessoa getAdotadoPor() {
        return adotadoPor;
    }

    public void setAdotadoPor(Pessoa adotadoPor) {
        this.adotadoPor = adotadoPor;
    }

    @Override
    public void mostrarBrinquedosFavoritos() {
        System.out.println(nome + " gosta de: " + String.join(", ", brinquedosFavoritos));
    }

    @Override
    public boolean podeSerAdotadoPor(Pessoa pessoa) {
       
        boolean ignoraOrdem = false;

        if (this.nome.equalsIgnoreCase("Loco")) {
            if (pessoa.getAnimaisAdotados().size() > 0) {
                ignoraOrdem = true;
            }
        }

   
        int pos = 0;
        for (String brinquedo : pessoa.getBrinquedos()) {
            if (brinquedo.equalsIgnoreCase(brinquedosFavoritos.get(pos))) {
                pos++;
                if (pos == brinquedosFavoritos.size()) {
                    return true; 
                    }
            } else if (ignoraOrdem && brinquedosFavoritos.contains(brinquedo)) {
    
                return true;
            }
        }

        return false;
    }

 
    public static void decidirAdocao(Animal animal, Pessoa p1, Pessoa p2) {
        boolean p1Pode = animal.podeSerAdotadoPor(p1);
        boolean p2Pode = animal.podeSerAdotadoPor(p2);

        System.out.println("\n🐾 " + animal.getNome() + " (" + animal.getEspecie() + "):");

        if (p1Pode && p2Pode) {
            if (animal.getEspecie().equalsIgnoreCase("gato")) {
                System.out.println("Ambos poderiam adotar, mas gatos não dividem brinquedos ");
                System.out.println("Ninguém fica com " + animal.getNome() + ".");
            } else {
                System.out.println("Ambos poderiam adotar, então " + animal.getNome() + " não vai com ninguém ");
            }
        } else if (p1Pode) {
            System.out.println(animal.getNome() + " foi adotado por " + p1.getNome() + "!");
            animal.setAdotadoPor(p1);
            p1.getAnimaisAdotados().add(animal);
        } else if (p2Pode) {
            System.out.println(animal.getNome() + " foi adotado por " + p2.getNome() + "!");
            animal.setAdotadoPor(p2);
            p2.getAnimaisAdotados().add(animal);
        } else {
            System.out.println("Ninguém pode adotar " + animal.getNome() + " ");
        }
    }

    @Override
    public String toString() {
        return nome + " (" + especie + ")";
    }
}
