# Desafio de POO - Modelagem e Implementação do iPhone

### Descrição do Projeto

Este projeto é a solução para o desafio de Programação Orientada a Objetos, que consiste em modelar e implementar as funcionalidades de um iPhone. O objetivo principal foi aplicar os conceitos de abstração, encapsulamento e polimorfismo, utilizando interfaces para definir o comportamento de cada componente do aparelho.

O projeto abrange as seguintes funcionalidades:
- **Reprodutor Musical:** Permite tocar, pausar e selecionar músicas.
- **Aparelho Telefônico:** Possibilita ligar, atender e iniciar correio de voz.
- **Navegador na Internet:** Oferece métodos para exibir páginas, adicionar abas e atualizar a página atual.

---

### Diagrama de Classes UML

A arquitetura do projeto foi planejada utilizando um diagrama de classes UML. A modelagem abaixo ilustra a classe principal `iPhone` e as interfaces que ela implementa.

![Diagrama de Classes do iPhone](diagrams/diagramaClasses.png)

---

### Estrutura do Projeto

A seguir, a estrutura de pacotes e classes do projeto:
- diagrams/
  - diagramaClasses.png
- src/
  - br/
    - com/
      - rpassos/
        - Main.java
        - model/
          - AparelhoTelefonico.java
          - iPhone.java
          - NavegadorInternet.java
          - ReprodutorMusical.java

- `Main.java`: Ponto de entrada da aplicação, onde o menu interativo é executado.
- `iPhone.java`: Classe principal que implementa todas as interfaces.
- `AparelhoTelefonico.java`: Interface que define as ações de um telefone.
- `NavegadorInternet.java`: Interface que define as ações de um navegador.
- `ReprodutorMusical.java`: Interface que define as ações de um reprodutor de música.

---

### Tecnologias Utilizadas

- **Java**: Linguagem de programação.
- **IntelliJ IDEA**: IDE utilizada para o desenvolvimento.
- **Git/GitHub**: Sistema de controle de versão.
- **Astah UML**: Ferramenta de modelagem utilizada para o diagrama de classes.

---

### Como Executar

1.  Clone este repositório para sua máquina local:
    ```bash
    git clone https://github.com/renansiqqueira/desafio-poo-iPhone.git
    ```
2.  Abra o projeto em sua IDE (IntelliJ, Eclipse, etc.).
3.  Execute o arquivo `Main.java` para interagir com o menu do iPhone.

---

### Autor

**Renan Siqueira dos Passos** - [Meu perfil](https://github.com/renansiqqueira)
