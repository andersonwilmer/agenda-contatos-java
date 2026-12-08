![GitHub License](https://img.shields.io/github/license/andersonwilmer/agenda-contatos?style=for-the-badge) -
![Java](https://img.shields.io/badge/Java-Agenda-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) -
![MySQL](https://img.shields.io/badge/MySQL-Banco_de_Dados-4479A1?style=for-the-badge&logo=mysql&logoColor=white) -
![Maven](https://img.shields.io/badge/Maven-Depend%C3%AAncias-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

# Agenda de Contatos

> **Data:** 05 a 07 de dezembro de 2026

Aplicação desktop desenvolvida em Java para gerenciamento de contatos, com interface gráfica, integração com banco de dados MySQL e geração de relatórios em PDF.

---

## Sobre o Projeto

![Janela Sobre do Agenda de Contatos](Imagens/sobre.png)

O Agenda de Contatos foi desenvolvido como uma prática independente, com base nos conhecimentos adquiridos durante o curso Técnico em Informática do SENAC Tatuapé, especialmente na UC-12, ministrada pelo professor José de Assis.

O projeto teve como objetivo aplicar conceitos de programação em Java, organização de código, desenvolvimento de interfaces gráficas e integração com banco de dados.

---

## Visão Geral do Sistema

![Tela principal do Agenda de Contatos](Imagens/tela-principal.png)

### Funcionalidades

- Cadastro de contatos.
- Busca e consulta de contatos.
- Atualização dos dados cadastrados.
- Exclusão de contatos.
- Limpeza dos campos do formulário.
- Geração de relatórios de contatos em PDF.

### Cadastro de Contatos

O sistema permite cadastrar novos contatos, armazenando suas informações no banco de dados para consultas e gerenciamento posterior.

![Cadastro de contatos](Imagens/cadastro-contato.png)

### Gerenciamento de Contatos

Além do cadastro, a aplicação permite localizar contatos, consultar suas informações, atualizar dados existentes e excluir registros quando necessário.

### Geração de Relatórios

A aplicação permite gerar relatórios em PDF com os contatos cadastrados, facilitando a visualização e a organização das informações.

![Relatório de contatos em PDF](Imagens/relatorio-contatos.png)

---

## Tecnologias Utilizadas

- **Java:** linguagem utilizada no desenvolvimento da aplicação.
- **Java Swing:** criação da interface gráfica.
- **MySQL:** armazenamento dos contatos.
- **JDBC:** conexão e comunicação com o banco de dados.
- **Maven:** gerenciamento de dependências do projeto.
- **OpenPDF:** geração de relatórios em PDF.

---

## Organização do Projeto

O projeto foi organizado em pacotes para separar as responsabilidades da aplicação:

- **model:** representa as entidades e os dados do sistema.
- **DAO:** responsável pelo acesso e pelas operações no banco de dados.
- **controller:** organiza o fluxo entre as ações da interface e as funcionalidades.
- **service:** concentra os serviços e regras de processamento da aplicação.
- **UI:** contém as classes responsáveis pela interface gráfica.

---

## Banco de Dados

A aplicação utiliza o MySQL para armazenar os dados dos contatos cadastrados.

O arquivo `agenda.sql` contém os comandos necessários para a criação do banco de dados e de sua estrutura.

```sql
CREATE DATABASE IF NOT EXISTS agenda
DEFAULT CHARACTER SET utf8
DEFAULT COLLATE utf8_general_ci;

USE agenda;

CREATE TABLE contato (
    idContato INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    fone VARCHAR(15) NOT NULL
);
```

---

## Configuração da Conexão

As configurações de conexão com o banco de dados são armazenadas em um arquivo separado `config/db.properties`, permitindo definir o endereço do servidor, o usuário e a senha utilizados pela aplicação.

```properties
db.url=jdbc:mysql://localhost:3306/agenda
db.user=root
db.password=SUA_SENHA
```

Antes de executar o projeto, é necessário configurar essas informações de acordo com o ambiente MySQL utilizado.

---

## Como Executar

1. Clone ou baixe este repositório.
2. Importe o projeto em uma IDE compatível com Java e Maven.
3. Crie o banco de dados utilizando o arquivo `agenda.sql`.
4. Configure os dados de conexão com o MySQL.
5. Aguarde a resolução das dependências do Maven.
6. Execute a classe principal `Agenda`.

---

## Aprendizados

O desenvolvimento do projeto proporcionou a prática de conceitos como:

- Programação orientada a objetos em Java.
- Desenvolvimento de interfaces gráficas com Java Swing.
- Operações CRUD e manipulação de dados.
- Integração com banco de dados MySQL utilizando JDBC.
- Organização do código em diferentes pacotes.
- Geração de documentos PDF com OpenPDF.
