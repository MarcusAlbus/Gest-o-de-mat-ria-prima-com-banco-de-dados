package controller;

import model.service.materialService;

public class materialController {

    materialService service = new materialService();

    public boolean cadastrarMaterial(String nome,double peso,String fornecedor){
        return service.cadastrarMaterial(nome, peso, fornecedor);
    }
}
