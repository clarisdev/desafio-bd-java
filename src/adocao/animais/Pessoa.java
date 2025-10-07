package adocao.animais;

import java.util.ArrayList;
import java.util.List;

public class Pessoa {
    private String nome;
    private List<String> brinquedos;
    private List<Animal> animaisAdotados = new ArrayList<>();

    public Pessoa(String nome, List<String> brinquedos) {
        this.nome = nome;
        this.brinquedos = brinquedos;
    }

    public String getNome() {
        return nome;
    }

    public List<String> getBrinquedos() {
        return brinquedos;
    }

    public List<Animal> getAnimaisAdotados() {
        return animaisAdotados;
    }
}