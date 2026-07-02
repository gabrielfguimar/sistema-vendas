# Sistema de Vendas - Spring Boot & Docker

Este é um projeto prático desenvolvido em Java com o ecossistema Spring para consolidar conceitos fundamentais de desenvolvimento backend, infraestrutura automatizada, concorrência e segurança.

---

## 🚀 Tecnologias Utilizadas

* **Java 21** (OpenJDK)
* **Spring Boot 4.1.0**
  * Spring Web (API REST)
  * Spring Data JPA (Persistência de Dados)
* **PostgreSQL 15** (Banco de Dados)
* **Docker & Docker Compose** (Virtualização da Infraestrutura)
* **Maven** (Gerenciamento de Dependências)

---

## 🛠️ Pilares e Conceitos Praticados

Durante o desenvolvimento deste ecossistema, os seguintes pontos foram implementados e validados no terminal:

1. **Injeção de Dependência via Construtor:** Estruturação limpa das camadas `@Repository`, `@Service` e `@Component`, garantindo baixo acoplamento e facilidade para testes unitários.
2. **Persistência Protegida com Docker Volumes:** Configuração de um banco de dados PostgreSQL isolado em container, utilizando volumes gerenciados para espelhar e proteger os dados no HD real.
3. **Gerenciamento de Concorrência (Threads):** Simulação de cenários de *Race Condition* (Condição de Corrida) em saques bancários simultâneos e correção definitiva usando concorrência segura com a palavra-chave `synchronized`.
4. **Mecânica de Autenticação JWT:** Estudo do fluxo *Stateless* de tokens, compreendendo a estrutura de codificação e a importância da assinatura matemática para evitar adulterações.
5. **Otimização do Problema N+1 (Hibernate):** Resolução de gargalos de performance de banco de dados substituindo consultas fracionadas e ineficientes por carregamento otimizado usando `JOIN FETCH`.

---

## 📦 Como Rodar o Projeto Localmente

1. Clonar o repositório
2. Subir o Banco de Dados no Docker
Certifique-se de que o Docker Desktop está aberto e execute o comando na raiz do projeto:
3. Executar a Aplicação Spring Boot

## 🛣️ Endpoints da API
A aplicação roda por padrão na porta 8080.

1. Listar Produtos (GET)
URL: http://localhost:8080/produtos

Retorno esperado: Lista de produtos gravados no PostgreSQL em formato JSON.

2. Cadastrar Produto (POST)
URL: http://localhost:8080/produtos

Corpo da Requisição (JSON):

JSON
{
  "nome": "Teclado Mecanico RGB",
  "preco": 189.90
}

Desenvolvido por Gabriel Flores Guimarães.