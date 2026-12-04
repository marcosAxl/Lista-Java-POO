RESPOSTAS:

1. Hierarquia das exceções em Java

Hierarquia
text
Object
└── Throwable
├── Error                          (problemas graves da JVM)
└── Exception                      (condições tratáveis pela aplicação)
├── IOException, SQLException (checked)
└── RuntimeException          (unchecked)
Diferenças
Classe	Descrição	Exemplos	Deve ser tratada?
Throwable	Superclasse de tudo que pode ser lançado com throw ou capturado com catch.	—	—
Error	Falhas graves e geralmente irrecuperáveis da JVM.	OutOfMemoryError, StackOverflowError	Não
Exception	Condições recuperáveis que a aplicação pode tratar. As checked exigem try/catch ou throws.
IOException, SQLException	Sim (checked)
RuntimeException	Subclasse de Exception; suas filhas são unchecked e normalmente indicam bugs de programação.
NullPointerException, ArrayIndexOutOfBoundsException	Não é obrigatório

2. try-with-resources

Pergunta: Explique o que é o bloco try-with-resources e quando ele deve ser usado. Quais interfaces são compatíveis com esse recurso?

O que é

Estrutura que fecha automaticamente os recursos declarados no cabeçalho do try, mesmo que ocorra uma exceção. Isso elimina a necessidade de um bloco finally com close() manual.

Quando usar

Sempre que trabalhar com recursos que precisam ser fechados, como:

arquivos e streams;
conexões com banco de dados;
sockets.
Interfaces compatíveis
AutoCloseable: interface base exigida pelo recurso.
Closeable: estende AutoCloseable, portanto também é compatível.

Exemplo
java

try (BufferedReader br = new BufferedReader(new FileReader("a.txt"))) {
System.out.println(br.readLine());
} catch (IOException e) {
e.printStackTrace();
}

3. Multi-catch (Java 7)

Pergunta: O que é o recurso de multi-catch introduzido no Java 7?
Qual o principal cuidado que se deve ter ao utilizá-lo?

O que é

Permite tratar vários tipos de exceção em um único bloco catch, separando-os com |.
Evita código duplicado quando o tratamento é o mesmo.

Exemplo
java
try {
} catch (IOException | SQLException e) {
System.out.println("Erro: " + e.getMessage());
}

Principal cuidado

Os tipos listados não podem ter relação de herança entre si.
