package br.com.alura.minhascompras.principal;

import br.com.alura.minhascompras.modelos.Cartao;
import br.com.alura.minhascompras.modelos.Produto;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class MinhasComprasMain {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Cartao cartao = new Cartao();
        List<Produto> produtos = new ArrayList<>();

        System.out.println("Digite o limite do cartao: ");
        cartao.setLimite(scanner.nextDouble());

        int menu = 1;
        while (menu != 0){
            Produto produto = new Produto();
            System.out.println("Digite o nome do produto:");
            produto.setNome(scanner.next());
            System.out.println("Digite preco do produto:");
            produto.setValor(scanner.nextDouble());

            if(cartao.getLimite() >= produto.getValor()){
                cartao.setLimite(cartao.getLimite() - produto.getValor());
                produtos.add(produto);
                System.out.println("Compra Aprovada!");
                System.out.println("Limite disponível: R$"+cartao.getLimite());
            } else {
                System.out.println("Limite insuficiente!");
                break;
            }

            System.out.println("0-Sair  1-continuar");
            menu = scanner.nextInt();
        }
        System.out.println("********************");
        System.out.println("COMPRAS REALIZADAS:");

        produtos.sort(Comparator.comparing(Produto::getValor));
        produtos.forEach(System.out::println);

        System.out.println("********************");
        System.out.println("Limite disponível no cartao: R$"+cartao.getLimite());
    }
}
