

## **DESENVOLVIMENTO WEB II** 

**CURSO TÉCNICO EM INFORMÁTICA PARA INTERNET** 





## **<mark>Créditos</mark>** 

**Equipe IFSC - Santa Catarina Professor** 

Herval Daminelli 

**Equipe Designa Design Instrucional** 

**Coordenação de Projeto** 

Cíntia Costa 

Ester Konig 

**Coordenação Design Instrucional** Emily Mercuri 

**Design Instrucional** 

Claudete Cossa 

**Design Gráfico** 

Ayrin Barboza 

**Revisão ortográfica** 

Priscila Verçosa 

**Todas as imagens deste livro são usadas sob Licença Envato Elements.** 

**Este trabalho está licenciado sob CC BY-NC 4.0** 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Ficha catalográf</mark> i** **<mark>ca</mark>** 

**<mark>DESENVOLVIMENTO WEB II</mark>** <mark>- Curso Técnico em Informática para Internet</mark> 



## **<mark>Apresentação</mark>** 

Dando continuidade ao que foi visto na Unidade Curricular Desenvolvimento Web I, aqui você conhecerá conceitos e técnicas relacionados ao desenvolvimento de aplicações para a internet que utilizam uma linguagem de programação executada no lado do servidor. Em um outro momento da UC, retomaremos a linguagem JavaScript para um estudo mais aprofundado. 

Iniciaremos a primeira semana voltando aos conceitos relativos à estrutura cliente-servidor, já introduzidos na UC Desenvolvimento Web I, destacando a importância desse paradigma para a elaboração e execução de uma aplicação web completa. 

Após isso, prosseguimos no aprendizado de uma linguagem de programação própria para a execução de comandos no lado do servidor – a linguagem PHP –, apresentando seus componentes essenciais e a sintaxe da linguagem para manipulação de código que, por exemplo, poderia exigir comandos para repetição de ações ou tomada de decisão. 

Ainda do ponto de vista de aprendizado da linguagem PHP, abordaremos a utilização de variáveis e chamadas a arquivos externos à nossa aplicação web – as includes – elemento essencial da linguagem para aproveitarmos as vantagens relacionadas à reutilização de código. 

E, para finalizar esse contato com a linguagem de programação PHP, apresentaremos as técnicas fundamentais de criação de código para a manipulação de banco de dados em uma aplicação web plenamente funcional. 

Finalmente, encerraremos a Unidade Curricular retomando o contexto da UC anterior, que se ocupará de utilizar elementos mais sofisticados da linguagem JavaScript para a validação de dados do usuário em uma aplicação web. 

Todo esse conjunto de conhecimentos descrito nos parágrafos anteriores é fundamental para que você consiga formar uma visão geral de como funciona e como se constrói uma aplicação web, juntando ambas as partes – o desenvolvimento da interface gráfica da aplicação (coberto na UC Desenvolvimento Web I) e a criação do código, no lado do servidor, que interage com o usuário, processa os dados fornecidos e devolve a este usuário uma resposta à requisição ou solicitação de serviço enviada. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



Dominando esse conjunto de conhecimentos, você estará apto a desenvolver um sistema web completo e funcional, de modo a poder dar os primeiros passos na consolidação de sua carreira profissional, objetivo principal do presente curso. 

E então, agora que você já tem uma visão mais abrangente do instigante conhecimento que o espera nesta fase, vamos começar? 

### **<mark>Objetivos</mark>** 

- Permitir que o aluno compreenda os conceitos fundamentais relacionados ao desenvolvimento de aplicações para a web, por meio da utilização de uma linguagem de script no servidor. 

- Permitir ao aluno compreender os principais conceitos envolvidos na utilização de um framework específico, destinado a auxiliar o desenvolvimento do front-end de uma aplicação web. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



|**Sumário**||
|---|---|
||1<br>. A arquitetura cliente-servidor - revisão<br>**3**|
||2. Introdução à programação no lado do servido<br>r<br>**4**|
||3. Comunicação cliente-servidor<br>**6**|
||4<br>. Fundamentos da linguagem de programação PHP -<br>parte 1<br>**9**|
||5<br>. Fundamentos da linguagem de programação PHP -<br>parte 2<br>**24**|
||6<br>. Fundamentos de banco de dados com PHP<br>**28**|
||7<br>.<br>Revisitando a linguagem JavaScript – Arrays<br>**56**|
||8<br>.<br>Objetos na linguagem JavaScript<br>**61**|
||9. Introdução ao Modelo de Objetos do Documento<br>(DOM) em JavaScript<br>**66**|
||10. Representação de elementos HTML por meio do DOM<br>**67**|
||11. Seleção de elementos HTML por meio do DOM<br>**69**|
||12. Tratamento de atributos na linguagem JavaScript<br>**75**|
||13. Eventos na linguagem JavaScript<br>**81**|
||14. Manipuladores de eventos na linguagem JavaScript<br>**83**|
||15. Relação dos principais manipuladores de<br>eventos disponíveis na linguagem JavaScript<br>**84**|
||16. Tratamento de eventos na linguagem JavaScript<br>**86**|
||17. O operador this do JavaScript<br>**90**|
||18. Manipulando valores numéricos em campos de<br>formulário<br>**92**|
||19.<br>Validando campos de formulário com JavaScript<br>**98**|
||Finalizando<br>Referências<br>**109**<br>**107**|



**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **1. A arquitetura cliente-servidor – revisão** 

Caro aluno, você se recorda de que, na UC Desenvolvimento Web I, dissemos que uma aplicação web completa, de fato, é composta: 

#### **01** 

#### **02** 

Por código que deve ser manipulado na máquina-cliente (com HTML e CSS sendo utilizado pelo usuário da aplicação por meio do navegador). 

Por código que deve ser manipulado em uma máquina especial, chamada de servidor web, responsável por atender às requisições do navegador e devolver uma resposta ao usuário da aplicação. 

Pois bem, o foco desta UC é justamente entender como todos os elementos dessa engrenagem complexa se conectam e quais tecnologias podemos utilizar para criar códigos destinados a receber e processar os dados enviados pela máquina-cliente. 

O esquema a seguir ilustra, de forma mais clara, toda a comunicação que deve ocorrer entre a máquina-cliente (com o usuário manipulando um formulário já criado com HTML/CSS/JavaScript) e a máquina servidora, para que um programa web, por mais simples que seja, possa ser utilizado e executado. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>3</mark>** 





<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Por meio da ilustração anterior, fica claro que, uma vez que os dados de entrada são fornecidos a um componente de uma página web, o navegador deve se encarregar de transportar esses dados para um outro local (geralmente) dessa estrutura – o servidor da aplicação –, para que estes dados possam ser recebidos, tratados e devolvidos na forma de uma nova página web ao usuário da aplicação. 

## **2. Introdução à programação no lado do servidor** 

Observando melhor o paradigma cliente-servidor, surgem algumas questões. Você já teve estas dúvidas? 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>4</mark>** 





- **Quem é o elemento responsável por fazer o transporte de dados entre as duas “pontas” desta estrutura?** 

- **Que tipos de dados serão enviados?** 

- **Que elementos da linguagem HTML podem ser utilizados para transportar estes dados?** 

- **Que tecnologias serão utilizadas na máquina servidora para tratar os dados entregues?** 

Pois bem, antes de seguirmos, vamos responder a cada uma delas. 

Pode parecer óbvio, mas é bom frisar que o elemento de software que está constantemente “viajando” entre o cliente e o servidor do modelo citado anteriormente é o **navegador** . Ele é importantíssimo porque faz o papel de “mensageiro” entre os dois extremos dessa estrutura, permitindo a troca de informações. 

Sob certo aspecto, a importância no navegador para a execução de uma aplicação web é tão ou, até mesmo, mais importante que a presença de um sistema operacional no dispositivo computacional. E quais técnicas o navegador usa para transporte destes dados? Você verá isso em um tópico mais adiante. 

E quais tipos de dados podem ser transferidos? Virtualmente, quase qualquer coisa. Toda informação que possa ser representada de modo textual é passível de ser enviada ao servidor, ou retornar dele para a máquina-cliente. 

Ao criarmos uma página web, podemos usar qualquer tag para transmitir dados ao navegador? Não exatamente: os elementos mais comuns em uma interface de aplicação web que são adequados a essa finalidade são links (lembra da tag <a>?) e controles de formulário. Você verá mais sobre isso no próximo tópico. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>5</mark>** 



E agora, chegamos ao ponto crucial desta seção: que tecnologia deve ser empregada para, no lado do servidor, criarmos um conjunto de comandos que irão se ocupar do tratamento dos dados submetidos? Bem, genericamente falando, há várias para esta finalidade. 



Em nosso curso, e nesta UC, trataremos de uma linguagem de programação muito utilizada, ainda nos dias de hoje, para esse fim: a linguagem **PHP** . 

Nos tópicos e seções posteriores, entraremos mais a fundo nos principais elementos desta linguagem de programação. 



Se você quiser saber mais sobre as principais características dessa linguagem, o significado de seu acrônimo (PHP), quem foi o criador, quando surgiu etc., clique no botão. **Acesse** 

## **3. Comunicação cliente-servidor** 

<mark>Já dissemos que o principal canal de ligação entre a máquina-cliente e a máquina</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>6</mark>** 



servidora, que permite o 

funcionamento de uma aplicação web, é o navegador. 

Sempre que o usuário interage com um link em uma página web ou preenche os campos de um formulário e aciona o **botão submit** , o navegador coleta informações oriundas dessa interação e as envia ao servidor da aplicação. 

###### **Cyberpedia** 

**Botão submit** : em um formulário, submit é uma designação genérica de um botão que, quando acionado pelo usuário, é responsável por coletar todas as informações fornecidas pelo próprio e enviá-las ao servidor, para serem processadas. 

Como o navegador, usando a estrutura 

da internet, encontra corretamente a máquina servidora que deve receber e processar esses dados, é um assunto que foge do alcance de nossa Unidade Curricular. De qualquer forma, mesmo sob o ponto de vista do desenvolvedor, isso ocorre de forma transparente e, portanto, não entraremos em maiores detalhes nesta UC. 

Com relação ao envio de dados ao servidor, devemos especificar, para o navegador (entre outras coisas), existem duas informações fundamentais: 

- O nome e a localização de um determinado arquivo que, no servidor, será responsável por conter os comandos de determinada linguagem de programação. Estes comandos, ao serem executados, irão receber, processar os dados entregues pelo navegador e devolver uma resposta ao usuário, na forma de uma nova página web. 

- O método de envio dos dados a ser usado pelo navegador. 

Essas duas informações devem ser repassadas ao navegador por meio da tag <form>, já vista em estudos anteriores. Mais adiante, veremos, em detalhes, a construção de código que instrui o navegador a transportar, corretamente, as informações fornecidas para o servidor. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>7</mark>** 



Com relação ao método de envio de dados, o navegador pode utilizar vários. Porém, do ponto de vista de uma aplicação web, dois se destacam: 

- o método **GET** ; 

- o método **POST** . 

**Há muito mais similaridades do que diferenças entre estas duas formas de enviar dados, na comunicação cliente-servidor. Porém, a diferença mais importante se refere à segurança das informações sendo transmitidas pelo navegador.** 

No método GET, os dados coletados pelo navegador e enviados ao servidor são transmitidos como texto plano, sem nenhuma ocultação. Esses dados são enviados na própria URL do navegador, ficando completamente visíveis, e podem ser interceptados, a qualquer tempo, por alguém não autorizado, enquanto o navegador trafega pela nuvem em direção à máquina servidora. 

Já no método POST, os dados são criptografados antes de seguirem viagem para a máquina servidora. Caso sejam interceptados em algum ponto dessa viagem por alguém não autorizado, eles estarão protegidos e deverão ser descriptografados antes de poderem ser acessados. 

Daqui por diante, em nossa codificação, salvo dito o contrário, sempre estaremos instruindo o navegador a utilizar o método POST na comunicação cliente-servidor. 



Para saber mais sobre criptografia de dados e sua importância no desenvolvimento web, consulte o site clicando no botão. 

**Acesse** 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>8</mark>** 



## **4. Fundamentos da linguagem de programação PHP – parte 1** 

Como já dissemos em outro momento de nosso estudo, para que uma aplicação web esteja completa, necessitamos criar código na máquina servidora (código back-end). Esse código será responsável por receber e processar dados oriundos da máquina-cliente (código front-end), transmitidos pelo navegador. 



E, para tal, devemos escolher qual a linguagem de programação que será utilizada para essa finalidade. Em nosso estudo, adotamos a linguagem PHP, por ser, ainda, uma linguagem bastante popular no desenvolvimento web e de fácil aprendizado, entre outras características. 

### **Download e instalação de pacotes de desenvolvimento web** 

<mark>Antes de tratarmos especif</mark> i <mark>camente do estudo do PHP, devemos preparar nosso</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>9</mark>** 



sistema computacional para que ele permita a execução de código escrito nesta linguagem, a fim de podermos testar se nossas aplicações web estão funcionando corretamente. 

Há muitos modos de se alcançar este objetivo. No presente estudo, adotaremos a técnica de utilizar um pacote de aplicativos que, uma vez instalados em nosso computador, permitem que a máquina de testes funcione, ao mesmo tempo, como uma máquina-cliente e como uma máquina servidora (pois terá o navegador e o interpretador de comandos da linguagem PHP sendo executados), convertendo-se em uma estação de desenvolvimento web. 

Os pacotes de software aqui mencionados são os seguintes: 



● 

● 

● 

WAMP: W de Windows, A de Apache, M de MySQL e P de PHP; 

LAMP: L de Linux, A de Apache, M de MySQL e P de PHP; 

XAMPP: X significando a incógnita da matemática, que substitui qualquer valor numérico - neste caso, o X, aqui, indica que o pacote pode ser instalado e é compatível com qualquer Sistema Operacional - A, de Apache, M de MySQL, P de PHP, e o último P de Perl, uma outra linguagem de programação que pode ser utilizada em desenvolvimento web. 

Você deverá escolher um deles para instalar em seu computador. A seguir, você terá um breve resumo dos pacotes mencionados acima: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>10</mark>** 



###### **<mark>01 Apache</mark>** 

Software chamado de servidor web, responsável por receber as solicitações do navegador e encaminhá-las para posterior atendimento no servidor. Requisições envolvendo HTML, CSS e JavaScript podem ser manipuladas diretamente pelo próprio Apache, sem a necessidade do auxílio de qualquer outro software. 

###### **<mark>01 PHP</mark>** 

O próprio interpretador de comandos da linguagem, sendo acionado pelo Apache, sempre que, no servidor, alguma requisição entregue pelo navegador exigir a execução de comandos em PHP. 

###### **<mark>03 MySQL</mark>** 

Um software chamado de sistema de gerenciamento de banco de dados. É chamado a atuar sempre que o Apache recebe uma requisição, do navegador, envolvendo a manipulação de banco de dados. Neste caso, em particular, o banco de dados utilizado é o MySQL. 

Portanto, a partir do Sistema Operacional presente em sua máquina de testes, você pode escolher qual pacote será instalado. Se for Windows, servem tanto o Wamp quanto o Xampp. Se for Linux, pode utilizar tanto o Lamp quanto o Xampp. 



<!-- Start of picture text -->
Clique no botão para acessar o manual em vídeo<br>para instalação do Wamp no Windows: Acesse<br>E acesse, também, um material sobre como instalar o<br>pacote Lamp para Linux: Acesse<br>Para baixar o Wamp, clique no botão: Acesse<br><!-- End of picture text -->

### **Pastas de trabalho dos projetos desenvolvidos em PHP** 

<mark>Caro aluno, você se recorda de que, na UC Desenvolvimento Web I, quando era</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>11</mark>** 



necessário salvar nossos arquivos com extensão .html ou .css, para fins de teste da interface gráfica da aplicação, não havia, obrigatoriamente, a necessidade de utilizarmos um local específico de nosso computador para guardá-los? Você poderia salvar suas páginas web, virtualmente, em qualquer lugar do disco rígido de sua máquina, ou mesmo na nuvem, que não haveria nenhum problema no momento de solicitar a renderização da página pelo navegador. 

Mas agora, esse método não funciona mais: ao instalarmos, em nosso computador, um servidor web, ele exige que os arquivos que iremos produzir para desenvolver a aplicação web completa devem, sempre, ser guardados em locais específicos de nosso sistema computacional, quando quisermos testá-lo. Esses locais de armazenamento dependem de qual servidor web instalamos em nossa máquina e de qual sistema operacional estamos utilizando. 

# **<mark>01</mark>** 

###### **<mark>Windows</mark>** 

Em Windows, se você instalou o Wamp, você notará uma pasta chamada Wamp64 em algum lugar do seu sistema de arquivos. Dentro desta pasta, você encontrará uma outra, chamada www, que é o local adequado para salvar todo o seu código daqui por diante. Dentro da pasta **_www_** , você pode criar diretórios e subdiretórios como bem quiser, e salvar seus arquivos dentro deles, mas nada deve ficar fora de www. Chamamos esta pasta especial de raiz de diretórios da aplicação web. 

# **<mark>02</mark>** 

###### **<mark>Linux</mark>** 

Em Linux, para quem for instalar o Lamp, você deverá localizar um diretório chamado var. Dentro dele, procure pela pasta www e, finalmente, dentro desta, localize o diretório html. É dentro de html que você criará e salvará toda a estrutura de pastas e arquivos que irão compor sua aplicação web. Mais uma vez, assim como no sistema operacional Windows, o Apache deixa você criar a estrutura de pastas que quiser dentro do diretório HTML, no qual poderá armazenar todo o conteúdo produzido no corrente estudo. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>12</mark>** 



Chamamos, também, a pasta HTML de raiz de diretórios de nossa aplicação web. 

# **<mark>03</mark>** 

###### **<mark>Instalação</mark>** 

Finalmente, depois de toda a instalação feita, se você já quiser testar alguma aplicação web e verificar se seu código em PHP está funcionando adequadamente,  é só inicializar o Wamp, abrir o navegador, digitar, na url do navegador, a palavra **localhost** seguida por uma barra e, depois desta barra, o nome da pasta padrão que você criou dentro do diretório -www. Depois disto, o navegador exibe, na página web, o nomes de subdiretórios e arquivos como se fossem links. Basta clicar no link do arquivo apropriado para observar o resultado de sua execução. 

Note que, ao iniciar a execução de arquivos com o uso de, digamos, localhost/minha-pasta-mae, o navegador pode exibir diversos tipos de arquivos como links na página web. Neste caso, sempre comece executando os arquivos com extensão **.html.** 

