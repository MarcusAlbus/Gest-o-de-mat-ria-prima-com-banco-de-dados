package model.repository;

import model.entity.material;

import java.util.HashMap;

public class materialRepository {

    static Integer id;
    HashMap<Integer, material> BancoDeMaterial = new HashMap<>();

    public boolean cadastrar(String nome,double peso ,String fornecedor){
        material material = new material(nome, peso, fornecedor);
        BancoDeMaterial.put(id, material);
        return true;
    }

}
