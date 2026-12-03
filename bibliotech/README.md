# BiblioTech
​
Sistema de emprestimo de livros para a biblioteca do campus.
​
## 1. O projeto
​Os clientes são a Dona Marli, bibliotecária do campus e os alunos do campus. Os problemas são: a dificuldade da Dona Marli em controlar datas e processos da biblioteca de forma manual, e dos alunos, que precisam de deslocar até a biblioteca para se informar. O sistema resolve o problema tanto para os biliotecários - automatizando o empréstimo e devolução dos livros para que esse controle não precise ser feito por conta dos profissionais, além das datas, que são definidas no proprio sistema - quanto para os alunos, que podem realizar empréstimos e reservas de livros, consultar volumes disponíveis e acompanhar prazos de qualquer lugar.

## 2. Historias de usuario
​
| # | Historia de usuario |
|---|---|
| HU01 | Como leitor, quero consultar a disponibilidade de um livro, para saber se posso pega-lo emprestado sem ir ate o balcao. |
| HU02 | Como leitor, quero devolver um livro, para nao ficar com pendencia na biblioteca. |
| HU03 | Como bibliotecaria, quero registrar um emprestimo, para saber quem esta com cada exemplar. |
| HU04 | Como bibliotecaria, quero cadastrar um livro novo, para que ele possa ser encontrado no sistema. |
| HU05 | Como bibliotecaria, quero ver os emprestimos atrasados, para cobrar a devolucao. |
| HU06 | Como bibliotecaria, quero que uma multa seja aplicada pelos dias de atraso.
## 3. Requisitos
​
### Requisitos funcionais
​
| # | Requisito funcional | Veio da |
|---|---|---|
| RF01 | O sistema deve permitir que a bibliotecaria cadastre um livro no acervo. | HU04 |
| RF02 | O sistema deve permitir que a bibliotecaria cadastre um leitor. | regra de acesso: so quem tem cadastro leva livro |
| RF03 | O sistema deve permitir que o leitor consulte a disponibilidade de um livro. | HU01 |
| RF04 | O sistema deve permitir que a bibliotecaria registre a devolucao de um livro. | HU02 |
| RF05 | O sistema deve permitir que a bibliotecaria registre o emprestimo de um livro. | HU03 |
| RF06 | O sistema deve calcular a multa pelos dias de atraso | HU6 |
​
### Requisitos nao funcionais
​
| # | Requisito nao funcional |
|---|---|
| RNF01 | A consulta de disponibilidade deve responder em menos de 3 segundos. |
| RNF02 | Somente usuarios identificados como bibliotecarios podem alterar o acervo. |

## 4. Diagramas (feitos em APS)
​
### Casos de uso
​
![Diagrama de casos de uso do BiblioTech](docs/casos-de-uso.svg)
​
### Classes
​
![Diagrama de classes do BiblioTech](docs/classes.svg)

##5. O que o codigo devolveu ao diagram (Aula 37)

- Livro ganhou o atributo disponivel: boolean, porque estaDisponivel() precisa guardar o estado;
- Leitor ganhou livrosEmMaos: int, porque podePegarEmprestado() compara com o limite.

## 6. Como executar

No Codespace, dentro da pasta 'bibliotech':

``` 
javac *.java
java TesteRequisitos
java TelaBiblioteca
```

`TesteRequisitos`confere os requisitos no terminal. `TelaBiblioteca` abre a janela na area de trabalho do Codespace (porta 6080).

## 7. Requisitos e verificacoes

