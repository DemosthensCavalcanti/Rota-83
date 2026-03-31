# 🚚 Rota 83 : Sistema de Gerenciamento Logístico

Projeto desenvolvido para o curso de Licenciatura em Ciência da Computação (LCC) da UFPB, Campus IV. Este repositório contém um mini-projeto de um sistema de informações focado no gerenciamento de uma transportadora, controlando a frota de veículos e o despacho de encomendas.

## 📐 Diagrama de Classes

O diagrama estrutural do sistema, contendo a interface principal e as entidades, pode ser visualizado abaixo:

![Diagrama UML](diagrama.png)

## ⚙️ Funcionalidades Implementadas

O sistema foi construído utilizando o padrão Fachada. As 10 funcionalidades abaixo estão totalmente implementadas e correspondem aos métodos da interface principal `SistemaLogistica`:

1. **Cadastrar Veículo:** Adiciona um novo veículo à frota informando placa, modelo e capacidade de carga.
2. **Pesquisar Veículo:** Localiza os dados de um veículo específico pela sua placa.
3. **Remover Veículo:** Exclui um veículo da base de dados (lança exceção caso a placa não exista).
4. **Listar Todos os Veículos:** Retorna a relação completa da frota atual da empresa.
5. **Cadastrar Encomenda:** Registra um novo pacote informando o código de rastreio, destino e peso.
6. **Pesquisar Encomenda:** Localiza os detalhes de uma encomenda específica pelo código.
7. **Remover Encomenda:** Cancela e exclui uma encomenda do sistema.
8. **Listar Encomendas por Destino:** Aplica um filtro (usando Java Streams) para mostrar apenas pacotes indo para uma cidade específica.
9. **Salvar Dados:** Grava o estado atual do sistema (veículos e encomendas) em um arquivo `.dat` no disco local.
10. **Recuperar Dados:** Carrega as informações do arquivo de volta para a memória ao iniciar o aplicativo.

## 🛠️ Tecnologias e Conceitos Aplicados

- **Java 17+:** Linguagem principal do projeto.
- **Java Swing:** Construção da interface gráfica de usuário (GUI).
- **Coleções e API Stream:** Uso de `Map`, `List`, expressões Lambda e Streams para manipulação de dados em memória.
- **Persistência em Arquivo:** Uso da interface `Serializable` e manipulação de I/O de objetos.
- **Testes Automatizados:** Cobertura das operações principais utilizando **JUnit 5**.

## 🚀 Como Executar o Projeto

1. Clone este repositório em sua máquina local.
2. Certifique-se de ter o Java JDK instalado.
3. Importe a pasta do projeto em sua IDE favorita (VS Code, Eclipse, IntelliJ).
4. Adicione a biblioteca do JUnit 5 ao _build path_ do projeto.
5. Execute o arquivo `MainGUI.java` para abrir a interface gráfica do sistema.

## 🔮 Melhorias Futuras

O que falta implementar e pode ser adicionado em versões posteriores:

- Migração do armazenamento de arquivos `.dat` para um banco de dados relacional (PostgreSQL ou MySQL).
- Criação de uma relação direta no código para associar uma Encomenda específica à placa de um Veículo.
- Integração com APIs externas de mapas para calcular a rota e estimar o tempo de entrega das encomendas.

---

_Desenvolvido por Demosthens Cavalcanti_
