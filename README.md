# JDBC - Conexão com MySQL

Projeto de estudo para praticar conexão com banco de dados em Java usando JDBC puro, sem frameworks.

## 🎯 Objetivo
 Entender e aprender concetios basicos da conexao de banco de dados em Java usando JDBC

## 🛠️ Tecnologias

- Java 21
- Maven
- MySQL 8+ (mysql-connector-j 9.7.0)

## 📁 Estrutura do projeto

src/main/java/
├── db/→ conexão e exceções customizadas
└── application/→ classe de teste/execução

## ⚙️ Como rodar

1. Clone o repositório
2. Crie um banco de dados no MySQL
3. Copie `db.properties.example` para `db.properties` dentro de `src/main/resources`
4. Preencha `db.properties` com suas credenciais reais
5. Execute `Program.java`

## 📚 Aprendizados

- Configuração de projeto Maven (estrutura de pastas, dependências, compiler)
- Leitura de arquivo de configuração via classpath (`getResourceAsStream`)
- Conexão JDBC com tratamento de erros de autenticação do MySQL 8+ (`allowPublicKeyRetrieval`)
- Boas práticas de segurança: separar credenciais do código versionado (`.gitignore`)
