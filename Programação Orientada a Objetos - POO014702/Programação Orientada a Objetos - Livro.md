## **PROGRAMAÇÃO ORIENTADA A OBJETOS** 

**CURSO TÉCNICO EM INFORMÁTICA PARA INTERNET** 





## **<mark>CRÉDITOS</mark>** 

**Equipe IFSC - Santa Catarina Professor** 

Marcos André Pisching 

**Equipe Designa Design Instrucional Coordenação de Projeto** 

Cíntia Costa 

Ester Konig 

**Coordenação Design Instrucional** Emily Mercuri 

**Design Instrucional** Claudete Maria Cossa 

**Design Gráfico** Ayrin Barboza 

**Revisão ortográfica** 

Priscila Verçosa 

**Este trabalho está licenciado sob CC BY-NC 4.0** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Ficha catalográf</mark> i** **<mark>ca</mark>** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Apresentação</mark>** 

### <mark>Bem -vindo(a)</mark> 

Aprender Lógica de Programação por si só já é de extrema importância para quem está iniciando no mundo da programação de sistemas computacionais. Entender a lógica e as estruturas básicas de programação são fundamentais para determinar as instruções de entrada, os processos e as saídas que o programa deve seguir, de forma a atender aos requisitos e ao funcionamento esperado do problema proposto. No entanto, para avançar na programação, é importante adquirir conhecimentos, habilidades e técnicas para melhor escrever e estruturar um programa de computador. 

Esta unidade curricular aborda a Programação Orientada a Objetos (POO), introduzindo conceitos essenciais que, quando aplicados na implementação de programas de computador, contribuem para a criação de softwares escaláveis, de fácil manutenção, com código legível e de melhor reaproveitamento. 

A disciplina de POO é essencial na formação de alunos de cursos na área da computação, mais precisamente na linha da programação de sistemas computacionais. Na sua formação, essa disciplina tem forte relação com muitas outras unidades curriculares do curso, tais como, Desenvolvimento Web, Serviços Web, Programação para Dispositivos Móveis e Projeto de Sistemas Orientados a Objetos. 

Na carreira profissional, a Programação Orientada a Objetos é utilizada em larga escala, pois, dentre muitas vantagens se destacam as oportunidades de trabalho, a facilidade da manutenção e evolução dos sistemas computacionais, além de ser a base para Linguagens de Programação bastante difundidas na área de programação, entre elas, Java, C++, C#, Python e PHP. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



Tenha em mente que Programação Orientada a Objetos não é uma Linguagem de Programação, e sim uma metodologia, um paradigma de programação. Por isso, quando usar uma Linguagem Orientada a Objetos, entenda que a Linguagem fornece suporte à POO. Por exemplo, Java suporta a POO. 

Por motivo dos tamanhos de códigos apresentados neste e-book, os programas de exemplo não têm interação direta com o usuário para a entrada de dados. Para fins de demonstração, as entradas são realizadas por meio de literais explícitos. No entanto, deixo um projeto de exemplo no git da disciplina para demonstrar como a entrada pode ser realizada por meio de requisições ao usuário. 

###### **Projeto: prj-entrada-de-dados-console** 

O projeto foi implementado usando de conceitos da orientação a objetos e pode ser utilizado como referência para implementação dos seus projetos quando for necessário fazer a interação com o usuário. 

Vamos começar? 

**Todos os projetos desenvolvidos nesta disciplina foram implementados na IDE Eclipse e estão disponíveis no repositório POO-Programacao-Orientada-a-Objetos do Github. Acesse** 

### **<mark>Objetivos</mark>** 

- Apresentar um breve contexto dos paradigmas de programação; 

- Compreender o paradigma de programação orientada objetos (POO); 

- Interpretar modelos e implementar soluções de acordo com a POO por meio de diagramas da UML; 

- Aplicar boas práticas de programação usando recursos da POO. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>SUMÁRIO</mark>** 



|1. Paradigma de Programação|**3**|
|---|---|
|2<br>.<br>Paradigma de Programação Orientado a Objetos|**4**|
|3<br>.<br>Pilares da Orientação a Objetos|**11**|
|4<br>.<br>Classes e Objetos|**19**|
|5<br>.<br>Atributos e Métodos|**39**|
|6<br>.<br>Encapsulamento|**78**|
|7<br>.<br>Associação de classes|**105**|
|8. Tipo enumerado - enum|**137**|
|9. Herança|**147**|
|10. Classes associativas|**201**|
|11. Associação por dependência|**212**|
|12. Exceções|**222**|
|13<br>. Pacotes|**232**|
|Finalizando|**238**|
|Referências|**239**|



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **1. Paradigmas de Programação** 

Antes de começarmos a falar de Programação Orientada a Objetos, precisamos falar de paradigmas de programação. O termo paradigma em si, no contexto da programação, é uma forma de abordar um problema (Bezerra, 2015). Para Silva, Leite e Oliveira (2019) paradigma de programação é um modelo para a resolução de problemas e fundamenta as regras básicas de todas as linguagens de programação. 

Desta forma, um paradigma representa um padrão de pensamento que orienta um conjunto de atividades relacionadas. Com base no conceito de paradigma, Sebesta (2018) divide as linguagens de programação em quatro categorias: 



<!-- Start of picture text -->
01 02<br>Imperativas Lógicas<br>03 04<br>Funcionais Orientadas a objetos<br><!-- End of picture text -->

Elas se enquadram como paradigmas de programação, e podem ser classificadas em imperativo e declarativo. 

Segundo Silva, Leite e Oliveira (2019) apud Simão (2018), o paradigma de programação imperativo contempla o paradigma procedural e o paradigma orientado a objetos. Por outro lado, o paradigma de programação declarativo subdivide-se em paradigma funcional e paradigma lógico. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>3</mark>** 



<mark>A f</mark> i <mark>gura a seguir apresenta a divisão dos paradigmas de programação.</mark> 

<mark>Paradigmas de programação</mark> 



<mark>Fonte: Adaptada de Silva, Leite e Oliveira (2019).</mark> 

Os paradigmas de programação não são o foco deste estudo, mas saber que existem outros além da orientação a objetos é de extrema importância. Portanto, nos próximos capítulos, vamos nos concentrar no estudo do paradigma de programação orientado a objetos. 

## **2. Paradigma de Programação Orientado a Objetos** 

De acordo com Bezerra (2015), o paradigma de programação orientado a objetos visualiza um sistema de software como uma coleção de agentes interconectados chamados objetos. Neste cenário, cada objeto é responsável por realizar tarefas específicas. Ainda, para Bezerra (2015), para cumprir com algumas tarefas sob sua responsabilidade, um objeto pode ter que interagir com outros. Assim sendo, afirma-se que é pela interação entre objetos que uma tarefa computacional é realizada. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>4</mark>** 



**Na programação orientada a objetos (POO), então, aplicamos o paradigma orientado a objetos. Desta forma, a programação gira em torno do conceito de objeto que é comumente representado por seus atributos e comportamentos, além da forma como interagem com outros objetos para formar um todo em um ecossistema (o sistema de software).** 

Um grande destaque para a aplicação da POO é a definição de tipos de dados estruturados heterogêneos, que permite representar uma entidade com vários dados. É natural que até o presente momento do estágio da aprendizagem de programação neste curso, você tenha praticado o uso de variáveis simples de tipos de dados primitivos elementares fornecidas pela própria linguagem de programação, tais como **_int_** _,_ **_long_** _,_ **_float_** _,_ **_char_** e **_double_** . 

Para exemplificar o parágrafo anterior, é natural que você tenha feito declarações como as que seguem: 

###### **<mark></> Código na área</mark>** 

**int quantidade; long codigo; double preco; float desconto; char tipo;** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>5</mark>** 



Embora esses dados sejam úteis, muitas vezes, quando tratados isoladamente, nos dão pouca informação. Assim sendo, comumente será necessário criar representações a partir do uso de tipos primitivos elementares e outros tipos para criarmos estruturas mais complexas que representam entidades - objetos. Com a POO, teremos a liberdade de criar as próprias representações de acordo com o contexto do sistema, indo além dos tipos de elementos. Esses tipos são criados pelo próprio programador, de tal modo que um **Produto** , por exemplo, será uma estrutura heterogênea composta por atributos como **código** , **nome** , **descrição** , **preço** e **quantidade.** 

Nota-se que os tipos de dados elementares são fornecidos pela própria linguagem de programação. 

**Deu bug?** 

**E se você desejasse representar tipos que não existem na linguagem, tais como um Produto, um Estoque, um Cliente ou um Fornecedor?** 

<mark>Será comum então as declarações de variáveis como no exemplo a seguir:</mark> 

###### **<mark></> Código na área</mark>** 

**Produto umProduto; //a variável umProduto do tipo Produto Fornecedor fornecedor; //variável fornecedor do tipo Fornecedor Estoque estoqueDoProduto; //variável estoqueDoProduto do tipo Estoque Cliente cliente1, cliente2; //variáveis cliente1 e cliente2 do tipo Cliente** 

O paradigma de programação orientado a objetos se baseia em **conceitos do mundo real** ao utilizar a ideia de **objetos** . Assim como objetos do mundo real, os objetos na POO têm características (atributos) e comportamentos (métodos). Por exemplo: 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>6</mark>** 



# **<mark>01</mark>** 

###### **<mark>Carro</mark>** 

Tangível no mundo real, um carro tem atributos como cor, marca e modelo, e comportamentos como acelerar e frear. Na POO, isso é representado por uma **classe** Carro com atributos e métodos correspondentes. 

# **<mark>02</mark>** 

###### **<mark>Conta bancária</mark>** 

Intangível no mundo real, mas pode ser modelada com atributos como saldo e número da conta, e métodos como depositar e sacar. 

Cabe lembrar que **objetos tangíveis** são aqueles que podem ser percebidos fisicamente, ou seja, todo aquele que possui uma presença física que pode ser tocada e vista. Os objetos tangíveis têm dimensões e peso e ocupam um lugar no espaço no mundo real, por exemplo, canetas, carros, livros e eletrodomésticos. 

Já os **objetos intangíveis** são aqueles que não têm uma presença física. Eles não podem ser tocados ou vistos diretamente, pois representam conceitos, ideias ou entidades abstratas. Exemplos de objetos intangíveis são: viagem, conta bancária, ordem de serviço, venda. 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>7</mark>** 



Na POO cada **objeto** é representado por uma **classe** . Pela forma como observamos os **objetos** do mundo real, temos plena condições de separá-los por suas características, isto é, identificar a qual **classe** o **objeto** pertence, a isso chamamos de operação de classificação. Por exemplo, em uma sala de aula com 30 alunos, assumimos que esses são **30 objeto** s alunos da **classe** Aluno. Um curso tem vários professores, logo, temos **objetos** professores que são representados por uma **classe** Professor. Embora os termos **objeto** e **classe** já estejam evidentes nessa introdução, vale destacar que serão tratados com mais profundidade em capítulos seguintes. 

De acordo com Bezerra (2015), um sistema de software orientado a objetos consiste em objetos que colaboram uns com os outros, cujo objetivo é realizar as funcionalidades do sistema. Nesse cenário, cada objeto é responsável por tarefas específicas, um contribui com o auxílio de outros para que o sistema possa executar as operações desejadas. Por exemplo, no contexto de um sistema de controle acadêmico, são objetos relevantes: professores, alunos, turma, disciplinas e cursos. No contexto de um sistema de vendas, conforme os estudos da disciplina de Análise de Sistemas, os objetos são o produto, fornecedor, cliente, venda e os itens de venda. 

**Nesses casos, cada objeto tem sua importância no contexto ao qual eles pertencem, que de fato fazem maior sentido quando olhamos para cada um deles e suas interações e percebemos a forma como eles interagem entre si para formar o sistema todo.** 

Diante do exposto, é possível perceber que dependendo do contexto alguns objetos envolvidos são de total relevância, por outro lado, outros são irrelevantes. Por exemplo, faz pouco sentido tratar de conceitos de Produto quando estamos falando de Sistema Acadêmico, ou de Aluno quando estamos falando de Sistema de 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>8</mark>** 



<mark>Vendas. Sim, eles existem, mas é preciso contextualizar.</mark> 



Você pode estar se perguntando, por que devo estudar o paradigma orientado a objetos para programas? 

Entre tantos motivos, um deles é desenvolver boas práticas de programação. Até o momento, você deve ter construído pequenos programas que resolvem problemas mais pontuais e que são resolvidos em um único arquivo Java controlado pelo método **_main_** . 

**Deu bug?** 

**Mas e se o domínio do problema fosse um sistema de controle acadêmico ou um sistema para gerenciar o computador de bordo de uma aeronave?** 

Certamente escrever toda a solução em um único arquivo seria um tanto desafiador, pra não dizer impraticável. Assim sendo, devemos pensar o problema em módulos, em partes que se comunicam para formar o todo, cada qual com sua preocupação. Você verá ao longo deste livro que qualquer solução programável não mais será feita em único arquivo. No sentido de entender melhor essa questão de contextualização, vamos entrar no estudo sobre os pilares da orientação a objetos. 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>9</mark>** 



Segundo Bezerra (2015, n. p.), “Alan Kay, um dos pais do paradigma da orientação a objetos, formulou a chamada “analogia biológica”. Com essa analogia um sistema de software foi imaginado como o funcionamento de um ser vivo. Por meio dela, ele imaginou um sistema de software que funcionasse como um ser vivo. Nesse sistema, cada “célula” interagiria com outras células através do envio de mensagens com o objetivo de realizar um objetivo comum. Além disso, cada célula se comportaria como uma unidade autônoma. De uma forma mais geral, Kay pensou em como construir um sistema de software a partir de agentes autônomos que interagem entre si. Ele estabeleceu então os seguintes princípios da orientação a objetos”. 





1. Qualquer coisa é um objeto. 

2. Objetos realizam tarefas por meio da requisição de serviços a outros objetos. 

3. Cada objeto pertence a uma determinada classe. Uma classe agrupa objetos similares. 

4. A classe é um repositório para comportamento associado ao objeto. 

5. Classes são organizadas em hierarquias. (Bezerra, 2015, n. p.) 







**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>10</mark>** 



## **3. Pilares da Orientação a Objetos** 

Cada um desses pilares oferece princípios e práticas que promovem a modularidade, reutilização de código, flexibilidade e manutenção, permitindo a construção de software robusto e escalável. Nos tópicos a seguir, serão explicados cada um desses conceitos. Por enquanto, não nos preocuparemos com a forma como são implementados. 

**Para estruturar e desenvolver sistemas usando POO de maneira eficaz, é fundamental compreender seus quatro pilares essenciais: encapsulamento, herança, polimorfismo e abstração.** 

Conforme já apresentado, a Programação Orientada a Objetos (POO) é um paradigma de programação que organiza o software em unidades chamadas objetos, que representam entidades do mundo real ou conceitos abstratos. 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>11</mark>** 



### **<mark>Encapsulamento</mark>** 

Encapsulamento é o princípio de agrupar dados e métodos que operam sobre esses dados em uma única unidade, a classe. Ele também controla o acesso aos dados, protegendo-os de modificações não autorizadas. 

Os benefícios oferecidos pelo encapsulamento estão relacionados à segurança e modularidade. 

**1.** 

###### **<mark>Segurança</mark>** 



<mark>Oferece proteção aos dados contra acessos e modifcações indevidas.</mark> i 

###### **<mark>Modularidade</mark>** 

###### **2.** 



Permite a separação de preocupações, facilitando a manutenção e a compreensão do código. 

Por meio do encapsulamento, é possível esconder a complexidade e garantir a proteção dos dados, evitando que sejam modificados sem passar devidamente por regras de negócios do projeto. Carvalho (2024), faz uma analogia com o mundo real usando uma consulta médica como exemplo, o que torna clara a definição. De acordo com seu exemplo, o tratamento de um paciente com resfriado poderia ser complexo (como observamos a seguir) e até mesmo assustador do ponto de vista do paciente. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>12</mark>** 

<mark>Receituário complexo para um tratamento médico</mark> 





<mark>Fonte: Adaptada de Carvalho (2024).</mark> 

Por outro lado, a complexidade pode ser minimizada ao tratar o encapsulamento, isto é, receitar ao paciente um medicamento na forma de cápsula devidamente manipulado ou industrializado. Observe na próxima figura. 

###### <mark>Aplicando o encapsulamento na receita</mark> 



<mark>Fonte: Adaptada de Carvalho (2024).</mark> 

Tomando como exemplo a analogia de Carvalho (2024) sobre o conceito de encapsulamento, qual seria a forma mais segura e eficaz para a administração do medicamento no tratamento de uma doença? Certamente a segunda forma é mais segura e eficaz, já que não há com o que se preocupar em relação à dosagem de substâncias que compõem o medicamento, pois isso quem fará é a indústria farmacêutica, que cuidará de encapsular a fórmula e dará garantias a partir da realização de muitos ensaios clínicos e testes para garantir a eficácia do medicamento. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>13</mark>** 



### **<mark>Herança</mark>** 

A Herança é o mecanismo pelo qual é possível o reuso de códigos, de forma que uma classe (subclasse) pode herdar atributos e métodos de outra (superclasse). Isso permite a criação de uma hierarquia de classes promovendo a reutilização de código. 

Assim, os benefícios da herança giram em torno da reusabilidade e extensibilidade. 

**01** 

###### **Reusabilidade** 

Facilita o reuso de código já existente. 

#### **02 Extensibilidade** 

Permite a criação de novas funcionalidades com base em classes existentes. 

###### **Facilidade de Manutenção** 

**03** 

Alterações na superclasse se refletem automaticamente nas subclasses. 

#### **04 Hierarquia Lógica** 

Facilita a compreensão do relacionamento entre classes e promove um design mais organizado. 

<mark>Algumas das características da Herança são destacadas a seguir:</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>14</mark>** 



###### **Reuso de Código** 

Permite que subclasses reutilizem atributos e métodos definidos na superclasse, evitando duplicação de código. Exemplo: uma classe Veiculo pode ter métodos como mover e parar, que podem ser reutilizados por subclasses como Carro e Bicicleta. 

###### **Especialização** 

Subclasses podem adicionar atributos e métodos específicos, além de redefinir métodos da superclasse (sobrescrita). Exemplo: a classe Carro pode adicionar o método abrirPorta e redefinir o método mover para comportamentos específicos de um carro. 









###### **Hierarquias de Classe** 

Facilita a organização de classes em estruturas hierárquicas. Exemplo: a classe Animal pode ser a superclasse de Mamifero, que por sua vez pode ser a superclasse de Cachorro e Gato. 

###### **Polimorfismo** 

A herança facilita o polimorfismo, permitindo que objetos de subclasses sejam tratados como objetos da superclasse. Exemplo: um método que aceita um objeto do tipo Veiculo pode receber objetos do tipo Carro ou Bicicleta. 

<mark>Outro princípio é o Polimorf</mark> i <mark>smo, que você pode acompanhar a seguir.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>15</mark>** 



### **<mark>Polimorf</mark> i** **<mark>smo</mark>** 

Polimorfismo é um princípio da POO que permite que uma única interface seja usada para representar diferentes tipos de objetos. Isso significa que o mesmo método pode ter diferentes implementações dependendo do objeto que o invoca. Por exemplo, se os veículos se **movem** e **param** , é possível descrever uma interface **Movimento** declarando os dois métodos: **mover** e **parar** . A partir dessa declaração, toda subclasse **veículo** deve **declarar** a interface **Movimento** e **implementar** os métodos **mover** e **parar** de forma apropriada de acordo com o tipo de veículo. Por exemplo, um caminhão aciona o sistema de freio a ar para travar as rodas, por outro lado, um carro aciona o sistema de freios a disco para bloquear as suas rodas. 

Assim, nota-se que tanto o caminhão quanto o carro (que são subclasses de veículos) têm sistemas de frenagem para travar as rodas, no entanto, os comportamentos e as formas de acionamento são diferentes. A certeza que temos é que ao acionar os freios ambos os veículos devem diminuir a velocidade até parar. Com a aplicação do polimorfismo, teremos a garantia de que, se um método for declarado, uma implementação adequada haverá de existir. 

Os reais benefícios do polimorfismo são: 

###### **Flexibilidade** 

**1** 

Permite o uso de uma interface comum para diferentes tipos de objetos, tornando o código mais flexível e extensível. 

###### **Reutilização de Código** 

**2** 

Promove a reutilização de código, pois métodos genéricos podem ser definidos na superclasse e especificados nas subclasses conforme necessário. 

###### **Facilidade de Manutenção** 

**3** Reduz a necessidade de múltiplas verificações de tipo e condições, simplificando a manutenção e atualização do código. 

<mark>Temos, também, o processo da abstração. Acompanhe!</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>16</mark>** 



### **<mark>Abstração</mark>** 

A **abstração** é um dos pilares fundamentais da Programação Orientada a Objetos (POO), que se refere ao processo de simplificação da complexidade de um sistema ao focar apenas nos aspectos essenciais de um objeto, enquanto oculta os detalhes de implementação.  Em POO, a abstração é alcançada por meio de **classes abstratas** e **interfaces** que definem um conjunto de métodos que devem ser implementados pelas **classes concretas** . Isso permite que os desenvolvedores trabalhem com conceitos de alto nível sem se preocupar com os detalhes internos dos objetos. Aplica-se o conceito de abstração em situações em que **conceitos muito genéricos** requerem **especialização** para tratar das **especificidades de objetos** . 

**Por exemplo, clientes de banco podem ter diferentes tipos de contas, como conta corrente e conta poupança. Ambas são da superclasse Conta, mas cada uma delas tem suas particularidades.** 

Para evitar incertezas em relação ao tipo de **Conta** do cliente, o importante é assumir que existe um tipo **abstrato Conta** e duas **subclasses concretas ContaPoupanca** e **ContaCorrente** . Neste caso, sabe-se que ambas são contas, mas para qualquer tipo de movimentação (por exemplo, um saque ou depósito) é necessário ter a certeza em qual conta está ocorrendo um determinado tipo de movimentação. Aplicando-se o conceito de abstração na POO, apenas as **classes Concretas** podem se tornar objetos, por outro lado, **classes Abstratas** não têm essa possibilidade. Desta forma, jamais será possível instanciar um objeto genérico ( **Conta** ), fazendo com que as  movimentações ocorram apenas em objetos concretos do tipo **ContaPoupanca** ou **ContaCorrente** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>17</mark>** 



<mark>Os principais benefícios da Abstração na POO concentram-se na:</mark> 

# **<mark>01</mark>** 

###### **<mark>Facilidade de Uso</mark>** 

Proporciona uma maneira simples de interagir com objetos complexos, sem a necessidade de compreender sua implementação interna. Exemplo: um desenvolvedor pode usar a **interface Forma** para desenhar diferentes formas geométricas, sem precisar saber como cada forma é desenhada. 

# **<mark>02</mark>** 

###### **<mark>Flexibilidade</mark>** 

Permite que a implementação de um objeto seja alterada sem impactar as partes do sistema que interagem com ele. Exemplo: a implementação do método **calcularArea** pode ser modificada na **classe Circulo** sem afetar outras classes que utilizam a **interface Forma.** 

Depois de ter se familiarizado com alguns termos sobre paradigmas de programação e a programação orientada a objetos, é o momento de explorar, tanto na teoria quanto na prática, os conceitos relacionados a POO. 

**Tratando-se da implementação dos conceitos da orientação a objetos, neste e-book, sempre utilizaremos conteúdos explorados nas disciplinas de Análise e Projeto de Sistemas, mais precisamente dos modelos conceituais e diagramas de classes da UML (** **_Unified Modeling Language_ ).** 

<mark>Para saber sobre classes e objetos, conf</mark> i <mark>ra o próximo tópico.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>18</mark>** 



## **<mark>4. Classes e Objetos</mark>** 

Na POO a implementação é baseada em dois conceitos primordiais, as classes e os objetos. Esses termos foram citados em parágrafos das seções anteriores. No entanto, o que significa cada um deles? 

Uma **classe** é um modelo ou um _blueprint_ a partir do qual objetos são criados. A classe é uma representação ou tipo de um determinado objeto. Ela define um conjunto de atributos e métodos que caracterizam qualquer objeto que pertença à classe. Em termos simples, uma classe pode ser vista como uma descrição genérica de algo no mundo real. 





É importante notar que uma classe é uma abstração das características de um grupo de coisas do mundo real. Na maioria das vezes, as coisas do mundo real são muito complexas para que todas as suas características sejam representadas em uma classe. Além disso, para fins de modelagem de um sistema, somente um subconjunto de características pode ser relevante. Portanto, uma classe representa uma abstração das características relevantes do mundo real. (Bezerra, 2015, s.p.) 



Para exemplificar o conceito de classe como um _blueprint_ , imagine um carro Fusca (claro, você pode imaginar outro carro que você conheça para uma analogia). Se não conhece o Fusca, confira a seguir uma imagem para lembrar desse clássico da marca Volkswagen. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>19</mark>** 



Veja esse Fusca como um objeto, em tempo, imagine quanto deles existiram (e ainda existem). Cada um deles é tratado como um objeto de um mesmo tipo, o Fusca. <mark>Fonte: Autoesporte</mark> 

Assim, para se chegar a esse objeto definitivo e concreto, de modo que pudesse ter ido para uma linha de produção industrial, antes de mais nada, esse objeto foi modelado e projetado por engenheiros, que a partir do conhecimento de objetos reais projetaram o modelo de um carro, conforme pode ser observado na próxima figura. 

<mark>Blueprint de Fusca</mark> 



<mark>Fonte: Pinterest ([2024]).</mark> 

Uma vez prototipado, testado e validado, o projeto é consolidado e plantas industriais são montadas para produzir milhares de objetos Fusca a partir de um único projeto. Acompanhe as duas figuras a seguir. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>20</mark>** 



Linha de montagem de Fuscas da fábrica de São Bernardo do Campo 



<mark>Fonte: Memorial da Resistência de São Paulo ([2024]).</mark> 

Pátio da fábrica da Volkswagen em São Bernardo do Campo 



<mark>Fonte: MIAU - Museu da Imprensa Automotiva ([2024]).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>21</mark>** 



Com base na sequência de imagens, é possível observar que a partir da Classe (o blueprint de Fusca) que representa o objeto Fusca vários objetos são produzidos. Assim é na POO, ou seja, para existirem os objetos, é necessário conhecer o **domínio do problema** (conforme estudamos na disciplina de Análise de Sistemas) e o seu escopo. Também precisamos conhecer objetos reais e projetar as suas abstrações na forma de **classes** para representá-los. 

**A classe, enfim, é uma abstração do objeto real que contém aspectos relevantes para o sistema que está sendo projetado.** 

O termo **objeto** está presente na identificação do paradigma de programação orientado a objeto, mas o que significa isoo? Na POO, o **objeto** é a **instância** de uma classe. Enquanto uma classe é um modelo, um **objeto** é uma **entidade** concreta criada a partir desse modelo. Cada objeto tem um estado (definido pelos valores dos seus atributos) e comportamentos (definido pelos métodos). 

**Deu bug?** 

**Como você descreveria a ideia do objeto 'Fusca' dentro do paradigma de Programação Orientada a Objetos (POO)? Quais atributos e métodos você incluiria para representar as características e funcionalidades de um Fusca?** 

Imagine por exemplo um estacionamento com vários Fuscas (como na Figura), todos pertencem a uma única classe, a classe Fusca. Mas é bom notar que cada um deles apresenta um **estado** diferente em função dos seus atributos, por exemplo, número da placa, número do chassi, cor, acessórios, proprietário, ano de 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>22</mark>** 



fabricação e modelo. No estacionamento eles estão parados, mas, do ponto de vista funcional do veículo, eles podem apresentar comportamentos (métodos - funções), como andar, acelerar, reduzir, virar a direita, virar à esquerda, entre outros. Desta forma, é possível afirmar que a partir da classe Fusca podemos ter quantos objetos (entidades) fuscas forem necessários. 

Considerando a explicação, você pode imaginar por exemplo uma sala de aula com vários alunos, e por suas características identificar que todos pertencem a uma única classe, a **classe Aluno** . No entanto, notará que cada um deles apresenta um estado próprio, por exemplo, nome, idade, data de nascimento e CPF. Em tempo, você irá concluir que a partir da classe Aluno poderão existir vários objetos Alunos. 

**Instância** ou **instância** de classe na POO significa um objeto de uma determinada Classe. 

**Assim sendo, quando criamos um objeto a partir de uma classe, estamos criando uma instância de classe.** 

Uma vez explicado o conceito de classe e objeto, veremos agora o processo de transformar objetos do mundo real para objetos no mundo computacional de uma forma mais objetiva e técnica. Embora apareçam alguns códigos, não é hora de se preocupar ainda com os detalhes da implementação, haja vista que isso será explorado melhor em capítulos seguintes. Para exemplificar, tomaremos como exemplo o problema baseado em figuras geométricas, cujo propósito é fazer um programa para desenhar e calcular a área de triângulos, quadrados e círculos com base em atributos elementares de cada figura, como **raio** de um **círculo** , **base** e **altura** de **triângulo** e **lado** de **quadrado** . A próxima figura apresenta o fluxo básico desse processo. Ao longo deste tópico, veremos, em detalhes, cada parte desse fluxo. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>23</mark>** 



A partir deste ponto, serão apresentados exemplos de códigos. Todos eles serão implementados na linguagem de programação Java, mas é bom destacar que poderiam ter sido implementados em qualquer outra linguagem com suporte a programação orientada a objetos. 



Etapas da transformação de objetos do mundo real para objetos digitais no mundo computacional 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Para um melhor entendimento, cada etapa apresentada na figura anterior será particionada e apresentada nas três figuras a seguir e acompanhada de uma explicação detalhada nos parágrafos seguintes. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>24</mark>** 



##### **<mark>Etapa 1</mark>** 

Tecnicamente falando, para construir programas orientados a objetos, devemos inicialmente tomar conhecimento do domínio da aplicação (contextualizar o problema) e fazer as abstrações dos objetos envolvidos, isto é, conhecer os objetos e identificar aspectos relevantes para o contexto da aplicação (Etapa 1). Sabe-se neste contexto que qualquer círculo tem um raio, que qualquer triângulo pode ser dimensionado pela base e altura, e que qualquer quadrado é conhecido pela dimensão do lado. 

Etapa 1 - conhecendo os objetos do domínio do problema real 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>25</mark>** 



##### **<mark>Etapa 2</mark>** 

Devemos criar os modelos que representam os objetos, neste caso, podemos utilizar os diagramas da UML, em especial, o diagrama de classes, que permite criar uma representação de todas as abstrações (classes e suas relações) das classes de domínio (observe a Etapa 2 na próxima figura). Para cada tipo de figura, são criadas as classes que os representam, e para visualizar essa representação, o diagrama de classes acaba por ser uma boa opção. Por isso, é possível observar as classes **Circulo** , **Triangulo** e **Quadrado** no diagrama. 

##### **<mark>Etapa 3</mark>** 

