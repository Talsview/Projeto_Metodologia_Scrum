package equipe_3;

import java.util.ArrayList;
import java.util.List;

import model.Produto;
import service.BuscaBinaria;

public class Mockup {

    public static List<Produto> gerarProdutos() {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto(1, "Arroz", 25.90));
        produtos.add(new Produto(2, "Feijao", 8.50));
        produtos.add(new Produto(3, "Macarrao", 5.75));
        produtos.add(new Produto(4, "Leite", 4.99));
        produtos.add(new Produto(5, "Cafe", 16.90));

        return produtos;
    }

    public static void executar() {
        List<Produto> produtos = gerarProdutos();

        Produto[] vetorProdutos = produtos.toArray(new Produto[0]);

        int idBuscado = 3;

        Produto encontrado = BuscaBinaria.buscaBinaria(vetorProdutos, idBuscado);

        if (encontrado != null) {
            System.out.println("Produto encontrado:");
            System.out.println("ID: " + encontrado.id);
            System.out.println("Nome: " + encontrado.nome);
            System.out.println("Preco: R$ " + encontrado.preco);
        } else {
            System.out.println("Produto nao encontrado.");
        }
    }
}