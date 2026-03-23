1) Classe Veiculo.java

1.1 - Somente de bater os olhos nos atributos que o estágiario deixou é possível identificar um problema.
Os atributos são vagos e se você não para tentar entender o código, o atributo pl acaba sendo dificil de compreender.
   
Então como primeiro ajuste atualizei o nome dos atributos para :

-individuo -> proprietario;
-pl -> placa;
-gas - > nivelCombustivel;

O nível de combustível por se tratar de números eu alterei para double
Também já realizei a classificação e alterei os atributos para private.

1.2 - Para garantir que tenhamos os dados válidos do objeto assim que ele nascer coloquei como obrigatorio:
-proprietario;
-placa;
-nivelCombustivel;

1.3 - Fiz inclusao do Get e Set para os atributos ajustados
proprietario;
placa;
nivelCombustivel; 

1.4 
No meu entendimento o "void adicionar" e "void gasta" que o estágiario criou tem diversos problemas
O primeiro é que ele não faz nenhuma validação de valor negativo como fizemos no FiapRide, ou seja a pessoa pode adicionar 
um combustível negativo
E o gas que eu transformei em nivelCombustivel ele é private agora, então ele não conseguiria adicionar a gas uma informação sem usar o set.
Então o correto é primeiro garantir que o Combustível não seja negativo

1.5
Com isso fiz o aperfeiçoamento da void do estágiario, já usamos o nome dos meus novos atributos.
Criei o "abastecer", onde eu valido se a qtd > 0 , seguimos += quantidade. Agora qtd <0 não temos como seguir
O mesmo para consumirCombustivel, eu entendi que a void gasta do estágiario, buscava saber quando foi gasto, ou o quanto foi consumido.



2) Classe SistemaPrincipal.java

2.1 -
Primeiramente crio o objeto de forma correta e cadastro meu primeiro veiculo.
Coloquei o saldo inicial como (20);

2.2 -
Inseri valores para o Veículo que cadastrei
-abastecer(50);
-consumirCombustivel(30);

2.3 - Apresento os resultados Finais :
-Quanto foi Abastecido
-Propriétario
-Placa
-Nivel atual de Combustível



