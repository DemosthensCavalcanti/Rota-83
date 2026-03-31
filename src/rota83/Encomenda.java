package rota83;

import java.io.Serializable;

public class Encomenda implements Serializable {
  private String codigo;
  private String destino;
  private double peso;

  public Encomenda(String codigo, String destino, double peso) {
    this.codigo = codigo;
    this.destino = destino;
    this.peso = peso;
  }

  public String getCodigo() {
    return codigo;
  }

  public void setCodigo(String codigo) {
    this.codigo = codigo;
  }

  public String getDestino() {
    return destino;
  }

  public void setDestino(String destino) {
    this.destino = destino;
  }

  public double getPeso() {
    return peso;
  }

  public void setPeso(double peso) {
    this.peso = peso;
  }

  @Override
  public String toString() {
    return "Encomenda [Código: " + codigo + ", Destino: " + destino + ", Peso: " + peso + "kg]";
  }
}