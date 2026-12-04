<p align="center">
  <img src="docs/images/banner-petvida.png" alt="PetVida - Sistema de Gestão de Clínica Veterinária" width="100%">
</p>

# 🐾 PetVida — Sistema de Gestão de Clínica Veterinária

## Sobre o projeto

O **PetVida** é um sistema desktop desenvolvido em Java para auxiliar no gerenciamento de uma clínica veterinária.

O objetivo é centralizar o cadastro de tutores e animais, o controle de consultas, vacinas, procedimentos, funcionários e pagamentos, além de disponibilizar relatórios e gráficos para análise dos dados da clínica.

O projeto foi desenvolvido como trabalho final da disciplina de **Programação Orientada a Objetos (POO)**, do curso de Ciência da Computação do Instituto Federal Catarinense (IFC) — Campus Rio do Sul.

## Tecnologias utilizadas

- Java
- Java Swing
- FlatLaf
- MySQL
- JDBC
- Maven
- JFreeChart
- PlantUML
- MySQL Workbench
- IntelliJ IDEA

## Funcionalidades

O sistema possui os seguintes módulos:

- **Tutores:** cadastro, consulta, atualização e exclusão.
- **Animais:** gerenciamento de animais, espécies, raças e tutores responsáveis.
- **Consultas:** registro de atendimentos, veterinários, diagnósticos e valores.
- **Procedimentos:** catálogo de serviços e registro dos procedimentos realizados.
- **Vacinas:** cadastro de vacinas e controle das aplicações.
- **Pagamentos:** registro de pagamentos vinculados às consultas.
- **Setores:** organização dos setores da clínica.
- **Funcionários:** cadastro de colaboradores, cargos, salários e setores.
- **Relatórios:** consultas aos principais indicadores da clínica, com exportação de dados.

## Arquitetura

O projeto utiliza conceitos de Programação Orientada a Objetos, incluindo encapsulamento, herança, associações, agregação, composição e polimorfismo.

A aplicação é organizada em camadas:

- `model`: classes de domínio e relacionamentos entre objetos.
- `dto`: objetos de transferência de dados.
- `dao`: operações de persistência no banco de dados.
- `bo`: regras de negócio e validações.
- `controller`: comunicação entre as regras de negócio e a interface.
- `view`: interface gráfica desenvolvida com Java Swing.
- `util`: conexão com o banco, gráficos, formatação e exportações.

Essa separação facilita a organização, manutenção e evolução do sistema.

## Banco de dados

O PetVida utiliza o MySQL para armazenar os dados de forma persistente.

O banco `petvida` contém 13 tabelas, abrangendo tutores, animais, funcionários, espécies, raças, cargos, setores, consultas, vacinas, aplicações, procedimentos e pagamentos.

O projeto inclui um Diagrama Entidade-Relacionamento (DER), desenvolvido no MySQL Workbench, e um arquivo SQL para restauração do banco com sua estrutura e seus registros.

## Relatórios e gráficos

O sistema permite consultar informações como:

- Faturamento mensal.
- Consultas por veterinário.
- Procedimentos mais realizados.
- Quantidade de animais por espécie.
- Animais mais atendidos.
- Formas de pagamento.
- Histórico de consultas, procedimentos e vacinação.

Também disponibiliza visualizações gráficas e funcionalidades de exportação, incluindo PDF, CSV e imagens PNG dos gráficos.

## Como executar

1. Instale o JDK compatível com o projeto, o MySQL e uma IDE Java, como o IntelliJ IDEA.
2. Abra a pasta do projeto no IntelliJ.
3. Aguarde o Maven carregar as dependências definidas no `pom.xml`.
4. Crie o banco de dados `petvida` utilizando o arquivo SQL de backup incluído no projeto.
5. Configure as credenciais de conexão com o MySQL por meio das variáveis de ambiente:
    - `PETVIDA_DB_USER`
    - `PETVIDA_DB_PASSWORD`
6. Confirme que o servidor MySQL está em execução.
7. Execute a classe `PetVidaMVC.java` para iniciar a interface gráfica.

A configuração de conexão deve corresponder ao ambiente local em que a aplicação será executada.

## Diagramas

O projeto apresenta:

- **Diagrama de Classes UML:** representação das classes, seus atributos, métodos e relacionamentos, desenvolvido com PlantUML.
- **Diagrama Entidade-Relacionamento:** representação das tabelas, chaves primárias, chaves estrangeiras e relacionamentos do banco de dados.

## Considerações finais

O desenvolvimento do PetVida permitiu aplicar conceitos de Programação Orientada a Objetos na construção de uma aplicação com interface gráfica e persistência de dados.

O projeto também proporcionou experiência com organização em camadas, operações CRUD, integração com MySQL, geração de relatórios e visualização de indicadores.

## Autor

**Davi Bianchi Ayres**

Bacharelado em Ciência da Computação

Instituto Federal Catarinense — Campus Rio do Sul

**Disciplina:** Programação Orientada a Objetos

**Professor:** Rodrigo Curvêllo