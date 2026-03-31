package rota83;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainGUI extends JFrame {
  private SistemaLogistica sistema;
  private JTextArea areaTexto;

  public MainGUI() {
    sistema = new Rota83Facade();

    setTitle("Rota 83 Logística - Painel de Controle");
    setSize(800, 600);
    setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    
    setLayout(new BorderLayout(10, 10));

    
    areaTexto = new JTextArea();
    areaTexto.setEditable(false);
    areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 14));
    areaTexto.setMargin(new Insets(10, 10, 10, 10));

    JScrollPane scrollPane = new JScrollPane(areaTexto);
    scrollPane.setBorder(BorderFactory.createTitledBorder("Log de Operações e Resultados"));
    add(scrollPane, BorderLayout.CENTER);

    
    areaTexto.setText("=== Sistema de Gerenciamento Rota 83 ===\n");
    areaTexto.append("Utilize os botões acima ou o menu para gerenciar a frota e encomendas.\n\n");

    
    JPanel painelSuperior = new JPanel();
    painelSuperior.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
    painelSuperior.setBorder(BorderFactory.createTitledBorder("Acesso Rápido"));

    JButton btnListarVeiculos = new JButton("Listar Veículos");
    JButton btnListarEncomendas = new JButton("Listar Encomendas");
    JButton btnLimparTela = new JButton("Limpar Tela");

    btnListarVeiculos.addActionListener(e -> listarVeiculos());

    btnListarEncomendas.addActionListener(e -> {
      String destino = JOptionPane.showInputDialog(this,
          "Digite o destino para filtrar (ou deixe em branco para ver todos):");
      if (destino != null) {
        listarEncomendas(destino);
      }
    });

    btnLimparTela.addActionListener(e -> {
      areaTexto.setText("=== Sistema de Gerenciamento Rota 83 ===\n\n");
    });

    painelSuperior.add(btnListarVeiculos);
    painelSuperior.add(btnListarEncomendas);
    painelSuperior.add(btnLimparTela);

    add(painelSuperior, BorderLayout.NORTH);

    
    configurarMenu();

    
    try {
      sistema.recuperarDados();
      areaTexto.append("[Status] Dados antigos carregados com sucesso.\n");
    } catch (Exception e) {
      areaTexto.append("[Status] Nenhum arquivo de dados encontrado. Iniciando sistema vazio.\n");
    }
  }

  private void listarVeiculos() {
    List<Veiculo> veiculos = sistema.listarTodosVeiculos();
    areaTexto.append("\n*** Frota Atual ***\n");
    if (veiculos.isEmpty()) {
      areaTexto.append("Nenhum veículo cadastrado.\n");
    } else {
      for (Veiculo v : veiculos) {
        areaTexto.append(v.toString() + "\n");
      }
    }
  }

  private void listarEncomendas(String destino) {
    List<Encomenda> encomendas = sistema.listarEncomendasPorDestino(destino);

    if (destino.trim().isEmpty()) {
      areaTexto.append("\n*** Todas as Encomendas ***\n");
    } else {
      areaTexto.append("\n*** Encomendas para " + destino + " ***\n");
    }

    if (encomendas.isEmpty()) {
      areaTexto.append("Nenhuma encomenda encontrada.\n");
    } else {
      for (Encomenda enc : encomendas) {
        areaTexto.append(enc.toString() + "\n");
      }
    }
  }

  private void configurarMenu() {
    JMenuBar menuBar = new JMenuBar();

    
    JMenu menuArquivo = new JMenu("Arquivo");
    JMenuItem itemSalvar = new JMenuItem("Salvar Dados");
    JMenuItem itemSair = new JMenuItem("Sair");

    itemSalvar.addActionListener(e -> {
      try {
        sistema.salvarDados();
        areaTexto.append("\n[Status] Dados gravados no arquivo com sucesso!\n");
      } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
      }
    });

    itemSair.addActionListener(e -> System.exit(0));

    menuArquivo.add(itemSalvar);
    menuArquivo.addSeparator();
    menuArquivo.add(itemSair);

    
    JMenu menuCadastros = new JMenu("Cadastros");
    JMenuItem itemCadastrarVeiculo = new JMenuItem("Novo Veículo");
    JMenuItem itemCadastrarEncomenda = new JMenuItem("Nova Encomenda");

    itemCadastrarVeiculo.addActionListener(e -> {
      String placa = JOptionPane.showInputDialog(this, "Placa do veículo:");
      if (placa != null && !placa.trim().isEmpty()) {
        String modelo = JOptionPane.showInputDialog(this, "Modelo:");
        String cargaStr = JOptionPane.showInputDialog(this, "Capacidade de Carga (kg):");
        try {
          double carga = Double.parseDouble(cargaStr);
          sistema.cadastrarVeiculo(new Veiculo(placa, modelo, carga));
          areaTexto.append("\n[Sucesso] Veículo " + placa + " cadastrado!\n");
        } catch (NumberFormatException ex) {
          JOptionPane.showMessageDialog(this, "Valor de carga inválido.");
        }
      }
    });

    itemCadastrarEncomenda.addActionListener(e -> {
      String codigo = JOptionPane.showInputDialog(this, "Código da Encomenda:");
      if (codigo != null && !codigo.trim().isEmpty()) {
        String destino = JOptionPane.showInputDialog(this, "Cidade de Destino:");
        String pesoStr = JOptionPane.showInputDialog(this, "Peso (kg):");
        try {
          double peso = Double.parseDouble(pesoStr);
          sistema.cadastrarEncomenda(new Encomenda(codigo, destino, peso));
          areaTexto.append("\n[Sucesso] Encomenda " + codigo + " cadastrada!\n");
        } catch (NumberFormatException ex) {
          JOptionPane.showMessageDialog(this, "Valor de peso inválido.");
        }
      }
    });

    menuCadastros.add(itemCadastrarVeiculo);
    menuCadastros.add(itemCadastrarEncomenda);

    
    JMenu menuOperacoes = new JMenu("Operações");
    JMenuItem itemPesquisarVeiculo = new JMenuItem("Pesquisar Veículo");
    JMenuItem itemRemoverVeiculo = new JMenuItem("Remover Veículo");
    JMenuItem itemPesquisarEncomenda = new JMenuItem("Pesquisar Encomenda");
    JMenuItem itemRemoverEncomenda = new JMenuItem("Remover Encomenda");

    itemPesquisarVeiculo.addActionListener(e -> {
      String placa = JOptionPane.showInputDialog(this, "Digite a placa para pesquisa:");
      if (placa != null) {
        try {
          Veiculo v = sistema.pesquisarVeiculo(placa);
          areaTexto.append("\nEncontrado: " + v.toString() + "\n");
        } catch (ItemNaoEncontradoException ex) {
          areaTexto.append("\n" + ex.getMessage() + "\n");
        }
      }
    });

    itemRemoverVeiculo.addActionListener(e -> {
      String placa = JOptionPane.showInputDialog(this, "Digite a placa para remover:");
      if (placa != null) {
        try {
          sistema.removerVeiculo(placa);
          areaTexto.append("\n[Sucesso] Veículo " + placa + " removido.\n");
        } catch (ItemNaoEncontradoException ex) {
          areaTexto.append("\n" + ex.getMessage() + "\n");
        }
      }
    });

    itemPesquisarEncomenda.addActionListener(e -> {
      String codigo = JOptionPane.showInputDialog(this, "Digite o código da encomenda:");
      if (codigo != null) {
        try {
          Encomenda enc = sistema.pesquisarEncomenda(codigo);
          areaTexto.append("\nEncontrado: " + enc.toString() + "\n");
        } catch (ItemNaoEncontradoException ex) {
          areaTexto.append("\n" + ex.getMessage() + "\n");
        }
      }
    });

    itemRemoverEncomenda.addActionListener(e -> {
      String codigo = JOptionPane.showInputDialog(this, "Digite o código para remover:");
      if (codigo != null) {
        try {
          sistema.removerEncomenda(codigo);
          areaTexto.append("\n[Sucesso] Encomenda " + codigo + " removida.\n");
        } catch (ItemNaoEncontradoException ex) {
          areaTexto.append("\n" + ex.getMessage() + "\n");
        }
      }
    });

    menuOperacoes.add(itemPesquisarVeiculo);
    menuOperacoes.add(itemRemoverVeiculo);
    menuOperacoes.addSeparator();
    menuOperacoes.add(itemPesquisarEncomenda);
    menuOperacoes.add(itemRemoverEncomenda);

    
    menuBar.add(menuArquivo);
    menuBar.add(menuCadastros);
    menuBar.add(menuOperacoes);

    setJMenuBar(menuBar);
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      new MainGUI().setVisible(true);
    });
  }
}