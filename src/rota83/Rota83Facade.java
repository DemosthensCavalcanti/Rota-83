package rota83;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Rota83Facade implements SistemaLogistica {
  private Map<String, Veiculo> veiculos;
  private Map<String, Encomenda> encomendas;

  public Rota83Facade() {
    this.veiculos = new HashMap<>();
    this.encomendas = new HashMap<>();
  }

  @Override
  public void cadastrarVeiculo(Veiculo veiculo) {
    veiculos.put(veiculo.getPlaca(), veiculo);
  }

  @Override
  public void removerVeiculo(String placa) throws ItemNaoEncontradoException {
    if (!veiculos.containsKey(placa)) {
      throw new ItemNaoEncontradoException("Veículo com placa " + placa + " não encontrado.");
    }
    veiculos.remove(placa);
  }

  @Override
  public Veiculo pesquisarVeiculo(String placa) throws ItemNaoEncontradoException {
    if (!veiculos.containsKey(placa)) {
      throw new ItemNaoEncontradoException("Veículo não localizado na frota.");
    }
    return veiculos.get(placa);
  }

  @Override
  public List<Veiculo> listarTodosVeiculos() {
    return veiculos.values().stream().collect(Collectors.toList());
  }

  @Override
  public void cadastrarEncomenda(Encomenda encomenda) {
    encomendas.put(encomenda.getCodigo(), encomenda);
  }

  @Override
  public void removerEncomenda(String codigo) throws ItemNaoEncontradoException {
    if (!encomendas.containsKey(codigo)) {
      throw new ItemNaoEncontradoException("Encomenda não localizada.");
    }
    encomendas.remove(codigo);
  }

  @Override
  public Encomenda pesquisarEncomenda(String codigo) throws ItemNaoEncontradoException {
    if (!encomendas.containsKey(codigo)) {
      throw new ItemNaoEncontradoException("Encomenda não localizada.");
    }
    return encomendas.get(codigo);
  }

  @Override
  public List<Encomenda> listarEncomendasPorDestino(String destino) {
    if (destino == null || destino.trim().isEmpty()) {
      return encomendas.values().stream().collect(Collectors.toList());
    }
    return encomendas.values().stream()
        .filter(e -> e.getDestino().equalsIgnoreCase(destino))
        .collect(Collectors.toList());
  }

  @Override
  public void salvarDados() throws Exception {
    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("rota83_dados.dat"))) {
      out.writeObject(veiculos);
      out.writeObject(encomendas);
    }
  }

  @Override
  @SuppressWarnings("unchecked")
  public void recuperarDados() throws Exception {
    File arquivo = new File("rota83_dados.dat");
    if (arquivo.exists()) {
      try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(arquivo))) {
        this.veiculos = (Map<String, Veiculo>) in.readObject();
        this.encomendas = (Map<String, Encomenda>) in.readObject();
      }
    }
  }
}