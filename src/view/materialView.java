package view;

import controller.materialController;
import java.util.Scanner;

public class materialView {
    materialController controller = new materialController();
    boolean certo;

        Scanner scanner = new Scanner(System.in);
        public void exibirMenu(){
            do {
                System.out.print("Digite o nome do material: ");
                String nome = scanner.nextLine();

                System.out.print("Digite o peso do material em Kg: ");
                double peso = Double.parseDouble(scanner.nextLine());

                System.out.print("Digite o nome do fornecedor: ");
                String fornecedor = scanner.nextLine();
                try {
                    certo = controller.cadastrarMaterial(nome, peso, fornecedor);
                    System.out.println("Material cadastrado com sucesso!");
                } catch(IllegalArgumentException e) {
                    System.out.println(e);
                }
            }while (!certo);
        }
    }
