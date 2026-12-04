<div align="center">

<img src="docs/images/banner-petvida.png" alt="PetVida — Sistema de Gestão de Clínica Veterinária" width="100%">

# 🐾 PetVida
### Sistema de Gestão de Clínica Veterinária

**Projeto final de Programação Orientada a Objetos · Ciência da Computação · IFC — Campus Rio do Sul**

![Java](https://img.shields.io/badge/Java-21%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Interface-Java%20Swing-167D8D?style=for-the-badge)
![MySQL](https://img.shields.io/badge/Banco-MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Status](https://img.shields.io/badge/Status-Projeto%20acad%C3%AAmico-11A88B?style=for-the-badge)

**[Funcionalidades](#-funcionalidades) · [Arquitetura](#-arquitetura) · [Banco de dados](#-banco-de-dados) · [Como executar](#-como-executar) · [Créditos](#-créditos-e-referências)**

</div>

---

## 📖 Sobre o projeto

O **PetVida** é uma aplicação desktop desenvolvida em **Java** para apoiar o gerenciamento de uma clínica veterinária. O sistema reúne, em uma interface única, cadastros, atendimentos, histórico clínico, vacinação, procedimentos, pagamentos e indicadores administrativos.

O projeto foi desenvolvido como trabalho final da disciplina de **Programação Orientada a Objetos (POO)** do Bacharelado em Ciência da Computação do **Instituto Federal Catarinense (IFC) — Campus Rio do Sul**, sob orientação do professor **Rodrigo Curvêllo**.

### 🎯 Objetivos

- Centralizar as informações de tutores, animais e equipe da clínica.
- Registrar consultas, procedimentos realizados e aplicações de vacinas.
- Organizar pagamentos e acompanhar indicadores financeiros e operacionais.
- Aplicar conceitos de POO com **interface gráfica** e **persistência relacional**.
- Apresentar dados em **relatórios, tabelas e gráficos**.

---

## ✨ Funcionalidades

| Módulo | O que é possível fazer |
| :--- | :--- |
| 🧑 **Tutores** | Cadastrar, consultar, editar e excluir tutores. |
| 🐕 **Animais** | Gerenciar animais, responsáveis, espécies e raças. |
| 🩺 **Consultas** | Registrar atendimentos, veterinários, diagnósticos, datas e valores. |
| 💉 **Vacinas** | Cadastrar vacinas e acompanhar o histórico de aplicações. |
| 🧪 **Procedimentos** | Consultar o catálogo e registrar procedimentos realizados. |
| 💳 **Pagamentos** | Gerenciar pagamentos associados às consultas. |
| 🏥 **Setores** | Organizar os setores da clínica. |
| 👩‍⚕️ **Funcionários** | Gerenciar colaboradores, cargos, salários e setores. |
| 📊 **Relatórios** | Analisar os dados e exportar resultados em formatos disponíveis no aplicativo. |

### 📈 Indicadores e relatórios

O sistema contempla análises como **faturamento mensal**, **consultas por veterinário**, **animais por espécie**, **animais mais atendidos**, **procedimentos mais realizados**, **formas de pagamento** e **históricos clínicos**.

Há suporte à geração de **gráficos** e à exportação de relatórios e dados, incluindo recursos para **PDF, CSV e imagens PNG**.

> **Demonstração visual:** as capturas das telas do aplicativo poderão ser adicionadas à pasta `docs/screenshots/` sem alterar a estrutura do projeto.

---

## 🧱 Arquitetura

A aplicação foi organizada em camadas para separar os modelos de domínio, as regras de negócio, a persistência e a interface.

| Pacote | Responsabilidade |
| :--- | :--- |
| `model` | Entidades do domínio e relacionamentos orientados a objetos. |
| `dto` | Transferência de dados entre as camadas. |
| `dao` | Operações SQL e acesso ao banco via JDBC. |
| `bo` | Regras de negócio e validações. |
| `controller` | Intermediação entre interface e regras de negócio. |
| `view` | Telas e componentes gráficos em Java Swing. |
| `util` | Conexão MySQL, formatação, gráficos e exportação PDF. |
| `testes` | Classes auxiliares de verificação utilizadas no desenvolvimento. |

**Conceitos aplicados:** encapsulamento, herança, polimorfismo, associações, agregação, composição e operações CRUD.

### 🔄 Fluxo simplificado

```text
Usuário
  │
  ▼
Interface Java Swing (View)
  │
  ▼
Controller
  │
  ▼
BO — Regras de negócio
  │
  ▼
DAO — Persistência JDBC
  │
  ▼
Banco de dados MySQL
```

---

## 🗄️ Banco de dados

O PetVida utiliza o esquema **`petvida`**, com **13 tabelas** relacionadas:

`animal` · `animal_vacina` · `cargo` · `cliente` · `consulta` · `especie` · `funcionario` · `pagamento` · `procedimento` · `procedimento_realizado` · `raca` · `setor` · `vacina`

O arquivo [`database/petvida_backup.sql`](database/petvida_backup.sql) contém a estrutura SQL e os registros disponibilizados para demonstração.

### 🧩 Diagrama Entidade-Relacionamento (DER)

<div align="center">
  <a href="docs/diagramas/PetVida_DER_PNG.png">
    <img src="docs/diagramas/PetVida_DER_PNG.png" alt="Diagrama Entidade-Relacionamento do banco PetVida" width="94%">
  </a>
</div>

📂 **Documentação editável:** [modelo do MySQL Workbench (.mwb)](docs/diagramas/PetVida_DER.mwb)

### 📐 Diagrama de classes UML

O diagrama reúne as principais entidades de domínio e seus relacionamentos, representando a modelagem orientada a objetos do sistema.

📂 **Arquivo-fonte PlantUML:** [`PetVida_UML.puml`](docs/diagramas/PetVida_UML.puml)

> O DER representa a estrutura relacional do MySQL; o UML representa a modelagem de classes do projeto Java. Eles têm propósitos diferentes e se complementam.

### 🤝 Origem e evolução do banco de dados

A **modelagem inicial e a base de dados populada** utilizadas como ponto de partida foram obtidas do projeto acadêmico **[Projeto Banco de Dados — Clínica Veterinária PetVida](https://github.com/SteicyEduarda/projeto-banco-de-dados-clinica-veterinaria)**, de **[Steicy Eduarda Vila Nova de Macedo](https://github.com/SteicyEduarda)**.

A partir dessa referência, o banco foi **adaptado e expandido para atender à aplicação Java**, incluindo relacionamentos adicionais, tabelas de apoio e registros de procedimentos, conforme os requisitos do sistema desenvolvido neste repositório.

**Crédito e licença da fonte:** o repositório original da Steicy está sob a **licença MIT**. O texto dessa licença foi preservado em [`docs/creditos/LICENCA_MIT_STEICY.txt`](docs/creditos/LICENCA_MIT_STEICY.txt). Esse crédito não significa que Steicy seja autora da aplicação Java aqui apresentada.

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Finalidade |
| :--- | :--- |
| **Java 21+** | Linguagem e recursos de programação orientada a objetos. |
| **Java Swing** | Interface desktop. |
| **FlatLaf** | Aparência e estilização da interface gráfica. |
| **MySQL / MariaDB** | Persistência relacional. |
| **JDBC / MySQL Connector/J** | Comunicação entre Java e banco de dados. |
| **Apache Maven** | Gerenciamento de dependências e compilação. |
| **JFreeChart** | Construção de gráficos. |
| **Apache PDFBox** | Geração/exportação de relatórios PDF. |
| **PlantUML** | Modelagem do diagrama de classes. |
| **MySQL Workbench** | Modelagem e exportação do banco de dados. |
| **IntelliJ IDEA** | Ambiente de desenvolvimento. |

---

## 🚀 Como executar

### Pré-requisitos

- **JDK 21 ou superior**.
- **MySQL** ou uma instalação compatível de **MariaDB**, com o serviço iniciado.
- **IntelliJ IDEA** (ou outra IDE com suporte a Maven).
- **Maven**, se desejar compilar pelo terminal; o IntelliJ também pode importar o `pom.xml` diretamente.

### 1. Obter o código-fonte

```bash
git clone https://github.com/Davibianchi01/Sistema_de_Gestao_PetVida.git
cd Sistema_de_Gestao_PetVida
```

Você também pode usar o botão **Code → Download ZIP** no GitHub.

### 2. Restaurar o banco de dados

No **MySQL Workbench**:

1. Conecte-se ao seu servidor MySQL.
2. Abra **Server → Data Import**.
3. Selecione **Import from Self-Contained File**.
4. Aponte para `database/petvida_backup.sql`.
5. Execute **Start Import**.

O script inclui a criação do banco `petvida` caso ele ainda não exista, além das tabelas e dos dados de demonstração.

> ⚠️ **Atenção:** o backup contém comandos `DROP TABLE IF EXISTS` e inserções de dados. Faça a importação em uma instância ou esquema de teste, pois o procedimento pode substituir tabelas existentes. **Não importe sobre uma base de produção.**

### 3. Configurar o acesso ao banco

A conexão está implementada em [`ConexaoMySQL.java`](src/main/java/br/com/petvida/util/ConexaoMySQL.java), com a URL:

```text
jdbc:mysql://localhost:3306/petvida
```

Configure as variáveis de ambiente `PETVIDA_DB_USER` e `PETVIDA_DB_PASSWORD` conforme o usuário e a senha do **seu MySQL local**.

No **PowerShell**, para uma execução na sessão atual:

```powershell
$env:PETVIDA_DB_USER = "root"
$env:PETVIDA_DB_PASSWORD = "SUA_SENHA_LOCAL"
```

Substitua o valor de exemplo pela sua senha real e **não a envie ao GitHub**. Se executar pelo IntelliJ, cadastre as variáveis em **Run → Edit Configurations → Environment variables** na configuração `PetVidaMVC`.

### 4. Executar o sistema

1. Abra o projeto no IntelliJ IDEA.
2. Aguarde a importação do **Maven** e o download das dependências do `pom.xml`.
3. Confira a conexão com o MySQL.
4. Execute a classe principal:

```text
src/main/java/br/com/petvida/PetVidaMVC.java
```

A classe configura o tema **FlatLaf** e abre a interface principal `MainView`.

### 5. Compilar com Maven (opcional)

Com o JDK configurado:

```bash
mvn clean package
```

Este repositório é disponibilizado como **código-fonte acadêmico**. Não há um instalador de usuário final ou um executável independente publicado nesta versão.

---

## 📁 Estrutura do projeto

```text
Sistema_de_Gestao_PetVida/
│
├── database/
│   └── petvida_backup.sql
│
├── docs/
│   ├── creditos/
│   │   └── LICENCA_MIT_STEICY.txt
│   ├── diagramas/
│   │   ├── PetVida_DER.mwb
│   │   ├── PetVida_DER_PNG.png
│   │   └── PetVida_UML.puml
│   └── images/
│       └── banner-petvida.png
│
├── src/
│   └── main/
│       └── java/br/com/petvida/
│           ├── bo/
│           ├── controller/
│           ├── dao/
│           ├── dto/
│           ├── model/
│           ├── testes/
│           ├── util/
│           ├── view/
│           └── PetVidaMVC.java
│
├── .gitignore
├── pom.xml
└── README.md
```

---

## 👨‍💻 Autoria e referências

### Desenvolvimento da aplicação

**Davi Bianchi Ayres**  
Bacharelado em Ciência da Computação — **Instituto Federal Catarinense, Campus Rio do Sul**

- GitHub: [@Davibianchi01](https://github.com/Davibianchi01)
- Disciplina: **Programação Orientada a Objetos (POO)**
- Professor: **Rodrigo Curvêllo**

### Créditos e referências

| Referência | Contribuição / inspiração |
| :--- | :--- |
| **[Steicy Eduarda Vila Nova de Macedo](https://github.com/SteicyEduarda)** | **Fonte da modelagem inicial e dos dados populados do banco de dados**, posteriormente adaptados e ampliados para este projeto Java. [Repositório original](https://github.com/SteicyEduarda/projeto-banco-de-dados-clinica-veterinaria). |
| **[Geovana Blasius](https://github.com/GeovanaBlasius)** | **Referência de apresentação e estrutura visual do README**, inspirada na documentação do projeto [Vida em Movimento — IHC](https://github.com/GeovanaBlasius/VidaEmMovimento-IHC). |

A autoria da aplicação Java, das integrações entre camadas e da interface gráfica do **PetVida** é atribuída ao autor indicado acima. Os créditos identificam as referências externas de forma transparente.

---

<div align="center">

**🐾 PetVida — Tecnologia para organizar o cuidado veterinário**

Desenvolvido como trabalho acadêmico da disciplina de **Programação Orientada a Objetos**

**INSTITUTO FEDERAL CATARINENSE — CAMPUS RIO DO SUL**

</div>
