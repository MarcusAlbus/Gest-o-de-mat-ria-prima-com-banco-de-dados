package model.service;

import model.repository.materialRepository;

public class materialService {

    materialRepository repository = new materialRepository();

    public boolean cadastrarMaterial(String nome, double peso, String fornecedor){
        pesoMinimo(peso);
        return repository.cadastrar(nome,peso,fornecedor);
    }

    public void pesoMinimo( double peso){
        if(peso < 1){
            throw new IllegalArgumentException("Material não atingiu o peso minímo");
        }
    }


}
