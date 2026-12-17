package com.gabriel_vf;

import java.lang.StackWalker.Option;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import javax.naming.OperationNotSupportedException;
import javax.xml.crypto.Data;

import com.gabriel_vf.Exceptions.TarefaInvalidaException;
import com.gabriel_vf.Facade.BemFacade;
import com.gabriel_vf.Facade.PrestadorFacade;
import com.gabriel_vf.Facade.TarefaFacade;
import com.gabriel_vf.Models.Bem;
import com.gabriel_vf.Models.Prestador;
import com.gabriel_vf.Models.StatusVencimento;
import com.gabriel_vf.Models.Tarefa;
import com.gabriel_vf.Models.Tarefa.Builder;
import com.gabriel_vf.Strategy.VencimentoPorTempo;
import com.gabriel_vf.Strategy.VencimentoPorUnidade;
import com.gabriel_vf.Strategy.VencimentoStrategy;
import com.gabriel_vf.Strategy.VencimentoStrategy.UltimaManutencao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@SuppressWarnings("unused")

public class Main {
    private static final PrestadorFacade prestadorFacade = new PrestadorFacade();
    private static final TarefaFacade tarefaFacade = new TarefaFacade();
    private static final BemFacade bemFacade = new BemFacade();
    private static final EntityManager em = DatabaseConnection.getEntityManager();

    private static Bem bem = new Bem();
    private static Tarefa tarefa = new Tarefa();
    private static Prestador prestador = new Prestador();

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws TarefaInvalidaException {
        System.out.println("Bem-vindo ao Zelo!");

        boolean continuar = true;
        while (continuar) {
            exibirMenuPrincipal();
            int opcao = lerInt();

            switch (opcao) {
                case 1 -> menuBensETarefas();
                case 2 -> registrarManutencao();
                case 3 -> exibirPainelPendencias();
                case 4 -> menuPrestadores();
                case 5 -> menuFavoritos();
                case 0 -> continuar = false;
                default -> System.out.println("Opção inválida.");
            }
        }

        System.out.println("Até logo!");
        scanner.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("""

                === ZELO ===
                1. Bens e tarefas de manutenção
                2. Registrar manutenção realizada
                3. Painel de pendências
                4. Buscar prestadores
                5. Favoritos
                0. Sair
                """);
    }

