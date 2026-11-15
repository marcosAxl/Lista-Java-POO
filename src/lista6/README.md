RESPOSTAS:

1.O Java Collections Framework (JCF) é um conjunto de interfaces,
classes e algoritmos do pacote java.util que serve para armazenar,
buscar e manipular grupos de objetos de forma padronizada.
Em vez de cada programador criar suas próprias estruturas de dados,
o Java já oferece prontas e testadas, como listas (ArrayList),
conjuntos (HashSet), filas (ArrayDeque) e mapas (HashMap).
O framework é formado por três partes: as interfaces (Collection, List, Set, Queue, Map),
que definem o que cada estrutura faz; as implementações (ArrayList, HashSet, TreeMap...),
que definem como isso é feito; e os algoritmos da classe Collections, como ordenar, buscar e embaralhar.

BENEFICIOS:
I.Tamanho dinâmico: um array tem tamanho fixo definido na criação.
Uma coleção cresce e diminui sozinha conforme você adiciona ou remove elementos.

II.Métodos prontos: com arrays você só tem acesso por índice.
Com coleções você usa add, remove, contains, sort, entre outros, sem escrever essa lógica manualmente.

III.Variedade de estruturas: o array é apenas uma sequência indexada.
O JCF oferece listas, conjuntos sem repetição, filas, pilhas e mapas de chave e valor,
cada um adequado a um tipo de problema.

IV.Segurança de tipos: com generics (List<String>), o compilador impede que você coloque um tipo errado dentro da coleção.

V.Flexibilidade: é possível declarar List<String> lista = new ArrayList<>() e
trocar depois para LinkedList sem alterar o resto do código, pois você depende da interface e não da implementação.

VI.Integração com recursos modernos: coleções funcionam diretamente com for-each, lambdas e Streams.

2.List é uma sequência ordenada de elementos. Ela mantém a ordem em que os itens foram inseridos,
permite acessar qualquer elemento pela posição (índice) e aceita elementos repetidos.
Usar quando a ordem importa ou quando pode haver repetição. Exemplos: itens de um carrinho de compras,
histórico de transações, músicas de uma playlist.

ex:
List<String> playlist = new ArrayList<>();
playlist.add("Música A");
playlist.add("Música A");
System.out.println(playlist.get(0));

Set é um conjunto de elementos únicos. Ele não aceita duplicatas: se você tentar adicionar um elemento que já existe,
a inserção é ignorada. Não possui índice, e a ordem depende da implementação usada (HashSet, LinkedHashSet ou TreeSet).
Usar quando a unicidade é a regra. Exemplos: e-mails já cadastrados, tags de um post, IDs de itens já processados

ex:
Set<String> tags = new HashSet<>();
tags.add("java");
tags.add("java"); 

Map guarda pares de chave e valor. Cada chave é única e aponta para um valor,
e esse valor pode se repetir em chaves diferentes. A busca é feita pela chave, o que é muito rápido.
É a única das três que não estende a interface Collection.
Usar quando você precisa associar uma informação a outra e recuperá-la rapidamente.
Exemplos: contar a frequência de palavras, guardar usuários indexados por e-mail, criar um cache, montar um dicionário.

ex:
Map<String, Integer> estoque = new HashMap<>();
estoque.put("caneta", 50);
estoque.put("lápis", 30);
System.out.println(estoque.get("caneta"));

3.
I.HashSet

Usa uma tabela hash internamente. Não garante nenhuma ordem:
os elementos podem aparecer em qualquer sequência ao percorrer o conjunto.
Busca, inserção e remoção têm complexidade O(1) em média, o que o torna o mais rápido dos três.
É também o que consome menos memória. Aceita um elemento null.

II.LinkedHashSet

Funciona como o HashSet, mas mantém além da tabela hash uma lista duplamente encadeada ligando os elementos.
Por isso preserva a ordem de inserção: ao percorrer o conjunto,
os elementos aparecem na mesma ordem em que foram adicionados.
Busca, inserção e remoção também são O(1) em média, com um custo pequeno a mais por manter a lista.
O uso de memória é intermediário, pois cada elemento guarda ponteiros extras. Aceita um elemento null.

III.TreeSet

Usa uma árvore rubro-negra (uma árvore binária balanceada) internamente.
Mantém os elementos sempre ordenados, seguindo a ordem natural (como ordem alfabética ou numérica)
ou um Comparator informado por você. Busca, inserção e remoção têm complexidade O(log n),
mais lentas que as dos outros dois, mas em troca ele oferece operações como first(), last() e headSet().
É o que usa mais memória, pois cada nó da árvore guarda referências para filhos e informação de balanceamento.
Não aceita null com a ordenação natural.