Bem, agora que você já preparou todo o seu ambiente computacional para adequá-lo ao desenvolvimento back-end, que tal começarmos a trabalhar diretamente com a linguagem PHP, criando nosso primeiro código de exemplo? Então, vamos lá! 

### **Inserção de código PHP em uma página web** 

Ao chegarmos neste ponto de nosso estudo, surge uma questão importante: onde e como inserir código da linguagem PHP em nossa aplicação web? 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>13</mark>** 



**A linguagem PHP é extremamente flexível, podendo ser incorporada em qualquer lugar de nosso documento web, bastando, para isso, que indiquemos este fato por meio de dois marcadores fundamentais: o marcador <?php e o marcador ?>.** 

Sempre que, no servidor, o código dentro de um arquivo apresentar esta tag (<?php), o Apache, imediatamente, acionará o interpretador de comandos da linguagem PHP. Este, por sua vez, executará todas as linhas de comando que estarão entre o bloco <?php e ?>. 

A tag <?php marca o início de um bloco de comandos da linguagem; a tag ?> marca o fim da área de execução de comandos do PHP pertencentes àquele bloco. 

Vale destacar que, dentro de um documento web (leia-se página web), podemos ter tantos blocos (com abertura e fechamento do PHP) quanto forem necessários. 



Também é importante ressaltar que, dentro de uma área definida como um bloco de execução de comandos do PHP, não podemos utilizar nenhum elemento de 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>14</mark>** 



qualquer outra linguagem: apenas comandos reconhecidos pela linguagem PHP. Isso equivale a dizer que, nessa área, não podemos utilizar tags html, propriedades CSS ou comandos da linguagem JavaScript, por exemplo. 

A seguir, a título de ilustração, mostramos como criar um documento web contendo algumas linhas de comando do PHP inseridos na própria página, destacando algumas características importantes da linguagem neste processo e das quais tratamos em parágrafos posteriores: 

###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR"> <head> <meta charset="utf-8"> <title> Começando com PHP </title> </head> <body> <h1> Fundamentos da linguagem PHP </h1> <p> Métodos de inserção de comandos da linguagem PHP em um documento web </p> <!--Observe, abaixo, a área de inserção de comandos da linguagem--> <?php //esta é uma area exclusiva para comandos da linguagem PHP. Aqui, nenhuma outra linguagem pode ser utilizada 

echo "<p> Este comando do PHP é responsável por enviar ao navegador esta página web com este parágrafo de texto sendo gerado dinamicamente pelo PHP no servidor. </p>"; 

//esta linha contém um erro, e não é permitida pelo PHP <a href="algum-link.html"> Clique aqui </a> 



**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>15</mark>** 



/*notar que, embora não possamos usar tags HTML diretamente nesta área – veja o comentário acima -, ainda assim, é possível enviarmos ao navegador, dentro da página de resposta, qualquer tag que quisermos, bastando utilizarmos o comando echo.*/ ?> </body> </html 

Como já tratamos anteriormente, para que a linguagem PHP atue em nossa página web, basta utilizarmos as tags especiais <?php e ?>. 

Lembre-se de que essa página estará armazenada no servidor de sua aplicação e, assim que o código desse arquivo for executado, o PHP entrará em ação. 

Também, conforme destacado nos comentários, dentro dessa área do PHP, não podemos ter nada mais, exceto comandos reconhecidos pela linguagem. Isso impossibilitaria o uso, como você pode observar nas linhas de comentário (em verde) do código acima, por exemplo, da tag <a>. Mas, para contornar esta limitação, o PHP tem o comando echo – discutido e utilizado largamente em seções posteriores – que permite a inserção de qualquer tag html a ser enviada à máquina-cliente por meio do navegador. 



Para finalizarmos esta seção, observe um detalhe importantíssimo: a extensão que utilizamos ao salvar este arquivo. Agora, qualquer página web que contiver, mesmo que seja uma única linha de comando do PHP, deve ser salva, obrigatoriamente, com a extensão .php. Se você, por acaso, esquecesse este detalhe e, por exemplo, salvasse o código acima em um arquivo com extensão .html, qualquer comando da linguagem PHP dentro deste arquivo simplesmente não seria executado, acarretando resultados imprevisíveis na execução de nossa aplicação. Note que salvamos o exemplo anterior em um arquivo chamado inserir-php.php. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>16</mark>** 



Uma última nota: qual ferramenta de desenvolvimento iremos utilizar enquanto avançamos na programação em PHP, do lado do servidor? Nosso já conhecido software VSCode é mais do que suficiente para a tarefa, não se preocupe! 

### **Envio de dados ao servidor por meio de campos de formulário** 

Neste ponto da apresentação dos elementos básicos da linguagem PHP, nada mais adequado que mostrarmos, com um exemplo prático, como podemos criar uma aplicação web totalmente funcional, ainda que muito simples. 

Considere a seguinte questão: necessitamos de uma aplicação web, composta de um formulário (arquivo .html), contendo campos para determinarmos qual é o índice de massa corporal de determinada pessoa. O formulário deve conter as seguintes informações: 



<!-- Start of picture text -->
2<br><!-- End of picture text -->

**<mark>3</mark>** 

**<mark>1 2 3</mark>** Campo para digitarmos o Campo para digitarmos a Campo para digitarmos o peso da pessoa (em altura da pessoa (em peso da pessoa (em quilogramas). metros). quilogramas). 

O objetivo final da aplicação é receber os dados fornecidos ao formulário, os quais chegarão até o servidor levados pelo navegador. No servidor, esses dados serão processados pela linguagem PHP e, após o término desse processamento, o PHP irá gerar uma nova página web, mostrando ao usuário da aplicação o nome da pessoa e o resultado do cálculo do seu índice de massa corporal. 

Traduzindo o enunciado acima de forma esquemática, teremos: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>17</mark>** 





<mark>Fonte: Elaborada pelo autor (2024).</mark> 

A renderização da página web, dada pelo formulário descrito, está mostrada a seguir, juntamente com uma rápida formatação usando CSS: 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Confira, a seguir, o código do formulário HTML que estamos utilizando nesse modelo. Aqui, o código está sendo salvo em um arquivo nomeado **<u><mark>indice-massa-corporal.html</mark></u>** <u><mark>:</mark></u> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>18</mark>** 



###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR"> <head> <meta charset="utf-8"> <title> Fundamentos da linguagem PHP </title> <link rel="stylesheet" href="formata-formulario.css"> </head> <body> <h2> Cálculo de índice de massa corporal (IMC) com PHP </h2> <form action="recebe-dados.php" method="post"> <fieldset> <legend> Dados para cálculo do índice de  massa corporal </legend> <label class="alinha"> Nome do usuário: </label> <input type="text" name="usuario" autofocus> <br> <label class="alinha"> Altura (em metros): </label> <input type="number" name="altura" min="0" max="10" step="0.1"> <br> <label class="alinha"> Peso (em quilograma): </label> <input type="number" name="peso" min="0" max="500" step="0.1"> <br> </fieldset> <button> Calcular IMC</button> </form> </body> </html> 

Ao analisarmos o código anterior, observamos alguns detalhes de extrema importância na implementação do formulário: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>19</mark>** 





A utilização de dois atributos importantíssimos dentro da tag <fom>: o atributo **_action_** e o atributo **_method_** . Como dissemos antes, o navegador usa diversas técnicas diferentes para envio de dados do formulário ao servidor. Aqui, estamos explicitamente declarando que o método de envio dos dados deve ser o método post, por meio do atributo method. Poderíamos ter usado get, como alternativa. Também, observe a presença de um outro atributo, action, que indica, no servidor, qual o nome do arquivo que conterá comandos da linguagem PHP para receber e tratar os dados do formulário. Em nosso caso, convencionamos chamar este arquivo de **_recebe-dados.php_** . 



O outro aspecto fundamental da elaboração do código deste formulário diz respeito à presença de um novo atributo, que ainda não havíamos definido, dentro de alguns controles de formulário. Para entender o que ocorre, devemos salientar que nem todo controle de formulário presente no documento web é, de fato, utilizado pelo navegador para enviar estas informações ao servidor. Mas aqueles controles encarregados desta tarefa devem ser, obrigatoriamente, identificados por um atributo html chamado **_<u><mark>name</mark></u>_** <u><mark>.</mark></u> O atributo name identifica unicamente cada campo de formulário cujos dados fornecidos pelo cliente devem ser transportados ao servidor. Neste sentido, cada valor do atributo name é único e não deve aparecer repetido dentro da página web. Aqui, utilizamos o atributo name para o campo onde o usuário digita seu nome, sua altura e seu peso. Quando estes dados chegarem ao servidor, nossa aplicação dentro do arquivo recebe-dados.php saberá identificar corretamente o que representa cada informação dentro do formulário. Também, ao escrevermos o valor do atributo name, é importante utilizarmos apenas letras, dígitos, o hífen e o sublinhado. Evite caracteres especiais e palavras acentuadas. Não use espaço em branco. 

Agora que a interface gráfica dada pelo formulário está finalizada, devemos prosseguir com a especificação do código da linguagem PHP, que será executado no servidor, e que irá compor o arquivo **<u><mark>recebe-dados.php</mark></u>** <u><mark>.</mark></u> 

Acompanhe a seguir: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>20</mark>** 



###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR"> <head> <meta charset="utf-8"> <title> Fundamentos da linguagem PHP </title> <link rel="stylesheet" href="formata-formulario.css"> </head> <body> <h2> Cálculo de índice de massa corporal (IMC) com PHP – resposta do servidor </h2> <!--Abrindo a área de execução de códigos da linguagem PHP--> <?php //recebendo os dados do formulário e guardando em variáveis do PHP $nomeDoUsuario = $_POST["usuario"]; $peso          = $_POST["peso"]; $altura        = $_POST["altura"]; //utilizando os dados guardados nas variáveis para calcular o índice de massa corporal. A fórmula do IMC é dividir o peso pelo quadrado da altura $imc = $peso / ($altura * $altura); //ao enviar esta página de volta para o navegador, devemos fazer o PHP escrever na página web o resultado deste cálculo, por meio do comando echo echo "<p> Caro usuário $nomeDoUsuario, de acordo com os dados fornecidos, seu índice de massa corporal é igual a $imc </p>"; ?> </body> </html> 

Há muitos detalhes importantes presentes neste código, que abordaremos na sequência. 

A primeira coisa que devemos notar é que o arquivo **<u><mark>recebe-dados.php</mark></u>** representa a 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>21</mark>** 



página de resposta, gerada pela execução de comandos da linguagem PHP no servidor. Essa página mostra ao usuário da aplicação o resultado do IMC, de acordo com os dados fornecidos no formulário. 

O segundo aspecto a se observar é que essa página de resposta é criada assim que o usuário fornece os dados solicitados no formulário do arquivo de nome **<u><mark>indice-massa-corporal.htm</mark></u>** e pressiona o botão submit. Isso é possível graças ao valor do atributo action, presente na tag <form> deste arquivo ( _<form action="recebe-dados.php" method="post"_ >). 

Observando a estrutura de comandos da linguagem PHP dentro do arquivo **<u><mark>recebe-dados.php</mark></u>** <u><mark>,</mark></u> encontramos o comando **_$_POST[]_** . As linhas com este comando indicam que o PHP está recebendo dados de cada campo do formulário e guardando estes dados dentro de variáveis (por meio do operador de atribuição =), para manipulá-las posteriormente. É interessante se atentar ao detalhe de que, dentro dos colchetes do comando $_POST[], sempre indicamos, **entre aspas** , o valor do atributo name do respectivo campo de formulário no arquivo **indice-massa-corporal.html** . 

Finalmente, quando você quiser que o PHP gere uma mensagem de resposta, enviando ao navegador os dados de saída da aplicação, basta utilizar o comando echo(), tendo o cuidado de inserir o texto dentro deste comando entre aspas. O comando echo aceita texto regular, nomes de tags HTML e nomes de variáveis. 

A seguir, damos uma prévia do aspecto visual da página de resposta enviada pelo PHP à máquina cliente, mostrando o IMC do usuário: 

<mark>Fonte: Elaborada pelo autor (2024).</mark> 

<mark>No parágrafo anterior, você percebeu que mencionamos o uso de variáveis na</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>22</mark>** 



<mark>linguagem PHP. Então, vamos falar um pouco mais sobre elas a seguir.</mark> 

### **<mark>Criação de variáveis na linguagem PHP</mark>** 

Conforme você já aprendeu na UC Lógica de Programação, as linguagens de programação utilizam estruturas simples de armazenamento de dados temporários para guardar informações que serão, posteriormente, processadas. Referimo-nos a essas estruturas, dentro de determinado código como **variáveis** . Variáveis nada mais são do que endereços de memória, identificados por um nome, para guardar informações enquanto o código do programa é executado. 

Pois bem! Em PHP, variáveis precisam receber um nome, uma identificação, no momento em que são criadas. Por ser uma linguagem **fracamente tipada** , a linguagem PHP não exige, no momento da criação de uma variável, especificações adicionais. Isto quer dizer que, ao contrário de muitas outras linguagens de programação, em PHP não há a necessidade de indicarmos qual o tipo de dado que iremos armazenar em uma variável. 

Apesar dessa relativa simplificação com que a linguagem trata a utilização de variáveis, devemos estar atentos a algumas regras que ditam a forma correta de se nomear uma variável em PHP: 



Devem sempre começar com o símbolo $. 



Após o cifrão, o próximo caractere deve ser uma letra (a-z, A-Z) ou o sublinhado (_). 



O restante dos caracteres pode ser uma combinação, em qualquer ordem, de letras, dígitos ou o sublinhado. 

Mas atenção à seguinte informação quando se trata de utilizar variáveis dentro de um código na linguagem PHP: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>23</mark>** 



###### **Variáveis são sensíveis ao caso. Isso significa que o PHP diferencia letras maiúsculas de minúsculas na escrita do nome de uma variável.** 

Portanto, se, digamos, você criou uma variável com o nome _nomeDoAluno_ e, algumas linhas abaixo, você utilizou essa mesma variável, mas escreveu seu nome _nomeDOaluno_ , isso causará um erro de sintaxe na execução de seu código por meio do interpretador da linguagem PHP. 

## **5. Fundamentos da linguagem de programação PHP – parte 2** 

Agora que você já conhece os elementos básicos da linguagem e, principalmente, o método utilizado pelo PHP para receber dados da máquina-cliente (levados pelo navegador e coletados de um formulário), processar esses dados na máquina servidora e devolver esse resultado como uma nova página web ao usuário da aplicação, é hora de abordarmos outra característica da linguagem voltada, principalmente, a auxiliar na reutilização de código: o uso de arquivos externos à nossa aplicação principal. Acompanhe a seguir. 

### **Arquivos externos ou includes na linguagem PHP** 

O PHP permite que anexemos ao código de nosso script principal qualquer arquivo que contiver dados que possam ser entendidos e interpretados pela linguagem. Basicamente, um arquivo externo ou include em PHP será um arquivo em separado contendo: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>24</mark>** 





<!-- Start of picture text -->
1 2 3<br>Texto puro. Elementos da linguagem  CSS incorporado.<br>HTML.<br>4 5 6<br>Comandos da linguagem  Comandos da linguagem  Ou uma mistura de todos os<br>PHP. JavaScript. tipos de dados<br>mencionados acima.<br>Saiba mais sobre arquivos externos<br>em PHP clicando no botão.<br>Acesse<br><!-- End of picture text -->

O principal comando do PHP relacionado ao uso de includes é o comando _require_once(“nome-do-arquivo-externo.php)_ , que determina que o código dentro do arquivo externo deve ser inserido na linha em que o PHP encontrou a chamada do referido comando. 

Prezado aluno, não esqueça desta informação importante: a principal finalidade da utilização de uma include é poupar escrita e repetição de código, utilizando o conteúdo de um arquivo externo, que já está pronto, sempre que ele for necessário quando iniciamos um novo projeto em PHP. 



Para ilustrar de maneira sucinta a utilização de includes, vamos retomar o exemplo já desenvolvido anteriormente, que calcula o IMC do usuário, e adaptá-lo ao uso de um arquivo externo em PHP. Para simplificar o processo, apresentaremos, a seguir, somente o código do arquivo **<u><mark>recebe-dados.php</mark></u>** (devidamente modificado), e o 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>25</mark>** 

<mark>código da include</mark> **<u><mark>calcula-imc.inc.php</mark></u>** <u><mark>, que será criada:</mark></u> 



###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR"> <head> <meta charset="utf-8"> <title> Includes na linguagem PHP </title> <link rel="stylesheet" href="formata-formulario.css"> </head> <body> <h2> Cálculo de índice de massa corporal (IMC) com includes em PHP – resposta do servidor </h2> <!--Abrindo a área de execução de códigos da linguagem PHP--> <?php //recebendo os dados do formulário e guardando em variáveis do PHP $nomeDoUsuario = $_POST["usuario"]; $peso          = $_POST["peso"]; $altura        = $_POST["altura"]; //neste ponto, diferentemente da primeira versão, ao invés de mandarmos o PHP já calcular, aqui, o valor do IMC, faremos esta tarefa em um arquivo separado – uma include – de nome calcula-imc.inc.php. Note, abaixo, como inserimos este arquivo externo por meio da chamada específica do PHP. O uso da extensão .inc não é necessário. Apenas a extensão .php poderia ser usada no nome do arquivo. Mas inc dá clareza, indicando que este arquivo é uma include require_once("calcula-imc.inc.php"); //abaixo, o comando echo faz uso da variável $imc normalmente, como se esta estivesse presente aqui no arquivo principal, embora ela tenha sido criada dentro da include. Isto não representa nenhum problema para a linguagem PHP, de modo que qualquer variável criada dentro de uma include pode ser facilmente utilizada dentro do arquivo que a inseriu echo "<p> Caro usuário $nomeDoUsuario, de acordo com os dados fornecidos, seu índice de massa corporal é igual a $imc </p>"; ?> </body> </html 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>26</mark>** 



Agora, você acompanha a codificação da include chamada no arquivo anterior. O código a seguir está sendo salvo na include de nome **<u>c</u>** **<u><mark>alcula-imc.inc.php</mark></u>** <u>:</u> 

**<mark></> Código na área</mark>** 

<?php //note que, nesta include, a primeira linha presente (a de cima) é o comando de abertura de execução do PHP $imc = $peso / ($altura * $altura); ?> 