    private static void menuBensETarefas() throws TarefaInvalidaException {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("""

                    === BENS E TAREFAS ===
                    1. Cadastrar bem
                    2. Listar bens
                    3. Cadastrar tarefa de manutenção
                    0. Voltar
                    """);

            switch (lerInt()) {
                case 1 -> cadastrarBem();
                case 2 -> listarBens();
                case 3 -> cadastrarTarefa();
                case 0 -> voltar = true;
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarBem() {
        System.out.println("""

                === CADASTRAR BEM ===
                1. Carro
                2. Casa ou outro bem
                0. Cancelar
                """);

        int tipo = lerInt();

        switch (tipo) {
            case 1 -> {
                bem = new Bem();
                System.out.println("Informe nome ou identificação do carro:");
                bem.setNome(lerTexto());
                System.out.println("Informe a placa:");
                bem.setPlaca(lerTexto());
                DatabaseConnection.save(bem);

            }
            case 2 -> {
                bem = new Bem();
                System.out.println("Informe o nome do bem:");
                bem.setNome(lerTexto());
                System.out.println("Informe o local:");
                bem.setLocal(lerTexto());

                DatabaseConnection.save(bem);
            }
            case 0 -> System.out.println("Cadastro cancelado.");
            default -> System.out.println("Opção inválida.");
        }
    }

    private static void cadastrarTarefa() throws TarefaInvalidaException {
        System.out.println("Informe o bem ao qual a tarefa pertence:");
        listarBens();
        tarefa.setBem(em.find(Bem.class, lerInt()));

        if (tarefa.getBem() == null) {
            throw new TarefaInvalidaException("Não foi possível atribuir tarefa ao bem");
        }

        System.out.println("""
                Tipo de periodicidade:
                1. Por tempo
                2. Por quilometragem/unidade
                3. Por tempo e quilometragem/unidade
                """);

        int tipoRegra = lerInt();

        System.out.println("Informe o nome da tarefa:");
        tarefa.setNome(lerTexto());

        switch (tipoRegra) {
            case 1 -> {
                System.out.println("Informe o intervalo em dias:");
                tarefa.setRegraDias(lerInt());
                System.out.println("Informe a data de vencimento em formato yyyy-mm-dd");
                tarefa.setDataVencimento(LocalDate.parse(lerTexto()));
            }
            case 2 -> {
                System.out.println("Informe o nome da unidade usada:");
                tarefa.setNomeUnidade(lerTexto());
                System.out.println("Insira o valor da unidade atual");
                tarefa.setUnidade(lerDoubleOpcional());
                System.out.println("Insira o valor da regra de vencimento");
                tarefa.setRegraUnidade(lerDouble());
                System.out.println("Insira o valor de vencimento atual da unidade: ");
                tarefa.setVencimentoUnidade(lerDouble());
                // if(tarefa.getVencimentoUnidade() == null) {
                // try {
                // System.out.println("Valor atual de vencimento: " +
                // tarefa.getVencimentoUnidade());
                // tarefa.updateVencimentoUnidade();
                // System.out.println("Valor de vencimento após update: " +
                // tarefa.getVencimentoUnidade());

                // } catch (OperationNotSupportedException e) {
                // System.err.println("Erro ao fazer update do valor de vencimento");
                // e.printStackTrace();
                // }
                // }
            }
            case 3 -> {
                System.out.println("Informe o intervalo em dias:");
                tarefa.setRegraDias(lerInt());
                System.out.println("Informe a data de vencimento em formato yyyy-mm-dd");
                tarefa.setDataVencimento(LocalDate.parse(lerTexto()));

                System.out.println("Informe o nome da unidade usada:");
                tarefa.setNomeUnidade(lerTexto());
                System.out.println("Insira o valor da unidade atual");
                tarefa.setUnidade(lerDoubleOpcional());
                System.out.println("Insira o valor da regra de vencimento");
                tarefa.setRegraUnidade(lerDouble());
                System.out.println("Insira o valor de vencimento atual da unidade: ");
                tarefa.setVencimentoUnidade(lerDoubleOpcional());
                // if(tarefa.getVencimentoUnidade() == null) {
                // try {
                // System.out.println("Valor atual de vencimento: " +
                // tarefa.getVencimentoUnidade());
                // tarefa.updateVencimentoUnidade();
                // System.out.println("Valor de vencimento após update: " +
                // tarefa.getVencimentoUnidade());

                // } catch (OperationNotSupportedException e) {
                // System.err.println("Erro ao fazer update do valor de vencimento");
                // e.printStackTrace();
                // }
                // }
            }
            default -> {
                System.out.println("Tipo de periodicidade inválido.");
                return;
            }
        }

        DatabaseConnection.save(tarefa);
    }

    private static void listarTarefas() {
        List<Tarefa> tarefas = new ArrayList<>();
        tarefas = tarefaFacade.getAll();
        for (int i = 0; i < tarefas.size(); i++) {
            System.out.println("Tarefa [" + tarefas.get(i).getId() + "] -> " + tarefas.get(i).getNome());
        }
    }

    private static void registrarManutencao() {
        System.out.println("Informe a tarefa realizada:");
        listarTarefas();
        tarefa = new Tarefa();
        tarefa = tarefaFacade.find(lerInt());
        try {
            tarefa.updateDataVencimento();
            tarefa.updateVencimentoUnidade();
            DatabaseConnection.save(tarefa);
        } catch (OperationNotSupportedException e) {
            e.printStackTrace();
        }
    }

    private static void exibirPainelPendencias() throws TarefaInvalidaException {
        System.out.println("\n=== PAINEL DE PENDÊNCIAS (" + LocalDate.now() + ") ===");
        System.out.println("Ordenação: VENCIDA → PRÓXIMA → EM DIA\n");

        List<Tarefa> tarefas = tarefaFacade.getAll();

        for (Tarefa t : tarefas) {
            if (t.avaliar() == StatusVencimento.VENCIDO) {
                tarefaFacade.apresentarTarefa(t);
            }
        }

        for (Tarefa t : tarefas) {
            if (t.avaliar() == StatusVencimento.PROXIMA) {
                tarefaFacade.apresentarTarefa(t);
            }
        }

        for (Tarefa t : tarefas) {
            if (t.avaliar() == StatusVencimento.EM_DIA) {
                tarefaFacade.apresentarTarefa(t);
            }
        }

        System.out.println("Pressione Enter para voltar.");
        lerTexto();
    }

    private static void menuPrestadores() {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("""

                    === PRESTADORES ===
                    1. Cadastrar prestador
                    2. Buscar prestadores próximos
                    3. Pesquisar prestadores com filtros
                    4. Listar prestadores
                    0. Voltar
                    """);

            switch (lerInt()) {
                case 1 -> cadastrarPrestador();
                case 2 -> buscarPrestadoresProximos();
                case 3 -> pesquisarPrestadores();
                case 4 -> listarPrestadores();
                case 0 -> voltar = true;
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void cadastrarPrestador() {
        prestador = new Prestador();
        System.out.println("Nome:");
        prestador.setNome(lerTexto());
        System.out.println("Categoria:");
        prestador.setCategoria(lerTexto());
        System.out.println("Telefone:");
        prestador.setTelefone(lerTexto());
        System.out.println("Latitude:");
        prestador.setLatitude(lerDoubleOpcional());
        System.out.println("Longitude:");
        prestador.setLongitude(lerDoubleOpcional());
        System.out.println("Nota:");
        prestador.setNota(lerDoubleOpcional());
        System.out.println("Favoritar? (enter se não): ");
        prestador.setFavorito(lerTexto() != null);

        DatabaseConnection.save(prestador);
    }

    private static void buscarPrestadoresProximos() {
        System.out.println("Raio máximo em km:");
        List<Prestador> encontrados = prestadorFacade.getPrestadoresProximos((double) lerInt());

        for (int i = 0; i < encontrados.size(); i++) {
            System.out.println(" > Prestador[ " + encontrados.get(i).getId() + "]: " + encontrados.get(i).getNome());
        }
    }

    private static void pesquisarPrestadores() {
        String sql = " WHERE nota > -1";
        String notaMinima = "0";
        Double distanciaMaxima;
        String texto;
        System.out.println("Nome (opcional; Enter para ignorar):");
        texto = lerTexto();
        if (texto != null && !texto.isEmpty()) {
            sql += " AND nome = " + texto;
            texto = null;
        }
        System.out.println("Categoria (opcional; Enter para ignorar):");
        texto = lerTexto();
        if (texto != null && !texto.isEmpty()) {
            sql += " AND categoria = " + texto;
            texto = null;
        }
        System.out.println("Nota mínima (opcional; Enter para ignorar):");
        texto = lerTexto();
        if (texto != null && !texto.isEmpty()) {
            sql += " AND nota >= " + texto;
            texto = null;
        }
        if (notaMinima == null || notaMinima.isEmpty()) {
            notaMinima = "0";
        }
        System.out.println("Raio máximo em km (opcional):");
        distanciaMaxima = lerDoubleOpcional();

        System.out.println("""
                Ordenar resultados por:
                1. Distância
                2. Nota
                """);
        int ordenacao = lerInt();

        List<Prestador> encontrados = em.createNativeQuery("SELECT * FROM prestador" + sql, Prestador.class).getResultList();
        if (ordenacao == 1) {
            encontrados.sort(Comparator.comparingDouble(Prestador::calcularDistancia));
        } else {
            encontrados.sort(Comparator.comparingDouble(Prestador::getNota));
        }

        if (distanciaMaxima == null) {
            distanciaMaxima = 10000.1;
        }

        for (Prestador p : encontrados) {
            if (p.calcularDistancia() != null && p.calcularDistancia() > distanciaMaxima) {
                encontrados.remove(p);
            }
        }

        for (int i = 0; i < encontrados.size(); i++) {
            System.out.println(" > Prestador[" + encontrados.get(i).getId() + "]: " + encontrados.get(i).getNome());
        }
    }

    private static void listarPrestadores() {
        prestadorFacade.listar();
    }

    private static void listarBens() {
        bemFacade.listar();
    }

    private static void menuFavoritos() {
        boolean voltar = false;

        while (!voltar) {
            System.out.println("""

                    === FAVORITOS ===
                    1. Favoritar prestador
                    2. Desfavoritar prestador
                    3. Listar favoritos
                    4. Desfazer última ação
                    0. Voltar
                    """);

            switch (lerInt()) {
                case 1 -> alterarFavorito(true);
                case 2 -> alterarFavorito(false);
                case 3 -> listarFavoritos();
                case 4 -> desfazerAcaoFavoritar();
                case 0 -> voltar = true;
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void alterarFavorito(boolean valor) {
        System.out.println("Informe o nome ou identificador do prestador:");
        prestador = new Prestador();
        listarPrestadores();
        String nomeOuId = lerTexto();
        try {
            prestador = prestadorFacade.find(Integer.parseInt(nomeOuId));
        } catch (Exception e) {
            prestador = prestadorFacade.find(nomeOuId);
        }

        if (prestador == null) {
            return;
        }

        System.out.println("Prestador selecionado: " + prestador.getNome());

        prestador.setFavorito(valor);

        Context.ultimoPrestadorModificado = prestador;
        Context.ultimoValorAlterado = valor;

        DatabaseConnection.save(prestador);
    }

    private static void desfazerAcaoFavoritar() {
        prestador = Context.ultimoPrestadorModificado;

        if (prestador == null) {
            return;
        }

        prestador.setFavorito(!Context.ultimoValorAlterado);

        Context.ultimoPrestadorModificado = prestador;
        Context.ultimoValorAlterado = !Context.ultimoValorAlterado;

        DatabaseConnection.save(prestador);
    }

    private static void listarFavoritos() {
        List<Prestador> lista = prestadorFacade.getPrestadoresFavoritos();
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(" > Prestador[" + lista.get(i).getId() + "]: " + lista.get(i).getNome());
        }
    }

    private static int lerInt() {
        System.out.print("> ");
        String entrada = scanner.nextLine().trim();

        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Digite um número válido.");
            return -1;
        }
    }

    private static Double lerDouble() {
        System.out.print("> ");
        String entrada = scanner.nextLine().trim();

        if (entrada == null || entrada.length() == 0) {
            throw new UnsupportedOperationException("Valor double lido não é valido");
        }

        try {
            double valor = Double.parseDouble(entrada);
            return valor;

        } catch (NumberFormatException e) {
            System.err.println("Erro de parsing de double");
            return null;
        }
    }

    private static Double lerDoubleOpcional() {
        System.out.print("> ");
        String entrada = scanner.nextLine().trim();

        if (entrada == null || entrada.length() == 0) {
            return null;
        }

        try {
            double valor = Double.parseDouble(entrada);
            return valor;

        } catch (NumberFormatException e) {
            System.err.println("Erro de parsing de double");
            return null;
        }
    }

    private static String lerTexto() {
        System.out.print(" > ");
        return scanner.nextLine().trim();
    }

    private static void mostrarPlaceholder(String operacao) {
        System.out.println("[TODO] " + operacao + " ainda precisa ser conectado ao serviço correspondente.");
        System.out.println("Pressione Enter para continuar.");
        lerTexto();
    }
}