| # | Onde esta no codigo | Como verifico | 
|---|---|---|
| RF01 | `Biblioteca.cadastrarLivro()` | TesteRequisitos: 1 verificacao RF01 |
| RF02 | `Biblioteca.cadastrarLeitor()` | TesteRequisitos: 1 verificacao RF02 |
| RF03 | `Biblioteca.buscarLivro()`e `Livro.estaDisponivel()`; area do acervo na janela | TesteRequisitos: 3 verificacoes RF04 |
| RF04 | `Biblioteca.devolver()`, que chama `Emprestimo;registrarDevolucao()`; bota Devolver | TesteRequisitos: 3 verificacoes RF04 |
| RF05 | `Biblioteca.emprestar()`, que chama Èmprestimo.registrarEmprestimo()`; botao Emprestar | TesteRequisitos: 5 verificacoes RF05 |
| RF06 | 'Emprestimo.getDataPrevista()' | (calculo de prazo aplicado, mas sem multas) | Sem verificação de multas

## 8. O que o Bibliotech ainda nao faz

- HU05: ver os emprestimos atrasados. ~~O emprestimo ainda nao tem prazo.~~
(a base ase do prazo foi implementada em 'dataPrevista' na classe 'Emprestimo', mas a lista de atrasos e multas ainda não funciona)
- RNF02: qualquer pessoa que abre a janela pode emprestar e devolver; nao ha login de bibliotecario.
- Cadastrar livro e leitor pela janela: hoje o cadastro esta no `main`de `TelaBiblioteca`.
- Guardar os dados: ao fechar o programa, os emprestimos se perdem.

## 9. Persistência de Dados
- Banco de dados utilizado: MariaDB.
- Finalidade da classe Conexão: A classe "Conexão" é conectar e comunicar o Java ao banco de dados.
- Responsabilidade da classe LivroDAO: A classe DAO implementa os métodos para cadastrar, atualizar e excluir objetos (nesse caso, livros).
- Métodos implementados e funcionalidades: 
1. `LivroDAO.adicionarlivro()` - Permite adicionar livros ao banco por meio de nome, autor e data de lançamento;
2. `LivroDAO.atualizarlivro()` - Permite modificar as informações presentes nas obras (nome, autor e ano) por meio do identificador;
3. `Biblioteca.excluirlivro()` - Permite excluir uma obra por meio do id;

   ## 9.1 Como executar:
   No Codespace, dentro da pasta bibliotech:
   

   Inicie o MariaDB:
   sudo service mariadb start

   1. Preparação/Variáveis de Conexão
   Configure as variáveis com o usuário e a senha do banco de dados:
   export DB_USER=bibliotech
   read -rs -p "Senha do banco: " DB_PASSWORD
   echo
   export DB_PASSWORD

   2. Teste de Conexão com o Banco de Dados
   Compile a classe de conexão (utilize o mesmo terminal que as variáveis foram configuradas):
   javac -cp ".:lib/*" Conexao.java

   Execute o teste de conexão:
   java -cp ".:lib/*" Conexao

   3. Teste de Persistência:
   A. Inserção
   Edite o arquivo TesteLivroDAO com esse código:
   public class TesteLivroDAO {
    public static void main(String[] args) {
        LivroDAO dao = new LivroDAO();

        boolean resultado = dao.adicionarLivro(
            "Nome",
            "Autor",
            Ano
        );

        System.out.println("Livro adicionado: " + resultado);
    }
}
   
   Compile as classes:
   javac -cp ".:lib/*" Conexao.java LivroDAO.java TesteLivroDAO.java

   Execute:
   java -cp ".:lib/*" TesteLivroDAO

   Confira no MariaDB (descubra o id do objeto adicionado):
   mariadb -u bibliotech -p -h localhost bibliotech

   Execute no prompt do MariaDB:
   SELECT * FROM livros;
   EXIT;

   B. Atualização:
   Edite o main de TesteLivroDAO.java, colocando o id do objeto anterior:
   public class TesteLivroDAO {
    public static void main(String[] args) {
        LivroDAO dao = new LivroDAO();

        // Substitua o '1' pelo ID do livro cadastrado em seu banco
        boolean resultado = dao.atualizarLivro(
            1,
            "Dom Casmurro - Edição Especial",
            "Machado de Assis",
            1899
        );

        System.out.println("Livro atualizado: " + resultado);
    }
}

   Compile e execute:
   javac -cp ".:lib/*" Conexao.java LivroDAO.java TesteLivroDAO.java
   java -cp ".:lib/*" TesteLivroDAO

   Confira no MariaDB:
   mariadb -u bibliotech -p -h localhost bibliotech -e "USE bibliotech; SELECT * FROM livros;"

   C. TESTE DE EXCLUSÃO
   Edite o método main de TesteLivroDAO.java para excluir o registro:
   public class TesteLivroDAO {
    public static void main(String[] args) {
        LivroDAO dao = new LivroDAO();

        // Substitua o '1' pelo ID do livro a ser excluído
        boolean resultado = dao.excluirLivro(1);

        System.out.println("Livro excluído: " + resultado);
    }
}

   Compile e Execute:
   javac -cp ".:lib/*" Conexao.java LivroDAO.java TesteLivroDAO.java
   java -cp ".:lib/*" TesteLivroDAO

   Confira no MariDB se a tabela está sem o registro:
   mariadb -u bibliotech -p -h localhost bibliotech -e "USE bibliotech; SELECT * FROM livros;"

## Banco de dados: como recriar

A estrutura esta em `banco.sql`. No Codespace, dentro da pasta `bibliotech`:

```
sudo service mariadb start
sudo mariadb < banco.sql
```

O arquivo cria o banco `bibliotech` e a tabela `livros`, ja com a coluna `capa`. O usuario `bibliotech` e a senha dele nao estao no arquivo: crie como na aula 42 e informe pelas variaveis `DB_USER` e `DB_PASSWORD`.

## Correcoes da Aula 47

| # | Sintoma | Causa | Onde corrigi | Como verifico |
| -- | -- | -- | -- | -- |
| P1 | livro lido do banco aparecia como emprestado | o construtor com `id` nao iniciava `disponivel` | `Livro.java`| `java -cp ".:lib/*" TesteCorrecoes` |
| P2 | `ALTER TABLE` recusado, erro 1142 | o usuario `bibliotech` nao pode mudar a estrutura | `banco.sql`, rodado como administrador| `DESCRIBE livros;` |
| P3 | o cadastro com validacao nao compilava | a chamada mandava um `Livro` e o DAO recebe titulo, autor e ano | `TelaCadastroLivro.java` | botao Novo livro e `TesteCorrecoes` |
| P4 | a busca dizia "Livro nao encontrado" com o banco parado | o DAO devolvia `null` para dois motivos diferentes| `LivroDAO.java` e `TelaLivros.java`| parar o MariaDB e buscar|

## Leitores (Aula 48)

O cadastro de leitores passou a morar no banco. O caminho de um leitor, da tabela ate a janela:

| Camada | Arquivo | O que faz |
|---|---|---|
| tabela | `banco.sql` (tabela `leitores`) | guarda nome, matricula (sem repeticao) e limite de emprestimos |
| classe | `Leitor.java` | o leitor em Java, agora com o `id` que o banco deu |
| DAO | `LeitorDAO.java` | cadastra, busca por matricula, lista e exclui |
| regras | `ValidadorLeitor.java` | nome e matricula obrigatorios, limite de 1 a 5 |
| janela | `TelaLeitores.java` | formulario de cadastro e tabela dos leitores |
| teste | `TesteLeitores.java` | 7 verificacoes do RF02 contra o banco |

Para conferir:

```
sudo mariadb < banco.sql
javac -cp ".:lib/*" *.java
java -cp ".:lib/*" TesteLeitores
java -cp ".:lib/*" TelaLeitores
```

O que ainda falta: registrar emprestimo e devolucao no banco (hoje eles so existem na memoria, na `TelaBiblioteca`) e os relatorios.

## Emprestimos (Aula 49)

O emprestimo e a devolucao passaram a morar no banco. Um livro esta disponivel quando nao existe emprestimo dele sem data de devolucao: a disponibilidade deixou de ser um atributo e virou uma pergunta ao banco.

| Camada | Arquivo | O que faz |
|---|---|---|
| tabela | `banco.sql` (tabela `emprestimos`) | liga um livro a um leitor, com a data da retirada, o prazo e a data da devolucao; duas chaves estrangeiras |
| regras | `EmprestimoDAO.registrarEmprestimo()` | recusa, com o motivo: livro que nao existe, leitor que nao existe, livro ja emprestado, leitor no limite |
| DAO | `EmprestimoDAO.java` | registra emprestimo e devolucao, responde se um livro esta disponivel, lista os emprestados agora |
| janela | `TelaEmprestimos.java` | o balcao: emprestar, devolver e ver quem esta com cada livro |
| teste | `TesteEmprestimos.java` | 15 verificacoes de RF03, RF04 e RF05 contra o banco |

O prazo de devolucao e de 7 dias (`EmprestimoDAO.PRAZO_DIAS`).

Para conferir:

```
sudo mariadb < banco.sql
javac -cp ".:lib/*" *.java
java -cp ".:lib/*" TesteEmprestimos
java -cp ".:lib/*" TelaEmprestimos
```

O que ainda falta: os relatorios (quem esta atrasado, a situacao do acervo) e uma tela que junte as janelas. A `TelaBiblioteca` da Aula 40 continua no projeto, mas trabalha so na memoria.

## O BiblioTech completo (Aula 50)

As secoes 6 a 8, acima, descrevem a primeira versao do sistema (Aula 41), que trabalhava so na memoria. Esta secao descreve o sistema como ele e hoje, com banco de dados.

### Como executar

No Codespace, dentro da pasta `bibliotech`:

```
sudo service mariadb start
sudo mariadb < banco.sql
export DB_USER=bibliotech
read -rs -p "Senha do banco: " DB_PASSWORD; echo; export DB_PASSWORD
javac -cp ".:lib/*" *.java
java -cp ".:lib/*" TelaPrincipal
```

A `TelaPrincipal` abre na area de trabalho do Codespace (porta 6080) e tem um botao para cada janela: Livros, Leitores, Emprestimos e Relatorios.

### Requisitos, onde estao e como verifico

| # | O que o sistema faz | Onde esta | Como verifico |
|---|---|---|---|
| RF01 | cadastrar um livro | `LivroDAO`, `TelaCadastroLivro` | `TesteCorrecoes` |
| RF02 | cadastrar um leitor | `LeitorDAO`, `TelaLeitores` | `TesteLeitores` |
| RF03 | consultar a disponibilidade de um livro | `EmprestimoDAO.livroDisponivel()`; relatorio Acervo e situacao | `TesteEmprestimos`, `TesteRelatorios` |
| RF04 | registrar a devolucao | `EmprestimoDAO.registrarDevolucao()`, `TelaEmprestimos` | `TesteEmprestimos` |
| RF05 | registrar o emprestimo | `EmprestimoDAO.registrarEmprestimo()`, `TelaEmprestimos` | `TesteEmprestimos` |
| HU05 | ver os emprestimos atrasados | `RelatorioDAO.emprestimosAtrasados()`, `TelaRelatorios` | `TesteRelatorios` |

Os quatro relatorios: Acervo e situacao, Emprestados agora, Atrasados e Por leitor.

Para rodar todos os testes:

```
java -cp ".:lib/*" TesteCorrecoes
java -cp ".:lib/*" TesteLeitores
java -cp ".:lib/*" TesteEmprestimos
java -cp ".:lib/*" TesteRelatorios
java TesteRequisitos
```

### O que o BiblioTech ainda nao faz

- RNF02: nao ha login. Qualquer pessoa que abre o sistema pode cadastrar, emprestar e devolver.
- Dois balcoes ao mesmo tempo: o emprestimo pergunta e depois grava, sem transacao.
- Renovar emprestimo, cobrar multa e excluir leitor pela janela.
- A `TelaBiblioteca` da Aula 40 continua no projeto como registro da primeira versao; ela nao usa o banco.