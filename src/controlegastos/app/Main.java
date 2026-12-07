package controlegastos.app;

import controlegastos.modelo.*;
import controlegastos.excecoes.*;
import controlegastos.servico.OperacoesConta;
import controlegastos.repositorio.Repositorio;
import java.util.Locale;

// Classe principal que demonstra as funcionalidades do sistema.
public class Main {
    public static void main(String[] args) {
        // Configura a exibição dos valores no padrão brasileiro.
        Locale.setDefault(Locale.forLanguageTag("pt-BR"));
        try {
            // O CPF é fictício. A conta começa com saldo zero.
            // 1. Criando o titular e a conta
            Titular titular = new Titular("Maria Souza", "000.000.000-00");
            Conta conta = new Conta(titular);
            // Inclusão: referência da interface aponta para uma Conta.
            OperacoesConta operacoes = conta;

            // Plano de contas: categorias de receitas e despesas.
            Categoria salarios = new Categoria("Salários", TipoDeTransacao.RECEITAS);
            Categoria honorarios = new Categoria("Honorários", TipoDeTransacao.RECEITAS);
            Categoria rendimentos = new Categoria("Rendimentos", TipoDeTransacao.RECEITAS);
            Categoria outrasReceitas = new Categoria("Outras receitas", TipoDeTransacao.RECEITAS);
            Categoria moradia = new Categoria("Moradia", TipoDeTransacao.DISPESAS);
            Categoria luz = new Categoria("Luz", TipoDeTransacao.DISPESAS);
            Categoria agua = new Categoria("Água", TipoDeTransacao.DISPESAS);
            Categoria comunicacoes = new Categoria("Comunicações", TipoDeTransacao.DISPESAS);
            Categoria alimentacao = new Categoria("Alimentação", TipoDeTransacao.DISPESAS);
            Categoria transporte = new Categoria("Transporte", TipoDeTransacao.DISPESAS);
            Categoria saude = new Categoria("Saúde", TipoDeTransacao.DISPESAS);
            Categoria educacao = new Categoria("Educação", TipoDeTransacao.DISPESAS);
            Categoria lazer = new Categoria("Lazer", TipoDeTransacao.DISPESAS);
            Categoria outrasDespesas = new Categoria("Outras despesas", TipoDeTransacao.DISPESAS);

            // Inclusão: Transacao representa Receita ou Despesa.
            // Coerção: os valores int são convertidos para double.
            // 2. Inserindo as cinco transações: criação dos objetos antes da inserção.
            // Receita 1
            Transacao t1 = new Receita("Empresa Alfa Ltda", "Salário", 3500, salarios);
            // Despesa 2
            Transacao t2 = new Despesa("Companhia de Energia", "Conta de luz", 180.50, luz);
            // Despesa 3
            Transacao t3 = new Despesa("Supermercado Bom Preço", "Compras", 650, alimentacao);
            // Receita 4
            Transacao t4 = new Receita("João Silva (cliente)", "Serviço", 800, honorarios);
            // Despesa 5
            Transacao t5 = new Despesa("Operadora Conecta", "Telefone", 119.90, comunicacoes);

            // Sobrescrita: Conta chama calcularEfeitoNoSaldo de cada subtipo.
            // Receita 1 será inserida primeiro, seguida das demais transações.
            operacoes.inserirTransacao(t1);
            operacoes.inserirTransacao(t2);
            operacoes.inserirTransacao(t3);
            operacoes.inserirTransacao(t4);
            operacoes.inserirTransacao(t5);
            // 3. Imprimindo o primeiro extrato
            operacoes.imprimirExtrato();

            // O repositório consulta a lista original, inclusive após alterações.
            Repositorio<Transacao> repositorio = new Repositorio<>(conta.getTransacoes());
            // 4. Atualizando a transacao 3
            operacoes.atualizarTransacao(t3.getId(), t3.getNome(), t3.getDescricao(),
                    700, t3.getData(), alimentacao);
            System.out.printf("Após atualização: R$ %.2f%n", operacoes.getSaldo());
            // 5. Removendo a transacao 4
            operacoes.removerTransacao(t4.getId());
            // 6. Imprimindo o extrato final
            operacoes.imprimirExtrato();
            // Sobrecarga: extrato completo e extrato por categoria.
            conta.imprimirExtrato(alimentacao);
            System.out.println("Consulta por ID: " + repositorio.buscarPorId(t3.getId()));

            // Cada teste captura sua exceção para o programa continuar.
            int aprovados = 0;
            // 7. Teste E1 - Saldo insuficiente
            try {
                operacoes.inserirTransacao(new Despesa("Concessionária Veloz", "Compra", 5000, transporte));
                System.out.println("E1 FALHOU: operação aceita.");
            } catch (SaldoInsuficienteException e) {
                System.out.println("E1 OK: " + e.getMessage()); aprovados++;
            } catch (ControleGastosException e) {
                System.out.println("E1 FALHOU: " + e.getMessage());
            }
            // 8. Teste E2 - Valor negativo
            try {
                operacoes.inserirTransacao(new Despesa("Padaria Pão Quente", "Compra", -50, alimentacao));
                System.out.println("E2 FALHOU: operação aceita.");
            } catch (ValorInvalidoException e) {
                System.out.println("E2 OK: " + e.getMessage()); aprovados++;
            } catch (ControleGastosException e) {
                System.out.println("E2 FALHOU: " + e.getMessage());
            }
            // 9. Teste E3 - Nome vazio
            try {
                operacoes.inserirTransacao(new Despesa("", "Compra", 20, alimentacao));
                System.out.println("E3 FALHOU: operação aceita.");
            } catch (NomeInvalidoOuNuloException e) {
                System.out.println("E3 OK: " + e.getMessage()); aprovados++;
            } catch (ControleGastosException e) {
                System.out.println("E3 FALHOU: " + e.getMessage());
            }
            // 10. Teste E4 - Categoria nula
            try {
                operacoes.inserirTransacao(new Despesa("Farmácia Vida", "Compra", 40, null));
                System.out.println("E4 FALHOU: operação aceita.");
            } catch (CategoriaNaoDefinidaException e) {
                System.out.println("E4 OK: " + e.getMessage()); aprovados++;
            } catch (ControleGastosException e) {
                System.out.println("E4 FALHOU: " + e.getMessage());
            }
            // 11. Teste E5 - Categoria incompatível
            try {
                operacoes.inserirTransacao(new Receita("Pagamento", "Receita", 100, luz));
                System.out.println("E5 FALHOU: operação aceita.");
            } catch (CategoriaNaoDefinidaException e) {
                System.out.println("E5 OK: " + e.getMessage()); aprovados++;
            } catch (ControleGastosException e) {
                System.out.println("E5 FALHOU: " + e.getMessage());
            }
            // 12. Teste E6 - Remoção com saldo insuficiente
            try {
                operacoes.removerTransacao(t1.getId());
                System.out.println("E6 FALHOU: operação aceita.");
            } catch (SaldoInsuficienteException e) {
                System.out.println("E6 OK: " + e.getMessage()); aprovados++;
            } catch (ControleGastosException e) {
                System.out.println("E6 FALHOU: " + e.getMessage());
            }
            // 13. Teste E7 - Atualização com saldo insuficiente
            try {
                operacoes.atualizarTransacao(t2.getId(), t2.getNome(), t2.getDescricao(),
                        9000, t2.getData(), luz);
                System.out.println("E7 FALHOU: operação aceita.");
            } catch (SaldoInsuficienteException e) {
                System.out.println("E7 OK: " + e.getMessage()); aprovados++;
            } catch (ControleGastosException e) {
                System.out.println("E7 FALHOU: " + e.getMessage());
            }

            operacoes.imprimirExtrato();
            // Tolerância para a comparação de valores double.
            // 14. Conferindo o saldo final
            boolean consistente = Math.abs(operacoes.getSaldo() - 2499.60) < 0.000001
                    && repositorio.listar().size() == 4
                    && repositorio.buscarPorId(t1.getId()) == t1
                    && repositorio.buscarPorId(t4.getId()) == null
                    && Math.abs(t2.getValor() - 180.50) < 0.000001
                    && Math.abs(t3.getValor() - 700) < 0.000001;
            System.out.printf("Testes aprovados: %d/7%n", aprovados);
            System.out.printf("Saldo esperado: R$ 2499,60 | Saldo obtido: R$ %.2f%n", operacoes.getSaldo());
            System.out.println("Consistência final: " + (consistente ? "OK" : "FALHOU"));
        } catch (ControleGastosException e) {
            System.out.println("Erro na demonstração: " + e.getMessage());
        }
    }
}
