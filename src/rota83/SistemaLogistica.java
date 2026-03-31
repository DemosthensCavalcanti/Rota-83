package rota83;

import java.util.List;

public interface SistemaLogistica {
  void cadastrarVeiculo(Veiculo veiculo);

  void removerVeiculo(String placa) throws ItemNaoEncontradoException;

  Veiculo pesquisarVeiculo(String placa) throws ItemNaoEncontradoException;

  List<Veiculo> listarTodosVeiculos();

  void cadastrarEncomenda(Encomenda encomenda);

  void removerEncomenda(String codigo) throws ItemNaoEncontradoException;

  Encomenda pesquisarEncomenda(String codigo) throws ItemNaoEncontradoException;

  List<Encomenda> listarEncomendasPorDestino(String destino);

  void salvarDados() throws Exception;

  void recuperarDados() throws Exception;
}