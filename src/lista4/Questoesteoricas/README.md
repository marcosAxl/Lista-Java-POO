
Respostas:


1-

1) Verdadeira. Os construtores não são herdados pelas subclasses.

2) Falsa. O relacionamento “tem um” é feito por composição ou agregação. A herança representa o relacionamento “é um”.

3) Falsa. Redefinir um método com a mesma assinatura é chamado de sobrescrita (override), não sobrecarga (overload).

2-

O private protege os atributos, impedindo o acesso direto pelas subclasses e mantendo o encapsulamento.
Já o protected permite que as subclasses acessem esses atributos e métodos com mais facilidade.
Portanto, private oferece mais proteção, enquanto protected facilita o uso da herança.

3-

Quando um objeto de uma subclasse é criado, o construtor da superclasse é executado primeiro para inicializar os atributos herdados.
Essa chamada pode ser feita com super() ou automaticamente pelo Java.
Isso é necessário para garantir que a parte herdada do objeto seja inicializada corretamente.