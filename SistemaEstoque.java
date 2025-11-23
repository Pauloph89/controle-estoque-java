
import java.util.Scanner;

public class SistemaEstoque {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Produto[] produtos = new Produto[100];
        int totalProdutos = 0;

        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Listar Produtos");
            System.out.println("3 - Filtrar por Categoria");
            System.out.println("4 - Ordenar por Nome");
            System.out.println("5 - Remover Produto");
            System.out.println("6 - Atualizar Preço");
            System.out.println("7 - Listagem com Subtotal por Categoria");
            System.out.println("8 - Ordenar por Categoria");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    totalProdutos = cadastrar(produtos, totalProdutos);
                    break;

                case 2:
                    ordenarPorCategoria(produtos, totalProdutos);
                    listar(produtos, totalProdutos);
                    break;


                case 3:
                    filtrarCategoria(produtos, totalProdutos);
                    break;

                case 4:
                    ordenarPorNome(produtos, totalProdutos);
                    break;

                case 5:
                    totalProdutos = remover(produtos, totalProdutos);
                    break;

                case 6:
                    atualizarPreco(produtos, totalProdutos);
                    break;

                case 7:
                    ordenarPorCategoria(produtos, totalProdutos);
                    listagemCompleta(produtos, totalProdutos);
                    break;

                case 8:
                    ordenarPorCategoria(produtos, totalProdutos);
                    break;

                case 0:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

    }

    // 1 — Cadastrar Produto
    public static int cadastrar(Produto[] lista, int total) {
        Produto p = new Produto();

        System.out.print("Nome: ");
        p.nomes = sc.nextLine();

        System.out.print("Quantidade em estoque: ");
        p.quantidades = sc.nextInt();
        sc.nextLine();

        System.out.print("Preço unitário: ");
        p.precos = sc.nextDouble();
        sc.nextLine();

        System.out.print("Categoria: ");
        p.categorias = sc.nextLine();

        System.out.print("Quantidade mínima: ");
        p.qtdMinima = sc.nextInt();
        sc.nextLine();

        lista[total] = p;
        System.out.println("Produto cadastrado!");
        return total + 1;
    }

    // 2 — Listar Produtos
    public static void listar(Produto[] lista, int total) {
        System.out.println("\n--- LISTAGEM ---");
        for (int i = 0; i < total; i++) {
            Produto p = lista[i];
            System.out.println((i + 1) + ") " + p.nomes
                    + " | " + p.categorias
                    + " | Qtd: " + p.quantidades
                    + " | R$ " + p.precos);
        }
    }

    // 3 — Filtrar Categoria
    public static void filtrarCategoria(Produto[] lista, int total) {
        System.out.print("Digite a categoria: ");
        String cat = sc.nextLine();

        System.out.println("\n--- FILTRAGEM ---");
        for (int i = 0; i < total; i++) {
            if (lista[i].categorias.equalsIgnoreCase(cat)) {
                Produto p = lista[i];
                System.out.println(p.nomes + " | Qtd: " + p.quantidades + " | R$ " + p.precos);
            }
        }
    }

    // 4 — Ordenar por Nome
    public static void ordenarPorNome(Produto[] lista, int total) {
        for (int i = 0; i < total - 1; i++) {
            for (int j = i + 1; j < total; j++) {
                if (lista[i].nomes.compareToIgnoreCase(lista[j].nomes) > 0) {
                    Produto aux = lista[i];
                    lista[i] = lista[j];
                    lista[j] = aux;
                }
            }
        }
        System.out.println("Ordenado com sucesso (por nome)!");
    }

    // 5 — Remover
    public static int remover(Produto[] lista, int total) {
        System.out.print("Digite o nome do produto para remover: ");
        String nome = sc.nextLine();

        for (int i = 0; i < total; i++) {
            if (lista[i].nomes.equalsIgnoreCase(nome)) {
                for (int j = i; j < total - 1; j++) {
                    lista[j] = lista[j + 1];
                }
                System.out.println("Produto removido!");
                return total - 1;
            }
        }

        System.out.println("Produto não encontrado!");
        return total;
    }

    // 6 — Atualizar Preço
    public static void atualizarPreco(Produto[] lista, int total) {
        System.out.print("Digite o nome do produto: ");
        String nome = sc.nextLine();

        for (int i = 0; i < total; i++) {
            if (lista[i].nomes.equalsIgnoreCase(nome)) {
                System.out.print("Novo preço: ");
                lista[i].precos = sc.nextDouble();
                sc.nextLine();
                System.out.println("Preço atualizado!");
                return;
            }
        }

        System.out.println("Produto não encontrado!");
    }

    // 8 — Ordenar por Categoria
    public static void ordenarPorCategoria(Produto[] lista, int total) {
        for (int i = 0; i < total - 1; i++) {
            for (int j = i + 1; j < total; j++) {
                if (lista[i].categorias.compareToIgnoreCase(lista[j].categorias) > 0) {
                    Produto aux = lista[i];
                    lista[i] = lista[j];
                    lista[j] = aux;
                }
            }
        }
        System.out.println("Ordenado com sucesso (por categoria)!");
    }

    // 7 — Listagem com Subtotal por Categoria (corrigida)
    public static void listagemCompleta(Produto[] lista, int total) {
        System.out.println("\n--- LISTAGEM POR CATEGORIA ---");

        double totalGeral = 0;

        String[] categoriasExibidas = new String[100];
        int totalCategoriasExibidas = 0;

        for (int i = 0; i < total; i++) {

            String categoriaAtual = lista[i].categorias;

            boolean jaExibida = false;

            for (int k = 0; k < totalCategoriasExibidas; k++) {
                if (categoriaAtual.equalsIgnoreCase(categoriasExibidas[k])) {
                    jaExibida = true;
                    break;
                }
            }

            if (jaExibida) {
                continue;
            }

            categoriasExibidas[totalCategoriasExibidas] = categoriaAtual;
            totalCategoriasExibidas++;

            System.out.println("\nCategoria: " + categoriaAtual);

            double subtotal = 0;

            for (int j = 0; j < total; j++) {
                if (lista[j].categorias.equalsIgnoreCase(categoriaAtual)) {
                    Produto p = lista[j];
                    double valor = p.quantidades * p.precos;
                    subtotal += valor;
                    totalGeral += valor;

                    System.out.println(" - " + p.nomes
                            + " | " + p.quantidades + " x R$ "
                            + p.precos + " = R$ " + valor);
                }
            }

            System.out.println("Subtotal da categoria: R$ " + subtotal);
        }

        System.out.printf("\nTOTAL GERAL: R$ %.2f\n", totalGeral);
    }

}