Analisando os códigos, notamos que pouca coisa mudou, de fato, quando comparado à primeira solução. Retiramos, do script principal, a linha de comando que calculava o IMC e colocamos este comando em uma include. No lugar dessa linha, chamamos o arquivo externo com require_once(“calcula-imc.inc.php”). 



**Qual a vantagem deste método em relação ao método apresentado na seção “Envio de dados ao servidor por meio de campos de formulário”?** 

O grande diferencial é que, se agora nós tivermos vários projetos diferentes de aplicações web em PHP, e se todos eles necessitarem, por algum motivo, do cálculo do IMC de determinada pessoa, basta, em cada projeto, fazer a chamada da include, sem a obrigação de repetir a mesma linha de código com o cálculo do IMC, como vimos na solução inicial. Isto é a reutilização de código – com todas as suas vantagens – em ação no PHP. 

Observe, também, que, do ponto de vista do usuário, não há nenhuma modificação em relação ao comportamento da aplicação em ambas as abordagens. Para o cliente da aplicação, essa modificação com a utilização de includes é transparente. Tanto que os arquivos .html e .css são os mesmos que utilizamos no exemplo inicial. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>27</mark>** 





Explicações adicionais sobre os comandos usados nos dois arquivos anteriores você encontra lendo atentamente as linhas de comentário interno ao código. 

Como tarefa adicional, sugerimos que você, em seu computador, copie e execute os arquivos de exemplo mostrados nas duas últimas seções (“Envio de dados ao servidor por meio de campos de formulário” e “Arquivos externos ou includes na linguagem PHP”), a fim de perceber as diferenças fundamentais entre a programação **<mark>Deu bug?</mark>** com includes e sem includes na linguagem PHP. 

## **6. Fundamentos de banco de dados com PHP** 

Nenhuma aplicação web, por mais complexa ou sofisticada que seja, está completa sem a utilização de banco de dados. 

O uso de banco de dados, nesse contexto, permite que nosso código organize, gerencie, acesse e armazene informações de forma muito mais rápida, confiável e eficiente, quando comparado com a possibilidade de não acessar nenhuma base de dados. 

Por todas essas razões é que iniciamos esta nova seção do nosso estudo 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>28</mark>** 



apresentando as formas disponibilizadas pela linguagem PHP para integrarmos nossa aplicação web a uma base de dados. 

### **A linguagem PHP e os Sistemas de Gerenciamento de Banco de Dados (SGBDs)** 

Como não poderia deixar de ser, a linguagem PHP é totalmente compatível com vários SGBDs disponíveis, atualmente, no mercado. Como exemplo, podemos citar os SGDBs MySQL, PostGreSQL, Oracle e assim por diante. 

Para efeito de aprendizado, neste material utilizaremos o SGBD MySQL, pelo fato de ele já estar presente na máquina do aluno, assim que ele instala o pacote Wamp, e não ser necessária mais nenhuma configuração adicional. Também, é uma escolha ideal por ser um sistema que não exige tantos recursos de hardware e de processamento computacional. Não obstante, poderíamos optar por qualquer outro Sistema de Gerenciamento de Banco de Dados com o qual a linguagem é compatível. 



A bem da verdade é que, independentemente do SGBD escolhido, a forma e o processo utilizados pelo PHP para se integrar a um banco de dados é, com pequenas variações, quase sempre o mesmo. A mudança ocorre, em menor escala, em alguns comandos específicos para manipular o SGBD escolhido. 

### **Procedimentos para integração do código em PHP com banco de dados** 

<mark>A conexão do código de nossa aplicação web com o SGBD escolhido se dá quase que</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>29</mark>** 



de forma automática, bastando, dentro de nosso arquivo em PHP, seguir as seguintes etapas: 



<!-- Start of picture text -->
estabelecer a conexão com o<br>servidor de banco de dados.<br>1<br>criar o banco de dados, se ele<br>ainda não existir (esta etapa é<br>2<br>opcional, caso o banco de dados<br>já tenha sido criado no servidor).<br>abrir o banco de dados ativo.<br>3<br>criar as tabelas (esta etapa é<br>opcional, e não precisa ser<br>4<br>executada se as tabelas já<br>tiverem sido criadas no servidor).<br>realizar as operações básicas<br>relativas ao CRUD no banco de<br>5<br>dados (seleção de registros,<br>inserção de registros, alteração<br>de registros e exclusão de<br>registros).<br>finalizar a comunicação<br>PHP-SGBD com o encerramento<br>6<br>da conexão.<br>Uma vez que acabamos de relacionar os passos fundamentais para a utilização de<br>banco de dados em nossa aplicação, é hora de vermos como tudo isso vai funcionar,<br>por meio de um exemplo na prática.<br>Para saber mais sobre os aspectos envolvidos no uso de<br>banco de dados com PHP, clique no botão. Acesse<br>Para consultar ao tutorial completo de MySQL no W3C,<br>clique no botão. Acesse<br><!-- End of picture text -->

Uma vez que acabamos de relacionar os passos fundamentais para a utilização de banco de dados em nossa aplicação, é hora de vermos como tudo isso vai funcionar, por meio de um exemplo na prática. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>30</mark>** 



### **Banco de dados com PHP: um exemplo prático** 

Vamos imaginar uma aplicação web em que necessitamos armazenar e manipular informações sobre determinados veículos (novos e usados) comercializados por uma concessionária de nossa cidade. 

Esta aplicação permitiria ao usuário: 

**1** 

Cadastrar alguns dados sobre estes veículos, para serem armazenados em um banco de dados. 

**2** 

Esta aplicação também possibilitaria a exclusão de determinados veículos com data de fabricação anterior ao ano de 2000. 

**3** 

A soma do valor de venda de todos os veículos cadastrados no banco de dados. 

E, finalmente, a alteração do preço de venda de um veículo **4** qualquer cadastrado em nosso banco de dados. 

Vamos tomar como ponto de partida na criação de nosso protótipo de aplicação web a definição do formulário HTML, contendo as informações descritas anteriormente, cujo código você confere a seguir, no arquivo nomeado **<u><mark>formulario.html</mark></u>** <u><mark>:</mark></u> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>31</mark>** 



###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR"> <head> <meta charset="utf-8"> <title> Fundamentos da integração de PHP com MySql </title> <link rel="stylesheet" href="formata-formulario.css"> </head> <body> <h1> MySQL com PHP – exemplo prático </h1> <form action="recebe-dados.php" method="post"> <fieldset> <legend> Concessionária de automóveis AAA – módulo de cadastro de veículos </legend> <label class="alinha"> Marca do veículo: </label> <input type="text" name="marca" autofocus> <br> <label class="alinha"> Número do chassi: </label> <input type="text" name="chassi"> <br> <label class="alinha"> Preço de venda: </label> <input type="number" name="preco" min="0" step="0.01"> <br> <label class="alinha"> Data de fabricação: </label> <input type="date" name="data-fabricacao"> <br> <button name="cadastrar"> Cadastrar veículo </button> </fieldset> <fieldset> <legend> Concessionária de automóveis AAA – módulo de exclusão de veículos </legend> <button name="excluir"> Excluir veículos com fabricação anterior a 2000 </button> </fieldset> <fieldset> <legend> Concessionária de automóveis AAA – módulo de seleção de veículos </legend> <button name="selecionar"> Somar preço de todos os veículos cadastrados </button> 



**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>32</mark>** 



</fieldset> <fieldset> <legend> Concessionária de automóveis AAA – módulo de alteração de veículos </legend> <button name="alterar"> Alterar preço de venda de determinado veículo </button> </fieldset> </form> </body> </html> 

Não há muito o que comentar sobre o conteúdo deste arquivo: ele contém campos básicos de formulário para cadastro das informações de cada veículo no banco de dados, além de módulos destinados à exclusão, alteração e seleção de registros no MySQL. 



Porém, você deve dedicar especial atenção ao atributo name e seu valor, para cada controle de formulário. Observe, também, que cada botão submit tem um _name_ diferente associado a ele. Esta informação será muito útil, como veremos logo mais. 

Em seguida, conferimos a folha de estilos básica utilizada para modificar o aspecto **<u><mark>formata-formulario.css</mark></u>** <u><mark>:</mark></u> visual dos elementos na página web. Confira no arquivo 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>33</mark>** 



###### **<mark></> Código na área</mark>** 