Nesta etapa, realizamos a implementação das classes de domínio, de certa forma, podemos dizer que se trata de uma tradução do diagrama de classes para código orientado a objetos (em uma Linguagem de POO, como Java, C# ou C++) (veja a Etapa 3 na próxima figura). 

Descrição da Etapa 2 (modelos em diagrama de classes) e Etapa 3 (implementação das classes do domínio do problema). 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>26</mark>** 



Observe que cada uma das classes (Circulo, Triangulo e Quadrado) do diagrama terá um código respectivo implementado na linguagem desejada, contendo a declaração dos atributos e métodos ( **desenhar** e **calcularArea** ). 

A seguir, são mostrados os códigos apresentados na Figura anterior, para você implementar e testar. 

Acesse o projeto **<u><mark>PrjFigurasGeometricasComMetodos_PrimeiroExemploDoEbook</mark></u>** no Github. 

**Mas vale destacar que muitos detalhes da implementação desses códigos serão devidamente explicados em capítulos seguintes deste livro. Por enquanto, para fins de experimentos, se preocupe em implementar os códigos como estão, respeitando principalmente as letras maiúsculas e minúsculas das palavras.** 

Cada código precisa ser criado em arquivos separados e salvos com a extensão “.java”: Circulo.java, Triangulo.java, Quadrado.java e, por fim, Main.java. 

O código a seguir é a implementação da classe Circulo mostrada na Etapa 3. 

###### **<mark></> Código na área</mark>** 

**public class Circulo { private double raio; public Circulo(double raio) { this.raio = raio; } public void desenhar() { System.out.println("Desenhando um círculo"); } public double calcularArea() { return Math.PI * raio * raio; } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>27</mark>** 



<mark>O código a seguir é a implementação da classe Triangulo mostrada Etapa 3.</mark> 

**<mark></> Código na área</mark> public class Triangulo { private double base; private double altura; public Triangulo(double base, double altura) { this.base = base; this.altura = altura; } public void desenhar() { System.out.println("Desenhando um triângulo"); } public double calcularArea() { return (base * altura) / 2; } }** 

<mark>O código a seguir é a implementação da classe Quadrado mostrada na Etapa 3.</mark> 

**<mark></> Código na área</mark> public class Quadrado { private double lado; public Quadrado(double lado) { this.lado = lado; } public void desenhar() { System.out.println("Desenhando um quadrado"); } public double calcularArea() { return lado * lado; } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>28</mark>** 



##### **<mark>Etapa 4</mark>** 

Implementamos o programa que utiliza as classes de domínio para criar os objetos (instanciar) e colocar o programa em execução. Em outras palavras, este é o programa que inicia a aplicação e a coloca em execução (observe a Etapa 4 na próxima figura). 

O código a seguir é a implementação da classe Main mostrada na Etapa 4 da Figura. 

**<mark></> Código na área</mark>** 

public class Main { public static void main(String[] args) { Circulo circulo = new Circulo(5); Triangulo triangulo = new Triangulo(3, 4); Quadrado quadrado = new Quadrado(2); circulo.desenhar(); triangulo.desenhar(); quadrado.desenhar(); System.out.println( "Área do círculo: " + circulo.calcularArea()); System.out.println( "Área do triângulo: " + triangulo.calcularArea()); System.out.println( "Área do quadrado: " + quadrado.calcularArea()); } } 

##### **<mark>Etapa 5</mark>** 

Este é o momento final no qual o programa é carregado na memória do computador (sistema computacional), em que os objetos são instanciados (criados) sempre que necessário. Quando um objeto é criado, ele passa a existir e ter um estado na **memória do computador** - o mundo dos objetos digitais (veja a Etapa 5 na próxima figura). 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>29</mark>** 



Os objetos são criados e manipulados conforme as interações do usuário. Por exemplo, para criar um objeto **quadrado** , o usuário deverá informar o valor do **atributo lado** , e uma vez que este tenha sido definido, o usuário poderá, a qualquer momento, solicitar a área dessa figura por meio do método **calcularArea()** . A memória do computador, que é volátil, é o local em que os objetos residem e mantêm seu estado até que sejam finalizados ou que a execução do programa seja encerrada, momento no qual os objetos são eliminados e deixam de existir na memória. 

Etapa 4 (implementação do programa main - que inicia a execução e construção dos objetos). Etapa 5 (o programa em execução com os objetos círculo, quadrado e triângulo criados na memória) 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Mas e se fosse o desejo manter o estado do objeto mesmo após encerrar a execução do programa? 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>30</mark>** 



Neste caso, é necessário pensar em recursos que permitam fazer a persistência de dados em uma unidade de memória secundária em um sistema de arquivos ou sistema gerenciador de banco de dados. Esse assunto não será tratado nesta unidade, mas certamente será abordado em unidades como Banco de Dados, Desenvolvimento Web e Serviços Web. 

Vamos supor que seja do seu interesse agora programar **objetos caneta** . A figura a seguir apresenta o mesmo fluxo para representar o processo. Fazendo uma análise prévia de objetos do tipo caneta, identificamos as principais características, sendo os atributos **cor** , **ponta** , **carga** e **tampada** (para saber se a caneta está tampada ou não). Os métodos da caneta são **escrever** , **pintar** , **tampar** , **destampar** e **consumirCarga** . 

Na Etapa 1, temos os objetos reais a serem estudados. Na Etapa 2, a representação na forma de diagrama de classes, seguida da Etapa 3, que é a implementação da classe em uma linguagem OO. Por fim, as Etapas 4 e 5, respectivamente, apresentam as instâncias de canetas ( **canetaAzul** e **canetaVermelha** ) e a representação do estado em que se encontram na memória após a criação. 

Etapas do processo de implementação de objetos canetas, indo do mundo real (Etapa 1) ao mundo computacional com objetos digitais (Etapa 5) 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>31</mark>** 



Para que você possa ter uma visão melhor de cada etapa, as três figuras a seguir mostram cada momento do processo, desde visão real até o mundo digital das canetas. Confira uma visão de objetos tangíveis do tipo Caneta. 

###### <mark>Objetos tangíveis do mundo real</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>32</mark>** 



Agora, acompanhe as Etapas 2 e 3 do processo, sendo, respectivamente, o diagrama de classe e a implementação do código, que de fato, é uma tradução do diagrama para código na Linguagem de Programação Java. 

Etapa 2 (a representação das entidades caneta pelo diagrama de Classe Caneta). Etapa 3 (implementação da classe Caneta na linguagem OO Java) 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>33</mark>** 



O código a seguir é a implementação da classe Caneta mostrada na Etapa 3 da Figura anterior. 

**<mark></> Código na área</mark>** 

**public class Caneta { private String cor; private float ponta; private boolean tampada; private int carga = 100; public Caneta(String cor, float ponta, boolean tampada) { this.cor = cor; this.ponta = ponta; this.tampada = tampada; } public void escrever(String texto) { if (tampada) { System.out.println("Não pode escrever. A caneta está tampada."); } else { System.out.println("Escrevendo: " + texto); consumirCarga(1); } } public void pintar() { if (tampada) { System.out.println("Não pode pintar. A caneta está tampada."); } else { System.out.println("Pintando com caneta " + cor); consumirCarga(2); } } public void tampar() { tampada = true; System.out.println("Caneta tampada."); } public void destampar() { tampada = false; System.out.println("Caneta destampada."); } public String getCor() { return cor; } public void setCor(String cor) { this.cor = cor; } public double getPonta() { return ponta; } public void setPonta(float ponta) { this.ponta = ponta; }** 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>34</mark>** 



<!-- Start of picture text -->
public boolean isTampada() {<br>return tampada;<br>    }<br>public void setTampada(boolean tampada) {<br>this.tampada = tampada;<br>    }<br>public int getCarga() {<br>return carga;<br>    }<br>private void consumirCarga(int qtd) {<br>this.carga -= qtd;<br>    }<br>}<br><!-- End of picture text -->

<mark>Acesse o projeto</mark> **<u><mark>PrjCanetas</mark></u>** <mark>no Github.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>35</mark>** 



A seguir, você encontra a Etapa 4, que é a implementação da classe Main, em que são declaradas as variáveis e a criação de objetos do tipo Caneta e, por fim, a Etapa 5, que é a representação dos objetos digitais Caneta na memória do computador. 

Etapa 4 (implementação do programa Main onde objetos canetas são instanciadas/criadas - canetaAzul e canetaVermelha). Etapa 5 (objetos canetas estão na memória) 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>36</mark>** 



O código a seguir é a implementação da classe Main mostrada na Etapa 4 da Figura anterior 

**<mark></> Código na área</mark>** 

**public class Main { public static void main(String[] args) { Caneta canetaAzul = new Caneta("Azul", 0.7F, true); Caneta canetaVermelha = new Caneta("Vermelha", 0.5F, true); System.out.println("Cor da caneta: " + canetaAzul.getCor()); System.out.println("Ponta da caneta: " + canetaAzul.getPonta()); System.out.println("Carga da caneta Azul: " + canetaAzul.getCarga()); canetaAzul.escrever("Olá, mundo!"); canetaAzul.destampar(); canetaAzul.escrever("Olá, mundo!"); canetaAzul.tampar(); System.out.println("Carga da caneta Azul: " + canetaAzul.getCarga()); System.out.println("Cor da caneta: " + canetaVermelha.getCor()); System.out.println("Ponta da caneta: " + canetaVermelha.getPonta()); System.out.println("Carga da caneta Vermelha: " + canetaVermelha.getCarga()); canetaVermelha.pintar(); canetaVermelha.destampar(); canetaVermelha.pintar(); canetaVermelha.tampar(); System.out.println("Carga da caneta Vermelha: " + canetaVermelha.getCarga()); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>37</mark>** 



É importante ressaltar que o fluxo contrário também é possível, o que é chamado de **engenharia reversa** . Esse cenário acontece quando se tem um projeto, ou uma parte dele, já implementado e queremos conhecer o mundo real, ou seja, o domínio do problema. Nesse caso, buscamos compreender os objetos digitais para chegar ao conhecimento dos objetos do mundo real. 

**Se você chegou até aqui, provavelmente está ansioso para ver como implementar, executar e experimentar esses códigos na prática. Para isso, acesse a sala do curso, no Moodle, e assista ao vídeo “...” que vou lhe ensinar como fazer.** 

A partir de agora, entraremos em detalhes da implementação dos conceitos da orientação a Objetos. Para isso tomaremos sempre o cuidado de lhe apresentar o diagrama de classes do domínio do problema em questão antes de qualquer implementação. Falando em implementação, vale destacar que a linguagem de programação Java será utilizada para isso, e que qualquer outra linguagem com suporte a POO poderia ser utilizada. 



Que tal um desafio? Use o espírito autodidata e tente fazer a implementação dos códigos apresentados aqui em outra linguagem OO qualquer. 

Neste tópico, estudamos o conceito de classes e objetos e durante o estudo os termos atributos e métodos já foram mencionados. No próximo tópico, iremos abordar esses assuntos com um nível de detalhamento maior. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>38</mark>** 



## **<mark>5. Atributos e Métodos</mark>** 

Neste tópico, estudaremos os conceitos de Atributo e Método na orientação a objetos. Esses são os conceitos elementares que caracterizam qualquer objeto e devem ser definidos na classe que o representa. 

### **Atributo** 

Os atributos na POO são variáveis que pertencem a uma classe e representam as propriedades ou características dos objetos criados a partir dessa classe. Eles definem o estado dos objetos. Pela identificação dos atributos, é possível dizer “o que um objeto É”. Os atributos em uma classe apresentam as seguintes características: 

###### **Estado do Objeto** 

Cada objeto tem seu próprio conjunto de valores de atributos que define seu estado individual. Exemplos: em uma classe Cliente, atributos como código, nome, CPF e endereço representam o estado de um cliente específico. Uma classe Triângulo tem os atributos base e altura. Uma classe Caneta tem os atributos cor, ponta, tampa e carga. 

**Inicialização** Atributos podem ser inicializados diretamente na declaração ou por meio de construtores. 







###### **Modificadores de acesso dos atributos** 

Públicos: acessíveis de qualquer lugar no código (projeto), isto é, de qualquer outra classe. Privados: acessíveis apenas dentro da própria classe. Protegidos: acessíveis dentro da classe e suas subclasses. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>39</mark>** 





###### **Tipos de dados dos atributos** 

Os atributos têm tipos de dados que podem ser elementares (int, long, double, float, char ou boolean) ou de classes (String, Cliente, Categoria etc.). 

Para exemplificar, vamos observar os atributos das classes Circulo, Triangulo e Quadrado na próxima figura. 

Diagrama das classes Circulo, Triangulo e Quadrado com atributos públicos 



<mark>Elaborada pelo autor (2024).</mark> 

A classe **Circulo** tem o atributo **raio** , a classe **Triangulo** , os atributos **base** e **altura** , e a classe **Quadrado** , o atributo **lado** . O sinal “ **+** ” precedido do nome do atributo quer dizer que é público ( _public_ ) e a definição seguido do sinal “:” indica o tipo de dado desejável para o atributo ( _float_ ). A implementação das classes com seus atributos será realizada da seguinte forma: 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>40</mark>** 





<!-- Start of picture text -->
</> Código na área<br>public class Circulo {<br>public float raio;<br>}<br>public class Triangulo {<br>public float base;<br>public float altura;<br>}<br>public class Quadrado {<br>public float lado;<br>}<br><!-- End of picture text -->

Note que inicialmente cada classe é declarada com as palavras reservadas public e class, seguidas do nome da classe iniciando com letra maiúscula. As chaves “{” e “}” servem para demarcar o início e fim da classe. É entre as chaves que vamos escrever os códigos da classe, a declaração dos atributos, os métodos e toda instrução Java necessária para a implementação da classe. Por ora, nestes exemplos, foram realizadas as declarações dos atributos que caracterizam cada figura geométrica. 

Até o presente momento, a implementação dessas classes são apenas representações dos objetos, por isso, ainda não podem ser chamadas de **objeto** . 

**Lembre-se! Para que se tornem objetos, eles precisam ser declarados e instanciados, para então passarem a ocupar um lugar no espaço da memória do computador, ou seja, o programa precisa entrar em execução.** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>41</mark>** 



Com essas classes, embora já implementadas, falta ainda uma classe que permita iniciar a execução do programa. Esse tipo de classe você já teve a experiência de fazer na disciplina de Lógica de Programação, que é o programa **_main_** . A partir do **_main_** , vamos declarar os controles para iniciar o programa, declarar variáveis de referência e usá-las para interagir com os objetos. 



<!-- Start of picture text -->
</> Código na área<br>public class MainApp {<br>public static void main(String[] args) {<br>System.out.println("Figuras Geométricas");<br>}<br>}<br><!-- End of picture text -->

Embora o código acima seja suficiente para iniciar e executar um programa, e as classes **Circulo** , **Triangulo** e **Quadrado** estejam disponíveis, nenhum desses objetos ainda foi instanciado, e o programa tem a simples função de imprimir “Figuras Geométricas” na tela do computador, isto é, não existem objetos das classes mencionadas ainda. 

**Deu bug?** **<mark>Como criar os objetos, então?</mark>** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>42</mark>** 



Declaração e Instanciação dos objetos circulo, triangulo e quadrado e declaração da variável circulo2 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

No código anterior, foram declarados e criados três objetos, um de cada classe, respectivamente nas linhas 4, 5 e 6 e, por fim, na linha 7, declarada uma variável do tipo **Circulo** . É importante agora entender como um objeto é criado e para isso tomaremos como exemplo a linha 4. Na programação é necessário compreender a ordem com que as instruções acontecem. Embora tenhamos uma instrução na linha 4, visualmente falando, de fato temos 3 instruções. A figura a seguir apresenta o que acontece com a linha 4. 

<mark>Declaração e instanciação de um objeto Circulo</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>43</mark>** 



A primeira instrução está à direita da “=” ( **new Circulo()** ); a segunda está à esquerda, que é a declaração da **variável circulo** do tipo **class Circulo** . Por fim, a terceira instrução é a atribuição (da direita para a esquerda) do valor que corresponde ao objeto que foi criado à variável de **referência circulo** . É a partir da **variável circulo** que vamos acessar o objeto que foi instanciado na memória, por isso, essa variável é chamada de variável de referência – referência para o local de memória em que reside o objeto. É com a variável de referência que vamos interagir com o objeto na memória. 

Na figura anterior, embora esteja falando de círculo, é uma mera coincidência usar um círculo ou uma elipse para representar objetos na memória. Já na próxima figura, foram utilizadas as figuras círculo, triângulo e quadrado para representar, mas isso foi somente para criarmos uma imaginação do objeto na memória. Assim sendo, nas próximas demonstrações, usaremos círculos e elipses para representar qualquer objeto na memória. 

Aqui, você pode ver a situação da memória após criar alguns objetos, o que é um recorte para mostrar exatamente o que estamos falando sobre variáveis de referência. 

Situação das variáveis circulo, triangulo e quadrado na memória 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>44</mark>** 



Os valores de endereço de memória (aqui representado pelo símbolo # seguido de um número) são meramente ilustrativos, haja vista que a memória é dinâmica e, por isso, cada vez que você executar o programa o local de memória reservado para o objeto, certamente será diferente. À esquerda as variáveis mantêm um valor que é o endereço de memória para acessar os objetos que foram criados e estão representados nas figuras geométricas. Por isso, uma variável do tipo **class** sempre receberá um endereço de memória que é o objeto que foi instanciado. Se por acaso a variável só tenha sido declarada e não receber qualquer instância (observe a linha 7 do programa **_main_** ), o seu conteúdo será **null** , isto é, sem referência a qualquer objeto. 



Quando uma variável de referência não receber qualquer instância de objeto criado pela instrução **new** , essa variável terá o valor **null** . Nessas condições, qualquer acesso a memória com esta variável será lançada uma exceção de nome **NullPointerException** , que, quando não tratada normalmente, encerra a execução do programa. 

Fique atento: quando essa falha surgir durante a execução de algum programa, é porque você esqueceu de referenciar a variável em questão em alguma parte do programa. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>45</mark>** 



**Embora estejamos falando de criar objetos no programa** **_main_ , isso não quer dizer que é só nele que objetos podem ser criados. Entenda que estamos em uma fase inicial da aprendizagem e que os programas são mais simples.** 

No momento, vamos utilizar o **_main_** para iniciar o programa e controlar a interação com o usuário, mas futuramente, em outras disciplinas, aplicaremos boas práticas de programação e essa estratégia será alterada, de modo que o **_main_** será unicamente responsável por iniciar e colocar o programa para executar na memória. 

No próximo exemplo, vamos interagir com os objetos criados. Para essa demonstração, será atribuído um valor para cada atributo dos objetos instanciados e na sequência, os valores serão apresentados na tela para o usuário. 

Declaração, instanciação e atribuição dos valores aos atributos dos objetos circulo, triangulo e quadrado 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>46</mark>** 



<mark>Ao executar o programa, o seguinte resultado deve ser apresentado na tela.</mark> 

**<mark></> Código na área</mark>** 

**Figuras Geométricas Raio do circulo: 10.0 Triangulo: 4.0 de base e 6.0 de altura. Lado do quadrado: 3.0** 

Lembra que falamos do valor **null** ? O exemplo a seguir apresenta o que acontece se acessarmos o atributo **raio** do objeto **circulo2** que não foi instanciado (observe a linha 13 no código a seguir). 

Acessando o atributo raio da variável de referência circulo2 antes da instanciação 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Ao executar o programa você verá a seguinte mensagem no console de saída. A exceção NullPointerException é comum surgir em tempo de execução dos programas quando tentarmos acessar alguma variável de referência sem uma instância de objeto. Abaixo, observe a mensagem que é exibida no console da IDE após a execução do programa. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>47</mark>** 



###### **<mark></> Código na área</mark>** 

**Figuras Geométricas Exception in thread "main" java.lang.NullPointerException: Cannot assign field "raio" because "circulo2" is null at MainApp.main(MainApp.java:13)** 

Na interpretação da mensagem, é possível observar em qual **classe** e **linha** aconteceu a exceção - **MainApp.java:13** . 

Outro detalhe importante a observar é que, embora os atributos tenham sido declarados de forma pública, eles não podem ser acessados diretamente em outras classes sem uma variável de referência. Por exemplo, você não poderá acessar o atributo raio de **Circulo** na classe Main sem fazer o uso de uma variável do tipo **Circulo** . 

A linha 14 do fragmento do código da classe MainApp aponta um erro para essa situação 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>48</mark>** 



O exemplo anterior evidencia que todo atributo de instância precisa ser acessado por uma variável de instância a partir do operador de vinculação ponto (“.”). Operador de vinculação ponto - Na orientação a objetos o caractere ponto (.) é utilizado para acessar membros (atributos e métodos) de um objeto ou de uma classe. Por isso, serão comuns instruções como: 

###### **<mark></> Código na área</mark>** 

System.out.println(“Alô Mundo”); // acesso ao método **println** do objeto **out** // da classe **System** quadrado.lado = 10; // acesso ao atributo **lado** do objeto **quadrado** 

Falando do operador ponto, voltamos a destacar o termo variável de referência, a variável que mantém o endereço de memória onde o objeto reside. Assim sendo, utilizamos a variável de referência para chegar até os atributos de um determinado objeto. A próxima figura é uma demonstração do estado do objeto na memória após a atribuição de um valor ao atributo raio do objeto referenciado por circulo utilizando o operador ponto. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>49</mark>** 



Acessando o atributo raio por meio da variável de referência circulo 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Agora que o assunto atributo foi explicado, vamos abordar o conceito de métodos de classe no próximo tópico. 

### **<mark>Métodos</mark>** 

Quando estamos escrevendo uma **Classe** , nos concentramos inicialmente na definição dos **Atributos** e **Métodos** . Tanto **Atributos** como **Métodos** são tratados como **membros de classe** e também podem ser chamados de membros de instância. Isto é, para acessarmos a partir de outra classe que não seja aquela em que foram implementados, necessitamos de uma variável de referência para acessá-los, como visto nos exemplos de código anteriores para o programa que trata da criação de figuras geométricas. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>50</mark>** 



###### **Deu bug?** 

###### **<mark>Mas o que são os Métodos?</mark>** 

Como vimos no tópico Subprogramas da unidade curricular de Lógica de Programação, os **métodos** na POO são funções ou procedimentos, porém agora eles são mais específicos e devem ser definidos dentro de uma classe para descrever os comportamentos que os objetos dessa classe podem executar. 

Se pelos **atributos** dizemos “ **o que o objeto É** ”, pelos métodos dizemos “ **o que o objeto FAZ** ”. Comumente os métodos operam sobre os atributos da classe, seja para alterar ( **definir** ) o estado dos objetos (definir o valor dos seus atributos) ou para obter os valores dos atributos. 

É bom lembrar que, assim como em subprogramas, pode haver métodos que retornam valor (declarado com um tipo de dado que não seja void, isto é, int, float, double, String, Aluno, Curso, Produto etc.) e aqueles que não retornam (declarado com tipo de dado de retorno void). 

# **<mark>01</mark>** 

###### **<mark>Método que não retorna valor</mark>** 

Método que executa uma ação e não gera nenhum resultado de retorno para o método chamador. Normalmente esse tipo de método é utilizado para modificar o valor de algum atributo. 

# **<mark>02</mark>** 

###### **<mark>Método que retorna valor</mark>** 

Método que executa uma ação e devolve um resultado para o método chamador. Comumente esse tipo de método retorna o valor de algum atributo (estado do objeto) para um método chamador. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>51</mark>** 



<mark>Tipicamente um método que não retorna valor tem a seguinte estrutura sintática.</mark> 

**<mark></> Código na área</mark>** 

**modificador void nomeDoMetodo(parâmetros) { // corpo do método - variáveis e instruções** 

**// instruções que o métodos deve executar** 

**}** 

<mark>Um método que retorna valor possui a seguinte estrutura:</mark> 

**<mark></> Código na área</mark>** 

**modificador tipo_de_dado_R nomeDoMetodo(parâmetros) { // corpo do método - variáveis e instruções // instruções que o métodos deve executar return valor_ou_expressão;** 

**}** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>52</mark>** 



<mark>A tabela a seguir apresenta o detalhamento das instruções.</mark> 

||**Descrição**|
|---|---|
|**modificador**|Modificador de acesso (visibilidade) do método. Pode<br>ser:<br>public - acessível de qualquer classe<br>private - acessível somente na classe que foi<br>implementado<br>protected - acessível apenas de classes no mesmo<br>pacote ou subclasses|
|**void**|indica que o método não retorna qualquer valor após<br>a execução de suas instruções.|
|**tipo_de_dado_R**|É o tipo de dados de Retorno (R). Métodos que<br>retornam valor necessitam de um tipo válido, que<br>pode ser qualquer tipo Elementar ou Class (da própria<br>linguagem ou criado pelo programador).<br>Elementar: byte, short, int, long, float, double, char,<br>boolean.<br>class: String, Integer, List, Aluno, Professor, Produto,<br>Venda etc.|
|**nomeDoMetodo**|Nome do método. É o identificador utilizado para fazer<br>a chamada do método. Orienta-se que o nome seja<br>sugestivo da ação que o método irá executar. Esse<br>identificador não pode iniciar com caracteres especiais<br>nem números, não pode ter espaço em branco. São<br>exemplos de nomes:<br>calcularImposto, imprimir, gerarBoleto, cadastrar.<br>Nota-se aí o uso de um verbo no infinitivo, que é<br>comumente utilizado para representar a ação que o<br>método executa. Boas práticas na definição de nomes<br>serão abordados mais adiante quando trataremos de<br>convenção de nomes da linguagem Java.|



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>53</mark>** 



São variáveis declaradas que recebem argumentos de entrada para a execução do método. Os argumentos de entrada podem ser utilizados para atualizar o estado de algum atributo do objeto. Os parâmetros podem ser passados por valor ou por referência. Por valor: são tipos elementares. Exemplos: int taxa, double preco. **<mark>parâmetros</mark>** Por referência: são tipos class. Exemplos: Aluno aluno, Produto produto. Na passagem por referência, o método recebe de entrada o endereço de memória do objeto. Quando for por valor, é passado uma cópia do conteúdo de uma variável para outra. Local para escrever as instruções que o método deve executar. Cabe neste local qualquer instrução java, **<mark>corpo do método</mark>** entre elas, declaração de variáveis, atribuição de valor, instruções de controle condicional e de repetição, chamada de outros métodos, etc. O comando return é executado para retornar o valor gerado pela ação do método e na sequência finalizar a execução do método. O comando return é opcional em métodos que não retornam valor (void). Para esses casos, apenas coloque return se desejar finalizar o método em alguma condição, por exemplo, em uma instrução if else, e, que se deseja retornar e finalizar o **<mark>return</mark>** método logo após satisfazer à condição da instrução e não ser necessário executar as demais instruções do método. Para métodos que retornam valor, o comando return é obrigatório e deve devolver um valor ou expressão compatível com o tipo de dado de retorno declarado no cabeçalho do método (tipo de dado precedido do nome do método na declaração do método). 

**<mark>valor_ou_expressão</mark>** <mark>Valor ou expressão de retorno.</mark> 

<mark>Fonte: Elaborado pelos autores (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>54</mark>** 



A seguir serão apresentados alguns exemplos de métodos de classe. Método que não retorna valor sem a instrução return e com um parâmetro de entrada (int qtd): 

**<mark></> Código na área</mark> public void aumentarEstoque(int qtd) { this.quantidade += qtd; }** <mark>Método que não retorna valor com return:</mark> **<mark></> Código na área</mark> public void diminuirEstoque(int qtd) { if (this.quantidade < quantidade) { System.out.println("estoque insuficiente"); return; } else { this.quantidade -= qtd; return; } }** 

<mark>Método que não retorna valor com return:</mark> 

**<mark></> Código na área</mark>** 

<mark>Método que retorna valor elementar:</mark> 

**<mark></> Código na área</mark> public int obterEstoqueAtual() { return quantidade; }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>55</mark>** 



<mark>Método que retorna valor do tipo class:</mark> 

###### **<mark></> Código na área</mark>** 

**public Produto pesquisarProduto(int codigo) { Produto produto = produtoDAO.pesquisarProduto(codigo); return produto; }** 

<mark>Método que retorna valor gerado por uma expressão:</mark> 

**<mark></> Código na área</mark> public boolean temProduto() { return (quantidade > 0 ? true : false); }** 

**public List<Produto> listarProdutos(Categoria categoria) { return produtoDAO.listarProdutos(categoria); }** 

Vamos lhe pedir um favor, quando ver um método declarado com tipo de retorno **void** , nunca diga que esse método se chama void, chame-o pelo nome que foi dado a ele!!! Por exemplo, imprimir, calcular, mostrarDados etc. Considere o exemplo a seguir: 

**public void calcularImposto(int taxa) { //calculo do imposto... }** 

Neste caso, é comum ouvir dos estudantes expressões como _“o método_ **_void_** _executa o cálculo do imposto”._ Entretanto, o correto seria dizer _“o método_ **_calcularImposto_** _executa o cálculo do imposto”._ 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>56</mark>** 



Agora que você já tem o conceito de método e viu alguns exemplos, entenderemos como implementá-los em uma classe (membro de classe). Primeiramente observe o diagrama a seguir, que representa as classes das figuras geométricas, porém, agora com os métodos desenhar() e calcularArea(). 

<mark>Diagrama de classes com atributos e métodos</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Com base no diagrama de classe da figura anterior, teremos agora a implementação das classes e os respectivos métodos. Observe que os métodos implementam regras de negócio, isto é, o método desenhar terá a função de desenhar (simbolicamente por meio de uma mensagem) um determinado tipo de figura, enquanto o método calcularArea implementa a regra para o cálculo da área de uma figura conforme o tipo de classe. 

Acesse o projeto **<u><mark>PrjFigurasGeometricasComMetodos</mark></u>** no Github. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>57</mark>** 



<mark>Implementação da Classe Triangulo</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

<mark>Agora, você pode conferir a implementação da classe Circulo.</mark> 

<mark>Implementação da classe Circulo</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

<mark>Agora, você pode conferir a implementação da classe Quadrado.</mark> 

<mark>Implementação da classe Quadrado</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>58</mark>** 



Cabe destacar que cada uma das classes acima deve ser implementada em um arquivo Java separado. Agora que temos as classes de domínio implementadas, podemos implementar a aplicação principal para criar objetos e interagir com eles por meio de métodos.  No método main da classe, serão criados objetos dos tipos Triangulo, Circulo e Quadrado. Na sequência, ocorrem algumas interações por meio dos métodos desenhar e calcularArea. A figura a seguir demonstra essa implementação. 

Classe MainApp responsável por iniciar e carregar o programa 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Com a implementação de métodos de classe, estamos de certa forma criando 

subprogramas, que na sua essência oferecem a modularização de programas e nos permitem o reaproveitamento de lógica de negócio sem que tenhamos que implementar uma rotina toda vez que venhamos a necessitar dela. Tome como exemplo o método println que você já utilizou várias vezes no seu programa. Esse método está implementado na classe System e utilizamos ele toda vez que 

precisamos mostrar uma mensagem na tela. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>59</mark>** 



Mas você sabia que se não fosse a implementação de métodos teríamos que repetir várias vezes o mesmo código para fazer uma mesma tarefa? A seguir, mostramos o código no método println, que é executado toda vez que você chama esse método para exibir uma mensagem. Você vai observar que, nesse método, ocorre a chamada de outros métodos, então, dá para imaginar o quanto teríamos de implementar se não fosse o recurso de chamada de métodos. 

###### **<mark></> Código na área</mark>** 

**public void println(String x) { if (getClass() == PrintStream.class) { writeln(String.valueOf(x)); } else { synchronized (this) { print(x); newLine(); } } }** 

Além dos métodos que tratam de comportamentos dos objetos, existem também os métodos construtores de classes. Esse tipo de método será tratado no próximo tópico. 

### **<mark>Métodos construtores</mark>** 

É fato, já falamos várias vezes que os objetos precisam ser construídos ou, tecnicamente falando, precisam ser instanciados. Para isso, nos exemplos anteriores, você usou naturalmente a chamada de construtores de classe para a criação de objetos, então, o que são, como criá-los e como usá-los? 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>60</mark>** 



Métodos construtores são métodos especiais em uma classe que são chamados quando uma nova instância (objeto) da classe é criada. Eles são usados para inicializar objetos, atribuindo valores iniciais aos seus atributos e executando qualquer configuração necessária.  Nas linhas de códigos a seguir, as instruções que estão à direita do sinal de atribuição (“=”) são exemplos de como podemos fazer chamadas de construtores. 

###### **<mark></> Código na área</mark>** 

//Construtor Circulo sem argumento **Circulo circulo1 = new Circulo();** //Construtor Circulo com argumento 5 para raio **Circulo circulo2 = new Circulo(5);** //Construtor Triangulo sem argumento **Triangulo triangulo1 = new Triangulo();** //Construtor Triangulo com argumentos 3 e 4 (base, altura) **Triangulo triangulo2 = new Triangulo(3, 4);** //Construtor Quadrado com argumentos 2 para lado **Quadrado quadrado = new Quadrado(2);** 

//Construtor Caneta sem argumentos **Caneta caneta = new Caneta();** //Construtor Caneta com argumentos (cor, ponta, tampada) **Caneta canetaAzul = new Caneta("Azul", 0.7F, true);** 

//Construtor Aluno sem argumentos **Aluno Aluno1 = new Aluno();** //Construtor Aluno com argumentos (matricula, nome, cpf) **Aluno Aluno2 = new Aluno(123321, "Fulano de Tal", "123.456.789-00");** 

Agora que você viu como chamar os construtores, vamos nos ater a detalhes da implementação desses métodos, que têm, as seguintes características: 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>61</mark>** 



# **<mark>01</mark>** 

###### **<mark>Nome</mark>** 

O nome do construtor é o mesmo nome da classe. No caso da linguagem Java, é necessário respeitar letras maiúsculas e minúsculas conforme o nome dado à classe. Se a classe se chama Caneta, logo o construtor deve se chamar Caneta também. 

# **<mark>02</mark>** 

###### **<mark>Tipo de dado de retorno</mark>** 

<mark>Não tem tipo de retorno, nem mesmo void.</mark> 

# **<mark>03</mark>** 

###### **<mark>Sobrecarga</mark>** 

Uma classe pode ter múltiplos construtores, o que é chamado de sobrecarga ou tecnicamente overloading de métodos Com isso, é possível ter métodos com o mesmo nome na mesma classe, porém, com diferentes listas de parâmetros. 

# **<mark>04</mark>** 

###### **<mark>Inicialização de Atributos</mark>** 

Construtores são usados para definir os valores iniciais dos atributos de um objeto. 

A seguir, mostraremos alguns exemplos de construtores. 

Acesse o projeto **<u><mark>PrjFigurasGeometricasComMetodos</mark></u>** no Github. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>62</mark>** 



<mark>Método Construtor de classe padrão:</mark> 

###### **<mark></> Código na área</mark>** 

**public class Triangulo { public float base; public float altura; //método construtor de classe public Triangulo() { this.base = 0.0F; this.altura = 0.0F; } public void desenhar() { System.out.println("Desenhando um triângulo"); } public double calcularArea() { return (base * altura) / 2; } }** 

<mark>Métodos construtores de classes sobrecarregados:</mark> 

###### **<mark></> Código na área</mark>** 

**public class Triangulo { public float base; public float altura; //método construtor de classe public Triangulo() { this.base = 0.0F; this.altura = 0.0F; } //sobrecarga de método construtor de classe public Triangulo(float base, float altura) { this.base = base; this.altura = altura; } public void desenhar() { System.out.println("Desenhando um triângulo"); } public double calcularArea() { return (base * altura) / 2; } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>63</mark>** 



Métodos construtores servem para construir e inicializar objetos. Portanto, observe nos dois exemplos anteriores que um método construtor padrão inicializa os atributos da classe com zero (0.0F). Por outro lado, o método construtor com parâmetros (base e altura), inicializa os atributos da classe com argumentos que são passados ao criar o objeto, isto é, para construir um objeto com o método sobrecarregado (segundo método construtor da classe), é necessário informar a base e altura do triângulo para construir o objeto fazendo com que esse objeto seja construído na memória com os valores bem definidos. 

A sobrecarga de métodos (overloading) oferece múltiplas possibilidades de criar objetos. O código anterior mostra dois exemplos de métodos construtores para instanciar Triangulo. O primeiro é um construtor padrão sem parâmetros. Quando esse método é chamado para criar o objeto, os atributos base e altura são inicializados automaticamente com valor zero, necessitando que os valores desses atributos sejam definidos posteriormente. Já no segundo método, é necessário que se conheça tanto a base quanto a altura antes de criar o objeto, ou seja, esses dados devem ser enviados como argumentos de entrada na chamada do método construtor para instanciar o objeto. 

**É bom salientar que toda classe Java deve prover um método construtor. De fato, se você não implementar explicitamente um construtor, a linguagem irá prover um construtor para a classe automaticamente, que é chamado de construtor padrão.** 

Por exemplo, observe a classe seguinte. Visivelmente ela não apresenta a implementação de nenhum método construtor, isto é, um método com as características apontadas anteriormente. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>64</mark>** 



###### **<mark></> Código na área</mark>** 

**public class Quadrado { public float lado; public void desenhar() { System.out.println("Desenhando um quadrado"); } public double calcularArea() { return lado * lado; } }** 

O exemplo anterior demonstra a clara situação de que, se você não implementar um construtor, a linguagem irá prover o construtor padrão para você, o que permite criar objetos do tipo Quadrado sem argumentos, e a prova disso está na classe MainApp, onde foi possível chamar o método construtor precedido da palavra reservada new, como mostra o exemplo abaixo: 

//Construtor Quadrado sem argumentos **<mark>Quadrado quadrado = n</mark> ew** **<mark>Quadrado();</mark>** 

É bom destacar que, se você não implementar nenhum construtor, a linguagem Java proverá um implicitamente a você, mas a partir do momento que você implementar um construtor qualquer na classe, o construtor padrão deixa de existir, a menos que você o implemente explicitamente. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>65</mark>** 



Experimente implementar a classe Triangulo sem nenhum construtor e depois instanciar um objeto na classe MainApp. E que tal agora criar um construtor com a base e altura como argumento de entrada e não implementar o construtor padrão explicitamente. Experimente e veja o que acontece!!!! A seguir está o código para você implementar. 

Abaixo a classe Triangulo sem o construtor padrão. 

**<mark></> Código na área</mark>** 

**public class Triangulo { public float base; public float altura; //método construtor padrão de classe - está comentado, //como senão existisse //public Triangulo() { // this.base = 0.0F; // this.altura = 0.0F; //} //sobrecarga de método construtor de classe public Triangulo(float base, float altura) { this.base = base; this.altura = altura; } public void desenhar() { System.out.println("Desenhando um triângulo"); } public double calcularArea() { return (base * altura) / 2; } }** 

O próximo código é a aplicação MainApp com a tentativa de criar um objeto pelo construtor padrão. Você verá que não será possível. Para corrigir, ou você implementa o construtor padrão ou não faz a criação de objetos por meio dele. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>66</mark>** 



###### **<mark></> Código na área</mark>** 

**public class MainApp { public static void main(String[] args) { Triangulo triangulo1 = new Triangulo(); Triangulo triangulo2 = new Triangulo(3, 4); System.out.println( "Área do triângulo 1: " + triangulo1.calcularArea()); System.out.println( "Área do triângulo 2: " + triangulo2.calcularArea()); } }** 

A estas alturas, você pode estar se perguntando "mas por que devo implementar vários construtores na mesma classe?". A resposta para isso está nas regras de negócio do projeto do sistema, que normalmente estabelecem critérios para criar objetos. 

**Seguindo a reflexão anterior, imagine, por exemplo, que para o projeto de Canetas, seja estabelecida a regra de que toda caneta para ser criada deve ter, obrigatoriamente, uma cor.** 

Neste caso, se considerarmos somente o construtor padrão, já quebramos a regra, pois a classe nos permite criar objeto sem a necessidade de introduzir quaisquer dados ao criar o objeto. Veja o exemplo a seguir: **<u><mark>PrjCanetasComConstrutorPadrao</mark></u>** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>67</mark>** 



###### **<mark></> Código na área</mark>** 

**//classe Caneta com construtor padrão implícito public class Caneta { public String cor; public float ponta; public boolean tampada; public int carga = 100; }** 

O exemplo seguinte mostra a criação de duas canetas (caneta1 e caneta2), observe que, ao mostrar a cor das canetas, o resultado será null. Isso quer dizer que se houvesse uma regra de que toda caneta precisa ter uma cor, ela estaria sendo quebrada, pois duas canetas foram criadas e carregadas na memória sem a definição da cor. 

###### **<mark></> Código na área</mark>** 

**//Classe MainApp com criação de canetas pelo construtor padrão public class MainApp { public static void main(String[] args) { System.out.println("Fábrica de Canetas");** 

**Caneta caneta1 = new Caneta(); Caneta caneta2 = new Caneta(); System.out.println( "Cor da caneta 1: " + caneta1.cor); System.out.println( "Cor da caneta 2: " + caneta2.cor); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>68</mark>** 



<mark>Saída do programa após a execução de main:</mark> 

###### **<mark></> Código na área</mark>** 

**Cor da caneta 1: null Cor da caneta 2: null** 

O valor é null pelo fato de a cor ser String, e toda variável do tipo class que não receber nenhum valor na inicialização terá valor null. Para esclarecimento, observe a situação das duas canetas na memória na próxima figura: 

Estado das variáveis caneta1 e caneta2 na memória após a chamada do construtor padrão 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>69</mark>** 



Visando resolver a regra de negócio, devemos implementar então o construtor que receba como entrada o argumento cor, para garantir que toda caneta seja criada com uma cor predefinida. Neste caso, o construtor padrão não deve ser implementado, pois isso quebraria a regra de negócio, permitindo que canetas sejam criadas sem definir a cor. O exemplo a seguir mostra essa implementação. 

**<mark></> Código na área</mark>** 

**public class Caneta { public String cor; public float ponta; public boolean tampada; public int carga = 100;** 

**//Construtor com parâmetro de entrada cor public Caneta(String cor) { this.cor = cor; } }** 

<mark>O código seguinte apresenta a criação de objetos Caneta com uma cor def</mark> i <mark>nida.</mark> 

**<mark></> Código na área</mark>** 

**public class MainApp { public static void main(String[] args) { //iniciando canetas com uma cor Caneta caneta1 = new Caneta("Azul"); Caneta caneta2 = new Caneta("Vermelha"); System.out.println("Cor da caneta 1: " + caneta1.cor); System.out.println("Cor da caneta 2: " + caneta2.cor); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>70</mark>** 



<mark>A seguir, o resultado após executar a classe MainApp.</mark> 

**<mark></> Código na área</mark>** 

**Cor da caneta 1: Azul Cor da caneta 2: Vermelha** 

Acesse o projeto **<u><mark>PrjCanetasSemConstrutorPadrao</mark></u>** no Github. 

Vale destacar que, embora as canetas instanciadas tenham cor, os demais atributos continuaram com os valores padrão de inicialização, pois não foram definidos no método main. A figura a seguir mostra o estado dos objetos canetas na memória após a inicialização. 

Estado das variáveis caneta1 e caneta2 na memória após a chamada do construtor com o parâmetro cor 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>70</mark>** 



O código a seguir vai apresentar a implementação da sobrecarga de métodos construtores para criar objetos de caneta conhecendo a cor, mas também, alternativamente, um construtor que possibilite a criação de canetas conhecendo todos os dados e satisfazendo à regra de negócio da obrigatoriedade de criar canetas com a cor. 

Acesse o projeto **<u><mark>PrjCanetasSemConstrutorPadraoESobrecarga no Github</mark></u>** <u><mark>.</mark></u> 

**<mark></> Código na área</mark> public class Caneta { public String cor; public float ponta; public boolean tampada; public int carga = 100; //Construtor com parâmetro de entrada cor public Caneta(String cor) { this.cor = cor; } //Construtor com parâmetros para todos os atributos public Caneta(String cor, float ponta, boolean tampada) { this.cor = cor; this.ponta = ponta; this.tampada = tampada; } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>71</mark>** 



O código a seguir é a implementação da classe MainApp com a criação de 3 canetas. A primeira caneta é criada apenas com a cor, e os demais dados são definidos posteriormente, e depois outras duas são iniciadas com a definição de todos os dados. 

**<mark></> Código na área</mark>** 

**public class MainApp { public static void main(String[] args) { //Iniciando canetas com uma cor. Caneta caneta1 = new Caneta("Azul"); //Iniciando canetas com demais dados mas mantendo //mas mantendo a obrigatoriedade da cor Caneta caneta2 = new Caneta("Vermelha", 0.5F, true); Caneta caneta3 = new Caneta("Preta", 0.7F, false); System.out.println("\nDados da Caneta 1"); System.out.println("Cor.....: " + caneta1.cor); System.out.println("Ponta...: " + caneta1.ponta); System.out.println("Tampada.? " + caneta1.tampada); //difinindo os demais dados da caneta1 caneta1.ponta = 1.0F; caneta1.tampada = true; System.out.println("\nDados da Caneta 1 com outros dados"); System.out.println("Cor.....: " + caneta1.cor); System.out.println("Ponta...: " + caneta1.ponta); System.out.println("Tampada.? " + caneta1.tampada); System.out.println("\nDados da Caneta 2"); System.out.println("Cor.....: " + caneta2.cor); System.out.println("Ponta...: " + caneta2.ponta); System.out.println("Tampada.? " + caneta2.tampada); System.out.println("\nDados da Caneta 3"); System.out.println("Cor.....: " + caneta3.cor); System.out.println("Ponta...: " + caneta3.ponta); System.out.println("Tampada.? " + caneta3.tampada); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>72</mark>** 



<mark>Ao executar a classe MainApp, você deverá ter a seguinte saída:</mark> 

**<mark></> Código na área</mark>** 

**Dados da Caneta 1 Cor.....: Azul Ponta...: 0.0 Tampada.? false Dados da Caneta 1 com outros dados Cor.....: Azul Ponta...: 1.0 Tampada.? true Dados da Caneta 2 Cor.....: Vermelha Ponta...: 0.5 Tampada.? true Dados da Caneta 3 Cor.....: Preta Ponta...: 0.7 Tampada.? false** 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>73</mark>** 



<mark>Seguindo a linha de raciocínio, observe o estado dos três objetos na memória.</mark> 

Estado das variáveis caneta1, caneta2 e caneta3 na memória após a chamada de construtores sobrecarregados (overloading) 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Com esses exemplos, terminamos o assunto que trata de métodos construtores de classe. Pratique bastante, crie classes e implemente construtores sobrecarregados e, na sequência, tente criar objetos chamando diferentes versões de construtores para ver os resultados. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>74</mark>** 



### **Convenção de nomes na linguagem de programação Java** 

Nesta subseção, você vai aprender sobre a convenção de nomes na linguagem de programação Java. A convenção de nomes está associada a boas práticas de programação. Não aplicar a convenção de nomes não interfere em nada na implementação de programas, mas ela é importante, pois vai ajudar você a ter uma leitura e compreensão melhor do que está escrito no programa. 

**O uso de boas práticas de programação tende a lhe favorecer diretamente. Mas, quando o trabalho envolver uma equipe de programadores, certamente os resultados serão mais otimistas, favorecendo os ganhos em produtividade, tanto na manutenção de projetos quanto na implementação de novos módulos de sistema.** 

A convenção de nomes é aplicada sempre que implementamos identificadores. Os identificadores são nomes de classes, nomes de métodos, nomes de variáveis e de constantes. Quando aplicamos a convenção de nomes, temos a facilidade de entender o que está escrito no programa, pois facilmente identificamos: classes, métodos, variáveis, constantes e palavras reservadas da linguagem. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>75</mark>** 



|**Identificador**|**Convenção de nomes**|**Exemplos**|
|---|---|---|
|Classe|Sempre iniciar com letra<br>maiúscula. Quando houver<br>duas ou mais palavras,<br>elas devem ser unidas e<br>iniciar cada uma com letra<br>maiúscula, enquanto as<br>demais devem ser<br>minúsculas. Pelo fato de<br>iniciar com maiúscula esse<br>padrão é chamado de<br>Pascal Case*.|System, String, Aluno,<br>Caneta, OrdemDeServico,<br>Livro, Autor,<br>DiarioDeClasse.|
|Variável|Por convenção, usa-se o<br>padrão chamado<br>Camelcase, no qual,<br>diferentemente  do Pascal<br>Case, o identificador deve<br>iniciar com letra<br>minúscula. Logo, se for<br>uma única palavra, será<br>tudo em minúsculo. Se<br>tiver duas ou mais<br>palavras, elas devem ser<br>unidas, e o início de cada<br>uma a partir da segunda,<br>deve ser com letra<br>maiúscula.|circulo1, idade, nome,<br>endereco, canetaAzul,<br>canetaVermelha,<br>ordemDeServico.|
|Método|Segue a mesma regra de<br>variável. Normalmente<br>diferenciamos método de<br>variável pelo fato de<br>método sempre ser<br>seguido de uma lista de<br>argumentos envolvidos<br>por parênteses “(“ e “)”.|calcularImposto(float taxa),<br>obterPeso(),<br>efetuarPagamento(float<br>valor, float desconto),<br>definirNome(String nome),<br>getCpf(), setCpf().|



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>76</mark>** 



Esta regra não se aplica para métodos construtores de classe, que devem seguir a mesma identificação do nome da classe. <mark>Constantes</mark> As constantes são TAMANHO, nominadas com todas as CONTADOR_DE_PAGINAS, letras em maiúsculas. Se TAXA_COMUM. tiver duas ou mais palavras no identificador, então deve-se usar o caractere underline (“_”) como separador. 

<mark>Fonte: Elaborado pelo autor (2024).</mark> 



Observação: em algumas linguagens, é utilizado o caractere underline (“_”) como separador dos identificadores. Mas na linguagem Java esse padrão não é desejável, recomenda-se o uso dos padrões Pascal e Camel Case para isso (evitar, por exemplo: contador_de_palavras, nome_do_cliente). 

No próximo tópico, vamos tratar da implementação do conceito de Encapsulamento. Acompanhe! 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>77</mark>** 



## **<mark>6. Encapsulamento</mark>** 

Já falamos que o **encapsulamento** é um dos pilares da POO, e sua fundamentação foi tratada no tópico 3 deste livro. O propósito do encapsulamento é esconder os detalhes internos de um objeto e expor apenas o necessário para a interação com outros objetos. Ele protege o estado interno de um objeto, permitindo o acesso e a modificação somente por meio de métodos definidos. 

**Uma outra característica do encapsulamento é também a ocultação da informação. Neste caso, ele blinda o aspecto interno do objeto em relação ao mundo exterior. Assim, cria-se uma casca (os métodos públicos) ao redor das características (os atributos privados), que tem como finalidade evitar resultados inesperados, acessos indevidos, entre outros problemas. (Carvalho, 2024, p. 35)** 

Segundo Silva, Leite e Oliveira (2019, n. p.), as vantagens do encapsulamento são as seguintes: 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>78</mark>** 



###### **Vantagens do encapsulamento:** 

- **proteger os dados de um objeto de uso arbitrário e não intencional;** 

- **ocultar de um usuário os detalhes da implementação;** 

- **separar a maneira como um objeto se comporta da maneira como está implementado;** 

- **● definir como implementar os conhecimentos ou ações de uma classe, sem informar como isto é feito.** 

Neste tópico, vamos estudar como fazer a implementação do encapsulamento aliado aos conceitos necessários para isso. 

Primeiramente, é importante ressaltar que, para implementar o encapsulamento, é necessário entender os **modificadores de acesso de atributos e métodos de classe** . Esse processo também recebe o nome de **visibilidade de membros** de classe. Ou seja, a partir de uma classe, precisamos verificar até que ponto ela pode acessar (visível) os membros de outra classe diretamente. Na tabela a seguir você terá um detalhamento sobre os modificadores: 

|**Modificador**|**Descrição**|**Exemplo de declaração**|
|---|---|---|
|**public (público)**|O membro é acessível de<br>qualquer outra classe|public int quantidade;|
|**private (privado)**|O membro é acessível apenas<br>dentro da própria classe|private String nome;|



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>79</mark>** 



|**protected (protegido)**|O membro é acessível dentro<br>do mesmo pacote e por<br>subclasses, mesmo que<br>estejam em pacotes diferentes|protected String endereco;<br>public int quantidade;|
|---|---|---|
|**default (padrão)**|O membro é acessível apenas<br>dentro do mesmo pacote.**Não**<br>**i**||
||**há palavra-chave específica**;<br>a ausência de um modificador<br>de acesso implica visibilidade<br>de pacote.|int idade;|



<mark>Fonte: Elaborado pelo autor (2024).</mark> 

Para entender o encapsulamento na prática, vamos ver inicialmente a implementação de uma classe **sem** o uso desse recurso. Partiremos do diagrama de classe mostrado na figura a seguir. 

<mark>Classe Produto com atributos públicos (“+” public)</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**Por que o diagrama de classe da figura anterior Deu bug? não caracteriza encapsulamento?** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>80</mark>** 



No caso, não há encapsulamento porque os atributos estão marcados como **_public_** (+), o que dá acesso livre aos atributos a partir de qualquer outra classe. 

O ponto é que, se alguma regra de negócio fosse determinada, poderíamos facilmente quebrá-la acessando atributos públicos. Imagine, por exemplo, que as seguintes regras tivessem sido estabelecidas: 



<!-- Start of picture text -->
01<br><!-- End of picture text -->

Toda reposição de quantidade de produto deve ser maior que zero e não ultrapassar o limite máximo do estoque. 

##### **<mark>02</mark>** 

Toda retirada de produto do estoque deve ser maior que zero e não pode ser maior que a quantidade disponível no estoque. 

Veja os códigos de exemplo a seguir. 

Implementação da classe Produto com atributos públicos: 



<!-- Start of picture text -->
</> Código na área<br>public class Produto {<br>//Atributos públicos não encapsulados<br>public String nome;<br>public double preco;<br>public int quantidade;<br>public int limiteMaximo;<br>}<br><!-- End of picture text -->

Acesse o projeto **<u>prj-vendas-01-encapsulamento_1</u>** no Github. 

<mark>Acesse o projeto no Github</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>81</mark>** 



Todos os atributos da classe Produto são públicos. Agora, veja a seguir que, na classe MainApp, os atributos serão acessados diretamente por meio de uma variável de referência (para um objeto), tanto para atribuir quanto para recuperar valor. Dessa forma, propositalmente, o atributo quantidade terá a **regra de negócio quebrada** ao atribuir um **valor negativo** . 

Acesso aos atributos públicos por meio de uma variável de referência para um objeto **Produto** a partir da classe **MainApp** : 

**<mark></> Código na área</mark>** 

**public class MainApp { public static void main(String[] args) { Produto produto = new Produto(); //definindo valores aos atributos do objeto produto.nome = "Celular"; produto.preco = 1500.0; produto.quantidade = -100; produto.limiteMaximo = 200; //Apresentando os dados do produto System.out.println( "Nome..........: " + produto.nome + "\n" + "Preço.........: " + produto.preco + "\n" + "Quantidade....: " + produto.quantidade + "\n" + "Limite........: " + produto.limiteMaximo); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>82</mark>** 



A seguir você pode observar o resultado após executar o projeto. Note que a **quantidade** do produto será negativa. 

###### **<mark></> Código na área</mark>** 

**Nome..........: Celular Preço.........: 1500.0 Quantidade....: -100 Limite........: 200** 

De certa forma, quando o programa **MainApp** é colocado para executar, o programa tem acesso livre aos atributos de **Produto** por meio da variável de referência do **produto** , pois a visibilidade é pública. Veja a seguir uma representação do objeto produto e seus atributos e como os atributos recebem os valores com a execução do programa **MainApp** . 

Acesso aos membros públicos do objeto pela variável de referência **produto** . 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

<mark>Mas qual é a solução que você sugere?</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>83</mark>** 



###### **Deu bug?** 

**Imediatamente pode vir a mente fazer uma instrução if, mas a grande questão é, onde? Na classe MainApp?** 

Respondendo à pergunta, a resposta é **NÃO** . Por quê? Antes da resposta, gostaríamos que você refletisse um pouco sobre o método **_println_** . 

**Quantas vezes e em quantos projetos você já usou o println? Agora imagine se fosse percebido um erro de implementação desse método? Será que seria correto revisar a implementação em todas as ocorrências que você o usou ou ajustar a implementação na classe onde foi implementado?** 

O mais justo, prático e rápido certamente é na classe **_PrintStream_** , em que ele foi implementado, sendo assim necessário o ajuste em apenas uma classe, refletindo a atualização para todas aquelas que a usam. Voltando ao exemplo da quantidade de produto que não pode ser negativa, podemos assim afirmar que esse é um problema que deve ser resolvido na classe Produto, isto é, implementar uma regra de negócio que não permita tal inserção. Fazer um **_if_** na entrada de dados na classe **MainApp** pode resolver, mas não é uma boa prática de programação. 



A regra é algo que faz parte do problema da classe Produto, portanto não deve ser implementada em outra. Além disso, se fossemos usar essa classe Produto em outros projetos a implementação da regra que você fez no MainApp, por exemplo, não seria aproveitada e você teria que implementar novamente. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>84</mark>** 



Outro problema disso é que não há garantia de que você vai lembrar de implementar a regra em outros projetos. Equipes mudam, a vida muda, tem o esquecimento e daqui a pouco uma regra que deveria ser implementada na **classe Produto** e valer para todos os projetos que fazem uso desta classe não estariam respeitando as regras de negócio do projeto. 

Para proteger o acesso direto aos atributos membros de classe, entramos com a implementação do **encapsulamento** . Primeiramente os atributos de classe devem ser declarados como privados ( **_private_** ). No diagrama de classes usa-se o sinal “-”, precedido do atributo para indicar que é privado. A figura a seguir apresenta o diagrama da classe Produto com os atributos privados. 

###### <mark>Classe Produto com atributos privados (</mark> _<mark>“-” private</mark>_ <mark>)</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A implementação agora requer que os atributos da classe sejam privados, conforme pode-se observar nas linhas de código a seguir. 

Declaração de atributos **privados** na classe **Produto** : 

###### **<mark></> Código na área</mark>** 

**//atributos de classe privados sem métodos de acesso public class Produto { private String nome; private double preco; private int quantidade; private int limiteMaximo; }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>85</mark>** 



Acesse o **<u><mark>projeto prj-vendas-02-encapsulamento-02</mark></u>** no Github. 

Agora, com a declaração de atributos privados, não será mais possível acessá-los diretamente pela variável de referência a partir de outra classe que não seja a classe Produto. Em qualquer IDE de programação, você verá um erro na tentativa de acessar os atributos privados. A seguir, temos uma captura de tela da IDE Eclipse mostrando erros em diversas linhas (6, 7, 8, 9, 13, 14, 15 e 16), haja vista que a classe **MainApp** deixou de ter visibilidade sobre os atributos privados da classe **Produto** . 

<mark>Acesso negado aos atributos privados da classe Produto</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

De fato, essa situação faz com que os atributos membros do objeto se encontrem na memória de forma protegida, em uma cápsula. A próxima figura é uma representação dessa situação. 

Tentativa de acesso negada aos atributos privados da classe Produto 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>86</mark>** 



**Se os atributos estão Deu bug? privados de acesso, qual é a solução para acessá-los?** 

Nesse caso, a solução é implementar os chamados métodos de acesso, que devem ser públicos e, quando necessário, implementar regras de negócio para garantir a integridade do estado do objeto. 

### **<mark>Métodos de acesso</mark>** 

Os métodos de acesso, ou operações, são públicos e utilizados para realizar o acesso aos atributos privados de uma classe. É por meio deles que será possível chegar aos atributos de um objeto a partir de uma variável de referência que está implementada em outra classe. De certa forma, na ideia de encapsulamento, os métodos públicos (operações) acabam sendo um invólucro que protege os atributos, como se fosse uma cápsula de revestimento que protege os atributos internos. 

A figura anterior é clara, mostrando que no entorno do objeto há uma camada de proteção (camada externa) que evita que um objeto externo vá além dos limites que lhe é permitido. 



Em outras palavras, é como se, para acessar (modificar ou ler) o valor de um atributo, você tivesse que pedir uma autorização aos métodos que seguem regras/protocolos para isso. Desta forma, todo acesso ao atributo privado deve passar por um método que garantirá a integridade do estado do objeto. A próxima figura é a representação de um objeto na memória com atributos privados e métodos de acesso público. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>87</mark>** 



Representação de um objeto na memória com métodos públicos (operações) e atributos privados 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Quando usamos uma classe para instanciar objetos, é muito importante que conheçamos os métodos de acesso oferecidos por ela, pois serão os **pontos de acesso** tanto para modificar quanto obter os valores de atributos do objeto (modificar ou conhecer o estado do objeto). 

Os métodos de acesso podem ser classificados como métodos **_getters_** e **_setters_** , e métodos operacionais. Nas subseções a seguir, vamos detalhar esses métodos. 

##### **<mark>Métodos</mark>** **_<mark>getters</mark>_** **<mark>e</mark>** **_<mark>setters</mark>_** 

Primeiramente, os métodos de acesso mais comuns são simples operações para obter e definir valores dos atributos de instância (objeto). Esses métodos são conhecidos também como _getters_ e _setters_ . Eles são públicos e permitem a leitura e modificação de atributos de forma controlada. É por meio deles que se consegue o acesso aos membros privados de um objeto. Assim, para chegar ao atributo, é necessário solicitar ao método, que por sua vez pode implementar as regras de negócio para garantir que a integridade do estado do objeto não seja violado. 

Como são implementados os métodos _getters_ e _setters_ ? 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>88</mark>** 



<mark>Primeiramente considere os seguintes atributos de uma classe:</mark> 

###### **<mark></> Código na área</mark>** 

**private int codigo; private String nome; private double faturamento; private Endereco endereco; private List<Produto> produtos; private boolean ativo;** 

Acesse o projeto **<u><mark>prj-vendas-03-encapsulamento-03</mark></u>** no Github. 

**Getters (obter)** : são métodos que retornam o valor de um atributo específico, ou seja, servem para **obter** da memória o valor corrente de um dado atributo. Esses métodos devem ser nominados com a palavra **get** seguido do nome do **atributo** da classe. O tipo de dado de retorno deve ser igual ao tipo de dado do atributo. Esse tipo de método não deve ter parâmetros. 

Exemplos de métodos **_getters_** : 

**<mark></> Código na área</mark> //retorna o atributo codigo de tipo int public int getCodigo() { return codigo; } //retorna um tipo String public String getNome() { return nome; } //retorna um tipo double public double getFaturamento() { return faturamento; } //retorna um tipo Endereco public Endereco getEndereco() { return endereco; }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>89</mark>** 



Atributos do tipo boolean têm uma exceção na definição do nome do método, se usa a palavra is precedida do nome do atributo e não **_get_** . 

###### **<mark></> Código na área</mark>** 

**// retorna um tipo boolean public boolean isAtivo() { return ativo; }** 

**Setters (definir)** : são métodos que têm a função de modificar ( **definir** ) o valor de um atributo específico na memória. Esses métodos devem ser nominados com a palavra " **set** ” seguido do nome do **atributo** da classe. Esses métodos não retornam valor e são declarados com **void** , por outro lado, eles devem ter um parâmetro de mesmo tipo do atributo em questão. 

Exemplos de métodos **_setters_** : 

###### **<mark></> Código na área</mark>** 

**//parâmetro de entrada int public void setCodigo(int codigo) { this.codigo = codigo; } //parâmetro de entrada String public void setNome(String nome) { this.nome = nome; } //parâmetro de entrada double public void setFaturamento(double faturamento) { this.faturamento = faturamento; } //parâmetro de entrada Endereco - tipo class public void setEndereco(Endereco endereco) { this.endereco = endereco; } //parâmetro de entrada List<Produto> - uma lista de produtos public void setProdutos(List<Produto> produtos) { this.produtos = produtos; } //parâmetro de entrada boolean public void setAtivo(boolean ativo) { this.ativo = ativo; }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>90</mark>** 



Note que o atributo do **tipo boolean** segue a mesma regra dos demais para os métodos **_set_** . 

**Por convenção de nomes, todos os métodos get, set e is levam uma dessas palavras e devem ser seguidos do nome do atributo. Este deve iniciar com letra maiúscula e, se houver duas ou mais palavras no identificador, cada palavra deverá iniciar com maiúscula. Exemplos: getTitulo(), setDataNascimento(), isConcluido().** 

Sabe-se que no diagrama de classes devem constar os atributos e métodos da classe. No entanto, métodos **_getters_** e **_setters_** comumente não são apresentados explicitamente. Isso acontece porque, para um bom projeto com bons programadores, sabe-se que se os atributos são privados, é necessário tornar públicos os pontos de acesso (métodos), seja por _getters_ , setters ou operacionais - depende das regras de negócio do projeto. 

A parte (a) da figura a seguir mostra o que não é uma boa prática, enquanto a parte (b) é uma demonstração mais apropriada para o diagrama de classe. Isso se deve ao fato de que se o diagrama do projeto for muito extenso, a representação de _getters_ e _setters_ , que é conhecida e necessária, acaba por poluir demais o diagrama e até mesmo dificultar a visualização dele como um todo. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>91</mark>** 



- (a) Classe com métodos getters e setters explícitos. (b) Classe sem os métodos _getters_ e _setters_ . 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A seguir, é apresentada a implementação da classe Produto mostrada no diagrama da figura anterior. 

Implementação da classe **Produto** com **atributos privados** e **métodos de acesso públicos** : 

###### **<mark></> Código na área</mark>** 

**//atributos de classe privados com métodos de acesso públicos public class Produto { private int codigo; private String nome; private double preco; private int quantidade; private int limiteMaximo; private boolean ativo; public int getCodigo() { return codigo; }** 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>92</mark>** 



**public void setCodigo(int codigo) { this.codigo = codigo; } public String getNome() { return nome; } public void setNome(String nome) { this.nome = nome; } public double getPreco() { return preco; } public void setPreco(double preco) { this.preco = preco; } public int getQuantidade() { return quantidade; } public void setQuantidade(int quantidade) { this.quantidade = quantidade; } public int getLimiteMaximo() { return limiteMaximo; } public void setLimiteMaximo(int limiteMaximo) { this.limiteMaximo = limiteMaximo; } public boolean isAtivo() { return ativo; } public void setAtivo(boolean ativo) { this.ativo = ativo; } }** 

Acesse o **<u><mark>projeto prj-vendas-04-encapsulamento-04</mark></u>** no Github. 

Métodos **_getters_** e **_setters_** são tão comuns em um projeto que a maioria das IDEs oferecem recursos para geração automática desses códigos. Basta abrir o menu de contexto (clique do botão direito sobre o código) e escolher a opção para isso. 

**01 02 03** Netbeans - menu _insert code_ Eclipse - menu source (ou Intellij - menu _Generate_ (ou (ou teclas _Alt_ + _Ins_ e escolher a teclas _Alt_ + _Shift_ + _S_ ) e escolher teclas _Alt_ + _Ins_ ) opção _Getter_ opção _Getter and Setter_ ) a opção _Generate Getters and and Setter_ . _Setters_ . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>93</mark>** 



Nas próximas implementações de classes, facilmente você verá o uso da palavra reservada **_this_** precedida do nome de um atributo ou método. Ela é utilizada como uma **referência para o objeto atual** dentro de um método ou construtor de classe. Ela serve também para diferenciar os atributos de parâmetros de métodos. 

Por exemplo: 

**<mark></> Código na área</mark>** 

**public void setQuantidade(int quantidade) { this.quantidade = quantidade; }** 

Neste exemplo, this.quantidade se refere ao atributo quantidade do objeto, enquanto quantidade (sem this) se refere ao parâmetro que é dado de entrada no método (declaração entre parênteses na definição do cabeçalho do método “(int quantidade)”). 

**Vale uma reflexão! Qual seria o sentido de não usar Deu bug? a palavra reservada this no código seguinte?** 

**<mark></> Código na área</mark> public void setQuantidade(int quantidade) { quantidade = quantidade; }** 

Perceba que neste caso não tem como diferenciar o que é atributo do que é parâmetro, por isso, então, a necessidade de usar **_this_** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>94</mark>** 



Agora que você viu que os atributos estão declarados como privados e que o acesso poderá ser feito apenas por meio de métodos de acesso públicos, veremos como esse acesso será realizado pela classe **MainApp** no exemplo a seguir. 

**<mark></> Código na área</mark>** 

**public class MainApp { public static void main(String[] args) { Produto produto = new Produto(); //Definindo valor aos atributos do objeto com setters //O valor é enviado como argumento em uma mensagem produto.setCodigo(1); produto.setNome("Notebook"); produto.setPreco(3500.0); produto.setQuantidade(100); produto.setLimiteMaximo(200); produto.setAtivo(true); //Obtendo valor dos atributos do objeto com getters e is System.out.println("Código....: " + produto.getCodigo()); System.out.println("Nome......: " + produto.getNome()); System.out.println("Preco.....: " + produto.getPreco()); System.out.println("Quantidade: " + produto.getQuantidade()); System.out.println("Lim. Max..: " + produto.getLimiteMaximo()); System.out.println("Ativo.....: " + produto.isAtivo()); } }** 

A figura a seguir é uma representação da classe **MainApp** em execução (na memória), acessando os métodos **_getters_** e **_setters_** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>95</mark>** 



Acesso aos atributos privados do objeto por meio de métodos de acesso públicos 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

<mark>Portanto, ao executar o programa anterior, você verá o seguinte resultado:</mark> 

**<mark></> Código na área</mark>** 

**Código....: 1 Nome......: Notebook Preco.....: 3500.0 Quantidade: 100 Lim. Max..: 200 Ativo.....: true** 

A implementação dos métodos **_getters_** e **_setters_** , em primeiro momento, é uma alternativa rápida e fácil, principalmente se usarmos recursos automáticos de geração de códigos das IDEs. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>96</mark>** 



**No entanto, é preciso criar esses métodos com muita cautela, principalmente se o objetivo for a implementação do Encapsulamento.** 

Os métodos **_getters_** e **_setters gerados_** automaticamente pelos recursos da IDE apenas implementam retorno e atribuição de valor. No caso de necessitar de alguma regra de negócio para garantir o acesso e a integridade do valor do atributo, esses métodos podem não ser a melhor prática, sendo necessário a codificação de métodos operacionais. 

##### **<mark>Métodos operacionais</mark>** 

Os métodos operacionais são métodos auxiliares que definem as ações que um objeto pode realizar além de simples acessos. Eles são responsáveis por implementar o comportamento da classe, realizando operações e modificando o estado do objeto. Além disso, esses métodos, algumas vezes, substituem os **_getters_** e **_setters_** de alguns atributos dependendo da situação, principalmente quando o acesso requer a execução de alguma regra de negócio. 



O exemplo a seguir é uma demonstração prática e tem relação direta com o que vimos já no início da explicação do encapsulamento deste estudo, quando falamos na regra de negócio da quantidade de produto  - “1) **_toda reposição de quantidade de produto deve ser maior que zero e não ultrapassar o limite máximo do estoque.”_** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>97</mark>** 



Usar um método **_set_** , que tem como objetivo **definir** valor, não é o mais apropriado para essa situação, que requer uma verificação seguido de uma operação de adição para modificar o estado do objeto. De fato o nome **_set_** não seria o mais apropriado para somar um valor (acumular) no atributo **quantidade** . Assim, vamos precisar de um método com um nome mais significativo para isso, como por exemplo **_repor_** . Por outro lado, é bom deixar claro que o método **_set_** , que apenas serve para definir o valor, também pode implementar alguma regra de negócio, por exemplo, garantir que a definição do valor **limiteMaximo** não seja negativo. 

O diagrama de classe mostrado na próxima figura apresenta os métodos para reposição e retirada de produtos, operações essas que movimentam o atributo **quantidade** do objeto, para as regras de negócio: 

###### **Método repor** 

Toda reposição de quantidade de produto deve ser maior que zero e não **1** ultrapassar o limite máximo do estoque (considerar a quantidade atual de estoque). 

###### **Método retirar** 

**2** Toda retirada de produto do estoque deve ser maior que zero e não pode ser maior que a quantidade disponível no estoque. 

###### **Método setLimiteMaximo** 

**3** Não permitir valor negativo. 

**Observação** : o método **setLimiteMaximo** não precisa estar no diagrama, mas deve ser implementado. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>97</mark>** 



Diagrama da classe Produto com métodos **repor** e **retirar** e sem _getters_ e _setters_ 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Nessa implementação, você verá a implementação das regras de negócio dos métodos **repor** , **retirar** e **setLimiteMaximo** . O método **setQuantidade** será mantido, mesmo que não implemente qualquer regra de negócio, apenas atribui uma quantidade ao **atributo quantidade** do objeto. Além dos métodos citados, todos os outros **_getters_** e **_setters_** são mantidos, porém, estão ocultos (uso do recurso _code folding_ da IDE). 

<mark>Code Folding na IDE Eclipse</mark> 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>98</mark>** 



Acesse o projeto **<u><mark>prj-vendas-05-encapsulamento-05</mark></u>** no Github. 

Agora que a classe **Produto** foi implementada, vamos observar algumas interações com um objeto Produto a partir da classe **MainApp** . 

Classe MainApp com interações com objeto da classe Produto: 

**<mark></> Código na área</mark>** 

**public class MainApp { public static void main(String[] args) { Produto produto = new Produto(); produto.setCodigo(1); produto.setNome("Notebook"); produto.setPreco(3500.0); produto.setQuantidade(-100);//entrada negativa produto.setLimiteMaximo(-200);//entrada negativa produto.setAtivo(true); System.out.println("Código....: " + produto.getCodigo()); System.out.println("Nome......: " + produto.getNome()); System.out.println("Preco.....: " + produto.getPreco()); System.out.println("Quantidade: " + produto.getQuantidade()); System.out.println("Lim. Max..: " + produto.getLimiteMaximo()); System.out.println("Ativo.....: " + produto.isAtivo()); } }** 

<mark>Ao executar o código anterior, você verá o seguinte resultado no console da IDE:</mark> 

###### **<mark></> Código na área</mark>** 

**Código....: 1 Nome......: Notebook Preco.....: 3500.0 Quantidade: -100 Lim. Max..: 0 Ativo.....: true** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>99</mark>** 



Note que o limite máximo está em 0 (zero), o que satisfaz à regra de negócio, pois o método **setLimiteMaximo** foi chamado e a regra executada. Por outro lado, a quantidade está negativa, caracterizando uma violação da regra de negócio. Sabemos que as regras para atualizar a quantidade de produto no estoque estão implementadas, porém, o método **setQuantidade** continua disponível, permitindo que o valor da quantidade seja definido sem respeitar qualquer regra. Para evitar o problema, o desejável é excluir esse método, como podemos ver na próxima figura. 

###### Implementação da classe Produto sem o método **setQuantidade** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>100</mark>** 



Acesse o **<u><mark>projeto prj-vendas-06-encapsulamento-06</mark></u>** no Github. 

A partir dessa implementação, apenas os métodos repor e retirar podem ser utilizados para movimentar o estoque. 

Na implementação deste código na classe **MainApp** , você vai ver que algumas tentativas de movimentação não serão aceitas por conta das regras de negócio de retirada e reposição. 

**<mark></> Código na área</mark>** 

**public class MainApp { public static void main(String[] args) { Produto produto = new Produto(); produto.setCodigo(1); produto.setNome("Notebook"); produto.setPreco(3500.0); //produto.setQuantidade(-100);//método indisponível produto.setLimiteMaximo(200); produto.setAtivo(true); System.out.println("Quantidade inicial: " + produto.getQuantidade()); //movimentos de reposição de produtos produto.repor(100);//entrada aceita System.out.println("Qtde.: " + produto.getQuantidade()); produto.repor(200);//entrada não aceita System.out.println("Qtde.: " + produto.getQuantidade()); produto.repor(-100);//entrada não aceita System.out.println("Qtde.: " + produto.getQuantidade()); System.out.println("\nQuantidade atual: " + produto.getQuantidade()); //movimentos retirada de produto produto.retirar(10);//entrada aceita System.out.println("Qtde.: " + produto.getQuantidade()); produto.retirar(210);//entrada não aceita System.out.println("Qtde.: " + produto.getQuantidade()); produto.retirar(-10);//entrada não aceita System.out.println("Qtde.: " + produto.getQuantidade()); } }** 

<mark>Ao executar esse programa, você terá o seguinte resultado no console:</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>101</mark>** 



###### **<mark></> Código na área</mark>** 

**Quantidade inicial: 0 Qtde.: 100 Qtde.: 100 Qtde.: 100 Quantidade atual: 100 Qtde.: 90 Qtde.: 90 Qtde.: 90** 

É bom notar que tanto a reposição quanto a retirada só são possíveis quando o argumento de entrada na chamada dos métodos **repor** e **retirar** for satisfeito nas condições implementadas nesses métodos na **classe Produto** . Do contrário, não houve atualização no estado do objeto garantindo assim sua integridade. 

A criação de métodos em Java, tais como **_getters_** e **_setters_** , entre outros, é uma prática tão comum que há uma biblioteca para ajudar a reduzir a quantidade desses códigos, chamados boilerplate (seções de código que são repetidas em muitos lugares com pouca ou nenhuma alteração), tornando o desenvolvimento mais ágil e o código mais limpo. O nome desta biblioteca é **Lombok** . Ela faz isso gerando automaticamente código repetitivo como getters, setters, construtores, e outros métodos comuns, através de anotações. As anotações são instruções adicionais colocadas no código Java sucedidas do caractere arroba (“ **@** ”), úteis para o compilador Java. **Lombok** é configurado no tempo de compilação, integrando-se com IDEs e ferramentas de **_build_** - construção de projeto. Os detalhes dessa biblioteca não serão explorados aqui, mas sinta-se à vontade para pesquisar o assunto! **Acesse** 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>102</mark>** 



Desta forma, concluímos o assunto sobre **encapsulamento** , que de certa forma é uma base para os próximos tópicos de estudo. Na sequência, vamos abordar questões de relacionamentos entre classes (estrutural) e entidades (objeto) para o seu projeto. Começaremos com a **Associação** de classes e objetos. 

Antes de avançar nos estudos, que tal voltar na seção **Classes e Objetos** deste livro e fazer uma reflexão sobre a implementação da classe **Caneta** ? 

**Deu bug?** 

**Quais são os atributos privados? Quais são os métodos de acesso? Quais são os métodos operacionais que podem mudar o estado do objeto?** 

Até aqui foram abordados assuntos em torno de classes e objetos, sempre pensando em classes de forma isolada, sem dar muita atenção para a existência de relacionamentos entre elas. No entanto, à medida que a complexidade do projeto de um sistema aumenta, isso não será mais possível, pois a integridade, a clareza e a coesão dos objetos acabam sendo comprometidos. A partir de agora trataremos das relações existentes entre diferentes classes de objetos, onde cada qual fazendo a sua parte terão importância significativa para a composição do sistema como um todo. 

Antes de começarmos a explorar os relacionamentos entre classes da Orientação a Objetos, é bom lembrar do diagrama de classes mostrado na figura a seguir, o qual já foi objeto de estudo na disciplina de Análise de Sistemas. Tomaremos o cuidado de observar cada detalhe do diagrama e na sequência fazer a implementação dos conceitos envolvidos, como se estivéssemos traduzindo o conteúdo do diagrama para a linguagem de programação Java (o que pode ser feito também em qualquer outra Linguagem de Programação com suporte a POO). 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>103</mark>** 



Diagrama de classes do sistema de vendas envolvendo conceitos sobre relacionamentos entre classes na orientação a objetos 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A figura apresenta o diagrama com todas as classes do **domínio do problema para um sistema de vendas** , e a seguir faremos o desmembramento de cada detalhe e mostraremos como fica a implementação. Observe que o diagrama está dividido em 5 áreas, cada uma delas abordando assuntos que estudaremos neste e nos tópicos a seguir: 1) associação de classes; 2) associação por composição e agregação, enums; 3) herança, classe abstrata, polimorfismo e interface, associação por dependência; 4) classes intermediárias ou associativas, e; 5) exceções e pacotes. 

No diagrama de classes apresentado na figura anterior, os quadros coloridos e numerados entre 1 e 5 é mera ilustração e não fazem parte do diagrama de classes da UML. Foram colocados apenas para apresentar a ordem que os conceitos envolvidos serão abordados durante as etapas de estudo desta disciplina. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>104</mark>** 



## **<mark>7. Associação de classes</mark>** 

<mark>Das cinco áreas do diagrama, vamos começar estudando a Associação de classes.</mark> 

**Os exemplos que seguem a partir deste ponto serão baseados no sistema de vendas, o mesmo utilizado como exemplo na disciplina de Análise de Sistemas, e o seu desafio será aplicar os conhecimentos e habilidades no projeto orientado Mão na Massa.** 

A associação de classes na orientação a objetos é um relacionamento comum entre classes. A relação pode ser realizada entre duas ou mais classes que permite que objetos de uma classe interajam com objetos de outra classe. Existem diferentes tipos de associações: unidirecional, bidirecional, agregação e composição. 

Acompanhe os tipos de Associação: 

**1** 

**2** 

###### **Associação Unidirecional** 

Uma classe "conhece" a outra, mas o contrário não é verdadeiro. 

###### **Associação Bidirecional** 

Ambas as classes "conhecem" uma à outra. 

**3** 

**4** 

###### **Agregação** 

Uma forma especial de associação onde uma classe é uma coleção de outra(s), mas as partes podem existir independentemente do todo. 

###### **Composição** 

Uma forma mais forte de agregação onde as partes não podem existir sem o todo. 

**Multiplicidade da associação** : além do tipo de associação, há ainda de se considerar a **multiplicidade** da associação, que pode ser um para um (1 para 1), um para muitos (1 para *) e muitos para muitos (*). 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>105</mark>** 



A multiplicidade diz respeito à quantidade de entidades com que o objeto de uma classe pode ter relação. Por exemplo, um cliente tem um endereço (1 para 1); um cliente pode realizar várias compras (1 para muitos), um produto pode estar em várias vendas e uma venda pode ter vários produtos (muitos para muitos). 



##### **<mark>Associação unidirecional</mark>** 

A associação unidirecional é uma relação em que uma classe "conhece" a outra, mas não o contrário. Isso significa que uma instância de uma classe pode referenciar diretamente uma instância de outra classe sem que a segunda tenha conhecimento da primeira. Em uma associação unidirecional, apenas uma classe mantém uma referência à outra. Esse tipo de relação é usado quando uma classe precisa interagir com outra, mas a interação não tem de ser recíproca. 

No diagrama de classes da UML essa associação é representada por uma **linha contínua** que liga uma classe a outra contendo uma **seta aberta** em uma das extremidades indicando a orientação da associação. A figura a seguir (parte a) mostra a associação unidirecional entre as classes A e B. Neste caso, a classe A “conhece” a classe B, mas o contrário não deve ser considerado. Isso quer dizer que na implementação da classe A é necessário declarar uma referência a B como atributo de classe (parte b da figura). O **número 1** junto a seta direcional da associação indica a multiplicidade da relação, neste caso, a classe A possui relação com 1 (uma) entidade B. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>106</mark>** 



- (a) Diagrama de classes e (b) implementação da associação unidirecional 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A figura seguinte é um fragmento do diagrama de classes do sistema de vendas. É possível observar a relação de **associação unidirecional** entre as classes Produto e Categoria, em que **Produto** “conhece” a sua **Categoria** , em outras palavras, **Produto** deve ter a relação com 1 (uma) **Categoria** . 

Associação unidirecional entre Produto e Categoria no sistema de vendas 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A seguir veremos a implementação das classes **Categoria** e **Produto** . De acordo com o diagrama, a classe **Categoria** não tem declaração de associação com qualquer classe. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>107</mark>** 



**<mark></> Código na área</mark>** 

**public class Categoria { private int id; private String descricao; public Categoria(int id, String descricao) { this.id = id; this.descricao = descricao; } public int getId() { return id; } public void setId(int id) { this.id = id; } public String getDescricao() { return descricao; } public void setDescricao(String descricao) { this.descricao = descricao; } @Override public String toString() { return "Categoria [id=" + id + ", descricao=" + descricao + "]"; } }** 

Acesse o projeto **<u><mark>prj-vendas-07-associacao-01</mark></u>** no Github. 

Sabendo que **getters** e **setters** são necessários para acessar os valores de atributos de classes, a partir dos próximos códigos, eles estarão ocultos. 

**Lembre-se de implementá-los, a menos que alguma regra de negócio seja explicitada.** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>108</mark>** 



O código a seguir é a implementação da classe **Produto** , que possui a declaração do atributo **_categoria_** do tipo **Categoria** , representando a associação unidirecional da classe **Produto** com **Categoria** . Observe que o nome da variável é o mesmo que o nome da classe, com a diferença que uma começa com letra maiúscula e outra com letra maiúscula. É bom lembrar, pela convenção de nomes adotado na linguagem Java, nome de classe deve iniciar com letra maiúscula, por outro lado, o nome de variáveis (neste caso **_categoria_** ) deve iniciar com letra minúscula. 

**Definir o nome da variável de referência com o mesmo nome da classe é uma boa prática de programação, pois facilita a leitura do código e a identificação do tipo do objeto que está sendo manipulado.** 

Veja agora a implementação da classe Produto com a declaração de associação Unidirecional para Categoria. 

###### **<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class Produto { private int id; private String nome; private String descricao; private BigDecimal preco; //atributo de associação unidirecional com a classe Categoria private Categoria categoria; public Produto() { }** 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>109</mark>** 



**public Produto(int id, String nome, String descricao, BigDecimal preco, Categoria categoria) { super(); this.id = id; this.nome = nome; this.descricao = descricao; this.preco = preco; this.categoria = categoria; } //Método para obter a categoria do produto public Categoria getCategoria() { return categoria; } //Método para definir a categoria do produto public void setCategoria(Categoria categoria) { this.categoria = categoria; } //Considere implementar os demais getters e setters. @Override public String toString() { return "Produto [id=" + id + ", nome=" + nome + ", descricao=" + descricao + ", preco=" + preco + ", categoria=" + categoria + "]"; } }** 

Agora que as classes **Categoria** e **Produto** estão devidamente implementadas e **associadas** , garantindo que um objeto do tipo **Produto** possa ter em sua existência a relação com uma **Categoria** , vamos ver a instanciação e associação destes objetos a partir de um exemplo na classe **MainApp** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>110</mark>** 



Implementação da classe **MainApp** com a instanciação de objetos c1 e c2 do tipo Categoria e p1, p2, p3 e p4 do tipo **Produto** . Observe no código o momento em que objetos c1 e c2 são associados (vinculados) aos objetos p1, p2, p3 e p4. 

**<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class MainApp { public static void main(String[] args) { Categoria c1 = new Categoria(1, "Eletrodomésticos"); Categoria c2 = new Categoria(2, "Eletrônicos"); Produto p1 = new Produto(); p1.setId(1); p1.setNome("Soundbar"); p1.setDescricao("Soundbar 120W"); p1.setPreco(BigDecimal.valueOf(1300.0)); //Associação de p1 com c2 por meio do método setCategoria p1.setCategoria(c2); //instanciação dos produtos p2 e p3 associado à categoria c1 Produto p2 = new Produto( 2, "Geladeira", "Geladeira Frost Free", BigDecimal.valueOf(3500.0), c1); Produto p3 = new Produto( 3, "Microondas", "Microondas 34L", BigDecimal.valueOf(710.0), c1); //instanciação do produto p4 com associação da categoria c2 Produto p4 = new Produto( 4, "TV", "TV 42\" tela infinita", BigDecimal.valueOf(1600.0), c2); //Apresentando os dados dos objetos do tipo Produto System.out.println("p1 ==> " + p1); System.out.println("p2 ==> " + p2); System.out.println("p3 ==> " + p3); System.out.println("p4 ==> " + p4); //Apresentando a descrição da categoria do produto p4 System.out.println("Categoria de p4 ==> " + p4.getCategoria().getDescricao()); } }** 

<mark>A execução do programa</mark> **<mark>MainApp</mark>** <mark>apresentará o seguinte resultado no console.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>111</mark>** 



###### **<mark></> Código na área</mark>** 

**p1 ==> Produto [id=1, nome=Soundbar, descricao=Soundbar 120W, preco=1300.0, categoria=Categoria [id=2, descricao=Eletrônicos]] p2 ==> Produto [id=2, nome=Geladeira, descricao=Geladeira Frost Free, preco=3500.0, categoria=Categoria [id=1, descricao=Eletrodomésticos]] p3 ==> Produto [id=3, nome=Microondas, descricao=Microondas 34L, preco=710.0, categoria=Categoria [id=1, descricao=Eletrodomésticos]] p4 ==> Produto [id=4, nome=TV, descricao=TV 42" tela infinita, preco=1600.0, categoria=Categoria [id=2, descricao=Eletrônicos]] Categoria de p4 ==> Eletrônicos** 

É bom observar que os dados da categoria foram exibidos por meio das variáveis do tipo **Produto** , isso se explica pelo fato de que cada produto possui associado a ele uma categoria. Da mesma forma, observe que a última mensagem exibida, e o valor do atributo **descricao** de um objeto categoria obtido por meio de uma variável produto ( **p4** ). 

**p4.getCategoria().getDescricao();** 

Valor obtido: 

**Categoria de p4 ==> Eletrônicos** 

Por meio de **p4** , é obtido o objeto **categoria** associado a ele, e deste é obtida a descrição da categoria. Tudo isso é realizado por meio do operador de vinculação ponto (“.”). 

A figura a seguir mostra um **mapa de objetos** na memória, que é uma representação da criação dos objetos mostrados no código **MainApp** anterior. O mapa de objetos serve para facilitar a compreensão da instanciação dos objetos e as respectivas **associações** na memória. Essa forma de representação é similar ao diagrama de objetos da UML. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>112</mark>** 



<mark>Objetos</mark> **<mark>Produto</mark>** <mark>associados com</mark> **<mark>Categoria</mark>** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

É possível notar que todo o código implementado no exemplo anterior tem a vinculação de um produto com uma categoria. 



<!-- Start of picture text -->
Deu bug?<br><!-- End of picture text -->

**Mas o que aconteceria se não houvesse a associação de um objeto categoria a um produto?** 

Para fins de demonstração, vamos fazer a implementação da classe **MainApp** novamente, agora  instanciando um objeto categoria ( **c1** ) e um objeto produto ( **p1** ), mas sem fazer a associação entre eles (o método **setCategoria** de **p1** encontra-se comentado, o que não tem qualquer efeito na execução do programa). Logo, vamos tentar mostrar a descrição da categoria por meio do objeto produto. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>113</mark>** 



###### **<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class MainApp { public static void main(String[] args) { Categoria c1 = new Categoria(1, "Eletrônicos"); Produto p1 = new Produto(); p1.setId(1); p1.setNome("Soundbar"); p1.setDescricao("Soundbar 120W"); p1.setPreco(BigDecimal.valueOf(1300.0)); //p1.setCategoria(c1); //Apresentando a descricao da categoria do produto p1 System.out.println("Categoria de p1 ==> " + p1.getCategoria().getDescricao()); } }** 

Acesse o projeto **<u><mark>prj-vendas-08-associacao-02</mark></u>** <u>no Github.</u> 

Você pode querer assumir que a categoria existe e que é possível mostrar a descrição dela por meio do objeto categoria **c1** . Até aí tudo bem, vai funcionar! Mas não há qualquer garantia de que a categoria instanciada, referenciada por **c1** , esteja associada ao produto **p1** . 

**Deu bug?** 

**Mas neste caso você poderá afirmar que a categoria c1 está associada ao objeto p1?** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>114</mark>** 



A prova disso é que, ao executar o programa, você verá a seguinte mensagem no console: 

Mensagem de saída ao executar a classe MainApp na tentativa de exibir a **descrição** da **categoria** do **produto** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A mensagem está dizendo que não é possível **invocar** o método **getDescricao()** porque o valor de retorno do método **getCategoria()** (que retorna a referência do objeto **Categoria** de **p1** ) é **null** . Isso acontece de fato porque a **categoria** do objeto produto **p1** não existe, ou seja, o valor dela é **null** , indicando que não há associação entre os objetos. Embora o objeto **categoria c1** exista, ele não foi associado a **p1** , portanto, **não há como saber** a categoria do produto. 

**Sempre que uma exceção NullPointerException for exibida, procure conferir seu código para ter a certeza de que toda variável de referência tenha atribuído a ela uma instância de objeto. Isso é válido tanto para variáveis isoladas quanto para variáveis utilizadas para realizar a associação (relação) entre os objetos instanciados.** 

A figura a seguir mostra uma representação dos objetos na memória ao executar a classe **MainApp** . Ela ajudará a você entender por que não foi possível acessar os dados da categoria por meio do objeto produto **p1** , considerando que o valor do 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>115</mark>** 

<mark>atributo</mark> **<mark>categoria</mark>** <mark>de</mark> **<mark>p1</mark>** <mark>é igual a</mark> **<mark>null</mark>** <mark>.</mark> 



Mapa dos objetos c1 e p1 na memória sem a devida associação entre eles 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

<mark>Vista a associação unidirecional, vamos tratar agora da associação bidirecional.</mark> 

##### **<mark>Associação bidirecional</mark>** 

A associação bidirecional é uma associação em que duas classes conhecem uma à outra, isto é, ambas têm uma referência à outra. Desta forma, é possível navegar em ambas as direções. Por exemplo, no diagrama de classes apresentado na figura seguinte, é possível observar essa relação entre as entidades **Carro** e **Proprietario** . Note que a **linha contínua** , que associa uma classe à outra, não apresenta setas em suas extremidades, caracterizando, assim, a **associação bidirecional** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>116</mark>** 



Diagrama de classe que representa uma associação de classes bidirecional com multiplicidade 1 para muitos (UM Proprietário pode ter MUITOS Carros) 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A implementação dessas classes requer a declaração de variáveis de referência em ambas as classes para fazer a associação de uma para outra. Vale observar que a multiplicidade **1** para **0..*** (1 para 0 ou muitos) requer que na classe **Proprietario** seja declarada uma lista para manter zero ou vários objetos do tipo **Carro** . Quando se tem a declaração de uma lista, vem aí a importância de implementar um método para **adicionar um Carro** à lista de objetos do **Proprietario** , por isso, a declaração e a implementação do método **_addCarro_** . Os códigos a seguir apresentam as implementações para a devida associação a começar pela classe Carro com a declaração de associação à classe Proprietario. 

Código da classe **Carro** com associação à classe **Proprietario** . 

**<mark></> Código na área</mark>** 

**public class Carro { private String modelo; //Proprietario associado ao Carro private Proprietario proprietario; public Carro() { } public Carro(String modelo) { this.modelo = modelo; } public String getModelo() { return modelo; } public void setModelo(String modelo) { this.modelo = modelo; } public Proprietario getProprietario() { return proprietario;** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>117</mark>** 



**} public void setProprietario(Proprietario proprietario) { this.proprietario = proprietario; } @Override public String toString() { return "Carro [modelo=" + modelo + "]"; } }** 

Acesse o projeto **<u><mark>PrjAssociacaoDeClasses_4</mark></u>** <u><mark>no Github.</mark></u> 

Código da classe **Proprietario** com associação à classe **Carro** . 

**<mark></> Código na área</mark>** 

**import java.util.ArrayList; import java.util.List; public class Proprietario { private String nome; //uma lista de Carros associado ao Proprietario private List<Carro> listaDeCarros = new ArrayList<>(); public Proprietario() { } public Proprietario(String nome) { this.nome = nome; } public String getNome() { return nome; } public void setNome(String nome) { this.nome = nome; }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>118</mark>** 



**//Método para adicionar Carro a lista de carros do proprietário //O método faz a associação bidirecional do objeto proprietario (this) //com o objeto carro passado como parâmetro public void addCarro(Carro carro) { listaDeCarros.add(carro); carro.setProprietario(this); } public List<Carro> getListaDeCarros() { return listaDeCarros; } @Override public String toString() { return "Proprietario [nome=" + nome + ", listaDeCarros=" + listaDeCarros + "]"; } }** 

Na classe **Proprietario** , é importante observar a implementação do método **addCarro** . 

**<mark></> Código na área</mark>** 

**public void addCarro(Carro carro) { listaDeCarros.add(carro); carro.setProprietario(this); }** 

Esse método tem a implementação da chamada do método **add** de **List** para adicionar um objeto **Carro** à lista de carros do **Proprietario** . A linha seguinte (“ **carro.setProprietario(this);** “) tem o objetivo de finalizar a associação bidirecional, indicando que o objeto proprietário corrente ( **this** ) será associado ao objeto **carro** passado como parâmetro do método. Deste modo, a associação bidirecional se dá ao adicionar o **carro** à lista de carros do proprietário, e o **proprietário** ( **this** ) é vinculado ao **carro** . 

Para fins de demonstração, o código seguinte apresenta a classe **MainApp** com a instanciação de objetos do tipo **Carro** e **Proprietario** , bem como a associação entre 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>119</mark>** 



eles. Após a instanciação e associação dos objetos, algumas instruções são implementadas para exibir os dados dos objetos. Observe no código que os objetos **Carro** são primeiramente instanciados e depois associados aos objetos **Proprietario** por meio do método **addCarro** . No sentido de tornar clara a associação, perceba que há uma repetição **for** da qual são obtidos os dados de **Carro** (atributo modelo), por meio do objeto **p1** . Na sequência, uma instrução para exibir o nome do proprietário do **Carro c3** . 

Implementação da classe **MainApp** e associação entre os objetos do tipo **Carro** (c1, c2 e c3) com **Proprietario** (p1 e p2). 

###### **<mark></> Código na área</mark>** 

**public class MainApp { public static void main(String[] args) { Carro c1 = new Carro(); c1.setModelo("Ranger"); Carro c2 = new Carro("Fusion"); Carro c3 = new Carro("Opala"); //Instanciando p1 e associando c1 e c2 a ele. Proprietario p1 = new Proprietario("Fulano"); p1.addCarro(c1); p1.addCarro(c2); //Instanciando p2 e associando c3. Proprietario p2 = new Proprietario("Beltrano"); p2.addCarro(c3); //Instanciando p3 sem associar Carro. Proprietario p3 = new Proprietario("Sicrano"); //Apresentando Proprietarios com a lista de Carros System.out.println("Dados dos proprietários:"); System.out.println("Proprietario p1: \n" + p1 + "\n"); System.out.println("Proprietario p2: \n" + p2 + "\n"); System.out.println("Proprietario p3: \n" + p3 + "\n"); //Apresentando somente o modelo dos carros de p1 System.out.println("Carros de p1: " + p1.getListaDeCarros().size()); for (Carro carro : p1.getListaDeCarros()) { System.out.println("Modelo: " + carro.getModelo()); } //Conhecendo o Proprietario do carro c3 System.out.println("\nProprietario do carro c3"); System.out.println("Proprietario: " + c3.getProprietario().getNome()); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>120</mark>** 



Ao executar o programa anterior, você verá o seguinte resultado no console. É importante notar que o **p1** tem 2 carros ( **c1** e **c2)** , **p2** tem 1 carro ( **c1** ), e **p3** não tem carros. 

###### **<mark></> Código na área</mark>** 

**Dados dos proprietários: Proprietario p1: Proprietario [nome=Fulano, listaDeCarros=[Carro [modelo=Ranger], Carro [modelo=Fusion]]] Proprietario p2: Proprietario [nome=Beltrano, listaDeCarros=[Carro [modelo=Opala]]] Proprietario p3: Proprietario [nome=Sicrano, listaDeCarros=[]] Carros de p1: 2 Modelo: Ranger Modelo: Fusion Proprietario do carro c3 Proprietario: Beltrano** 

Uma vez explicada a associação bidirecional (com multiplicidade 1 para muitos), você verá a aplicação desse conceito entre as classes **Produto** e **Fornecedor** do **sistema de vendas** . O diagrama de classes apresentado na figura a seguir é modelo que representa a associação bidirecional entre as classes. 

Diagrama de classes do sistema de vendas com associação bidirecional 1 para muitos entre **Fornecedor** e **Produto** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>121</mark>** 



A seguir são apresentados os códigos do diagrama de classes da figura anterior, exceto a classe **Categoria** que já foi apresentada e não requer modificações para essa implementação. Nesse contexto, a classe **Fornecedor** é uma nova implementação, e a classe **Produto** sofrerá uma adequação para realizar a associação com **Fornecedor** . 

Implementação da classe **Fornecedor** com método **add** que faz a associação bidirecional de **Fornecedor** com **Produto** e vice-versa. 

**<mark></> Código na área</mark>** 

**import java.util.ArrayList; import java.util.List; public class Fornecedor { private int id; private String nome; private String email; private String fone; //Lista de produtos do fornecedor private List<Produto> produtos = new ArrayList<>(); public Fornecedor() { super(); } public Fornecedor(int id, String nome, String email, String fone) { this.id = id; this.nome = nome; this.email = email; this.fone = fone; } public int getId() { return id; } public void setId(int id) { this.id = id; } public String getNome() { return nome; } public void setNome(String nome) { this.nome = nome; }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>122</mark>** 



**public String getEmail() { return email; } public void setEmail(String email) { this.email = email; } public String getFone() { return fone; } public void setFone(String fone) { this.fone = fone; } public List<Produto> getProdutos() { return produtos; } public void setProdutos(List<Produto> produtos) { this.produtos = produtos; } //Método para realizar a associação bidirecional //(1) adiciona o produto a lista de produtos do fornecedor //(2) associa o fornecedor (this) ao objeto produto public void add(Produto produto) { this.produtos.add(produto); produto.setFornecedor(this); } //Método para remover um produto da lista, mas não o exclui da memória public void remove(Produto produto) { this.produtos.remove(produto); produto.setFornecedor(null); } @Override public String toString() { return "Fornecedor [id=" + id + ", nome=" + nome + ", email=" + email + ", fone=" + fone + ", produtos=" + produtos + "]"; } }** 

No código a seguir você tem a classe Produto com os ajustes para associar ao Fornecedor. Para isso, é declarado o atributo fornecedor do tipo Fornecedor. Os métodos de acesso getFornecedor e setFornecedor devem ser implementados também para esse atributo, de modo que seja possível acessar o Fornecedor de um determinado Produto. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>123</mark>** 



###### **<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class Produto { private int id; private String nome; private String descricao; private BigDecimal preco; //associação unidirecional com a classe Categoria private Categoria categoria; //associação do produto com o Fornecedor private Fornecedor fornecedor; //. . . public Fornecedor getFornecedor() { return fornecedor; } public void setFornecedor(Fornecedor fornecedor) { this.fornecedor = fornecedor; } }** 

Acesse o projeto **<u><mark>prj-vendas-09-associacao-03</mark></u>** <u>no Github.</u> 

Agora que as classes **Fornecedor** , **Produto** e **Categoria** estão implementadas de acordo com o diagrama, vamos ver a implementação da classe **MainApp** no código a seguir, onde são instanciados os objetos de cada tipo. Neste exemplo, foi implementado o método **print** para exibir os dados (detalhes) do fornecedor, entre eles: os atributos do fornecedor, os produtos associados a ele, assim como, a categoria de cada produto. Tudo isso é realizado a partir da variável **f** , que é o parâmetro do tipo **Fornecedor** recebido pelo método **print** . O programa mostra, ainda, que é possível obter o nome do **Fornecedor** por meio de um objeto **Produto** , caracterizando a associação bidirecional. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>124</mark>** 



###### **<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class MainApp { public static void main(String[] args) { Categoria c1 = new Categoria(1, "Eletrodomésticos"); Categoria c2 = new Categoria(2, "Eletrônicos"); Produto p1 = new Produto(1, "Soundbar", "Soundbar 120W", BigDecimal.valueOf(1300.0), c2); //instanciação dos produtos p2 e p3 com associação da categoria c1 Produto p2 = new Produto(2, "Geladeira", "Geladeira Frost Free", BigDecimal.valueOf(3500.0), c1); Produto p3 = new Produto(3, "Microondas", "Microondas 34L", BigDecimal.valueOf(710.0), c1); //instanciação dos produtos p4 com associação da categoria c2 Produto p4 = new Produto(4, "TV", "TV 42\" tela infinita", BigDecimal.valueOf(1600.0), c2); //instanciação de fornecedor f1 Fornecedor f1 = new Fornecedor(1, "BRA Express", "contato@braexpress.com", "5548912345678"); //adicionando p2 e p3 a lista de produtos do fornecedor f1 f1.add(p2); f1.add(p3); //instanciação de fornecedor f2 Fornecedor f2 = new Fornecedor(1, "Eletro++", "contato@eletroplusplus.com", "8633998776543"); //adicionando p1 e p4 a lista de produtos do fornecedor f2 f2.add(p1); f2.add(p4); //Exibindo os detalhes do fornecedor pelo método print print(f1); print(f2); //Exibindo o fornecedor do produto p1 System.out.println("\nFornecedor de p1 " + p1.getNome() + ": " + p1.getFornecedor().getNome()); //Exibindo a categoria de um produto por meio da variável f1 System.out.println("\nCategoria do produto de f1: " + f1.getProdutos().get(0).getCategoria().getDescricao()); //Removendo o produto de uma lista de produtos de fornecedor f1.remove(p2); print(f1); //Exibindo o fornecedor de p2 if (p2.getFornecedor() != null) { System.out.println("Fornecedor de p2: " + p2.getNome() + ": " + p2.getFornecedor().getNome()); } else { System.out.println("Produto " + p2.getNome() + " sem fornecedor!"); } }** 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>125</mark>** 



**public static void print(Fornecedor f) { System.out.println("Dados do fornecedor"); System.out.println("Nome..........: " + f.getNome()); System.out.println("E-mail........: " + f.getEmail()); System.out.println("Fone..........: " + f.getFone()); System.out.println("Produtos fornecidos:"); //imprimindo cada produto lista for(Produto p : f.getProdutos()) { System.out.println(" - " + p.getNome() + ", " + p.getDescricao() + ", " + p.getPreco() + ", " + p.getCategoria().getDescricao()); } System.out.println(); } }** 

Ao executar o programa anterior, será exibido o seguinte resultado no console da IDE: 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>126</mark>** 



###### **<mark></> Código na área</mark>** 

**Dados do fornecedor Nome..........: BRA Express E-mail........: contato@braexpress.com Fone..........: 5548912345678 Produtos fornecidos: - Geladeira, Geladeira Frost Free, 3500.0, Eletrodomésticos - Microondas, Microondas 34L, 710.0, Eletrodomésticos** 

**Dados do fornecedor Nome..........: Eletro++ E-mail........: contato@eletroplusplus.com Fone..........: 8633998776543 Produtos fornecidos: - Soundbar, Soundbar 120W, 1300.0, Eletrônicos - TV, TV 42" tela infinita, 1600.0, Eletrônicos** 

**Fornecedor de p1 Soundbar: Eletro++** 

**Categoria do produto de f1: Eletrodomésticos Dados do fornecedor Nome..........: BRA Express E-mail........: contato@braexpress.com Fone..........: 5548912345678 Produtos fornecidos: - Microondas, Microondas 34L, 710.0, Eletrodomésticos** 

###### **Produto Geladeira sem fornecedor!** 

Vistas as associações de classe unidirecional e bidirecional, vamos estudar agora a associação de classes por **composição** e **agregação** . 

##### **Associação de classes por composição e agregação** 

A **associação por composição** é um tipo de associação que representa uma relação **todo-parte** onde a **parte** (ou componente) **não pode existir** independentemente do **todo** . Em outras palavras, a vida útil do componente está intrinsecamente ligada à 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>127</mark>** 



<mark>vida útil do todo. Quando o todo é destruído, as partes também são.</mark> 

**A associação por agregação é um tipo de associação que representa um relacionamento todo-parte onde a parte (ou componente) pode existir independentemente do todo. Em outras palavras, a vida útil do componente não depende da vida útil do todo.** 

A diferença entre as duas formas de associação é que na **composição** as partes não podem existir independentemente do todo. Por outro lado, na **agregação** , as partes podem existir independentemente do todo. 

**Exemplo de composição** : uma **casa** tem **cômodos** , neste sentido, os cômodos não podem existir sem uma casa. Reforçando o conceito, se a casa é destruída, os cômodos são destruídos também e não podem ser reutilizados. 

Acesse o projeto **<u><mark>PrjAssociacaoDeClasses_6_composicao_1</mark></u>** no Github. 

**Exemplo de agregação** : um **departamento** e **funcionários** , os funcionários podem existir sem um departamento, inclusive se um departamento deixar de existir os funcionários podem ser alocados a outros. 

Acesse o projeto **<u><mark>PrjAssociacaoDeClasses_7_agregacao_1</mark></u>** <u>no Github.</u> 

Como é possível observar, essas formas de associação têm um sentido de pertencimento, em que a existência (permanência do objeto) dependerá de outro. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>128</mark>** 



No diagrama de classes da UML, a associação por composição é representada por um losango fechado (chamado de diamante fechado), por outro lado, a agregação é representada por um losango aberto (diamante aberto). Em ambos os casos, o diamante deve estar ligado à classe que representa o **todo** . A figura seguinte ilustra as duas formas de associação. 

Representação da associação por **composição** e **agregação** no diagrama de classes da UML 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

No sistema de vendas, conforme mostra o diagrama de classes da figura seguinte, a composição é realizada entre as classes **Produto** e **Estoque** e a agregação pode estar entre **Fornecedor** e **Produto** . Neste sentido, o **Estoque** é parte do **Produto** , o todo. Se um **Produto** for eliminado o seu **Estoque** também será. Por outro lado, um **Fornecedor** (todo) pode ser eliminado, mas os **Produtos** permanecerão. Neste caso, o **Produto** perde o vínculo com o **Fornecedor** , o que requer a definição de outro caso seja necessário. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>129</mark>** 



Representação da associação por **composição** (entre e **Produto** e **Estoque** ) e **agregação** (entre **Fornecedo** r e **Produto** ) do Sistema de Vendas 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A implementação das classes do Sistema de Vendas, de acordo com o diagrama de classes da figura anterior, são mostradas a seguir. Vale ressaltar que praticamente o conceito de **agregação** já foi implementado, quando a classe **Fornecedor** foi codificada anteriormente Por outro lado, a **composição** requer atualização no código. Para isso, a necessidade de criar a classe **Estoque** e ajustar a classe **Produto** para implementar a associação por **composição** entre elas. Veja as implementações a seguir. 

Observe que o atributo quantidade não terá o método set, pois será utilizado os métodos repor e retirar para movimentar o atributo (mudar o estado do atributo), evidenciando a preservação da integridade do valor do atributo pelo encapsulamento. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>130</mark>** 



###### **<mark></> Código na área</mark>** 

**public class Estoque { private int quantidade; private int qtdMaxima; private int qtdMinima; public int getQtdMaxima() { return qtdMaxima; } public void setQtdMaxima(int qtdMaxima) { this.qtdMaxima = qtdMaxima; } public int getQtdMinima() { return qtdMinima; } public void setQtdMinima(int qtdMinima) { this.qtdMinima = qtdMinima; } public int getQuantidade() { return quantidade; } //para o encapsulamento, não há o método setQuantidade //Os métodos e repor e retirar controlam a quantidade public void repor(int qtd) { this.quantidade += qtd; } public void retirar(int qtd) { this.quantidade -= qtd; } @Override public String toString() { return "Estoque [quantidade=" + quantidade + ", qtdMaxima=" + qtdMaxima + ", qtdMinima=" + qtdMinima + "]"; } }** 

<mark>Acesse o projeto</mark> **<u><mark>prj-vendas-10-assoc-comp-agreg-01</mark></u>** <mark>no Github.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>131</mark>** 



O próximo código mostra a implementação dos ajustes na classe **Produto** para atender ao conceito de **Composição** com o **Estoque** . 

Para isso foi declarada a variável de referência estoque que recebe imediatamente a instância de um objeto do Estoque. Tratando-se de **composição** , o atributo **estoque** não deve ter o método **setEstoque** , pois descaracteriza a implementação deste conceito. 

###### **<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class Produto { private int id; private String nome; private String descricao; private BigDecimal preco; //associação unidirecional com a classe Categoria private Categoria categoria; //associação do produto com o Fornecedor private Fornecedor fornecedor; //associação por composicão com Estoque private Estoque estoque = new Estoque(); public Produto() { } public Produto(int id, String nome, String descricao, BigDecimal preco, Categoria categoria) { super(); this.id = id; this.nome = nome; this.descricao = descricao; this.preco = preco; this.categoria = categoria; } //Na composição apenas o método getEstoque deve ser implementado public Estoque getEstoque() { return estoque; } //Considere implementar os demais getters, setters e toString //...** 

**}** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>132</mark>** 



<mark>No código anterior, o objeto da composição é criado por meio desta linha:</mark> 

###### **<mark></> Código na área</mark>** 

**<mark>private Estoque estoque = new Estoque();</mark>** 

Alternativamente, a instanciação pode ser realizada no **método construtor** da classe. Neste caso, a instanciação não será realizada na mesma linha da declaração. Por exemplo: 

**<mark></> Código na área</mark>** 

**//declaração do atributo da composição private Estoque estoque; public Produto() { //instanciação do objeto estoque (parte do todo) estoque = new Estoque(); }** 

Na implementação da **composição** , os atributos que fazem referência às **partes** do **todo** não devem ter a implementação dos métodos **setters** . 

**Também não é aceitável passar um objeto da composição como referência a um construtor da classe principal (todo). Isso porque os objetos parte devem ser instanciados na classe todo.** 

Para fins de demonstração, a classe MainApp no código a seguir apresenta a criação de objetos Produto e respectivos Estoque, caracterizando a composição. No mesmo código a associação entre Fornecedor e Produto é um exemplo de agregação. Para 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>133</mark>** 



exemplificar a existência da composição, no código é possível observar a movimentação do Estoque por meio de produto sem a necessidade de uma instância explicita de Estoque. O código contempla ainda, a agregação entre Fornecedor e Produto. 

**<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class MainApp { public static void main(String[] args) { Categoria c1 = new Categoria(1, "Vestuário"); Produto p1 = new Produto(1, "Camisa", "Polo", BigDecimal.valueOf(130.0), c1); Produto p2 = new Produto(2, "Bermud", "Cargo", BigDecimal.valueOf(350.0), c1); /* * A COMPOSIÇÃO é evidenciada pelo fato de não precisar * criar um objeto Estoque e associar ao objeto produto. * Note não há a instrução para criar um objeto Estoque: *      Estoque e = new Estoque(); * tão pouco, p1.setEstoque(e); */ //impressão dos dados do produto com estoque atual print(p1); //definindo mínimo e máximo para o estoque de p1 p1.getEstoque().setQtdMinima(10); p1.getEstoque().setQtdMaxima(1000); //movimentação do estoque do produto p1 p1.getEstoque().repor(200); //exibindo os dados do produto com estoque atualizado print(p1); //movimentação do estoque do produto p1 p1.getEstoque().retirar(50); //exibindo os dados do produto com estoque atualizado print(p1); //AGREGAÇÃO: objetos Produtos são adicionados ao Fornecedor Fornecedor f1 = new Fornecedor(1, "Veste Mais", "contato@vestemais.com", "47987788778"); f1.add(p1); f1.add(p2); //Exibindo os detalhes do fornecedor pelo método print print(f1); }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>134</mark>** 



**public static void print(Fornecedor f) { System.out.println("Dados do fornecedor"); System.out.println("Nome..........: " + f.getNome()); System.out.println("E-mail........: " + f.getEmail()); System.out.println("Fone..........: " + f.getFone()); System.out.println("Produtos fornecidos:"); //imprimindo cada produto lista System.out.println( " Nome | Descrição | Preço | Categoria | Estoque "); for(Produto p : f.getProdutos()) { System.out.println(" - " + p.getNome() + ", " + p.getDescricao() + ", " + p.getPreco() + ", " + p.getCategoria().getDescricao() + ", " + p.getEstoque().getQuantidade()); } System.out.println(); } public static void print(Produto p) { System.out.println("Dados do Produto:"); System.out.println("Nome..........: " + p.getNome()); System.out.println("Descrição.....: " + p.getDescricao()); System.out.println("Preço.........: " + p.getPreco()); System.out.println( "*** E s t o q u e   d o   P r o d u t o ***"); System.out.println("Quantidade....: " + p.getEstoque().getQuantidade()); System.out.println("Mínimo........: " + p.getEstoque().getQtdMinima()); System.out.println("Mínimo........: " + p.getEstoque().getQtdMaxima()); System.out.println(); } }** 

<mark>A execução do programa anterior exibirá na tela o seguinte resultado:</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>135</mark>** 



###### **<mark></> Código na área</mark>** 

**Dados do Produto: Nome..........: Camisa Descrição.....: Polo Preço.........: 130.0 *** E s t o q u e   d o   P r o d u t o *** Quantidade....: 0 Mínimo........: 0 Mínimo........: 0** 

**Dados do Produto: Nome..........: Camisa Descrição.....: Polo Preço.........: 130.0 *** E s t o q u e   d o   P r o d u t o *** Quantidade....: 200 Mínimo........: 10 Mínimo........: 1000** 

**Dados do Produto: Nome..........: Camisa Descrição.....: Polo Preço.........: 130.0 *** E s t o q u e   d o   P r o d u t o *** Quantidade....: 150 Mínimo........: 10 Mínimo........: 1000** 

**Dados do fornecedor Nome..........: Veste Mais E-mail........: contato@vestemais.com Fone..........: 47987788778 Produtos fornecidos: Nome | Descrição | Preço | Categoria | Estoque - Camisa, Polo, 130.0, Vestuário, 150 - Bermud, Cargo, 350.0, Vestuário, 0** 

Neste tópico, foram abordadas os principais tipos de associação de classes e multiplicidades. No próximo tópico, abordaremos o **tipo enumerado** , também conhecido por **Enum** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>136</mark>** 



## **<mark>8. Tipo enumerado - enum</mark>** 

Os tipos _enums_ (enumerado ou enumeração - do inglês _enumerations_ ) são tipos especiais de classes usados para representar um conjunto fixo de constantes relacionadas. Cada constante em um **enum** é uma instância imutável do próprio **enum** . Em Java, **enum** é uma classe que pode ter atributos, métodos, e implementações de interfaces. 

**Deu bug?** 

**Por que devemos implementar enums?** 

**Enums** ajudam a organizar um conjunto de constantes, tornando o código mais legível e fácil de manter. Além disso, oferece segurança em Tempo de Compilação do projeto, pois os enums garantem que somente valores válidos sejam usados, evitando erros relacionados ao uso de constantes literais. Desta forma, não é possível atribuir qualquer valor que não esteja lista de possibilidades a uma variável do tipo **enum** . Em outras palavras, um tipo **enum** aceitará somente valores predefinidos e conhecidos. 

**Deu bug?** 

**Quando devemos implementar enums?** 

A implementação de **enum** é recomendada quando há um conjunto fixo de constantes que representam um conceito. Quando utilizados de forma apropriada ajudam a melhorar a legibilidade e segurança do código. É desejável ainda o uso de **enums** quando se deseja associar comportamento específico a constantes. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>137</mark>** 



No diagrama de classes da UML um **enum** é representado por uma classe marcada com o estereótipo **<<enum>>** . A figura a seguir apresenta o **enum ESituacao** no contexto do Sistema de Vendas. O tipo **ESituacao** será utilizado para definir a situação do **Estoque** . Por isso, ele contém três valores possíveis (constantes), sendo eles: ATIVO, INATIVO e BLOQUEADO. A definição da situação do **Estoque** de um produto pode ser utilizada para determinar as operações que podem ser realizadas no Estoque. 



Por exemplo: 

- ATIVO - permite operações de retirada e reposição do estoque; 

- INATIVO - torna as operações de reposição e retirada do estoque inativa; 

- ● BLOQUEADO - bloqueia momentaneamente as operações de retirada e reposição do estoque. 

Uso do **enum ESituacao** associado à **Estoque** de um **Produto** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>138</mark>** 



**Por convenção de nomes, o enum é nomeado iniciando com a letra E (maiúscula) seguido da palavra que melhor identifica o enumerador. Exemplos: ESituacao, EClassificacao, ETipo, EDisponibilidade.** 

**Os valores do enum são constantes, por isso, por convenção de nomes, adota-se maiúsculas em todas as letras do identificador. Exemplo: ATIVO, INATIVO, BLOQUEADO.** 

A seguir você verá a implementação do **enum ESituacao** e o ajuste da classe **Produto** no projeto de vendas para determinar a situação (ATIVO, INATIVO ou BLOQUEADO) do estoque de um determinado produto. 

O código a seguir mostra a implementação mais simples de um tipo enum, onde apenas são definidos os possíveis valores constantes do enum. Note que precedido do nome do enum ESituacao há a declaração enum ao invés do tipo class, caracterizando assim a definição de um tipo enum. Observe ainda que não há construtor de classe e nem métodos de acesso getters e setters. 

**<mark></> Código na área</mark>** 

**public enum ESituacao { ATIVO, INATIVO, BLOQUEADO;** 

**}** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>139</mark>** 



###### Acesse o projeto **<u><mark>prj-vendas-11-enum_01</mark></u>** no Github. 

No código seguinte, você verá a declaração do atributo **situacao** na classe **Estoque** , correspondente à relação apresentada entre **Estoque** e **ESituacao** no diagrama de classes anterior. Falamos anteriormente que a **situação** pode ser determinante para a movimentação do estoque. Por isso, verás que os métodos **repor** e **retirar** da classe **Estoque** implementam regras para permitir que a movimentação da **quantidade** do estoque ocorra somente se a situação for igual ATIVO ( **if (situacao == ESituacao.ATIVO)** ). No código a seguir, é importante observar também que o atributo **situacao** é iniciado com o valor **ESituacao.BLOQUEADO** , isto é, todo objeto **Estoque** instanciado iniciará com a situação **BLOQUEADO** . 

###### **<mark></> Código na área</mark>** 

**public class Estoque { private int quantidade; private int qtdMaxima; private int qtdMinima; //Atributo situacao do tipo enum EStituacao private ESituacao situacao = ESituacao.BLOQUEADO; public ESituacao getSituacao() { return situacao; } public void setSituacao(ESituacao situacao) { this.situacao = situacao; } public int getQtdMaxima() { return qtdMaxima; } public void setQtdMaxima(int qtdMaxima) { this.qtdMaxima = qtdMaxima; }** 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>140</mark>** 



**public int getQtdMinima() { return qtdMinima; } public void setQtdMinima(int qtdMinima) { this.qtdMinima = qtdMinima; } public int getQuantidade() { return quantidade; } //Controlando a movimentação do estoque pela "situacao" public void repor(int qtd) { if (situacao == ESituacao.ATIVO) { this.quantidade += qtd; } } public void retirar(int qtd) { if (situacao == ESituacao.ATIVO) { this.quantidade -= qtd; } } @Override public String toString() { return "Estoque [quantidade=" + quantidade + ", qtdMaxima=" + qtdMaxima + ", qtdMinima=" + qtdMinima + "]"; } }** 

No código a seguir é apresentada a classe MainApp, onde é instanciado um objeto Produto (referenciado pela variável p1) que, naturalmente, pela composição, é iniciado com um objeto Estoque associado a ele. Neste exemplo é possível observar a tentativa de fazer uma movimentação no estoque, no entanto, é necessário saber que o atributo situacao do estoque é iniciado com o valor BLOQUEADO. A seguir, a operação é realizada novamente, agora com a situação atualizada para ATIVO. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>141</mark>** 



**<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class MainApp { public static void main(String[] args) { Categoria c1 = new Categoria(1, "Vestuário"); Produto p1 = new Produto(1, "Camisa", "Polo", BigDecimal.valueOf(130.0), c1); print(p1); p1.getEstoque().setQtdMinima(10); p1.getEstoque().setQtdMaxima(1000); //Tentativa de reposição sem efeito: //A situação do estoque é iniciada com BLOQUEADO p1.getEstoque().repor(200); //exibindo os dados do produto print(p1); //Atualizando a situação do estouqe do produto para ATIVO p1.getEstoque().setSituacao(ESituacao.ATIVO); //movimentação do estoque do produto p1 p1.getEstoque().repor(200); //exibindo os dados do produto com estoque atualizado print(p1); } public static void print(Produto p) { System.out.println("Dados do Produto:"); System.out.println("Nome..........: " + p.getNome()); System.out.println("Descrição.....: " + p.getDescricao()); System.out.println("Preço.........: " + p.getPreco()); System.out.println("*** E s t o q u e   d o   P r o d u t o ***"); System.out.println("Situação......: " + p.getEstoque().getSituacao()); System.out.println("Quantidade....: " + p.getEstoque().getQuantidade()); System.out.println("Mínimo........: " + p.getEstoque().getQtdMinima()); System.out.println("Mínimo........: " + p.getEstoque().getQtdMaxima()); System.out.println(); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>142</mark>** 



<mark>A execução do programa anterior exibirá no console da IDE o seguinte resultado:</mark> 

###### **<mark></> Código na área</mark>** 

**Dados do Produto: Nome..........: Camisa Descrição.....: Polo Preço.........: 130.0 *** E s t o q u e   d o   P r o d u t o *** Situação......: BLOQUEADO Quantidade....: 0 Mínimo........: 0 Mínimo........: 0** 

**Dados do Produto: Nome..........: Camisa Descrição.....: Polo Preço.........: 130.0 *** E s t o q u e   d o   P r o d u t o *** Situação......: BLOQUEADO Quantidade....: 0 Mínimo........: 10 Mínimo........: 1000** 

**Dados do Produto: Nome..........: Camisa Descrição.....: Polo Preço.........: 130.0 *** E s t o q u e   d o   P r o d u t o *** Situação......: ATIVO Quantidade....: 200 Mínimo........: 10 Mínimo........: 1000** 

Cada valor do enum será uma instância de ESituacao. Por isso, é possível a personalização do objeto definindo atributos e métodos para cada valor. O código a seguirmostra a implementação otimizada para o enum ESituacao. No exemplo foram declarados dois atributos, descricao e detalhamento. Observe que apenas métodos get foram implementados para esses atributos, haja vista que seus valores são inicializados por meio de um construtor privado de ESituacao e não devem ser alterados por entidades (objetos) externos, pois os valores são constantes. Este 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>143</mark>** 



construtor é privado, pois ele serve apenas para criar os objetos ATIVO, INATIVO e BLOQUEADO, cada qual com os valores passados como parâmetros. 



<!-- Start of picture text -->
</> Código na área<br><!-- End of picture text -->

**public enum ESituacao { ATIVO("Ativo", "Permite a movimentação."), INATIVO("Inativo", "Movimentações não permitidas."), BLOQUEADO("Bloqueado", "Movimentações bloqueadas."); private String descricao; private String detalhamento; private ESituacao(String descrciao, String detalhamento) { this.descricao = descrciao; this.detalhamento = detalhamento; } public String getDescricao() { return descricao; } public String getDetalhamento() { return detalhamento; } }** 

<mark>Acesse o projeto</mark> **<u><mark>prj-vendas-12-enum-02</mark></u>** <u><mark>no Github.</mark></u> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>144</mark>** 



O uso dos métodos **getters** implementados no **enum ESituacao** podem ser observados na implementação da classe **MainApp** apresentada no código a seguir. 

**<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class MainApp { public static void main(String[] args) { Categoria c1 = new Categoria(1, "Vestuário"); Produto p1 = new Produto(1, "Camisa", "Polo", BigDecimal.valueOf(130.0), c1); print(p1); p1.getEstoque().setQtdMinima(10); p1.getEstoque().setQtdMaxima(1000); //Tentativa de reposição sem efeito: //A situação do estoque é iniciada com BLOQUEADO p1.getEstoque().repor(200); //exibindo os dados do produto print(p1); //Atualizando a situação do estouqe do produto para ATIVO p1.getEstoque().setSituacao(ESituacao.ATIVO); //movimentação do estoque do produto p1 p1.getEstoque().repor(200); //exibindo os dados do produto com estoque atualizado print(p1); } public static void print(Produto p) { System.out.println("Dados do Produto:"); System.out.println("Nome..........: " + p.getNome()); System.out.println("Descrição.....: " + p.getDescricao()); System.out.println("Preço.........: " + p.getPreco()); System.out.println("*** E s t o q u e   d o   P r o d u t o ***"); System.out.println("Situação......: " + p.getEstoque().getSituacao().getDescricao() + ", " +p.getEstoque().getSituacao().getDetalhamento()); System.out.println("Quantidade....: " + p.getEstoque().getQuantidade()); System.out.println("Mínimo........: " + p.getEstoque().getQtdMinima()); System.out.println("Mínimo........: " + p.getEstoque().getQtdMaxima()); System.out.println(); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>145</mark>** 



<mark>A execução do programa anterior exibirá no console o seguinte resultado:</mark> 

**<mark></> Código na área</mark>** 

**Dados do Produto: Nome..........: Camisa Descrição.....: Polo Preço.........: 130.0 *** E s t o q u e   d o   P r o d u t o *** Situação......: Bloqueado, Movimentações bloqueadas. Quantidade....: 0 Mínimo........: 0 Mínimo........: 0 Dados do Produto: Nome..........: Camisa Descrição.....: Polo Preço.........: 130.0 *** E s t o q u e   d o   P r o d u t o *** Situação......: Bloqueado, Movimentações bloqueadas. Quantidade....: 0 Mínimo........: 10 Mínimo........: 1000 Dados do Produto: Nome..........: Camisa Descrição.....: Polo Preço.........: 130.0 *** E s t o q u e   d o   P r o d u t o *** Situação......: Ativo, Permite a movimentação. Quantidade....: 200 Mínimo........: 10 Mínimo........: 1000** 

Concluindo, **enums** são poderosos para definir conjuntos fixos de valores, melhorando a organização, a legibilidade e a segurança do código. Eles são ideais para representar conceitos com valores constantes e fixos e podem ser estendidos para incluir comportamento adicional. 

Este foi mais um tópico estudado nesta Unidade Curricular. O próximo estudo trata da herança e conceitos no entorno deste que é um dos principais temas da orientação a objetos. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>146</mark>** 



## **<mark>9. Herança</mark>** 

Neste tópico do estudo, trataremos do conceito da **Herança** e demais que são definidos a partir deste, sendo eles, **Classes Abstratas** , **Polimorfismo** e **Interfaces** . Juntamente com esses conceitos, estudaremos também os **métodos sobrescritos (** **_overriding_ )** . 

A **Herança** é um mecanismo da orientação a objetos para implementar a generalização e especialização de classes. A **Herança** permite que uma classe (subclasse - especializada) herde atributos e métodos de outra classe (superclasse - genérica). Isso promove a reutilização de código. 



No diagrama de classes da UML, essa relação é apresentada na forma de **hierarquia de classes** conforme mostra a figura abaixo. Uma **linha contínua com uma seta fechada** (diferente da seta usada na associação de classes) indica a direção em relação a especialização para a generalização. De acordo com a figura abaixo, as subclasses **ClasseB** e **ClasseC** (especialização) herdam atributos e métodos da superclasse **ClasseA** (genérica), assim como subclasses **ClasseB1** , **ClasseB2** e **ClasseB3** herdam as características da superclasse **ClasseB** . Para essa situação, é bom destacar que as subclasses **ClasseB1** , **ClasseB2** e **ClasseB3** são também herdeiras das características da superclasse **ClasseA** por meio da herança que a **ClasseB** tem da **ClasseA** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>147</mark>** 



Representação da hierarquia de classes no diagrama de classes da UML 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

No **Sistema de Vendas** , a hierarquia está estabelecida entre as classes **Fornecedor (superclasse)** com **Nacional** e **Internacional (subclasses)** , conforme ilustra o diagrama de classes a seguir: 

Hierarquia de classe entre as classes **Fornecedor** , **Nacional** e **Internacional** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A implementação da **Herança** na linguagem de programação Java se faz com a palavra reservada **extends** na declaração junto ao nome da classe: **public classe subclasse extends superclasse** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>148</mark>** 



Os códigos a seguir apresentam a implementação das subclasses Nacional e Internacional. Primeiramente, a superclasse Fornecedor, que em relação a implementação já realizada, não tem qualquer alteração, por enquanto. 

Veja o código da Superclasse Fornecedor. 

**<mark></> Código na área</mark>** 

**import java.util.ArrayList; import java.util.List; public class Fornecedor { private int id; private String nome; private String email; private String fone; private List<Produto> produtos = new ArrayList<>(); public Fornecedor() { super(); } public Fornecedor(int id, String nome, String email, String fone) { this.id = id; this.nome = nome; this.email = email; this.fone = fone; } //Considerar os métodos getters e setters, add, remove e toString //. . . }** 

Acesse o projeto **<u><mark>prj-vendas-13-heranca-01</mark></u>** no Github. 

No próximo código é apresentada a implementação da subclasse Nacional. Neste código é importante notar que a relação de herança está na definição da classe com o uso da palavra reservada extends e não na declaração de um atributo como fora feito nas relações de associação de classes. Desta forma, dizemos que a classe Nacional herda (extends) a classe Fornecedor. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>149</mark>** 



**<mark></> Código na área</mark>** 

**public class Nacional extends Fornecedor { private String cnpj; public Nacional() { super(); } public Nacional(int id, String nome, String email, String fone, String cnpj) { super(id, nome, email, fone); this.cnpj = cnpj; } public String getCnpj() { return cnpj; } public void setCnpj(String cnpj) { this.cnpj = cnpj; } @Override public String toString() { return "Nacional [cnpj=" + cnpj + "]"; } }** 

Da mesma forma, é realizada a implementação da herança (extends) do tipo Fornecedor na classe Internacional, conforme pode ser observado no código a seguir. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>150</mark>** 



**<mark></> Código na área</mark>** 

**public class Internacional extends Fornecedor { private String pais; private String nif; public Internacional() { super(); } public Internacional(int id, String nome, String email, String fone, String pais, String nif) { super(id, nome, email, fone); // TODO Auto-generated constructor stub this.pais = pais; this.nif = nif; } public String getPais() { return pais; } public void setPais(String pais) { this.pais = pais; } public String getNif() { return nif; } public void setNif(String nif) { this.nif = nif; } @Override public String toString() { return "Internacional [pais=" + pais + ", nif=" + nif + "]"; } }** 

Observe que em ambas as classes **Nacional** e **Internacional** , respectivamente, apenas os atributos **cnpj** , **nif** e **pais** foram declarados e os métodos **getters** e **setters** para esses atributos foram implementados. Mas vale destacar que, pela **herança** , essas entidades assumem os atributos e métodos implementados na classe **Fornecedor** . 

Outro detalhe importante das classes **Nacional** e **Internacional** é a chamada do 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>151</mark>** 



método construtor da superclasse. Essa chamada é realizada pelo método **super** (superclasse). Desta forma, ao chamar o construtor de classe para construir um objeto **Nacional** ou **Internacional** , primeiramente, de forma implícita, é chamado o construtor da classe **Fornecedor** , seguido das instruções do construtor da subclasse. 

**Ao instanciar um objeto da subclasse, um objeto da superclasse é instanciado automaticamente para construir o objeto todo. Por exemplo, ao chamar o construtor de Nacional o construtor de Fornecedor é chamado automaticamente, afinal, um objeto Nacional é também um objeto Fornecedor.** 

No código a seguir, é mostrada a classe **MainApp** , na qual são instanciados e inicializados os objetos de cada uma das entidades, bem como, a chamada do método **print** apropriado para exibir os dados de cada um dos objetos. 

**<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class MainApp { public static void main(String[] args) { Fornecedor fornecedor = new Fornecedor( 1, "Empresa A", "empresaa@contato.com", "43211234"); print(fornecedor); Nacional fNacional = new Nacional( 2, "Empresa B", "empresab@contato.com", "987654321", "11.222.333/0001-99"); print(fNacional); Internacional fInternacional = new Internacional( 3, "Empresa C", "empresac@contato.com", "987654321", "Espanha", "12345678-9"); print(fInternacional); }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>152</mark>** 



**//imprime os detalhes do supertipo Fornecedor public static void print(Fornecedor f) { System.out.println("Dados do fornecedor"); System.out.println("Nome..........: " + f.getNome()); System.out.println("E-mail........: " + f.getEmail()); System.out.println("Fone..........: " + f.getFone()); System.out.println(); } //Sobrecarga do método print, //imprime os detalhes do subtipo Nacional public static void print(Nacional fn) { System.out.println("Dados do fornecedor Nacional"); System.out.println("Dados herdados - genéricos"); System.out.println("Nome..........: " + fn.getNome()); System.out.println("E-mail........: " + fn.getEmail()); System.out.println("Fone..........: " + fn.getFone()); System.out.println("Dados específicos - especializados"); System.out.println("Cnpj..........: " + fn.getCnpj()); System.out.println(); } //Sobrecarga do método print, //imprime os detalhes do subtipo Internacional public static void print(Internacional fi) { System.out.println("Dados do fornecedor Internacional"); System.out.println("Dados herdados - genéricos"); System.out.println("Nome..........: " + fi.getNome()); System.out.println("E-mail........: " + fi.getEmail()); System.out.println("Fone..........: " + fi.getFone()); System.out.println("Dados específicos - especializados"); System.out.println("País..........: " + fi.getPais()); System.out.println("Nif...........: " + fi.getNif()); System.out.println(); }** 

**}** 

<mark>A execução do programa</mark> **<mark>MainApp</mark>** <mark>exibirá o seguinte resultado no console da IDE.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>153</mark>** 



###### **<mark></> Código na área</mark>** 

**Dados do fornecedor Nome..........: Empresa A E-mail........: empresaa@contato.com Fone..........: 43211234** 

**Dados do fornecedor Nacional Dados herdados - genéricos Nome..........: Empresa B E-mail........: empresab@contato.com Fone..........: 987654321 Dados específicos - especializados Cnpj..........: 11.222.333/0001-99** 

**Dados do fornecedor Internacional Dados herdados - genéricos Nome..........: Empresa C E-mail........: empresac@contato.com Fone..........: 987654321 Dados específicos - especializados País..........: Espanha Nif...........: 12345678-9** 

**Neste primeiro exemplo da classe MainApp, você verá a implementação de três métodos print na mesma classe, sendo que cada um deles receberá parâmetros diferentes, Fornecedor, Nacional e Internacional. A esse tipo de implementação de métodos, chamamos de overloading, ou sobrecarga de métodos.** 

Cada método **print** recebe uma instância de um tipo específico de objeto e imprime os detalhes do tipo. Observe que os métodos **print** de **Nacional** e **Internacional** chamam métodos que foram implementados na superclasse **Fornecedor** sem precisar uma instância explícita de um objeto deste tipo. Isso se dá pelo conceito de **herança** , e já falamos que um objeto desse tipo será criado automaticamente e seus 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>154</mark>** 



métodos poderão ser utilizados tanto pela instância de **Nacional** quanto de **Internacional** . 

Para facilitar o entendimento vamos ilustrar na próxima figura o que acontece na memória com cada uma das instâncias ( **fornecedor** , **fNacional** e **fInternacional** ) que foram criadas na classe **MainApp** . 

Representação das instâncias de objetos do tipo **fornecedor** na memória 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Na linguagem de programação Java, toda classe herda naturalmente a classe **Object** do pacote **java.lang** . Isto é, quando você implementar uma classe e não declarar explicitamente uma herança com **extends** , de forma implícita, isso acontecerá pelo compilador da linguagem. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>155</mark>** 



###### **Exemplos: Declaração explícita** 

**public class Produto** 

###### **Declaração implícita** 

**public class Produto extends Object** 

###### **Declaração explícita** 

**public class Estoque** 

###### **Declaração implícita** 

**public class Estoque extends Object** 

A ordem de criação dos objetos que pertencem a uma hierarquia de classes é sempre da superclasse para as classes especializadas. Deste modo, ao instanciar um objeto do tipo **Nacional** (com a instrução **new Nacional()** ), será construído, na seguinte ordem, um **Object** , um **Fornecedo** r e, por fim, um **Nacional** . Neste caso é importante notar que serão construídos três objetos, com apenas a chamada de um construtor, para formar a hierarquia do objeto **Nacional** . 

**No projeto anterior, a variável fornecedor do tipo Fornecedor recebe uma instância de objeto Fornecedor com a chamada do construtor new Fornecedor(). Neste caso, não há como identificar e tão pouco afirmar qual é a especialização do objeto, Fornecedor Nacional ou Fornecedor Internacional, pois a instância criada foi de Fornecedor genérico.** 

Permitir a criação de um objeto genérico pode se tornar duvidoso, pois não é possível afirmar qual é a especialização do objeto. Quando tratamos de **Herança** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>156</mark>** 



normalmente a classe genérica se trata de um tipo **Abstrato** , que para melhor clareza é necessário que façamos uso da especialização do tipo. 



Fazendo uma analogia, imagine agora uma **mesa** ! Você pode descrever mentalmente a mesa que você imaginou? 

**Mesa** é um conceito muito genérico, e entre tantas imaginações, talvez a primeira que lhe veio à mente foi aquela que esteja mais próxima de você neste momento, quem sabe a mesa de computador. Mas outros talvez imaginaram a mesa de jantar, a mesa de bar, a mesa de centro de sala ou, até mesmo, a mesa de som, enfim, são tantas mesas. O termo Mesa, por ser tão genérico, certamente dificulta identificar o tipo de mesa, logo, seria muito melhor se eu lhe pedisse para imaginar uma mesa de jantar, por exemplo, que é um conceito que deriva do conceito principal de mesa, mas agora com alguma especificidade que melhor a identifica. Em outras palavras, chegamos ao ponto de entender que quando temos uma hierarquia de classe não é muito desejável que objetos da superclasse sejam instanciados, afinal, normalmente são genéricos, e assim é melhor que tratemos dos conceitos especializados sem perder a essência do conceito geral. Para evitar a instanciação de objetos genéricos, entramos então com o conceito de classes Abstratas, o próximo assunto deste livro. 

### **<mark>Classes abstratas</mark>** 

Classes abstratas são classes que não podem ser instanciadas diretamente e podem conter métodos abstratos (sem implementação). Elas servem como base para outras classes, isto é, para implementação de conceitos comuns (genéricos) em uma hierarquia de classes. 

###### **As classes abstratas oferecem atributos e comportamentos comuns às suas subclasses.** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>157</mark>** 



Devemos implementar classes abstratas quando se tem uma classe genérica que não faz sentido ser instanciada por si só, mas fornece uma estrutura para classes específicas. 

Por exemplo: 

**01 Clientes** 

- a) Classe abstrata: Cliente 

- b) Classes especializadas: ClientePessoaFisica e ClientePessoaJuridica 

#### **02 Contas Bancárias** 

- a) Classe abstrata: ContaBancaria b) Classes especializadas: ContaPoupanca e ContaCorrente 

#### **<título>s 03 Geométricas** 

- a) Classe abstrata: <título>Geometrica 

- b) Classes especializadas: Circulo, Quadrado e Triangulo 

**04 Fornecedores** 

- a) Classe abstrata: Fornecedor b) Classes especializadas: Nacional e Internacional 

No diagrama de classes da UML uma classe abstrata é identificada pelo formato da fonte aplicada no nome da classe que deve estar em **_itálico_** ou marcada com o estereótipo **<<abstract>>** . Ambas as formas são ilustradas respectivamente nos diagramas (a) e (b) da figura seguinte. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>158</mark>** 



Formas de representação de classes abstratas no diagrama de classes da UML, (a) identificador em **_itálico_** , (b) identificação com o estereótipo **<<abstract>>** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

No projeto do Sistema de Vendas, a classe **Fornecedor** tem essa característica, por certo, um **Fornecedor** deverá ser do subtipo **Nacional** ou **Internacional** . Assim, a classe **Fornecedor** passa a ser **Abstrata** , conforme mostra o diagrama seguinte. Observe que o nome da classe está em **_itálico_** . 

<mark>Classe</mark> **<mark>Fornecedor</mark>** <mark>abstrata no sistema de Vendas</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>159</mark>** 



A partir do diagrama de classes, e seguindo o raciocínio lógico de implementação do projeto do Sistema de Vendas, por enquanto, a única classe da hierarquia de classes (herança) que sofre alteração é a classe **Fornecedor** , que deve receber na declaração da classe a palavra reservada **_abstract_** , conforme mostra o código a seguir. 

Implementação da classe **_abstrata_ Fornecedor** . 

###### **<mark></> Código na área</mark>** 

**public abstract class Fornecedor { private int id; private String nome; private String email; private String fone; //Lista de produtos do fornecedor private List<Produto> produtos = new ArrayList<>(); //Considere a implementação dos métodos já codificados //. . . }** 

Com a declaração **abstract** da classe **Fornecedor** , ela não poderá mais ser instanciada. Observe que, na tentativa de instanciação na classe **MainApp** , um erro é apontado imediatamente pela IDE conforme mostra a figura a seguir. 

Acesse o projeto **<u><mark>prj-vendas-14-abstract-01</mark></u>** no Github. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>160</mark>** 



Erro na tentativa de instanciar um objeto a partir de uma classe Abstrata 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Desta maneira, somos forçados a criar apenas objetos do tipo **Nacional** ou **Internacional** , dando garantias em relação ao tipo específico de dados que estamos tratando, evitando, assim, possíveis dúvidas, isto é, o objeto instanciado ou será **Nacional** ou **Internacional** . A correção da classe **MainApp** é apresentada no código a seguir. 

Implementação da classe **_abstrata_ Fornecedor** . 

**<mark></> Código na área</mark>** 

**public class MainApp  { public static void main(String[] args) { Nacional fNacional = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); print(fNacional); Internacional fInternacional = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); print(fInternacional); } //Considere a implementação dos métodos print do projeto anterior //. . . }** 

No próximo assunto, trataremos o conceito de **Interface** , que, diferentemente das classes abstratas, tem somente métodos abstratos. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>161</mark>** 



### **<mark>Interfaces</mark>** 

Uma **interface** define um contrato que outras classes podem implementar. Diferente de classes abstratas, as interfaces não têm atributos ou métodos concretos. 

A implementação de **interfaces** em um projeto serve para garantir que diferentes classes tenham implementações de métodos específicos sem se preocupar com a hierarquia de classes. 

A implementação de **interfaces** é desejável quando você quer que classes diferentes implementem comportamentos comuns, independentemente de onde estão na hierarquia de classes. 

**Para garantir que objetos passem a fornecer certos comportamentos, o uso de contrato acaba por ser a forma mais apropriada para prover implementações de funcionalidades, para isso, o conceito de interface é a solução para o problema.** 

Por exemplo, portas e janelas, que são objetos diferentes, **devem** ter os métodos **abrir** e **fechar** . Assim, é desejável que uma interface seja criada para garantir o contrato de **Abertura** . A figura a seguir apresenta o diagrama de classe com a **interface IAbertura** . Observe que **Porta** e **Janela** estão representadas por hierarquias diferentes, porém, ambas as hierarquias, declaram a implementação da **interface IAbertura** , no sentido de garantir a implementação dos métodos **abrir** e **fechar** , cada uma de sua maneira conforme suas especificidades, isto é, cada tipo de objeto terá seu próprio comportamento para **abrir** e **fechar** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>162</mark>** 



Representação da **Interface IAbertura** e a relação das classes **Porta** e **Janela** com ela no diagrama de classes da UML 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**Comumente, o nome de uma Interface começa com a letra “I” seguido de um substantivo que identifica melhor a interface (ou contrato).** 

No diagrama de classes da UML, a interface deve ser identificada com o estereótipo **<<interface>>** , e a **classe** que declarar a implementação da **interface** , firmando o contrato, deve ter uma **ligação** por meio de uma **linha pontilhada** com uma **ponta de seta fechada** no sentido **classe** para **interface** . É importante notar que os métodos **_abrir_** e **_fechar_** são abstratos e estão declarados somente na **interface IAbertura** , mas, pela regra da **implementação da interface** , todas as classes concretas deverão oferecer a implementação destes métodos. 

Por meio da definição de **interfaces** , é possível ocultar detalhes da implementação de métodos de classes concretas. Desta forma, quando um tipo de interface for declarado estará a disposição os métodos declarados, porém os detalhes da implementação ficam a cargo das classes concretas. Caso uma manutenção seja necessária, não haverá necessidade de alterar o nome dos métodos, apenas os códigos que implementam os comportamentos dos métodos. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>163</mark>** 



**Para fins de demonstração este exemplo não leva em conta os atributos e métodos específicos das classes Porta e Janela, mas sinta-se à vontade para experimentar, refazendo o diagrama de classes e adaptando a implementação do projeto.** 

No código a seguir você verá a implementação da interface IAbertura com a declaração dos métodos abrir e fechar. 

**<mark></> Código na área</mark>** 

**public interface IAbertura { public void abrir(); public void fechar(); }** 

Acesse o projeto **<u><mark>PrjInterfaceContrato-IAbertura-1</mark></u>** no Github. 

Vale observar que os métodos **abrir** e **fechar** , mesmo não tendo a declaração explícita da palavra reservada **abstract** , são abstratos, isto é, são somente declarados e terminados com “;” (ponto-e-vírgula) sem a implementação do corpo do método. A implementação desses métodos é obrigatória e será realizada nas classes concretas do projeto, mas poderia ser feito também em classes abstratas. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>164</mark>** 



Para implementar a interface em uma classe Java, é necessário fazer a declaração com a palavra reservada **_implements_** . 

**Ao fazer o uso de** **_implements_ na declaração de uma classe, assumiremos que os métodos abstratos dessa interface serão implementados de acordo com as especificidades da classe, seja ela abstrata ou concreta.** 

O código a seguir apresenta a declaração implements nas classes Porta e Janela. O primeiro é o Código da classe abstrata Porta. 

**<mark></> Código na área</mark>** 

**public abstract class Porta implements IAbertura{ }** 

<mark>Agora o segundo, é o Código da classe abstrata</mark> **<mark>Janela</mark>** <mark>.</mark> 

###### **<mark></> Código na área</mark>** 

**public abstract class Janela implements IAbertura{ }** 

Por serem abstratas e tão genéricas, é difícil ainda definir os comportamentos de **abrir** e **fechar** nas classes abstratas **Porta** e **Janela** , tarefas essas que serão delegadas às classes concretas do diagrama conforme mostram os códigos a seguir. Mas antes disso, observe na figura abaixo que um erro de sintaxe é apontado pelo IDE devido ao fato de uma classe concreta não implementar os métodos abstratos **abrir** e **fechar** , em outras palavras, é como dizer que o contrato foi assinado mas 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>165</mark>** 



não cumprido. Pois ao declarar que **PortaCorrer** herda de **Porta** , e ela, por sua vez, diz implementar os métodos da interface **IAbertura** , pelo contrato é necessário que os métodos **abrir** e fechar devam ser implementados. 

Erro na declaração da classe concreta **PortaCorrer** por não implementar os métodos abstratos **abrir** e **fechar** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Veja na sequência a implementação das classes concretas que derivam da superclasse abstrata Porta. Teremos a implementação de três classes. A primeira é a classe PortaCorrer. 

**<mark></> Código na área</mark>** 

Código das classes concretas herdeiras da classe abstrata Porta. A classe PortaCorrer apresenta o seguinte código. **public class PortaCorrer extends Porta { @Override public void abrir() { System.out.println("Abrindo a porta de correr."); } @Override public void fechar() { System.out.println("Fechando a porta de correr."); } }** A classe PortaGiratoria apresenta o seguinte código. **public class PortaGiratoria extends Porta { @Override public void abrir() { System.out.println("Abrindo a porta giratória."); }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>166</mark>** 



**@Override public void fechar() { System.out.println("Fechando a porta giratória."); } }** A classe PortaConvencional apresenta o seguinte código. **public class PortaConvencional extends Porta { @Override public void abrir() { System.out.println("Abrindo a porta convencional."); } @Override public void fechar() { System.out.println("Fechando a porta convencional."); } }** 

**No código, você vai ver a anotação @Override, mas, por enquanto, não se apegue a isso, mais tarde, trataremos desse assunto com mais profundidade.** 

Veja a seguir a implementação das classes concretas que derivam da superclasse abstrata **Janela** . 

Primeiro temos a classe **JanelaCorrer** que apresenta o seguinte código. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>167</mark>** 



###### **<mark></> Código na área</mark>** 

Código das classes concretas herdeiras da classe abstrata Janela. A classe JanelaCorrer apresenta o seguinte código. **public class JanelaCorrer extends Janela { @Override public void abrir() { System.out.println("Abrindo a janela de correr."); } @Override public void fechar() { System.out.println("Fechando a janela de correr."); } }** A classe JanelaBasculante apresenta o seguinte código. **public class JanelaBasculante extends Janela { @Override public void abrir() { System.out.println("Abrindo a janela basculante."); } @Override public void fechar() { System.out.println("Fechando a janela basculante."); } }** 

O código a seguir mostra a instanciação de objetos do tipo Porta  e Janela na classe MainApp do projeto. Note que qualquer um dos tipos executará os métodos abrir e fechar quando invocados, dando a garantia de que foram implementados, estando assim em conformidade com o contrato declarado na interface Abertura. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>168</mark>** 



**<mark></> Código na área</mark>** 

**public class MainApp { public static void main(String[] args) { Porta p1 = new PortaCorrer(); Porta p2 = new PortaConvencional(); Janela j1 = new JanelaCorrer(); Janela j2 = new JanelaBasculante(); p1.abrir(); p1.fechar(); p2.abrir(); p2.fechar(); j1.abrir(); j1.fechar(); j2.abrir(); j2.fechar(); } }** 

Ao executar o programa acima, será exibido o seguinte resultado no console do IDE. Para cada tipo de porta e janela, é possível observar que são executados comportamentos diferentes pelas mensagens que são exibidas na tela. 

**<mark></> Código na área</mark>** 

**Abrindo a porta de correr. Fechando a porta de correr. Abrindo a porta convencional. Fechando a porta convencional. Abrindo a janela de correr. Fechando a janela de correr. Abrindo a janela basculante. Fechando a janela basculante.** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>169</mark>** 



**É fácil notar que o exemplo anterior exibe apenas mensagens diferentes para comportamentos comuns de abrir e fechar. Mas, para ir um pouco além, você poderia imaginar um sistema automatizado de aberturas e fechamentos de portas e janelas, e entender que os mecanismos de abrir e fechar teriam implementações diferentes conforme suas especificidades.** 

Agora que você já tem conhecimento sobre **interface** , é hora de ver um exemplo no projeto do **Sistema de Vendas** . O diagrama de classes a seguir ilustra a aplicação da **interface IResumoDados** nas classes **Cliente** e **Fornecedor** . Por esse diagrama é possível observar que nem sempre uma **interface** é utilizada em uma hierarquia de classes. A **Interface IResumoDados** possui dois métodos: 

getDados(): String → provê os dados da entidade correspondente em uma **1** String. 

getDados(msg: String): String → provê os dados da entidade correspondente **2** com uma mensagem adicional (msg) em uma String. 

Desta forma, toda entidade que assumir o contrato **_IResumoDados_** deverá implementar os métodos **getDados** da forma mais apropriada, conforme suas especificidades. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>170</mark>** 



Interface **_IResumoDados_** com métodos **getDados** abstratos, e classes **Fornecedor** e **Cliente** que assumem o contrato com a **Interface** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A seguir você verá os códigos da **Interface** da classe **Cliente** e do ajuste das classes da hierarquia de **Fornecedor** para comportar o conceito. 

###### **<mark></> Código na área</mark>** 

Código da **interface IResumoDados** e os métodos abstratos **getDados** . 

**public interface IResumoDados {** 

**public String getDados();** 

**public String getDados(String msg);** 

**}** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>171</mark>** 



Acesse o projeto **<u><mark>prj-vendas-15-interface-01</mark></u>** <mark>no Github.</mark> 

O código da classe Cliente é apresentado a seguir. Note que ela declara que implementa (implements) a interface IResumoDados e fornece a implementação concreta dos métodos getDados. Para uma melhor observação, os métodos construtores e de acesso (getters e setters) foram ocultados. 

###### **<mark></> Código na área</mark>** 

Código da classe **Cliente** . Para uma melhor observação, os métodos construtores e de acesso ( **_getters_** e **_setters_** ) foram ocultados. **import java.time.LocalDate; public class Cliente implements IResumoDados { private int id; private String nome; private String cpf; private String telefone; private String endereco; private LocalDate dataNascimento; //Considere também a implementação dos construtores e getters e setters //. . . @Override public String toString() { return nome; } @Override public String getDados() { StringBuilder sb = new StringBuilder(); sb.append("Nome.........: ").append(nome).append("\n"); sb.append("CPF..........: ").append(cpf).append("\n"); sb.append("Fone.........: ").append(telefone).append("\n"); sb.append("Endereço.....: ").append(endereco).append("\n"); sb.append("Data Nasc....: ").append(dataNascimento).append("\n"); return sb.toString(); } @Override public String getDados(String msg) { StringBuilder sb = new StringBuilder(); sb.append(getDados()).append(msg).append("\n"); return sb.toString(); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>172</mark>** 



A classe **Fornecedor** , mostrada a seguir, apresenta a declaração **implements** e a implementação dos métodos **getDados** para prover os dados (atributos) da classe superclasse. 

**<mark></> Código na área</mark>** 

Código da classe **Fornecedor** com a declaração **_implements_** e implementação dos métodos **_getDados_** . **import java.util.ArrayList; import java.util.List; public abstract class Fornecedor implements IResumoDados { private int id; private String nome; private String email; private String fone; //Lista de produtos do fornecedor private List<Produto> produtos = new ArrayList<>(); //Considere a implementação dos métodos construtores e de acesso //. . . @Override public String getDados() { StringBuilder sb = new StringBuilder(); sb.append("Nome...........: ").append(nome).append("\n"); sb.append("Email..........: ").append(email).append("\n"); sb.append("Fone...........: ").append(fone).append("\n"); sb.append("Nome...........: ").append(nome).append("\n"); return sb.toString(); } @Override public String getDados(String msg) { StringBuilder sb = new StringBuilder(); sb.append(getDados()).append(msg).append("\n"); return sb.toString(); } }** 

<mark>A seguir, o código da classe</mark> **<mark>Nacional</mark>** <mark>.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>173</mark>** 



###### **<mark></> Código na área</mark>** 

Código da classe **Nacional** com a herança de **Fornecedor** e sobrescrita ( _override_ ) dos métodos **_getDados_** . **public class Nacional extends Fornecedor { private String cnpj; //Considere a implementação dos métodos construtores e de acesso //. . . @Override public String getDados() { StringBuilder sb = new StringBuilder(); sb.append(super.getDados()); sb.append("CNPJ...........: ").append(cnpj).append("\n"); return sb.toString(); } @Override public String getDados(String msg) { StringBuilder sb = new StringBuilder(); sb.append(getDados()).append(msg).append("\n"); return sb.toString(); } }** 

Observe que o primeiro método **getDados** faz uma chamada a **super** (super.getDados()). Nessa condição, quando o método **getDados()** de **Nacional** for invocado, ele faz uma chamada ao **getDados()** da superclasse **Fornecedor** . Deste modo, se obtêm inicialmente os dados comuns de **Fornecedor** e depois os dados especializados de **Nacional** . Assim, os códigos implementados no método **getDados** do **Fornecedor** são reaproveitados também nas subclasses. Essa situação é realizada também na classe **Internacional** . 

**O reaproveitamento de código é útil também para manutenção de sistemas, assim, se qualquer alteração for necessária na classe Fornecedor, é certo que ela refletirá também nas subclasses.** 

O próximo código é a implementação da classe Internacional  com a herança de Fornecedor e sobrescrita (override) dos métodos getDados. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>174</mark>** 



**<mark></> Código na área</mark>** 

**public class Internacional extends Fornecedor { private String pais; private String nif; //Considere a implementação dos métodos construtores e de acesso //. . . @Override public String getDados() { StringBuilder sb = new StringBuilder(); sb.append(super.getDados()); sb.append("NIF............: ").append(nif).append("\n"); sb.append("País...........: ").append(pais).append("\n"); return sb.toString(); } @Override public String getDados(String msg) { StringBuilder sb = new StringBuilder(); sb.append(getDados()).append(msg).append("\n"); return sb.toString(); } }** 

Realizada a codificação das classes que implementam a **_interface IResumoDados_** e tornam concreta a implementação dos métodos **getDados** , conforme o contrato, é mostrado agora a classe **MainApp** com instanciação de objetos **Cliente** e **Fornecedor** ( **Nacional** e **Internacional)** e a chamada dos métodos **getDados** por meio dos métodos **print** da classe. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>175</mark>** 



**<mark></> Código na área</mark>** 

**import java.time.LocalDate; public class MainApp  { public static void main(String[] args) { Cliente cliente = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); print(cliente); Nacional fNacional = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); print(fNacional); Internacional fInternacional = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); print(fInternacional); } //imprime os detalhes do supertipo Fornecedor public static void print(Fornecedor f) { System.out.println("Dados do fornecedor"); System.out.println(f.getDados()); System.out.println(); } //Sobrecarga do método print, //imprime os detalhes do subtipo Nacional public static void print(Nacional fn) { System.out.println("Dados do fornecedor Nacional"); System.out.println(fn.getDados()); System.out.println(); } //Sobrecarga do método print, //imprime os detalhes do subtipo Internacional public static void print(Internacional fi) { System.out.println("Dados do fornecedor Internacional"); System.out.println(fi.getDados()); System.out.println(); } //Sobrecarga do método print, //imprime os detalhes do cliente public static void print(Cliente c) { System.out.println("Dados do cliente"); System.out.println(c.getDados()); System.out.println(); }** 

**}** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>176</mark>** 



<mark>A execução do projeto anterior exibirá o seguinte conteúdo no</mark> **<mark>console</mark>** <mark>do IDE.</mark> 

###### **<mark></> Código na área</mark>** 

**Nome.........: Fulano CPF..........: 123.321.456-99 Fone.........: 48-999887766 Endereço.....: Rua Tal Data Nasc....: 2024-09-05** 

**Dados do fornecedor Nacional Nome...........: Empresa B Email..........: contato@empresab.com Fone...........: 987654321 Nome...........: Empresa B CNPJ...........: 11.222.333/0001-99** 

**Dados do fornecedor Internacional Nome...........: Empresa C Email..........: contato@empresac.com Fone...........: 987654321 Nome...........: Empresa C NIF............: 12345678-9 País...........: Espanha** 

Para finalizar, é importante observar que o método getDados() foi chamado por diferentes instâncias, inclusive de tipos distintos, porém, o comportamento de cada um (o resultado) foi diferente, caracterizando assim a implementação da **interface** . Feito isso, vamos ver que a chamada desses métodos e a escrita do nosso código pode ser agora otimizada com a aplicação do conceito de **polimorfismo** , que será o próximo assunto a ser tratado. 

Mas, antes, tente encontrar uma resposta para a reflexão a seguir: 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>177</mark>** 



**Deu bug?** 

**Pensando em contas bancárias como domínio de um problema, você consegue elaborar um diagrama de classes da UML que representa uma Interface IMovimentacao com os métodos sacar e depositar, e uma hierarquia de classes Conta (abstrata), Conta Corrente (Especial e Universitária) e Conta Poupança (concretas)? E como seria a implementação deste projeto?** 

### **<mark>Polimorf</mark> i** **<mark>smo</mark>** 

A palavra **polimorfismo** vem do grego e significa "muitas formas" (poli = muitos, morfismo = forma). Na programação orientada a objetos, esse conceito refere-se à capacidade de um objeto ou método assumir diferentes comportamentos ou formas, dependendo do contexto. Isso permite que um único método ou classe seja utilizado de maneiras diversas, adaptando-se dinamicamente ao tipo de dados ou à classe que o invoca. O polimorfismo é um dos pilares da POO, que promove flexibilidade e reutilização de código. 

Com o **polimorfismo** é possível  que métodos façam coisas diferentes com base no contexto, sem precisar alterar o código que invoca esses métodos. Podemos aplicar a implementação do **polimorfismo** quando diferentes classes derivadas precisam implementar de forma diferente o mesmo método definido na superclasse ou interface. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>178</mark>** 



**Por exemplo, ao efetuar a operação de saque em uma conta Poupança ou Conta Corrente, ambas as contas devem prover o método sacar, que será o método chamado por um objeto do tipo Conta. No entanto, a lógica interna de execução provavelmente será diferente. Isto quer dizer que a forma de chamar o método para ambas as situações será a mesma, no entanto, comportamento interno será diferente, agindo de forma distinta sobre os atributos (estado) dos objetos.** 

No contexto do conteúdo da Herança, você viu que as implementações requerem alguma palavra chave que identifique o tipo da implementação: 

<mark>Herança -</mark> **_<mark>extends</mark>_** <mark>Classe Abstrata -</mark> **_<mark>abstrac</mark>_** <mark>t Interface -</mark> **_<mark>interface</mark>_** <mark>Implementação de interfaces -</mark> **_<mark>implements</mark>_** 

No **polimorfismo** , não há tanta evidência assim, mas o uso da anotação **@override** na declaração de um método, na linguagem de programação Java, pode ser um sinal de que aquele método pode ser utilizado de forma polimórfica, pois em uma hierarquia de classes, esse método será executado de acordo com a instância de objeto que o invoca. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>179</mark>** 





**Override** é a sobrescrita de métodos, isto é, o mecanismo da POO que permite a uma subclasse fornecer uma implementação específica de um método que já foi definido em sua superclasse. O método sobrescrito na subclasse deve ter a mesma assinatura (nome, tipo de retorno e parâmetros) que o método original da superclasse. Esse conceito é usado para alterar ou personalizar o comportamento herdado de uma classe pai. 

É como se fosse dizer o que é método da superclasse faz é útil, mas na visão da subclasse não é suficiente e precisa ser especializado - reescrito para as condições do subtipo, melhorando o nível de detalhamento do método. 

Em relação ao diagrama de classes da UML mostramos também como são representados os conceitos de Herança, Classes Abstratas e Interfaces. De certa forma estes conceitos podem ser observados visualmente no diagrama. Por outro lado, não há algo que represente explicitamente o polimorfismo. Mas é necessário entender que onde se observa os conceitos supracitados, sobre eles pode ser aplicado o polimorfismo. 

Para entender, voltamos ao **Sistema de Vendas** , mais precisamente, na implementação do último projeto. Até o presente momento, sempre declaramos as variáveis de referência do tipo (subtipo) exato que ela é. 

**Deu bug?** 

**Mas você sabia que as variáveis podem ser declaradas a partir da superclasse?** 

<mark>Para lembrar, observe as declarações no código seguinte. Foram declaradas</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>180</mark>** 



<mark>variáveis do tipo</mark> **<mark>Cliente</mark>** <mark>,</mark> **<mark>Nacional</mark>** <mark>e</mark> **<mark>Internacional</mark>** <mark>.</mark> 

**<mark></> Código na área</mark>** 

**public static void main(String[] args) { Cliente cliente = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); print(cliente); Nacional fNacional = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); print(fNacional); Internacional fInternacional = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); print(fInternacional); }** 

A questão é que, pensando em polimorfismo, todas essas declarações poderiam ser feitas a partir do supertipo, dando assim uma flexibilidade para a chamada dos métodos sobrescritos (@override) e otimizando e/ou reduzindo a quantidade de códigos. Para entender melhor a aplicação do polimorfismo, vou alterar a classe MainApp e explicar o que acontecerá em cada situação. No código a seguir observe a declaração da variável de referência  fornecedor do tipo Fornecedor no método main, porém com instâncias de Nacional e Internacional. 

###### **<mark></> Código na área</mark>** 

**import java.time.LocalDate; public class MainApp  { public static void main(String[] args) { Cliente cliente = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); print(cliente); //Declaração da variável fornecedor do tipo Fornecedor Fornecedor fornecedor = null; //instanciação do objeto Nacional e atribuição ao fornecedor** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>181</mark>** 



**fornecedor = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); print(fornecedor); //instanciação do objeto Internacional e atribuição ao fornecedor fornecedor = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); print(fornecedor); } //imprime os detalhes do supertipo Fornecedor public static void print(Fornecedor f) { System.out.println("Dados do fornecedor"); System.out.println(f.getDados()); System.out.println(); } //Sobrecarga do método print, //imprime os detalhes do subtipo Nacional public static void print(Nacional fn) { System.out.println("Dados do fornecedor Nacional"); System.out.println(fn.getDados()); System.out.println(); } //Sobrecarga do método print, //imprime os detalhes do subtipo Internacional public static void print(Internacional fi) { System.out.println("Dados do fornecedor Internacional"); System.out.println(fi.getDados()); System.out.println(); } //Sobrecarga do método print, //imprime os detalhes do cliente public static void print(Cliente c) { System.out.println("Dados do cliente"); System.out.println(c.getDados()); System.out.println(); } }** 

<mark>Acesse o projeto</mark> **<u><mark>prj-vendas-16-polimorf</mark></u> i** **<u><mark>smo-01</mark></u>** <mark>no Github.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>182</mark>** 



No método **_main_** da classe anterior, é possível observar que ora a variável **fornecedor** recebe uma instância de **Nacional** , ora de **Internacional** . Temos aí um polimorfismo pelo fato de a variável **fornecedor** receber instâncias diferentes ( **subclasse** ) para o mesmo tipo de dado ( **superclasse** ). 

**Para demonstrar o polimorfismo, apenas a classe MainApp terá alterações, pois esse conceito não implica na modificação das classes de negócio do sistema. Isto é, o polimorfismo está intimamente ligado a forma como nos referimos a um objeto, desde que as implementações das classes de negócio e seus métodos tenham seguido uma hierarquia apropriada.** 

A execução do programa exibirá na tela o conteúdo apresentado na figura abaixo (exceto a mensagem em vermelho **”Dados do fornecedor?”** , que fizemos questão de colocar para chamar a sua atenção, pois há uma explicação para isso), que é resultado da chamada dos métodos **print** que por sua vez fazem chamada (invocam) os métodos **getDados** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>183</mark>** 



Resultado da execução do programa com exemplo de **polimorfismo** , pois o mesmo método **print** foi executado para instâncias diferentes 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Quanto aos dados exibidos na tela (figura anterior) a mensagem **“Dados do fornecedor”** é a mesma, porém observe que ora exibe os dados do **fornecedor Nacional** ora do **Internacional** . Ainda sobre esse resultado, para o seu entendimento, melhor voltar e ver o resultado exibido após a execução da versão do projeto anterior que utilizamos para mostrar a chamada do método **getDados** de **Nacional** e **Internacional** . No exemplo anterior, embora já pudéssemos ter utilizado o polimorfismo para otimizar a chamada do método, não o fizemos. Para não deixar dúvidas, vamos mostrar o resultado na figura abaixo, para você comparar. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>184</mark>** 



Resultado da execução do programa após a chamada do método **getDados** sem o uso apropriado do conceito de **polimorfismo** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**Deu bug?** 

**Mas qual a explicação para isso?** 

Primeiramente, é importante notar que a classe **MainApp** oferece quatro métodos **print** ( **_overloading_** - sobrecarga de métodos). O que difere um do outro é o tipo de dado do argumento para chamar o método ( **Fornecedor** , **Nacional** , **Internacional** e **Cliente** ). A figura seguinte ilustra a sobrecarga desses métodos. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>185</mark>** 



<mark>Sobrecarga dos métodos</mark> **<mark>print</mark>** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Olhando para o código exibido na figura anterior, é possível observar que o único método que exibe a mensagem **“Dados do fornecedor”** é o primeiro deles. O método **getDados** desse método **print** é a explicação para tudo isso, pois temos aí o **polimorfismo** . O método getDados é chamado de acordo com a instância do objeto que é recebido como parâmetro do método na declaração (Fornecedor f). Isso quer dizer que f pode receber tanto uma instância de **Nacional** quanto de **Internacional** , pois são subtipos de **Fornecedor** . Desta forma, todo método sobrescrito (opcionalmente anotado com **_@override_** ) é executado de acordo com a instância de objeto referenciado pela variável f. 

Sendo desta maneira podemos demonstrar o do **polimorfismo** para **otimizar** o nosso código. Por esse exemplo, é possível notar que os outros dois métodos, que se referem aos subtipos de **Fornecedor** , acabam não sendo chamados, ou seja, podemos eliminá-los do código. Veja a seguir a nova versão da classe **MainApp** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>186</mark>** 



**<mark></> Código na área</mark>** 

**import java.time.LocalDate; public class MainApp  { public static void main(String[] args) { Cliente cliente = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); print(cliente); //Declaração da variável fornecedor do tipo Fornecedor Fornecedor fornecedor = null; //instanciação do objeto Nacional e atribuição ao fornecedor fornecedor = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); print(fornecedor); //instanciação do objeto Internacional e atribuição ao fornecedor fornecedor = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); print(fornecedor); } //imprime os detalhes do supertipo Fornecedor public static void print(Fornecedor f) { System.out.println("Dados do fornecedor"); System.out.println(f.getDados()); System.out.println(); } //Sobrecarga do método print, //imprime os detalhes do cliente public static void print(Cliente c) { System.out.println("Dados do cliente"); System.out.println(c.getDados()); System.out.println(); } }** 

<mark>Acesse o projeto</mark> **<u><mark>prj-vendas-17-polimorf</mark></u> i** **<u><mark>smo-02</mark></u>** <mark>no Github.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>187</mark>** 



Pelo polimorfismo podemos melhorar ainda mais o código. Basta analisar a classe MainApp anterior e observar que o segundo método print que recebe um Cliente como parâmetro faz chamada ao método getDados. Devemos lembrar ainda que o método getDados faz parte do contrato da interface IResumoDados. 

Sendo assim, todas as classes, mesmo aquelas que não fazem parte de uma mesma hierarquia (como é o caso de Fornecedor), mas que implementam IResumoDados, dão condições para executar os métodos sobrescritos por meio do polimorfismo. Assim sendo, é possível uma nova solução do método print, agora declarando como argumento uma variável de referência do tipo IResumoDados. 

Veja a solução no código a seguir que apresenta a classe MainApp com apenas um método print que executa de modo polimórfico o método getDados de diferentes tipos de objetos. 

**<mark></> Código na área</mark>** 

**import java.time.LocalDate; public class MainApp  { public static void main(String[] args) { Cliente cliente = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); print(cliente); //Declaração da variável fornecedor do tipo Fornecedor Fornecedor fornecedor = null; //instanciação do objeto Nacional e atribuição ao fornecedor fornecedor = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); print(fornecedor); //instanciação do objeto Internacional e atribuição ao fornecedor fornecedor = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); print(fornecedor); } //Imprime dados de objetos diferentes //  pelo método getDados por meio do polimorfismo public static void print(IResumoDados objeto) { System.out.println("Dados do?"); System.out.println(objeto.getDados()); System.out.println(); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>188</mark>** 



Acesse o projeto **<u><mark>prj-vendas-18-polimorf</mark></u> i** **<u><mark>smo-03</mark></u>** no Github. 

A execução do programa anterior exibirá na tela o conteúdo mostrado na imagem seguinte, na qual, mantive propositalmente a mensagem **“Dados do?”** . 

Resultado da execução do método **print** e a chamada do método **getDados** de diferentes  objetos por meio do **polimorfismo** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**Deu bug?** 

**Talvez agora você esteja se perguntando: e se fosse desejável manter as mensagens personalizadas ao chamar o método print? Isto é: "Dados do fornecedor Nacional" "Dados do fornecedor Internacional" "Dados do cliente"** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>189</mark>** 



Neste caso, podemos fazer o uso do operador **_instanceof_** para identificar qual é o tipo de instância que a variável objeto fa <mark>z referência em cada mome</mark> nto em que o <mark>Acesse o projeto no Github</mark> método **print** for chamado. No código a seguir, você verá esse tratamento. 

**<mark></> Código na área</mark>** 

**import java.time.LocalDate; public class MainApp  { public static void main(String[] args) { Cliente cliente = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); print(cliente); //Declaração da variável fornecedor do tipo Fornecedor Fornecedor fornecedor = null; //instanciação do objeto Nacional e atribuição ao fornecedor fornecedor = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); print(fornecedor); //instanciação do objeto Internacional e atribuição ao fornecedor fornecedor = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); print(fornecedor); } //Imprime dados de objetos diferentes //  pelo método getDados por meio do polimorfismo public static void print(IResumoDados objeto) { if (objeto instanceof Cliente) { System.out.println("Dados do Cliente"); } else if (objeto instanceof Nacional) { System.out.println("Dados do Fornecedor Nacional"); } else { System.out.println("Dados do Fornecedor Internacional"); } System.out.println(objeto.getDados()); System.out.println(); }** 

**}** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>190</mark>** 



Acesse o projeto **<u><mark>prj-vendas-19-polimorf</mark></u> i** **<u><mark>smo-04</mark></u>** <mark>no Github.</mark> 

Com essa alteração, a execução do programa terá o seguinte efeito na saída. 

###### **<mark></> Código na área</mark>** 

**Dados do Cliente Nome.........: Fulano CPF..........: 123.321.456-99 Fone.........: 48-999887766 Endereço.....: Rua Tal Data Nasc....: 2024-09-08** 

|**Dados do Fornece**|**dor Nacional**|
|---|---|
|**Nome...........:**|**Empresa B**|
|**Email..........:**|**contato@empresab.com**|
|**Fone...........:**|**987654321**|
|**Nome...........:**|**Empresa B**|
|**CNPJ...........:**|**11.222.333/0001-99**|



**Dados do Fornecedor Internacional Nome...........: Empresa C Email..........: contato@empresac.com Fone...........: 987654321 Nome...........: Empresa C NIF............: 12345678-9 País...........: Espanha** 

A operação **_instanceof_** é útil para a descoberta do tipo de objeto que se tem por detrás de uma variável de referência que foi declarada a partir de uma **classe abstrata** ou **interface** . Nesse cenário, há mais dois tipos de operações que são úteis para tratar de objetos cujas rotinas foram pensadas no uso do **polimorfismo** , são elas, **_upcast_** e **_downcast_** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>191</mark>** 



##### **<mark>Operações de upcast e downcast</mark>** 

A operação de **_upcast_** é o processo de converter um objeto de uma **subclasse** para um tipo de sua **superclasse** . Isso é seguro e automático, pois a subclasse herda todos os membros da superclasse naturalmente. 

Por exemplo: 

###### **<mark></> Código na área</mark>** 

**Fornecedor fornecedor = new Nacional();** ou, **Fornecedor fornecedor = new Internacional();** ou ainda, **Fornecedor fornecedor = null; fornecedor = new Nacional(); fornecedor = new Internacional();** 

Nos exemplos anteriores, nota-se que a variável **fornecedor** recebe instâncias de **Nacional** e **Internacional** . Isto é um processo natural, pois qualquer uma das instâncias são subtipos de **Fornecedor** , e essa atribuição é aceitável pela operação de **_upcast_** . 

A operação de **_downcast_** é contrária, é o processo de converter um objeto de uma superclasse para um tipo de subclasse. Isso requer uma conversão explícita e pode lançar exceções se o objeto não for realmente da subclasse. A conversão é realizada pela declaração explícita do tipo de dado do objeto da subclasse envolvido entre parênteses, e a declaração deve ser precedida do nome da variável de referência que se pretende atribuir a outra. Veja os exemplos a seguir: 

###### **<mark></> Código na área</mark>** 

**Fornecedor fornecedor = new Nacional(); Nacional nacional = (Nacional) fornecedor;** ou **Internacional internacional = (Internacional) fornecedor;** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>192</mark>** 



É necessário observar que, no decorrer do programa, a variável do tipo da superclasse ( **Fornecedor** , por exemplo), pode assumir diferentes instâncias de subclasses ( **Nacional** ou **Internacional** ). 

**Nessa condição, a necessidade de fazer um downcasting pode ser um pouco arriscado se os devidos tratamentos não forem feitos, isto é, não podemos simplesmente querer que uma instância de Nacional se transforme em Internacional e vice-versa, precisamos cuidar disso.** 

No **Downcast** , pode se dizer que o programador assume a responsabilidade da operação, pois o acesso a métodos que não sejam da superclasse e que não tenham sido sobrescritos, resultará em exceções que impactam na execução do fluxo normal do programa. O código a seguir mostra algumas situações e como podemos evitar problemas usando a operação **_instanceof_** para garantir a execução do programa. 

###### **<mark></> Código na área</mark>** 

**import java.time.LocalDate; public class MainApp  { public static void main(String[] args) { Cliente cliente = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); print(cliente); //Declaração da variável fornecedor do tipo Fornecedor Fornecedor fornecedor = null; //Operação de upcasting - subclasse para superclasse //Uma instância da subclasse atribuída a variável da superclasse fornecedor = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); //operação natural de upcasting - subclasse para superclasse fornecedor = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9");** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>193</mark>** 



**//Exemplos de downcasting - atribuição da variável da superclasse //sendo atribuída para a variável do tipo da subclasse // Exceção - downcasting de um fornecedor Internacional //           para Nacional Nacional nacional = (Nacional) fornecedor; print(nacional); // Normal - downcasting de um fornecedor Internacional //          para Internacional - é aceitável Internacional internacional = (Internacional) fornecedor; print(internacional); } //Imprime dados de objetos diferentes //  pelo método getDados por meio do polimorfismo public static void print(IResumoDados objeto) { if (objeto instanceof Cliente) { System.out.println("Dados do Cliente"); } else if (objeto instanceof Nacional) { System.out.println("Dados do Fornecedor Nacional"); } else { System.out.println("Dados do Fornecedor Internacional"); } System.out.println(objeto.getDados()); System.out.println(); } }** 

Acesse o projeto **<u><mark>prj-vendas-20-polimorf</mark></u> i** **<u><mark>smo-05</mark></u>** <mark>no Github.</mark> 

Seguindo este fluxo de execução do programa, uma exceção será lançada ao executar a instrução. Isso explica-se pelo fato de que a última instância que a variável **fornecedor** recebeu foi de um objeto **Internacional** . Forçar essa conversão ( **_cast_** ), de **Internacional** para **Nacional** não é aceitável. Por isso a execução do programa exibirá o resultado conforme mostra a figura abaixo. Percebe que a exceção **ClassCastException** foi lançada justamente por não conseguir fazer o casting de **Internacional** para **Nacional** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>194</mark>** 



Exceção **ClassCastException** lançada na tentativa de **_casting_** de **Internacional** para **Nacional** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Esse problema pode ser resolvido por meio do operador **_instanceof_** . Veja a solução no código a seguir: 

**<mark></> Código na área</mark>** 

**import java.time.LocalDate; public class MainApp  { public static void main(String[] args) { Cliente cliente = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); print(cliente); Fornecedor fornecedor = null; fornecedor = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); fornecedor = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); //Operador instanceof para evitar uma exceção com casting if (fornecedor instanceof Nacional) { Nacional nacional = (Nacional) fornecedor; print(nacional); } else { Internacional internacional = (Internacional) fornecedor; print(internacional); }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>195</mark>** 



**} public static void print(IResumoDados objeto) { if (objeto instanceof Cliente) { System.out.println("Dados do Cliente"); } else if (objeto instanceof Nacional) { System.out.println("Dados do Fornecedor Nacional"); } else { System.out.println("Dados do Fornecedor Internacional"); } System.out.println(objeto.getDados()); System.out.println(); } }** 

Acesse o projeto **<u><mark>prj-vendas-21-polimorf</mark></u> i** **<u><mark>smo-06</mark></u>** <mark>no Github.</mark> 

Aplicando o operador **_instanceof_** , vamos evitar que o problema ocorra, no entanto, é bom notar que apenas somente uma das atribuições irá ocorrer, **Nacional** ou **Internacional** . O resultado da execução é apresentado a seguir: 

**<mark></> Código na área</mark>** 

**Dados do Cliente Nome.........: Fulano CPF..........: 123.321.456-99 Fone.........: 48-999887766 Endereço.....: Rua Tal Data Nasc....: 2024-09-08** 

**Dados do Fornecedor Internacional Nome...........: Empresa C Email..........: contato@empresac.com Fone...........: 987654321 Nome...........: Empresa C NIF............: 12345678-9 País...........: Espanha** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>196</mark>** 



Mostramos a operação de **_upcasting_** e **_downcasting_** aplicado à hierarquia de classes, mas vale destacar que se aplica também quando declaramos variáveis do tipo **_interface_** . O programa seguinte mostra essa situação, onde teremos uma variável do tipo **IResumoDados** , que receberá diferentes instâncias ao longo da execução do programa e, por fim, exibirá os dados da última instância. 

###### **<mark></> Código na área</mark>** 

**import java.time.LocalDate; public class MainApp  { public static void main(String[] args) { IResumoDados objeto; //upcasting - objeto Cliente para IResumoDados objeto = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); //upcasting - objeto Nacional para IResumoDados objeto = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); //upcasting - objeto Internacional para IResumoDados objeto = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); //Operador instanceof para evitar uma exceção com casting if (objeto instanceof Cliente) { Cliente cliente = (Cliente) objeto; print(cliente); } if (objeto instanceof Nacional) { Nacional nacional = (Nacional) objeto; print(nacional); } else { Internacional internacional = (Internacional) objeto; print(internacional); } } //Imprime dados de objetos diferentes //  pelo método getDados por meio do polimorfismo public static void print(IResumoDados objeto) { if (objeto instanceof Cliente) { System.out.println("Dados do Cliente"); } else if (objeto instanceof Nacional) { System.out.println("Dados do Fornecedor Nacional"); } else { System.out.println("Dados do Fornecedor Internacional"); }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>197</mark>** 



**System.out.println(objeto.getDados()); System.out.println(); } }** 

Acesse o projeto **<u><mark>prj-vendas-22-polimorf</mark></u> i** **<u><mark>smo-07</mark></u>** <mark>no Github.</mark> 

Até agora, os exemplos em torno dos conceitos envolvidos na herança foram mostrando os códigos e o resultado da execução do programa exibindo os dados das entidades por meio do método **getDados** . 

###### **Mas se quiséssemos fazer um único método para exibir:** 

- **do Cliente - nome e cpf** 

- **do Fornecedor Nacional - nome e cnpj** 

- **do Fornecedor Internacional - nome, nif e país** 

**Como seria?** 

A solução para isso é a criação de um método, chamado **printResumido** , que recebe como argumento uma variável do tipo **IResumoDados** , e a partir dela extraímos do objeto corrente apenas os dados que nos interessam. 

Acesse o **<mark>projeto prj-vendas-23-polimorf</mark> i** **<mark>smo-08</mark>** no Github. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>198</mark>** 



**<mark></> Código na área</mark>** 

**import java.time.LocalDate; public class MainApp  { public static void main(String[] args) { Cliente cliente = new Cliente( 1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); printResumido(cliente); Fornecedor fornecedor = null; fornecedor = new Nacional( 2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); printResumido(fornecedor); fornecedor = new Internacional( 3, "Empresa C", "contato@empresac.com", "987654321", "Espanha", "12345678-9"); printResumido(fornecedor); } //Imprime dados de objetos diferentes //  pelo método getDados por meio do polimorfismo public static void printResumido(IResumoDados objeto) { if (objeto instanceof Cliente) { System.out.println("Dados do Cliente"); Cliente cliente = (Cliente) objeto; System.out.println("Nome.........: " + cliente.getNome()); System.out.println("CPF..........: " + cliente.getCpf()); } else if (objeto instanceof Nacional) { System.out.println("Dados do Fornecedor Nacional"); System.out.println( "Nome.........: " + ((Nacional)objeto).getNome()); System.out.println( "CNPJ.........: " + ((Nacional)objeto).getCnpj()); } else { System.out.println("Dados do Fornecedor Internacional"); System.out.println( "Nome.........: " + ((Internacional)objeto).getNome()); System.out.println( "NIF..........: " + ((Internacional)objeto).getNif()); System.out.println( "País.........: " + ((Internacional)objeto).getPais()); } System.out.println(); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>199</mark>** 



No método **printResumido** é possível observar que os métodos **_getters_** dos objetos são chamados para obter os dados desejados. É importante notar que a operação de **_downcasting_** para obter os dados dos objetos foram realizadas de duas maneiras: 1. Fazendo **_downcasting_** e atribuindo para um variável do tipo desejado e chamando os métodos para obter os atributos pelos métodos de acesso: 

###### **<mark></> Código na área</mark>** 

**Cliente cliente = (Cliente) objeto; System.out.println("Nome.........: " + cliente.getNome()); System.out.println("CPF..........: " + cliente.getCpf());** 

2. Fazendo **_downcasting_** e obtendo os dados pelos métodos de acesso sem fazer uso de uma nova variável: 

###### **<mark></> Código na área</mark>** 

**System.out.println( "Nome.........: " + ((Nacional)objeto).getNome()); System.out.println( "CNPJ.........: " + ((Nacional)objeto).getCnpj());** 

Até aqui, aplicamos o conceito de **polimorfismo** e das operações de **_casting_** e **_instanceof_** somente na implementação da classe **MainApp** . Mas a aplicação desses conceitos vai mais além, eles podem estar em outras classes, como, por exemplo, classes do domínio do problema, métodos para transações com banco de dados, serviços web, entre outros. Estes assuntos são mais avançados e sempre que possível lembraremos do **polimorfismo** e seus benefícios. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>200</mark>** 



**Quando você estiver mais bem preparado, fica a dica para estudar padrões de projetos (** **_design patterns_ ), boas práticas de programação e código limpo. São assuntos mais avançados e não são tratados neste curso.** 

Finalizamos o estudo que trata dos conceitos envolvidos na herança, que são importantes para a organização e estruturação do seu código visando escalabilidade, flexibilidade e legibilidade. O próximo assunto trará o conceito de classes associativas (ou intermediárias). 

## **<mark>10. Classes associativas</mark>** 

Uma classe associativa ou intermediária representa uma associação entre duas ou mais classes na orientação a objetos. Ela é usada quando a relação entre as classes precisa armazenar informações adicionais ou quando a associação é mais complexa do que um simples vínculo direto. É utilizada também para minimizar a complexidade de uma associação de multiplicidade **muitos-para-muitos** entre duas classes, ou seja, é usada para modelar relações muitos-para-muitos (N para M) entre duas classes. Essas classes não só estabelecem a conexão entre os objetos de duas classes, mas também podem armazenar informações adicionais sobre a associação. 

**Use uma classe associativa quando a relação entre duas classes precisa de atributos próprios, ou seja, a relação em si tem propriedades que devem ser modeladas. Ela deve ser usada em situações como sistemas de vendas, em que uma relação "Pedido-Produto" pode precisar de detalhes como quantidade de produtos, preço unitário etc.** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>201</mark>** 



Com a aplicação de classe associativa podemos melhorar a organização e separação de responsabilidades, facilitando a manutenção e o entendimento do sistema. Uma classe intermediária permite adicionar informações à relação sem sobrecarregar as classes envolvidas. 

Neste contexto, pode-se presumir que as classes associativas permitem: 

# **<mark>01</mark>** 

###### **<mark>Modelar Relações Muitos-para-Muitos:</mark>** 

- Em diversos casos, duas classes precisam se relacionar de maneira que uma instância de uma classe possa se relacionar com várias instâncias de outra classe, e vice-versa. 

- Exemplos: estudantes e cursos, autores e livros. 

# **<mark>02</mark>** 

###### **<mark>Armazenar Informações Adicionais:</mark>** 

- Além de apenas conectar duas classes, a classe associativa pode conter atributos próprios que descrevem a natureza da relação. 

- Exemplos: notas de um aluno em um curso, data de adesão de um membro a um projeto. 

A figura a seguir mostra como é representada no diagrama de classes da UML a **classe associativa** . Entre a classe **A** e **B** , há a classe **AB** que representa esse conceito. A relação da classe associativa é representada por uma **linha pontilhada** conectada à linha de associação contínua entre **A** e **B** . 

Representação de Classe Associativa ( **AB** ) no diagrama de classes da UML 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>202</mark>** 



No **Sistema de Vendas** , conforme mostra o diagrama seguinte, adotaremos a c **lasse associativa ItemDeVenda** para fazer o relacionamento entre **Venda** e **Produto** . A seta que aponta a direção de **Venda** para **Produto** indica que é mais importante a **Venda** conhecer os seus **Produtos** , do que o **Produto** conhecer as ocorrências de suas **Vendas** . Uma **composição** formada de **Venda** para **Produto (diamente fechado)** ressalta que no caso de uma **Venda** ser destruída, todos os **itens de Venda** também deverão, e não os **Produtos** , até mesmo porque os **Produtos** existentes ainda poderão ser utilizados no registro de outras **Vendas** . 

<mark>Classe associativa</mark> **<mark>ItemDeVenda</mark>** <mark>entre</mark> **<mark>Venda</mark>** <mark>e</mark> **<mark>Produto</mark>** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>203</mark>** 



Não basta olhar para o diagrama sem entender o porquê de a classe **ItemDeVenda** . De fato, neste contexto, é importante notar que entre **Venda** e **Produto** existe a multiplicidade muitos-para-muitos, isto é, uma ocorrência (objeto) de **Venda** pode ter muitos **Produtos** , e uma ocorrência (objeto) **Produto** pode estar presente em muitas **Vendas** . Para uma compreensão melhor, pense em cupom fiscal de supermercado, cada cupom possui muitos produtos, e os mesmos produtos podem estar em diferentes cupons. Desta forma, assumimos que o **Cupom (Venda)** é formado por **itens do cupom (ItemDeVenda)** , onde cada **Item** se trata de um **Produto** . Eventualmente, e dependendo do projeto, cada **ItemDeVenda** pode ter atributos que fazem parte da relação, neste exemplo, a **quantidade** de produtos vendida do **ItemDeVenda** e o **valor** unitário cobrado pelo **Item** . Esse **valor** , a princípio, deverá ser o mesmo do **Produto** escolhido, porém, por eventuais inconsistências, poderá ter um ajuste sob demanda no **ItemDeVenda** . 

Exemplo de cupom Fiscal - Registro de venda, itens do cupom e fechamento 

<mark>Fonte: Cobre Fácil 92022, on-line).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>204</mark>** 



Quantas vezes você já se deparou com inconsistência de valor de produto no supermercado e você reclamou um desconto? Por isso a importância de o **Item de Cupom** oferecer um atributo **valor** que, a _priori_ , deveria ser o mesmo do objeto **Produto** selecionado, mas pode receber um valor diferente para corrigir os preços apresentados na gôndola. Isto é, um erro de preço na gôndola impactará uma correção da etiqueta presente na gôndola e no registro do item de venda frente ao caixa, mas não necessariamente no cadastro do Produto no sistema, que por algum motivo administrativo do estabelecimento sofreu algum reajuste. Em outras palavras, o Produto sofreu uma atualização de reajuste no sistema, mas o repositor de gôndola não fez a atualização da etiqueta. 

A seguir, veremos como é realizada a implementação de classes associativas na linguagem de programação Java. A classe **Produto** , ora já implementada, não requer modificações neste contexto, ela apenas será utilizada para uma associação com a classe **ItemDeVenda** . O código abaixo é a implementação da classe **ItemDeVenda** . 

- **<mark></> Código na área</mark>** 

**import java.math.BigDecimal; public class ItemDeVenda { private int id; private int quantidade; private BigDecimal valor; //Classe associativa - relação com Produto e Venda private Produto produto; private Venda venda; public ItemDeVenda() { } public ItemDeVenda(int id, int quantidade, BigDecimal valor, Produto produto) { this.id = id; this.quantidade = quantidade; this.valor = valor; this.produto = produto; } public Produto getProduto() { return produto; }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>205</mark>** 



**public void setProduto(Produto produto) { this.produto = produto; } public Venda getVenda() { return venda; } public void setVenda(Venda venda) { this.venda = venda; } //Considerar a implementação dos demais métodos de acesso //... }** 

Acesse o projeto **<u><mark>prj-vendas-24-classe-associativa-01</mark></u>** <mark>no Github.</mark> 

A classe **ItemDeVenda** , além dos atributos **id** , **quantidade** e **valor** , declara ainda uma associação para **Produto** e uma para **Venda** (código que será mostrado a seguir). As associações entre **Produto** e **Venda** fará com que **um ItemDeVenda** esteja associado a um determinado **Produto** para uma determinada **Venda** . 

O próximo código é a implementação da classe **Venda** . Ela terá relação de associação por composição com uma lista de **ItemDeVenda** (atributo **itensDeVenda** ), de modo a satisfazer a condição de que uma **Venda** pode possuir **um ou mais itensDeVenda** . De acordo com o diagrama, a **Venda** é associada também com o **Cliente** . Tal associação, permite conhecer quem é o **Cliente** envolvido no processo de **Venda** . 

Confira o código da classe Venda com a associação entre ItemDeVenda e Cliente. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>206</mark>** 



###### **<mark></> Código na área</mark>** 

**import java.math.BigDecimal; import java.time.LocalDate; import java.util.ArrayList; import java.util.List; public class Venda { private int id; private LocalDate data; private BigDecimal total; private boolean pago; private double taxaDesconto; private static String empresa; private EStatusVenda statusVenda; //Associação por composição de Venda com ItemDeVenda private List<ItemDeVenda> itensDeVenda = new ArrayList<>(); //Associação com o Cliente private Cliente cliente; //Considerar a implementação dos métodos de acesso getters e setters //* leia atentamente as observações 1 e 2 após o código da classe Venda public BigDecimal getTotal() { calcularTotalVenda(); return total; } //* leia atentamente a observação 3 após o código da classe Venda public void add(int idItem, int  quantidade, Produto produto) { //criando o objeto ItemDeVenda - associação por composição ItemDeVenda itemVenda = new ItemDeVenda(idItem, quantidade, produto.getPreco(), produto); itensDeVenda.add(itemVenda); itemVenda.setVenda(this); } /* sobrecarga  do método add que permite receber um valor diferenciado do preco do produto */ public void add(int idItem, int  quantidade, BigDecimal valorAjustado, Produto produto) { //criando o objeto ItemDeVenda - associação por composição ItemDeVenda itemVenda = new ItemDeVenda(idItem, quantidade, valorAjustado, produto); itensDeVenda.add(itemVenda); itemVenda.setVenda(this); }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>207</mark>** 



**public void remove(ItemDeVenda itemVenda) { itensDeVenda.remove(itemVenda); itemVenda.setVenda(null); } //* leia atentamente a observação 4 após o código da classe Venda private void calcularTotalVenda() { total = new BigDecimal(0.0); for (ItemDeVenda item: this.getItensDeVenda()) { total = total.add(item.getValor()); } if (taxaDesconto >= 0) { BigDecimal desconto = new BigDecimal(total.doubleValue() * taxaDesconto / 100.0); total = total.subtract(desconto); } } }** 

<mark>Na classe</mark> **<mark>Venda</mark>** <mark>, é importante entender as</mark> **<mark>observações</mark>** <mark>apontadas:</mark> 

O método **_getTotal()_** tem uma diferença em relação aos outros **_getters_** que somente retornam o valor de um atributo. O atributo **_total_** se trata de um valor calculado, e para evitar inconsistências, o método **_calcularTotalVenda()_** é chamado para atualizar o total da venda toda vez que se quer saber esse total. 

Para evitar inconsistências do valor total da venda também, o método **_setTotal()_** não deve ser usado, logo, para obter o total é necessário chamar método **_calcularTotalVenda()_** , que é chamado pelo método **_getTotal()_** . 

Os métodos sobrecarregados **_add()_** permitem adicionar um novo item de venda (Produto) à lista de itens da **_Venda_** , o que permite a criação de vários **_itensDeVenda_** associados por composição à **_Venda_** . 

O método **_calcularTotalVenda()_** é responsável por processar o cálculo para encontrar e atualizar o valor do atributo **_total_** de uma **_Venda_** . Esse método precisa ser chamado toda vez que se desejar saber o **_valor total da Venda_** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>208</mark>** 



Explicada a implementação das classes que compõem a relação de **classe associativa** , veremos agora o exemplo de uso destas classes para construir objeto **Venda** . A seguir o código da classe **MainApp** , na qual são criados objetos **Produto** associados com **Categoria** e **Fornecedor** , são definidos os estoques desses produtos, criado o **Cliente** e, por fim, é criada uma **Venda** com **ItensDeVenda** , para então ser impresso um cupom que finalizada a execução do programa. 

Com toda essa implementação verás que todos os objetos criados estão devidamente associados, mostrando que os objetos fazem parte de um **ecossistema** (Sistema de Vendas) em que um tem importância em relação a outro para formar o sistema todo. 

Veja a seguir o Código da classe MainApp, onde são instanciados todos os objetos com as devidas associações para gerar um processo de Venda. 

- **<mark></> Código na área</mark>** 

**import java.math.BigDecimal; import java.time.LocalDate; import java.time.LocalTime; import java.time.format.DateTimeFormatter;** 

**public class MainApp  { public static void main(String[] args) { Venda.setEmpresa("Lojas++");** 

**Categoria c1 = new Categoria(1, "Vestuário"); Produto p1 = new Produto(1, "Camisa", "Polo", BigDecimal.valueOf(130.0), c1); p1.getEstoque().setQtdMinima(10); p1.getEstoque().setQtdMaxima(1000); p1.getEstoque().repor(200); Produto p2 = new Produto(2, "Bermuda", "Cargo", BigDecimal.valueOf(350.0), c1); p2.getEstoque().setQtdMinima(5); p2.getEstoque().setQtdMaxima(100); p2.getEstoque().repor(50); Fornecedor fornecedor = new Nacional(2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); fornecedor.add(p1); fornecedor.add(p2);** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>209</mark>** 



**Cliente cliente = new Cliente(1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); //criando uma venda com itens de venda Venda venda = new Venda(); venda.setId(1); venda.setStatusVenda(EStatusVenda.ABERTA); venda.setData(LocalDate.now()); venda.setCliente(cliente); //adicionando itens de venda venda.add(1, 1, p1); venda.add(2, 1, new BigDecimal(300.00), p2); venda.setPago(true); venda.setStatusVenda(EStatusVenda.FINALIZADA); //impressão do cupom print(venda); } public static void print(Venda venda) { StringBuilder sb = new StringBuilder(); String formatText = "%-15s"; String formatValor = "%5.2f"; DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy"); DateTimeFormatter formatterTime = DateTimeFormatter.ofPattern("HH:mm:ss"); sb.append("       ***** CUPOM FISCAL ******        ").append("\n"); sb.append("Empresa........: ") .append(venda.getEmpresa()).append("\n"); sb.append("========================================").append("\n"); sb.append("Número.........: ").append(venda.getId()).append("\n"); sb.append("Data...........: ") .append(venda.getData().format(formatterData)).append("\n"); sb.append("     Horario...: ") .append(LocalTime.now().format(formatterTime)).append("\n"); sb.append("==========[ ITENS DO CUPOM ]============").append("\n"); sb.append("Item\tDescricao\tqtd\tValor").append("\n"); int i = 0; for (ItemDeVenda item: venda.getItensDeVenda()) { sb.append(++i).append("\t") .append(String.format( formatText,(item.getProduto().getNome().length()>15)? item.getProduto().getNome().substring(0, 14): item.getProduto().getNome())).append("\t") .append(item.getQuantidade()).append("\t") .append(String.format(formatValor, item.getValor())) .append("\n"); }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>210</mark>** 



**sb.append("----------------------------------------").append("\n"); sb.append("TOTAL\t\t\t\t") .append(String.format(formatValor, venda.getTotal())).append("\n"); sb.append("========================================").append("\n"); sb.append("Cliente.......: ") .append(venda.getCliente().getCpf()).append(", ") .append(venda.getCliente().getNome()).append("\n\n"); sb.append(" ****** OBRIGADO PELA PREFERÊNCIA ***** ").append("\n"); System.out.println(sb.toString()); } }** 

O código anterior pode ser melhor explorado no projeto disponível no repositório GitHub **<mark>prj-vendas-24-classe-associativa-01</mark>** , onde uma série de comentários foram feitos para entender melhor o que acontece na maioria das linhas do programa. 

Ao executar o programa anterior, você terá o seguinte resultado: 

###### **<mark></> Código na área</mark>** 

******* CUPOM FISCAL ****** Empresa........: Lojas++ ======================================== Número.........: 1 Data...........: 13/09/2024 Horario...: 14:39:26 ==========[ ITENS DO CUPOM ]============ Item Descricao qtd Valor 1 Camisa 1 130,00 2 Bermuda 1 300,00 ---------------------------------------TOTAL 430,00 ======================================== Cliente.......: 123.321.456-99, Fulano ****** OBRIGADO PELA PREFERÊNCIA ******* 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>211</mark>** 





<!-- Start of picture text -->
Peças para montagem de um carro<br><!-- End of picture text -->



Por meio de um objeto **venda** , podemos acessar todos os outros objetos, evidenciando que as relações entre todos os objetos foram estabelecidas na medida em que os objetos foram sendo construídos. Isso dá o entendimento de que o mundo da orientação a objetos é formado por um jogo de pequenas peças se conectam e interagem entre si que, quando devidamente montados, formam o domínio do problema todo. Qualquer falta de relação pode fazer com que a peça perca o sentido e até mesmo tornar o sistema vulnerável a falha. 

<mark>Fonte: Vedaon (2024, on-line).</mark> 

Analisando o código implementado no método **_main_** da classe **MainApp** , você consegue identificar os objetos que foram instanciados (peças) e, a partir deles, desenhar o mapa de objetos com seus atributos/valores e com as devidas relações (associações) entre eles? 

Além de todas as relações existentes entre classes e objetos na orientação a objetos, temos ainda a associação por dependência, assunto que será tratado no próximo tópico. 

## **11. Associação por dependência** 

<mark>Estamos fnalizando os conceitos no entorno da orientação a objetos.</mark> i 

**Mas parece que voltamos ao estudo sobre Associação de Classes!** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>212</mark>** 



Alguns autores realmente explicam associação por dependência logo ao tratar os tipos de associação. Mas preferimos explicar esse tema no contexto do **Sistema de Vendas** por último, pois há uma aplicação bem interessante para você entender melhor o conceito. 

A **dependência** é uma forma de associação em que uma classe utiliza outra para realizar uma tarefa. A relação entre as classes é **temporária e fraca** , ou seja, um objeto **depende** de outro para executar um método ou função, mas a existência de um não depende do outro para existir. 

Você pode aplicar a **associação por dependência** quando uma classe precisa temporariamente dos serviços de outra para executar uma operação, mas essa relação não define uma ligação forte entre as classes. 

**Comumente esse tipo de associação é usada em situações onde uma classe necessita de uma outra classe como parâmetro ou como suporte para realizar uma tarefa, mas essa dependência não precisa ser persistente ou duradoura.** 

A **dependência** promove a modularidade e a flexibilidade no design, permitindo que as classes sejam reutilizadas sem a necessidade de criar laços fortes entre elas. No diagrama de classes da UML, a associação por dependência é identificada pela ligação entre uma classe e outra por meio de uma linha pontilhada com uma ponta de seta aberta indicado quem depende de quem. Na figura seguinte, o método **_fazerAlgo(A a)_** da classe **B** depende da classe **_A_** para executar alguma operação. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>213</mark>** 



Associação de classes por dependência. A classe **B** depende de **A** para executar o método **fazerAlgo** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Para demonstrar a aplicação de **associação por dependência** no projeto do **Sistema de Vendas** , foram definidas duas classes conforme mostra o diagrama de classes na figura abaixo. A classe **CupomFiscal** que declara o método **_gerarCupom_** que recebe como parâmetro (a dependência - um objeto temporário de relacionamento fraco) uma variável do tipo **Venda** . Por outro lado, temos a classe **Relatorio** com dois métodos estáticos, que recebe como parâmetro um objeto do tipo **IResumoDados** , sendo eles, **imprimir** e **imprimirReduzido** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>214</mark>** 



Associação por dependência entre as classes **CupomFiscal** e **Venda** , e as classes **Relatorio** e **IResumoDados** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A implementação da classe **CupomFiscal** é mostrada na sequência. Observe que existe a **associação por dependência** entre **Cupom Fiscal** e **Venda** e, se comparado a outros tipos de associações já estudadas, é muito importante notar que não existe um atributo **Venda** em **CupomFiscal** para declarar a associação entre elas. A relação está declarada no argumento do método **gerarCupom** ( **_Venda venda_** ). Vale destacar que o conteúdo do método **gerarCupom** é praticamente o mesmo implementado no exemplo apresentado na classe **MainApp** do tópico **Classes Associativas** , mais precisamente, o método **print** , que, por sua vez, nessa nova versão da implementação, ficará mais simples, pois fará uso da classe **GerarCupom** para isso. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>215</mark>** 



Confira a seguir o Código da classe CupomFiscal com a associação por dependência com a classe Venda por meio do método gerarCupom. 

###### **<mark></> Código na área</mark>** 

**import java.time.LocalTime; import java.time.format.DateTimeFormatter; public class CupomFiscal { //O método gerarCupom declara a associação por dependência //  com Venda por meio da variável venda do tipo Venda. public String gerarCupom(Venda venda) { StringBuilder sb = new StringBuilder(); String formatText = "%-15s"; String formatValor = "%5.2f"; DateTimeFormatter formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy"); DateTimeFormatter formatterTime = DateTimeFormatter.ofPattern("HH:mm:ss"); sb.append("       ***** CUPOM FISCAL ******        ").append("\n"); sb.append("Empresa........: ") .append(venda.getEmpresa()).append("\n"); sb.append("========================================").append("\n"); sb.append("Número.........: ").append(venda.getId()).append("\n"); sb.append("Data...........: ") .append(venda.getData().format(formatterData)).append("\n"); sb.append("     Horario...: ") .append(LocalTime.now().format(formatterTime)).append("\n"); sb.append("==========[ ITENS DO CUPOM ]============").append("\n"); sb.append("Item\tDescricao\tqtd\tValor").append("\n"); int i = 0; for (ItemDeVenda item: venda.getItensDeVenda()) { sb.append(++i).append("\t").append( String.format(formatText, (item.getProduto().getNome().length()>15) ? item.getProduto().getNome() .substring(0, 14) : item.getProduto().getNome())).append("\t") .append(item.getQuantidade()).append("\t") .append(String.format( formatValor, item.getValor())).append("\n"); } sb.append("----------------------------------------").append("\n"); sb.append("TOTAL\t\t\t\t").append( String.format(formatValor, venda.getTotal())).append("\n"); sb.append("========================================").append("\n"); sb.append("Cliente.......: ") .append(venda.getCliente().getCpf()).append(", ") .append(venda.getCliente().getNome()).append("\n\n"); sb.append(" ****** OBRIGADO PELA PREFERÊNCIA ***** ").append("\n"); return sb.toString(); } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>216</mark>** 



Acesse o projeto **<u><mark>prj-vendas-25-dependencia-01</mark></u>** <mark>no Github.</mark> 

O método **_gerarCupom_** tem a função de gerar o conteúdo do cupom a partir de um objeto **Venda** . O conteúdo é gerado e colocado em uma variável do tipo **StringBuilder** , por fim, o método retorna uma **String** com o cupom elaborado, para ser impresso por um objeto que o chamar. 

Uma das características marcantes da **associação por dependência** é que a classe dependente não declara um atributo para a classe de que ela depende. A dependência estará no argumento de um método que receberá um objeto dependente e executa algum processo sobre ele, por fim, a relação é desfeita, por isso, é temporária e fraca. Por exemplo, **no sistema de vendas** , o método **_gerarCupom_** da classe e **CupomFiscal** declara o argumento **Venda** , mas no escopo da classe não é declarado um atributo desse tipo. O método **_gerarCupom_** faz uso da variável **venda** para gerar o relatório e por fim desfaz a relação. 

Quanto à classe **Relatorio** , ela apresenta a implementação dos métodos **imprimir** e **_imprimirReduzido_** , que declaram a associação por dependência com **IResumoDados** . Veja o código a seguir. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>217</mark>** 



###### **<mark></> Código na área</mark>** 

**public class Relatorio { public static void imprimirReduzido(IResumoDados objeto) { if (objeto instanceof Cliente) { System.out.println("Dados do Cliente"); Cliente cliente = (Cliente) objeto; System.out.println("Nome.........: " + cliente.getNome()); System.out.println("CPF..........: " + cliente.getCpf()); } else if (objeto instanceof Nacional) { System.out.println("Dados do Fornecedor Nacional"); System.out.println("Nome.........: " + ((Nacional)objeto).getNome()); System.out.println("CNPJ.........: " + ((Nacional)objeto).getCnpj()); } else { System.out.println("Dados do Fornecedor Internacional"); System.out.println("Nome.........: " + ((Internacional)objeto).getNome()); System.out.println("NIF..........: " + ((Internacional)objeto).getNif()); System.out.println("País.........: " + ((Internacional)objeto).getPais()); } System.out.println(); } public static void imprimir(IResumoDados objeto) { if (objeto instanceof Cliente) { System.out.println("Dados do Cliente"); } else if (objeto instanceof Nacional) { System.out.println("Dados do Fornecedor Nacional"); } else { System.out.println("Dados do Fornecedor Internacional"); } System.out.println(objeto.getDados()); System.out.println(); } }** 

É bom lembrar que os métodos da classe **Relatorio** trazem o conceito de polimorfismo, podem imprimir dados de qualquer entidade que implemente a interface **IResumoDados** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>218</mark>** 



O código a seguir mostra a classe **MainApp** . Será possível observar o uso das classes **GerarCupom** e **Relatorio** na respectiva implementação dos métodos **_printCupom_** e **_print_** , métodos esses que já foram implementados em projetos anteriores, mas que agora foram sintetizados pela chamada dos métodos implementados nas classes que implementam a associação por dependência. 

**<mark></> Código na área</mark>** 

**import java.math.BigDecimal; import java.time.LocalDate; import java.time.LocalTime; import java.time.format.DateTimeFormatter; public class MainApp  { public static void main(String[] args) { Venda.setEmpresa("Lojas++"); Categoria c1 = new Categoria(1, "Vestuário"); Produto p1 = new Produto(1, "Camisa", "Polo", BigDecimal.valueOf(130.0), c1); p1.getEstoque().setQtdMinima(10); p1.getEstoque().setQtdMaxima(1000); p1.getEstoque().repor(200); Produto p2 = new Produto(2, "Bermuda", "Cargo", BigDecimal.valueOf(350.0), c1); p2.getEstoque().setQtdMinima(5); p2.getEstoque().setQtdMaxima(100); p2.getEstoque().repor(50); Fornecedor fornecedor = new Nacional(2, "Empresa B", "contato@empresab.com", "987654321", "11.222.333/0001-99"); fornecedor.add(p1); fornecedor.add(p2); //solicitando a impressão de dados resumido do fornecedor print(fornecedor, true);//true - para dados resumido Cliente cliente = new Cliente(1, "Fulano", "123.321.456-99", "48-999887766", "Rua Tal", LocalDate.now()); //solicitando a impressão de todos os dados do cliente print(cliente, false);//false - para todos os dados //criando uma venda com itens de venda Venda venda = new Venda(); venda.setId(1); venda.setStatusVenda(EStatusVenda.ABERTA); venda.setData(LocalDate.now()); venda.setCliente(cliente); venda.add(1, 1, p1);** 



**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>219</mark>** 



**venda.add(2, 1, new BigDecimal(300.00), p2); venda.setPago(true); venda.setStatusVenda(EStatusVenda.FINALIZADA); //impressão do cupom printCupom(venda); } public static void printCupom(Venda venda) { CupomFiscal cf = new CupomFiscal(); System.out.println(cf.gerarCupom(venda)); } public static void print(IResumoDados objeto, boolean reduzido) { if (reduzido) { Relatorio.imprimirReduzido(objeto); } else { Relatorio.imprimir(objeto); } } }** 

A execução da classe **MainApp** deverá imprimir o seguinte resultado ao chamar 

respectivamente os métodos _print(fornecedor, true), print(cliente,_ 

_false) e gerarCupom(venda)_ : 

**<mark></> Código na área</mark>** 

**Dados do Fornecedor Nacional Nome.........: Empresa B CNPJ.........: 11.222.333/0001-99** 

**Dados do Cliente Nome.........: Fulano CPF..........: 123.321.456-99 Fone.........: 48-999887766 Endereço.....: Rua Tal Data Nasc....: 2024-09-14** 

******* CUPOM FISCAL ****** Empresa........: Lojas++ ======================================== Número.........: 1** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>220</mark>** 



**Data...........: 14/09/2024 Horario...: 10:22:13 ==========[ ITENS DO CUPOM ]============ Item Descricao qtd Valor 1 Camisa 1 130,00 2 Bermuda 1 300,00 ---------------------------------------TOTAL 430,00 ======================================== Cliente.......: 123.321.456-99, Fulano ****** OBRIGADO PELA PREFERÊNCIA ******* 

Estamos quase finalizando este assunto, mas, antes, vejamos mais um destaque. 

Você deve notar que o conteúdo dos métodos **imprimir** , **imprimirReduzido** e **_gerarCupom_** apresentados nas classes **Relatorio** e **CupomFiscal** é o mesmo de métodos já implementados em exemplos anteriores (quando apresentamos o conceito de **polimorfismo** e **classes associativas** ). O fato de estarmos tirando código que ora foram implementados nas classes **_MainApp_** e sendo delegados para outras classes já nos dá uma visão melhor também da aplicação da orientação a objetos. Isso mostra como podemos dividir o projeto em partes menores, minimizando a complexidade das classes (peças). Isso melhora a qualidade do código, nos oferece mais legibilidade e favorece a manutenção e extensibilidade do projeto assim como o reaproveitamento - qualidades que a orientação a objetos nos oferece. 

Com esse tópico chegamos ao fim do estudo sobre os conceitos da orientação a objetos. Certamente o que foi apresentado até aqui será seu guia e referência para quando tratar de conceitos da POO. Lembre-se de que a POO não é uma linguagem e, por ser certo, toda linguagem que diz ser orientada a objetos deve dar suporte a implementação dos conceitos estudados até aqui. 

Chegar ao fim do estudo dos conceitos da orientação a objetos não quer dizer o fim dos conteúdos da Unidade Curricular. Temos ainda dois tópicos importantes, mas 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>221</mark>** 



seremos breves, para você entender e aplicar em seus projetos de modo a melhorar a qualidade do seu projeto. Um deles diz respeito ao tratamento de exceções, e o outro, da organização do projeto em pacotes. 

## **<mark>12. Exceções</mark>** 

Exceções são eventos inesperados que ocorrem durante a execução de um programa, interrompendo o fluxo normal. Elas surgem quando algo dá errado, como a tentativa de dividir um número por zero, acessar um índice inexistente em um array, ou conectar-se a um recurso que está inacessível. 

Em Java, as exceções são tratadas por meio de blocos **try-catch** , e erros potenciais são antecipados e manipulados. Existem dois tipos principais de exceções: 

**1 2 Verificadas (checked) Não Verificadas (unchecked)** O compilador força o tratamento. Não requerem tratamento obrigatório. 

<mark>Quando falamos de exceções, temos quatro conceitos básicos para estudar e aplicar:</mark> 

Criação das classes de exceções: são classes de Exceções personalizadas que **1** criamos para dar nome (identificação) do tipo da exceção. Na LP Java, essas classes devem estender a classe **Exception** ou **RuntimeException** . 

Declaração de exceções: um método pode declarar exceções que pode **2** lançar, na LP Java usa-se a palavra-chave **throws** para isso. Lançamento de exceções: caso um evento inesperado aconteça ao executar **3** uma parte do código podemos lançar uma exceção. Em Java, utiliza-se a palavra-chave **throw** . 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>222</mark>** 



**4** 

Tratamento de exceções: as exceções são tratadas para garantir o fluxo da execução do programa de modo a contornar as situações inesperadas, muitas vezes com ou sem a intervenção do usuário. Em Java, as exceções são tratadas por meio de blocos de **try-catch-finally** , sendo que as verificadas são obrigatórias de tratar, e as não verificadas são opcionais. 

A seguir, veremos no projeto de **sistema de vendas** exemplos de aplicação de **Exceções** , sendo elas: 

<mark>Tentativa de movimentar o estoque com uma</mark> **<mark>situação</mark>** <mark>diferente de</mark> **<mark>ATIVO</mark>** <mark>;</mark> Tentativa de retirar do estoque uma quantidade de produtos acima da quantidade disponível; 

Tentativa de repor o estoque com uma quantidade de produtos maior que a capacidade do estoque; 

Tentativa de atualizar uma operação de venda cujo **status da venda** seja **CANCELADA** ou **FINALIZADA** . 

Para isso, são propostos duas classes de **exceções** , a classe **VendaException** e **EstoqueException** . Ambas as classes podem ser observadas no diagrama de classes da UML deste projeto na figura abaixo. Você notará que entre **Estoque** e **EstoqueException** e entre **Venda** e **VendaException** há uma relação por dependência. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>223</mark>** 



<mark>Classes de Exceções</mark> **<mark>VendaException</mark>** <mark>e</mark> **<mark>EstoqueException</mark>** 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A classes de **Exceção** em Java são constituídas apenas de métodos construtores que permitem iniciar a exceção denominada, e elas, obrigatoriamente devem estender (herança) a classe **Excepion** ou **RuntimeException** da linguagem. Aqui usaremos apenas **Exception** . A seguir veja a implementação ( **criação** ) destas classes. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>224</mark>** 



###### <mark>Classe VendaException</mark> 

###### **<mark></> Código na área</mark>** 

**public class VendaException extends Exception { //Constroi uma VendaException public VendaException() { } //Constroi uma VendaException com uma mensagem personalizada public VendaException(String msg) { super(msg); } //Constroi uma VendaException com uma mensagem personalizada e a causa public VendaException(String msg, Exception cause) { super(msg, cause); } }** 

<mark>Classe EstoqueException</mark> 

###### **<mark></> Código na área</mark>** 

Classe **EstoqueException public class EstoqueException extends Exception{ //Constroi EstoqueException public EstoqueException() { } //Constroi EstoqueException com uma mensagem personalizada public EstoqueException(String msg) { super(msg); } //Constroi EstoqueException com uma mensagem personalizada e a causa public EstoqueException(String msg, Exception cause) { super(msg, cause); } }** 

Vista a primeira etapa, que é a de criar as classes de exceções, veremos agora como são **declaradas** e **lançadas.** Primeiramente, veremos a aplicação na classe **Estoque** para tratar os métodos de **_repor_** e **_retirar_** que fazem operações de movimentação na quantidade de produtos do estoque. 

Veja ajustes nos métodos repor e retirar da classe Estoque para declarar e lançar 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>225</mark>** 



uma EstoqueException. Considere a implementação das demais instruções já 

implementadas em códigos anteriores. 

###### **<mark></> Código na área</mark>** 

**public class Estoque { private int quantidade; private int qtdMaxima; private int qtdMinima; private ESituacao situacao = ESituacao.BLOQUEADO; //Considere a implementação dos métodos getters e setters... //Os métodos repor e retirar declaram e lançam EstoqueException. public void repor(int qtd) throws EstoqueException { if (situacao != ESituacao.ATIVO) { //Lança a exceção EstoqueException se a situação // for diferente de ATIVO throw new EstoqueException( "O estoque não pode ser movimentado!\nSituação: " + situacao.getDescricao()); } else if (qtd > (this.quantidade + this.qtdMaxima)) { //Lança a exceção EstoqueException se a quantidade de //reposição for maior que a capacidade do estoque throw new EstoqueException( "A quantidade de retirada é maior que a disponível."); } else { this.quantidade += qtd; } } //método retirar - declara EstoqueException com throws public void retirar(int qtd) throws EstoqueException { if (situacao != ESituacao.ATIVO) { //Lança a exceção EstoqueException se a situação //for diferente de ATIVO throw new EstoqueException( "O estoque não pode ser movimentado!\nSituação: " + situacao.getDescricao()); } else if (qtd > this.quantidade) { //Lança a exceção EstoqueException se a //quantidade não for suficiente para retirada throw new EstoqueException( "A quantidade de retirada é maior que a disponível."); } else { this.quantidade -= qtd; } } }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>226</mark>** 



A classe **Venda** terá a seguinte implementação nos métodos **_add_** e **_remove_** para evitar que itens de venda sejam manipulados caso o status da venda seja diferente de **ABERTA** . É importante notar que a adição de produtos: 

**<mark></> Código na área</mark>** 

**import java.math.BigDecimal; import java.time.LocalDate; import java.util.ArrayList; import java.util.List; public class Venda { private int id; private LocalDate data; private BigDecimal total; private boolean pago; private double taxaDesconto; private static String empresa; private EStatusVenda statusVenda; //Associação por composição de Venda com ItemDeVenda private List<ItemDeVenda> itensDeVenda = new ArrayList<>(); //Associação com o Cliente private Cliente cliente; //Considere a implementação de getters e setters, e calcularTotalVenda //. . . //Métodos add declaram as exceções: //  lançada VendaException //  propagada EstoqueException public void add(int idItem, int  quantidade, Produto produto) throws EstoqueException, VendaException { if (statusVenda != EStatusVenda.ABERTA) { //lança a exceção VendaException throw new VendaException( "Não é possível atualizar esta Venda. Status: " + statusVenda.toString()); } ItemDeVenda itemVenda = new ItemDeVenda( idItem, quantidade, produto.getPreco(), produto); itensDeVenda.add(itemVenda); itemVenda.setVenda(this); //Propaga a exceção EstoqueException produto.getEstoque().retirar(quantidade); }** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>227</mark>** 



**public void add(int idItem, int  quantidade, BigDecimal valorAjustado, Produto produto) throws EstoqueException, VendaException { if (statusVenda != EStatusVenda.ABERTA) { //lança a exceção VendaException throw new VendaException( "Não é possível atualizar esta Venda. Status: " + statusVenda.toString()); } ItemDeVenda itemVenda = new ItemDeVenda(idItem, quantidade, valorAjustado, produto); itensDeVenda.add(itemVenda); itemVenda.setVenda(this); //propaga a exceção EstoqueException produto.getEstoque().retirar(quantidade); } //Métodos remove declara a exceção VendaException public void remove(ItemDeVenda itemVenda) throws VendaException  { if (statusVenda != EStatusVenda.ABERTA) { throw new VendaException( "Não é possível atualizar esta Venda. Status: " + statusVenda.toString()); } itensDeVenda.remove(itemVenda); itemVenda.setVenda(null); //faz estorno do estoque e propaga a exceção EstoqueException itemVenda.getProduto().getEstoque().repor(itemVenda.getQuantidade()); } }** 

Vista a **criação de classes** , **declaração** e l **ançamentos de exceções** , é hora de aplicar o **tratamento** e entender a **propagação** de exceções, neste caso, **exceções verificadas** . Isto é, a chamada dos métodos **_retirar_** , **_repor_** , **_add_** ou **_remove_** requer agora as **exceções VendaException** e/ou **EstoqueException** sejam tratadas ou propagadas, para o caso de alguma situação inesperada ocorrer durante o fluxo normal de execução dos processos. A **propagação** de exceção já ocorreu quando implementamos os métodos **_add_** e **_remove_** da classe **Venda** . 

Esse fato aconteceu na chamada dos métodos **_repor_** e **_retirar_** do **Estoque** , pois chamar esses métodos que declaram a exceção **EstoqueException** os tornam **verificados** , o que exige o **tratamento** ou **propagação** . Como são os métodos **_add_** e 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>228</mark>** 



**_remove_** que controlam os itens de produtos da lista, não cabe o tratamento de **_repor_** e **_retirar_** por isso fazemos a propagação, ao invés de usar o tratamento (com **_try catch_** ) redeclaramos a exceção **EstoqueException** nesses métodos com **_throws_** na declaração dos métodos **_add_** e **_remove_** . A seguir, o código que mostra o tratamento das exceções **_EstoqueException_** e **_VendaException_** . O exemplo é demonstrado em um fragmento de código do método **_main_** da classe **_MainApp_** . 

**<mark></> Código na área</mark>** 

**import java.math.BigDecimal; import java.time.LocalDate; import java.time.LocalTime; import java.time.format.DateTimeFormatter; public class MainApp  { public static void main(String[] args) { //Considere a implementação dos demais códigos. . . //A ênfase aqui o tratamento de exceções //tratamento de exceção EstoqueException para repor o estoque try { //p1.getEstoque().repor(200); //Quantidade de reposição acima da máxima - há uma exceção p1.getEstoque().repor(1200); } catch (EstoqueException ex) { //Exibe a mensagem definida no lançamento da exceção System.out.println( "Exceção na reposição: " + ex.getMessage()); } //outros códigos . . . try { p2.getEstoque().repor(50); } catch (EstoqueException ex) { System.out.println("Exceção na reposição: " + ex.getMessage()); } //Outros códigos . . . //Tratamento das exceções VendaException e EstoqueException, //que podem ser lançadas/propagadas em uma operação add. try { System.out.println("Iniciando o registro de venda."); //Outros códigos. . .** 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>229</mark>** 



**//Exceções podem ocorrer na adição de intens //VendaException - se o status for diferente de ABERTA //EstoqueException - se situação for diferente de ATIVO // ou quantidade insuficiente para retirada venda.add(1, 1, p1); //venda.add(2, 1, new BigDecimal(300.00), p2); //tentativa de retirar 55 itens do estoque venda.add(2, 55, new BigDecimal(300.00), p2); venda.setPago(true); venda.setStatusVenda(EStatusVenda.FINALIZADA); printCupom(venda); } catch (EstoqueException ex) { System.out.println("Exceção Estoque: " + ex.getMessage()); } catch (VendaException ex) { System.out.println("Exceção Venda: " + ex.getMessage()); } finally { System.out.println("Finalizando o registro de venda."); } } //Demais métodos da classe . . . }** 

Acesse o projeto **<u><mark>prj-vendas-26-exceptions-01</mark></u>** <mark>no Github.</mark> 

A execução do programa imprime o seguinte resultado na tela: 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>230</mark>** 



###### **<mark></> Código na área</mark>** 

**Exceção na reposição: A quantidade de retirada é maior que a disponível. Dados do Fornecedor Nacional Nome.........: Empresa B CNPJ.........: 11.222.333/0001-99 Dados do Cliente Nome.........: Fulano CPF..........: 123.321.456-99 Fone.........: 48-999887766 Endereço.....: Rua Tal Data Nasc....: 2024-09-15 Iniciando o registro de venda. Exceção Estoque: A quantidade de retirada é maior que a disponível. Finalizando o registro de venda.** 

O tratamento de exceções é essencial para garantir a robustez e a confiabilidade dos programas, permitindo que erros e situações inesperadas sejam identificados e gerenciados de maneira controlada. A criação de exceções personalizadas, a declaração em métodos, o lançamento e o tratamento adequado são práticas que ajudam a manter o código mais legível, modular e preparado para lidar com situações imprevistas. Com exceções bem gerenciadas, é possível evitar falhas críticas e garantir a continuidade da execução do programa de forma segura e eficiente. 

Finalizamos assim o estudo sobre **Exceções** . Abordaremos agora o conceito de **pacotes** ( _packages_ ), que é também o último deste livro. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>231</mark>** 



## **<mark>13. Pacotes</mark>** 

**Pacotes** ou _packages_ são uma forma de organizar classes e interfaces em Java. Eles agrupam classes relacionadas e ajudam a evitar conflitos de nomes, especialmente em projetos maiores. Ao usar pacotes, também é possível controlar o acesso a classes e métodos por meio de modificadores de acesso, promovendo encapsulamento e modularidade. 

Todos os exemplos que implementamos até aqui foram criados em diferentes classes de negócio, cada qual com a sua responsabilidade. No entanto, alguns conceitos extrapolam o domínio do problema em si e começam a se misturar, isto é, muitas classes com propósitos distintos no mesmo lugar. Visando a organizar o projeto, podemos organizar as classes em **pacotes** . 

O conceito de **pacotes** é análogo a pacotes de supermercados. Normalmente, os produtos são colocados em pacotes de acordo com sua categoria: higiene, limpeza, frios, alimentos etc. 

**Além de evitar algum tipo de contaminação durante o transporte, isso facilita também a organização na hora de fazermos a reposição dos itens adquiridos na despensa.** 

<mark>Por que usar pacotes? Observe os motivos a seguir:</mark> 





**Organização Modularidade** Mantém o código Promove a reutilização estruturado e facilita o de código. gerenciamento em projetos grandes. 



**Controle de acesso** Protege classes e métodos para evitar uso inadequado. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>232</mark>** 



No diagrama de classes da UML, as classes podem ser organizadas em pacotes para facilitar a organização, o entendimento e a visualização do projeto. A figura seguinte mostra o diagrama de classes do projeto do sistema de vendas organizado em pacotes. 

Diagrama de classes completo do sistema de vendas organizado nos pacotes **_domain_** (domínio), **_report_** (relatório) e **_exceptions_** (exceções) 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>233</mark>** 



<mark>O projeto do</mark> **<mark>sistema de vendas</mark>** <mark>foi organizado nos seguintes pacotes:</mark> 



<!-- Start of picture text -->
domain<br>Classes que representam o modelo do domínio do programa. Esse modelo<br>1<br>pode ser utilizado como referência para o projeto e a definição das tabelas do<br>banco de dados .<br><!-- End of picture text -->



<!-- Start of picture text -->
report<br>2<br>São as classes para gerar relatórios do programa.<br>exceptions<br>3<br>São as classes de exceções para o domínio do problema.<br>mainapp<br>4<br>Local onde está a classe  MainApp .<br><!-- End of picture text -->

Na implementação do seu projeto, os **pacotes** nada mais são do que **pastas de arquivos** que serão criadas no seu sistema de arquivos físicos (HD - _Hard Disk_ ) e que podem ser visualizadas no seu visualizador de arquivo (por exemplo, Windows Explorer). 

Na LP Java, utiliza-se a declaração **_package_** no início da classe para determinar a qual pacote a classe pertence. Como o pacote serve para organizar as classes e ao mesmo tempo identificar qual organização a produziu, é comum adotar o seguinte padrão para identificar pacotes. 

dominio-da-organizacao-invertido.nome-do-pacote 

Por exemplo, se o projeto está sendo desenvolvido no câmpus Florianópolis do IFSC: **Domínio:** fln.ifsc.edu.br 

**Nome do pacote:** exceptions 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>234</mark>** 



**Identificador do pacote:** 

br.edu.ifsc.fln.exceptions 

Ao organizar o projeto em **pacotes** , para fazer uso deles em seu projeto, será necessário declarar a **importação** do pacote na classe com **_import_** , e em Java isso se faz após a declaração **_package_** . 

**Você já deve ter observado o uso da declaração import em algumas classes que já implementamos. Trata-se de declarar que faremos o uso de classes que foram implementadas em outros pacotes, e esta é a forma de identificá-las. Logo, você perceberá que faremos o uso de import para classes que foram implementadas por nós ou por terceiros.** 

A seguir, você verá alguns fragmentos de códigos de classes para exemplificar a declaração e importação de pacotes do **sistema de vendas** . 

**<mark></> Código na área</mark>** 

Classe do pacote **exceptions** : **package br.edu.ifsc.fln.exceptions; public class VendaException extends Exception { //demais códigos. . .** 

Classe do pacote **domain** com importação do pacote **exceptions** : **package br.edu.ifsc.fln.domain; import br.edu.ifsc.fln.exceptions.EstoqueException; public class Estoque { //demais códigos. . .** 

Classe do pacote **report** com importação de classes do pacote **domain** : 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>235</mark>** 



**package br.edu.ifsc.fln.report; import br.edu.ifsc.fln.domain.Cliente; import br.edu.ifsc.fln.domain.IResumoDados; import br.edu.ifsc.fln.domain.Internacional; import br.edu.ifsc.fln.domain.Nacional; public class Relatorio { //demais códigos. . .** 

Acesse o projeto **<u><mark>prj-vendas-27-pacotes-01</mark></u>** <mark>no Github.</mark> 

Em uma IDE de programação, sempre que desejarmos criar uma classe, temos o recurso para criar um pacote para ela ou direcionar para um pacote já existente. A figura seguinte mostra a última versão do projeto do **sistema de vendas** organizada nos pacotes já mencionados. Para você ter uma ideia, esta figura mostra o projeto que desenvolvemos até aqui organizado nos pacotes supracitados. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>236</mark>** 



Projeto do sistema de vendas organizado em pacotes na IDE Eclipse 

|**Acesse o projeto no Github**|
|---|



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

<mark>Assim f</mark> i <mark>nalizamos os conteúdos deste livro.</mark> 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>237</mark>** 



## **<mark>Finalizando</mark>** 

Ao longo dos tópicos discutidos, exploramos os principais conceitos da Programação Orientada a Objetos (POO), como classes, objetos, herança, polimorfismo, e encapsulamento, além de outros temas essenciais, como exceções e associações entre classes. Cada conceito foi aprofundado em termos de sua definição, aplicação, importância e implementação em Java. Com isso, entendemos como a POO promove a modularidade, reutilização de código, flexibilidade e escalabilidade em sistemas complexos, facilitando o desenvolvimen <mark>to e a manutenção de softw</mark> ares robustos e **<mark>Acesse o projeto no Github</mark>** eficientes. 

Considerando o volume deste livro, que tem um conteúdo bem expressivo, como presente, disponibilizamos dois projetos completos no git que são complementares a todo conteúdo visto durante o curso: 

- Projeto completo do sistema de vendas no git com a interação do usuário no modo console (git).Projeto git: **<mark>prj-vendas-28-completo-01</mark>** 

- Uma aplicação completa do sistema de vendas com JavaFX, MVC (Model, View e Controller), DAO (Data Access Object) com acesso a banco de dados MySQL (git). Projeto git: **<mark>prj-sistema-vendas-javafx-parte7</mark>** 

**Que este livro, um tanto longo eu sei, mas que foi produzido com muita dedicação e carinho, sirva de guia para o seu desenvolvimento profissional quando o assunto for Programação Orientada a Objetos.** 

Finalizo agradecendo sua atenção e desejando sucesso e realizações em sua vida pessoal e profissional. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>238</mark>** 



## **<mark>Referências</mark>** 

BEZERRA, Eduardo. **Princípios de análise e projeto de sistemas com UML** . Rio de Janeiro: Elsevier, 2015. 

CARVALHO, Thiago Leite. **Orientação a Objetos** : aprenda seus conceitos e suas aplicabilidades de forma efetiva. São Paulo: Casa do Código, 2024. 

SEBESTA, Robert. **Conceitos de linguagens de programação** . Porto Alegre: Grupo A, 2018. E-book. ISBN 9788582604694. Disponível em: 

https://app.minhabiblioteca.com.br/#/books/9788582604694/. Acesso em: 29 maio 2024. 

SILVA, Fabricio M.; LEITE, Márcia C. D.; OLIV <mark>EIRA, Diego B.</mark> **<mark>Acesse o projeto no Github Paradigmas d</mark> e programação** . Porto Alegre: Grupo A, 2019. E-book. ISBN 9788533500426. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9788533500426/.</mark></u> Acesso em: 29 maio 2024. 

**<mark>PROGRAMAÇÃO ORIENTADA A OBJETOS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>239</mark>** 





