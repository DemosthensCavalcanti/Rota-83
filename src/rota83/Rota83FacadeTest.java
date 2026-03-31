package rota83;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Rota83FacadeTest {
  private SistemaLogistica sistema;

  @BeforeEach
  public void setUp() {
    sistema = new Rota83Facade();
  }

  @Test
  public void testaCadastroEPesquisaDeVeiculo() throws Exception {
    Veiculo v = new Veiculo("ABC1234", "Caminhão Baú", 5000.0);
    sistema.cadastrarVeiculo(v);
    Veiculo achado = sistema.pesquisarVeiculo("ABC1234");
    assertEquals("Caminhão Baú", achado.getModelo());
  }

  @Test
  public void testaRemocaoComExcecao() {
    assertThrows(ItemNaoEncontradoException.class, () -> {
      sistema.removerVeiculo("XYZ9999");
    });
  }

  @Test
  public void testaFiltroDeEncomendasPorDestino() {
    sistema.cadastrarEncomenda(new Encomenda("001", "São Paulo", 10.5));
    sistema.cadastrarEncomenda(new Encomenda("002", "Rio de Janeiro", 5.0));
    sistema.cadastrarEncomenda(new Encomenda("003", "São Paulo", 15.0));

    assertEquals(2, sistema.listarEncomendasPorDestino("São Paulo").size());
  }

  @Test
  public void testaSalvarERecuperarDados() throws Exception {
    sistema.cadastrarVeiculo(new Veiculo("DEF5678", "Van", 1500.0));
    sistema.salvarDados();

    SistemaLogistica novoSistema = new Rota83Facade();
    novoSistema.recuperarDados();
    assertEquals(1, novoSistema.listarTodosVeiculos().size());
  }

  @Test
  public void testaRemocaoDeEncomenda() throws Exception {
    sistema.cadastrarEncomenda(new Encomenda("999", "Curitiba", 2.0));
    sistema.removerEncomenda("999");
    assertThrows(ItemNaoEncontradoException.class, () -> {
      sistema.pesquisarEncomenda("999");
    });
  }
}