@import url('https://fonts.googleapis.com/css2?family=Reddit+Sans+Condensed&display =swap'); body { margin: 0; font-family: "Reddit Sans Condensed"; } h1 { margin: 0; text-align: center; border-bottom: 1px solid #000; margin-bottom: 30px; background-color: #16423C; color: white; } fieldset { width: 600px; margin: 20px auto; box-shadow: 5px 5px 5px rgba(22, 66, 60, 0.5); background-color: rgb(233, 239, 236); border-radius: 10px; } button { width: 400px; height: 40px; font-weight: bold; font-size: 16px; margin: auto; margin-top: 20px; display: block; font-family: "Reddit Sans Condensed"; } 



**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>34</mark>** 



p { border: 1px solid #000; width: 60%; padding: 40px; margin: 30px auto; box-shadow: 5px 5px 5px rgba(22, 66, 60, 0.5); background-color: #16423C; border-radius: 10px; color: white; text-align: center; } label.alinha { width: 200px; display: inline-block; text-align: right; margin-bottom: 10px; } input[name="marca"] { width: 300px; } input { font-family: "Reddit Sans Condensed"; } 

Da mesma forma que comentamos anteriormente para o formulário em HTML, aqui também, nesta folha de estilos, não há nenhuma novidade. Todas as propriedades CSS utilizadas para a formatação desse modelo já foram apresentadas, discutidas e estudadas em seções da UC Desenvolvimento Web I. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>35</mark>** 



**É importantíssimo destacar que, para melhor compreensão e entendimento do que estamos mostrando nesta parte de nosso estudo, faz-se necessário que você copie todos os códigos anteriores, salve nos arquivos com os nomes indicados, dentro de alguma pasta criada em  www, no diretório wamp64, e renderize estes arquivos no navegador de sua estação de desenvolvimento.** 

Na figura a seguir, você vê o que está sendo exibido pelo navegador até esse momento: 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>36</mark>** 



Uma vez que toda a interface da aplicação web já está definida, é hora de partirmos para o código back-end, implementando o arquivo _recebe-dados.php_ , que receberá as informações submetidas ao navegador pelo cliente da aplicação. 

### **Desvendando o arquivo recebe-dados.php** 

Esse é o script principal de nossa aplicação web. É esse o arquivo que será executado no servidor, assim que o usuário acionar qualquer botão submit em nosso formulário. Lembre-se da seguinte linha no arquivo **formulario.html** : _<form action="recebe-dados.php" method="post">_ . O atributo action indica, sempre, qual arquivo terá seus comandos executados sempre que um botão de envio de dados é clicado no formulário. 

Depois de termos chamado sua atenção para esses detalhes, é hora de analisarmos, de forma mais específica, o código do script principal, que você confere a seguir no arquivo **<u><mark>recebe-dados.php</mark></u>** 

###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR"> <head> <meta charset="utf-8"> <title> Fundamentos da integração de PHP com MySql </title> <link rel="stylesheet" href="formata-formulario.css"> </head> <body> <h1> MySQL com PHP – processando informações no banco de dados </h1> <?php //antes de qualquer coisa, esta parte do código deve iniciar as operações básicas de comunicação do PHP com o MySQL. Vamos inserir cada uma destas operações em uma include externa require_once "dados-conexao.inc.php"; require_once "conectar.inc.php"; require_once "criar-banco.inc.php"; require_once "abrir-banco.inc.php"; require_once "definir-utf8.inc.php"; require_once "criar-tabela.inc.php"; 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>37</mark>** 



//em seguida, devemos fazer nosso código em PHP testar qual botão do formulário foi pressionado. Para cada botão, inserimos uma include correspondente. Em PHP, o comando isset($_POST['name-do-botao-clicado']) é utilizado para testar se um botão, no formulário, foi pressionado (ou não) if(isset($_POST['cadastrar'])) { //a função retorna para o if o valor lógico true se o botão foi acionado pelo usuário. Retorna false, caso contrário require_once "cadastrar-veiculos.inc.php"; } if(isset($_POST["excluir"])) { require_once "excluir-veiculos.inc.php"; } if(isset($_POST["selecionar"])) { require_once "calcular-soma.inc.php"; } if(isset($_POST['alterar'])) { require_once "alterar-preco-venda.inc.php"; } //note, no código acima, que o PHP somente executará apenas um único if(), justamente aquele associado ao botão submit pressionado, e chamará somente uma include para realizar a operação específica no banco de dados. Porém, nossa codificação deve implementar comandos em PHP para executar o código associado a TODOS os botões existentes no formulário. Finalmente, antes de o programa terminar, encerramos a conexão com o banco de dados require_once "desconectar.inc.php"; ?> </body> </html 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>38</mark>** 



<mark>Começamos destacando os seguintes aspectos em relação a esse arquivo:</mark> 

# **<mark>01</mark>** 

Logo no início, solicitamos ao PHP a inserção de vários arquivos externos, as includes, cujo estudo já realizamos anteriormente. Estas includes conterão comandos, na linguagem PHP, para estabelecimento da conexão com o SGBD MySQL, além da estruturação do banco e da criação de tabelas. Estudaremos, em detalhes, mais adiante, os comandos dentro de cada include. 

# **<mark>02</mark>** 

Continuando, e conforme mencionam os comentários dentro do próprio arquivo, necessitamos descobrir qual botão do formulário foi acionado, para executarmos a operação adequada. O PHP faz isso por meio do comando _isset($_POST[‘name-do-botão-testado’])_ . Se o botão foi clicado, o retorno deste comando é o valor lógico verdadeiro, e o fluxo de execução do programa entra dentro do bloco if(), chamando a include que irá realizar a operação relacionada. Se o botão não foi clicado, o PHP continua testando o próximo botão. Interessante notar que o $_POST usa, dentro dos colchetes, o name do botão correspondente no formulário html. 

**<mark>03</mark>** 

Fazemos estes testes com todos os botões presentes no formulário. Finalmente, quando todas as operações estão especificadas e codificadas, é hora de finalizar a aplicação, chamando a include que desconecta o PHP do servidor de banco de dados. 

Convém destacar que poderíamos ter optado por criar todos os comandos do PHP para acessar a base de dados, dentro do próprio script principal recebe-dados.php, tornando-o um bloco único de código, monolítico. Porém, essa solução não seria a mais eficiente, já que esse procedimento tende a ser repetido para qualquer aplicação em PHP com acesso a banco de dados. E, como já estudamos antes, ao 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>37</mark>** 



utilizarmos o recurso da include, economizamos linhas de programação adicionais, evitamos repetição de código e exploramos, ao máximo, a possibilidade de utilizar esses mesmos comandos, dentro de cada include, sempre que precisarmos estabelecer uma conexão de nossa aplicação com uma base de dados. 

Agora, é oportuno analisarmos com mais detalhes o que estamos solicitando ao PHP executar dentro de cada uma dessas includes. 

### **Análise de includes: a include dados-conexao.inc.php** 

Essa include tem a finalidade de inicializar algumas variáveis que serão importantes para estabelecer a conexão de nossa aplicação com o banco de dados, e serão utilizadas por outras includes. São variáveis que armazenam o nome do nosso servidor local (localhost) e o nome do usuário que pode acessar o banco de dados. 

Para efeito de teste, utilizamos o usuário root. Na prática, devido a restrições de segurança, muito provavelmente, sua organização utilizará outro nome de usuário, com permissões de acesso ao banco mais restritas. E a senha do usuário root que, na instalação padrão do Wamp, é a string vazia “”. Também, criamos variáveis para guardar o nome do banco de dados e o nome das tabelas que estamos criando. 

Confira o código da include **<u><mark>dados-conexao.inc.php</mark></u>** a seguir: 

###### **<mark></> Código na área</mark>** 



<!-- Start of picture text -->
<?php<br> $servidor = "localhost"; //ou 127.0.0.1<br> $usuario  = "root";<br> $senha    = "";<br> $nomeDoBanco  = "CTII_DW2";<br> $nomeDaTabela = "carros";<br><!-- End of picture text -->

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>38</mark>** 



### **<mark>Análise da include conectar.inc.php</mark>** 

Os comandos dentro desse arquivo externo é que, de fato, fazem a ligação lógica entre nossa aplicação em PHP e o servidor de banco de dados. Veja o código da include **<u><mark>conectar.inc.php</mark></u>** a seguir: 

###### **<mark></> Código na área</mark>** 

<?php $conexao = new mysqli($servidor, $usuario, $senha) or exit($conexao->error); 

De fato, essa include apresenta um único comando. Usamos o operador new, elemento da linguagem relacionado à manipulação de objetos e, em seguida, a função mysqli, que deve receber, como parâmetros, as variáveis criadas na include anterior. No final do comando, o PHP retorna o resultado dessa execução para a variável **_$conexao_** , que será de extrema importância para o restante de toda a nossa aplicação, e aparecerá, com frequência, em outras includes. 

### **<mark>Análise da include criar-banco.inc.php</mark>** 

Na sequência, analisamos o código dado pela próxima include, a de nome **criar-banco.inc.php** . 

###### **<mark></> Código na área</mark>** 

<?php $sql = "CREATE DATABASE IF NOT EXISTS $nomeDoBanco"; $conexao->query($sql) or exit($conexao->error); 

<mark>Há duas únicas linhas de comando aqui, que fazem o seguinte:</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>39</mark>** 



A primeira constrói uma string, que nada mais é do que a consulta na linguagem SQL para criação de um banco de dados. Colocamos esta string dentro da variável **$sql** . Observe, com atenção, que a string de uma consulta SQL sempre deve estar **<u><mark>ENTRE ASPAS</mark></u>** <u><mark>.</mark></u> Até este ponto do nosso código, ainda não temos, no computador, nenhum banco de dados criado pela nossa aplicação. Note que estamos usando, dentro desta consulta, a variável _$nomeDoBanco_ , definida na include dos dados da conexão. Ao chegar neste ponto, o PHP substitui o nome desta variável pelo seu valor, sendo que, na prática, a string armazenada dentro de $sql é, na realidade, "CREATE DATABASE IF NOT EXISTS CTII_DW2". 

A segunda linha, importantíssima, é o comando que, de fato, constrói a base de dados para nossa aplicação. Ela utiliza a variável _$conexao_ , criada na include anterior. Rigorosamente falando, a variável $conexao, aqui, é um objeto, criado automaticamente pelo PHP. E por ser um objeto, acabamos utilizando seu método _query()_ , que recebe a string da consulta anterior em seus parênteses (a variável chamada de _$sql_ ) e cria o banco de dados. 

Se houver algum erro e a conexão não puder ser estabelecida, o restante desta segunda linha de comando instrui o PHP a mostrar uma mensagem de erro no navegador e encerrar a aplicação, com o comando _exit($conexao->error)_ . 

No paradigma da programação orientação a objetos, a sintaxe utilizada pela linguagem PHP para separar o nome do objeto de um método ou uma propriedade é o operador ->. Isto é o que você vê na linha de comando: $conexao->query($sql) or exit($conexao->error); 

Uma vez que o banco já está fisicamente criado em nossa aplicação, é hora de abri-lo, para que ele aceite as operações que serão executadas mais adiante. 

### **<mark>Análise da include criar-banco.inc.php</mark>** 

<mark>Observe o conteúdo da include</mark> **<u><mark>abrir-banco.inc.php</mark></u>** <u><mark>, visto na listagem a seguir:</mark></u> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>40</mark>** 



###### **<mark></> Código na área</mark>** 

<?php $conexao->select_db($nomeDoBanco); 

Aqui, vemos, novamente, uma única linha de comando. O PHP utiliza, outra vez, o objeto _$conexao_ e, por meio de seu método _select_db()_ , recebe o nome do banco de dados (CTII_DW2), que já foi criado, para abri-lo, a fim de podermos executar as demais operações. 

### **<mark>Análise da include def</mark> i** **<mark>nir-utf8.inc.php</mark>** 

O objetivo dessa include é fazer com que caracteres especiais enviados pelo navegador (como ç, ê, à etc.) sejam codificados corretamente, tanto pelo banco de dados, quanto pelos comandos do PHP. Se isso não for previsto, em casos especiais, o navegador pode apresentar alguns símbolos incorretamente, quando retornar do servidor com a página de resposta. É uma include secundária, mas que agrega qualidade à nossa aplicação web. 

Confira como o PHP instrui o MySQL a trabalhar com o mesmo conjunto de caracteres utilizado por toda a aplicação web na include **<u><mark>def</mark></u> i** **<u><mark>nir-utf8.inc.php</mark></u>** <u><mark>:</mark></u> 

**<mark></> Código na área</mark>** 

<?php $conexao->set_charset("utf8"); 

Essa linha de comando nunca muda para essa include. Nela, o PHP usa o método _set_charset()_ do objeto _$conexao_ para dizer ao MySQL qual tabela de símbolos (utf8) usar para codificar corretamente caracteres especiais. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>41</mark>** 



Feito tudo isso, o próximo passo é, provavelmente, o mais importante na estrutura do script principal. Aqui, é onde o PHP diz ao MySQL como criar corretamente as tabelas que irão armazenar os dados na base de dados. 

### **Análise da include criar-tabela.inc.php** 

Essa include tem um papel fundamental no funcionamento de nossa aplicação, pois é ela que dita ao MySQL como as tabelas deverão ser criadas. Fazemos isso de forma automática, por meio de uma consulta SQL que você já viu em Banco de Dados: a consulta CREATE TABLE. Mas, antes de analisarmos essa include com mais detalhes, vamos ao seu código. Veja a seguir a **include criar-tabela.inc.php** 

**<mark></> Código na área</mark>** <?php $sql = "CREATE TABLE IF NOT EXISTS $nomeDaTabela ( chassi VARCHAR(300) PRIMARY KEY, marca VARCHAR(300), preco_venda DECIMAL(9,2), ano_fabricacao DATE) ENGINE=innoDB"; $conexao->query($sql) or exit($conexao->error); 

Há alguns aspectos interessantes a serem analisados neste código. Então, vamos a eles: 

**1.** A primeira linha nada mais é do que uma consulta regular, na linguagem SQL, para criação de uma tabela. A diferença, aqui, é que esta consulta está sendo armazenada em uma variável string, para ser utilizada posteriormente. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>42</mark>** 



**2.** 



Lembre-se de que a variável $nomeDaTabela, aqui, será substituída pelo seu valor (carros), definido na include **dados-conexao.inc.php** . 

###### **3.** 



Note que essa tabela está sendo criada para guardar todos os dados que estão vindo do módulo de cadastro de veículos do formulário. Portanto, os nomes das colunas e o tipo de dado de cada coluna, nesta tabela, devem estar adequados às informações que serão armazenadas no banco de dados. 

###### **4.** 



Aqui, nesta modelagem, o chassi funciona como chave primária da tabela “carros”. 

**5..** 



Chassi e marca do automóvel são do tipo texto; preço de venda é numérico e ano de fabricação é uma coluna do tipo data. Todos estes aspectos relacionados à representação e modelagem de dados pertencem aos tópicos da UC Banco de Dados, razão pela qual não nos aprofundaremos em seus detalhes. 

**6.** 



A consulta SQL define que a coluna preco_venda é numérica, armazenando até um total de 9 dígitos, sendo que, destes nove dígitos, dois são reservados para a parte decimal, as casas dos centavos no preço do veículo. Sendo assim, podemos cadastrar um veículo cujo preço de venda, seja no máximo, o valor 9.999.999,99. 

###### **7.** 



Mais uma vez, a última linha de comando faz o PHP enviar ao MySQL a consulta da linha anterior. Esta consulta é executada diretamente pelo MySQL na base de dados. Em caso de erro, uma mensagem é mostrada pelo navegador e a aplicação é encerrada. 

<mark>Vamos, agora, analisar o código dentro da include que encerra nossa aplicação.</mark> 

### **Análise da include desconectar.inc.php** 

<mark>Essa include é sempre chamada ao f</mark> i <mark>nal do script principal, depois que todas as</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>43</mark>** 



operações sobre o banco de dados já foram realizadas. Ela é bastante simples e direta e usa o método _close()_ do objeto _$conexao_ para encerrar a ligação de nosso código com a base de dados. 

Observe a include **desconectar.inc.php** 



<!-- Start of picture text -->
</> Código na área<br><?php<br> $conexao->close();<br><!-- End of picture text -->

Os módulos representados pelas includes anteriores apenas estabeleceram a ligação do PHP com o banco de dados e estruturam a representação desses mesmos dados, por exemplo, criando as tabelas. 

Porém, o fato é que ainda não executamos nenhuma operação relacionada ao CRUD que pretendemos implementar nesse protótipo, a saber: cadastro, exclusão, seleção e alteração dos dados dos veículos presentes na base de dados. 

Faremos isso analisando, em detalhes, o conteúdo das includes relacionadas a seguir: 



<!-- Start of picture text -->
1 2<br>cadastrar-veiculos.inc.php. excluir-veiculos.inc.php.<br>3 4<br>calcular-soma.inc.php. alterar-preco-venda.inc.php;<br><!-- End of picture text -->

### **Análise da include cadastrar-veiculos.inc.php** 

<mark>Como já dissemos anteriormente, e conforme você já conferiu no código do script</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>44</mark>** 



principal _recebe-dados.php_ , o PHP somente executa os comandos dentro dessa include ao detectar que o botão submit, de name=”cadastrar”, no formulário, foi acionado. 

Vamos exibir as linhas de comando dessa include e, em seguida, passamos ao seu entendimento. Confira a include **cadastrar-veiculos.inc.php** 

###### **<mark></> Código na área</mark>** 

<?php //operação de cadastro de veículos na base dados – vamos receber os dados do formulário e guardá-los em algumas variáveis escalares $marca          = $_POST['marca']; $chassi         = $_POST["chassi"]; $precoVenda     = $_POST['preco']; $dataFabricacao = $_POST["data-fabricacao"]; //em seguida, mandamos o php retirar espaços em branco inúteis antes do primeiro e o do último caracterer digitado em cada campo, com o comando trim() $marca     = trim($marca); $chassi    = trim($chassi); $precoVenda = trim($precoVenda); $dataFabricacao = trim($dataFabricacao); //abaixo, usamos o comando do PHP escape_string() para evitarmos o ataque conhecido como injeção de SQL $marca       = $conexao->escape_string($marca); $chassi      = $conexao->escape_string($chassi); $precoVenda  = $conexao->escape_string($precoVenda); $dataFabricacao = $conexao->escape_string($dataFabricacao); //agora, criamos a string da consulta SQL que cadastra os dados na tabela "carros" $sql = "INSERT $nomeDaTabela VALUES( '$chassi', '$marca', $precoVenda, '$dataFabricacao')"; //aqui, o PHP envia a string da consulta  (que está dentro da variável $sql) para ser executada pelo banco de dados $conexao->query($sql) or exit($conexao->error); 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>45</mark>** 



//o PHP retorna uma nova página ao cliente da aplicação, indicando que o cadastro do veículo foi feito com sucesso no banco de dados echo "<p> Dados do veículo cadastrados com sucesso! </p>"; 

<mark>Trechos a destacar nesse código:</mark> 

# **<mark>01</mark>** 

Inicialmente, esta include recebe os dados do formulário e os armazena em 4 variáveis regulares, ou variáveis escalares. 

# **<mark>02</mark>** 

Após isso, o PHP usa o comando _trim($nomeDeVariavel)_ para eliminar espaços em branco desnecessários antes do primeiro caracter válido (um que não seja branco) e após o último caractere, dentro da variável. A sintaxe deste comando exige que passemos, como parâmetro da função, dentro do parêntese, o nome da variável sendo sanitizada. 

# **<mark>03</mark>** 

Na sequência, utilizamos um comando do PHP, muito importante, para varrer o conteúdo dentro de cada variável (que foi digitado pelo usuário no formulário) e eliminar qualquer possibilidade de a variável conter caracteres que podem disparar um tipo de ataque ao servidor, conhecido como **Injeção de SQL** . O comando usado é o _escape_string($variavelSendoSanitizada)_ , que, de fato, é um método do objeto $conexao. Recorde-se que este objeto foi criado na include _conectar.inc.php_ , e será usado até o final da aplicação. A sintaxe do método é passar a variável que se quer validar  como parâmetro. Em seguida, o valor sanitizado é devolvido pelo método e colocado na mesma variável original. 

**<mark>04</mark>** 

Seguindo, temos, agora, a criação da variável string que representa uma consulta do tipo INSERT no banco de dados. Aqui, devemos ter especial atenção ao fato de que estamos usando variáveis do PHP no lugar dos valores de cada coluna, que seriam digitados manualmente, se estivéssemos somente 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>46</mark>** 



trabalhando com banco de dados puro, sem uma linguagem de programação. Note que, na declaração, a ordem com que você insere as variáveis do PHP é muito importante: devem estar na mesma ordem da criação das colunas da tabela “carros” no banco de dados (confira o que você fez no código da include criar-tabela.inc.php). Outro fator relevante é que os nomes de variáveis do PHP que irão enviar dados do tipo texto (varchar) ou do tipo data para as respectivas colunas da tabela devem estar entre **<u><mark>apóstrofos (‘)</mark></u>** <u><mark>.</mark></u> Somente variáveis que enviam campos numéricos ao banco de dados é que não necessitam de apóstrofo - neste caso, a variável $precoVenda. 

**<mark>05</mark>** 

A penúltima linha desta include é o comando que, de fato, instrui o MySQL a executar a consulta montada anteriormente, na forma de $conexao->query($sql). Se houver algum erro nesta operação, o PHP exibe uma mensagem apropriada e encerra a aplicação. Isto é feito com o comando exit($conexao->error). 

**<mark>06</mark>** Finalmente, se tudo funcionou corretamente, o comando echo do PHP mostra, ao cliente da aplicação, a mensagem de que o cadastro do veículo foi bem-sucedido. 

<mark>Se você se perguntou o que signif</mark> i <mark>ca injeção de SQL, leia o trecho a seguir:</mark> 

**Injeção de SQL é um tipo de ataque em que alguém não autorizado tenta acessar dados protegidos no servidor da aplicação web. O atacante usa os campos do próprio formulário da aplicação para fornecer determinados caracteres especiais que, se não tratados adequadamente pelo PHP, podem ser recebidos pelo MySQL e permitir o acesso ao conteúdo restrito no servidor.** 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>47</mark>** 



Passamos, agora, para o estudo da próxima include em nosso exemplo prático de aplicação web com banco de dados e PHP. 

### **Análise da include excluir-veiculos.inc.php** 

Seguindo a ordem de execução de comandos do arquivo recebe-dados.php, vemos que o próximo botão submit testado é aquele que solicitará ao PHP a exclusão, no banco de dados, de todos os veículos com ano de fabricação anterior a 2000. Isso é feito por meio da chamada da include _excluir-veiculos.inc.php_ . 

Apresentaremos o código e, na sequência, abordaremos seus aspectos mais relevantes: 

###### **<mark></> Código na área</mark>** 

<?php //esta include já inicia construindo a consulta SQL para excluir, do banco de dados, todos os veículos com data de fabricação anterior ao ano 2000. $sql = "DELETE FROM $nomeDaTabela WHERE YEAR(ano_fabricacao) < 2000"; 

//executamos a consulta $conexao->query($sql) or die($conexao->error); //testamos, via PHP, se algum registro foi excluído, e mostramos uma mensagem adequado ao cliente da aplicação if($conexao->affected_rows == 0) { echo "<p> Nenhum veículo fabricado antes de 2000 encontrado no banco de dados. </p>"; } else { echo "<p> Foram escluídos $conexao->affected_rows veículos com data de fabricação anterior ao ano 2000. </p>"; } 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>48</mark>** 



<mark>Detalhes importantes nessa include:</mark> 

Iniciamos criando a string que representa, no banco de dados, a exclusão de todos os veículos cadastrados com ano de fabricação anterior a 2000. Isto é visto na linha $sql = "DELETE FROM $nomeDaTabela WHERE **YEAR** (ano_fabricacao) < 2000". 

O aspecto relevante na consulta acima é que as datas armazenadas na coluna _ano_fabricacao_ , no banco de dados "carros", está no formato _ano-mes-dia_ . Como queremos apenas comparar o ano com 2000, e não a data inteira, precisamos que o PHP instrua o MySQL a extrair, desta coluna, somente o valor do ano, antes da comparação. Fazemos isso com a função YEAR(), do próprio MySQL, e comparamos este valor extraído, verificando se é menor que 2000. 

A próxima linha, usando o método _query()_ da conexão, envia a consulta do PHP ao MySQL, como visto nos casos anteriores. Poderíamos encerrar o código desta include aqui, mas observe como a continuação acrescenta um grau adicional de eficiência e sofisticação à nossa aplicação. 

A continuação referida acima permite que a linguagem PHP sempre consiga testar se uma consulta efetuada no banco de dados foi bem-sucedida (ou não). Em outras palavras, comunicando-se com o MySQL, o PHP  consegue saber quantos registros foram afetados por determinada query. Isto é possível porque a propriedade _affected_rows_ , do objeto $conexao, consegue nos devolver um valor inteiro, que é igual ao número de linhas que retornaram da execução da consulta imediatamente anterior. Neste caso, nossa include pede ao PHP para (dentro de um if()) testar se o número de registros afetados pela consulta é igual a zero e tratar cada situação com uma mensagem apropriada na página web gerada como resposta. A sintaxe deste comando em PHP é dada por este formato: _$conexao->affected_rows_ . 

A função YEAR do MySQL faz parte de um importante conjunto de comandos que o SGBD disponibiliza para tratamento de datas. Embora esses tópicos estejam relacionados diretamente à UC de Banco de Dados, pode ser interessante, para você, 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>49</mark>** 



<mark>revisar esses conceitos utilizando o quadro a seguir:</mark> 



Clique no botão para saber mais sobre a função YEAR do MySQL. **Acesse** 

Dando continuidade à integração de Banco de Dados com PHP, é hora de dedicarmos uma atenção especial à forma como a linguagem implementa uma consulta de seleção de registros na base de dados de nossa aplicação web. 

### **Análise da include calcular-soma.inc.php** 

Continuando a analisar a sequência de comandos no script principal, o arquivo recebe-dados.php, notamos que o próximo teste lógico pergunta ao PHP, por meio da função isset(), se o botão clicado no formulário foi o botão encarregado de somar os preços de venda de todos os veículos cadastrados. Isso é feito por meio das linhas de código destacadas a seguir: 

if(isset($_POST["selecionar"])) 

{ require_once "calcular-soma.inc.php"; } 

Em caso afirmativo, a include _calcular-soma.inc.php_ é inserida, e seus comandos, executados. Uma listagem desses comandos é vista a seguir: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>50</mark>** 



###### **<mark></> Código na área</mark>** 

<?php //criamos uma variável string em PHP e construímos a consulta que soma o preço de venda de todos os veículos cadastrados na tabela "carros" $sql = "SELECT SUM(preco_venda) FROM $nomeDaTabela"; //executamos a consulta, por intermédio do comando abaixo $resultado = $conexao->query($sql) or exit($conexao->error); //fazemos o PHP verificar o que retornou do banco de dados, por meio da variável $resultado que, de fato, é outro objeto criado automaticamente pelo PHP. O conjunto de registros retornados da consulta sempre é recebido pelo PHP como um array. Neste caso, como retorna a soma dos preços dos carros, o vetor é de uma única célula, no índice zero, contendo o valor da soma. Vou chamar este array de $registro $registro = $resultado->fetch_array(); //acessando a célula do vetor registro $soma     = $registro[0]; //formatando o valor da soma $somaFormatada = number_format($soma, 2, ",", "."); echo "<p> A soma do preço de todos os veículos cadastrados no banco de dados é R$$somaFormatada  </p>"; 

<mark>No código acima, é importante destacar que:</mark> 

###### **1** 

A primeira linha instrui o MySQL a acessar a coluna preco_venda da tabela carros, de todos os carros cadastrados. Ao mesmo tempo, o comando SUM() do MySQL pede que o SGBD vá acumulando a soma de cada preço de venda. Este total será retornado para o código de nossa include. 

###### **2** 

A próxima linha, como já é sabido, executa esta query no banco de dados. Note que, na situação específica desta operação, precisaremos, em breve, do valor da soma retornado. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>51</mark>** 



Neste caso, criamos uma nova variável para receber os registros processados pela consulta no banco de dados, com o nome que quisermos. Aqui, estamos usando o nome $resultado. A linha de comando é: _$resultado = $conexao->query($sql) or exit($conexao->error)_ . 

###### **3** 

A seguir, precisamos que o PHP acesse o conteúdo retornado da base de dados para ser processado. Fazemos isto por meio do código _$registro = $resultado->fetch_array()_ ; Isto é, fazemos o PHP guardar o que retornou da consulta em uma variável chamada $registro. Note que, para isso acontecer, o PHP utiliza o objeto criado na linha anterior ($resultado) e usa o método _fetch_array()_ deste objeto. O conjunto de registros retornados da consulta sempre é recebido pelo PHP como um array, por meio do método fetch_array(). Neste caso, como retorna apenas um único registro contendo a soma dos preços dos carros, o vetor é de uma única célula, no índice zero, contendo o valor da soma. Então, agora, $registro é um vetor de uma só célula, com a soma enviada pelo MySQL na posição i=0 deste vetor. 

###### **4** 

O passo seguinte é retirar a soma do vetor e colocá-la em uma variável simples, que, aqui, chamamos de soma. Fazemos esta operação por meio do comando: _$soma     = $registro[0]_ . 

###### **5** 

Finalmente, escrevemos, com echo, o valor da soma na página web. Apenas para ilustrar, estamos usando um comando que o PHP fornece quando queremos fazer a formatação de valores numéricos a serem exibidos pelo navegador. Na linha de código _$somaFormatada = number_format($soma, 2, ",", ".")_ ; a função number_format recebe os seguintes parâmetros, entre parênteses: o nome da variável original com o número a ser formatado, quantas casas decimais desejamos exibir após a vírgula decimal, o caracter separador da parte inteira e decimal e o caracter separador de milhar, para números grandes. 

<mark>Não lembra mais da função SUM() do MySQL? Leia o quadro seguinte:</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>52</mark>** 





Clique no botão para saber mais sobre a função SUM do MySQL. **Acesse** 

Para encerrarmos o entendimento desse protótipo de acesso a banco de dados com PHP, vamos ao estudo da última include. 

### **Análise da include alterar-preco-venda.inc.php** 

Mais uma vez, analisando o final do arquivo _recebe-dados.php_ , notamos que o último botão a ser testado, no formulário, é aquele que aciona a alteração de preço de determinado veículo cadastrado no banco de dados. Fazemos isso usando o mesmo comando isset() dos códigos anteriores. 

Como a finalidade deste exemplo é dar uma visão geral das características do PHP no tratamento de banco de dados, não vamos receber do formulário os parâmetros de pesquisa e o novo valor do preço, o que poderia ser o caso de uma aplicação mais complexa. Vamos apenas convencionar que, ao acionar este botão, faremos o MySQL localizar, na base de dados, um carro fictício de número de chassi **9BD11** . 

Ao ser encontrado (se encontrado), esse veículo deverá ter seu novo preço de venda fixado em, digamos, R$ **250728,79** . Certamente, para testarmos se essa operação está funcionando corretamente, antes, devemos cadastrar, no banco, um veículo com o número de chassi dado aqui neste exemplo. 

Abaixo, você confere o código da include a _lterar-preco-venda.inc.php_ : 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>53</mark>** 



###### **<mark></> Código na área</mark>** 

<?php //criando a consulta que altera o preço de venda do veículo de chassi 9BD11 para R$ 250728,79 $sql = "UPDATE $nomeDaTabela SET preco_venda=250728.79 WHERE chassi='9BD11'"; //executamos a consulta $conexao->query($sql) or die($conexao->error); //antes de mostrar a mensagem que a alteração foi efetivada com sucesso, devemos testar se o Banco de Dados encontrou, na referida tabela, o chassi do carro procurado if($conexao->affected_rows == 0) { echo "<p> O número de chassi procurado 9BD11 não foi encontrado no banco de dados. </p>"; } else { echo "<p> O veículo de chassi número 9BD11 foi encontrado e teve seu novo preço de venda alterado para o valor de R$250728,79 </p>"; } 

Da mesma forma que fizemos com as includes anteriores, vamos revisar as principais linhas de comando que temos aqui: 

Começamos com a criação da consulta UPDATE, que você já está vendo na UC de Banco de Dados. Aqui em PHP, convém ressaltar que a consulta deve estar, sempre, entre aspas. Também, notar que, na cláusula WHERE, em que fornecemos a chave de pesquisa (número do chassi), este valor deve estar entre **_APÓSTROFOS_** , já que a coluna que o armazena na tabela carros é do tipo varchar. 

<mark>Continuamos com a execução da consulta, de modo habitual.</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>54</mark>** 



Finalmente, podemos testar, com o comando que você aprendeu, em códigos anteriores, se a alteração foi (ou não foi) bem-sucedida, perguntando ao PHP o número de linhas afetadas pela consulta anterior: if($conexao->affected_rows == 0). 

Mais uma vez, é importantíssimo ressaltar que você deve testar tudo o que aprendeu na elaboração deste protótipo. Para tanto, deve começar com uma nova pasta no diretório www de Wamp64 e salvar os códigos de todos os modelos aqui apresentados em arquivos, dentro da pasta criada. 

Como exemplo, suponhamos que tenhamos criado a pasta **_codigos-php_** dentro de www e guardado todos os arquivos, corretamente nomeados, dentro dela. 

Para testar completamente essa aplicação, uma vez definida a estrutura de pastas, siga este roteiro: 

<mark>Iniciar o Wamp no Windows.</mark> 

**<mark>1</mark>** 

Nos links que aparecem na página aberta, começar pelo formulário, que tem o nome de arquivo _formulario.html_ . 

**<mark>2 3</mark>** 

**<mark>4</mark>** 

Abrir o navegador e digitar, na URL: _localhost/codigos-php_ . 

Testar cada uma das operações sobre o banco de dados, acionando os botões correspondentes. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>55</mark>** 



Se você quiser ir conferindo, a cada operação, o que está ocorrendo no SGBD MySQL do seu computador, pode utilizar algum software gráfico para interação com banco de dados. O Wamp já traz um consigo, instalado, que é o **PHPMyAdmin** . Para utilizá-lo, basta iniciar o Wamp, abrir o navegador e digitar localhost/phpmyadmin. Depois, é só utilizar os menus que o software oferece para verificar o que está acontecendo no banco de dados enquanto você testa sua aplicação. 

## **<mark>5</mark>** 

Com isso, finalizamos nosso protótipo mostrando, de maneira elementar, como o PHP pode implementar um CRUD completo usando o SGBD MySQL. Agora, é chegado o momento de darmos um passo adiante e nos aprofundarmos um pouco mais no desenvolvimento de uma aplicação web, retornando ao estudo da linguagem JavaScript. 

## **7. Revisitando a linguagem JavaScript – Arrays** 

Na UC Desenvolvimento Web I, apresentamos a você uma exposição rápida dos elementos básicos da linguagem, tais como: variáveis, constantes, operadores e funções. 

Nesta seção, iremos nos aprofundar no estudo de uma característica muito utilizada em JavaScript, relacionada à estrutura de armazenamento de dados conhecida como array (ou vetor). 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>56</mark>** 



Um array nada mais é do que uma variável especial 

que permite o armazenamento simultâneo de 

vários tipos de dados em seu interior. 



<mark>Acompanhe, na sequência, as particularidades que def</mark> i <mark>nem um array em JavaScript.</mark> 

### **Características de um array em JavaScript** 

<mark>Ao def</mark> i <mark>nir um array, você pode notar diversas características presentes, tais como:</mark> 

**1** 

<mark>Um array é um conjunto ordenado de valores.</mark> 

**2** <mark>Cada valor armazenado no array é chamado de elemento.</mark> 

Cada elemento é guardado em uma posição de memória do **3** array, e endereçado por um índice. 

Em JavaScript, arrays não apresentam tipos de dados. Portanto, podemos ter um array armazenando um número, um texto, um **4** valor booleano, um objeto, e até mesmo outro array. Isto permite a criação de estruturas de dados complexas, como arrays de objetos e arrays de arrays (matrizes). 

O índice de um array é indicado por um número inteiro, **5** começando de zero. 

Arrays, em JavaScript, são dinâmicos: crescem e diminuem à **6** medida que forem necessários, sem a necessidade de especificar um tamanho fixo para o array no momento de criá-lo. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>57</mark>** 



A seguir, você acompanha a representação gráfica de um array. Neste exemplo, estamos mostrando como podemos armazenar, usando a estrutura de vetores (sinônimo de arrays), os dados de uma suposta aluna de determinado curso: o nome desta aluna, sua idade, sua média final em determinada UC e um valor booleano indicando que ela está aprovada. 

<mark>Fonte: Elaborada pelo autor (2024).</mark> 

### **<mark>Criando arrays</mark>** 

<mark>Há mais de uma forma de criarmos um array em JavaScript. Vamos a elas:</mark> 





Por meio de um array literal: Usando uma palavra simplesmente criamos uma reservada da linguagem (o lista de elementos de um nome técnico, aqui, desta array, separados por vírgula e palavra, é construtor): **Array** . colocados entre colchetes **[ ]** . 

Para criarmos um array que armazena, por exemplo, a idade de seis pessoas, fazemos: _let vetorIdades = [10, 17, 39, 48, 21, 15]_ ; 

Quando usamos o construtor Array, temos três possibilidades: 

_vetorIdades = new Array()_ ; aqui, criamos um vetor chamado **vetorIdades** vazio, sem elementos. É o mesmo que fazer _vetorIdades = []_ . 

Podemos, também, fazer _vetorIdade = new Array(5)_ . Isso cria um vetor com cinco células, todas vazias inicialmente, e numeradas com índice de 0 até 4. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>58</mark>** 



Finalmente, podemos criar o vetor dado pela figura anterior, assim: _vetorAlunos = new Array(“Maria de Almeida”, 55, 7.6, true)_ . 

### **<mark>Lendo e gravando dados em um array</mark>** 

Sempre que você quiser acessar os dados em um array, quer seja para inserir um novo valor na célula, ou para ler (copiar) um valor que já está presente, utilize a notação abaixo: 

_let meuVetor = [“olá”]_ ; //criamos um vetor de uma única posição de memória, no índice i=0; 

_let texto = meuVetor[0]_ ; //o JavaScript localiza, no vetor, o elemento que está na célula de endereço 0 e copia esse elemento para a variável _texto_ ; _meuVetor[0] = “mundo”_ ; //apagamos a palavra “olá” dentro da célula zero deste vetor e gravamos a palavra “mundo” no lugar dela. 

### **Descobrindo o comprimento de um vetor** 

Em JavaScript, é muito fácil descobrir quantas células existem em um vetor. Basta usarmos o comando length. Suponha a criação de um vetor qualquer: 

_let meuVetor = [“Carlos”, 27, false, 230728.14]_ ; //criamos um vetor qualquer Agora, se quisermos descobrir o tamanho desse vetor, usamos o comando seguinte: _let tamanhoDovetor = meuVetor._ **_length_** ; 

A partir deste momento, a variável _tamanhoDoVetor_ irá guardar o valor, neste caso, 4. 

### **Percorrendo os elementos de um vetor** 

<mark>Essa tarefa pode ser feita por meio de duas formas específ</mark> i <mark>cas:</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>59</mark>** 





<!-- Start of picture text -->
Usando o laço de repetição for. Usando o laço específ i co for/in.<br><!-- End of picture text -->

Veja um exemplo. Considere o seguinte array criado : 

_let vetorAlunos = [“Maria das Graças”, 27, 58.6, false]_ ; 

Se quisermos que o JavaScript percorra todos os elementos desse vetor, do início até o final, podemos usar esta estrutura: 

_for(let i = 0; i < vetorAlunos.length; i++)_ 

_{_ 

_alert(vetorAlunos[i]);_ 

_}_ 

Aqui, o laço for cria uma variável controladora i, que irá obrigar o laço a ser repetido 4 vezes (i começa de 0 e vai até 3). A cada repetição, o valor de i aumenta em uma unidade. Dentro do laço, podemos acessar o elemento atual por meio da variável i, e tratarmos este valor como desejarmos, através do comando _vetorAlunos[i]_ . 

A outra maneira é utilizarmos o laço especializado **for/in** , deste modo: 

_for(let i in vetorAlunos)_ 

_{ alert(vetorAlunos[i]); }_ 

Essa alternativa é mais sucinta que a anterior. Nessa situação, não precisamos descobrir o tamanho do array. O próprio laço faz isso por nós. A cada repetição do laço, a variável i assume o valor do índice de cada célula do vetor (isto é: na primeira repetição, i vale 0; na segunda, i vale 1; na terceira, i vale dois etc.). Dentro do laço, podemos acessar normalmente qualquer elemento por meio da notação vetorAlunos[i]. 

A seguir, você verá o que são objetos na linguagem JavaScript, siga em frente! 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>60</mark>** 



## **8. Objetos na linguagem JavaScript** 

<mark>Na linguagem JavaScript, todos os elementos podem ser representados por</mark> **<mark>objetos</mark>** <mark>.</mark> 



De fato, objeto é o tipo fundamental de dados da linguagem JavaScript, muito embora, a rigor, a linguagem não possua definição de tipos. 

Assim como no mundo real, em JavaScript, um objeto pode apresentar características  específicas e executar ações que definem este objeto. Portanto, em JavaScript: 





Um objeto pode apresentar características, chamadas, especificamente, de **_atributos_** do objeto. 

Um objeto pode executar ações, chamadas, especificamente, de **métodos** do objeto. 

Assim, se, por exemplo, tomarmos um objeto carro do mundo real, podemos associar a esse carro: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>61</mark>** 



#### **01** 

Uma cor, com o valor vermelha. Isto é um atributo do objeto carro. 

#### **02** 

Um preço, com o valor de R$ 250.000,00. O preço, aqui, é um atributo que define este carro. 

#### **03** 

Uma ação como buzinar. Neste caso, buzinar é um método do objeto carro. 

**04** 

Uma ação como acelerar. Acelerar, aqui, é um método que define o objeto carro. 

Também, em JavaScript, um objeto pode ser representado por um conjunto de propriedades. Cada propriedade tem um nome e um valor. Essa é uma forma alternativa de se utilizar objetos na linguagem JavaScript, em contraposição ao conceito de método e atributo de um objeto. 

### **<mark>Criação de objetos em JavaScript</mark>** 

Há várias formas de criação de objetos que compõem um código em JavaScript. Neste estudo, abordaremos dois desses métodos: 

- Criação de objetos por meio de valores literais. 

- Criação de objetos por meio do operador **_new_** . 

Conheça mais sobre eles a seguir. 

##### **<mark>Criação de literais de objetos</mark>** 

Um objeto literal é uma lista, separada por vírgulas, do par _nome:valor_ , separado por dois pontos. Essa lista é colocada dentro de um par de chaves. O nome da propriedade é um identificador válido da linguagem JavaScript. O valor da propriedade é qualquer expressão válida da linguagem JavaScript. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>62</mark>** 



Veja, a seguir o código mostrando alguns exemplos de criação de objetos pelo método literal. **<mark>01 02</mark>** 

###### **<mark></> Código na área</mark>** 

arquivo **<u><mark>objeto-literal.js</mark></u>** let objVazio = {}; //criamos um objeto chamado objVazio, que não guarda nenhum valor. let objAluno = { nome: "Maria das Graças", matricula: "af00714" }; //aqui, criamos um objeto chamado objAluno, com duas propriedades e seus respectivos valores. let objLivro = { titulo: "Fundamentos do JavaScript", preco: 250.12, autor: { nome: "Fernanda", sobrenome: "de Castro" } } //este objeto é mais complexo que os anteriores. Note que, além das propriedades título e preço, este objeto chamado de objLivro também tem, dentro de si, um outro objeto, chamado autor, com as propriedades nome e sobrenome. 

O código anterior mostra uma variação importante da criação de objeto na forma literal. Leia o quadro a seguir para entender melhor esse aspecto: 

Um objeto pode conter, dentro dele, outro objeto. No código anterior, note que, além das propriedades título e preço, o objLivro também tem, dentro de si, um outro objeto, chamado autor, com as propriedades nome e sobrenome. 



**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>63</mark>** 



##### **<mark>Criação de objetos com o operador new</mark>** 

Com _new_ , o JavaScript cria e inicializa um objeto. Após o uso de _new_ , devemos indicar o nome de uma _função_ , que criará e inicializará o objeto. Essa função é especial e recebe o nome de método _construtor do objeto_ . 

Confira alguns exemplos: 

let objAluno = new criarAluno(); 

let objCarro = new criarCarro(); 

As duas linhas anteriores exemplificam a criação de dois objetos vazios (objAluno e objCarro), por meio de métodos construtores do objeto. 

Agora que você já conhece dois métodos de criação de objetos em JavaScript, veja como acessar e modificar as propriedades de um objeto. 

### **Acessando e modificando propriedades de um objeto** 

<mark>Para acessarmos as propriedades de um objeto, você pode:</mark> 



- Usar um ponto (.) entre o nome do objeto e a propriedade; 

- Usar um colchetes [] após o nome do objeto e, dentro do colchetes, utilizar o nome da propriedade cujo valor será lido ou escrito. 

Observe que a notação utilizando colchetes para acessar um objeto segue o mesmo princípio do método de acesso a valores de um vetor. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>64</mark>** 



Tomando como referência o código do arquivo _objeto-literal.js_ , podemos ler o título do livro e guardar esse nome na variável _tituloLivro_ , por meio dos comandos: 

_let tituloLivro = objLivro.titulo_ ; _let tituloLivro = objLivro[“titulo”]_ ; Nos dois casos, a variável tituloLivro irá armazenar o valor “Fundamentos do JavaScript”. 

No exemplo abaixo, vemos que podemos acessar, também, o próprio objeto interno autor: 

_let objAutor = objLivro.autor_ ; _let objAutor = objLivro[“autor”]_ ; 

Nesses dois casos, a variável objAutor, de fato, é um objeto que, agora, guarda o nome e o sobrenome do autor do livro. 

Na sequência, podemos modificar os valores das propriedades de um objeto, também, utilizando ambas as notações: o ponto ou os colchetes. Veja: 

let objAluno.nome = “Joana de Gusmão”; let objAluno[“nome”] = “Joana de Gusmão”; let objLivro.preco = 200.12; let objLivro[“preco”] = 200.12; 

Em todos esses casos, os nomes originais dos alunos e os preços originais dos livros são substituídos pelos novos valores, sendo inseridos em cada propriedade. 



Note bem: se quisermos alterar o sobrenome do autor do livro (“de Castro”), podemos fazer: let objLivro.autor.sobrenome = “de Almeida”; ou, então, usando a notação de vetores: let objLivro[“autor”][“sobrenome”] = “de Almeida”; 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>65</mark>** 



## **9. Introdução ao Modelo de Objetos do Documento (DOM) em JavaScript** 

Antes de falarmos sobre o Document Object Model (Modelo de Objetos do Documento), é necessário entendermos que a linguagem JavaScript permite, por meio de códigos, a interação direta sobre os elementos HTML encontrados em uma página web. E de que forma isso acontece? 

**Cada janela, aba ou quadro do navegador é, toda vez que estes são carregados pelo browser, representado, na linguagem JavaScript, por meio de um objeto chamado** **_Window_ .** 

A notação básica de orientação a objetos já foi vista nas seções anteriores deste estudo. É interessante destacar ao aluno que, visando relembrar o que foi apresentado anteriormente, se for necessário, ele deve retomar e revisar o conteúdo sobre criação de objetos na linguagem JavaScript. 

Todo objeto Window, que representa a janela do navegador, tem uma importante propriedade, chamada _document_ . Esta propriedade representa toda a página web carregada, e dá acesso aos diversos componentes HTML encontrados nesta página. 



<mark>Portanto, o objeto</mark> _<mark>Document</mark>_ <mark>representa o conteúdo dessa janela, e é ele que será o</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>66</mark>** 



tema do estudo das próximas seções. É neste objeto que se baseia o **Document Object Model** , uma interface criada pela linguagem JavaScript para nos dar acesso, representar e manipular, por meio de programação, todos os elementos HTML de uma página web. 

## **10. Representação de elementos HTML por meio do DOM** 

Toda vez que uma página web é carregada na memória do navegador, todos os elementos HTML dessa página passam a ser representados como uma árvore de objetos. Existem relações de pertinência nesses objetos. Por exemplo: 





Se uma tag <a> estiver Analogamente, dizemos que inserida dentro de uma tag a tag <a> é filha ou <p>, dizemos que <p> é a descendente de <p>. tag-mãe ou ancestral de <a>. 

Todas as relações de parentesco que encontramos em uma estrutura familiar concreta também podem ser aplicadas a elementos HTML, quando uns estão aninhados dentro de outros. 

Para entender melhor este conceito, suponha o pequeno trecho HTML representado a seguir: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>67</mark>** 



###### **<mark></> Código na área</mark>** 

<html> <head> <title>Sample Document</title> </head> <body> <h1>An HTML Document</h1> <p>This is a <i>simple</i> document. </html> 

Quando essa página web é renderizada pelo navegador, é preciso que este crie, em sua memória, uma representação esquemática dos elementos desta página, para que, posteriormente, possamos acessá-los por meio da linguagem JavaScript. É nesse momento que o DOM entra em ação, traduzindo o código acima na seguinte estrutura, que conhecemos como árvore DOM: 



<mark>Fonte: Adaptada de Flanagan (2013).</mark> 

Na figura anterior, cada retângulo indica um nó da árvore, e cada nó, por sua vez, representa um elemento do documento (a página web). 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>68</mark>** 



###### **<mark>0101Nó-pai</mark>** 

O nó imediatamente acima, ao qual cada um deles está ligado, é chamado de _nó-pai_ . 

###### **<mark>02 Nó-flho</mark> i** 

Por sua vez, cada nó subsequente na estrutura é denominado de _nó-filho_ . Note a relação de parentesco presente aqui também. 

###### **<mark>03 DOM 01</mark>** 

Observe, também, que mesmo o conteúdo de texto de uma página web é indicado, no DOM, como um nó regular. 

###### **<mark>04 Nós-irmãos</mark>** 

Os nós em uma mesma linha horizontal são chamados de _nós-irmãos_ . 

###### **<mark>05 Ascendentes e Descendentes 01</mark>** 

Os nós acima são os _ascendentes_ , e os nós de baixo, os _descendentes_ . 

Desta forma, se utilizarmos, como referência, a tag destacada em vermelho na figura, <body>, podemos estabelecer as seguintes relações de parentesco: 

- é filha de <html>; 

- é irmã de <head>; 

- seus filhos são <h1> e <p>; 

- <i> é um elemento definido como seu descendente; 

- document é seu ascendente. 

Toda essa nomenclatura, a princípio estranha, será de extrema importância para estabelecermos as relações sobre os diversos elementos HTML e entendermos como manipulá-los por meio do DOM. 

## **11. Seleção de elementos HTML por meio do DOM** 

Toda vez que uma página web é carregada pelo navegador, toda a sua estrutura é representada e se torna acessível ao código JavaScript por meio do DOM. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>69</mark>** 



Há muitas maneiras possíveis de a linguagem JavaScript atuar sobre um elemento HTML. No presente estudo, utilizaremos uma das formas mais comuns para atingirmos este objetivo. 

###### **Elemento HTML** 

Qualquer elemento HTML se torna acessível ao código JavaScript utilizando-se o objeto document, que representa a página inteira carregada pelo navegador, e estruturada por meio da árvore DOM (como visto anteriormente). 

###### **Identificação id** 

A partir da identificação do atributo id, o JavaScript aciona um método (um comando especial) do objeto document, que permite que o JavaScript crie, na memória do navegador, um **_<u><mark>objeto</mark></u>_** que representa a tag html em questão. 

###### **Conexão** 

Este id é o que conecta o nó da árvore DOM com o elemento html no documento web. 











###### **Atributo** **_id_** 

Para que isto seja possível, a tag HTML precisa estar identificada pelo atributo _id_ . E este atributo deve ser único, não se repetindo em nenhuma outra tag do documento. 

###### **Método** 

Este método é de suma importância, e escrito como _getElementById()_ . Dentro dos parênteses, que indicam o argumento usado pelo método, escrevemos o valor do atributo id entre aspas ou apóstrofos. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>70</mark>** 



Para ilustrar o que acabamos de explicar, considere os seguintes trechos de código, compostos por dois arquivos: o arquivo html nomeado **_<u><mark>mostra-ola.html</mark></u>_** <u><mark>,</mark></u> e o arquivo em JavaScript chamado de **_<u><mark>carrega-dom.js</mark></u>_** <u><mark>:</mark></u> 

arquivo **_<u><mark>mostra-ola.html</mark></u>_** 

###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR" > <head> <meta charset ="UTF-8" > <meta name="viewport" content ="width=device-width, initial-scale=1.0" > <title> JavaScript e o DOM </title> </head> <body> <h1> Manipulando o DOM com JavaScript </h1> <p id="paragrafo" ></p> <script src="carrega-dom.js" ></script> </body> </html> 

###### <mark>arquivo</mark> **_<u><mark>carrega-dom.js</mark></u>_** 

###### **<mark></> Código na área</mark>** 

//acessando o DOM e criando o objeto que representa a tag <p>, por meio do método getElementById() do objeto document let objParagrafo = document.getElementById( "paragrafo" ); //toda tag HTML completa, isto é, que tenha abertura e fechamento, pode ter algum conteúdo inserido nela por meio do uso da propriedade innerHTML, associada ao objeto que, no DOM, representa esta tag. Veja abaixo: objParagrafo.innerHTML = "Olá, mundo! O texto dentro deste parágrafo foi gerado automaticamente pelo JavaScript por meio do acesso ao DOM!"; 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>71</mark>** 



Analisando os códigos, vemos que, inicialmente, nosso parágrafo na página web está vazio. 



Não há nenhuma informação DENTRO dele. Mas ele apresenta um atributo importantíssimo: id=”paragrafo”. Ressaltamos, aqui, que o valor que você escreve para o atributo id pode ser qualquer palavra ou texto, DESDE QUE os caracteres dentro das aspas sejam somente, letras, dígitos, o sublinhado (_) ou o hífen (-). Nada de espaços em branco ou caracteres com acentuação ou símbolos especiais. Também, observe que, ao final do código html, temos a chamada de um script externo, que fará a linguagem JavaScript executar os comandos inseridos dentro deste arquivo (carrega-dom.js). 

Agora vamos analisar as linhas de comando da linguagem JavaScript dentro do arquivo externo. A intenção, aqui, é fazer com que a linguagem JavaScript, assim que o navegador termine de carregar a página, busque, na árvore DOM, que representa todos os elementos da página HTML, o nó que simboliza a tag <p> e, de algum modo, faça a tag <p> exibir, DENTRO dela, o texto 

**"Olá, mundo! O texto dentro deste parágrafo foi gerado automaticamente pelo JavaScript por meio do acesso ao DOM!".** 

<mark>Como podemos realizar essa tarefa?</mark> 



O primeiro comando a ser escrito é aquele que cria uma variável, com let. Aqui, estamos falando não exatamente de uma variável regular, mas de uma variável especial. De fato, um OBJETO que representa a tag <p>. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>72</mark>** 







Por ser um objeto, o JavaScript já associa a ele vários métodos e propriedades, que permitirão a alteração instantânea da forma e do comportamento da tag <p> na página web. 



<!-- Start of picture text -->
O nome dado ao objeto é arbitrário, mas é sempre considerada<br>uma boa prática de programação em JavaScript dar, ao objeto, um<br>nome que lembre a tag que ele representa (quando estamos<br>acessando o DOM).<br><!-- End of picture text -->

E como criamos um objeto que representa um elemento HTML? Observe o comando a seguir: 

**let objParagrafo** = **document.getElementById** (" **paragrafo** "); 

Vamos dissecar a anatomia desse comando, pois ele se repete sempre que precisamos representar um elemento HTML por meio do JavaScript. O comando apresenta: 



<!-- Start of picture text -->
1 2<br>A declaração let, obrigatória  O nome do objeto criado -<br>sempre que criamos uma  objParagrafo.<br>variável ou objeto.<br>3 4<br>A referência ao objeto-pai  O uso do método<br>de todo o DOM, que  getElementById, disponível<br>representa a página web  assim que indicamos um id<br>inteiro - document. para a referida tag.<br>5<br>O nome do id usado, na página<br>html, para referenciar o<br>parágrafo de texto, dentro dos<br>parênteses do método, entre<br>aspas ou apóstrofos.<br><!-- End of picture text -->

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>73</mark>** 



E está feito, sem muita complicação! Com este comando, o JavaScript consegue acesso a qualquer tag html, bastando que ela tenha um atributo id. 

A última etapa é fazer com que a tag parágrafo exiba, dentro dela, o texto requerido. 

Não perca de vista o fato de que, sempre que utilizamos o DOM para criarmos um objeto que representa determinada tag (por meio do seu id), em qualquer ação que o JavaScript realizar sobre este objeto, esta ação é imediatamente refletida pelo navegador no próprio elemento da página web. 



Assim, se utilizarmos a propriedade innerHTML, podemos fazer com que o parágrafo exiba o texto desejado, simplesmente invocando essa propriedade junto ao objeto parágrafo criado anteriormente e inserindo o texto do lado direito do símbolo de atribuição de comando, conforme você confere a seguir: 

- **objParagrafo.innerHTML** = "Olá, mundo! O texto dentro deste parágrafo foi gerado automaticamente pelo JavaScript por meio do acesso ao DOM!"; 

- ● innerHTML é uma propriedade importante, e está disponível para qualquer objeto que represente uma tag HTML completa, isto é, que tenha abertura e fechamento. 

Por meio dessa propriedade, qualquer conteúdo pode ser inserido nela, já que ela interage com o objeto DOM que representa a tag a receber este conteúdo de innerHTML na página web. 

**Mais uma vez, ressaltamos: qualquer ação que executarmos sobre o objeto JavaScript que representa determinado elemento HTML, esta ação se reflete imediatamente no comportamento e na apresentação deste elemento na página web.** 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>74</mark>** 



Assim, se indicarmos ao JavaScript que mude a cor do texto de determinado objeto, imediatamente o navegador atua para refletir esta mudança no elemento da página web. Se ordenarmos ao JavaScript que apague determinado objeto do DOM, imediatamente o navegador exclui, da página web, a tag representada por este objeto. Veja o poder que a linguagem tem na manipulação dinâmica de elementos de um documento HTML. 



Neste ponto de nosso estudo, é interessante que o aluno copie o código dos dois arquivos mostrados anteriormente em seu editor, salve esses arquivos em seu computador e abra a página HTML no navegador, para perceber claramente o que está ocorrendo e não ter nenhuma dúvida sobre o funcionamento de todo esse processo envolvendo o DOM do JavaScript. 

## **12. Tratamento de atributos na linguagem JavaScript** 

Conforme aprendemos na UC Desenvolvimento Web I, as tags da linguagem HTML possuem elementos adicionais que permitem ao navegador expandir o tratamento 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>75</mark>** 



<mark>dado pelo tag a determinado conteúdo. São os atributos de uma tag:</mark> 







Um link possui o atributo A tag de imagem apresenta A tag input, de um href, que indica o nome e a o atributo src, que indica o formulário, apresenta o localização do arquivo, cujo nome e a localização da atributo type, destinado a conteúdo será exibido pelo imagem a ser exibida. informar ao navegador o navegador, assim que o link tipo de conteúdo sendo for clicado. fornecido pelo usuário e, assim, sucessivamente. 

E qual a relação disso com o DOM do JavaScript? Bem, o DOM permite que, após criado um objeto que representa determinada tag, possamos acessar os valores dos atributos de uma tag, tanto no sentido de ler os valores dos atributos já definidos, quanto de alterar esses mesmos valores. 

**<mark>01</mark>** 

**<mark>01 0201</mark>** Os atributos de uma tag passam a funcionar Uma outra forma de acessar estes atributos como **_propriedades_** do objeto que é por meio do uso de d **_ois métodos_** representa aquela tag na página web. **_especiais_** da linguagem JavaScript. 

<mark>Veremos mais sobre isso na próxima seção.</mark> 

### **Tratando atributos como propriedades de um objeto em JavaScript** 

A maioria dos atributos de uma tag HTML são convertidos para propriedades do objeto JavaScript sem nenhuma modificação. Este é o caso de atributos comuns, como id, title, src, href, action, method etc. Os valores dos atributos podem ser modificados, por meio de uma operação de escrita sobre o atributo. Ou os valores podem ser copiados para uma variável qualquer, por meio de uma operação de leitura do atributo. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>76</mark>** 



<mark>Analise o seguinte trecho de código:</mark> 

###### **<mark></> Código na área</mark>** 

//acessar uma tag imagem na página web que tem o id="icone" let objImagem = document.getElementById('icone'); 

//modificar o valor do atributo src desta imagem na página web, para fazer, por exemplo, o navegador utilizar o endereço de uma nova imagem remota - esta é uma operação de escrita do novo valor do atributo objImagem.src= "https://endereco-da-imagem.com.br/imagem.png"; //operação de leitura do valor atual do atributo src da imagem let arquivoDeImagem = objImagem.src; 

No código anterior, criamos um objeto que representa uma tag <img> na página web e acessamos seu atributo src (tanto para leitura quanto para escrita) por meio da propriedade src, associada ao objeto objImagem. 

Esta mesma abordagem é válida para quaisquer dos atributos mencionados anteriormente. 

No caso do atributo class, que está ligado diretamente a uma classe em CSS, dentro do código JavaScript, não seguimos a norma acima. De fato, para acessarmos o atributo class de uma determinada tag, usamos a propriedade **_className_** , da seguinte forma: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>77</mark>** 



###### **<mark></> Código na área</mark>** 

//acessar uma tag parágrafo que contém um id chamado artigo. Queremos, também, atuar sobre o atributo class presente nesta tag. Para efeito de exemplificação, suponhamos que class="formata-texto" neste parágrafo let objParagrafo = document.getElementById('artigo'); //ler o valor do atributo class let valorDeClass = objParagrafo.className; alert(valorDeClass); //aqui, o pop-up exibe o texto "formata-texto" //gravar um novo valor dentro do atributo class objParagrafo.className = "apaga-texto"; alert(valorDeClass); //agora, o pop-up exibe o termo "apaga-texto" 

Sendo assim, para o atributo class, tudo se passa de modo muito semelhante ao que vimos para os atributos anteriores, especificamente, no exemplo usado para tratamento do atributo src de uma imagem. A única diferença, aqui, é que a propriedade do DOM usada para representar o atributo class é className, em vez de simplesmente class. 

### **Obtendo e configurando atributos por meio de métodos associados a um objeto em JavaScript** 

A linguagem JavaScript permite uma outra forma de alcançar atributos dentro de uma tag HTML: por meio de métodos específicos associados ao objeto que representa a tag em questão. 

Vamos retomar o exemplo do acesso ao atributo class da tag <p>, já abordado anteriormente. 

É possível recuperarmos o valor do atributo class por meio do trecho de código a seguir: 

**let valorDeClass** = **objParagrafo.getAttribute** (“ **class** ”); 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>78</mark>** 



**Preste muita atenção ao comando acima: agora, ao invés de associarmos a propriedade className ao objeto, como fizemos anteriormente, estamos invocando o método getAttribute() do parágrafo e indicando, entre aspas, no parênteses, o nome do atributo cujo valor está sendo lido.** 

No final do processo, o resultado obtido é o mesmo daquele utilizando-se a propriedade className. 

Também, se quisermos que o navegador mude, na página HTML, o valor do atributo class atual, da tag parágrafo, para um novo valor, basta utilizarmos o método setAttribute, assim: 

**objParagrafo.setAttribute** ( **“class”, “apaga-texto”** ); 

Para alterarmos o valor de um atributo na tag, basta invocarmos o método **setAttribute()** do objeto relacionado, e passarmos, como argumento dentro dos parênteses, o nome do atributo e o novo valor a ser escrito para este atributo, tudo entre aspas ou apóstrofos. 

Qual a vantagem de utilizarmos métodos em vez das propriedades, para referenciar atributos de uma tag? A **vantagem** é que, com os métodos getAttribute() e setAttribute(), nós conseguimos referenciar QUALQUER atributo dentro de qualquer tag na página web. Com o uso de propriedades, isso nem sempre é possível, pois elas se limitam a representar apenas um pequeno número de atributos predefinidos. 

Para finalizar, podemos abordar outras duas situações em relação a atributos de um tag e seu tratamento em relação ao DOM: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>79</mark>** 



**01** 

Testar se determinado atributo está presente em uma tag HTML. 

**02** 

Apagar determinado atributo de uma tag HTML. 

Para isso, o JavaScript disponibiliza o método **hasAttribute()** e o método **removeAttribute()** . O método hasAttribute() verifica a presença (ou não) de um atributo em alguma tag. Vejamos como o utilizamos dentro de um arquivo .js. let **temEsteAtributo** = **objParagrafo.hasAttribute** ( **“class”** ); 

Ao executar a linha de código anterior, estamos solicitando ao **1** JavaScript que busque, na tag <p> da página web, por um atributo chamado “class”. 

Se este atributo existir, o JavaScript retorna o valor booleano _true_ **2** para a variável _temEsteAtributo_ . Caso contrário, o valor retornado é _false_ . 

Note que, com um simples teste lógico if(), é possível testarmos a presença ou ausência de um determinado atributo em alguma **3** tag HTML e, dependendo da necessidade, instruir o JavaScript a executar comandos apropriados. 

Com relação ao método removeAttribute, sua ação é autoexplicativa: ele remove determinado atributo de dentro de uma tag, se ele existir. Se o atributo procurado não existir, o comando simplesmente não executa nenhuma ação sobre a tag. Veja a seguinte linha de código: 

**objParagrafo.removeAttribute** ( **“class”** ); 

Com isso, finalizamos este importante bloco de tratamento de elementos HTML por meio do DOM. Este tópico é importantíssimo sob todos os aspectos e utilizaremos todos os conceitos abordados aqui mais adiante, na prática. Portanto, caso fique com alguma dúvida, o aluno precisa reler todo o material e, se necessário, utilizar 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>80</mark>** 



outros mecanismos de aprendizado até que o conteúdo desta seção tenha sido integralmente compreendido. 



Para maiores informações sobre a seção de tratamento do DOM em JavaScript, consulte os links a seguir: 

- Visão geral do DOM: 

 Visão geral do DOM: **Acesse** ● **Acesse** O objeto Document: ● **Acesse** O método getElementById(): ● A propriedade innerHTML: **Acesse** ● O método getAttribute(): **Acesse** ● O método setAttribute(): **Acesse** ● O método hasAttribute(): **Acesse** ● O método removeAttribute(): **Acesse** 

- O método removeAttribute(): 

## **13. Eventos na linguagem JavaScript** 

A linguagem JavaScript tem mecanismos para detectar o disparo de ações efetuadas sobre uma página web. 

Essas ações podem ser desencadeadas tanto pelo usuário da aplicação, como, também, por outros atores associados à aplicação. Por exemplo, quando o usuário abre uma determinada página web no navegador, ele está executando uma ação específica; neste caso, o autor da ação é o usuário. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>81</mark>** 



Outra situação é aquela em que, mesmo sem que o cliente solicite, o próprio navegador carrega uma nova imagem na página web. Nessa situação, o autor da ação é o próprio navegador. Exemplos típicos de ocorrências que podem ser disparadas sobre uma página web: 

- Abertura de uma página web no navegador; 

- Fechamento de uma página web no navegador; 

- Carregamento de um arquivo externo - digamos, um arquivo .css - pelo navegador; 

- Clique como o mouse sobre um botão de formulário; 

- Duplo clique do mouse sobre um caixa de texto em um formulário; 

- Uso da tecla ESC, no teclado, para minimizar uma página web; 

- Uso da tecla ENTER para acionar um determinado botão em um formulário; 

- ● Etc. 

Portanto, em JavaScript, definimos como **evento** todo esse conjunto de ações que interagem com a interface da nossa aplicação. 

A linguagem JavaScript apresenta diversas maneiras para o que o desenvolvedor capture e trate esses eventos, expandindo a capacidade de reação de nosso código e modificando o comportamento de nossa aplicação web, de forma a torná-la ainda mais dinâmica e amigável ao usuário. 

Veremos as principais formas de tratamento de eventos na linguagem JavaScript em tópicos subsequentes deste estudo. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>82</mark>** 



## **14. Manipuladores de eventos na linguagem JavaScript** 

Conforme apresentamos no item anterior, a linguagem JavaScript consegue tratar ações disparadas sobre uma página web. 

Ela faz isso por meio dos chamados **manipuladores de eventos** . Confira alguns exemplos: 

###### **Cyberpedia** 

**Manipulador de evento** : de forma simplificada, nada mais é do que o nome do evento que a linguagem JavaScript utiliza para representar determinado evento. 

###### **Click** 

**1.** 



Quando o usuário clica com o mouse sobre um botão de um formulário, o JavaScript intercepta esta ação e a representa por meio de um manipulador de evento, cujo nome é, adivinhem, click (em versões mais antigas da linguagem, você poderá encontrar o prefixo “on” antes de cada nome de evento - neste caso, o nome antigo seria onclick). 

###### **Dblclick** 

Quando o usuário dá um duplo clique com o botão esquerdo do mouse sobre, digamos, uma imagem na página web, o JavaScript representa esta ação por meio do manipulador de evento dblclick (ou ondblclick). 



**2.** 

Desta forma, a linguagem permite a interação com muitas ações disparadas sobre a página web. Porém, agora surge a pergunta: que comandos a linguagem JavaScript utilizada para manipular um evento? Logo responderemos esta questão. Mas, antes, acompanhe, com atenção, o tópico seguinte. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>83</mark>** 



## **15. Relação dos principais manipuladores de eventos disponíveis na linguagem JavaScript** 

Nas figuras seguintes, podemos observar um resumo dos nomes dos principais manipuladores de eventos da linguagem JavaScript. Note, em adição, que o quadro mostra em que situação o evento é disparado e sobre quais elementos HTML o evento pode ocorrer. 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

<mark>Continue acompanhando…</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>84</mark>** 





<mark>Fonte: Elaborada pelo autor (2024).</mark> 

<mark>E por último:</mark> 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>85</mark>** 



Desta forma, observe que, se tomarmos por exemplo o manipulador de evento da figura anterior, chamado _mousemove_ , vemos que o JavaScript pode capturar esse evento quando o mouse é movimentado e o seu ponteiro está sobre a área ocupada pelo elemento na página web. Também, notamos que esse evento ocorre na maioria dos elementos HTML. 

## **16. Tratamento de eventos na linguagem JavaScript** 

Em JavaScript, um evento (ou mais, se for o caso) pode estar associado ao elemento HTML que disparou o evento. Em casos especiais, é possível que um evento ocorrido sobre determinada tag ou outro objeto do documento gere o disparo de um novo evento em outro elemento. 

Por ser uma situação especial e incomum de ocorrer, ela não será tratada nesta seção. 

O processo normal para tratar eventos disparados por (ou ocorridos sobre) algum elemento do documento web consiste nas seguintes etapas: 

- Criar, no código JavaScript, usando o DOM, a referência ao objeto que representa o elemento na página web. Isso já sabemos fazer, com o estudo elaborado nas seções anteriores; 

- Associar, ao objeto criado, um método específico, com o nome addEventListener(), que veremos em seguida. 



<mark>O método referido utiliza dois parâmetros, para o seu funcionamento:</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>86</mark>** 





Um dos parâmetros é o nome do evento ocorrido sobre o objeto (o nome do evento é sempre uma string, sem o prefixo on, entre aspas ou apóstrofos). 



O outro parâmetro é o nome de uma função, que irá tratar o evento ocorrido e dirá ao JavaScript o que fazer para reagir ao evento disparado. 

Vamos colocar, no formato de código da linguagem, o que acabamos de expor nas linhas anteriores. Para isso, suponha que exista, em um formulário web, um tag _button_ , com id igual ao valor botao. Vamos supor, também, que queremos associar o evento _click_ a esse botão e que, uma vez disparado o evento, o JavaScript invoque uma literal de função para mostrar uma caixa pop-up  de alerta com uma mensagem qualquer. Acompanhe o código do arquivo html na sequência: arquivo **evento.html** 

###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR"> <head> <meta charset="UTF-8"> <meta name="viewport" content="width=device-width, initial-scale=1.0"> <title> Eventos em JavaScript </title> </head> <body> <h2> Manipulando eventos em uma página web com JavaScript </h2> <form> <button type="button" id="botao"> Clique aqui para disparar o evento clique e executar algum código em JavaScript </button> </form> <script src="evento.js"></script> </body> </html> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>87</mark>** 



Note a inclusão do arquivo externo .js na tag <script>, de nome evento.js. Vamos observar o que existe dentro deste arquivo: 

arquivo **evento.js** 

###### **<mark></> Código na área</mark>** 

//aqui, declaramos o cabeçalho e o corpo da literal de função que é executada no momento em que o JavaScript detecta que ocorreu o evento click sobre o botão submit no formulário function mostrarPopup() { alert("Caro usuário, você acabou de disparar o evento click no botão!"); } //-------------------------------------------------//associando o elemento botão ao objeto botão, por meio do DOM let objBotao = document.getElementById("botao"); //agora, vamos inserir o método que associa o disparo do evento click sobre o objeto botão. Este método é chamado de addEventListener. Note os dois argumentos deste método: um deles é uma string com o nome do evento; o outro argumento é o nome de uma função que será executada assim que o evento for disparado. Devemos, em seguida, implementar o código da função (mostrarPopup) objBotao.addEventListener("click", mostrarPopup); 

O código dentro do arquivo já é suficientemente comentado, mas vamos analisá-lo, novamente, linha por linha. Acompanhe: 

**1.** 



###### **Começando a análise** 

Começamos pela penúltima linha de comando (desconsidere as linhas de comentário). Criamos o objeto objBotao, usando os elementos do DOM, conforme você aprendeu anteriormente. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>88</mark>** 



###### **2.** 



###### **Utilizando o método** 

Em seguida, na última linha, usamos este mesmo objBotao e invocamos o método **_addEventListener()_** . Este comando é de extrema importância, pois é ele que orienta o navegador a ficar “ouvindo” o que ocorre com o botão no formulário, até que o evento seja disparado. 

###### **3.** 



###### **Click** 

Qual evento o método addEventListener escutará? O evento chamado **_“click”_** , que é o primeiro argumento do método, escrito como uma string, entre aspas. 

###### **4.** 



###### **Função** **_“mostrarPopup”_** 

O segundo argumento, dentro do método, é o nome da literal de função (cujo código devemos implementar), aqui chamada _mostrarPopup_ . Esta função será disparada pelo JavaScript assim que o evento click, sobre o botão, ocorrer. 

###### **5.** 



###### **Cabeçalho e corpo** 

Finalmente, se subirmos para a primeira linha deste arquivo, encontraremos definidos o cabeçalho e o corpo da função mostrarPopup, onde indicamos ao JavaScript que ele deve mostrar uma caixa de mensagem, assim que o botão, no formulário, for clicado. 

Como podemos inferir da codificação apresentada, não há nenhuma complexidade maior em atrelarmos qualquer evento a qualquer elemento de uma página web, e solicitarmos que o JavaScript execute uma série de ações assim que o evento for disparado. 

Para entender melhor o que acabamos de expor, é importante que o aluno copie ambos os códigos dos arquivos em seu editor, salve esses arquivos em seu computador e abra a página web, clicando no botão do formulário, para observar todo o processo aqui descrito acontecendo na prática. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>89</mark>** 



## **17. O operador this do JavaScript** 

Por padrão, em JavaScript, uma literal de função não admite o uso de argumentos, quando a mesma é invocada. Essa situação pode dificultar o acesso a determinados elementos da página web, dentro da própria função. 



Imagine que tenhamos que modificar o código do exemplo prático que você executou na seção anterior, da seguinte forma: assim que o usuário clicar no botão do formulário, necessitamos que a literal de função mostrarPopup, ao invés de mostrar uma mensagem de alerta, acabe trocando e mudando o texto <mark>DO PRÓPRIO BOTÃO.</mark> Essa abordagem implica que, dentro da própria função, o JavaScript deve ser capaz de utilizar O <mark>PRÓPRIO OBJETO SOBRE O QUAL O EVENTO CLICK FOI DISPARADO,</mark> para poder mudar o seu texto. 

Repetindo, pois isso é muito importante: se queremos que a própria função, que é chamada assim que o evento click é disparado sobre o botão, mude o texto do botão, devemos ter uma forma de acessar este objeto dentro da função. E essa forma existe! 

É dada por meio do operador **_<u><mark>this</mark></u>_** da linguagem JavaScript. O operador this, quando utilizado dentro de uma função (ou método de um objeto), sempre representa o objeto que recebeu ou disparou o evento. 

Para exemplificarmos o uso do operador this, vamos apenas alterar a única linha de código dentro da função mostrarPopup. Desta forma: arquivo **evento.js** 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>90</mark>** 



###### **<mark></> Código na área</mark>** 

//declaramos o cabeçalho e o corpo da literal de função que é executada no momento em que o JavaScript detecta que ocorreu o evento click sobre o botão submit no formulário. Observe o uso do operador this. Aqui, ele substitui o próprio objeto <button> do formulário, já que não é possível trazer o objeto objButton criado fora da função, pois a mesma não aceita argumento dentro dos parênteses 

function mostrarPopup() { //acessar o próprio objBotao por meio de this e trocar seu texto, usando a já conhecida propriedade innerHTML this.innerHTML = "Este texto do botão foi alterado dinamicamente pelo JavaScript graças ao uso do operador this."; } let objBotao = document.getElementById("botao"); objBotao.addEventListener("click", mostrarPopup); 

Note que, dentro da função, precisamos acessar o objBotao, a fim de que possamos mudar seu texto usando a propriedade _innerHTML_ . 

Mas como fazer isso, já que o objBotao foi criado FORA da função e, portanto, não seria reconhecido dentro dela? Lembra da noção de variáveis globais e locais a uma função, abordada no final da UC Desenvolvimento Web I? Professor, poderíamos passar o objBotao como um argumento, diria o aluno. Infelizmente, isso não é possível aqui, dado que este tipo de função não usa parênteses na sua invocação e, portanto, não admite parâmetros ou argumentos. 



Solução? É só usar o operador this no lugar do objeto botão e o problema está resolvido. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>91</mark>** 



## **18. Manipulando valores numéricos em campos de formulário** 

Um dos aspectos curiosos da linguagem JavaScript é que todo e qualquer valor enviado por um formulário é recebido e tratado pela linguagem JavaScript como um amontoado de caracteres. Isto é, mesmo que o usuário forneça, em algum campo de formulário, um número válido, ele é manipulado como se fosse texto puro ou string. 

Este comportamento da linguagem pode levar a aplicação web a **1** fornecer resultados estranhos ou, até mesmo, incorretos, se estes valores não forem manipulados corretamente. 

Uma situação específica ocorre quando utilizamos variáveis junto do operador matemático **+** (operador de adição). Ocorre que este operador é utilizado, em JavaScript, para executar duas **2** operações completamente diferentes entre si: a primeira operação é a própria soma matemática entre dois ou mais valores numéricos; a segunda operação é a concatenação de strings. 

Todos os demais operadores da matemática (subtração, divisão e multiplicação) não apresentam este comportamento dual e **3** sempre irão tentar fazer a operação matemática apropriada, convertendo, automaticamente, se possível, a string numérica para um número antes de aplicar o operador. 

Em se tratando, especificamente, de valores numéricos fornecidos em campos de formulário, o JavaScript sempre irá **4** aplicar, prioritariamente, a operação de concatenação de strings, quando estivermos utilizando o operador +. 

Imagine a seguinte situação: você solicitou ao usuário que forneça, em um primeiro campo de formulário, a primeira nota de um aluno, e digamos que o usuário forneça 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>92</mark>** 



o valor 8 para esse campo. Para o segundo campo, no qual o usuário deve fornecer a segunda nota, o usuário digitou o valor numérico 2. 

Suponha, também, que o objetivo deste exemplo é fazer com que o JavaScript receba os dois valores numéricos e faça a sua soma matemática, exibindo o resultado na página web. 

Se recebermos estas duas notas, da forma como foram entregues pelo navegador, sem nenhum tratamento, o JavaScript, ao aplicar o operador de soma sobre estas notas, irá realizar a operação de **CONCATENAÇÃO** de strings, que é a operação padrão para este símbolo (+). 

O resultado final que o JavaScript apresentaria, na página web, após a soma das duas notas, seria o caracter 8 justaposto (concatenado) ao caracter 2, resultando na string 82, algo incorreto para a soma. 

Para evitarmos que isso aconteça, toda vez que o javaScript recebe uma string numérica do formulário, para que o mesmo seja somado com outro valor, devemos efetuar a conversão para um número de fato, que pode ser inteiro ou real. 



A linguagem JavaScript fornece duas funções diferentes para convertermos de uma string numérica para número, conforme vemos a seguir: 

- **Funções para conversão numérica em JavaScript:** 

- **parseInt(string-numerica);** 

- **parseFloat(string-numerica).** 

A função parseInt() recebe uma string numérica e converte esta string em um número inteiro. Se a conversão não puder ser feita, a função retorna o valor NaN 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>93</mark>** 



(Not a Number); 

A função parseFloat() recebe uma string numérica e converte o valor para um número real. Se a conversão não for bem-sucedida, o retorno da  função é, novamente, o valor NaN. 

**Deve ficar bem claro ao aluno que esta conversão só é necessária quando estamos lidando com o operador matemático da soma (+). Para quaisquer outros operadores matemáticos, a conversão numérica é feita, automaticamente, pelo JavaScript, dispensando o uso de parseInt e parseFloat.** 

A seguir, você confere um pequeno trecho de código, sendo composto dos seguintes arquivos: 



Uma página html ( **trata-numeros.html** ) com dois campos para o usuário digitar o primeiro número e o segundo número, em um formulário; 



Um script em JavaScript ( **trata-numeros.js** ) mostrando como receber estas strings numéricas do formulário, como convertê-los para número e como efetuar a soma correta destes dois valores. 

<mark>O conteúdo do arquivo</mark> **<mark>trata-numeros.html</mark>** <mark>:</mark> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>94</mark>** 



###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR"> <head> <meta charset="UTF-8"> <meta name="viewport" content="width=device-width, initial-scale=1.0"> <title> Tratamento de números em JavaScript </title> </head> <body> <h1> Conversão de valores numéricos oriundos de um formulário em JavaScript </h1> <p> Lembre-se de que esta operação é necessária somente quando queremos somar dois ou mais valores utilizando o operador de adição (+) dentro do JavaScript. </p> <form> <label> Digite um número inteiro qualquer: </label> <input type="number" id="numero1"> <br> <br> <label> Digite um número real qualquer: </label> <input type="number" id="numero2"> <br> <br> <button type="button" id="botao"> Converter os valores e mostrar sua soma </button> </form> <br> <!--tag que será acessada pelo JavaScript para exibir o resultado correto da soma dos dois valores--> <p id="mostra-soma"></p> <script src="trata-numeros.js"></script> </body> 

O código acima não apresenta novidades. Tudo utilizado aqui já foi visto anteriormente: temos dois controles de formulário para receber um número inteiro e um número real e  temos um botão, que irá disparar o evento clique. Ao ser disparado, o evento chamará uma função, que criamos dentro do script, para 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>95</mark>** 



acessar os valores digitados no formulário, convertê-los em números, fazer a soma e mostrar esta soma dentro do parágrafo, que inserimos após o formulário. Todos os elementos de interesse do JavaScript estão identificados por um id. 

Em seguida, temos o arquivo **trata-numeros.js** : 

###### **<mark></> Código na área</mark>** 

//implementando a função que é chamada assim que disparamos o evento clique sobre o botão do formulário function somarNumeros() { //acessar as duas caixas numéricas do formulário let objCaixa1 = document.getElementById("numero1"); let objCaixa2 = document.getElementById("numero2"); //receber a string fornecida em cada caixa do formulário e guardá-la em uma variável.Note o uso da propriedade value, que acessa qualquer coisa que o usuário digitar em uma caixa de formulário e armazena o que foi digitado nas duas variáveis let numero1 = objCaixa1.value; let numero2 = objCaixa2.value; //dentro das variáveis acima temos strings, não números. Se pedirmos ao JavaScript para somar os dois valores, o que ele fará, agora, é justapor (concatenar) os dígitos. Antes, devemos converter as strings para um inteiro e um número real numero1 = parseInt(numero1); numero2 = parseFloat(numero2); let soma = numero1 + numero2; //acessamos o parágrafo vazio, na página web, para colocar, dentro dele, o valor da soma, usando a propriedade innerHTML let objParag = document.getElementById("mostra-soma"); objParag.innerHTML = "Valor da soma dos dois números = " + soma; } //acessar e criar o objeto botão, associando, a ele, o evento click, e chamando uma função para tratar o números oriundos do formulário let objBotao = document.getElementById("botao"); objBotao.addEventListener("click", somarNumeros); 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>96</mark>** 



O código desse arquivo não apresenta maiores dificuldades e está fartamente comentado, para não deixar nenhuma dúvida sobre o que o JavaScript está fazendo dentro da função _somarNumeros_ . 

**É muito importante notar que, dentro da função, antes de executar a soma dos dois valores, precisamos converter estas strings para números. Isso foi feito usando-se os comandos parseInt() e parseFloat(), para lidar com inteiros e reais, respectivamente.** 

Para cada objeto criado, que representa as duas caixas numéricas no formulário, usamos a propriedade **_<u><mark>value</mark></u>_** <u><mark>,</mark></u> a fim de que o texto digitado em cada uma delas fosse guardado nas variáveis numero1 e numero2. 

No final, depois de a soma feita, o JavaScript acessou o parágrafo na página web e, por meio da propriedade _innerHTML_ , inseriu o valor da soma dentro do parágrafo, para ser exibida pelo navegador. 

#### **01 Salve os arquivos** 

Sugere-se que o aluno copie estes arquivos e os salve em seu computador, a fim de executar o código mostrado e acompanhar o resultado. 

#### **02 Modifique o script** 

Também, solicita-se que o aluno modifique o script JavaScript e apague as duas linhas onde usamos os comandos parseInt e parseFloat, salve em seu computador e execute, novamente, os arquivos modificados, para perceber, na prática o efeito dos comandos apresentados. 

Bem, ao chegar até aqui, você observou que entramos em contato com muitos aspectos novos e interessantes da linguagem. Que tal colocarmos todos esses 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>97</mark>** 



<mark>recursos em uso, de forma prática? É isso que faremos no tópico a seguir. Vamos lá?</mark> 

## **19. Validando campos de formulário com JavaScript** 

Podemos utilizar grande parte das características da linguagem, vistas anteriormente, para criarmos uma camada de segurança adicional ao funcionamento de nossa aplicação web. Os dados que o usuário fornece ao servidor devem ser, sempre, os mais precisos e consistentes possíveis. 

**Caso contrário, a aplicação pode fornecer soluções incorretas. É nesta situação que podemos utilizar o JavaScript para testar se os campos de um formulário estão sendo abastecidos com os valores apropriados.** 

No exemplo a seguir, teremos um formulário simplificado, no qual solicitamos o nome e a idade do usuário. Nesse contexto, é muito importante que, antes que os dados sejam submetidos ao servidor, possamos garantir que: 

- O campo solicitando o nome do usuário não esteja vazio; 

- O campo solicitando a idade do usuário não esteja vazio; 

- O campo da idade seja um número inteiro; 

- O campo da idade não seja um número negativo. 

Essas operações definem o que chamamos de _crítica_ de dados e são fundamentais para a execução correta de uma aplicação web. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>98</mark>** 



### **Validação de formulários - estrutura dos dados de entrada** 

Conforme citamos anteriormente, o formulário será composto de dois campos, para validação. 

O código do formulário é mostrado a seguir, no arquivo **<u><mark>valida-form.html</mark></u>** <u><mark>.</mark></u> 

###### **<mark></> Código na área</mark>** 

<!DOCTYPE html> <html lang="pt-BR" > <head> <meta charset ="UTF-8" > <meta name="viewport" content ="width=device-width, initial-scale=1.0" > <title> JavaScript </title> <link rel="stylesheet" href="valida-form.css" > </head> <body> <h1> Validação de campos de formulário com JavaScript </h1> <form> <fieldset> <legend> Vamos validar os dados do usuário? </legend> <label class="alinha" > Insira o nome do usuário: </label> <input type="text" id="nome" autofocus placeholder ="Seu nome aqui..." > <br> <label class="alinha" > Insira a idade do usuário: </label> <input type="number" id="idade" min="0" max="200"> <br> <button type="button" id="botao" > Validar campos </button> </fieldset> </form> <script src="valida-form.js" ></script> </body> </html> 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>99</mark>** 



Conforme o que foi visto na UC do semestre passado, Desenvolvimento Web I, não há nenhuma novidade nos elementos deste formulário. Apenas chamamos a atenção do aluno para os atributos id de cada caixa de dados e do elemento botão. 

Sem esses atributos, o JavaScript não consegue acessar os dados e, automaticamente, fica impossibilidade de testar a consistência das informações fornecidas. Vamos dar uma passada rápida na folha de estilos usada para formatar o formulário anterior. Confira o código seguinte! 

### **Validação de formulários - folha de estilos CSS** 

Apenas para não deixarmos passar em branco, apresentaremos, na sequência, uma folha de estilos básica com as principais propriedades do CSS para formatação do formulário. Não há necessidade de entrarmos em maiores detalhes em relação às suas linhas de código, haja vista que isso está fartamente comentado dentro do próprio arquivo. Além disso, o que utilizamos aqui já foi visto na segunda parte do conteúdo da UC Desenvolvimento Web I, do semestre anterior. Confira o conteúdo do arquivo **<u><mark>valida-form.css</mark></u>** <u><mark>.</mark></u> 

###### **<mark></> Código na área</mark>** 

/*importando uma fonte personalizada do Google Fonts*/ @import url('https://fonts.googleapis.com/css2?family=Agdasima&display=swap'); body { margin: 0; font-family: Agdasima; /*indicando o nome da fonte personalizada para toda a página*/ } /*formatando o título da página web*/ h1 { margin: 0; /*zerar margens, para a caixa do cabeçalho subir e encostar no topo da página*/ border-bottom: 1px solid #507687; /*valores para definir uma borda*/ background-color: #B8001F; /*cor de fundo da caixa do título*/ 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>100</mark>** 



text-align: center; /*centralizar texto na horizontal*/ color: white; /*cor da fonte*/ margin-bottom: 40px; /*empurra o restante do formulário para baixo*/ } fieldset { width: 50%;  /*define uma largura para o formulário*/ border: 1px solid #B8001F;    /*define a borda ao redor do formulário*/ background-color: rgb(252, 250, 238); /*define uma cor de fundo para o formulário*/ margin: auto; /*centraliza o formulário na página web*/ border-radius: 10px;  /*arredonda os cantos da caixa do formulário*/ box-shadow: 5px 5px 5px rgb(56, 75, 112);  /*define uma sombra ao redor do formulário*/ padding-left: 30px; /*afasta o texto da borda interna esquerda do formulário*/ } /*aqui, usamos a class alinha, dos labels, para alinhá-los às caixas de dados no formulário*/ label.alinha { width: 150px; text-align: right; margin-top: 15px; display: inline-block; } /*usando seletor de atributos para aumentar a largura da caixa com o nome do usuário*/ input[id="nome"] { width: 350px; } /*formatando o botão no formulário*/ button { font-family: Agdasima; font-size: 20px;  /*aumenta o tamanho da fonte*/ margin: auto;     /*centraliza o botão no formulário*/ margin-top: 20px; display: block;   /*centraliza o botão no formulário*/ } 

Na sequência, você confere o aspecto visual do formulário criado, utilizando-se as propriedades da folha de estilos anterior: 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>101</mark>** 





<mark>Fonte: Elaborada pelo autor (2024).</mark> 

Finalmente, falta a lógica, dada pelo JavaScript, que permite fazer a validação destes campos de dados. Vamos conferir o código criado e entender os principais comandos da linguagem que se encarregam desta validação. 

### **Validação de formulários - crítica dos dados com JavaScript** 

- Validar o campo pedindo  o nome do usupário, para que ele não fique vazio; 

- Validar o  campo solicitando a idade do usuário, para que ele não esteja vazio; 

- Verificar se o valor da idade é um número inteiro; 

- Verificar se o valor da idade não é um número negativo. 

<mark>Conf</mark> i <mark>ra, na continuação, o código do arquivo</mark> **<u><mark>valida-form.js</mark></u>** <u><mark>.</mark></u> 

###### **<mark></> Código na área</mark>** 

//declarar o cabeçalho e corpo da função de validação function validarCampos() { //acessar os dois obejtos de caixa de dados do formulário let objCaixaNome  = document.getElementById("nome"); let objCaixaIdade = document.getElementById("idade"); 

//criar duas variáveis e guardar nelas o que o usuário digita em cada campo. Usamos a propriedade value aqui let nome  = objCaixaNome.value; let idade = objCaixaIdade.value; 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>102</mark>** 



//testando se a variável nome não está vazia. A primeira coisa a se fazer é remover qualquer espaço em branco. Aqui, usamos a variável nome como se fosse um objeto, e invocamos o método que toda variável string pode oferecer, que é o método trim(). Ele remove espaços em branco antes do primeiro caracter válido e após o último caracter válido, diferente de branco nome = nome.trim(); //Agora,  usamos a propriedade length no objeto nome. Esta propriedade conta o número de caracteres dentro da variável if(nome.length == 0) { //caixa vazia alert("Erro no preenchimento dos dados do formulário: o campo nome não pode ficar vazio!"); } //o próximo teste implica em fazer com que o JavaScript não permita que a idade fique vazia, e que ela seja um número inteiro e maior que zero. Utilizamos a função parseInt() para, inicialmente, converter a string para número. A seguir, mandamos o JavaScript comparar os dois valores: o original, vindo do formulário, e o convertido, após usar parseInt(). Se estes dois valores não forem iguais, isso indica que, após a tentativa de conversão com parseInt(), o valor original mudou e, portanto, ele não era um inteiro. Finalmente, completamos a condição lógica dupla perguntando ao JavaScript se o valor convertido é menor que zero, valor considerado inválido também idadeConvertida = parseInt(idade); if(idadeConvertida != idade || idade < 0) { //tem erro alert("Erro no preenchimento dos dados do formulário: a idade deve ser um inteiro maior ou igual a zero!"); } } //acessar o botão let objBotao = document.getElementById("botao"); //disparar o evento sobre o botão e chamar a função de validação, a ser criada por nós objBotao.addEventListener("click", validarCampos); 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>103</mark>** 



Vamos a uma breve explicação dos comandos da linguagem JavaScript no código anterior. Começando pelo final deste arquivo, temos as duas linhas de comando que você já conhece e que executam as seguintes funções: 



- Criam o objeto que representa o botão do formulário; 

- ● Associa o evento _click_ ao botão e dispara a execução dos comandos dentro da rotina _validarCampos_ . 

Agora, passamos a analisar os comandos dentro da função _validarCampos()_ . A maioria deles já não representa nenhuma novidade, pois nós os estudamos em seções anteriores deste material. 

Criamos, inicialmente, os dois objetos JavaScript que representam a caixa de nome e a caixa de idade do usuário, por meio do seu id, no formulário. Depois, criamos duas variáveis simples que armazenarão, dentro delas, o nome e a idade digitados pelo usuário no formulário. Para isso, utilizamos a propriedade _value_ associada a cada um dos dois objetos. 

O próximo passo dessa validação é eliminar quaisquer espaços em branco, antes do primeiro caracter válido, e após o último caracter válido, do nome do usuário. Isso é feito utilizando-se o método _trim()_ sobre a variável nome, que é transformada automaticamente pelo JavaScript em um objeto String, permitindo a invocação de diferentes métodos e propriedades relacionadas a tratamento de strings na linguagem. O método _trim()_ é um deles. 



**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>104</mark>** 



A outra propriedade de interesse aqui associada a objetos String é a propriedade _length_ , que sempre retorna o número de caracteres do objeto String sobre o qual a propriedade foi utilizada. Nessa situação, _nome.length_ retorna o número de caracteres dentro da variável _nome_ . Testamos se esse valor retornado é igual a zero, que é um caso de erro. Se isso ocorrer, o JavaScript mostra um alerta informando o erro. 

A última etapa do teste consiste em verificar se o que o JavaScript recebeu do formulário, no campo idade, é um número inteiro maior ou igual a zero. 

###### **Converter a string** 

O procedimento consiste, inicialmente, em obrigar o JavaScript a converter a string recebida do formulário em um número inteiro, por meio da função _parseInt()_ . Este procedimento você já aprendeu em tópicos anteriores. 

###### **Variável** 

O resultado da conversão é colocado, pelo nosso código, em uma nova variável que, aqui, chamamos de _idadeConvertida_ . 

###### **Comparação** 

Ao final, solicitamos ao JavaScript que compare o conteúdo da variável original _idade_ (que continha uma string numérica ou outro dado qualquer) com o conteúdo da variável _idadeConvertida_ . 

###### **Resultado** 

Se ambos os conteúdos forem iguais, é um sinal claro de que o _parseInt()_ não alterou a string inicial e, portanto, o usuário forneceu um número inteiro no formulário (mesmo sendo negativo). 

Lembre-se de que a função parseInt() retorna o valor **_NaN_** - Not a Number - se a conversão para um inteiro falhar. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>105</mark>** 



**Se o conteúdo das duas variáveis for diferente (em idadeCovertida teremos NaN), isso quer dizer que a função parseInt() não conseguiu validar a string e, portanto, não é um dado válido para a idade. A última parte do teste, após o operador condicional OR (||), é usada para barrar qualquer inteiro negativo.** 

Ao executar o teste e fornecer os dados no formulário, o JavaScript mostra uma janela flutuante indicando o erro ocorrido na crítica dos dados. 

Se, após o clique no botão do formulário, nada aparecer na página web, isso significa que os dados estão corretos e já podem ser submetidos ao servidor de nossa aplicação. 

Acompanhe com atenção o questionamento seguinte: 



**Em se tratando de manipulação de strings na linguagem JavaScript, podemos apenas retirar espaços em branco e contar número de caracteres?** 

Absolutamente não! A linguagem JavaScript oferece uma infinidade de propriedades e métodos que você pode utilizar, em seu código, para executar as mais variadas operações sobre strings. Na sequência, você pode consultar uma lista destes métodos e propriedades. 

<mark>Manipulando strings em JavaScript:</mark> **Acesse** 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>106</mark>** 



## **<mark>Finalizando</mark>** 

Ao chegarmos até aqui, percebemos que já percorremos um longo caminho em nosso aprendizado e que já dispomos, neste momento, de uma vasta quantidade de recursos que podemos utilizar em nossa aplicação web. 

Na primeira UC, Desenvolvimento Web I, adquirimos conhecimento sobre a estrutura básica de uma aplicação web, criando a interface gráfica da aplicação, e desenvolvendo código do lado do cliente, por meio do uso de linguagens como HTML, CSS e JavaScript. 

Em uma segunda etapa, nesta UC, Desenvolvimento Web II, apresentamos a outra “ponta” da estrutura cliente-servidor, com desenvolvimento de código do lado do servidor. 

Você aprendeu os elementos básicos de uma nova linguagem de programação – o PHP – e várias formas de se utilizar esta linguagem, por exemplo, integrando-a com acesso a banco de dados, especificamente, o SGBD MySQL. 

Finalmente, retornamos ao JavaScript, e mergulhamos fundo em aspectos bem mais complexos da linguagem, e igualmente poderosos: orientação a objetos, funções, eventos, tratamento de erros, o DOM, validação de dados, tratamento de strings etc. 

Tudo isso permitiu que você aprendesse novas técnicas acerca do desenvolvimento web e chegasse a um novo patamar, preparando-se para aplicar todo esse conhecimento em um ambiente institucional. 

Mas as coisas não param por aí: podemos dar um passo além e agregar, ao nosso aprendizado, novas tecnologias, que trarão ainda mais qualidade, eficiência e profissionalismo à nossa aplicação web. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>107</mark>** 



Por exemplo: você já ouviu falar em comunicação assíncrona cliente-servidor? Já sabe o que queremos dizer quando indicamos que nossa aplicação irá consumir ou fornecer dados para outra aplicação, por meio de uma API? Você faz ideia do que representa e em que implica o termo JSON? Pois bem! Tudo isso e muito mais está à nossa espera na próxima unidade curricular! Todos firmes para continuar? Então, vamos lá e nos vemos na próxima UC, Desenvolvimento Web III. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>108</mark>** 



## **<mark>Referências</mark>** 

DAMINELLI, Herval. **Desenvolvimento de aplicações para web, com banco de dados, programação orientada a objetos, PHP, CSS, HTML e JavaScript** . Florianópolis: IFSC Câmpus Florianópolis, 2024. Disponível em: <u><mark>https://hdam.pro.br/.</mark></u> Acesso em: 8 nov. 2024. 

FLANAGAN, David. **JavaScript:** o guia definitivo. 6. ed. Porto Alegre: Bookman, 2013. 

SKLAR, David. **Aprendendo PHP:** introdução amigável à linguagem mais popular da web. São Paulo: Novatec, 2016. 

W3C. **JavaScript tutorial** . 2024. Disponível em: <u><mark>https://www.w3schools.com/js.</mark></u> Acesso em: 8 nov. 2024. 

W3C. **MySQL tutorial** . 2024. Disponível em: <u><mark>https://www.w3schools.com/MySQL/default.asp.</mark></u> Acesso em: 8 nov. 2024. 

W3C. **PHP tutorial** . 2024. Disponível em: <u><mark>https://www.w3schools.com/php.</mark></u> Acesso em: 8 nov. 2024. 

**<mark>DESENVOLVIMENTO WEB II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>109</mark>** 





