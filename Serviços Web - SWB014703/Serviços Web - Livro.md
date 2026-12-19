

## **<mark>Serviços Web</mark>** 

**CURSO TÉCNICO EM INFORMÁTICA PARA INTERNET** 





## **<mark>CRÉDITOS</mark>** 

**Equipe IFSC - Santa Catarina Professor** 

Marcos André Pisching 

**Equipe Designa Design Instrucional Coordenação de Projeto** 

Cíntia Costa 

Ester Konig 

**Coordenação Design Instrucional** 

Emily Mercuri 

**Design Instrucional** 

Fernanda Goulart 

Claudete Maria Cossa 

**Design Gráfico** 

Wandrey Matheus 

**Revisão ortográfica** 

Priscila Verçosa 

**Este trabalho está licenciado sob CC BY-NC 4.0** 



**Serviços Web -** Curso Técnico em Informática para Internet 



## **<mark>Ficha catalográf</mark> i** **<mark>ca</mark>** 

**<mark>Serviços Web -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Apresentação</mark>** 

Nos últimos anos, os **serviços web** tornaram-se a espinha dorsal de muitos sistemas modernos de software, permitindo a integração e comunicação entre aplicações distintas, independentemente de suas linguagens de programação ou plataformas, isto é, sistemas integrados desenvolvidos por diferentes linguagens de programação. 

**Com o avanço da internet e a necessidade crescente de comunicação entre dispositivos e sistemas, os serviços web surgiram como uma solução fundamental para fornecer interações rápidas, seguras e escaláveis.** 

Neste conteúdo, será possível explorar detalhadamente o conceito de serviços web e como eles desempenham um papel crucial na comunicação entre aplicações através da web. Serão abordadas as arquiteturas **Service-Oriented Architecture** (SOA) e Representational State Transfer (REST), com foco nas diferenças entre essas abordagens, as características de cada uma e seus principais usos no mercado. 

Você poderá utilizar o **Spring Boot** , um framework Java amplamente utilizado para a criação de serviços web robustos e eficientes, como base para exemplos práticos. Cada capítulo é dedicado a um aspecto essencial dos serviços web, garantindo que você adquira tanto conhecimento teórico quanto habilidades práticas. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



**Atenção! Todos os projetos desenvolvidos durante os estudos desta UC estão disponíveis no** **<u><mark>GitHub.</mark></u> Neste espaço você vai encontrar também algumas documentações e projetos complementares, como é o caso do** **<u><mark>Wiki.</mark></u>** 

#### <mark>Objetivos</mark> 

- Compreender conceitos e aplicações de serviços web. 

- Desenvolver soluções de software server-side que possam ser consumidas por diferentes aplicações (desktop, web, embarcados e/ou dispositivos móveis). 

● Capacitar os estudantes a implementar serviços que envolvam a comunicação cliente/servidor, o uso adequado de protocolos, bem como fazer uso de notações de dados para a troca de mensagens (por exemplo, XML ou JSON). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



<!-- Start of picture text -->
Fundamentos de serviços web e APIs de serviço 3<br><!-- End of picture text -->



## **<mark>SUMÁRIO</mark>** 



|Fundamentos de serviços web e APIs de serviço|**3**|
|---|---|
|Implementação de serviços|**24**|
|Persistência de dados|**73**|
|Otimização do projeto|**210**|
|Documentação com swagger|**251**|
|Segurança|**259**|
|Consumindo API REST|**264**|
|Distribuição e implantação|**269**|
|Finalizando|**278**|
|Referências|**280**|



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **Fundamentos de serviços web e APIs de serviço** 

Os serviços web ( _web services_ ) são componentes essenciais na construção de aplicações distribuídas na internet. Eles permitem que diferentes sistemas se comuniquem, independentemente das plataformas, linguagens de programação ou arquiteturas em que estão implementados. Essa capacidade de comunicação, que faz parte dos sistemas computacionais distribuídos, é especialmente importante no contexto moderno de desenvolvimento de software, em que a interoperabilidade, escalabilidade, confiabilidade e segurança entre sistemas é uma exigência crítica. 



De forma simplificada, um serviço web expõe funcionalidades ou dados por meio de protocolos padronizados, possibilitando que diferentes aplicações acessem essas funcionalidades por meio da internet ou redes internas. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**3** 



Para o usuário final, o serviço deve ser executado de modo transparente, ou seja, dificilmente ele saberá que um serviço web foi chamado para resolver um processo em resposta a uma requisição. Vale ressaltar que um serviço web é implementado de programador para programador, em outras palavras, um programador desenvolve um componente de software que vai ser integrado a outro, porém, o usuário final dificilmente perceberá que um serviço foi utilizado como parte da solução de um projeto. 

**Quantas vezes você já fez uma busca de endereço por Código de Endereçamento Postal (CEP) em uma página de** **_e-commerce_ para realizar seu cadastro ou definir o endereço de entrega de suas compras on-line?** 

Já deve ter notado que muitos sites incorporam esse serviço, que parece ser algo implementado para aquela página específica. Mas, normalmente, essa requisição se caracteriza como um serviço web, em que uma empresa parceira desenvolve e controla toda a base de dados de CEP (endereço, bairro, cidade e estado) e fornece serviços apropriados para a realização de pesquisas de CEP, ou seja, ela é especializada no assunto. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**4** 





Do contrário, se as empresas que necessitam desse controle fizessem a sua própria implementação, teriam de estar preocupadas em manter cada atualização de CEP e endereços para tornar sua base de dados atualizada e compatível. Contar com uma empresa terceirizada que forneça o **serviço especializado** acaba sendo vantajoso, pois deixamos de nos preocupar com detalhes que outra empresa já cuida e oferece garantias da entrega do serviço. Desta forma, é possível colocar o foco das atenções e os esforços na solução de problemas específicos em novas soluções. 



Aproveite para experimentar a substituição do número que está no endereço por um CEP de seu conhecimento. Para isso, clique em um dos botões a seguir: **Json Xml** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**5** 



Faça o seu experimento nos navegadores **Firefox** e **Edge** , pois eles apresentam os dados em um formato mais apropriado e legível. 



Mas não deixe de experimentar no **Chrome** , e se for do seu interesse ter um resultado similar a outros navegadores, basta instalar as extensões <mark>JSON Viewer</mark> e <mark>XML Tree</mark> para **Chrome** . **JSON Viewer.** 

Esse é um serviço de consulta de CEP disponível na forma de Serviço Web oferecido pela <u><mark>ViaCEP q</mark></u> ue em uma requisição pela URL do navegador recebe um CEP como entrada e retorna dados associados, como endereço, bairro, cidade e estado. 

A requisição se dá por meio de uma API ( _Application Program Interface_ ), na qual o **Serviço Web** , que é executado em servidor de aplicação web processa a solicitação em tempo real, consultando uma base de dados ou se conectando a serviços externos. 

A resposta é normalmente fornecida no formato **JSON** ou **XML** , que são formas de representação de dados, possibilitando a integração com outras aplicações, como _e-commerces_ ou plataformas de logística, para automatizar o preenchimento de endereços. 

A seguir você verá os resultados da pesquisa nos dois formatos. Os dados da resposta da requisição estão em um formato bruto de dados que, de certa forma, não é a forma mais apropriada para apresentar para o usuário final. Para tornar a apresentação mais amigável, será necessário o tratamento de dados na sua linguagem favorita para a implementação do _front-end_ . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**6** 



Resultado em formato <u><mark>JSON</mark></u> da requisição. 

###### **<mark></> Código na área</mark>** 

{ "cep": "88015-640", "logradouro": "Rua Duarte Schutel", "complemento": "", "unidade": "", "bairro": "Centro", "localidade": "Florianópolis", "uf": "SC", "estado": "Santa Catarina", "regiao": "Sul", "ibge": "4205407", "gia": "", "ddd": "48", "siafi": "8105" } 

E, no próximo código, veremos a resposta da requisição em formato **XML** . 

Resultado em formato <u><mark>XML</mark></u> da requisição. 

###### **<mark></> Código na área</mark>** 

**<xmlcep> <cep>88020-300</cep> <logradouro>Avenida Mauro Ramos</logradouro> <complemento>de 2 a 1054 - lado par</complemento> <unidade/> <bairro>Centro</bairro>** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**7** 





**<localidade>Florianópolis</localidade> <uf>SC</uf> <estado>Santa Catarina</estado> <regiao>Sul</regiao> <ibge>4205407</ibge> <gia/> <ddd>48</ddd> <siafi>8105</siafi> </xmlcep>** 

É possível observar que ambas as respostas não são adequadas para apresentar ao usuário final, por isso, necessitamos entrar com o tratamento da resposta para apresentar em um formato mais adequado, isto é, a linguagem de nossa escolha precisa oferecer recursos para interpretar os formatos **JSON** ou **XML** . 



Não se preocupe ainda com os detalhes da requisição e do formato da resposta em **JSON** ou **XML** que você viu, pois estudaremos esses assuntos ao longo do curso. 

Para fins de demonstração, as duas figuras a seguir mostram uma aplicação HTML/JavaScript com a interação do usuário. O usuário informa um CEP, e a aplicação retorna os detalhes do CEP. Em outras palavras, em segundo plano (background) a aplicação faz uma requisição a API ViaCEP e retorna uma resposta **JSON** , que será formatada em HTML para exibir o conteúdo ao usuário final. 

A primeira figura é uma aplicação simples sem muita formatação CSS. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**8** 





Figura - Aplicação HTML/JavaScript para consumir a API ViaCEP 

Fonte: Elaborada pelo autor (2024). 



<!-- Start of picture text -->
Acesse o projeto  buscacep-web-02  no Github.<br><!-- End of picture text -->

A segunda figura apresenta a aplicação com a aplicação do framework Bootstrap. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**9** 





Figura - Aplicação HTML/JavaScript com Bootstrap para consumir a API ViaCEP 

Fonte: Elaborada pelo autor (2024). 



<!-- Start of picture text -->
Acesse o projeto  buscacep-web-03  no Github.<br><!-- End of picture text -->

É bom deixar claro que alguns serviços disponíveis podem ser **gratuitos** , mas tantos outros podem ser **tarifados** . 

Nesta introdução, já deu para perceber que Serviços Web envolve uma série de conceitos que precisam ser estudados. Por exemplo, a requisição de um endereço por meio do CEP que você fez a **API ViaCEP** , foi uma ação de **consumir** uma API de um serviço Web. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**10** 



Mas, afinal, o que são serviços web e API? Como faremos a implementação de API? Como podemos publicá-la para que possam ser consumidas? Esses e tantos outros assuntos serão tratados nos tópicos de estudo seguintes. 

#### **Conceitos importantes em Serviços Web** 

Nesta seção, você poderá explorar o conceito de **Serviços** , começando pelo seu significado literal, passando para os Serviços Web e como eles desempenham um papel crucial na integração de sistemas. Abordaremos também as **APIs** e sua relação com os Serviços Web, com destaque para as **APIs REST** , que seguem princípios de simplicidade e eficiência no design de interfaces entre sistemas. Finalmente, introduziremos o **Spring** , um framework amplamente utilizado para a construção de aplicações Java, e como o **Spring Boot** facilita a implementação de **APIs REST** de forma ágil e escalável. 

###### **<mark>Serviços</mark>** 

No sentido literal da palavra, um serviço é: 

**“Ação ou efeito de servir, de ser útil ou de oferecer auxílio e ajuda, geralmente prestando algum tipo de trabalho. Maneira através da qual um trabalho é realizado.” (Dicionário Online de Português, 2024).** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**11** 



No sentido amplo da palavra, um **serviço** é qualquer atividade, tarefa ou conjunto de ações realizadas para atender a uma necessidade ou demanda de alguém. Diferentemente de produtos tangíveis, os serviços são intangíveis e podem incluir desde suporte técnico, atendimento ao cliente, transporte, até a realização de consultas e manutenção. Eles são fornecidos por uma pessoa, organização ou sistema para criar valor, resolver problemas ou facilitar a vida de quem os utiliza. 

###### **<mark>Mas e serviço web, o que é?</mark>** 

**Deu bug?** 

###### **<mark>Serviços Web</mark>** 

Em serviços web, um **serviço** é uma funcionalidade ou recurso disponibilizado via rede (geralmente a internet) que pode ser acessado por outras aplicações ou sistemas. Ele executa uma tarefa específica, como fornecer dados, realizar operações, ou processar informações, e é geralmente consumido por APIs. Esses serviços são acessados por meio de protocolos como HTTP, SOAP, ou REST, permitindo a comunicação entre diferentes sistemas, independentemente da tecnologia utilizada em cada um. 

Serviços web também são utilizados para a **integração de sistemas** , e neste contexto, permitem que diferentes aplicações, muitas vezes desenvolvidas em plataformas e linguagens distintas, se comuniquem e troquem informações de forma padronizada via internet ou redes internas. Eles são fundamentais para integrar sistemas de empresas, como ERPs, CRMs e outros, automatizando processos e compartilhando dados em tempo real. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**12** 





As aplicações que consomem serviços web podem ser desenvolvidas em qualquer linguagem de programação ou plataforma e, por fim, integradas em um sistema que se comunica por algum tipo de representação de dados unificado. 

A figura a seguir ilustra essa prática. 



Figura - Web Services sendo consumido por diferentes aplicações implementadas em Linguagens de Programação diferentes. 

Fonte: ttmind, 2018, on-line. 

Da mesma forma, aplicações desenvolvidas em diferentes linguagens podem ser providas na forma de serviços. Por exemplo, em um **sistema de vendas** , as entidades envolvidas podem incluir: 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**13** 



##### **01 Sistema de Vendas (Frontend)** 

Responsável pela interface que os usuários usam para realizar compras, como um site ou app de e-commerce. 

###### **Sistema de Pagamentos** 

##### **02** 

Um serviço externo que processa transações financeiras, como um gateway de pagamento (PayPal, Stripe). 

**03** 

**Sistema de geração de notas fiscais integrado com Receita Federal** 

Um **sistema de geração de notas fiscais** integrado com a **Receita Federal** permite que empresas emitam **Notas Fiscais Eletrônicas (NF-e)** de forma automática e enviem os dados diretamente para os sistemas da Receita. 

###### **Sistema de estoque** 

##### **04** 

Um serviço que gerencia e atualiza a disponibilidade de produtos, podendo ser uma aplicação separada que mantém a sincronização com o estoque físico. 

**05** 

###### **Sistema de entregas e logística** 

Um serviço responsável por gerenciar a logística e rastreamento de pedidos. 

Veja agora a figura de um sistema de vendas. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**14** 





Figura - Portal Web para um sistema de vendas interagindo com diversos serviços web Fonte: Elaborada pelo autor (2024). 

No sistema de geração de notas integrado à Receita Federal, por exemplo, a integração é feita por meio de serviços web, em que: 



<!-- Start of picture text -->
1 O sistema de vendas ou ERP da empresa gera a<br>nota fiscal.<br>2 Valida os dados.<br>E envia para a Receita.<br>3<br><!-- End of picture text -->

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**15** 





<!-- Start of picture text -->
A Receita retorna uma conf i rmação de<br>4<br>autorização.<br><!-- End of picture text -->

Esse processo garante que as notas estejam em conformidade com as regulamentações fiscais e facilita a fiscalização e registro de tributos. 

Esses sistemas, integrados via serviços web (REST ou SOAP, por exemplo), podem compartilhar dados como informações de produtos, status de pedidos e dados de pagamento de forma automatizada e em tempo real. Assim, quando uma compra é feita, todos os sistemas envolvidos podem colaborar instantaneamente, sem a necessidade de intervenções manuais. 

###### **Deu bug?** 

**Comumente se fala em Serviços Web e API, mas o que é API em relação a Serviços Web?** 

###### **<mark>API e serviços web</mark>** 

Uma **API (Application Programming Interface)** em relação a serviços web é um conjunto de definições e protocolos que permite a comunicação entre sistemas, permitindo que eles "conversem" entre si. No contexto de serviços web, podemos chamar então Web API, que especifica como os sistemas podem interagir via rede (normalmente pela internet), definindo operações que podem ser solicitadas, dados 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**16** 



que podem ser enviados e formatos de resposta. 



De certa forma, uma API é um método na Programação Orientada a Objetos, em que precisamos conhecer o nome, quais parâmetros daremos de entrada e o tipo de dado de retorno do método. 

A principal diferença é que serviços web são um tipo específico de API que usa protocolos baseados em web (como HTTP, SOAP, REST) para a comunicação entre sistemas distribuídos. Toda **API de serviço web** é uma API, mas nem toda API precisa ser um serviço web. Por exemplo, uma API pode ser usada internamente dentro de um sistema sem uso da web, enquanto um serviço web sempre envolve comunicação pela web. 

A figura a seguir ilustra a Web API em relação ao serviço web. Note que o serviço é apresentado na forma de API, fazendo uma interface entre a **aplicação cliente** e as **regras de negócio** da aplicação (o **_model_** do projeto, que entre tantas implementações, envolve as classes de domínio e persistência de dados da aplicação). A API, por fim, é exposta por meio do que é chamado de **endpoint** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**17** 





Figura - Endpoints de API para acesso as regras de negócio da aplicação Fonte: <u><mark>Macoratti.net</mark></u> (2024, on-line). 

Um **endpoint** em uma **Web API** é a URL específica que identifica um recurso ou serviço com o qual o cliente pode interagir. É o ponto final de comunicação entre o cliente (usuário ou sistema) e a API, no qual as requisições são enviadas, e as respostas, recebidas. 

Veja a diferença entre os dois: 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**18** 





**A API define o conjunto de regras, métodos e recursos que permitem a comunicação entre sistemas.** 



**O endpoint é um endereço específico dentro dessa API em que uma ação ou operação pode ser executada (por exemplo, /api/users/1 para obter informações sobre um usuário específico).** 

Ou seja, uma API pode ter vários endpoints, cada um para uma funcionalidade ou um recurso diferente. 

Sendo assim, quando uma Web API é exposta, ela pode ser consumida pelos clientes (neste caso, outros sistemas) para chegar até o usuário final na forma de uma aplicação como front-end, por exemplo. A seguir, veja uma ilustração dessa interação. 



Figura - Integração de diferentes API para um portal de agência de viagens 

Fonte: <u><mark>Aévilis Aguiar</mark></u> (2022, on-line). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**19** 



A figura a seguir mostra como uma aplicação exposta por uma Web API funciona em um contexto de aplicação MVC ( _Model-View-Controller_ ). 



Figura - MVC no contexto de aplicações de serviços web 

Fonte: <u><mark>Macoratti.net</mark></u> (2024, on-line). 

Na figura anterior, o client é consumidor da Web API. Em outras palavras, ele interage por meio da **view** (acessos a aplicação), podendo este ser uma aplicação Web, um aplicativo para dispositivos móveis, ou uma aplicação para desktop. O **model** é um objeto que representa os dados em seu aplicativo. Os modelos são representados como classes de negócio (domínio da aplicação) e, entre outras, as classes de persistência de dados. Por fim, o **controller** , é um objeto que manipula solicitações HTTP e cria a resposta HTTP, ele atua como um mediador entre **view** e **model** . 

Desta forma, note que uma Web API usa do protocolo HTTP para a comunicação. Para um exemplo mais claro de consumo de Web API por uma aplicação, a figura a seguir mostra a relação entre as partes para a comunicação entre a aplicação cliente e uma Web API para geração de boletos bancários. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**20** 





Figura - Consumo de uma Web API por uma aplicação web por meio do protocolo HTTP Fonte: <u><mark>boleto.cloud(</mark></u> 2024, on-line). 

Facilmente quando se fala em Web API, ouvimos também os termos API REST (ou REST API). Mas qual é o significado para API REST? Siga em frente para saber. 

###### **<mark>Serviços Web</mark>** 

**REST** ( **_Representational State Transfer_** ), ou **Estado Representacional de** 

**Transferência** , é um estilo arquitetural projetado para sistemas distribuídos, como a Web, que utiliza padrões simples e escaláveis para comunicação entre diferentes sistemas. Foi criado em 2000 

###### **Cyberpedia** 

**REST:** uma arquitetura de software para sistemas distribuídos, é amplamente utilizada para a criação de **APIs REST** . 

por **Roy Fielding** em sua tese de 

doutorado, quando ele definiu os princípios que permitiram a criação de uma arquitetura robusta e eficiente para a comunicação na internet. 

Essas APIs permitem que sistemas distribuídos interajam pela web, utilizando o protocolo HTTP como base. A arquitetura REST é construída em torno de **recursos** , que são identificados por URLs, e opera com os verbos HTTP (GET, POST, PUT, 

DELETE) para manipulação desses recursos. A figura a seguir é uma representação 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**21** 



de comunicação REST usando os verbos HTTP. 

O propósito principal do REST é **servir aplicações em rede** de maneira simples, leve e escalável, ideal para a World Wide Web (WWW). 



Figura - Consumo de uma Web API por uma aplicação Web por meio do protocolo HTTP Fonte: <u><mark>Pradeep Loganathan</mark></u> (2016, on-line). 

Um dos conceitos fundamentais do REST é o uso de **hipermídia** (HATEOAS - _Hypermedia as the Engine of Application State_ ), que significa que a interação entre cliente e servidor não é apenas baseada em operações isoladas, mas também em links que são fornecidos nas respostas da API. Isso permite que o cliente navegue pelos recursos dinamicamente, sem a necessidade de conhecer a estrutura da API previamente. 

###### **Deu bug?** 

**Certamente você deve estar imaginando, mas quem provê Web APIs que podem ser consumidas por nossas aplicações?** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**22** 



Conhecer os parceiros, provedores de Web APIs, é importante. Mas só para ter uma ideia, buscas pela palavra **Developer** e o nome do provedor no seu site de busca preferido, pode ajudar muito. Quer ver exemplos? Pesquise por: 



**“spotify for developers”** 

**<mark>“ifood for developers”</mark>** 

**“mercado livre developers”** 

O tópico a seguir vai tratar de Spring, um ecossistema para o desenvolvimento de aplicações web por meio de Java. 

###### **<mark>Spring</mark>** 

**Spring** é um dos frameworks Java mais populares, voltado para o desenvolvimento de aplicações empresariais robustas e escaláveis. 



**Spring** fornece uma vasta gama de projetos e frameworks, o que o torna um ecossistema no mundo do desenvolvimento Java para sistemas corporativos. Ele fornece uma infraestrutura abrangente para lidar com a injeção de dependências (via Inversion of Control - IoC) e facilita o desenvolvimento modular, promovendo boas práticas de programação. 

**Spring Boot** , por sua vez, é uma extensão do Spring que simplifica a criação de aplicações Spring, eliminando a necessidade de configurações complexas. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**23** 





Ele oferece uma abordagem de "configuração por convenção", permitindo que os desenvolvedores criem rapidamente APIs REST, microsserviços e outras aplicações Java com dependências predefinidas, uso fácil do Maven/Gradle, e servidores embutidos como Tomcat para facilitar o deploy da aplicação 

Você viu até aqui os principais conceitos no entorno de serviços web. É hora de começarmos a nos preocupar com a implementação e o desenvolvimento de API REST. Nos próximos tópicos do estudo, nos dedicamos à implementação de projetos. 

## **Implementação de serviços** 

Esta parte do estudo de Serviços Web é eminentemente prática, e você verá detalhes da implementação utilizando **Spring Boot** . 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**24** 



Quem é Spring Boot? Serão utilizadas as seguintes ferramentas para o 

desenvolvimento de uma aplicação prática: 

1. <u>Java</u> 

2. <u>Spring Tool Suite 4 para Eclipse</u> 

3. <u>Spring Boot</u> 

4. <u>MySQL 8 e MySQL Workbench</u> 

5. <u>Postman</u> 

#### **<mark>Contextualizando o projeto</mark>** 

A seguir, será apresentado o diagrama de classes da UML que representa o domínio do problema que vamos explorar nesse projeto. 



Figura - Diagrama de classes do domínio do problema - parte do sistema de vendas 

Fonte: Elaborada pelo autor (2024). 

Visando uma abordagem ao desenvolvimento de aplicação de API de serviços web, no contexto do sistema de vendas, apenas o controle de Produtos, Estoque e 

Fornecedor serão considerados neste projeto. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**25** 



Baseado no diagrama de classes serão implementados os end-points (pontos de acesso de comunicação da API) para as operações CRUD (Create, Read, Update and Delete) e também para execução de processos de negócio, como exemplo, reposição e retirada de produtos do estoque. 

#### **<mark>IDE para implementação</mark>** 

O projeto será desenvolvido por meio da IDE ( _Integrated Development Environment_ ) **Spring Tool Suite 4** ( **STS** ), também chamada de Spring Tool, ou simplesmente **STS** . O **STS** foi especialmente projetado para o desenvolvimento de aplicações **Spring** , um dos mais populares frameworks Java para construção de aplicações empresariais, incluindo serviços web e microservices. 



A IDE Spring Tool é gratuita e você pode fazer o download clicando no botão. **Acesse** 

Aliás, na página <u><mark>https://spring.io,</mark></u> você irá encontrar muitos recursos e projetos disponíveis no entorno do ecossistema **Spring** . Neste curso, utilizaremos a IDE **Spring Tool 4 for Eclipse** . 

Você deve fazer download do **STS** e descompactar o arquivo em um local do computador de seu conhecimento. Logo que o arquivo for descompactado, você terá o acesso ao arquivo executável da aplicação, no Windows por exemplo, você verá o arquivo da seguinte forma: 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**26** 





Figura - Inicializador da IDE **_SpringToolSuite4_** 

Fonte: Elaborada pelo autor (2024). 

Aqui estão os principais detalhes sobre o **STS** : 

- **<mark>Característica Descrição</mark>** ● O STS é construído sobre o **Eclipse** , uma IDE muito conhecida para o desenvolvimento Java. Ela oferece todas as funcionalidades do Eclipse 

- **<mark>Baseado no Eclipse</mark>** com várias extensões e configurações que facilitam o trabalho com o **Spring Framework** . 

   - Mas também tem distribuição baseada na IDE VSCode e Theia. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**27** 



||A STS  i<br>neces|vem pré-configurada com todas as ferramentas<br>sárias para o**Spring Framework**, incluindo:|
|---|---|---|
||●|**Spring Boot**: suporte total para criar e gerenciar<br>aplicações Spring Boot.|
|**Facilita o Desenvolvimento**|●|**Spring Web**: para construir e depurar serviços|
|**com Spring**||RESTful e aplicações web.|
||●<br>●<br>|**Spring Data**: para integrar com bancos de dados<br>e outros armazenamentos de dados.<br>**Spring Security**: para aplicar autenticação e<br>autorização.<br>|
||Facilit<br>A IDE<br>Sprin<br>i|a o Desenvolvimento com Spring<br>fornece insights ao vivo para desenvolvedores<br>g Boot, como**análises em tempo real**do código,<br>i|
|**Suporte Inteligente ao Spring**|suges   i<br>|tões automáticas de configurações e feedback<br>|
|**Boot**|diret|o dentro da IDE. Isso ajuda a corrigir erros de|
||confi|iguração rapidamente e melhorar a produtividade.|
||O STS<br>facilid<br>|oferece uma interface intuitiva com várias<br>ades, como:<br>|
||●|Assistente para criação de novos projetos Spring|
|**i **||Boot.<br>|
|**Interface Gráfica Amigável**|●|**Gerenciador de dependências**que integra|
|||diretamente com o Maven ou Gradle|
|||,<br>simplificando a inclusão de bibliotecas e<br>frameworks no projeto.<br>i|
|Faça o seu experimento nos n<br>dados em um formato mais ap|avegad<br>ropria<br>●|ores Fir**e**fox e Edge, pois eles apresentam os<br>do e legível.<br>Ferram ntas de depuração e perfilamento para<br>acompanhar o comportamento da aplicação e<br>otimizar o desempenho.|
||A STS   i<br>servi|facilita a configuração e integração com<br>dores de aplicação como**Apache Tomcat**,**Jetty**,|
|**Integração com Servidores e**<br>**Contêineres**|ou ou<br>e test|tros contêineres Java, permitindo o rápido deploy<br>es de aplicações.|



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**28** 



● Inclui recursos de autocompletar, navegação de código e templates de configuração prontos para os diversos módulos do Spring, como Spring MVC, Spring Data, Spring Security etc. **Recursos de Produtividade** ● Oferece uma visualização clara da arquitetura da aplicação, mostrando as relações entre beans e dependências por meio de gráficos. 

Em resumo, o **Spring Tool Suite 4** é uma ferramenta essencial para desenvolvedores Java que trabalham com o **Spring Framework** , facilitando o desenvolvimento de aplicações robustas de maneira mais rápida e eficiente. 

Um projeto **Spring** pode ser desenvolvido por qualquer IDE de sua preferência (VSCode, Eclipse, IntelliJ etc.). 



<!-- Start of picture text -->
Para facilitar a construção de um projeto  Spring<br>em qualquer uma dessas IDEs, você pode utilizar o<br>recurso spring initializr clicando aqui<br>https://start.spring.io/.  Se desejar experimentar, os<br>links a seguir podem ser úteis e servir como guia<br>para criar um projeto com spring initializr:<br>● Primeiro projeto com Spring Boot<br>● Spring Quickstart Guide<br><!-- End of picture text -->

A seguir, você verá como criar um projeto **Spring Boot** com a IDE STS. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**29** 



#### **<mark>Desenvolvendo projeto no STS</mark>** 

Neste tópico, você irá aprender como criar um projeto na IDE STS. Criar um projeto de **Spring** no **Spring Tool Suite 4** é um processo simples, pois a IDE foi projetada para facilitar o desenvolvimento de projetos com recursos do **Spring Framework** . A seguir, veja um passo a passo para criar um projeto usando o **Spring Boot** . 

###### **<mark>Def</mark> i** **<mark>nindo o workspace</mark>** 

Antes de mais nada, você precisa abrir o STS e determinar o _workspace_ de trabalho. 

O workspace é utilizado para: 

###### **Cyberpedia** 

**Workspace:** é o diretório ou espaço no sistema de arquivos no qual todos os projetos e arquivos relacionados ao desenvolvimento são armazenados e organizados. 



**Armazenamento dos projetos:** 

O workspace contém todos os projetos que você está desenvolvendo na IDE. Cada projeto tem sua própria pasta dentro do workspace, na qual seus arquivos, dependências e configurações são mantidos. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**30** 



O workspace também armazena configurações de IDE específicas para o projeto, como preferências de **Configuração e Preferências** compilação, caminho de bibliotecas e configurações de **do Ambiente:** depuração. Isso inclui a maneira como os arquivos são formatados, atalhos de teclado e outras preferências da interface. 

Ele mantém arquivos ocultos, como .metadata e .project, que são usados pelo STS para gerenciar os **<mark>Metadados do Projeto:</mark>** projetos e suas configurações. Esses metadados ajudam a IDE a entender o estado atual de seus projetos, como erros, compilações pendentes ou tarefas em andamento. 

Conforme mostra a figura a seguir, ao abrir o **STS** , será solicitado que você selecione o **_workspace_** . 



Figura - Diálogo do STS para definir o **_workspace_** de desenvolvimento 

Fonte: Elaborada pelo autor (2024). 

Neste momento você pode: 

- Criar um novo workspace para um novo conjunto de projetos. 

- Abrir um workspace existente para continuar trabalhando em projetos que já estavam em desenvolvimento. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**31** 



Para exemplificar o uso/definição de **workspace** , suponha que você está 

trabalhando em dois projetos diferentes: 

1. Um projeto de **API RESTful** usando **Spring Boot** . 

2. Um projeto de **microserviços** com **Spring Cloud** . 

Você pode escolher criar um workspace específico para cada um, como 

workspace-api-rest e workspace-microservices, para separar os dois conjuntos de projetos e facilitar a organização. 

Em resumo, o **workspace no STS** é o local em que seus projetos e preferências de desenvolvimento são armazenados e organizados, facilitando o gerenciamento de múltiplos projetos e configurações em um único ambiente de desenvolvimento. 

###### **<mark>Criando o projeto</mark>** 

Para criar um projeto, após ter definido o **_workspace_** , ao iniciar o **STS** é apresentada a aba **_Package Explorer_** , local no qual você pode escolher a opção **_Create new Spring Starter Project_** . 



Figura - Acesso rápido para criação de um projeto no STS 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**32** 



Opcionalmente você pode criar o projeto da aplicação escolhendo o menu **file > new project** (novo projeto, ou CTRL + N). No diálogo **new project** (figura a seguir), em **wizard** , escolha a opção **Spring Boot > Spring Starter Project** . 



Figura - Wizard para definir o tipo de projeto no STS a ser criado Fonte: Elaborada pelo autor (2024). 

O próximo passo, mostrado na figura a seguir, é definir os parâmetros no spring initializr pelo diálogo **New Spring Starter Project** , local no qual você deverá preencher as informações básicas do projeto: 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**33** 



**Service URL** : é o link para solicitação da criação de um projeto por meio do **spring intializr** , neste caso, https://start.spring.io. 

**<mark>Name:</mark>** <mark>def</mark> i <mark>na o nome do projeto, por exemplo, estoque-api.</mark> 

**<mark>Type:</mark>** <mark>escolha Maven Project (ou Gradle, caso prefra).</mark> i 

**<mark>Packaging:</mark>** <mark>escolha Jar (para criar uma aplicação executável).</mark> 

**<mark>Language</mark>** <mark>: escolha</mark> **<mark>Java</mark>** <mark>.</mark> 

**Java Version** : escolha uma versão de Java estável. Aqui usaremos **17** . 

**Group:** defina o nome do pacote base, por exemplo, br.edu.ifsc.fln.vendas. 

**Artifact** : defina o artefato, que geralmente é o nome do projeto (por exemplo, estoque-api). Como um projeto pode ter diferentes artefatos (módulos), é importante que o nome de cada artefato seja bem definido (por exemplo, estoque-mobile, estoque-aqi, estoque-web etc.). 

**<mark>Version:</mark>** <mark>é a versão do projeto, neste exemplo, 0.0.1-SNAPSHOT.</mark> **Description:** é uma breve descrição do propósito do projeto, neste exemplo: “API para controle de estoque de vendas”. **Package:** o pacote é o local no qual será colocada a classe Java com método main, responsável pela inicialização do projeto **Spring Boot** . Neste exemplo, o pacote será br.edu.ifsc.fln.vendas. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**34** 



Realizada essa configuração, basta pressionar o botão **next** do diálogo para as configurações finais. 

A figura a seguir mostra o formulário preenchido com as informações do projeto que iremos produzir neste livro. 



Figura - Definição dos parâmetros iniciais para construção de um projeto Spring 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**35** 



O próximo diálogo de nome “ **New Spring Starter Project Dependencies** ”, mostrado na figura seguinte, é utilizado para definir a versão do **Spring Boot** e as dependências que serão utilizadas no projeto: 

**Spring Boot Version:** escolha a versão do **Spring Boot** (recomendamos a última versão estável), neste exemplo, 3.3.4. Importante notar que a versão recomendada já está selecionada, mas você pode mudar. Caso queira utilizar alguma versão que não esteja listada, é possível definir a versão de seu interesse posteriormente no arquivo **_pom.xml_** do **_maven_** , o qual detalharemos mais em estudos mais adiante. 

**Available** : são os projetos do ecossistema **Spring** que você pode selecionar para adicionar ao seu projeto. O recurso selecionado nesta coluna é adicionado na coluna **Selected** , e fará parte das dependências do projeto que você está construindo. Neste exemplo, entre tantas disponíveis, por enquanto, usaremos a dependência Spring Web. 

**Selected** : são os recursos selecionados que farão parte do projeto em desenvolvimento 

Observe a próxima figura. 



Figura - Definição da versão do Spring Boot e das dependências dos projetos 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**36** 



Atente-se quando for adicionar as dependências, mas, se esquecer de alguma, não tem problema. 

**Caso você tenha adicionado ou esquecido de adicionar alguma dependência na etapa de criação do projeto, não se preocupe, isso pode ser feito posteriormente no arquivo pom.xml. Faremos isso no decorrer dos estudos!** 

Finalizadas essas configurações, já é possível pressionar o botão **_finish_** , para que o processo de criação do projeto no **STS** seja iniciado. 



O projeto foi construído por meio da IDE STS, no entanto, vale destacar que, ao confirmar a criação, o STS faz acesso ao spring intializr. 

Por meio de uma requisição à initializr, os dados que informamos na configuração do projeto são enviados para a API, que monta o esqueleto do projeto e nos devolve a estrutura básica de uma aplicação Spring que utilizaremos para implementar o projeto no STS com todas as definições iniciais. 

O projeto criado está disponível para download no Git. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**37** 





Acesse o projeto <mark>estoque-ap</mark> no Github. 

Durante a criação do projeto, logo após pressionar o botão **_finish_** , observe a progressão do processo de construção na barra de status inferior direita do **STS** (conforme apresenta a figura seguinte), enquanto essa não estiver concluída, aguarde para iniciar a implementação do seu projeto. 



Figura - Barra de status do STS com o progresso da construção do projeto 

Fonte: Elaborada pelo autor (2024). 

O projeto construído, de nome **estoque-api** , preparado para a implementação de sua **API** , estará pronto e deve apresentar a seguinte estrutura no **STS** (em outra IDE de sua escolha também). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**38** 





Figura - Estrutura do projeto **estoque-api** no **STS** 

Fonte: Elaborada pelo autor (2024). 

Se por algum motivo for apresentado algum sinal de erro ou aviso no nome do projeto na estrutura **maven** logo após a criação do projeto, isso pode ter sido causado por alguma instabilidade ou falta de acesso à **internet** . Neste caso, é necessário verificar sua conexão com a **internet** e fazer uma atualização das dependências necessárias para o projeto, a fim de que o problema possa ser corrigido. Essa tarefa pode ser realizada pressionando o botão direito do mouse sobre o nome do projeto (na aba **Project explorer** à direita da IDE) e selecionando a opção **Maven > Update Project** no menu de contexto (figura a seguir), ou simplesmente pressionando as teclas ALT + F5. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**39** 





Figura - Acessando o recurso **_Update Project_** para atualizar as dependências do projeto 

Fonte: Elaborada pelo autor (2024). 

No diálogo **Update Maven Project** , mostrado na figura a seguir, marque a opção **Force Update of Snapshots/Releases** e pressione o botão **Ok** para iniciar o download e a correção das dependências do projeto. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**40** 





Figura - Diálogo **Update Maven Project** para atualizar as dependências do projeto pela opção **Force** 

###### **Update of Snapshots/Releases** 

Fonte: Elaborada pelo autor (2024). 

Após pressionar o botão **Ok** acompanhe a progressão da atualização do seu projeto na barra de status do canto inferior direito do STS. 

###### **<mark>Estrutura do projeto Maven</mark>** 

A figura a seguir mostra a estrutura do projeto **Maven** , que foi criado a partir do **Spring Intializr** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**41** 





Figura - Estrutura do projeto **Maven** 

Fonte: Elaborada pelo autor (2024). 

A figura está dividida em sete partes, que serão descritas a seguir. 

###### **Pacotes de códigos** 

- _src/main/java_ → pacote no qual devemos criar os pacotes e código Java da aplicação ( _src = source_ = código fonte). 

● _srt/main/resources_ → pacote no qual são colocados outros tipos de arquivos que não são fontes Java. Por exemplo, imagens, configuração, html etc. Neste pacote, está o arquivo **_application.properties_** que é útil para definir propriedades do projeto, normalmente utilizadas para configurações e parâmetros para a inicialização e controle do projeto. 

**<mark>1</mark>** 

**_src/test/java_** local apropriado para colocar **<mark>2</mark>** as classes de testes do projeto. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**42** 



### **_JRE System Library_** bibliotecas da linguagem de **<mark>3</mark>** 

bibliotecas da linguagem de programação Java necessárias para a execução do projeto Java. JRE - _Java Runtime Environment_ - Ambiente de Execução Java. 

**_Maven Dependencies_** **<mark>4</mark>** local em que são colocadas todas as dependências do projeto. Dependências essas que são configuradas no arquivo **_pom.xml_** . 

São as pastas para armazenar os arquivos e as subpastas (pacotes - _packages_ ) criados no projeto. Essas pastas e arquivos podem ser explorados também pelo gerenciador de arquivos do Sistema Operacional do seu computador. 

São arquivos de controle do Maven, são necessários para configurações próprias do Maven e para você declarar configurações do seu projeto ( **pom.xm** l). 

**<mark>5</mark>** 

###### **Target** 

**<mark>6</mark>** 

local onde são colocados os **<mark>6</mark>** arquivos gerados pelo construtor de distribuição Maven e os arquivos de distribuição do projeto **Spring Boot** , isto é, arquivos **<mark>7</mark>** compilados e bibliotecas necessários para a distribuição do seu projeto. 

Nessa estrutura existem alguns arquivos que foram criados automaticamente e são necessários para a inicialização do projeto **Spring Boot** . Um dos arquivos é o **EstoqueApiApplication.java** (parte 1 da figura anterior) que pode ser visualizado a seguir. 

Essa classe declara que esta será uma aplicação **Spring Boot** pela anotação **@SpringBootApplication** . No método **main** da classe, observe a chamada do método **run** da classe **SpringApplication** . É esse método que irá carregar e executar a aplicação **Spring Boot** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**43** 



Classe **EstoqueApiApplication** necessária para iniciar uma aplicação **Spring Boot** . 

- **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas; import org.springframework.boot.SpringApplication; import org.springframework.boot.autoconfigure.SpringBootApplication; @SpringBootApplication public class EstoqueApiApplication { public static void main(String[] args) { SpringApplication.run(EstoqueApiApplication.class, args); } }** 

Outro arquivo em destaque é o **application.properties** . Nele você pode configurar propriedades do projeto. No código a seguir, você pode observar a declaração de duas propriedades. Uma delas é a **server.port** , útil para configurar  a porta em que a aplicação irá responder no servidor. 

Neste exemplo colocamos o número explicitamente da porta **8081** , mas, por padrão, o número é **8080** , e a declaração server.port nem aparece no arquivo. 

Conteúdo do arquivo **application.properties** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**44** 



###### **<mark></> Código na área</mark>** 

**spring.application.name=estoque-api server.port=8081** 

Outro arquivo importante é o **pom.xml.** Esse arquivo contém informações e configurações importantes para o projeto e ele faz parte do construtor **Maven** . É nele, por exemplo, que são declaradas todas as dependências do projeto. É a partir do arquivo **pom.xml** que o **Maven** atua para compilar, construir e gerar a distribuição JAR (Java Archive) do artefato que você configura no início do projeto. O conteúdo desse arquivo pode ser observado no código a seguir. 

Conteúdo do arquivo **pom.xml** . 

###### **<mark></> Código na área</mark>** 

**<?xml version="1.0" encoding="UTF-8"?> <project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd"> <modelVersion>4.0.0</modelVersion> <parent> <groupId>org.springframework.boot</groupId> <artifactId>spring-boot-starter-parent</artifactId> <version>3.3.4</version> <relativePath/> <!-- lookup parent from repository --> </parent> <groupId>br.edu.ifsc.fln.vendas</groupId> <artifactId>estoque-api</artifactId> <version>0.0.1-SNAPSHOT</version> <name>estoque-api</name>** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**45** 





**<description>API para controle de estoque de vendas</description> <url/> <licenses> <license/> </licenses> <developers> <developer/> </developers> <scm> <connection/> <developerConnection/> <tag/> <url/> </scm> <properties> <java.version>17</java.version> </properties> <dependencies> <dependency> <groupId>org.springframework.boot</groupId> <artifactId>spring-boot-starter-web</artifactId> </dependency> <dependency> <groupId>org.springframework.boot</groupId> <artifactId>spring-boot-starter-test</artifactId> <scope>test</scope> </dependency> </dependencies> <build> <plugins> <plugin> <groupId>org.springframework.boot</groupId> <artifactId>spring-boot-maven-plugin</artifactId> </plugin> </plugins> </build> </project>** 

Observe no código anterior algumas configurações. A começar pelo elemento 

**project** que contém declarações do projeto em relação ao **Maven** . No elemento **parent** , é realizada a declaração do **Spring Boot Framework** e a sua versão ( **3.3.4** ), isto é, a declaração **parent** faz herança do projeto **Spring Boot** para que possamos 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**46** 



fazer a implementação de nossa API sem nos preocupar com detalhes da implementação do **framework** . É nesse local que você pode alterar a versão do **Spring Boot** sempre que desejar. 

Nos próximos elementos, as declarações se referem a identificação do projeto. Em **properties** , você terá a versão do Java, neste caso, **java.version 17** . Outro elemento é o **dependencies** , local onde são declaradas todas as dependências do projeto, neste caso, são duas, que remetem as bibliotecas necessárias para o projeto **Spring Boot** . 

Por último, mas não menos importante, o elemento **build** e **plugins** , necessários para a IDE fazer a construção do projeto. Além desses elementos, outros podem ser inseridos, desde que reconhecidos pelo **Maven** . 



Quanto às dependências, é importante destacar que cada vez que você adicionar uma, muitas vezes é necessário estar conectado à internet, pois requer que seja feito o download da dependência do repositório global para o repositório local em seu computador. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**47** 



###### **<mark>Um pouco sobre Maven e pom.xml</mark>** 

O **Maven** é uma ferramenta de gerenciamento de projetos e automação de construção ( **build** ) para projetos Java, que também é amplamente utilizada em projetos de outras linguagens. Ele facilita o processo de construção, gerenciamento de dependências, execução de testes e deploy de uma aplicação. 

O arquivo **pom.xml** (Project Object Model) é o arquivo principal de configuração em projetos Maven. Ele contém todas as informações necessárias para configurar o build do projeto e gerenciar suas dependências. O Maven lê o **pom.xml** para entender como o projeto deve ser construído, quais dependências ele precisa e como organizar o ciclo de vida do build. 



Você pode explorar mais detalhes sobre maven pelos links: **Wikipedia Devmedia** 

###### **<mark>Executando o projeto</mark>** 

Embora não tenhamos implementado nada até o momento, o projeto **Spring Boot** criado pelo **spring intializr** já possui código e estrutura suficiente para executar o projeto no servidor de aplicação (container Tomcat). Para fins de demonstração, faremos isso agora. 

###### **Cyberpedia** 

**Tomcat:** conhecido como **Apache Tomcat** , é um **servidor web** e **contêiner de servlets** que permite executar aplicações Java baseadas em **Java Servlet** e **JavaServer Pages** ( **JSP** ). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**48** 



Ele é amplamente utilizado para hospedar aplicações **web Java** , e é uma parte importante do desenvolvimento com frameworks como o **Spring Boot** , quando se trata de expor APIs e serviços web. 



Você pode encontrar mais detalhes acessando <mark>Apache Tomcat</mark> . E pode, também, encontrar mais informações por meio da <mark>Wikipedia</mark> . 

Para monitorar, iniciar e parar a execução do seu projeto você pode fazer uso do **Boot Dashboard** do **STS** , conforme pode ser observado na figura seguinte. 



Figura - Área do **Boot Dashboard** no **Spring Tool Suite** . Fonte: Elaborada pelo autor (2024). 

Ele permite que os desenvolvedores interajam com projetos Spring Boot de maneira mais intuitiva e eficiente, oferecendo funcionalidades para iniciar, parar, depurar e gerenciar múltiplas instâncias de aplicações Spring Boot, além de outras funcionalidades úteis. 

###### **Cyberpedia** 

**Boot Dashboard:** é uma ferramenta visual integrada que facilita a **gestão** e o **monitoramento** de aplicações Spring Boot dentro da IDE. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**49** 



Caso esse recurso não esteja visível em sua IDE, você pode abrir o **Boot Dashboard** pressionando o botão na barra de ferramentas. 



Figura - Barra de ferramentas do Spring Tool Suite. Fonte: Elaborada pelo autor (2024). 

Alternativamente, você pode utilizar o menu **Window > Show View > Other > Other > Boot Dashboard** . Selecione o item **Boot Dashboard** e pressione o botão **Open** conforme mostra a figura a seguir. 



Figura - Diálogo para selecionar e abrir o recurso **Boot Dashboard** 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**50** 



Para compilar, gerar um distribuição, implantar e executar o seu projeto pelo **Tomcat** , basta selecionar o projeto e pressionar o botão start  (       ) no **Boot Dashboard** . Você também pode pressionar o botão direito do mouse sobre o nome do projeto no **Boot Dashboard** e escolher a opção (Re)start do menu de contexto conforme mostra a figura seguinte. Entre a opção de iniciar, observe as demais opções para gerenciar a execução do projeto (iniciar, parar, depurar etc.). 



Figura - Menu de contexto do projeto Fonte: Elaborada pelo autor (2024). 

Ao pressionar o botão iniciar **((Re)start)** . você pode acompanhar a construção da distribuição do projeto na guia **Console** do **STS** , conforme mostra a figura a seguir. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**51** 





Figura - Janela **Output** do **Spring Tool Suite** Fonte: Elaborada pelo autor (2024). 

Talvez a instrução mais desejada nesse processo é visualizar que o **Tomcat** e nossa aplicação ( **EstoqueApiApplicaiton** ) foram inicializadas, veja a figura a seguir. 



Figura - Instrução indicando que o **Tomcat** e **EstoqueApiApplication** foram iniciados Fonte: Elaborada pelo autor (2024). 

Você pode observar que a API foi inicializada pelo **Boot Dashboard** , pois, ao lado do nome do projeto, verá uma seta verde apontando para cima (        ), conforme pode ser observado na figura a seguir. Além disso, observe o número de porta **8081** , que é o local onde a **_API_** responderá. 



Figura - API **EstoqueApiApplication** em execução Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**52** 



O projeto está em execução, no entanto, nada poderá responder, pois nenhuma API de fato foi implementada. Assim, é possível parar a execução pressionando o botão **stop** (        ) para dar continuidade aos trabalhos. 

###### **Arquitetura MVC para a implementação do projeto** 

Antes de iniciarmos com a implementação do projeto é importante que você saiba que é desejável a aplicação do padrão de projeto MVC (Model, View e Controller) na implementação de APIs. 

Os três componentes do MVC, apresentados na figura a seguir, serão descritos aqui: 

###### **Cyberpedia** 

O **MVC (Model-View-Controller)** é um padrão de design que divide a aplicação em três componentes principais, separando a lógica da aplicação, a interface de usuário e o controle dos dados. Ele ajuda a manter uma clara divisão de responsabilidades no projeto. 

# **<mark>01</mark>** 

###### **<mark>Model (Modelo):</mark>** 

- Representa os **dados** e a **lógica de negócios** da aplicação. 

- No contexto de Spring Boot, o **Model** contém as classes de entidade (geralmente mapeadas para tabelas de banco de dados), regras de negócios e os objetos que trafegam entre o back-end e o front-end. 

- **Exemplo** : classes que representam os dados do domínio, como Usuário, Produto ou Estoque. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**53** 



# **<mark>02</mark>** 

###### **<mark>View (Visão):</mark>** 

- A **View** é a interface com o usuário, responsável pela apresentação das informações. No caso de uma **API REST** implementada com Spring Boot, a visão é geralmente o **JSON** (ou XML, HTML) retornado como resposta. 

- Nas APIs REST, as respostas que a API envia para o cliente (como um browser ou outra aplicação) são consideradas parte da "View". 

- **Exemplo** : Em uma API RESTful, a View é tipicamente uma resposta ou envio JSON com os dados da aplicação. 

# **<mark>03</mark>** 

###### **<mark>Controller (Controlador):</mark>** 

- O **Controller** é responsável por **intermediar** as requisições feitas pelos usuários e os dados da aplicação. 

- No Spring Boot, o Controller processa as requisições HTTP, manipula os dados de acordo com a lógica do negócio (chamando o Model), e retorna uma resposta apropriada (View) ao cliente. 

- **Exemplo** : Controladores Spring Boot são anotados com @RestController ou @Controller e lidam com rotas e requisições como GET, POST, PUT, DELETE. 

###### Agora veja a figura: 



Figura - Diagrama de Fluxo do MVC Fonte: <u><mark>DevMedia</mark></u> (2024, on-line). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**54** 



###### **<mark>Implementando o primeiro recurso API REST</mark>** 

Que tal implementar, agora, o primeiro recurso da API no projeto MVC, a iniciar pela implementação de um **controller** , a classe **PrimeiroController** ? 

**Essa classe inicial será uma simples demonstração para sua primeira interação com uma API, posteriormente, ela não fará parte do projeto.** 

Para isso, é importante começar a organizar o projeto em pacotes, nesse sentido vamos criar o pacote para colocar a classe **Controller** . Conforme mostra a figura seguinte, pressione o botão direito do mouse sobre o pacote **br.edu.ifsc.fln.vendas** do projeto que estamos trabalhando na guia **Project Explorer** , e escolha **New > Package.** 



Figura - Menu de contexto do projeto para criar um novo pacote (Package) 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**55** 



No diálogo a seguir **New Java Package** (figura a seguir), no campo **Name** acrescente o nome do pacote **api.controller** ao final do nome já existente **br.edu.ifsc.fln.vendas** . A seguir, pressione o botão **Finish** para concluir. 



Figura - Diálogo **New Java Package** para criação de um novo pacote (package) Fonte: Elaborada pelo autor (2024). 

A criação desse pacote (que corresponde a subpastas dentro da estrutura do 

projeto) será apresentada na estrutura do projeto, conforme pode ser observado na figura logo a seguir. 



Figura - Novo pacote (api.controller) na estrutura do projeto 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**56** 



Neste pacote agora criaremos a classe **PrimeiroController** , que será um componente **Spring** para tratar de requisições da API. Para isso, pressione o botão direito do mouse sobre o nome do novo pacote e escolha **New > Class** . 



Figura - Acessando o menu de contexto para criar uma nova classe Fonte: Elaborada pelo autor (2024). 

No diálogo **New Java Class** (conforme mostra a figura a seguir), preencha o campo **Name** com o nome da classe **PrimeiroController** . Certifique-se de que o **package** esteja correto, de acordo com o pacote que criamos anteriormente. Pressione o botão **Finish** para que a classe seja criada. 



Figura - Diálogo para criação de uma nova classe Java 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**57** 



Ao criar a classe, você deverá ver a atualização na estrutura de arquivo e o template para a implementação do código. Isso pode ser observado na figura a seguir. 





<!-- Start of picture text -->
Figura - A classe  PrimeiroController<br>Fonte: Elaborada pelo autor (2024).<br><!-- End of picture text -->

O código do **PrimeiroController** terá a seguinte implementação. 

Código da implementação da classe **PrimeiroController** . 



<!-- Start of picture text -->
</> Código na área<br>package br.edu.ifsc.fln.vendas.api.controller;<br>import org.springframework.web.bind.annotation.GetMapping;<br>import org.springframework.web.bind.annotation.RestController;<br>@RestController<br>public class PrimeiroController {<br>@GetMapping("/mensagem")<br>public String mensagem() {<br>return "Primeira API REST";<br>}<br>}<br><!-- End of picture text -->

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**58** 



No código anterior você irá notar o método **mensagem** . Todo recurso de uma API é criado a partir de um método. Assim fica até fácil de entender, pois tudo o que você já aprendeu sobre métodos se aplica também para a implementação de recursos de uma API. É por meio do método que chamamos alguma operação e aguardamos uma resposta. 

No **Controller** , o método tem o papel de permitir a interação do nosso projeto com o mundo exterior. Para isso, começamos com duas declarações básicas por meio de anotações: 

@RestController - declara que a classe será um controlador de uma _API REST_ . 

@GetMapping("/mensagem") - declara que o método **mensagem** fará a interface. O **Get** indica que o método aceitará requisições HTTP GET e **Mapping** , que o método faz o mapeamento para a API. Por fim, "/mensagem", indica o nome do recurso (URI - Uniform Resource Identifier) que deve ser requisitado na chamada a API. 

Observe que tanto a declaração @RestController quanto @GetMapping  requerem a declaração da importação de pacotes, conforme mostram as instruções a seguir. 

import org.springframework.web.bind.annotation.GetMapping; import org.springframework.web.bind.annotation.RestController; 

É certo que você deve estar ansioso para ver como executar e ver o resultado desta aplicação. Basta executar o projeto clicando no botão (Re)Start (       ), certificar-se de que não há erros de compilação, e interagir com a API. Note que é necessário que tanto o servidor de aplicação ( _Tomcat_ ) quanto o projeto _(EstoqueApiApplication_ ) tenham sido iniciados. Observe a figura a seguir. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**59** 





Figura - Inicialização do Tomcat e do projeto _EstoqueApiApplication_ Fonte: Elaborada pelo autor (2024). 

Para testar a sua primeira API, basta utilizar o navegador de sua preferência, colocando a URL (Uniform Resource Locator) com a URI (Uniform Resource Identifier) para acessar o recurso, isto é, o nome do domínio da aplicação, a porta de acesso e o recurso a ser acessado. Neste caso, para experimentar: 

**<mark>domínio</mark>** <mark>: localhost</mark> 

**porta** : 8081 (ou a porta padrão, ou ainda, a porta configurada em server.port) 

**<mark>recurso</mark>** <mark>: /mensagem</mark> 

Então, tudo o que você precisa é realizar uma requisição no seu navegador da seguinte forma: 

http://localhost:8081/mensagem 

A figura a seguir mostra um exemplo da requisição e o respectivo resultado. Observe que o resultado é a mensagem de retorno do método **mensagem** da classe **PrimeiroController** . 



Figura - Exemplo de requisição ao recurso **mensagem** da API REST. Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**60** 



Funcionou? Que ótimo, essa foi a sua primeira requisição a uma API REST. 



Mas não deixe de fazer uma análise crítica em torno do que foi feito até agora. Tente entender que houve uma requisição HTTP entre Cliente e Servidor. É importante também notar que o resultado não é exatamente uma página HTML, mas, sim, um simples tipo de dados String que foi retornado pela requisição da API. Basta exibir o código fonte do conteúdo que está vendo em seu navegador e você verá que não há qualquer instrução HTML, e, sim, somente uma frase pura. 

A requisição foi realizada pelo navegador, mas fato é que poderíamos fazer essa chamada por qualquer outra aplicação web ou mobile, ou ainda ferramentas úteis para a realização de testes em APIs. 



No caso de requisições de outros tipos de métodos HTTP, é desejável o uso de ferramentas mais apropriadas para testar os recursos da API. Duas ferramentas de destaque para isso são Postman e Insomnia. Mais adiante, em nossos estudos, usaremos o Postman. **Postman Insomnia** 

Por padrão, a requisição é realizada pelo protocolo HTTP, tendo o método GET como referência para a requisição. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**61** 



**Atreva-se a fazer coisas erradas para experimentar resultados indesejáveis e assim se autodesafiar em busca da correção e aprendizagem, pois já diziam os entendidos: “é errando que se aprende”. Experimente então fazer requisições do tipo: localhost/mensagem localhost:8082/mensagem localhost:8080/mensagem localhost:8081/mesagem** 

O próximo passo agora será a implementação de um **recurso de coleções** (Collection Resources). 

###### **<mark>Recurso de coleções</mark>** 

**Recursos de coleções** (ou **Collection Resources** ) são um conceito comum em APIs RESTful que lidam com grupos de objetos ou entidades. Eles representam um conjunto de itens (ou instâncias) de um determinado tipo de recurso. Cada recurso individual dentro de uma coleção tem sua própria **URI** (Uniform Resource Identifier), mas a coleção como um todo também pode ser acessada via uma URI específica. 



Acesse o projeto <mark>estoque-api-01</mark> no Github. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**62** 



Para isso, levaremos em consideração a primeira classe de domínio (model) para a API de controle de estoque, a classe **Categoria** . 



Figura - Classe de domínio **Categoria** Fonte: Elaborada pelo autor (2024). 

A classe de domínio **Categoria** deve ser implementada, e isso se faz da mesma forma que você já fez durante os estudos de Programação Orientada a Objetos. 

Para isso, inicialmente criaremos no projeto um pacote em que colocaremos todas as classes de domínio. Este pacote será chamado de **model.domain** e colocaremos ele dentro do pacote **br.edu.ifsc.fln.vendas** (pressione o botão direito do mouse sobre esse pacote e selecione **New > Package** , pois facilita a criação do nome do novo pacote), de modo a separar essas classes do pacote **api.controller** . 

**Faremos a separação do projeto em pacotes visando a organização e o reaproveitamento de códigos, além de permitir a escalabilidade do projeto. Desta forma, por exemplo, as classes da API estarão separadas do domínio do problema e persistência de dados, o que nos permite utilizá-las em outros projetos, como por exemplo uma aplicação Web ou Mobile** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**63** 



A figura a seguir mostra os detalhes de criação do novo pacote. 



Figura - Classe de domínio **Categoria** Fonte: Elaborada pelo autor (2024). 

No pacote **domain** crie agora a classe de domínio **Categoria (New > Class)** e faça a implementação conforme o código mostrado a seguir. 

A Classe de domínio **Categoria** . 

**<mark></> Código na área</mark> package br.edu.ifsc.fln.vendas.model.domain; public class Categoria { private int id; private String descricao; public int getId() { return id;** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**64** 





<!-- Start of picture text -->
}<br>public void setId(int id) {<br>this.id = id;<br>}<br>public String getDescricao() {<br>return descricao;<br>}<br>public void setDescricao(String descricao) {<br>this.descricao = descricao;<br>}<br>}<br><!-- End of picture text -->

Agora vamos criar uma classe Controller no pacote **api.controller** e chamaremos de **CategoriaController (New > Class)** , conforme mostra a figura a seguir. 



Figura - Criação da classe controller **CategoriaController** Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**65** 



A classe deverá declarar **@RestController** e, ainda, colocaremos em prática um método para retornar um recurso de coleção de Categorias (uma lista de categorias). Esse método será chamado de **listar** e terá a anotação para declarar **@GetMapping** , isto é, a forma de mapeamento com e o nome do recurso (/ **categorias** ). O código dessa implementação pode ser visto a seguir. 

A classe **CategoriaController** que implementa um Controller REST. 

**<mark></> Código na área</mark>** 

**import org.springframework.web.bind.annotation.RestController; import br.edu.ifsc.fln.vendas.model.domain.Categoria; @RestController public class CategoriaController { @GetMapping("/categorias") public List<Categoria> listar() { //criando alguns dados fictícios List<Categoria> categorias = new ArrayList<>(); Categoria c1 = new Categoria(); c1.setId(1); c1.setDescricao("Vestuário"); Categoria c2 = new Categoria(); c2.setId(2); c2.setDescricao("Calçado"); //inserindo os dados na lista categorias.add(c1); categorias.add(c2); return categorias;//retornando uma coleção } }** 

É importante destacar que, por enquanto, os dados criados para a coleção são fictícios, e que posteriormente substituímos por uma chamada ao banco de dados para obter dados reais. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**66** 



Estamos quase prontos para executar uma nova versão do projeto. Mas, antes, salve os arquivos que você criou, e verifique se o projeto, versão anterior, continua em execução pelo **Boot Dashboard** , caso afirmativo, é necessário parar o serviço e executar novamente. 

Agora você já pode executar o seu projeto e fazer uma requisição ao recurso (/ **categorias** ) da **API** que acabamos de implementar. Para isso, digite a seguinte URL da barra de endereços do seu navegador 

localhost:8081/categorias 



Lembre-se que definimos o número de porta **8081** no início do projeto. Mas se for de sua preferência, você pode manter o padrão **8080** , ou, ainda, se necessário, configurar a propriedade **server.port** no arquivo **application.properties.** 

Ao requisitar o recurso pela identificação **categorias** você verá o seguinte resultado no navegador, que é resposta do recurso que corresponde a uma coleção de dados, neste caso, usando a representação **JSON (JavaScript Object Notation)** , em outras palavras, uma lista de objetos do tipo **Categoria** na representação **JSON** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**67** 





Figura - Criação da classe controller **CategoriaController** Fonte: Elaborada pelo autor (2024). 

Agora que você fez a classe Categoria e um Controller de uma API REST, que tal fazer o mesmo para a classe Produto? 

Ficar parando e reiniciando o projeto toda vez que for feita uma atualização, em tempo de produção, talvez não seja tão produtivo. Para amenizar essa situação, o **Spring** apresenta a ferramenta **DevTools.** 

###### **<mark>DevTools</mark>** 

O **Spring DevTools** é um módulo projetado para ajudar a melhorar a produtividade durante o desenvolvimento de aplicações **Spring Boot** . Ele oferece uma série de funcionalidades que tornam o processo de desenvolvimento mais rápido e eficiente, especialmente ao trabalhar com mudanças frequentes no código. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**68** 



Entre as funcionalidades do **Spring DevTools** , podemos destacar: 

# **<mark>01</mark>** 

###### **<mark>Restart e Reload Automático</mark>** 

- Quando você altera o código-fonte, o Spring DevTools detecta as mudanças e **reinicia automaticamente o servidor** , carregando apenas códigos que foram atualizados. 

- Esse recurso acelera bastante o ciclo de desenvolvimento, pois elimina a necessidade de parar e reiniciar manualmente a aplicação. 

# **<mark>02</mark>** 

###### **<mark>Conexão com IDEs</mark>** 

- O Spring DevTools é integrado a IDEs populares como o **Spring Tool Suite (STS)** ou **IntelliJ IDEA** , o que torna o processo de desenvolvimento mais suave e ágil. 

- Quando você salva uma mudança no código dentro da IDE, ele dispara o reinício da aplicação automaticamente, reduzindo o tempo de desenvolvimento. 

# **<mark>03</mark>** 

###### **<mark>Conf</mark> i** **<mark>guração Simples</mark>** 

O uso do **Spring DevTools** é bastante simples. Basta adicionar a dependência no arquivo pom.xml do projeto, e as funcionalidades já ficam disponíveis. Aqui está um exemplo da dependência: <dependency> <groupId> **org.springframework.boot** </groupId> <artifactId> **spring-boot-devtools** </artifactId> <optional>true</optional> </dependency> 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**69** 



Na IDE STS, há uma forma bastante simples de adicionar/remover **_DevTools_** ao projeto. Basta pressionar o botão direito do mouse sobre o nome do projeto e escolher **_Spring > Add DevTools_** (ou **_remove DevTools_** ). A figura a seguir mostra essa opção no menu. 



Figura - Adição de DevTools ao projeto Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**70** 



Essa ação fará a adição automática da dependência **DevTools** no arquivo **pom.xml** , conforme pode ser observado na figura a seguir. 



Figura - Adição da dependência **spring-boot-devtools** ao projeto 

Fonte: Elaborada pelo autor (2024). 

De acordo com a figura seguinte, você verá ainda que **DevTools** está ativo ao observar a declaração **[devtools]** junto ao nome do projeto na guia **Project Explorer** , assim como no **Boot Dashboard** . 



Figura - Projeto com a ferramenta **DevTools** 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**71** 



Para surtir efeito da edição de **DevTools** ao projeto, é necessário que você pare o serviço pelo **Boot Dashboard** (        ), caso esteja executando e o inicie novamente (       ). A partir do momento que isso é feito, toda alteração salva no projeto terá efeito imediato na execução do seu projeto. 

O **Spring DevTools** é uma poderosa ferramenta para melhorar a agilidade e produtividade dos desenvolvedores Spring Boot. Ele automatiza várias tarefas comuns, como reiniciar o servidor fazendo o carregamento otimizado de atualizações ao servidor, sem precisar atualizar toda aplicação. Isso permite que os desenvolvedores se concentrem no código e obtenham feedback em tempo real. Ao simplificar o ciclo de desenvolvimento, ele reduz o tempo de desenvolvimento e facilita a manutenção da aplicação. 

**O recurso Spring DevTools pode ser adicionado também durante a criação do projeto pelo Spring Initializr.** 

Pronto, essa foi a implementação da sua primeira API para serviço web. Uma implementação um tanto simples, mas o suficiente para entender os passos da implementação e o funcionamento do **Spring** para **REST API** . 

Elevaremos o nível agora adicionando acesso a banco de dados para permitir operações de persistência de dados. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**72** 



## **Persistência de Dados** 

Para permitir que a aplicação faça persistência de dados é necessário inicialmente definir algumas dependências no arquivo **_pom.xml_** . 

Isso geralmente é feito por meio de sistemas gerenciadores de bancos de dados (relacionais ou não relacionais), arquivos ou sistemas de armazenamento. A persistência garante que os dados não 

###### **Cyberpedia** 

**Persistência de dados:** é o processo de salvar informações de forma permanente, para que possam ser acessadas e reutilizadas posteriormente. 

sejam perdidos quando o sistema é desligado ou reiniciado. 



Acesse o projeto <mark>estoque-api-02</mark> no Github. 

Neste projeto, será utilizado o SGBD (Sistema Gerenciador de Banco de Dados) **_MySQL_** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**73** 



**Por isso, é importante que a partir de agora você tenha certeza que o seu servidor de banco de dados** **_MySQL_ esteja em execução.** 

A figura a seguir apresenta as dependências adicionadas ao **pom.xml** do projeto. 



Figura - Dependências básicas para a persistência de dados Fonte: Elaborada pelo autor (2024). 

A **dependência 1** , trata-se do **spring-boot-starter-data-jpa** , que é um starter do Spring Boot que simplifica a integração com o **JPA** (Java Persistence API) e provê suporte ao **Hibernate** como implementação padrão. Ele facilita o desenvolvimento de aplicações que utilizam **persistência de dados** em bancos de dados relacionais, fornecendo abstrações para operações de CRUD, consultas personalizadas e mapeamento objeto-relacional (ORM - _Object Relational Model_ ), eliminando a 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**74** 



necessidade de grande parte do código _boilerplate._ 

Ele é necessário, mas não contém lógica específica da aplicação. São exemplos de códigos: **_getters_** e **_setters_** , métodos de operações **CRUD** que fazem mapeamento objeto-relacional para banco de dados. 

###### **Cyberpedia** 

**Código boilerplate:** é aquele código repetitivo e padronizado que é necessário para configurar ou executar uma funcionalidade básica, mas que não agrega diretamente ao objetivo principal do programa. 

A **dependência 2** mostrada na figura 

anterior é o **mysql-connector-j** , que é um driver JDBC que permite a comunicação entre uma aplicação Java e um banco de dados **_MySQL_** . No arquivo **pom.xml** , a tag <scope>runtime</scope> especifica que a dependência (neste caso, o driver) só será necessária durante a execução da aplicação, mas não é necessária para a fase de compilação. 

###### **Cyberpedia** 

**JDBC:** significa **Java Database Connectivity** , uma API do Java que permite a conexão e interação de aplicações Java com diversos bancos de dados. 

Além de adicionar essas dependências, é necessário fazer algumas configurações no arquivo **_application.properties_** . Você precisa definir nesse arquivo as propriedades de acesso a banco de dados, sendo elas, URL, nome de usuário e senha de acesso ao banco. Essa configuração é mostrada no seguinte código. 

###### **<mark></> Código na área</mark>** 

spring.datasource.url= jdbc:mysql://localhost:3306/db_estoque ?createDatabaseIfNotExist=true &serverTimezone=UTC spring.datasource.username=root spring.datasource.password=admin 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**75** 



Agora, a tabela a seguir apresenta algumas explicações em relação às configurações do código citado anteriormente. 

|**Configuração**|**Descrição**|
|---|---|
|**jdbc:mysql**|Indica o driver de banco de dados que será utilizado.|
|**localhost:3306**|Indica o domínio e o número de porta a que o servidor<br>de banco de dados**_MySQL_**está respondendo.|
|**db_estoque**|É o nome do banco de dados que se pretende criar<br>e/ou acessar|
|**?createDatabaseIfNotExist=true**<br>**&serverTimezone=UTC**|Indicam duas propriedades, a primeira para criar o<br>banco de dados se ele ainda não existe, e a segunda que<br>determina a referência de horário dos movimentos de<br>datas e hora no servidor, neste caso, UTC.|
|**root**|É o nome do usuário do banco de dados, neste caso,<br>em desenvolvimento usa-se root. No entanto, em<br>produção, recomenda-se definir outro usuário para<br>isso.|
|**admin**|É a senha de acesso ao banco de dados. Neste caso está<br>**_admin_**, por padrão. Em desenvolvimento, costuma-se<br>deixar sem senha. Se for seu caso, defina a propriedade<br>mas não coloque valor qualquer, por exemplo:<br>spring.datasource.password=admin|



Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**76** 



Mas atenção, o código anterior apresenta quebras de linha para facilitar a leitura do código, no entanto, o arquivo **_application.properties_** não permite isso. Em outras palavras, cada propriedade com seu valor deve iniciar e finalizar na mesma linha. A próxima figura mostra esse detalhe: 



Figura - Mensagem de erro na tentativa de criar e/ou acessar o banco de dados 

Fonte: Elaborada pelo autor (2024). 

Após fazer essas configurações nos arquivos **_pom.xml_** e **_application.properties_** , você já pode executar seu projeto. 

**Deu bug?** 

**<mark>E se o projeto não executar?</mark>** 

Se houver alguma falha na execução, como, por exemplo, a mensagem exibida no console mostrada na próxima figura, certifique-se de que seu servidor de banco de dados **_MySQL_** está em execução e que as configurações de banco de dados (URL, usuário e senha) tenham sido definidos corretamente. 



Figura - Mensagem de erro na tentativa de criar e/ou acessar o banco de dados 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**77** 



Do contrário, se tudo for feito corretamente, seu projeto estará em execução, e o banco de dados terá sido criado. Para mostrar que o banco foi criado com sucesso, você pode verificar isso na sua ferramenta de administração de banco de dados **_MySQL_** preferida. Neste caso, fazendo isso por meio da ferramenta **_MySQL Workbench_** , conforme pode ser observado na aba **_Schemas_** da figura seguinte. 



Figura - _Schema_ **db_estoque** do projeto **_estoque-api_** . Fonte: Elaborada pelo autor (2024). 

Considerando que o projeto terá várias atualizações no esquema de banco de dados a partir de agora, é importante que utilize em tempo de desenvolvimento a ferramenta **_Flyway_** , assunto do próximo tópico. 

#### **<mark>Flyway</mark>** 

Mas, você sabe o que é **_Flyway_** ? 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**78** 





_Flyway_ é uma ferramenta de migração de banco de dados que facilita o versionamento, a automação e o gerenciamento de scripts de alterações no banco (também chamado de _migrations_ ). 

Ele aplica e controla mudanças na estrutura do banco de dados (como criação de tabelas, alterações de colunas) de forma incremental, garantindo que o banco esteja sempre sincronizado com a versão da aplicação, promovendo a consistência e facilitando o controle de versões no desenvolvimento e produção. É muito utilizado para projetos maiores e que envolvem equipe de desenvolvimento. 



O Flyway é desenvolvido pela **redgate** e possui uma versão comunitária gratuita para uso. Para mais informações, clique no botão a seguir. 

**Acesse** 

Uso de **Flyway** é opcional, portanto se você optar por não utilizar, é necessário criar o **schema** banco de dados e tabelas com base no script disponível no git. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**79** 



**Para utilizar o Flyway com Spring não é necessária nenhuma instalação, é preciso apenas configurar o arquivo pom.xml do projeto para carregar as dependências necessárias.** 

Neste caso, serão duas, uma do próprio **Flyway** e outra do **Flyway** para **MySQL** . 



<!-- Start of picture text -->
Acesse o projeto  estoque-api-03-f l yway-1  no<br>Github.<br><!-- End of picture text -->

A figura a seguir mostra essa configuração. 



Figura - Adição das dependências do **_flyway_** no projeto. 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**80** 



Feito isso, você já pode salvar o projeto e visualizar a ação do **Flyway** . Claro, ainda não foi feita nenhuma modificação e tão pouco atualização no banco de dados do projeto, portanto, nenhuma migração (migration) será necessária. Para visualizar os efeitos do **Flyway** , observe a saída no console do processo de execução do projeto. A próxima figura mostra um recorte desse resultado. 



Figura - Construção e execução do projeto **_flyway_** em operação Fonte: Elaborada pelo autor (2024). 

Na figura anterior, é importante observar que o banco **db_estoque** foi criado e que uma tabela chamada flyway_schema_history foi criada. Essa tabela, que também pode ser visualizada agora no **MySQL Workbench** (veja figura a seguir), manterá o histórico das atualizações do banco, isto é, o controle das migrações (migrations) do banco de dados. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**81** 





Figura - Banco de dados com a tabela **_flyway_schema_history_** para controle das migrações Fonte: Elaborada pelo autor (2024). 

O **flyway** é útil para fazer o gerenciamento de versões das atualizações realizadas no banco de dados, principalmente quando o projeto for maior e envolver um grupo de desenvolvedores. Com ele, é possível manter os históricos das migrações, e quando o projeto estiver em produção (em execução final) é possível garantir a integridade da base de dados. 

Vale destacar que um projeto pode estar em **desenvolvimento** ou **produção** . A principal diferença entre essas duas etapas está no ambiente e no propósito: 

**<mark>01 Desenvolvimento</mark>** É o estágio em que o projeto está sendo criado, testado e ajustado. O foco é na codificação, testes e depuração. Aqui, mudanças são frequentes, e o desempenho ou segurança não são as principais prioridades. 

**<mark>02 Produção</mark>** É o ambiente em que a aplicação está sendo utilizada pelos usuários finais. O foco é em estabilidade, desempenho e segurança, pois o sistema precisa funcionar sem interrupções e de forma eficiente para atender aos seus usuários. 

Esses ambientes costumam ser separados para evitar que erros e testes comprometam o uso real da aplicação. 

O fato deste assunto ser abordado, não quer dizer que você tenha que aplicar **Flyway** no projeto. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**82** 



Para realizar o controle de versão dos scripts que serão utilizados para atualização da base de dados, o **Spring** procura pela pasta **db/migration** . Esta pasta precisa ser criada no projeto, sendo o local correto para isso a pasta **src/main/resources** . Para criar essa pasta, basta pressionar o botão direito do mouse sobre **src/main/resources** e selecionar **New > Folder** no menu de contexto, conforme mostra a próxima figura. 



Figura - Menu para criar uma nova pasta (Folder) em **_resources_** Fonte: Elaborada pelo autor (2024). 

No diálogo **New Folder** , preencha o campo **Folder name** com o nome da pasta, isto é, **db/migration** . Na sequência, pressione o botão **Finish** para que a pasta seja criada. A figura a seguir mostra essa configuração. 



Figura - Diálogo para criar a pasta **db/migration** Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**83** 



É nessa pasta que serão colocados os arquivos de script do banco de dados, quando necessário. Da mesma forma como o **Spring** com **Flyway** procura pela pasta **db/migration** (e não outro nome diferente deste), os nomes de arquivos de script devem seguir algumas regras para que o **Flyway** possa fazer o controle de versões. A figura a seguir apresenta a regra para nomear o arquivo. 



Figura - Padrão de nomenclatura de arquivos de scripts para **Flyway** Fonte: <u><mark>Medium (</mark></u> 2024, on-line). 

De acordo com Vitor (2024), os itens da figura anterior são definidos como: 

###### **<mark>Pref</mark> i** **<mark>xo</mark>** 

**i 1.** <mark>Deve iniciar com V em maiúsculo</mark> **<mark>Versão 2.</mark>** Número da versão, deve ser incremental e pode ser separada por . ou _ como 1.1, 1_1, 2, 2.2 

###### **<mark>Separador</mark>** 

**3.** <mark>Usa-se o __ (2 underscores)</mark> 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**84** 





<!-- Start of picture text -->
Descrição<br>4.<br>Breve descrição do que está sendo alterado.<br><!-- End of picture text -->

Para Vitor (2024), ainda, são bons exemplos de nomes de arquivos: 



<!-- Start of picture text -->
1<br>V1.0__create_user.sql<br>2 V1_1__create_user.sql<br>3 V001__create_user.sql<br>V202401252036__update_users.sql —  Também é<br>possível colocar a data inversa, com hora e<br>4 minuto, fazendo isso para evitar que diferentes<br>desenvolvedores subam um script com a mesma<br>versão.<br><!-- End of picture text -->

Para exemplificar, neste projeto, você vai criar o script da tabela de **Categoria** por meio do **Flyway** com **Spring** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**85** 



**Uma sugestão, para evitar falhas na distribuição final de um script, é testar o script antes no banco de dados de desenvolvimento. Por exemplo, se você precisa criar uma tabela no banco (entidade), crie e execute o script (pelo Workbench, por exemplo). Se tudo deu certo, de acordo com o planejado, apague a tabela que foi criada do banco (usando drop), copie o script que você escreveu e cole no arquivo que você criou para o controle de versão do Flyway.** 

Isso vai ser útil para evitar retrabalho e ter que ficar criando novos arquivos de versões do **Flyway** , pois uma vez executado o **Script** ele não permite nova execução, a menos que você crie uma nova versão de arquivo. Todas as ocorrências com **Flyway** são registradas na tabela **flyway_schema_history** . 

Então, você criará o arquivo ( **New > File** ) de script com o nome **V001__create_table_categoria.sql** na pasta **db/migration** . A figura seguinte mostra o diálogo de criação do arquivo. 



Figura - Diálogo para criar o arquivo **V001__create_table_categoria.sql** na pasta **db/migration** Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**86** 



Depois de criado o arquivo, é possível que ele abra no **MySQL** . Caso isso aconteça, veja o que fazer. 

**Deu bug?** 

**Criou o arquivo e em vez de abrir no editor de código da IDE ele abriu no MySQL Workbench?** 

Neste caso será necessária a configuração da IDE STS. Acesse o menu **Window > Preferences** . No **threeview** a esquerda escolha **General > Editors > File Association** . No diálogo **Preferences** , conforme pode ser observado na figura a seguir, pressione **Add** , o botão superior à direita. 



Figura - Configurando o STS para abrir documento **sql** no Editor de Texto da IDE Fonte: Elaborada pelo autor (2024). 

Adicione a extensão ***.sql** no campo **File Type** , conforme mostra a figura a seguir e pressione o botão **Ok.** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**87** 





Figura - Diálogo do STS para definir o tipo de arquivo Fonte: Elaborada pelo autor (2024). 

De volta ao diálogo **Preferences** , com a extensão ***.sql** selecionada, adicione o editor de texto desejado pelo botão **add** no botão inferior a direita. No diálogo **Editor Selection** , de acordo com a imagem a seguir, indique **Text Editor** para textos simples e pressione o botão **Ok** para confirmar a configuração. Por fim, no diálogo **Preferences** , pressione o botão **Apply and Close** para finalizar. 



Figura - Diálogo do STS para selecionar o Editor Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**88** 



Agora, confira a próxima imagem. 



Figura - Diálogo **Preferences** do STS configurado para abrir arquivos **sql** Fonte: Elaborada pelo autor (2024). 

Bom, se você precisou ou não fazer o ajuste para abrir o arquivo **sql** no próprio STS, é hora de continuar. O conteúdo do arquivo, mostrado no código a seguir, é o script de criação da tabela **Categoria** , devidamente testado no **MySQL Workbench** . A figura a seguir mostra a criação da tabela. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**89** 





Figura - Teste do script de criação da tabela **Categoria** Fonte: Elaborada pelo autor (2024). 

Esta tabela que acabou de ser criada agora será excluída (drop table) da base de dados, haja vista que o propósito aqui foi testar e garantir que o script está correto antes de levar para o arquivo **Flyway** que será utilizado para manter o controle de versão da base de dados. 



Figura - confirmação da exclusão da tabela **Categoria** pelo **_MySQL Workbench_** Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**90** 



A seguir, o código do script é inserido no arquivo **_V001__create_table_categoria.sql_** , conforme mostra a próxima figura. 



Figura - Script para criação da tabela **Categoria** no arquivo **_V001__create_table_categoria.sql_** Fonte: Elaborada pelo autor (2024). 

Feita a criação do script, salve o arquivo e execute o projeto pelo **Boot Dashboard** . É bom lembrar que se por acaso o projeto já estivesse em execução e controlado pelo **DevTools** , ao salvar o arquivo, o **reload** do projeto iria acontecer automaticamente, bastando simplesmente conferir o processamento da construção e carregamento da aplicação. Em ambos os casos, você pode conferir o efeito do **Flyway** na construção do projeto e, consequentemente, na criação da tabela. No console, conforme mostra a figura seguinte, você deve observar que a primeira migração ocorreu, logo, a tabela deve ter sido criada na sua base de dados. 



Figura - Recorte da saída no console mostrando que uma (1) migração aconteceu com sucesso Fonte: Elaborada pelo autor (2024). 

Pelo **MySQL Workbench** , você pode ver que a tabela **categoria** foi criada no banco de dados. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**91** 





Figura - Tabela **Categoria** criada pelo **Flyway** Fonte: Elaborada pelo autor (2024). 

Pelo **MySQK Workbench** ainda, é possível conferir o histórico de registros da tabela **flyway_schema_history** , na qual você poderá ver que o script **V001_create_table_categoria.sql** foi executado (figura a seguir). 



Figura - Confirmação da execução do script **V001__create_table_categoria.sql** pelo registro na tabela 

**flyway_schema_history** 

Fonte: Elaborada pelo autor (2024). 

Para fins de experimentos com **Flyway** , você pode criar uma nova coluna na tabela **Categoria** e depois a remover. 

O script para criar a coluna será salvo no arquivo 

**V002__create_column_unidade_categoria.sql** . Mas lembre-se, antes de mais nada faça o teste diretamente no banco de dados, isto é, crie a coluna com o script e depois remova-o, copiando apenas o script para criar a coluna. A figura a seguir mostra a criação da coluna na base de dados. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**92** 





Figura - Script para criar uma coluna na tabela **categoria** pelo **MySQL Workbench** Fonte: Elaborada pelo autor (2024). 

O script executou? Faça uma cópia e remova a coluna novamente (figura a seguir). 



Figura - Script para remover uma coluna da tabela **categoria** pelo **MySQL Workbench** Fonte: Elaborada pelo autor (2024). 

Pronto, agora cole o script no arquivo 

**V002__create_column_unidade_categoria.sql** , conforme mostra a próxima figura. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**93** 





Figura - Script para criar a coluna **unidade_medida** pelo **Flyway** Fonte: Elaborada pelo autor (2024). 

Por fim, salve e execute (ou faça o reload) do projeto para observar a ação do **Flyway** . 

Realizado os seus experimentos, remova a coluna, pois ela foi criada somente para fins demonstrativos e não será utilizada no projeto (e tudo bem se você a deixar também). Crie o arquivo **V003__drop_column_unidade_categoria.sql** e coloque nele o script apresentado na figura a seguir. 



Figura - Script para dropping da coluna **unidade_medida** pelo **Flyway** Fonte: Elaborada pelo autor (2024). 

Novamente, salve e execute (ou faça o reload) do projeto para observar a ação do **Flyway** . Você deverá ver essa ação no console da IDE, conforme mostra o recorte apresentado na figura. 



Figura - Saída do console pelo **reload** do projeto em relação ao **Flyway** Fonte: Elaborada pelo autor (2024). 

Mas, atenção com o uso do **Flyway** . 

Usar **Flyway** é importante para controlar as versões da base de dados quando o projeto for maior e quando envolve também um grupo maior de desenvolvedores. Executar o script diretamente no banco de dados primeiro é importante para garantir que o script está correto e pronto para a implantação. 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**94** 



A seguir, acompanhe o conteúdo sobre **Jakarta Persistence API** . 

#### **<mark>Jakarta Persistence API</mark>** 

**Jakarta Persistence API (JPA)** é uma especificação da plataforma Java para o mapeamento objeto-relacional (ORM - Object-Relational Mapping), que permite que os desenvolvedores lidem com a persistência de dados em bancos de dados relacionais utilizando classes Java. Com JPA, é possível mapear objetos Java para tabelas no banco de dados e realizar operações como consulta, inserção, atualização e exclusão de dados de maneira simplificada, sem a necessidade de escrever SQL manualmente. 

Ele define uma série de padrões e convenções que os frameworks de persistência, como o **Hibernate** (uma implementação popular do JPA), seguem para realizar o gerenciamento do ciclo de vida das entidades e suas interações com o banco de dados. 



Antes de iniciar com a persistência em banco de dados, te convido a conhecer a estrutura de um projeto com a simulação de operações CRUD em uma lista na memória, onde são utilizados os verbos GET, POST, PUT e DELETE do protocolo HTTP. Este projeto está disponível no Wiki do Git deste e-book. Clique no botão para acessar. 

**Acesse** 

Para fazer uso do JPA no projeto **Spring** , não é necessário adicionar qualquer dependência além de <u><mark>spring-boot-starter-data-jpa,</mark></u> pois esta dependência, conforme mostra a figura a seguir, já traz uma dependência transitiva (dependência de dependência) para uma implementação de fato da especificação JPA, neste caso **_Hibernate_** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**95** 





Figura - Dependências Spring Data JPA, e as dependências transitivas Persistence API e Hibernate Fonte: Elaborada pelo autor (2024). 

**Hibernate** é um framework de mapeamento objeto-relacional (ORM) para Java que facilita a persistência de dados entre classes Java e bancos de dados relacionais. Ele implementa a especificação **JPA** (Java Persistence API), automatizando o mapeamento entre os objetos da aplicação e as tabelas do banco de dados, eliminando a necessidade de escrever consultas SQL manualmente. 



<!-- Start of picture text -->
Conheça melhor o projeto acessando os botões a<br>seguir.<br>Hibernate DevMedia<br><!-- End of picture text -->

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**96** 



Primeiramente, a partir da classe de domínio **Categoria** , serão feitas as devidas declarações para mapeamentos objeto-relacional dessa entidade. 

###### **<mark>Mapeamento de entidade com JPA</mark>** 

O **mapeamento objeto-relacional (ORM)** com **JPA (Java Persistence API)** é a técnica de associar as classes de uma aplicação Java aos elementos de um banco de dados relacional, como tabelas e colunas. Com o ORM, os objetos Java (entidades) são mapeados para tabelas, os atributos dessas classes para colunas e as relações entre objetos para relações entre tabelas (como chaves estrangeiras). 



Esse mapeamento permite que os desenvolvedores manipulem dados no banco usando apenas código Java, sem precisar escrever instruções SQL diretamente. A JPA facilita esse processo, fornecendo **anotações (annotations)** para definir como as classes Java se relacionam com as tabelas, permitindo operações como consultas, inserções e atualizações de forma transparente e mais produtiva. 

O código a seguir é o primeiro exemplo de mapeamento, onde irá estruturar a entidade **Categoria** com algumas poucas anotações. Assim sendo, a classe **Categoria** será o mapeamento da **tabela Categoria** que foi criado anteriormente no banco de dados. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**97** 



###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; import java.util.Objects; import jakarta.persistence.Entity; import jakarta.persistence.GeneratedValue; import jakarta.persistence.GenerationType; import jakarta.persistence.Id; @Entity public class Categoria { @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id; private String descricao; //considerar a implementação de getters e setters //. . . @Override public int hashCode() { return Objects.hash(id); } @Override public boolean equals(Object obj) { if (this == obj) return true; if (obj == null) return false; if (getClass() != obj.getClass()) return false; Categoria other = (Categoria) obj; return id == other.id; } }** 



Acesse o projeto <mark>estoque-api-04-mor-categoria</mark> no Github. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**98** 



Na classe categoria as anotações básicas utilizadas para MOR são: 

**@Entity** - Define que a classe será uma entidade de mapeamento com uma tabela do banco de dados. Se a tabela e a classe tiverem o mesmo nome, nenhuma declaração adicional é necessária para o mapeamento. Do contrário, será necessário também o uso da anotação **@Table** para mapear as tabelas corretas (ex: @Table **(name = “tb_categoria”)** ). 

**@Id** - Essa anotação determina o atributo da classe que é chave primária na tabela. 

**@GeneratedValue** - Anotação para determinar o tipo de geração de chave. Como na tabela a chave primária é autoincrementável, é utilizado o valor **GenerationType.IDENTITY** para a propriedade **strategy** . 

Observe que os métodos **equals** e **hashCode** também foram implementados. Agora eles são necessários para a serialização de objetos e para avaliar o conteúdo dos objetos na memória comparados às entidades persistidas. Estes métodos devem ter o atributo **id** (atributo que trata da chave primária na tabela) como referência às avaliações internas da implementação do JPA. 



Está em dúvida em relação aos métodos **_equals_** e **_hashCode_** ? Leia o artigo **_Entendendo o equals e hashCode da AlgaWorks_** , disponível no botão a seguir. **Acesse** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**99** 



Para experimentar o seu primeiro mapeamento, use agora uma consulta JPQL (Jakarta Persistence Query Language). 



**JPQL (Java Persistence Query Language)** é uma linguagem de consulta usada em **JPA** (Jakarta Persistence API) para realizar consultas sobre entidades gerenciadas pelo framework. Ela é similar ao SQL, mas trabalha com **objetos Java e seus atributos** , em vez de tabelas e colunas de um banco de dados. 

Para isso, você vai alterar o código do método **listar** da classe **CategoriaController** implementado anteriormente, removendo as instruções que foram utilizadas para criar objetos **Categoria** com literais estáticos dentro do próprio método, tornando assim a pesquisa dinâmica com dados do banco de dados. Como ainda não há registro na base de dados, sugerimos que você insira alguns manualmente pelo **MySQL Workbench** (conforme é mostrado na figura a seguir), para que possa experimentar a pesquisa do banco de dados usando **JPQL** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**100** 





Figura - Inserção manual de três registros na tabela **categoria** pelo **MySQL Workbench** Fonte: Elaborada pelo autor (2024). 

Uma visualização mais aproximada dos registros que foram inseridos pode ser observada na figura a seguir. 



Figura - Registros inseridos na tabela categoria 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**101** 



O código a seguir é a implementação atualizada da classe **CategoriaController** com as instruções **JPQL** para a pesquisa de todos os dados da tabela de **categoria** , já utilizando a entidade de mapeamento. 



<!-- Start of picture text -->
</> Código na área<br>package br.edu.ifsc.fln.vendas.api.controller;<br>import java.util.List;<br>import org.springframework.web.bind.annotation.GetMapping;<br>import org.springframework.web.bind.annotation.RestController;<br>import br.edu.ifsc.fln.vendas.model.domain.Categoria;<br>import jakarta.persistence.EntityManager;<br>import jakarta.persistence.PersistenceContext;<br>import jakarta.persistence.TypedQuery;<br>@RestController<br>public class CategoriaController {<br>@PersistenceContext<br>private EntityManager entityManager;<br>@GetMapping("/categorias")<br>public List<Categoria> listar() {<br>TypedQuery<Categoria> pesquisa =<br>entityManager.createQuery(<br>      "from Categoria", Categoria.class);<br>return pesquisa.getResultList();<br>}<br>}<br><!-- End of picture text -->

No código apresentado, foi declarada a variável **entittyManager** do tipo **EntittyManager** que é uma classe da JPA para gerenciamento de entidades do banco de dados. A anotação **@PersistenceContext** faz com que o objeto seja injetável quando aplicação é executada, isto é, quando um objeto do tipo **CategoriaController** for iniciado, automaticamente também será um objeto **EntityManager** , isso é chamado de injeção de dependência ( **DI** - dependency injection). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**102** 



No método **listar** foi criado uma **query** pela chamada do método **createQuery** usando JPQL, tendo como parâmetros a expressão JPQL e a entidade de mapeamento: 

###### **Cyberpedia** 

**from Categoria:** expressão JPQL para consulta na base de dados. 

A palavra **Categoria** se refere ao tipo de classe para a qual a pesquisa será mapeada, por isso, deve ser o mesmo nome da classe (respeitando letras maiúsculas e minúsculas). 

O método **createQuery** retorna um objeto do tipo **TypedQuery** , onde pode-se identificar o tipo de objeto pela declaração **<Categoria>** , isto é, uma coleção de objetos do tipo **Categoria** , que está sendo referenciado pela variável **pesquisa** . Essa mesma variável é utilizada, por fim, para retornar uma coleção de objetos pelo método **getResultList** . 

###### **Cyberpedia** 

**Categoria.class:** é o tipo para o qual os dados da pesquisa serão mapeados. 

Feito isso, agora você já pode executar o projeto, chamar o **endpoint** da sua **API** e observar o resultado, por meio da requisição a seguir no seu navegador: 

http://localhost:8081/categorias 

A figura a seguir ilustra a requisição deste **endpoint** pelo navegador. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**103** 





Figura - Pesquisa ao **endpoint** da API que retorna todas as categorias cadastradas na base de dados Fonte: Elaborada pelo autor (2024). 

Você pode observar na figura anterior que os registros no formato **JSON** são os mesmos que foram adicionados no banco de dados. 

A partir de agora, será feita a implementação das operações CRUD para a entidade **Categoria** por meio do padrão **Repository** do projeto <u><mark>Spring Data API.</mark></u> 

###### **<mark>Repository</mark>** 

O **padrão Repository** é um padrão de design que separa a lógica de acesso a dados da lógica de negócios, fornecendo uma interface clara para realizar operações sobre os dados da aplicação.Ele atua como uma camada intermediária entre a aplicação e o banco de dados, encapsulando os detalhes de persistência e fornecendo métodos simples para interagir com os dados, como salvar, buscar, atualizar e deletar entidades. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**104** 



No contexto de frameworks como **Spring Data JPA** , o padrão **Repository** permite que desenvolvedores criem repositórios com métodos personalizados ou automáticos para realizar operações de CRUD _(Create, Read, Update, Delete_ ) sem precisar escrever consultas SQL diretamente, aproveitando o suporte da **JPA** e **Hibernate** . 



Acesse o projeto <mark>estoque-api-05-repository-categoria</mark> no Github. 

Para a implementação dos seus repositórios, recomenda-se a criação de um pacote no projeto específico para isso. Neste exemplo, você criará o pacote **repository** dentro do pacote do projeto **br.edu.ifsc.fln.vendas** conforme mostra a figura. 



Figura - Criação do pacote repository Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**105** 



A implementação de um **repository** se dá por meio da declaração de uma **interface** que estende a **interface JpaRepostitory** do **Spring Data JPA** . Para isso, você criará a **interface CategoriaRepository** no pacote **repository** elaborado anteriormente (menu de contexto do projeto **New > Interface** ). 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.repository; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.stereotype.Repository; import br.edu.ifsc.fln.vendas.model.domain.Categoria; /* Declara que a interface é um componente Spring * Ele é gerenciável pelo container Spring */ @Repository public interface CategoriaRepository extends JpaRepository<Categoria, Integer>{ //A partir desta interface o Spring Data JPA (SDJPA) nos fornece //uma implementação da classe que contém os principais //métodos CRUD para transação com banco de dados. }** 

Agora, você vai explorar um pouco o conteúdo da interface **CategoriaRepository** . 

**@Repository** - Determina que a interface será um componente gerenciável do Spring. 

**JpaRepository** - Interface que declara os métodos para transações com o banco de dados. 

**Categoria** - É o tipo de entidade para qual deverá ser implementado _Repository_ , e **Integer** é o tipo de dado do identificador da classe de entidade Categoria (anotado por **@Id** ). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**106** 



Agora que foi implementado um **repository** , você deve fazer uso dele. É preciso modificar a classe **CategoriaController** , onde será substituída a instrução JPQL pela chamada do método **findAll** , que é uma implementação fornecida agora pelo **Spring Data** , sem que tenha que fazer qualquer menção explicitamente às instruções SQL. O código a seguir mostra essa implementação. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; import java.util.List; import org.springframework.web.bind.annotation.GetMapping; import org.springframework.web.bind.annotation.RestController; import br.edu.ifsc.fln.vendas.model.domain.Categoria; import br.edu.ifsc.fln.vendas.repository.CategoriaRepository; @RestController public class CategoriaController { /* Anotação @Autowired utilizada para injeção de dependência * Não é tão recomendada. Optou-se então por um construtor * para iniciar com uma instância de repository gerenciável * pelo Spring. */ //@Autowired private final CategoriaRepository categoriaRepository; public CategoriaController( CategoriaRepository categoriaRepository) { this.categoriaRepository = categoriaRepository; } @GetMapping("/categorias") public List<Categoria> listar() { //findAll - uma implementação provida pelo SDJPA return categoriaRepository.findAll(); } }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**107** 



No código anterior, é declarada a variável **categoriaRepository** , que será referência para um objeto com acesso a implementações providas pelo **Spring Data JPA (SDJPA)** , neste caso, o método **findAll** que é chamado no método **listar** para retornar todos os registros da tabela **Categoria** do banco de dados. Em outras palavras, o **SDJPA** dará toda a implementação, entre elas, a instrução SQL, para acessar e efetuar a transação com a base de dados. Antes, com JPQL, tinha-se um **EntityManager** explícito para gerenciar a entidade, agora, o **SDJPA** cuidará disso. 

**Tanto com JPQL quanto repository, o framework é responsável por gerar as instruções SQL necessárias para as transações com o banco de dados. Caso você tenha interesse ver quais são as instruções em tempo de desenvolvimento, você pode adicionar a seguinte propriedade no arquivo application.properties:** 

**spring.jpa.show-sql=true** 

Com essa propriedade, toda vez que forem executadas operações CRUD na API, é possível observar a instrução SQL equivalente pelo **console** da IDE. 

De acordo com o destaque anterior, habilitando a propriedade **spring.jpa.show.sql=true** , você verá um resultado no **console** da IDE similar ao mostrado na próxima figura depois de fazer uma requisição ao **endpoint** da API. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**108** 





Figura - Instrução SQL gerada e executada pelo SDJPA 

Fonte: Elaborada pelo autor (2024). 

Execute o projeto e faça a requisição a seguir por meio do seu navegador (ou outra ferramenta como Postman): 

http://localhost:8081/categorias 

O resultado desta pesquisa no navegador é apresentado na figura a seguir. 



Figura - Resultado da pesquisa utilizando **findAll** de **repository** 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**109** 



A próxima etapa será a pesquisa de elementos da tabela usando um atributo como referência. 

###### **<mark>Pesquisa personalizada de registros</mark>** 

Primeiramente, é preciso implementar uma pesquisa pelo atributo **id** da tabela de Categoria, de modo que seja possível fazer uma requisição da seguinte forma: 

http://localhost:8081/categorias/2 

A URI da requisição é **“/categorias/2”** , na qual **categorias** é o nome do **endpoint** para ser mapeado, e o **2** é o parâmetro de entrada fornecido para o **endpoint** , em outras palavras, o recurso está sendo nomeado e adquirindo um valor como parâmetro. O parâmetro de entrada será o valor de busca na base de dados. Se considerar o resultado mostrado na figura anterior, o registro de **id** igual a **2** é a categoria **“Calçados”** . 



Acesse o projeto <mark>estoque-api-06-repository-pesquisa-id n</mark> o Github. 

Para isso, você fará uma atualização no controller, adicionando um **endpoint** para atender a essa requisição por meio do método **pesquisar** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**110** 





<!-- Start of picture text -->
</> Código na área<br>package br.edu.ifsc.fln.vendas.api.controller;<br>import java.util.List;<br>import java.util.Optional;<br>import org.springframework.http.ResponseEntity;<br>import org.springframework.web.bind.annotation.GetMapping;<br>import org.springframework.web.bind.annotation.PathVariable;<br>import org.springframework.web.bind.annotation.RestController;<br>import br.edu.ifsc.fln.vendas.model.domain.Categoria;<br>import br.edu.ifsc.fln.vendas.repository.CategoriaRepository;<br>@RestController<br>public class CategoriaController {<br>private final CategoriaRepository categoriaRepository;<br>public CategoriaController(CategoriaRepository categoriaRepository) {<br>this.categoriaRepository = categoriaRepository;<br>}<br>@GetMapping("/categorias")<br>public List<Categoria> listar() {<br>return categoriaRepository.findAll();<br>}<br>//usando ResponseEntity para retorna o código de resposta da requisição HTTP<br>// com o corpo da mensagem.<br>@GetMapping("/categorias/{id}")<br>public ResponseEntity<Categoria> pesquisar(@PathVariable Integer id) {<br>Optional<Categoria> categoria = categoriaRepository.findById(id);<br>if (categoria.isPresent()) {<br>return ResponseEntity.ok(categoria.get());<br>}<br>return ResponseEntity.notFound().build();<br>}<br>}<br><!-- End of picture text -->

No código anterior, o método **pesquisar** apresenta alguns detalhes que devem ser compreendidos: 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**111** 



**@GetMapping("/categorias/{id}")** - o **{id}** é o parâmetro de entrada que deve ser fornecido na requisição. Esse parâmetro será mapeado para o parâmetro de entrada **id** do método **pesquisar** . 

**ResponseEntity<Categoria>** - Um tipo de dado especial que retorno um corpo de resposta HTTP, podendo conter, além dos dados esperados, o código HTTP resultante da requisição. 

**@PathVariable Integer id** - Argumento inteiro que recebe o parâmetro de entrada da requisição, neste caso, o valor mapeado com @PathVariable. Em outras palavras, pode-se dizer que o valor que vem da requisição externa é mapeada para o interior do método Java. 

**categoriaRepository.findById(id)** -  Método **findById** fornecido pelo framework, também chamado de **Query Methods** do JPA. Note que nenhuma implementação foi necessária, e que o próprio framework nos deu essa implementação (é possível ver o **sql** no console da IDE se você habilitou **spring.jpa.show-sql=true** nas propriedades do projeto). 

**return ResponseEntity.ok(categoria.get());** - Método **ok** de **ResponseEntity** que retorna código 200 com o corpo da mensagem HTTP de resposta, contendo, ainda, um objeto **Categoria** . 

**return Res** **<mark>p</mark> onseEntit** **<mark>y</mark> .notFound** **<mark>()</mark> .build** **<mark>();</mark>** - O método **notFound** de **ResponseEntity** retorna uma mensagem HTTP com o código 404. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>112</mark>** 



###### **Deu bug?** 

**E se for do seu interesse fornecer uma pesquisa personalizada pela descrição da Categoria? Assim como usado findById, onde o id sugere um atributo da entidade Categoria, será que existe também um método findByDescricao?** 

Você deve ter observado que o método **findById** está disponível naturalmente. Mas a tentativa de usar a chamada do método **findByDescricao** sem qualquer implementação extra, não terá o mesmo efeito. Veja a seguir o que acontece se fizer no **ControllerCategoria** uma chamada a esse método! 



Figura - Método **_findByDescricao_** não está definido no repositório Fonte: Elaborada pelo autor (2024). 

A figura anterior deixa claro que o método **findByDescricao** que está sendo chamado na linha 41 não está definido no tipo **CategoriaRepository** . 



<!-- Start of picture text -->
Acesse o projeto<br>estoque-api-07-repository-pesquisa-descricao  no<br>Github.<br><!-- End of picture text -->

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**113** 



Para que esse método possa ser utilizado, deve-se inicialmente declará-lo na **interface CategoriaRepository** conforme mostra o código a seguir. 



<!-- Start of picture text -->
</> Código na área<br>package br.edu.ifsc.fln.vendas.repository;<br>import java.util.List;<br>import org.springframework.data.jpa.repository.JpaRepository;<br>import org.springframework.stereotype.Repository;<br>import br.edu.ifsc.fln.vendas.model.domain.Categoria;<br>@Repository<br>public interface CategoriaRepository extends JpaRepository<Categoria, Integer>{<br>// Método findBy com atributo descricao<br>  List<Categoria> findByDescricao(String descricao);<br>}<br><!-- End of picture text -->

A nomeação do método deve seguir uma regra para que o SDJPA possa entender. Essas regras são estabelecidas para o chamado de **Query Methods** do **JPA** . Nesse exemplo, foi usado o prefixo **findBy** (ou **queryBy** ) seguido do nome do atributo que se deseja pesquisar. Além disso, é possível personalizar ainda mais o método, como, por exemplo, **findByDescricaoContaining** , **findByDescricaoAllIgnoreCase** , entre outros. 



<!-- Start of picture text -->
Você pode encontrar mais detalhes e formas de<br>implementação de Query Methods a partir da<br>documentação disponível no botão a seguir.<br>Acesse<br><!-- End of picture text -->

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**114** 



Considerando essa implementação e os atuais dados da base de dados, agora você pode experimentar a sua **API** fazendo a seguinte requisição ao **endpoint** : 

http://localhost:8081/categorias/descricao/vestuario 

O resultado deverá se parecer ao da figura mostrada a seguir. 



Figura - Resposta à requisição do recurso **/categorias/descricao/vestuario** Fonte: Elaborada pelo autor (2024). 

A requisição anterior se refere ao recurso **/categorias/descricao** passando como parâmetro de entrada para mapeamento da API o valor **“vestuario”** . 

**A visualização dos códigos de status das requisições HTTP será apresentada a seguir por meio do** **_Postman_ .** 

A seguir, você vai explorar alguns códigos de status da requisição HTTP por meio da ferramenta **Postman** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**115** 



###### **<mark>Postman</mark>** 

O uso de um navegador começa a ficar limitado para códigos de status HTTP e outros métodos de requisições HTTP além de GET. Por este motivo deve-se utilizar o Postam para a realização de testes dos **endpoints** da **API REST** . 



Caso você não conheça ou tenha pouca experiência com Postman, recomendamos ler o artigo <mark>Postman: saiba como instalar e dar seus primeiros passos</mark> e assistir aos vídeos tutoriais de **Vinícius Pessoni** , clicando no botão a seguir. **Acesse** 

**Postman** é uma ferramenta amplamente usada para testar e desenvolver APIs. Ele permite que os desenvolvedores enviem requisições HTTP (como GET, POST, PUT, DELETE) para APIs, visualizem as respostas, e depurem a comunicação entre cliente e servidor. Com Postman, é possível testar endpoints, simular requisições, automatizar testes e organizar coleções de chamadas API de forma prática e eficiente. 

**Antes de mais nada, recomendamos que você crie uma conta de usuário para o uso da ferramenta, pois permite que você salve suas requisições em coleções além de outras facilidades, tornando os seus testes mais ágeis.** 

Para exemplificar, foi criada uma coleção para guardar as requisições deste projeto. A sequência de figuras a seguir apresenta a criação de uma coleção. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**116** 





Figura - Criando uma nova coleção Fonte: Elaborada pelo autor (2024). 



Figura - Campo para o nome da coleção Fonte: Elaborada pelo autor (2024). 



Figura - Nome da coleção Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**117** 





Figura - coleção pronta para adicionar requisições Fonte: Elaborada pelo autor (2024). 

Feito isso, você pode adicionar requisições na coleção. A primeira requisição será uma operação **GET** ao **endpoint** de todas as **categorias** . A figura a seguir mostra essa requisição. 



Figura - Requisição HTTP GET ao **endpoint/categorias** 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**118** 



Os números circulados na figura anterior serão explicados a seguir: 



<!-- Start of picture text -->
1 Nome da requisição - identif i ca a requisição<br>em meio a coleção de requisições;<br>2 URL e tipo de requisição HTTP;<br>3 Botão Send para enviar a requisição;<br>Formato de dados de retorno da requisição -<br>4<br>JSON;<br>Área de exibição da resposta da requisição no<br>5<br>formato de dados apropriado;<br>Área onde é exibida os detalhes da requisição,<br>6<br>entre elas, o código de resposta, o tempo e<br>tamanho;<br>Botão Save para salvar a requisição na<br>7<br>coleção.<br><!-- End of picture text -->

Será mostrado ainda, para fins de demonstração, as requisições de pesquisa por **id** e por **descrição** . A figura a seguir mostra a requisição por **id** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**119** 





Figura - Requisição HTTP GET de categoria por id 

Fonte: Elaborada pelo autor (2024). 

A seguir a figura que mostra a requisição por descrição. 



Requisição HTTP GET de categoria por descrição 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**120** 



A figura mostrada a seguir agora mostra todas as requisições que foram salvas na coleção **estoque-api** . 



Figura - Requisições salvas na coleção **estoque-api** Fonte: Elaborada pelo autor (2024). 

Toda vez que você precisar testar uma de suas requisições, basta selecionar a desejada e enviar (botão **_Send_** ) a **API** . 

Todas as requisições realizadas foram bem-sucedidas. Você pode testar também situações que não retornam valores desejados, mas que o **status** da requisição ajuda a entender a resposta. Por exemplo, a figura a seguir mostra uma requisição a um **id** (5) de categoria inexistente. Observe que o **status** HTTP da resposta (404 not found). 



Figura - Recurso não encontrado para a requisição enviada 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**121** 



Entendendo essas etapas, na sequência será feita a implementação das demais operações CRUD. 

###### **<mark>Inserção de Categoria</mark>** 

A inserção (adição) de um novo registro na base de dados com **repository** acontece pelo método **save(entity)** . Desta forma, basta realizar a chamada desse método passando como parâmetro a entidade a ser adicionada no banco de dados. 



Acesse o projeto <mark>estoque-api-08-repository-insert</mark> no Github. 

Para demonstrar, no código a seguir, você verá o método inserir na classe CategoriaController. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considerar as declarações de importação. //. . . @RestController public class CategoriaController { private final CategoriaRepository categoriaRepository; public CategoriaController(CategoriaRepository categoriaRepository) { this.categoriaRepository = categoriaRepository; } //considerar os métodos de busca já implementados //... @PostMapping @ResponseStatus(HttpStatus.CREATED) //devolve o status 201 public Categoria inserir(@RequestBody Categoria categoria) { return categoriaRepository.save(categoria); } }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**122** 



No código apresentado, algumas explicações necessárias: 

@PostMapping - Declara que o método HTTP utilizado para a requisição é POST. 

- @ResponseStatus(HttpStatus.CREATED) - Declara que após a execução do POST este método deve retornar o código de status 201, isto é, código HTTP que confirma a criação de um recurso pela requisição. 

@RequestBody **Categoria categoria** - Declara que um objeto enviado no corpo da requisição deve ser mapeado para a variável **categoria** , sendo assim, é necessário que o objeto (no formato JSON, por padrão, deve ser compatível com o tipo **Categoria** ).’ 

return categoriaRepository.save( **categoria** ) - Executa a inserção do objeto **categoria** no banco de dados pelo método **save** , isto é, realiza um **insert** por meio do **repository** implementado pelo SDJPA. Ao executar o **insert** , o método **save** retorna o objeto que foi registrado na base de dados. 

Para fins de experimentação, você vai executar a requisição POST do HTTP por meio do **Postman** para registrar uma nova categoria no banco de dados. A próxima figura apresenta o conteúdo da requisição. 



Figura - Requisição POST do HTTP para inserir um novo recurso pelo _endpoint_ da API Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**123** 



O conteúdo da figura anterior merece destaque em cada um dos pontos numerados: 

# **<mark>01</mark>** 

<mark>Nome da requisição para f</mark> i <mark>ns de identif</mark> i <mark>cação na coleção</mark> **<mark>estoque-ap</mark>** <mark>i.</mark> 

# **<mark>02</mark>** 

Tipo do método da requisição HTTP, neste caso, POST. Esse método acaba sendo mais adequado por tratar do registro de um novo recurso que será enviado para o banco de dados. 

# **<mark>03</mark>** 

URL da requisição. Foi utilizado o mesmo nome do recurso (“/ **categorias** ”) utilizado para pesquisa de todos os elementos, o que difere realmente, é o tipo de método da requisição. 

# **<mark>04</mark>** 

Por se tratar do envio dos dados de um objeto para registro, neste caso uma entidade **Categoria** , deve-se definir o corpo da requisição, marcando a opção **Body.** No corpo da mensagem, é preciso definir o conteúdo marcando a opção **“raw”** , seguido do formato de dados da mensagem, neste caso **“JSON”** . Ainda, no corpo da mensagem, deve-se especificar os dados no formato **JSON** do objeto a ser enviado. Esses dados devem estar envolvidos por chaves (“ **{** “ e “ **}** ”), contendo as duplas **atributos:valor** para definir os valores dos atributos do objeto. Neste caso, como trata-se de objeto do tipo **Categoria** , é preciso enviar a **descricao** da categoria. O **id** não é necessário, haja vista que esse valor é gerado automaticamente pelo banco de dados. 

**<mark>05</mark>** 

Após preencher os campos descritos nos itens anteriores, é necessário pressionar o botão **Send** para enviar a requisição 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**124** 



# **<mark>06</mark>** 

Região do **Postman** que exibe o corpo da mensagem de resposta da requisição. Neste exemplo, a resposta é o objeto **categoria** no formato JSON, que foi mapeado e armazenado no banco de dados, agora com **descricao** e **id** . 

# **<mark>07</mark>** 

Nesta área, é possível observar o código de status da requisição. Sendo ela bem sucedida, nota-se que retornou **201** , o valor mais apropriado para informar que houve sucesso na criação de um recurso (a gravação da entidade no banco) a partir da requisição HTTP. 

###### **Lembre-se sempre de salvar a requisição no Postman para experimentos futuros!** 

Já consegue inserir um novo registro no banco de dados? Agora, acompanhe a implementação de um recurso para a atualização ( _update_ ) de registro. 

###### **<mark>Atualização de Categoria</mark>** 

Considerando registros já cadastrados na base de dados, em algum momento pode ser necessária a atualização. Para isso, você fará uso da requisição **PUT** do HTTP e o método **save** de **repository** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**125** 





Isso mesmo! É preciso usar o método **save** de **repository** para atualizar os dados. A diferença é que desta vez você vai definir o **id** do objeto (categoria) antes de salvar. Assim sendo, o mesmo **save** saberá quando criar um registro e quanto atualizar um já existente. 



Acesse o projeto <mark>estoque-api-09-repository-update-put</mark> no Github. 

O código a seguir apresenta a atualização da classe **CategoriaController** com o método **atualizar** . 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considerar as declarações de importação. //. . . @RestController public class CategoriaController { private final CategoriaRepository categoriaRepository; public CategoriaController(CategoriaRepository categoriaRepository) {** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**126** 



<!-- Start of picture text -->
this.categoriaRepository = categoriaRepository;<br>}<br>//Considerar ainda os métodos implementados anteriormente.<br>//. . .<br>@PutMapping("/categorias/{id}")<br>public ResponseEntity<Categoria> atualizar(<br>@PathVariable Integer id, @RequestBody Categoria categoria) {<br>if (!categoriaRepository.existsById(id)) {<br>return ResponseEntity.notFound().build();<br>} else {<br>categoria.setId(id);<br>Categoria entidadeAtualizada =<br>categoriaRepository.save(categoria);<br>return ResponseEntity.ok(entidadeAtualizada);<br>}<br>}<br>}<br><!-- End of picture text -->

Algumas considerações importantes a respeito do código para atualização de registros. 

**@PutMapping("/categorias/{id}")** - Declara que o método faz o mapeamento de uma requisição HTTP PUT, sendo identificado pelo recurso "/categorias/{id}", onde "{id}" é o parâmetro de referência para localizar o registro a ser atualizado na base de dados. 

**ResponseEntity<Categoria> atualizar** - Método atualizar que 

retorna um tipo **ResponseEntity<Categoria>** , ou seja, uma resposta HTTP com detalhes da requisição, entre eles, os dados do objeto que foi atualizado e o status da requisição. 

**@PathVariable Integer id** - Identificador chave utilizado como referência para encontrar o registro na base de dados que se deseja atualizar. @PathVariable faz o mapeamento do parâmetro "{id}" para o parâmetro Java **_Integer id_** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**127** 



**@RequestBody Categoria categoria** -  Objeto do tipo Categoria que recebe os dados que vem no corpo da requisição no formato **JSON** e serão mapeados por @RequestBody para a variável Java **categoria** . 

**!categoriaRepository.existsById(id)** - Antes de atualizar é conferido se o objeto existe na base de dados. Não existindo, constrói uma mensagem **ResponseEntity.notFound().build();** com código **404 Not Found** e retorna à requisição. 

**categoria.setId(id);** ’ - Define o **id** do objeto a ser atualizado na base de dados. 

###### **Categoria entidadeAtualizada =** 

**categoriaRepository.save(categoria);** - Atualiza o registro na base de dados por meio do método **save** de **repository** . 

**return ResponseEntity.ok(entidadeAtualizada);** - Constrói e retorna à requisição o corpo da mensagem contendo a entidade atualizada e o código **200 Ok** . 



Tendo a implementação realizada, é hora de verificar a funcionalidade do método da API para atuali <mark>zar registros do tipo</mark> **<mark>Categoria</mark>** <mark>. Por meio do</mark> **<mark>Postman</mark>** <mark>será feita um</mark> a requisição HTTP PUT conforme mostra a próxima figura. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**128** 





Figura - Requisição PUT do HTTP para atualização de um recurso pelo endpoint da API Fonte: Elaborada pelo autor (2024). 

Os números anotados na figura serão explicados a seguir: 

# **<mark>01</mark>** 

<mark>Identif</mark> i <mark>cação da requisição no contexto da coleção</mark> **<mark>estoque-api</mark>** <mark>.</mark> 

**<mark>02</mark>** 

<mark>Tipo da requisição HTTP.</mark> 

**<mark>03</mark>** 

URL da requisição, em que **“/categorias/4”** é o recurso solicitado e **“4”** é o parâmetro de entrada que será utilizado como chave para encontrar o registro a ser atualizada, isto é, o id da categoria (chave primária). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**129** 



# **<mark>04</mark>** 

- Corpo ( **Body** ) da mensagem a ser enviada na requisição. Note que nesta área está selecionado **Body** , **Raw** e **JSON** . No corpo da mensagem, envolvido entre chaves (“ **{** ” e “ **}** ”), coloca-se as duplas **atributo:valor** para definir os dados do objeto a serem atualizados. 

# **<mark>05</mark>** 

Botão **Send** para enviar a requisição após o preenchimento da URL e identificação do método da requisição. 

# **<mark>06</mark>** 

Corpo ( **Body** ) da mensagem de resposta da requisição. Observe que, tendo sucesso na transação, o objeto no formato **JSON** é a **categoria** atualizada, agora contendo o **_id_** e **_descricao_** . O **id** não deve ser atualizado! 

# **<mark>07</mark>** 

Código de status da requisição, neste caso, **200 Ok** , que corresponde sucesso na requisição. 

Caso tenha mantido a propriedade **spring.jpa.show-sql=true** no arquivo **application.properties** , você ainda pode observar as instruções SQL que são geradas pelo SDJPA. A próxima figura exibe as instruções para atualização do registro na base de dados. 



Figura - Instruções SQL geradas por meio do SDJPA 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**130** 



Pesquisas, inserção e atualização de registros, só nos falta agora a **remoção** para completar o CRUD da API com requisições HTTP mapeadas para métodos Java que fazem uso de **repository** do **SDJPA** . Este será o próximo passo. 

###### **<mark>Remoção de Categoria</mark>** 

Nesta etapa, você fará a implementação do código para excluir um dado registro na base de dados. Portanto, o método **_remover_** será implementado na classe **CategoriaController** . O código desta implementação é mostrado a seguir. 



Acesse o projeto <mark>estoque-api-10-repository-delete</mark> no Github. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considerar as declarações de importação. //. . . @RestController public class CategoriaController { private final CategoriaRepository categoriaRepository; public CategoriaController(CategoriaRepository categoriaRepository) { this.categoriaRepository = categoriaRepository; } //Considerar ainda os métodos implementados anteriormente. //. . . @DeleteMapping("/categorias/{id}") public ResponseEntity<Void> remover(@PathVariable Integer id) { if (!categoriaRepository.existsById(id)) { return ResponseEntity.notFound().build();** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**131** 



<!-- Start of picture text -->
} else {<br>categoriaRepository.deleteById(id);<br>return ResponseEntity.noContent().build();<br>//noContent - devolve código 204 - sucesso, mas sem conteúdo<br>}<br>}<br>}<br><!-- End of picture text -->

Algumas particularidades do método **remover** são descritas a seguir: 



**@DeleteMapping("/ categorias/{id}")** 

Faz o mapeamento da requisição HTTP DELETE, tendo como identificação do recurso **"/categorias/{id}"** , onde **"{id}"** corresponde ao parâmetro de entrada, referência para exclusão do registro. 



###### **ResponseEntity<Void> remover** 

Nome do método Java para remover um registro. Retorna um **ResponseEntity<Void>** , que dá possibilidade de responder à requisição (retornar) um corpo vazio (noContent) com o código de status. 



**@PathVariable Integer id** 



**categoriaRepository .deleteById(id);** 

Mapeamento do parâmetro externo que vem 

da requisição para a variável Java **Integer id** . Será utilizado como chave para localizar o registro na base de dados e, existindo, será excluído. 

Método **deleteById** provido por **repository** para remover um registro pela chave primária. 



**return ResponseEntity.noContent ().build();** 

Cria e retorna à requisição um corpo de 

mensagem vazio com código **204 No Content** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**132** 



A próxima figura mostra uma requisição DELETE do HTTP no **Postman** no qual a operação é executada com sucesso. 





<!-- Start of picture text -->
Figura - Requisição DELETE do HTTP com sucesso na operação<br>Fonte: Elaborada pelo autor (2024).<br><!-- End of picture text -->

Em relação ao conteúdo da figura anterior, uma breve descrição dos números em destaque: 



<!-- Start of picture text -->
01 02<br>Identificação da requisição no  Tipo da requisição HTTP<br>contexto da coleção  estoque-api . (DELETE).<br><!-- End of picture text -->

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**133** 





<!-- Start of picture text -->
03 URL da requisição, em que  04 Botão  Send  para enviar a<br>“ /categorias/4 ” é o recurso  requisição após o preenchimento<br>solicitado e “ 4 ” é o parâmetro de  da URL e identificação do método<br>entrada que será utilizado como  da requisição. Detalhe, esse tipo<br>chave para encontrar o registro a  de requisição não requer que seja<br>ser removido, isto é, o  id  da  enviado um objeto no corpo<br>categoria (chave primária). ( Body ) no corpo da mensagem.<br><!-- End of picture text -->



<!-- Start of picture text -->
05<br>Código de status da requisição,<br>neste caso,  204 No Content , que<br>corresponde sucesso na<br>requisição porém sem conteúdo<br>no corpo ( Body ) da resposta<br><!-- End of picture text -->

Na próxima figura, é apresentada uma requisição DELETE, porém, de um registro que não existe mais, neste caso, o **4** , haja vista que foi removido na operação anterior. 



Figura - Requisição DELETE do HTTP com retorno **404 Not Found** 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**134** 



A explicação para os números em destaque apresentados na figura, foram explicados anteriormente, com a diferença no destaque 5: 

**5** - Código de status da requisição, neste caso, **404 Not Found** , que corresponde a recurso não encontrado, isto é, falha na tentativa de localizar o **id 4** na base de dados. 

Com isso, finaliza-se um CRUD completo considerando as requisições aos endpoints da API e as chamadas apropriadas aos métodos oferecidos pelo SDJPA via **repository** para executar as transações com o banco de dados. 

**Deu bug?** 

**Até agora você implementou as chamadas aos métodos de** **_repository_ na classe** **_Controller_ , mas seria essa uma boa prática?** 

De fato, para projetos pequenos não há tanto problema, mas o ideal é separar do controller os códigos que tratam de rotinas lógicas de negócio da aplicação. Em outras palavras, deve-se tirar do controller as regras de negócio, fazendo dele um mediador entre os **endpoints** da aplicação e os serviços da API, assunto esse que abordaremos no tópico “ **Classes de serviço de domínio** ”. 

Você trabalhou até aqui com apenas uma entidade de banco de dados, mais precisamente, a tabela **categoria** . Agora, vai incrementar o projeto fazendo o controle de objetos **Produto** . 

#### **<mark>CRUD de Produto</mark>** 

Seguindo a proposta inicial, esse é o momento de conhecer mais uma entidade da aplicação, o **Produto** . De acordo com o diagrama de classes mostrado na figura a seguir, é possível perceber que o **Produto** está associado a uma **Categoria** . Desta forma, todo **Produto** deve conter uma **Categoria** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**135** 





Figura - Associação de classes **Produto** e **Categoria** Fonte: Elaborada pelo autor (2024). 

###### **<mark>Script SQL da tabela produto</mark>** 

Inicialmente você precisa criar na base de dados a tabela de **produto** relacionada com a tabela **categoria** e, posteriormente, a classe **Produto** associada a **Categoria** (não necessita ser exatamente nessa ordem). 



Acesse o projeto <mark>estoque-api-11-migration-produto</mark> no Github. 

O _script_ para criar a tabela **Produto** é mostrado na próxima figura. 



Figura - Script SQL para criar (create) e alterar (alter) a tabela de Produto 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**136** 



Vale ressaltar que, se quiser criar um controle de versão da evolução do seu banco de dados, você pode fazer isso com **Flyway** (é o que estou fazendo nesse projeto - o **arquivo é V004__create_table_produto.sql** na pasta migration). 

**Caso você tenha usado Flyway e tenha se deparado com uma mensagem similar a mostrada logo abaixo ao executar o programa:** 

Detected applied migration not resolved locally: 001. If you removed this migration intentionally, run repair to mark the migration as deleted. 

**Você pode corrigir o problema adicionando o seguinte código na classe Main do projeto:** 

@Bean 

**public static** FlywayMigrationStrategy 

cleanMigrateStrategy() { 

**return** flyway -> { flyway.repair(); flyway.migrate(); }; } 

O script mostrado na figura anterior contém as instruções para criar a tabela Produto e, na sequência, alterar a tabela para adicionar a criação da chave estrangeira (foreign key), garantindo o relacionamento entre as entidades **produto** e **categoria** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**137** 



Uma vez executado o script (seja pelo **MySQL Workbench** , seja pelo **Flyway** ), você deverá ter o seu banco de dados com as tabelas conforme mostra a figura a seguir, exceto a tabela **flyway_schema_history** se você não estiver usando **Flyway** . 



Figura - Tabelas categoria e produto do schema db_estoque Fonte: Elaborada pelo autor (2024). 



No STS, criamos um novo projeto a cada tópico de estudo para que possa acompanhar a evolução do projeto. No entanto, o **Flyway** tem mostrado um comportamento indevido, de não localizar a URL do banco de dados. O problema se resolve fazendo e salvando qualquer alteração no arquivo **application.properties** do projeto. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**138** 



###### **<mark>Mapeamento da entidade Produto</mark>** 

Uma vez realizada a criação da tabela **produto** na base de dados, agora você pode construir a classe **Produto** e colocar as anotações para realizar o mapeamento objeto-relacional da entidade. Assim como criou a classe **Categoria** no pacote **domain** , você criará a classe **Produto** . Com isso, a estrutura do seu projeto deverá estar de acordo com a figura a seguir. 



Figura - Classe Produto no pacote domain 

Fonte: Elaborada pelo autor (2024). 



Acesse o projeto <mark>estoque-api-12-mor-produto</mark> no Github. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**139** 



O código a seguir apresenta a classe **Produto** com as devidas anotações para o mapeamento. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //Considerar demais imports. //. . . import jakarta.persistence.JoinColumn; import jakarta.persistence.ManyToOne; @Entity public class Produto { @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id; private String nome; private String descricao; private BigDecimal preco; @ManyToOne @JoinColumn(name = "id_categoria") private Categoria categoria; //Considerar ainda os getters e setters. //. . . @Override public int hashCode() { return Objects.hash(id); } @Override public boolean equals(Object obj) { if (this == obj) return true; if (obj == null) return false; if (getClass() != obj.getClass()) return false; Produto other = (Produto) obj; return Objects.equals(id, other.id); } }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**140** 



No código apresentado, além de anotações **_@Entity_** , **_@Id_** , **_@GeneratedValue_** , e dos métodos **_equals_** e **_hashCode_** , explicados durante a implementação da classe **Categoria** , agora você terá duas novas anotações precedidas a declaração da variável **_categoria_** , que faz a associação de **Produto** com **Categoria** . 

@ManyToOne - Determina que todo produto tem uma categoria, o que evidencia também que uma categoria pode ter vários produtos. Em termos de tabelas relacionais, como é o **produto** que mantém a **chave estrangeira** para **categoria** , deve-se então anotar a classe **Produto** com a @ManyToOne. 

@JoinColumn(name = "id_categoria") - Essa anotação determina o nome do atributo que foi declarado como chave estrangeira na tabela produto (que faz relação com categoria). 

**De fato, a anotação @JoinColumn poderia ser omitida caso o id da chave estrangeira na tabela de produto tivesse sido declarada com o nome categoria_id.** 

Realizadas as configurações de mapeamento, acompanhe a implementação das rotinas para CRUD, a iniciar pela interface repository. 

###### **<mark>Repository e Controller para Produto</mark>** 

Veja a implementação da interface **ProdutoRepository** . Assim como realizada a criação da interface **CategoriaRepository** , você fará esta nova interface, também no pacote **repository** . O código dela é mostrado em seguida. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**141** 





Acesse o projeto <mark>estoque-api-13-repository-produto</mark> no Github. 

Agora, verifique o código. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.repository; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.stereotype.Repository; import br.edu.ifsc.fln.vendas.model.domain.Produto; @Repository //componente do Spring public interface ProdutoRepository extends JpaRepository<Produto, Integer> { }** 

Também é necessária a implementação para um controller de Produto. Assim sendo, o próximo passo é a implementação da classe **ProdutoController** , que ficará no pacote **controller** da aplicação. A implementação inicial do controller é mostrada no código a seguir. O método **listar** com a anotação @GetMapping("/produtos") provê um **endpoint** para a pesquisa de todos os produtos registrados na base de dados. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; import java.util.List; import org.springframework.web.bind.annotation.GetMapping; import org.springframework.web.bind.annotation.RestController; import br.edu.ifsc.fln.vendas.model.domain.Produto;** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**142** 



**import br.edu.ifsc.fln.vendas.repository.ProdutoRepository; @RestController //Componente Spring com semântica de controlador public class ProdutoController { private ProdutoRepository produtoRepository; //Construtor para iniciar o repository - injeção substiuindo autowired public ProdutoController(ProdutoRepository produtoRepository) { this.produtoRepository = produtoRepository; } @GetMapping("/produtos") public List<Produto> listar() { return produtoRepository.findAll(); } }** 

Com os novos arquivos criados, a estrutura do projeto se mostrará como o da figura seguinte. 



Figura - Classe Produto no pacote _domain_ Fonte: Elaborada pelo autor (2024). 

Para verificar a implementação realizada até aqui, é preciso inserir alguns dados na tabela de **produto** na base de dados para fins de testes. A figura a seguir mostra alguns registros inseridos na tabela de **produto** , cada qual relacionado com uma **categoria** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**143** 





Figura - Registro de 4 produtos relacionados com categoria (id_categoria) Fonte: Elaborada pelo autor (2024). 

Realizada a implementação de **ProdutoRepository** e **ProdutoController** , além da classe de domínio **Produto** , devidamente mapeada para SDJPA, é claro, e com os dados registrados na base de dados, é possível agora experimentar a funcionalidade da API. Para isso, você fará uso do **Postman** , no qual criará as requisições para testar os endpoints da API. 

Execute seu projeto pelo **Boot Dashboard** e no **Postman** , na coleção **estoque-api** , crie a primeira requisição, que será chamada de **Produtos - Listar Todos** , conforme mostra a figura. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**144** 





Figura - Requisição HTTP GET ao endpoint produtos Fonte: Elaborada pelo autor (2024). 

Observe o código **200 ok** , indicando que a requisição foi bem sucedida e que o **Body** da resposta apresenta uma lista de objetos produtos, cada qual com sua categoria. A próxima figura é um recorte da resposta da requisição anterior, onde você fará uma análise da resposta no formato JSON. Observe que cada objeto produto está envolvido por chaves “{“ e “}” e que cada produto, além de **id** , **nome** , **descricao** e **preco** , apresenta também uma **categoria** . Esta por sua vez, com seu **id** e **descricao** . Isso se dá pelo mapeamento que foi configurado com **@ManyToOne** e **@JoinColumn** em **Produto** em relação a **Categoria** . Assim sendo, cada produto está associado a uma categoria. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**145** 





Figura - Objetos Produtos associados com Categoria Fonte: Elaborada pelo autor (2024). 

###### **<mark>Pesquisa de Produto por id</mark>** 

A pesquisa por **id** requer a implementação de um **endpoint** na API para receber a requisição tendo como parâmetro de entrada o **id** . O código a seguir apresenta essa implementação na classe **ProdutoController** . 



Acesse o projeto <mark>estoque-api-14-repository-produto-pesquisa-id</mark> no Github. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**146** 



Acompanhe a seguir: 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; import java.util.List; //Considerar a importação de classes. . . @RestController //Componente Spring com semântica de controlador public class ProdutoController { private ProdutoRepository produtoRepository; public ProdutoController(ProdutoRepository produtoRepository) { this.produtoRepository = produtoRepository; } @GetMapping("/produtos") public List<Produto> listar() { return produtoRepository.findAll(); } //recurso para pesquisar produto por id @GetMapping("/produtos/{id}") public ResponseEntity<Produto> pesquisar(@PathVariable Integer id) { return produtoRepository.findById(id) .map(ResponseEntity::ok) .orElse(ResponseEntity.notFound().build()); } }** 

A implementação do método pesquisar(@PathVariable Integer id) implementa os recursos para o mapeamento de requisições GET do HTTP, tendo como parâmetro de entrada o **_id_** . O código apresentado, é similar ao que já foi realizado na pesquisa por **id** de **Categoria** . 

A figura seguinte mostra a requisição a este **endpoint** por meio do **Postman** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**147** 





Figura - Requisição HTTP GET de produto por id 

Fonte: Elaborada pelo autor (2024). 

A seguir, serão apresentados os demais métodos para o CRUD de Produtos, que permitirão a inserção, atualização e remoção de registros. 

###### **<mark>Inserção de Produto</mark>** 

A inserção de **Produto** no banco de dados é muito similar daquilo que foi realizado para inserir **Categoria** , no entanto, com algumas peculiaridades, haja vista que deve-se observar a relação existente entre **Produto** e **Categoria** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**148** 





Acesse o projeto <mark>estoque-api-15-repository-produto-insert</mark> no Github. 

O código a seguir mostra a implementação do **endpoint** para atender requisições HTTP POST, com o propósito de atender a inserção de um novo **Produto** na base de dados. 



<!-- Start of picture text -->
</> Código na área<br><!-- End of picture text -->

**package br.edu.ifsc.fln.vendas.api.controller; //Considerar a importação de classes //. . . @RestController public class ProdutoController { private ProdutoRepository produtoRepository; public ProdutoController(ProdutoRepository produtoRepository) { this.produtoRepository = produtoRepository; } //Considerar os métodos de pesquisa //. . . @PostMapping("/produtos") @ResponseStatus(HttpStatus.CREATED) public Produto inserir(@RequestBody Produto produto) { return produtoRepository.save(produto); } }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**149** 



Até aqui, parece que não existe muita novidade se comparado ao método **_inserir_** , que foi implementado na classe **CategoriaController** , exceto o tipo de dado **Produto** e o nome do recurso de mapeamento **“/produtos”** . Então, se prepare para inserir um novo registro no **Postman** para começar a notar as diferenças. 



Figura - Requisição HTTP POST para registro de um novo produto Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**150** 



Os dois números destacados são as diferenças se comparados ao que foi feito anteriormente para cadastrar **Categoria** pelo **endpoint “/categorias”** . 

# **<mark>01</mark>** 

Neste espaço é informado o corpo ( **Body** ) da requisição conforme já estudado. Além dos atributos nome, descricao e preco de **Produto** que devem ser devidamente preenchidos (pelas duplas **atributos:valor** ), existe também a **categoria** . Neste caso, a **categoria** é um objeto, por isso, o valor definido a ela está envolvido entre chaves (“{” e “}”). Entre as chaves é informado apenas o **id** da categoria, isto é, a chave de relacionamento. O valor para este **id** deverá ser um valor conhecido, ou seja, o **id** de uma categoria já cadastrada no banco de dados. Os demais atributos da categoria neste caso não precisam ser preenchidos. É importante ressaltar que o **id** do **produto** não deve ser informado, pois esse será gerado automaticamente pelo banco de dados. 

**<mark>02</mark>** 

Você está visualizando nesta área o corpo da resposta e nele o novo produto que foi registrado na base de dados. É importante observar que os valores dos atributos do produto foram devolvidos conforme o preenchimento, inclusive com o novo **id** do produto. Quanto a **categoria** do **produto** note que também foi devolvido (devido a associação), no entanto, a **descricao** da **categoria** está sem valor ( **null** ). 

**Deu bug?** 

**Mas se considerar que a categoria de** **_id_ = 2 existe e a descricao dela é “calçados”, conforme os registros feitos anteriormente?** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**151** 



Fato é que a instrução return **produtoRepository.save(produto)** , do método inserir, registrou e retornou o **produto** salvo na base de dados, inclusive com o **id** da **categoria** . Por tanto, ao recuperar o registro do **produto** salvo na base de dados, apenas foi trazido o **produto** em si (corretamente), sem os detalhes da **categoria** . Para que os detalhes da **categoria** sejam retornados também, é preciso fazer um ajuste no método inserir. Veja a solução no código a seguir. 



Acesse o projeto <mark>estoque-api-16-repository-produto-insert2</mark> no Github. 

Agora, acompanhe o código. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considere a importação de pacotes de classes** 

**@RestController public class ProdutoController { private ProdutoRepository produtoRepository; //Vamos utilizar CategoriaRepository para o relacionamento private CategoriaRepository categoriaRepository; //Construtor com ProdutoRepository e CategoriaRepositoria //para a injeção de dependência. public ProdutoController(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository) { this.produtoRepository = produtoRepository; this.categoriaRepository = categoriaRepository; }** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**152** 





**//Considerar os métodos de pesquisa //. . . @PostMapping("/produtos") @ResponseStatus(HttpStatus.CREATED) public Produto inserir(@RequestBody Produto produto) { produto = produtoRepository.save(produto); //Localização da categoria por meio do id da categoria // associado a produto. Optional<Categoria> c = categoriaRepository.findById(produto.getCategoria().getId()); produto.setCategoria(c.get()); return produto; } }** 

Com essa atualização, executando o projeto e fazendo a inserção de **produto** por meio do **_Postman_** , chega-se ao resultado desejado, isto é, além dos dados dos atributos do **produto** pode-se verificar também os dados da **categoria** . A figura seguinte apresenta essa resolução. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**153** 





Figura - Requisição HTTP POST com retorno de Produto e sua respectiva Categoria Fonte: Elaborada pelo autor (2024). 

Feito isso, você pode seguir para a atualização de dados de um determinado produto. 

###### **<mark>Atualização de Produto</mark>** 

A atualização de registro **Produto** será também similar a atualização de **Categoria** , agora com o detalhe implementado anteriormente na inserção de produto para trazer os dados da **categoria** associada ao **produto** . O próximo código apresenta o método para a atualização de **produto** na classe **ProdutoController** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**154** 





Acesse o projeto <mark>estoque-api-17-repository-produto-update</mark> no Github. 

Acompanhe o código. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considere a importação de pacotes de classes @RestController public class ProdutoController { private ProdutoRepository produtoRepository; private CategoriaRepository categoriaRepository; //Considere a implementação dos demais métodos. . . @PutMapping("/produtos/{id}") public ResponseEntity<Produto> atualizar( @PathVariable Integer id, @RequestBody Produto produto) {** 

**if (!produtoRepository.existsById(id)) { return ResponseEntity.notFound().build(); } else { produto.setId(id); Produto entidadeAtualizada = produtoRepository.save(produto); Optional<Categoria> c = categoriaRepository.findById( entidadeAtualizada.getCategoria().getId()); entidadeAtualizada.setCategoria(c.get()); return ResponseEntity.ok(entidadeAtualizada); } } }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**155** 



A figura seguinte apresenta a atualização de dados de um produto por meio de uma requisição HTTP PUT via **_Postman_** . Conforme pode-se observar, o atributo atualizado foi a descrição do mesmo objeto inserido no exemplo anterior. Perceba ainda que para a atualização é necessário o **_id_** do produto, haja vista que este atributo será a referência (chave) para encontrar o produto que se deseja atualizar. 



Figura - Requisição HTTP PUT para atualização de produto Fonte: Elaborada pelo autor (2024). 

**Deu bug?** 

**Você pode estar se perguntando, mas o que acontece se o id da categoria associada ao produto não existir? A resposta pode ser encontrada mais adiante quando o conteúdo de validações e exceções for mencionado.** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**156** 



Por fim, neste CRUD, você vai implementar no próximo passo a remoção de um **produto** . 

###### **<mark>Remoção de Produto</mark>** 

Assim como na remoção de **Categoria** , a remoção de **Produto** é similar. A implementação do código para remover um **produto** por **id** é mostrado no código a seguir. 



Acesse o projeto <mark>estoque-api-18-repository-produto-delete n</mark> o Github. 

Verifique o código. 

**<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considere a importação de pacotes de classes @RestController //Componente Spring com semântica de controlador public class ProdutoController {** 

**private ProdutoRepository produtoRepository; private CategoriaRepository categoriaRepository; //Considere a implementação dos demais métodos. . . @DeleteMapping("/produtos/{id}") public ResponseEntity<Void> remover(@PathVariable Integer id) { if (!produtoRepository.existsById(id)) { return ResponseEntity.notFound().build(); } else { produtoRepository.deleteById(id); return ResponseEntity.noContent().build(); } } }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**157** 



O teste da exclusão, realizado via **Postman** , é apresentado na próxima figura. 



Figura - Requisição HTTP DELETE para remoção do produto Fonte: Elaborada pelo autor (2024). 

Talvez você tenha essa dúvida: 

**Deu bug?** 

**A remoção de um produto remove também sua categoria?** 

Nesse tipo de mapeamento, por se tratar de associação (não confunda com composição), a **categoria** não será removida. Para nos certificar, foi removido o **produto** de **_id_ = 6** que tinha uma relação com a categoria de **_id_ = 2** . A figura a seguir mostra a requisição ao **endpoint** para listar todas as categorias. Você verá que a **categoria** ainda permanece na base de dados. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**158** 





Figura - Listagem de todas as categorias após a exclusão de um produto Fonte: Elaborada pelo autor (2024). 

A próxima figura é a _requisição do_ **_produto_** _por id (1) e os registros no base de dados (2). Note que o código de retorno é_ **_404 Not Found_** , e o registro não se encontra mais na tabela na base de dados. 



Figura - Pesquisa pelo produto removido 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**159** 



Finaliza-se assim a implementação dos **endpoints** da API para CRUD de **produto** . O próximo passo será a implementação dos **endpoints** para CRUD de **fornecedor** . 

#### **<mark>CRUD de Fornecedor</mark>** 

Com base no diagrama de classes apresentado no início da seção sobre persistência de dados, o nosso propósito agora, é a implementação da API para dar suporte ao CRUD de **Fornecedor** . A próxima figura apresenta o diagrama de classes contendo a classe **Fornecedor** . 



Figura - Associação de classes **Produto** e **Categoria** 

Fonte: Elaborada pelo autor (2024). 

Conforme o diagrama de classes da figura anterior, tem-se um relacionamento bidirecional de multiplicidade **Muitos-para-Um** ( _ManyToOne_ ) de **Produto** para **Fornecedor** (muitos produtos são fornecidos por um fornecedor) e **Um-para-Muitos** ( _OneToMany_ ) de **Fornecedor** para **Produto** (um fornecedor fornece vários produtos). Está associado a uma **Categoria** . Desta forma, todo **Produto** deve conter uma **Categoria** . 

###### **<mark>Script SQL da tabela fornecedor e produto</mark>** 

Para atender ao diagrama mostrado na figura anterior, você vai criar inicialmente a tabela **fornecedor** na base de dados e ajustar a tabela **produto** para fazer a relação com **fornecedor** . Neste caso é desejável que na base de dados a tabela **produto** tenha relação com **fornecedor** por meio de uma chave estrangeira. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**160** 





Acesse o projeto <mark>estoque-api-19-migration-fornecedor n</mark> o Github. 



Lembrando, estou usando **Flyway** , no entanto, não é necessário. Em se tratando de **Flyway** , recomendo sempre implementar e testar o script diretamente no banco de dados, desfazer as operações já testadas e levar o script para o arquivo apropriado no seu projeto no STS para que o **Flyway** possa executar a atualização do banco. 

Os scripts DDL (Data Definition Language) para criação da tabela **fornecedor** e ajustes da tabela **produto** são mostrados a seguir. 



Figura - Script SQL para criação da tabela fornecedor e atualização da tabela produto Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**161** 



As instruções codificadas no **MySQL Workbench** , conforme a numeração das linhas, e na ordem que seguem, dizem respeito a: 

**<mark>Linha 1</mark>** <mark>- cria a tabela</mark> **<mark>fornecedor</mark>** <mark>.</mark> 

**Linha 9** - altera a tabela **produto** para adicionar o atributo **id_fornecedor** que será a chave estrangeira para **fornecedor** . 

**Linha 11** - altera o atributo **foreign_key_checks** para **0** . Isso é necessário para a adição da **constraint** que definirá **id_fornecedor** como chave estrangeira. Do contrário, a restrição não seria válida pela garantia da integridade referencial, haja vista que a tabela de produto já possui dados e requer, obrigatoriamente, que cada produto tenha um fornecedor. Desta forma, você quebrará a restrição momentaneamente para poder a criar a tabela. 

**Linha 13** - altera a tabela produto para adicionar a **constraint** (restrição) chave estrangeira **fk_produto_fornecedor** . 

**Linha 16** - altera o atributo **foreign_key_checks** para **1** para garantir restrições de integridade referencial. 

Caso você opte por usar **Flyway** é necessário reverter as alterações na base de dados. A figura a seguir mostra as instruções necessárias para essa reversão. 



Figura - Script SQL para desfazer as operações Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**162** 



As instruções mostradas na figura anterior são as seguintes: 

**Linha 1** - altera o atributo **foreign_key_checks** para 0 para quebrar restrições. 

**Linha 3** - elimina a constraint **fk_produto_fornecedor** da tabela **produto** . 

**<mark>Linha 5</mark>** <mark>- elimina o atributo</mark> **<mark>id_fornecedor</mark>** <mark>da tabela</mark> **<mark>produto</mark>** <mark>.</mark> 

**<mark>Linha 7</mark>** <mark>- elimina a tabela</mark> **<mark>fornecedor</mark>** <mark>.</mark> 

**Linha 9** - altera o atributo **foreign_key_checks** para **1** para garantir restrições de integridade referencial. 

Fazendo uso de **Flyway** para executar o script SQL de atualização da base de dados, você criará agora o arquivo **V005__create_table_fornecedor_alter_produto** .sql na pasta **db/migration** . 



Figura - Script SQL no projeto para controle de versão do **Flyway** 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**163** 



Após salvar o script no arquivo é necessário executar o projeto pelo **Boot Dashboard** (figura a seguir). 



Figura - Execução do projeto para executar **Flyway** 

Fonte: Elaborada pelo autor (2024). 

E a atualização realizada pelo **Flyway** é registrada na tabela **flyway_schema_history** conforme mostra a próxima figura (obtida a partir do **MySQL Workbench** ). 



Figura - Controle de execução do **Flyway** 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**164** 



A figura a seguir é um recorte da figura anterior com uma aproximação. Note que 4 registros com **type = DELETE** foram gerados. Isso pode ter acontecido para você também, caso contrário, desconsidere! 



Figura - Registros **Flyway** que podem gerar falhas de execução no projeto Fonte: Elaborada pelo autor (2024). 

Se isso ocorrer é possível que erros gerados pelo **Flyway** aconteçam ao tentar executar o programa. Neste caso, pelo **MySQL Workbench** , recomendo remover esses registros e executar o projeto novamente. 

Com a execução bem-sucedida do projeto o **Flyway** executa o script e o resultado pode ser visualizado na base de dados pelo **MySQL Workbench** (ou ferramenta de sua preferência), conforme mostra a figura a seguir. 



Figura - Estrutura da base de dados após execução do **Flyway** 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**165** 



Criada a tabela de **fornecedor** e atualizada a tabela de **produto** com a devida chave referencial, é o momento de implementar a classe de mapeamento. 

###### **Mapeamento das entidades Fornecedor e Produto** 

O mapeamento das entidades requer atenção especial, pois trata-se agora de uma associação bidirecional ( **Many-To-One / One-To-Many** ). 



Acesse o projeto <mark>estoque-api-20-mor-fornecedor</mark> no Github. 

O código a seguir é a classe **Fornecedor** com a _anotação_ **_@OneToMany_** _para_ **_Produto_** . 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //Considere a importação de pacotes de classes @Entity public class Fornecedor { @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id; private String nome; private String email; private String fone; @OneToMany(mappedBy="fornecedor") @JsonIgnoreProperties("fornecedor") private List<Produto> produtos = new ArrayList<>();** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**166** 



**//Considere os métodos getters e setters public List<Produto> getProdutos() { return produtos; } public void setProdutos(List<Produto> produtos) { this.produtos = produtos; } public void add(Produto produto) { this.produtos.add(produto); produto.setFornecedor(this); } public void remove(Produto produto) { this.produtos.remove(produto); produto.setFornecedor(null); }** 

**//Considere os métodos equals e hashcode** 

**}** 

No código anterior, algumas instruções merecem atenção: 

**1** **<mark>@OneToMany</mark>** <mark>- Declara que</mark> **<mark>Um Fornecedor</mark>** fornece **Vários Produtos** (uma lista de produtos). **<mark>mappedBy</mark>** <mark>= "fornecedor" - Identif</mark> i <mark>ca o nome do</mark> **2** atributo ("fornecedor") de mapeamento na classe Produto, isto é, na classe Produto haverá a necessidade de declarar um atributo com este mesmo nome do tipo **Fornecedor** (veja o próximo código). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**167** 





<!-- Start of picture text -->
@JsonIgnoreProperties ("fornecedor") - é usada<br>3 no Spring e no Jackson (biblioteca de serialização<br>do JSON) para evitar que determinados campos<br>de uma classe sejam serializados ou<br>desserializados quando a aplicação converte<br>objetos Java para JSON e vice-versa. Ela é<br>particularmente útil para evitar problemas de<br>recursividade em relacionamentos bidirecionais<br>(como entre Produto e Fornecedor), além de<br>permitir maior controle sobre quais propriedades<br>que se quer incluir na resposta de uma API.<br>List < Produto >  produtos  - Def i ne uma lista de<br>4 produtos possibilitando que um  fornecedor<br>tenha vários  produtos ( OneToMany ) .<br>add(Produto produto)  - Método para adicionar<br>5<br>produto  à  lista de produtos  do  fornecedor .<br>remove(Produto produto)  - Método para<br>5<br>remover produto da  lista de produtos  do<br>fornecedor .<br><!-- End of picture text -->

O próximo código mostra a implementação da classe **Produto** com a anotação **_@ManyToOne_** para **Fornecedor** . 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //Considere a importação de pacotes de classes @Entity public class Produto { @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id; private String nome; private String descricao; private BigDecimal preco;** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**168** 



**@ManyToOne @JoinColumn(name = "id_categoria") private Categoria categoria; @ManyToOne @JoinColumn(name = "id_fornecedor") @JsonIgnoreProperties("produtos") private Fornecedor fornecedor; //Considere os métodos getters e setters public Fornecedor getFornecedor() { return fornecedor; } public void setFornecedor(Fornecedor fornecedor) { this.fornecedor = fornecedor; } //Considere os métodos equals e hashcode }** 

Os pontos relevantes da classe **Produto** em relação a associação **@ManyToOne** para a classe **Fornecedor** são descritos a seguir: 

**<mark>01</mark>** 

**@ManyToOne** 

Relação **Muitos-para-Um** de **Produto** para **Fornecedor** . 

**<mark>02</mark>** 

**<mark>03</mark>** 

@JoinColumn(name = "id_fornecedor") Declaração do atributo ("id_fornecedor") responsável pelo mapeamento referencial da tabela **Produto** com a tabela **Fornecedor** . @JsonIgnoreProperties("produtos") Esta anotação fará mais sentido na explicação no próximo tópico, quando é feita a pesquisa de **Fornecedores** com seus **Produtos** e vice-versa, mas adiantando um pouco, serve ignorar o carregamento de alguns dados da entidade relacionada quando um produto for carregado, evitando assim a recursividade. Em outras palavras, ao carregar um 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**169** 



produto é trazido com ele o fornecedor, e como fornecedor tem **produtos** , com a declaração @JsonIgnoreProperties("produtos") você está dizendo para não carregar os **produtos** do **fornecedor** . 

**<mark>04</mark>** getFornecedor() e setFornecedor 

São métodos necessários para acessar o **fornecedor** de **produto** . 

Após a definição de mapeamento nas classes de domínio, verá a seguir a implementação da classe **Repository** e **Controller** para fornecedor. 

###### **<mark>Repository e Controller para Fornecedor</mark>** 

O seguinte código é a interface **_FornecedorRepository_** . 



Acesse o projeto <mark>estoque-api-21-repository-fornecedor</mark> no Github. 

Veja o código. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.repository; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.stereotype.Repository; import br.edu.ifsc.fln.vendas.model.domain.Fornecedor;** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**170** 





<!-- Start of picture text -->
@Repository<br>public interface FornecedorRepository<br>        extends JpaRepository<Fornecedor, Integer>{<br>}<br><!-- End of picture text -->

No código, assim como as demais implementações para **_repository_** , a declaração da extensão da interface **JpaRepository** do SDJPA (extends JpaRepository<Fornecedor, Integer>), declarando a entidade **Fornecedor** (Fornecedor) e o tipo de dados da chave primária de mapeamento do objeto (Integer). 

O código a seguir, trata da implementação da classe **FornecedorController** , contendo um método para listar todos os fornecedores da base de dados. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; import java.util.List; import org.springframework.web.bind.annotation.GetMapping; import org.springframework.web.bind.annotation.RestController; import br.edu.ifsc.fln.vendas.model.domain.Fornecedor; import br.edu.ifsc.fln.vendas.repository.FornecedorRepository; @RestController public class FornecedorController { private FornecedorRepository fornecedorRepository; public FornecedorController(FornecedorRepository fornecedorRepository) { this.fornecedorRepository = fornecedorRepository; } @GetMapping("/fornecedores") public List<Fornecedor> listar() { return fornecedorRepository.findAll(); } }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**171** 



Falando em base de dados, para executar os testes, é necessário primeiramente inserir alguns registros na tabela **fornecedor** . A figura mostra alguns registros inseridos nesta tabela. 



Figura - Registro de 3 fornecedores 

Fonte: Elaborada pelo autor (2024). 

Como agora existe a relação entre **produto** e **fornecedor** , é necessário definir as chaves estrangeiras na tabela **produto** para o devido relacionamento. A próxima figura apresenta essa atualização dos registros em **produto** , cada qual com um **id_fornecedor** . 



Figura - Registro de 3 fornecedores Fonte: Elaborada pelo autor (2024). 

Com o **Postman** você fará algumas pesquisas para mostrar o funcionamento da API. Primeiramente, a busca de todos os fornecedores. A figura a seguir apresenta a requisição HTTP GET ao endpoint “ **/fornecedores** ”. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**172** 





Figura - Requisição HTTP GET ao **endpoint fornecedores** Fonte: Elaborada pelo autor (2024). 

Na figura anterior vale observar que o **fornecedor de id 1** traz com ele todos os seus **produtos** (ids 1 e 3). Isso acontece pelo mapeamento. Observe ainda que cada **produto** não traz com ele o seu **fornecedor** mesmo que essa relação tenha sido definida na classe **Produto** quando declarado um atributo **fornecedor** anotado com **@ManyToOne** . 

No entanto, vale lembrar que foi utilizada a anotação **@JsonIgnoreProperties** , o que não deixa que o **fornecedor** do **produto** seja trazido com ele, pois isso causaria uma recursividade, isto é, cada **fornecedor** teria um **produto** com seu **fornecedor** . Isso desencadearia uma chamada dos produtos deste **fornecedor** novamente, que, consequentemente, buscaria os **produtos** e seu **fornecedor** , **fornecedor** e seus **produtos** e assim recursivamente. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**173** 



Da mesma forma, com a declaração **@JsonIgnoreProperties(“produtos”)** na classe **Produto** , será evitada a recursividade. A seguir, você verá a pesquisa de produto por **id** . Além disso, perceberá que a resposta apresenta o **produto** e seu **fornecedor** , no entanto, os **produtos** do **fornecedor** serão ignorados. 



|Figura|- Requisição HTTP GET de produto por id|
|---|---|
||Fonte: Elaborada pelo autor (2024).|



Quer se desafiar? Faça o teste. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**174** 



**Deu bug?** 

**Experimente tirar a anotação @JsonIgnoreProperties do atributo fornecedor na classe Produto e do atributo produtos na classe Fornecedor.** 

O resultado será similar ao mostrado na próxima figura. 



Figura - Recursividade na requisição HTTP GET de produto por id sem @JsonIgnore 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**175** 



###### **<mark>Pesquisa de Fornecedor por id</mark>** 

Na classe **FornecedorController** é implementado o método para atender requisições de pesquisa de fornecedores por **id** . O código a seguir apresenta essa implementação. 



Acesse o projeto <mark>estoque-api-22-repository-fornecedor-pesquisa-id</mark> no Github. 

Confira o código. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considere a importação de pacotes de classes @RestController public class FornecedorController { private FornecedorRepository fornecedorRepository; public FornecedorController(FornecedorRepository fornecedorRepository) { this.fornecedorRepository = fornecedorRepository; } //Considere o método listar. . . @GetMapping("/fornecedores/{id}") public ResponseEntity<Fornecedor> pesquisar(@PathVariable Integer id) { return fornecedorRepository.findById(id) .map(ResponseEntity::ok) .orElse(ResponseEntity.notFound().build()); } }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**176** 



A partir da implementação do **endpoint** , pode-se fazer a requisição. A figura seguinte demonstra a requisição pelo **Postman** . Na realização da requisição observe que o **fornecedor** encontrado é listado, juntamente com os **produtos** fornecidos por ele. 



Figura - Requisição HTTP GET de fornecedor por id 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**177** 



Na etapa seguinte, serão feitos os endpoints para inserção, atualização e remoção de **fornecedores** . 

###### **<mark>Inserção, atualização e remoção de fornecedor</mark>** 

Se tratando de uma implementação muito similar ao que já foi feito para **CategoriaController** , a seguir é apresentado o código da classe **FornecedorController** com os métodos para **_inserir_** , **atualizar** e **excluir** fornecedores, provendo assim os **endpoints** para requisições dessas operações com entidades do tipo **Fornecedor** . 



Acesse o projeto <mark>estoque-api-23-repository-fornecedor-crud</mark> no Github. 

Verifique o código. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considere a importação de pacotes de classes @RestController public class FornecedorController { private FornecedorRepository fornecedorRepository; public FornecedorController(FornecedorRepository fornecedorRepository) { this.fornecedorRepository = fornecedorRepository; } //Considere os métodos de pesquisa. . . @PostMapping("/fornecedores") @ResponseStatus(HttpStatus.CREATED)** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**178** 



**public Fornecedor inserir(@RequestBody Fornecedor fornecedor) { fornecedor = fornecedorRepository.save(fornecedor); return fornecedor; } @PutMapping("/fornecedores/{id}") public ResponseEntity<Fornecedor> atualizar( @PathVariable Integer id, @RequestBody Fornecedor fornecedor) { if (!fornecedorRepository.existsById(id)) { return ResponseEntity.notFound().build(); } else { fornecedor.setId(id); Fornecedor entidadeAtualizada = fornecedorRepository.save(fornecedor); return ResponseEntity.ok(entidadeAtualizada); } } @DeleteMapping("/fornecedores/{id}") public ResponseEntity<Void> remover(@PathVariable Integer id) { if (!fornecedorRepository.existsById(id)) { return ResponseEntity.notFound().build(); } else { fornecedorRepository.deleteById(id); return ResponseEntity.noContent().build(); } } }** 

A seguir são mostradas as requisições aos **endpoints** por meio do **Postman** . A primeira operação é uma requisição para inserção de um novo **Fornecedor** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**179** 





Figura - Requisição HTTP POST para inserir um novo fornecedor Fonte: Elaborada pelo autor 

Na figura anterior perceba que apenas valores para os atributos de **Fornecedor** (exceto **_id_** que é gerado automaticamente pelo banco de dados) foram informados. Nenhuma informação a respeito dos produtos foi registrada. O corpo de retorno da requisição é o novo **Fornecedor** contendo o **id** , **nome** , **email** , **fone** e **produtos** . Tratando-se de um novo fornecedor, a lista de **produtos** está momentaneamente vazia, até que novos produtos sejam registrados e associados ao **fornecedor** . Você verá o registro de novos produtos do fornecedor ainda nesta seção. 

A figura seguinte mostra uma atualização de dados de fornecedor, e para isso foi atualizado o atributo **nome** do registro novo adicionado anteriormente. Lembrando que a atualização tem como referência o **id** , por isso, esse atributo foi informado no corpo da requisição. Também não foi informado qualquer valor (atributo) de produto. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**180** 



Figura - Requisição HTTP PUT para atualizar os dados de fornecedor 

Fonte: Elaborada pelo autor (2024). 

Seguindo o fluxo, os métodos dos **endpoints** para **inserção** e **atualização** de produtos na classe **ProdutoController** requerem atualização. Nesta mesma classe também será necessária a declaração de um atributo **fornecedorRepository** . O código a seguir apresenta essas atualizações. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**181** 



###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considere a importação de pacotes de classe . . . @RestController public class ProdutoController { private ProdutoRepository produtoRepository; private CategoriaRepository categoriaRepository; //repository de fornecedor private FornecedorRepository fornecedorRepository; //Construtor para receber também uma instância de fornecedorRepository public ProdutoController(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository, FornecedorRepository fornecedorRepository) { this.produtoRepository = produtoRepository; this.categoriaRepository = categoriaRepository; this.fornecedorRepository = fornecedorRepository;** 

**}** 

**//Considere os métodos para pesquisa de produtos . . . @PostMapping("/produtos") @ResponseStatus(HttpStatus.CREATED) public Produto inserir(@RequestBody Produto produto) { produto = produtoRepository.save(produto); Optional<Categoria> c = categoriaRepository.findById(produto.getCategoria().getId()); produto.setCategoria(c.get()); Optional<Fornecedor> f = fornecedorRepository.findById(produto.getFornecedor().getId()); produto.setFornecedor(f.get()); return produto; } @PutMapping("/produtos/{id}") public ResponseEntity<Produto> atualizar(@PathVariable Integer id, @RequestBody Produto produto) { if (!produtoRepository.existsById(id)) { return ResponseEntity.notFound().build(); } else { produto.setId(id); Produto entidadeAtualizada = produtoRepository.save(produto); Optional<Categoria> c = categoriaRepository.findById( entidadeAtualizada.getCategoria().getId()); entidadeAtualizada.setCategoria(c.get()); Optional<Fornecedor> f =** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**182** 



**fornecedorRepository.findById( entidadeAtualizada.getFornecedor().getId()); entidadeAtualizada.setFornecedor(f.get()); return ResponseEntity.ok(entidadeAtualizada); } } //Considere os métodos para remover produto . . . }** 

Agora, você fará a inserção de um novo produto, agora indicando o seu fornecedor. A próxima figura apresenta a requisição HTTP POST para cadastrar um novo **Produto** , agora considerando, além da **Categoria** do **Produto** , também o **Fornecedor** . 



Figura - Requisição HTTP POST para inserir produto com categoria e fornecedor Fonte: Elaborada pelo autor (2023). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**183** 



Na figura anterior, o corpo da requisição (1) HTTP POST para registrar um **produto** leva os **_ids_** da **categoria** e **fornecedor** . Na resposta a requisição, quando executada com sucesso, terá os dados completos do **produto** , **categoria** e **fornecedor** . 

A remoção de um **fornecedor** é possível desde que não tenha associado a ele qualquer **produto** . 

Após todas essas verificações, se você fizer os experimentos pelo **Postman** tomando o cuidado de criar e salvar as requisições, terá algo similar ao conteúdo da figura seguinte. 



Figura - Requisições HTTP pelo **Postman** Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**184** 



Feito isso, é o momento de passar para outra dinâmica. Você aprenderá sobre processo de negócio, isto é a movimentação do **estoque** do **produto** . 

#### **Processo de movimentação de estoque de produtos** 

Nos tópicos de estudo anteriores, você fez uma abordagem da implementação de **_endpoints_** de **API** para CRUD sobre as entidades **Categoria** , **Produto** e **Fornecedor** . Nesta etapa, você fará a implementação da API para atender requisições para movimentação de **estoque** , isto é, um processo de negócio da aplicação. O diagrama de classes a seguir é o modelo do contexto da aplicação. 



Figura - Diagrama de classes com **Estoque** de **Produto** 

Fonte: Elaborada pelo autor (2024). 

No diagrama da figura anterior o **Produto** tem uma relação de composição por **composição** com **Estoque** (diamante fechado) de multiplicidade **_um-para-um (OneToOne)_** . **Estoque** por sua vez tem uma associação com o tipo **ESituacao** , que é um **enum** com os valores **ATIVO** , **INATIVO** e **BLOQUEADO** . 

Primeiramente, você vai preparar o script SQL para criação da tabela **estoque** na base de dados. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**185** 



###### **<mark>Script SQL da tabela estoque</mark>** 

O script para a criação da tabela **estoque** deve contemplar a relação **um-para-um** (1:1) e uma relação dependente de **produto** ( **composição** ). A próxima figura apresenta o script. 



Figura - Script para a criação da tabela estoque Fonte: Elaborada pelo autor (2024). 

Note que a chave primária do **estoque** será o **id** do produto ( **id_produto** ), e que a havendo qualquer atualização (on update cascade) ou remoção (on delete cascade) em **produto** afetará também o **estoque** . 



Acesse o projeto <mark>estoque-api-24-migration-estoque</mark> no Github. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**186** 



Fazendo uso de **Flyway** , o script será colocado no arquivo **V006__create_table_estoque.sql** , conforme mostra a figura seguinte. 



Figura - Arquivo do script para criação da tabela pelo **Flyway** Fonte: Elaborada pelo autor (2024). 

Se executar o projeto após a criação do arquivo, terá no **schema** do banco de dados a tabela **estoque** conforme a figura seguir. 



Figura - **Schema** db_estoque com a tabela estoque 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**187** 



E o conteúdo da tabela **flyway_schema_history** estará de acordo com a próxima figura. 



Figura - Histórico de registros de controle do Flyway 

Fonte: Elaborada pelo autor (2024). 

A seguir, o próximo conteúdo será sobre a implementação e mapeamento 

objeto-relacional com SDJPA da classe **Estoque** e ajustes na classe **Produto** , além da implementação do **enum** . 

###### **<mark>Mapeamento das entidades Estoque e Produto</mark>** 

O suporte a persistência de dados de estoque dependerá também da implementação e configuração das anotações de mapeamento, tanto na classe **Estoque** quanto na classe **Produto** . 



<!-- Start of picture text -->
Acesse o projeto<br>estoque-api-25-mor-estoque-produto  no Github.<br><!-- End of picture text -->

O código a seguir mostra inicialmente o **Enum ESituacao** que será necessário para a classe **Estoque** . O **Enum** não requer qualquer anotação para mapeamento, afinal, não será persistente em banco. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**188** 



**<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; public enum ESituacao { ATIVO("Ativo"), INATIVO("Inativo"), BLOQUEADO("Bloqueado"); private String descricao; private ESituacao(String descricao) { this.descricao = descricao; } public String getDescricao() { return descricao; } }** 

No próximo código, a implementação da classe **Estoque** . 

**<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //considerar a importação de pacotes de classes @Entity public class Estoque { @Id @Column(name = "id_produto") private int id; private int quantidade;//quantidade atual @Column(name = "qtd_maxima") private int quantidadeMaxima; @Column(name = "qtd_minima") private int quantidadeMinima; @Enumerated(EnumType.STRING) @Column(name = "situacao") private ESituacao eSituacao = ESituacao.ATIVO; @OneToOne @MapsId // Garante que o id do Estoque seja igual ao id do Produto @JoinColumn(name = "id_produto") private Produto produto;** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**189** 



**// Método para associar o Produto ao Estoque public void setProduto(Produto produto) { this.produto = produto; } //Considerar métodos getters e setters. //Não implementar o método setQuantidade para garantir a integridade // do atributo pelo encapsulamento respeitando as regras de negócio do // dos métodos repor e retirar. public void repor(int quantidade) throws Exception { if (this.eSituacao != ESituacao.ATIVO) { throw new IllegalStateException( "Estoque inativo ou bloqueado, retirada não permitida."); } if (this.quantidade + quantidade > this.quantidadeMaxima) { throw new Exception( "Quantidade excede o máximo permitido no estoque"); } this.quantidade += quantidade; } public void retirar(int quantidade) throws Exception { if (this.eSituacao != ESituacao.ATIVO) { throw new IllegalStateException( "Estoque inativo ou bloqueado, retirada não permitida."); } if (this.quantidade - quantidade < 0) { throw new Exception("Quantidade insuficiente no estoque"); } this.quantidade -= quantidade; } }** 

Algumas implementações na classe **Estoque** merecem atenção, como por exemplo, além das anotações, os métodos **repor** e **retirar** que implementam as regras de negócio para a movimentação do estoque. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**190** 



**@Id** - Determina o atributo **id** será mapeado como chave primária. Note que, pelo fato de usar o próprio **id** do produto como chave primária, este atributo não foi anotado com @GeneratedValue. 

**@Column** ( **name** = **"id_produto"** )  - É necessário para mapear o atributo **id** da classe **Estoque** com o atributo **id_produto** da tabela **estoque** (observe o nome dos atributos no script para criação da tabela **estoque** , eles não são idênticos aos atributos declarados na classe, portanto, é necessário usar a anotação **@Column** ( **name** = **"atributo_da_tabela"** ) para mapear os atributos). 

**@Column** ( **name** = **"qtd_maxima"** )  - Mapeamento do atributo **quantidadeMaxima** para **qtd_maxima** da tabela **estoque** . 

**@Column** ( **name** = **"qtd_minima"** ) - Mapeamento do atributo 

**quantidadeMinima** para **qtd_minima** da tabela **estoque** . 

**@Enumerated** ( **EnumType.STRING** ) - Anotação para mapeamento de atributo do tipo **enum** . 

**@Column** ( **name = "situacao"** )  - Mapeamento do atributo **eSituacao** para **situacao** da tabela **estoque** . 

**@OneToOne** - Determina a relação **um-para-um** entre **Estoque** e **Produto** . 

**@MapsId** - Faz o mapeamento das entidades pelo **id** do produto. 

**@JoinColumn** ( **name = "id_produto"** ) - Faz o mapeamento do **id** do produto com o **id_produto** na tabela **estoque** , garantido que o id do estoque seja o mesmo do produto. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**191** 



**repor** ( **int quantidade** )  - Recebe uma quantidade de entrada que será aumentada à quantidade atual do estoque. Isso só ocorre se a situação do estoque do produto for **ATIVO** e se a quantidade de entrada somada a quantidade atual for menor ou igual a quantidade máxima (limite máximo do estoque). 

**retirar** ( **int quantidade** )   - Recebe uma quantidade de entrada que será diminuída da quantidade atual. Essa operação só ocorre quando a situação do estoque do produto for **ATIVO** e se a quantidade de entrada subtraída da quantidade atual for maior ou igual a zero. 

Em ambos os casos, **repor** ou **retirar** , no caso de a condição não ser satisfeita uma exceção é lançada com uma mensagem personalizada. 

O código a seguir mostra os ajustes na classe **Produto** para o relacionamento de associação por composição com a classe **Estoque** . 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //Considerar a importação dos pacotes de classes @Entity public class Produto { @Id @GeneratedValue(strategy = GenerationType.IDENTITY)** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**192** 



**private Integer id; private String nome; private String descricao; private BigDecimal preco; @ManyToOne @JoinColumn(name = "id_categoria") private Categoria categoria; @ManyToOne @JoinColumn(name = "id_fornecedor") @JsonIgnoreProperties("produtos") private Fornecedor fornecedor; @OneToOne(mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY) private Estoque estoque; public Produto() { this.estoque = new Estoque(); // Associação por composição this.estoque.setProduto(this);// Associao produto ao estoque } public Estoque getEstoque() { return estoque; } //Considerar os métodos getters e setters //Considerar ainda os métodos equals e hashCode }** 

No código anterior, tirando as declarações que já foram explicadas para associação do **Produto** com **Categoria** e **Fornecedor** , a novidade está nas seguintes instruções: 

**1** **<mark>@OneToOne(cascade = CascadeType.ALL,</mark> orphanRemoval = true, fetch = FetchType.LAZY)** - Faz o mapeamento de **_um-para-um_** com a entidade **_estoque_** . As propriedades **cascade = CascadeType.ALL, orphanRemoval = true** determinam que tanto a atualização quanto remoção de produtos implica diretamente no estoque, por exemplo, uma exclusão de **produto** , exclui também o seu **estoque** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**193** 





<!-- Start of picture text -->
this.estoque = new Estoque(this);  - Este código<br>2 no construtor de  Produto  faz com que uma nova<br>instância de  Produto  tenha imediatamente, por<br>composição , o seu  Estoque .<br><!-- End of picture text -->



<!-- Start of picture text -->
this.estoque.setProduto(this)  - Associa o<br>3 produto ao estoque que foi instanciado pelo<br>construtor de produto.<br><!-- End of picture text -->

Realizada essas implementações, é preciso fazer o registro de um novo **Produto** , e sem qualquer alteração na interface **ProdutoRepository** e na classe **ProdutoController** , o estoque já será criado. 



<!-- Start of picture text -->
Vamos fazer um experimento?<br>Deu bug?<br><!-- End of picture text -->

Executando o projeto e utilizando o **Postman** , você vai inicialmente fazer uso das requisições HTTP POST de produto para cadastrar um novo produto. 

Se você usou **Flyway** para criar a tabela de estoque e alguns registros similares ao que é mostrado na figura a seguir, pode ser que isso não deixe seu projeto executar, por isso, remova os registros e execute o projeto novamente. 





<!-- Start of picture text -->
Figura - Registros no histórico do flyway que precisam ser removidos<br>Fonte: Elaborada pelo autor (2024).<br><!-- End of picture text -->

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**194** 



As duas figuras seguintes mostram, respectivamente, a requisição e a resposta HTTP POST para criar um produto. Primeiramente, observe que no corpo da requisição não há menção a qualquer informação do **estoque** , pois esse será criado automaticamente pela **composição** . 



Figura - Requisição HTTP POST para criar um novo produto com estoque Fonte: Elaborada pelo autor (2024). 

Por outro lado, analisando o corpo da resposta da requisição, o **estoque** do **produto** será evidente, contendo inclusive o mesmo **id** de **produto** . 



Figura - Corpo da resposta HTTP POST de produto com o estoque Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**195** 



Os dados registrados, tanto para produto quanto para estoque, podem também serem observados pelo **MySQL Workbench** , conforme mostra a próxima figura. 



Figura - Produto de id = 20 na tabela **produto** 

Fonte: Elaborada pelo autor (2024). 

Continue acompanhando. 



Figura - Estoque do produto de id = 20 na tabela **estoque** 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**196** 



Da mesma forma, se desejar fazer atualizações ou remoção, deve fazer por meio de um objeto **Produto** . Pela **composição** e pela propriedade **cascade = CascadeType.ALL** da anotação **@OneToOne** , os efeitos serão aplicados também em estoque. 

Figura - Exclusão do produto de id = 20 

Fonte: Elaborada pelo autor (2024). 

A operação anterior removerá também o estoque. A figura a seguir mostra que o produto de **id = 20** e seu respectivo estoque não existem mais. 



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

O próximo passo do experimento consiste em atualizar um registro, alterando a situação do estoque de **ATIVO** para **INATIVO** . 

Primeiramente, será inserido um novo registro, conforme mostra a figura. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**197** 





Figura - Inserção de um novo produto por meio de uma requisição HTTP Fonte: Elaborada pelo autor (2024). 

O novo registro pode ser pesquisado pelo **MySQL Workbench** . Observe que a situação está como **ATIVO** . 



Figura - Pesquisa no banco de dados do novo produto com situação do estoque Ativo Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**198** 



Conforme mostra a próxima figura, usando a requisição HTTP PUT para atualizar o registro, você vai atualizar e enviar no corpo da mensagem a situação **INATIVO** para o produto de **id 21** . 



Figura - Atualização da situação do estoque para INATIVO 

Fonte: Elaborada pelo autor (2024). 

O corpo da resposta da requisição, conforme mostra a figura seguinte, já apresenta a nova situação do estoque do produto de **id 21** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**199** 



Figura - Corpo da resposta da requisição de PUT 

Fonte: Elaborada pelo autor (2024). 

Essa atualização pode ser observada também na base de dados. A figura a seguir apresenta a pesquisa ao produto com seu respectivo estoque diretamente na base de dados. 



Figura - Estoque do produto de id = 21 com situação atualizada para INATIVO 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**200** 



O próximo passo será a implementação dos **endpoints** para a movimentação do estoque de produtos. 

###### **<mark>Movimentação do estoque</mark>** 

Nesta etapa, serão implementados os **endpoints** para reposição e retirada de quantidade de estoque de produtos. 



Acesse o projeto <mark>estoque-api-26-estoque-movimentacao</mark> no Github. 

O código a seguir apresenta os métodos **reporEstoque** e **retirarEstoque** na classe **ProdutoController** para atender requisições HTTP PUT **(@PutMapping** ) e atualizar a quantidade de estoque de um determinado **produto** dado o seu **id** . 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considerar a importação de pacotes de classes @RestController public class ProdutoController { private ProdutoRepository produtoRepository; private CategoriaRepository categoriaRepository; private FornecedorRepository fornecedorRepository; public ProdutoController(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository, FornecedorRepository fornecedorRepository) { this.produtoRepository = produtoRepository; this.categoriaRepository = categoriaRepository; this.fornecedorRepository = fornecedorRepository; }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**201** 



**//Considerar os métodos para CRUD de produto. . . @PutMapping("/produtos/{id}/repor") public Produto reporEstoque(@PathVariable Integer id, @RequestParam int quantidade) throws Exception { Produto produto = produtoRepository.findById(id) .orElseThrow(() -> new Exception("Produto não encontrado")); produto.getEstoque().repor(quantidade); return produtoRepository.save(produto); } @PutMapping("/produtos/{id}/retirar") public Produto retirarEstoque(@PathVariable Integer id, @RequestParam int quantidade) throws Exception { Produto produto = produtoRepository.findById(id) .orElseThrow(() -> new Exception("Produto não encontrado")); produto.getEstoque().retirar(quantidade); return produtoRepository.save(produto); } }** 

Com relação ao código anterior, as observações a serem feitas, em relação aos métodos para repor e retirar quantidades do estoque de produto, são listadas a seguir. 

**@PutMapping("/produtos/{id}/repor")** - Define um **endpoint** para requisição HTTP PUT, onde o recurso é identificado por **produtos** seguido do **{id}** e a operação **repor** . 

**@PathVariable Integer id** - Faz o mapeamento do parâmetro da requisição **{id}** para o parâmetro **_id_** Java. 

**@RequestParam int quantidade** - Espera um parâmetro de entrada que deve ser enviado na requisição, juntamente com o recurso da requisição (por exemplo: localhost:8081/produtos/22/repor?quantidade=5, onde quantidade=5, é o parâmetro de entrada). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**202** 



**produtoRepository.findById(id)** - Localiza o produto pelo **id** na base de dados. 

**orElseThrow(() -> new Exception("Produto não encontrado"))** - Se o produto não for localizado, é lançada uma exceção de retorno. 

**produto.getEstoque().repor(quantidade)** - Se o produto for encontrado pelo **_id_** , o **_método repor_** do **_estoque_** do produto é chamado para atualizar o estoque. 

**return produtoRepository.save(produto)** - Atualiza o produto e seu respectivo estoque na base de dados e retorna o objeto atualizado. 

Essas mesmas instruções cabem também para o método **retirarEstoque** , com a diferença do nome do identificador do recurso ( **/produtos/{id}/retirar** ) e a chamada do método **retirar** do **estoque** do **produto** . 

Realizada a implementação dos **endpoints** para movimentação do estoque, serão feitos alguns experimentos por meio do **Postman** . 

Para executar os experimentos é preciso criar um produto, conforme mostra a figura seguinte. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**203** 





Figura - Requisição para criação de um novo produto Fonte: Elaborada pelo autor (2024). 

O **produto** criado com seu respectivo **estoque** , de id 22, é retornado no corpo da mensagem de resposta, conforme mostra a próxima figura. 



Figura - Resposta à requisição com novo produto e estoque 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**204** 



Tendo o novo produto, será feita agora a requisição HTTP PUT para atualização das quantidades máxima e mínima do estoque. Essa demonstração é visível na figura seguinte, onde os atributos **quantidadeMaxima** e **quantidadeMinima** recebem, respectivamente, os valores **100** e **10** . 



Figura - Requisição de atualização para estabelecer limites máximo e mínimo do estoque Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**205** 



Enviada a requisição, o corpo da resposta da requisição traz o produto com o estoque atualizado. A próxima figura apresenta a resposta da requisição. 



Figura - Limites de estoque atualizados Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**206** 



Tendo o produto definido é possível realizar a movimentação do estoque. O primeiro teste será uma operação de reposição. Para isso, você enviará a quantidade como parâmetro da requisição ( **query params** - identificado pela anotação **@RequestParam** na classe **ProdutoController** ). A figura seguinte mostra a requisição e a resposta. 



Figura - Requisição para movimentação de reposição do estoque de um produto 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**207** 



Na figura anterior, inicialmente (1) é informado o parâmetro de nome quantidade com valor 10 (identificado como **_@RequestParam_** no método **_reporEstoque_** na classe **_ProdutoController_** ). Preenchendo o parâmetro é possível observar a URL da requisição (2) contendo a URI “produtos/22/repor?quantidade=10” com o parâmetro **quantidade** da requisição “?quantidade=10”. Enviada a requisição, o corpo da resposta deve trazer o estoque do produto atualizado (3). 

Na próxima figura, você verá a tentativa de **repor** uma quantidade acima do limite máximo, o que causa uma exceção à regra e ela é retornada no corpo da resposta da requisição. 



Figura - Tentativa de reposição de quantidade além dos limites do estoque Fonte: Elaborada pelo autor (2024). 

A requisição de retirada, conforme mostra a próxima figura, segue o mesmo procedimento, com a simples diferença de que o recurso da requisição deve ser chamado de “retirar”. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**208** 





Figura - Requisição para movimentação de retirada do estoque de um produto Fonte: Elaborada pelo autor (2024). 

Visto a implementação dos endpoints para CRUD de **Categoria** , **Produto** , **Fornecedor** e **Estoque** , e a movimentação de **Estoque** . Nas próximas etapas, serão feitas algumas implementações visando a otimização e boas práticas no desenvolvimento da API. 

###### **<mark>Mão na Massa</mark>** 

Mas, antes de prosseguir, aproveite para ir até a sala da UC e acessar o primeiro desafio! 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**209** 



## **<mark>Otimização do projeto</mark>** 

Nesta parte do estudo serão utilizados alguns recursos visando a otimização e aplicação de boas práticas no desenvolvimento de REST APIs. 

#### **<mark>Lombok</mark>** 

O **Projeto Lombok** é uma biblioteca Java que simplifica a criação de código repetitivo, como **getters** , **setters** , **construtores** , **equals** , **hashCode** , e **toString** , entre outros. Com anotações, como @Getter, @Setter, @NoArgsConstructor e @AllArgsConstructor, o Lombok gera automaticamente esse código em tempo de compilação, deixando as classes mais limpas e fáceis de ler. 

Além disso, Lombok melhora a produtividade, reduzindo a quantidade de código boilerplate, e facilita a manutenção, tornando o código mais conciso e focado na lógica de negócio. 

Em Java, por exemplo, são comuns métodos como **getters** e **setters** , **equals** , **hashCode** , **toString** , e **construtores** , que precisam ser definidos repetidamente para várias classes. 

###### **Cyberpedia** 

**Código boilerplate:** é o código repetitivo e padronizado que é necessário para implementar uma determinada funcionalidade, mas que não adiciona valor direto à lógica de negócios. 

Algumas IDEs de programação já incorporam a extensão **Lombok** , o que não exige qualquer instalação. No entanto, no Spring Tool Suite é necessária uma instalação. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**210** 





O passo a passo da configuração do **Lombok** na IDE STS pode ser encontrado na IA Tech, recurso disponível na Medium. Clique no botão para acessar. **Acesse** 

Além da configuração do **Lombok** na IDE, é necessário também adicionar a dependência no projeto, isto é, no arquivo **pom.xml** . 



<!-- Start of picture text -->
Acesse o projeto  estoque-api-27-lombok  no<br>Github.<br><!-- End of picture text -->

Acompanhe o código. 



<!-- Start of picture text -->
</> Código na área<br><dependency><br><groupId>org.projectlombok</groupId><br><artifactId>lombok</artifactId><br></dependency><br><!-- End of picture text -->

O **Lombok** é útil somente no tempo de compilação, por isso, é preciso remover a dependência do arquivo de distribuição do projeto, escrevendo no **pom.xml** uma tag **exclude** na tag **configuration** dentro de **plugin** , conforme mostra o código a seguir. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**211** 





<!-- Start of picture text -->
</> Código na área<br><plugin><br>   <groupId>org.springframework.boot</groupId><br>   <artifactId>spring-boot-maven-plugin</artifactId><br><!--exclusão do lombok do pacote de distribuição--><br><!--Lombok é útil apenas para o tempo de compilação--><br><configuration><br><excludes><br><exclude><br><groupId>org.projectlombok</groupId><br><artifactId>lombok</artifactId><br></exclude><br></excludes><br></configuration><br></plugin><br><!-- End of picture text -->

A seguir as classes de domínio do projeto serão atualizadas com anotações **Lombok** . O código a seguir é a classe **Categoria** . 

**<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //Considerar demais importação de pacotes de classes. import lombok.EqualsAndHashCode; import lombok.Getter; import lombok.Setter; @Getter @Setter @EqualsAndHashCode(onlyExplicitlyIncluded = true) //@EqualsAndHashCode(of = "id") //alternativa de uso @Entity public class Categoria { @EqualsAndHashCode.Include @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id; private String descricao; }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**212** 



No código anterior, as seguintes anotações são necessárias para a geração de código pelo **Lombok** : 

**<mark>@Getter</mark>** <mark>- Cria todos os métodos</mark> _<mark>getters</mark>_ <mark>.</mark> 

**<mark>@Setter</mark>** <mark>- Utilizado para criar todos os métodos</mark> _<mark>setters</mark>_ <mark>.</mark> 

**@EqualsAndHashCode(onlyExplicitlyIncluded = true)** - Faz a implementação dos métodos _equals_ e _hashCode_ tendo um atributo como referência que deve ser explicitado no código. **@EqualsAndHashCode.Include** - Determina que o atributo **_id_** será incluído como a referência para a criação dos métodos _equals_ e _hashCode_ . 

A partir dessas configurações, os métodos **getters** , **setters** , **equals** e **hashcode** não precisam mais da implementação, pois o **Lombok** cuidará disso. Construtores de classes também podem ser gerados pelo **Lombok** , no entanto, neste caso, não se aplica. 

A classe seguinte trata da configuração **Lombok** para **Produto** . 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //Considerar demais importação de pacotes de classes. import com.fasterxml.jackson.annotation.JsonIgnoreProperties; import lombok.EqualsAndHashCode; import lombok.Getter; import lombok.Setter;** 

**//Getter e Setter no escopo da classe, //vale para todos os atributos.** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**213** 



**@Getter @Setter @EqualsAndHashCode(onlyExplicitlyIncluded = true) @Entity public class Produto { @EqualsAndHashCode.Include @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id; private String nome; private String descricao; private BigDecimal preco; @ManyToOne @JoinColumn(name = "id_categoria") private Categoria categoria; @ManyToOne @JoinColumn(name = "id_fornecedor") @JsonIgnoreProperties("produtos") private Fornecedor fornecedor; @Getter // fará somente o getEstoque @OneToOne(mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY) @JsonIgnoreProperties("produto") private Estoque estoque; public Produto() { this.estoque = new Estoque(); // Associação por composição this.estoque.setProduto(this); } }** 

Na classe produto a observação a se fazer é a anotação @Getter junto ao atributo **estoque** , explicitando ao **Lombok** para apenas criar o método **getEstoque** . 

O próximo código é a implementação da classe **Fornecedor** com **Lombok** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**214** 



###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //Considerar demais importação de pacotes de classes. import com.fasterxml.jackson.annotation.JsonIgnoreProperties; import lombok.EqualsAndHashCode; import lombok.Getter; import lombok.Setter; @Getter @Setter @EqualsAndHashCode(onlyExplicitlyIncluded = true) @Entity public class Fornecedor { @EqualsAndHashCode.Include @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id; private String nome; private String email; private String fone; @OneToMany(mappedBy="fornecedor") @JsonIgnoreProperties("fornecedor") private List<Produto> produtos = new ArrayList<>(); public void add(Produto produto) { this.produtos.add(produto); produto.setFornecedor(this); } public void remove(Produto produto) { this.produtos.remove(produto); produto.setFornecedor(null); } }** 

Na classe **Fornecedor** , nada demais, além das anotações **Lombok** . Observe que os métodos add e remove permanecem, haja vista que uma regra de negócio implementada pelo programador. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**215** 



A classe **Estoque** com as anotações **Lombok** é mostrada no próximo código. 

**<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //Considerar demais importação de pacotes de classes. import com.fasterxml.jackson.annotation.JsonIgnoreProperties; import lombok.EqualsAndHashCode; import lombok.Getter; import lombok.Setter; @Getter @Setter @EqualsAndHashCode(onlyExplicitlyIncluded = true) @Entity public class Estoque { @EqualsAndHashCode.Include @Id @Column(name = "id_produto") private int id; @Getter //Lombok implementa somente getQuantidade - preservar a integridade private int quantidade;//quantidade atual @Column(name = "qtd_maxima") private int quantidadeMaxima; @Column(name = "qtd_minima") private int quantidadeMinima; @Enumerated(EnumType.STRING) @Column(name = "situacao") private ESituacao eSituacao = ESituacao.ATIVO; @OneToOne @MapsId // Garante que o id do Estoque seja igual ao id do Produto @JoinColumn(name = "id_produto") @JsonIgnoreProperties("estoque") private Produto produto; public void repor(int quantidade) throws Exception { if (this.eSituacao != ESituacao.ATIVO) { throw new IllegalStateException( "Estoque inativo ou bloqueado, retirada não permitida."); } if (this.quantidade + quantidade > this.quantidadeMaxima) { throw new Exception( "Quantidade excede o máximo permitido no estoque"); }** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**216** 



**this.quantidade += quantidade; } public void retirar(int quantidade) throws Exception { if (this.eSituacao != ESituacao.ATIVO) { throw new IllegalStateException( "Estoque inativo ou bloqueado, retirada não permitida."); } if (this.quantidade - quantidade < 0) { throw new Exception("Quantidade insuficiente no estoque"); } this.quantidade -= quantidade; } }** 

O código da classe **Estoque** merece atenção para a anotação **@Getter** sobre o atributo **quantidade** , que determina que apenas o método **getQuantidade** seja implementado. Isso é realizado para garantir que apenas o método **repor** e **retirar** , que implementam regras de negócios, possam mudar o valor do atributo **quantidade** . 

#### **<mark>Request Mapping</mark>** 

Uma anotação útil nas classes **Controller** é a **@RequestMapping** , que determina um nome comum no escopo de classe e passa a ser válido com um recurso central dos **endpoints** , não havendo a necessidade de repeti-los em todas as declarações de mapeamento de requisições HTTP nos métodos da API. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**217** 





Acesse o projeto <mark>estoque-api-28-request-mapping</mark> no Github. 

O código a seguir mostra a classe **ControllerProduto** , no entanto o projeto todo (disponível no GIT) está atualizado com **@RequestMapping** . 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considerar a importação de pacotes de classes import org.springframework.web.bind.annotation.RequestMapping; @RestController @RequestMapping("/produtos") //define um prefixo para todas as URLs mapeadas //pelos métodos dessa classe (GET, POST, …) public class ProdutoController { //Considerar a declaração das variáveis para repository e construtor // para inicializar as variáveis. @GetMapping //adota o prefixo “/produtos” de @RequestMapping public List<Produto> listar() { //códigos do método. . . } @GetMapping("/{id}")//adota o prefixo “/produtos” e complementa com “/id” //O mapeamento ficará “/produtos/{id}” public ResponseEntity<Produto> pesquisar(@PathVariable Integer id) { //códigos do método. . . } @PostMapping //adota o prefixo “/produtos” @ResponseStatus(HttpStatus.CREATED) public Produto inserir(@RequestBody Produto produto) { //códigos do método. . . } @PutMapping("/{id}") //adota o prefixo “/produtos” e complementa com “/id” public ResponseEntity<Produto> atualizar(@PathVariable Integer id, @RequestBody Produto produto) { //códigos do método. . . }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**218** 



**@DeleteMapping("/{id}") //adota o prefixo “/produtos” e complementa com “/id” public ResponseEntity<Void> remover(@PathVariable Integer id) { //códigos do método. . . } @PutMapping("/{id}/repor") //adota o prefixo “/produtos” e complementa //com “/{id}/repor” public Produto reporEstoque(@PathVariable Integer id, @RequestParam int quantidade) throws Exception { //códigos do método. . . } @PutMapping("/{id}/retirar") //adota o prefixo “/produtos” e complementa //com “/{id}/retirar” public Produto retirarEstoque(@PathVariable Integer id, @RequestParam int quantidade) throws Exception { //códigos do método. . . } }** 

No código anterior, a classe **ProdutoController** foi anotada com @RequestMapping("/produtos"). A partir disso, foram retiradas de todos os métodos de mapeamento HTTP o prefixo "/produtos", mantendo apenas, quando necessário, o complemento para identificar o URL do _endpoint_ , por exemplo: "/{id}" e "/{id}/retirar". Neste caso, obtendo o prefixo com o complemento tem-se "/produtos/{id}" e "/produtos/{id}/retirar". 

Esses ajustes também foram realizados nas classes controladoras **CategoriaController** e **FornecedorController** e estão disponíveis no <u><mark>GIT.</mark></u> Essas alterações não devem implicar em nada as requisições que foram feitas no **_Postman_** . 

#### **<mark>Jakarta Bean Validation</mark>** 

Até o presente momento, todos os passos para fazer uma requisição foram realizados com a devida atenção, principalmente aqueles que envolvem o envio de dados (inserção e atualização). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**219** 



###### **Deu bug?** 

**Mas você já se perguntou o que aconteceria se um dado não fosse fornecido corretamente?** 

Por exemplo, não fornecer valor ao atributo **nome** da tabela **produto** , cuja restrição é **not null** , ou extrapolar o limite de caracteres na entrada de dados (acima de 50 caracteres). 

Para lembrar, veja o script de criação da tabela **produto** na figura seguinte. 



Figura - Script SQL da tabela produto com as regras dos atributos Fonte: Elaborada pelo autor (2024). 

Considerando a tabela e a reflexão anterior, a seguir, será mostrada a tentativa de criação de produtos com entradas inválidas. A figura a seguir mostra a tentativa de criar um produto sem **nome** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**220** 





Figura - Entrada de valor inválido para o atributo nome (1) e exceção de resposta (2) Fonte: Elaborada pelo autor (2024). 

Na figura anterior, na marcação (1), observe que dada a entrada "nome": null, a resposta da requisição, marcação (2), é uma exceção dizendo que o atributo **nome** não pode ser **null** ([Column 'nome' cannot be null]). Além disso, é importante observar ainda o código de erro “500 Internal Server Error”. De fato, esse não é um erro de servidor, e sim um erro de usuário em relação a entrada de dados, portanto, este deveria ser uma resposta de código **400** . 

A próxima figura é a tentativa de enviar a requisição com o **nome** do produto acima de 50 caracteres. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**221** 





Figura - Entrada de valor inválido para o atributo nome (1) e exceção de resposta (2) Fonte: Elaborada pelo autor (2024). 

Na figura anterior, é mostrada a tentativa de enviar um nome com um número de caracteres maior do que o atributo da tabela suporta. Neste caso, a resposta é uma exceção, mostrando que o dado é muito longo para o campo **nome** , não permitindo que a transação ocorra. 

Para evitar que essas exceções ocorram e quando ocorrerem, para amenizar a situação você pode fazer uso do **Jakarta Bean Validation (JBV)** , que é uma especificação de validação de dados em Java, anteriormente conhecida como Java Bean Validation (JSR-303/JSR-380). No contexto do Spring, ele é integrado para validar dados em aplicações, especialmente ao validar entradas em APIs, formulários, ou regras de negócio. Ele ajuda a garantir que dados incorretos ou incompletos não cheguem ao banco de dados nem causem erros de processamento. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**222** 





Os detalhes sobre o Já os detalhes sobre o J **akarta Bean Hibernate Validator Validation** podem ser podem ser acessados encontrados no botão a no próximo botão. seguir. **Acesse Acesse** 

Em Spring, JBV é usado principalmente em: 



<!-- Start of picture text -->
4.<br><!-- End of picture text -->

###### **<mark>Controllers</mark>** 

<mark>Para validar dados de entrada em APIs RESTful.</mark> 

###### **<mark>5.</mark>** 



###### **<mark>Entidades do JPA</mark>** 

Para garantir que os dados salvos no banco estejam de acordo com as regras de negócio. 

###### **<mark>Formulários em Aplicações Web</mark>** 

**6.** Para garantir que os dados do formulário sejam válidos antes de serem processados. 

Entre as vantagens de sua aplicação, estão: 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**223** 



##### **01 Consistência de dados** 

Ajuda a aplicar as mesmas regras de validação em todos os pontos da aplicação. 

##### **Facilidade de uso 02** 

Anotações declarativas tornam a validação mais simples e legível. 

##### **03** 

###### **Integração com Spring Boot** 

O Spring Boot suporta Bean Validation de forma integrada, simplificando a configuração. 

Para fins de demonstração, as classes de domínio do projeto serão atualizadas para suportar JBV. 



Acesse o projeto <mark>estoque-api-29-jakarta-bean-validation</mark> no Github. 

Para fazer uso do **Jakarta Bean Validation** , é necessário adicionar uma dependência no arquivo **pom.xml** . Essa dependência é mostrada no seguinte código. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**224** 



###### **<mark></> Código na área</mark>** 

<dependency> <groupId>org.springframework.boot</groupId> <artifactId>spring-boot-starter-validation</artifact Id> </dependency> 

Feita a configuração no **pom.xml** , é necessário acertar anotar os atributos de classe de domínio para validar a entrada de dados com JBV. o código seguinte é a classe **Produto** com a anotação de validação dos atributos. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.model.domain; //Considere as demais importação de pacotes de classes import jakarta.validation.constraints.NotBlank; import jakarta.validation.constraints.NotNull; import jakarta.validation.constraints.Size; @Getter @Setter @EqualsAndHashCode(onlyExplicitlyIncluded = true) @Entity public class Produto { @EqualsAndHashCode.Include @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id; //não aceita valor em branco e nulo @NotBlank(message = "O nome do produto é obrigatório.") @Size(max = 50, message = "O nome não pode ter mais de 50 caracteres.") private String nome; @NotBlank(message = "A descrição do produto é obrigatória.") @Size(max = 200, message = "A descrição não pode ter mais de 200 caracteres.") private String descricao; @NotNull(message = "O preço do produto é obrigatório.") private BigDecimal preco;** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**225** 



**@NotNull(message = "A categoria do produto é obrigatório.") @ManyToOne @JoinColumn(name = "id_categoria") private Categoria categoria; @NotNull(message = "O fornecedor do produto é obrigatório.") @ManyToOne @JoinColumn(name = "id_fornecedor") @JsonIgnoreProperties("produtos") private Fornecedor fornecedor; // Construtor. . . }** 

No código anterior, existem as seguintes anotações: 

**01** 

**@NotBlank(message = "O nome do produto é obrigatório.")** 

Não aceitará valores em branco e nulos para o atributo anotado e retorna uma mensagem customizada ( **_message_** ) se não for preenchido qualquer valor. 

**@Size(max = 50, message = "O nome não pode ter mais de 50 caracteres.")** 

**02** 

Define o número máximo de caracteres para o atributo, e retorna uma mensagem customizada se isso acontecer. 

**03** 

**@NotNull(message = "A categoria do produto é obrigatório.")** 

Define que o atributo não pode ser nulo, neste caso, aplicado para variáveis numéricas e tipo **class** que não seja a String (por exemplo: preco, categoria e fornecedor). Caso o atributo, obrigatório, não tenha valor, retorna uma mensagem customizada. 

Também é necessário anotar com **@Valid** o parâmetro que recebe os dados da requisição no **Controller** , comumente o parâmetro anotado com **@RequestBody** . Assim sendo, será feita a atualização da classe **ProdutoController** conforme mostra 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**226** 



o código a seguir. 



<!-- Start of picture text -->
</> Código na área<br>package br.edu.ifsc.fln.vendas.api.controller;<br>//Considerar a importação de classes<br>@RestController<br>@RequestMapping("/produtos")<br>public class ProdutoController {<br>//Considere as demais implementações<br>//. . .<br>@PostMapping<br>@ResponseStatus(HttpStatus.CREATED)<br>public Produto inserir(@Valid @RequestBody Produto produto) {<br>//Considere as demais implementações do método<br>}<br>@PutMapping("/{id}")<br>public ResponseEntity<Produto> atualizar(@PathVariable Integer id,<br>@Valid @RequestBody Produto produto) {<br>//Considere as demais implementações do método<br>}<br>//Considere as demais implementações<br>}<br><!-- End of picture text -->

No código anterior, como já comentado, a anotação **@Valid** , é necessária para que o **Spring** possa fazer a validação de dados durante a requisição do **endpoint** . 

Realizada as atualizações no código, executando o projeto e realizando o teste no **Postman** , observe na figura seguinte, que a mensagem da resposta, ainda que seja uma exceção (que você vai aprender em breve) o código de retorno é mais apropriado, isto é, código **_400 Bad Request_** , que caracteriza uma entrada indevida do usuário da API. Desta forma, é bom destacar que a requisição não chega ir até a base de dados para a tentativa de armazenamento, a requisição já é interrompida na chamada do **endpoint** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**227** 





Figura - Requisição rejeitada pela entrada inválida de dados Fonte: Elaborada pelo autor (2024). 

O projeto disponível no GIT possui também as validações para os atributos das classes **Categoria** e **Fornecedor** (esta que faz uso da anotação **@Email** para validar a entrada de e-mail), e seus respectivos controllers para validação de dados. 

A seguir, você verá como é feito o tratamento de exceção para evitar que fornecedores diferentes tenham e-mails iguais. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**228** 



#### **<mark>Tratamento de Exceções</mark>** 

É preciso fazer o tratamento de exceções para tratar a duplicação de e-mail do cadastro de fornecedores. 



Esse tipo de situação se aplica também em outras situações, como por exemplo a manipulação indevida da quantidade de estoque de produtos. 

Para fazer o tratamento de exceções, inicialmente é importante criar um método na interface **FornecedorRepository** para localizar um **Fornecedor** dado o seu e-mail. Esse método será referência para identificar se já existe algum fornecedor cadastrado com um e-mail específico. 



Acesse o projeto <mark>estoque-api-30-exceptions</mark> no Github. 

O código a seguir mostra a declaração do método **_findByEmail_** na interface **FornecedorRepository** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**229** 



###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.repository; import java.util.Optional; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.stereotype.Repository; import br.edu.ifsc.fln.vendas.model.domain.Fornecedor; @Repository public interface FornecedorRepository extends JpaRepository<Fornecedor, Integer> { Optional<Fornecedor> findByEmail(String email); }** 

O próximo passo será a implementação de uma classe de exceção personalizada para ser usada como referência no lançamento de exceções deste projeto. Para isso, é interessante criar um pacote específico para as classes de exceções do projeto. Assim sendo, o pacote de **exceptions** será criado dentro do pacote **br.edu.ifsc.fln.vendas** conforme mostra a figura. 



Figura - Novo pacote exceptions para classes de Exceção Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**230** 



No pacote **exceptions** , você vai criar a classe **NegocioEstoqueException** , que se refere às exceções das regras de negócio do estoque. A seguir o código da classe de **NegocioEstoqueException** . 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.exceptions; public class NegocioEstoqueException extends RuntimeException { public NegocioEstoqueException(String message) { super(message); } }** 

Agora que a classe de exceção foi criada, você pode fazer uso dela para lançar exceções customizadas no contexto deste projeto. A seguir, o código apresenta a atualização dos métodos **_inserir_** e **_atualizar_** da classe **FornecedorController** , onde, antes de salvar um registro é verificado se o e-mail existe. Caso exista, uma exceção com uma mensagem customizada será lançada ( **throw new** ). 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considere a importação de pacotes de classe @RestController @RequestMapping("/fornecedores") public class FornecedorController { //Considere a implementação dos métodos já desenvolvidos @PostMapping @ResponseStatus(HttpStatus.CREATED) public Fornecedor inserir(@Valid @RequestBody Fornecedor fornecedor) { boolean haEmail = fornecedorRepository.findByEmail(fornecedor.getEmail()) .isPresent(); if (haEmail) { throw new NegocioEstoqueException( "Este email já existe e não pode ser utilizado!"); }** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**231** 



**fornecedor = fornecedorRepository.save(fornecedor); return fornecedor; } @PutMapping("/{id}") public ResponseEntity<Fornecedor> atualizar(@PathVariable Integer id, @Valid @RequestBody Fornecedor fornecedor) { boolean haEmail = fornecedorRepository.findByEmail(fornecedor.getEmail()) .filter(f -> !f.equals(fornecedor)) .isPresent(); if (haEmail) { throw new NegocioEstoqueException( "Este email já existe e não pode ser utilizado!"); } if (!fornecedorRepository.existsById(id)) { return ResponseEntity.notFound().build(); } else { fornecedor.setId(id); Fornecedor entidadeAtualizada = fornecedorRepository.save(fornecedor); return ResponseEntity.ok(entidadeAtualizada); } } }** 

A figura a seguir, mostra a tentativa de registrar um novo registro de fornecedor, porém usando um e-mail já cadastrado (1). Note que ao efetuar a requisição há o retorno da mensagem personalizada (2) gerada pela exceção 

**_NegocioEstoqueException_** . Desta forma, a transação com o banco de dados não será efetivada. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**232** 





Figura - Tentativa de inclusão de novo fornecedor com email já existente Fonte: Elaborada pelo autor (2024). 

Já a próxima figura é o envio de um e-mail diferente no corpo da requisição, o que retorna uma mensagem de sucesso no cadastro do novo fornecedor. 



Figura - Novo fornecedor com e-mail diferente 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**233** 



É importante também verificar a situação da atualização de registros. Neste caso, a figura a seguir mostra que se o e-mail for mantido, a requisição será aceita, pois se trata de uma atualização. 



Figura - Atualização de um fornecedor mantendo o e-mail Fonte: Elaborada pelo autor (2024). 

Por outro lado, a próxima figura mostra a tentativa de atualizar o e-mail, porém colocando um e-mail já existente, então a mensagem personalizada e exceção será retornada sem executar a operação na base de dados. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**234** 





Figura - Atualização de um registro usando um e-mail de outro fornecedor Fonte: Elaborada pelo autor (2024). 

Esse é mais um artefato que se deve usar em projetos, o tratamento de exceções em situações em que a integridade das regras de negócio do projeto podem ser violadas. A seguir, você verá mais um recurso visando à qualidade do projeto, a implementação de classes de serviço de domínio. 

#### **<mark>Classes de serviço de domínio</mark>** 

As classes de serviço de domínio (Domain Services), são classes que representam operações ou funcionalidades que pertencem à lógica de negócios da aplicação, mas que não se enquadram diretamente em uma única entidade ou objeto. Essas classes geralmente contêm lógica de negócio complexa que envolve múltiplas entidades, mantendo o foco na coesão e na clareza do código. Elas são úteis também para tirar do controller as implementações de regras de negócio, principalmente em projetos maiores. 

As classes de serviços de domínio são desejáveis nas seguintes situações: 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**235** 





**Ações que Envolvem Múltiplas Entidades** 

Quando uma operação requer dados ou processos de mais de uma entidade, como em uma operação de pagamento que envolve um cliente e um pedido. 



**Lógica de Negócio Complexa** 

Em cenários em que a lógica é difícil de manter nas próprias entidades, ou onde seria inadequado expandir as responsabilidades delas com métodos adicionais. 



**Isolamento de Lógica** 

Domain Services ajudam a centralizar a lógica de negócio, deixando as entidades mais limpas e com foco em atributos e métodos essenciais para o seu funcionamento. 

‘ 

Exemplos de aplicação de classes de serviço de domínio seriam as classes para **cadastrar** entidades (persistir na base de dados), que às vezes requerem validação ou que até mesmo necessitam de regras de negócios para concretizar o armazenamento de dados. Também, podem ser úteis em operações que envolvam cálculos e processos do sistema. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**236** 



Por exemplo, em um sistema de vendas, um serviço de domínio chamado MovimentacaoDeEstoqueService poderia ter métodos para a realização da reposição e retirada de quantidades de produtos de acordo com as regras de negócio do projeto. Esses processos envolveriam as classes como Produto e Estoque, mas a lógica de cálculo de movimentação de estoque em si pertence ao domínio de estoque, e não a uma única entidade. 

A seguir, será feita a atualização do projeto com as implementações de classes de serviço. Primeiramente, será criado o pacote **service** para organizar as classes. A figura mostra a criação deste pacote. 



Figura - Criação do pacote service 

Fonte: Elaborada pelo autor (2024). 

Acompanhe o conteúdo para saber mais detalhes. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**237** 





Acesse o projeto <mark>estoque-api-31-domain-service</mark> no Github. 

O próximo passo será a implementação da classe **CadastroProdutoService** , onde serão inseridos os métodos **salvar** e **excluir** . Esses métodos terão a responsabilidade de fazer essas transações com o banco de dados, portanto, é preciso tirar essa mesma responsabilidade da classe **ProdutoController** . A classe **ProdutoController** deverá então, ao invés de fazer uma transação direta com o banco de dados por meio do **repository** , usar a classe **CadastroProdutoService** . 



Em um primeiro momento, pode parecer que apenas existe mais trabalho e uma classe a mais está sendo criada, mas é importante levar em conta que o projeto pode crescer e tomar outras dimensões. Desta forma, o objetivo é tornar tanto a classe **service** quanto a **controller** mais coesas, cada qual com sua responsabilidade e, consequentemente, o projeto mais escalável. 

No código a seguir está a classe **CadastroProdutoService** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**238** 



###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.service; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; //Considere as demais importações de pacotes de classes** 

**@AllArgsConstructor @Service public class CadastroProdutoService {** 

**private final ProdutoRepository produtoRepository; private final CategoriaRepository categoriaRepository; private final FornecedorRepository fornecedorRepository; //IMPORTANTE: //import org.springframework.transaction.annotation.Transactional @Transactional public Produto salvar(Produto produto) { produto = produtoRepository.save(produto); Optional<Categoria> c = categoriaRepository.findById(produto.getCategoria().getId()); produto.setCategoria(c.get()); Optional<Fornecedor> f = fornecedorRepository.findById(produto.getFornecedor().getId()); produto.setFornecedor(f.get()); return produto; } @Transactional public void excluir(Integer id) { produtoRepository.deleteById(id); } }** 

Acompanhe as observações evidentes no código da classe **CadastroProdutoService** : 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**239** 



**@AllArgsConstructor** - Anotação para **Lombok** que cria o método construtor com todos os atributos de classe. Nesta situação, o método construtor com esta característica é importante para a injeção de dependências do **Spring** , o que faz automaticamente a instanciação de todos os atributos da classe. Esta é uma técnica utilizada para não utilizar **@Autowired** . 

**@Service** - Esta anotação, do pacote 

**org.springframework.transaction.annotation** , é necessária para tornar a classe um componente do tipo **Service** para o **Spring** . 

**@Transactional** - Determina que os métodos com essa anotação controlem a transação com o banco de dados. Em casos de falhas na transação, o framework SDJPA cuida de executar **rollback** na transação garantindo que não haja violação na integridade de dados. 

**salvar** - Método para salvar um registro no banco de dados por meio de **produtoRepository** . Observe que as instruções desse método são exatamente as mesmas que antes estavam implementadas nos métodos **inserir** e **atualizar** na classe **ProdutoController** . Neste caso, o método implementa a regra de negócio para inserir um novo registro ou atualizar um já existente, o que antes se repetia em dois métodos distintos no **controller** . Com isso pode-se observar uma das vantagens de implementar as classes de serviço de domínio. 

**excluir** - Método para executar a transação com **repository** para excluir um registro. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**240** 



O próximo código é a classe **ProdutoController** fazendo uso da classe 

**CadastroProdutoService** por meio do atributo **cadastroProdutoService** . 

**<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considere a importação de pacotes de classe @AllArgsConstructor @RestController @RequestMapping("/produtos") public class ProdutoController { private CadastroProdutoService cadastroProdutoService; private ProdutoRepository produtoRepository; private MovimentacaoDeEstoqueService movimentacaoDeEstoqueService; //Considere os métodos de pesquisa de dados** 

**@PostMapping @ResponseStatus(HttpStatus.CREATED) public Produto inserir(@Valid @RequestBody Produto produto) { //produto = produtoRepository.save(produto); //Optional<Categoria> c = //categoriaRepository.findById(produto.getCategoria().getId()); //produto.setCategoria(c.get()); //Optional<Fornecedor> f = //fornecedorRepository.findById(produto.getFornecedor().getId()); //produto.setFornecedor(f.get()); produto = cadastroProdutoService.salvar(produto); return produto; } @PutMapping("/{id}") public ResponseEntity<Produto> atualizar(@PathVariable Integer id, @Valid @RequestBody Produto produto) { if (!produtoRepository.existsById(id)) { return ResponseEntity.notFound().build(); } else { //Optional<Categoria> c = //categoriaRepository.findById( //entidadeAtualizada.getCategoria().getId()); //entidadeAtualizada.setCategoria(c.get()); //Optional<Fornecedor> f = //fornecedorRepository.findById(** 



**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**241** 



<!-- Start of picture text -->
//entidadeAtualizada.getFornecedor().getId());<br>//entidadeAtualizada.setFornecedor(f.get());<br>produto.setId(id);<br>Produto entidadeAtualizada =<br>cadastroProdutoService.salvar(produto);<br>return ResponseEntity.ok(entidadeAtualizada);<br>}<br>}<br>@DeleteMapping("/{id}")<br>public ResponseEntity<Void> remover(@PathVariable Integer id) {<br>if (!produtoRepository.existsById(id)) {<br>return ResponseEntity.notFound().build();<br>} else {<br>cadastroProdutoService.excluir(id);<br>return ResponseEntity.noContent().build();<br>}<br>}<br>//Considere os métodos repor e retirar. . .<br>}<br><!-- End of picture text -->

Para o código da classe **ProdutoController** uma observação a se fazer é a declaração do atributo **cadastroProdutoService** , que será útil para executar as operações de inserção, atualização e remoção de produto por meio de um objeto de serviço de domínio, o que pode ser observado nos métodos **inserir** , **atualizar** e **remover** . 

Outra observação importante são as linhas de instruções comentadas, tanto no método **inserir** quanto **atualizar** . Essas instruções são regras de negócios comuns que foram transferidos para um único código, no método **salvar** da classe **CadastroProdutoService** , evidenciando assim mais clareza e coesão da classe, além de um apresentar um certo nível de reaproveitamento. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**242** 



O exemplo de código a seguir é uma classe de serviço para a manipulação da quantidade de estoque de produtos, onde são implementadas as regras de negócio para reposição e retirada de quantidades do estoque. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.service; //Considere a importação de pacotes de classes @AllArgsConstructor @Service public class MovimentacaoDeEstoqueService { private final ProdutoRepository produtoRepository; public Produto buscarProdutoPorId(Integer id) throws Exception { return produtoRepository.findById(id) .orElseThrow(() -> new Exception("Produto não encontrado")); } @Transactional public Produto reporEstoque(Integer produtoId, int quantidade) throws Exception { Produto produto = buscarProdutoPorId(produtoId); produto.getEstoque().repor(quantidade); // Lógica na classe Estoque return produtoRepository.save(produto); // Salva as mudanças } @Transactional public Produto retirarEstoque(Integer produtoId, int quantidade) throws Exception { Produto produto = buscarProdutoPorId(produtoId); produto.getEstoque().retirar(quantidade); // Lógica na classe Estoque return produtoRepository.save(produto); // Salva as mudanças } }** 

A partir da implementação da classe **MovimentacaoDeEstoqueService** para movimentação de quantidades de estoque, é necessário atualizar os métodos **repor** e **retirar** da classe **ProdutoController** para fazer uso dos métodos de serviço. O próximo código mostra a implementação dos ajustes destes métodos. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**243** 



###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considere a importação de pacotes de classes @AllArgsConstructor @RestController @RequestMapping("/produtos") public class ProdutoController { private CadastroProdutoService cadastroProdutoService; private ProdutoRepository produtoRepository; private MovimentacaoDeEstoqueService movimentacaoDeEstoqueService; //Considere a implementação dos métodos/endpoints para CRUD @PutMapping("/{id}/repor") public Produto reporEstoque(@PathVariable Integer id, @RequestParam int quantidade) throws Exception { return movimentacaoDeEstoqueService.reporEstoque(id, quantidade); } @PutMapping("/{id}/retirar") public Produto retirarEstoque(@PathVariable Integer id, @RequestParam int quantidade) throws Exception { return movimentacaoDeEstoqueService.retirarEstoque(id, quantidade); } }** 

Considerando que as classes de serviço para cadastro de **categoria** e **fornecedor** , assim como as modificações em seus respectivos **controllers** , seguem a mesma linha de raciocínio de Produto, essas dispensam maiores comentários, no entanto estão disponíveis no GIT. 

Visando otimizar ainda mais o projeto, esse é o momento para aprender sobre classes **DTO (Data Transfer Object)** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**244** 



#### **<mark>Classes DTO</mark>** 

As classes DTO (Data Transfer Objects) são classes usadas para transportar dados entre processos ou camadas de uma aplicação. No contexto de uma API, as DTOs ajudam a organizar e controlar os dados que são expostos aos clientes, sem que esses clientes tenham acesso direto às entidades de domínio (Domain Model) da aplicação. Por meio das classes DTO é possível isolar as classes de modelo de representação de recursos (Representation Model) das classes de domínio. Isso é útil para dar uma certa proteção aos atributos que são exibidos ao consumidor da API, bem como, evitar a quebra de contrato daquilo que a API deve fornecer e das regras de negócios que devem ser mantidas por detrás da aplicação. 

Na arquitetura de uma aplicação, o Domain Model representa o núcleo da lógica de negócios, com classes que encapsulam o comportamento e os dados do domínio. Já o Representation Model representa a forma como os dados são expostos aos clientes, frequentemente por meio de DTOs. A separação entre os dois modelos é importante para: 

**<mark>01 Encapsulamento</mark>** 

Proteger a lógica de negócios e as entidades de alterações externas, evitando que mudanças na estrutura interna da aplicação afetem a interface pública. 

###### **<mark>02 Redução do Acoplamento</mark>** 

Manter a independência entre a lógica de negócios e o modo como os dados são exibidos ou consumidos, facilitando alterações em uma camada sem impacto direto na outra. 

###### **<mark>03</mark> Facilidade de Personalização** 

Permitir que o Representation Model se adapte facilmente aos requisitos da interface, como inclusão de campos específicos ou formatos customizados, sem alterar o modelo de domínio. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**245** 



Até o presente momento, as nossas classes de domínio eram também as classes de representação de recursos, tornando as particularidades das classes de domínio muito expostas aos consumidores da API. Por exemplo, a requisição para pesquisar produtos, conforme mostra a figura seguinte, traz os detalhes do **fornecedor** também. Isso pode não ser uma boa prática, pois os dados do **fornecedor** seriam expostos. 



Figura - Pesquisa de produto id com exposição pública dos dados de fornecedor e estoque Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**246** 



Para fins de demonstração é preciso criar a classe DTO para o produto, construindo um pacote para essas classes. A figura a seguir mostra a criação do pacote **dto** . 



Figura - Criação do pacote DTO para as classes de modelo de representação de recurso Fonte: Elaborada pelo autor (2024). 

Verifique os detalhes a seguir. 



<!-- Start of picture text -->
Acesse o projeto<br>estoque-api-32-dto-representation-model n o<br>Github.<br><!-- End of picture text -->

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**247** 



No pacote **dto** , você vai criar a classe **ProdutoDTO** . A classe terá praticamente os mesmos atributos que a classe **Produto** porém com algumas diferenças. Ao invés de trazer os detalhes de **Categoria** , terá apenas a **descricao** , entendendo que o **id** da categoria pode ser omitido. Também essa classe de representação não terá dados do **fornecedor** e do **estoque** . O código da classe é mostrado a seguir. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.dto; import java.math.BigDecimal; import lombok.Getter; import lombok.Setter; @Getter @Setter public class ProdutoDTO { private Integer id; private String nome; private String descricao; private BigDecimal preco; private String descricaoCategoria; }** 



Um destaque importante é que as classes modelo de representação de recurso dificilmente implementam regras de negócio, elas têm apenas atributos e métodos de acesso. 

Para fins de demonstração de uso de classe de modelo de representação de recurso (a classe **ProdutoDTO** ), você fará uma atualização no método **pesquisar** da classe **ProdutoController** para apresentar os dados de produto sem expor muito os seus detalhes. O código a seguir apresenta essa implementação. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**248** 



###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.api.controller; //Considerar a importação dos pacotes de classes @AllArgsConstructor @RestController //Componente Spring com semântica de controlador @RequestMapping("/produtos") public class ProdutoController { //considerar demais implementações. . . @GetMapping("/{id}") public ResponseEntity<ProdutoDTO> pesquisar(@PathVariable Integer id) { return produtoRepository.findById(id) .map(produto -> { var produtoDTO = new ProdutoDTO(); produtoDTO.setId(produto.getId()); produtoDTO.setNome(produto.getNome()); produtoDTO.setDescricao(produto.getDescricao()); produtoDTO.setPreco(produto.getPreco()); produtoDTO.setDescricaoCategoria( produto.getCategoria().getDescricao()); return produtoDTO; }) .map(ResponseEntity::ok) .orElse(ResponseEntity.notFound().build()); } //Considerar a implementação dos demais métodos. . . }** 

No código anterior, observe que a instrução “ **var produtoDTO = new ProdutoDTO()** ” cria um objeto **ProdutoDTO** que na sequência recebe os dados da entidade de modelo de domínio. Logo, essa função retorna um objeto **ProdutoDTO** que é retornado no corpo da resposta da requisição pela declaração do método “ **ResponseEntity<ProdutoDTO> pesquisa** r”. 

Tendo a classe DTO implementada e os ajustes no controller, é o momento de experimentar uma requisição de **Produto** por **ID** . A próxima figura mostra a requisição com a respectiva resposta. Observe que o objeto JSON agora apresenta os atributos de um objeto **ProdutoDTO** , isto é, um objeto de **representação de recurso** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**249** 





Figura - Requisição HTTP GET de produto por ID com retorno de um objeto DTO Fonte: Elaborada pelo autor (2024). 

A inserção dos códigos para mapear os dados da entidade de domínio para a representacional no método **pesquisar** é característico **boillerplate** e tende a se tornar repetitivo. Para amenizar, existe a biblioteca **ModelMapper** que auxilia nesse mapeamento. 



Acesse a biblioteca ModelMapper, clicando no botão a seguir. **Acesse** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**250** 



Para conhecer um projeto de exemplo usando **ModelMapper** , confira o projeto. 



Acesse o exemplo disponível no GIT, clicando no botão **Acesse** 

###### **<mark>Mão na Massa</mark>** 

Chegou a hora de acessar o segundo desafio! Para isso, acesse a sala da UC. 



## **Documentação com Swagger** 

O **Swagger** é um conjunto de ferramentas de código aberto que simplifica a criação, o desenvolvimento, a documentação e o teste de APIs RESTful. Ele ajuda os desenvolvedores a padronizarem a forma de documentar e expor APIs, facilitando a integração e o entendimento por outros desenvolvedores ou sistemas. 

###### **Principais Componentes do Swagger** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**251** 



# **<mark>01</mark>** 

###### **<mark><Swagger UI></mark>** 

Uma interface visual interativa para testar APIs documentadas. Ela permite que os desenvolvedores visualizem e executem as operações da API diretamente do navegador, com parâmetros e respostas. 

# **<mark>02</mark>** 

###### **<mark>Swagger Editor</mark>** 

Uma interface baseada em navegador que permite criar ou editar documentos OpenAPI (em YAML ou JSON). É útil para definir e ajustar a estrutura da API antes de codificar. 

# **<mark>03</mark>** 

###### **<mark>Swagger Codegen</mark>** 

Ferramenta que gera automaticamente código em vários idiomas (Java, Python, JavaScript, etc.) com base na especificação OpenAPI. Esse código inclui clientes e servidores que podem ajudar a acelerar o desenvolvimento. 

**<mark>04</mark>** 

###### **<mark>OpenAPI Specif</mark> i** **<mark>cation (OAS)</mark>** 

A especificação em si, atualmente na versão 3.0, define o formato de documentação para APIs RESTful. Um documento OpenAPI descreve os endpoints, parâmetros, respostas, segurança, entre outros aspectos da API, de maneira padronizada. 

Neste estudo, será utilizado o **Swagger UI** para documentar e proporcionar uma interface de teste dos endpoints do ponto de vista de quem irá consumir a API. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**252** 





<!-- Start of picture text -->
Acesse o projeto<br>estoque-api-34-documentacao-swagger  no Github.<br><!-- End of picture text -->

Para fazer uso de **Swagger** inicialmente você precisa colocar a dependência mostrada no código a seguir no arquivo **_pom.xml_** . 



<!-- Start of picture text -->
</> Código na área<br><!-- End of picture text -->



<!-- Start of picture text -->
<dependency><br>  <groupId>org.springdoc</groupId><br><artifactId>springdoc-openapi-starter-webmvc-ui</artifactId><br>  <version>2.1.0</version><br></dependency><br><!-- End of picture text -->

Tendo configurado o **pom.xml** é possível agora usar anotações da biblioteca para fazer a documentação dos **endpoints** de modo que possam ser expostas ao consumidor da API. 

As principais anotações: 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**253** 



**@Operation** - Define um resumo e descrição para o endpoint. 

**@ApiResponse** - Descreve o código de resposta, como por exemplo 201. 

**@ApiResponses** - Define múltiplos códigos de resposta, por exemplo 200 para sucesso e 404 caso um recurso não seja encontrado. 

**@Parameter** - Descreve o parâmetro, por exemplo id, especificando que é obrigatório. 

###### **<mark></> Código na área</mark>** 

**@Operation(summary = "Busca todos os produtos", description = "Retorna uma lista de produtos") @GetMapping public List<Produto> listar() { return produtoRepository.findAll(); } @Operation(summary = "Busca um produto pelo ID", description = "Retorna o produto DTO com o ID fornecido") @ApiResponse(responseCode = "200", description = "Produto encontrado") @ApiResponse(responseCode = "404", description = "Produto não encontrado") @GetMapping("/{id}") public ResponseEntity<ProdutoDTO> pesquisar(@PathVariable Integer id) { //considere as instruções do corpo do método; }** 

O próximo é o método **inserir** . Este método foi anotado com **@Operation** , **@ApiResponse** , **@Content** e **@Schema** para **Swagger** . 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**254** 



###### **<mark></> Código na área</mark>** 

**@Operation(summary = "Insere um novo produto", description = "Adiciona um novo produto ao sistema e retorna os detalhes do produto criado.") @ApiResponse(responseCode = "201", description = "Produto criado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Produto.class))) @PostMapping @ResponseStatus(HttpStatus.CREATED) public Produto inserir(@Valid @RequestBody Produto produto) { //considere as instruções do corpo do método; }** 

O método a seguir é o **atualizar** , com ele, as anotações para **Swagger @Operation, @ApiResponses** , **@ApiResponses** , **@ApiResponse** , **@Content** e **@Schema** . 

###### **<mark></> Código na área</mark>** 

**@Operation(summary = "Atualiza um produto existente", description = "Modifica os detalhes de um produto com o ID fornecido.") @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Produto.class))), @ApiResponse(responseCode = "404", description = "Produto não encontrado") }) @PutMapping("/{id}") public ResponseEntity<Produto> atualizar(@PathVariable Integer id, @Valid @RequestBody Produto produto) { //considere as instruções do corpo do método; }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**255** 



O seguinte código trata das anotações **Swagger** para o método **remover** . 

**<mark></> Código na área</mark> @Operation(summary = "Remove um produto", description = "Exclui um produto do sistema pelo ID fornecido.") @ApiResponses(value = { @ApiResponse(responseCode = "204", description = "Produto removido com sucesso"), @ApiResponse(responseCode = "404", description = "Produto não encontrado") }) @DeleteMapping("/{id}") public ResponseEntity<Void> remover(@PathVariable Integer id) { //considere as instruções do corpo do método; }** 

O próximo método é o **reporEstoque** com as anotações **Swagger** . 

**<mark></> Código na área</mark> @Operation(summary = "Repor estoque do produto", description = "Aumenta a quantidade em estoque do produto com base no valor fornecido.") @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Estoque do produto atualizado com sucesso", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Produto.class))), @ApiResponse(responseCode = "404", description = "Produto não encontrado"), @ApiResponse(responseCode = "400", description = "Quantidade inválida") }) @PutMapping("/{id}/repor") public Produto reporEstoque(@PathVariable Integer id, @RequestParam int quantidade) throws Exception { return movimentacaoDeEstoqueService.reporEstoque(id, quantidade); }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**256** 



Por fim, o método **retirarEstoque** com as anotações **Swagger** . 

###### **<mark></> Código na área</mark>** 



<!-- Start of picture text -->
@Operation(summary = "Retirar estoque do produto",<br>description = "Diminui a quantidade em estoque<br>do produto com base no valor fornecido.")<br>@ApiResponses(value = {<br>@ApiResponse(responseCode = "200", description =<br>"Estoque do produto atualizado com sucesso",<br>    content = @Content(mediaType = "application/json",<br>schema = @Schema(implementation = Produto.class))),<br>@ApiResponse(responseCode = "404",<br>description = "Produto não encontrado"),<br>@ApiResponse(responseCode = "400",<br>description = "Quantidade inválida ou insuficiente")<br>})<br>@PutMapping("/{id}/retirar")<br>public Produto retirarEstoque(@PathVariable Integer id,<br>@RequestParam int quantidade) throws Exception {<br>return movimentacaoDeEstoqueService.retirarEstoque(id, quantidade);<br>}<br>}<br><!-- End of picture text -->

Realizada a declaração das anotações **Swagger** é possível experimentar o uso da documentação. Para isso, execute o projeto e faça a seguinte requisição no seu navegador de preferência. 

http://localhost:8081/swagger-ui.html 

O número de porta 8081 se refere à porta a que o serviço está respondendo, no nosso caso, utilizamos a porta 8081. 

O retorno é algo similar ao mostrado na próxima figura. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**257** 





Figura - Interface de usuário para testes de consumo e documentação dos endpoints da API Fonte: Elaborada pelo autor (2024). 

A partir disso é possível explorar a documentação assim como experimentar requisições para os **endpoints** da API conforme a sintaxe mostrada para cada **endpoint** , conforme mostrar a figura a seguir. Neste caso, diz que é uma requisição HTTP GET ao recurso **/produtos/{id}** . 



Figura - Resumo da documentação e sintaxe de uso do endpoint da API Fonte: Elaborada pelo autor (2024). 

Publicar e manter uma documentação de API bem elaborada é essencial para a usabilidade, escalabilidade e sucesso da API a longo prazo. 

O próximo assunto vai tratar dos requisitos mínimos de segurança para exposição da API. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**258** 



## **<mark>Segurança</mark>** 

O conteúdo está chegando ao fim, e neste tópico você aprenderá um pouco de segurança, pelo menos o básico para que possa começar a pensar em políticas de segurança quando o assunto for exposição de aplicações por meio de API REST. 

As APIs REST (Representational State Transfer) são amplamente utilizadas para permitir a comunicação entre sistemas e dispositivos em uma arquitetura baseada em serviços. Elas desempenham um papel fundamental na interação entre front-end e back-end, entre diferentes microsserviços e em integrações externas. Contudo, com a crescente dependência dessas interfaces, garantir sua segurança tornou-se uma necessidade crítica. A exposição de dados sensíveis e a possibilidade de ataques, como injeção de código, vazamento de dados e acessos não autorizados reforçam a importância de implementar práticas de segurança eficazes. 

A segurança em APIs REST garante que somente usuários ou sistemas autorizados possam acessar ou modificar os dados e serviços da API, protegendo contra abusos, ataques e falhas de segurança. Algumas das abordagens comuns incluem autenticação, autorização, criptografia de dados e controle de acesso detalhado. 



Acesse o projeto <mark>estoque-api-35-spring-security n</mark> o Github. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**259** 



Em seu projeto, você utilizará a autenticação por meio de autorização básica ( **_Basic Auth_** ) fornecida pela **_Spring Security_** . Para isso, você vai precisar adicionar a dependência no arquivo **_pom.xml_** . 



<!-- Start of picture text -->
</> Código na área<br>   <dependency><br><groupId>org.springframework.boot</groupId><br><artifactId>spring-boot-starter-security</artifactId><br>   </dependency><br><!-- End of picture text -->

O próximo passo é a implementação de uma classe para iniciar o controle de segurança controlado pelo **Spring** , isto é, um componente de configuração **Spring** . Então, é preciso criar a classe **SecurityConfig** que deve ser colocada no pacote **security** dentro do pacote raiz do projeto, conforme mostra a figura. 



Figura - Classe SecurityConfig no pacote security 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**260** 



O código da classe **SecurityConfig** é apresentado a seguir. 

###### **<mark></> Código na área</mark>** 

**package br.edu.ifsc.fln.vendas.security; // Considerar a importação de pacotes de classes @Configuration public class SecurityConfig {** 

**@Bean public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { // Desabilitar CSRF (não recomendado em produção) http.csrf(csrf -> csrf.disable()) .authorizeHttpRequests(auth -> auth .requestMatchers("/produtos/**").authenticated() // Restringe acesso aos endpoints .anyRequest().permitAll() // Permite outras rotas ) .httpBasic(httpBasic -> {}) // Configura autenticação básica // Configuração de sessão (stateless é melhor para APIs) .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); return http.build(); } @Bean public InMemoryUserDetailsManager userDetailsService() { return new InMemoryUserDetailsManager( User.withUsername("admin") .password(passwordEncoder().encode("admin123")) .roles("ADMIN") .build(), User.withUsername("user") .password(passwordEncoder().encode("user123")) .roles("USER") .build() ); } @Bean public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); } }** 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**261** 



A classe foi configurada de tal modo que apenas requisições aos recursos **"/produtos/**"** da API solicitem autenticação para o acesso, isto é, em qualquer endpoint de **produtos** será necessário efetuar autenticação. Os demais recursos da API estão disponíveis para requisições sem a necessidade de autenticação. 

A autenticação foi configurada com nome e senha de dois usuários (hard coded) no método **InMemoryUserDetailsManager** . 

- **Usuário 1** 

Username: admin 

Password: admin123 

- **Usuário 2** 

Username: user 

Password: user123 

Realizada a implementação dessa classe, nenhuma configuração a mais é necessária nas classes **_controller_** da API. 

Para experimentar a segurança pelo **Postman** , basta configurar a autenticação da requisição, conforme a figura. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**262** 





Figura - Requisição passando pela autenticação de usuário e senha Fonte: Elaborada pelo autor (2024). 

Observe que, se efetuar uma requisição a qualquer recurso de **produtos** sem enviar a autenticação, ela não será autorizada. A figura a seguir mostra uma requisição sem a autenticação. 



Figura - Requisição não autorizada pela falta de usuário e senha 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**263** 



Neste ponto, talvez você possa estar se perguntando, como consumir a API em uma aplicação? Esse assunto será brevemente tratado no próximo tópico de estudo 

## **<mark>Consumindo API REST</mark>** 

Este, em particular, é um assunto tratado com mais profundidade em disciplinas como Desenvolvimento Web e Programação para Dispositivos Móveis. Mas você verá uma breve explicação sobre o assunto, além de verificar um projeto de exemplo para que possa visualizar o consumo da API na prática. 

Para iniciar este tópico, uma reflexão. 

**Deu bug?** 

**Lembra do exemplo feito para consumir a API ViaCEP?** 

O mesmo método é empregado para iniciar a construção de seus projetos para consumir a API desenvolvida. 

Consumir uma **API REST** significa fazer requisições **HTTP** para interagir com os serviços expostos por uma API que segue os princípios do **REST** (Representational State Transfer). Essas APIs geralmente utilizam os **métodos HTTP** (GET, POST, PUT, DELETE) para permitir a comunicação entre o cliente (que consome a API) e o servidor (que fornece os dados ou serviços). 

O processo de consumo envolve enviar uma solicitação para um endpoint específico da API e, em seguida, receber uma resposta, geralmente no formato JSON ou XML. A resposta pode conter os dados solicitados ou um status indicando o sucesso ou a falha da operação. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**264** 



Para consumir uma API REST, você precisa: 



###### **<mark>Identif</mark> i** **<mark>car o endpoint da API</mark>** 

<mark>Esse é o URL para o qual a requisição será enviada.</mark> 



###### **<mark>Escolher o método HTTP adequadoestoque</mark>** 

Dependendo da operação que você deseja realizar, você usará GET (para obter dados), POST (para criar dados novos), PUT (para atualizar dados existentes) ou DELETE (para excluir dados). 



###### **<mark>Enviar parâmetros ou dados</mark>** <mark>(quando necessário)</mark> 

Muitas vezes, você precisará enviar dados no corpo da requisição (geralmente em formato JSON ou formulário). 



###### **<mark>Lidar com a resposta</mark>** 

Após enviar a solicitação, você precisa tratar a resposta da API, que pode conter os dados solicitados ou informações sobre o status da operação. 

A interação com a API pode ser feita utilizando ferramentas ou bibliotecas específicas, como HttpClient em Java, fetch em JavaScript ou bibliotecas em outras linguagens, como Python, PHP etc. 

Para fins de demonstração, um projeto JavaScript disponível no GIT apresenta o consumo da API desenvolvida, mais precisamente, para a realização de CRUD baseada na entidade **Fornecedor** , neste caso, sem a necessidade de usar o **Postman** . O projeto **não** será explicado aqui, considerando que o assunto é tratado nas unidades curriculares supracitadas. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**265** 



Para experimentar a aplicação, faça download dos projetos mostrados nos quadros a seguir. Execute ambos os projetos, a _API back-end (server)_ e a seguir execute também o _front-end (client)_ . Observe que a API deverá atender requisições em uma porta diferente do front-end (no meu caso, executei o **_back-end_** na **8081** e o **_front-end_** na **8080** ). O número da porta utilizada para o _front-end_ deve ser configurado nas seguintes instruções nas respectivas classes: 

- **WebConfig** 

allowedOrigins("http://localhost:8080") // Alvo do front-end 

- **FornecedorController** 

// <u><mark>Especif</mark></u> i <u><mark>que a origem d</mark></u> o <u><mark>front-end</mark></u> 

@CrossOrigin(origins = "http://localhost:8080") 



Acesse o **back-end** do projeto <mark>estoque-api-36-cors-conf</mark> i <mark>g-back-end</mark> no Github. 

Verifique também o projeto de **front-end.** 



Acesse o **front-end** do projeto <mark>estoque-api-37-front-end-app</mark> no Github. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**266** 



Estando os dois projetos (front-end e back-end) em execução, para experimentar o **front-end** , no navegador de sua preferência, faça a seguinte requisição. 

localhost:8080/ 

Deverá ser exibida no navegador a seguinte tela: 



Figura - Acesso da interface principal para cadastro de fornecedores Fonte: Elaborada pelo autor (2024). 

Pressionando o botão “ **Visualizar Fornecedores** ”, a próxima tela deve ser exibida, onde é possível visualizar todos os fornecedores cadastrados e os botões de controle para “ **Adicionar Novo Fornecedor** ”, “ **Editar** ” e “ **Excluir** ” fornecedor. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**267** 





Figura - Visualização de dados e botões de controle para adicionar, editar e excluir fornecedores Fonte: Elaborada pelo autor (2024). 

A interface para edição ( **Adicionar** e **Editar** ) tem aparência e funcionalidades conforme mostra a seguinte figura. 



Figura - Interface de usuário para editar e salvar fornecedores Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**268** 



Finalizado este exemplo e o projeto da API estando concluído, você pode prepará-lo para a distribuição e implantação. 

## **Distribuição e implantação** 

A **distribuição** e a **implantação** de uma API REST são etapas relacionadas ao processo de disponibilizar a API para que usuários ou sistemas possam acessá-la. Ambas têm significados distintos, mas complementares. 

#### **<mark>Distribuição</mark>** 

A distribuição refere-se à entrega ou disponibilização da API em um ambiente em que ela possa ser consumida. Isso envolve: 

# **<mark>01</mark>** 

###### **<mark>Empacotamento da Aplicação:</mark>** 

- Preparar a aplicação para execução em um servidor ou ambiente. 

- Exemplo: criar um arquivo .jar ou .war em projetos Java. 

# **<mark>02</mark>** 

###### **<mark>Seleção de um Servidor ou Serviço de Hospedagem:</mark>** 

- Pode ser um servidor local (on-premise) ou uma solução na 

nuvem (como AWS, Azure ou Google Cloud). 

○ Exemplo: usar o Tomcat para hospedar o backend ou Docker para criar um container. 

# **<mark>03</mark>** 

###### **<mark>Confguração de Acesso:</mark> i** 

- Disponibilizar endpoints da API através de URLs específicas. 

- Configurar domínios, portas e certificados SSL para garantir 

- acesso seguro. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**269** 



# **<mark>04</mark>** 

###### **<mark>Versionamento:</mark>** 

○ Publicar diferentes versões da API, permitindo suporte a funcionalidades antigas e novas. 

A seguir acompanhe o processo de implantação. 

#### **<mark>Implantação</mark>** 

A implantação é o processo técnico de instalar, configurar e rodar a API em um ambiente específico. Normalmente, ocorre após a distribuição e envolve: 

# **<mark>01</mark>** 

###### **<mark>Conf</mark> i** **<mark>guração do Ambiente:</mark>** 

- Preparar o servidor ou plataforma para executar a API. 

- Exemplo: configurar banco de dados, variáveis de ambiente e 

conexões de rede. 

# **<mark>02</mark>** 

###### **Deploy do Código:** 

- Subir o código fonte ou o pacote da API no servidor ou 

- plataforma. 

○ Exemplo: usar ferramentas como Jenkins, GitHub Actions, ou scripts de automação para realizar o deploy. 

# **<mark>03</mark>** 

###### **<mark>Testes no Ambiente de Produção:</mark>** 

- Garantir que a API está funcionando corretamente após a 

implantação. 

○ Exemplo: verificar se os endpoints estão acessíveis e se os dados retornados são consistentes. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**270** 



# **<mark>04</mark>** 

###### **<mark>Monitoramento e Logs:</mark>** 

○ Ativar ferramentas para monitorar o desempenho da API e 

capturar logs. 

○ Exemplo: usar ferramentas como Grafana, Prometheus, ou ELK Stack. 

# **<mark>05</mark>** 

###### **<mark>Gerenciamento de Escalabilidade:</mark>** 

○ Configurar a API para lidar com o aumento ou diminuição de demanda. 

○ Exemplo: usar balanceadores de carga ou escalar automaticamente instâncias da aplicação. 

Confira a tabela com o resumo das diferenças 

|**Aspecto**|**Distribuição**|**Implantação**|
|---|---|---|
|**Objetivo**|Tornar o código acessível e<br>consumível.|Colocar o código em<br>operação no ambiente.|
|**Foco**|Empacotar e entregar o<br>software.|Configurar, instalar e<br>executar.|
|**Exemplo Ferramentas**|Maven, Docker, GitHub<br>Packages.|Jenkins, Kubernetes, AWS<br>Elastic Beanstalk.|



Fonte: Elaborada pelo autor (2024) 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**271** 



Se o projeto estiver implementado e testado, pode ser preparado para distribuição e implantação. É possível fazer isso por meio do **Maven** , que faz a construção (building) do projeto empacotando-o em um arquivo **JAR** (Java Archive), e neste cenário do **Spring Boot** , também chamado de **Fat JAR** (ou **Uber JAR** ). 

Para criar o arquivo de distribuição pressione o botão direito do mouse sobre o nome do projeto na guia **Project Explorer** , no menu de contexto escolha **Run as > Maven Build** conforme mostra a figura. 



Figura - Menu **_Maven Build_** para construção do projeto para distribuição final 

Fonte: Elaborada pelo autor (2024). 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**272** 



No diálogo **Edit Configuration** (figura a seguir) digite **clean package** no campo **Goals** e pressione o botão **Run** para executar o processo de construção do projeto. 



Figura - Diálogo **Edit Configuration** do **Maven** para construção do projeto Fonte: Elaborada pelo autor (2024). 

Ao confirmar a execução pressionando o botão **Run** , você pode acompanhar o processo de construção do projeto na guia **Console** da IDE, conforme mostra a figura a seguir, um fragmento da saída do processo de construção do projeto. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**273** 





Figura - Parte do processo de construção do projeto visto no **Console** da IDE Fonte: Elaborada pelo autor (2024). 

Conforme mostra a figura a seguir, observe que o projeto foi construído e empacotado para distribuição em um arquivo **JAR** . Esse arquivo estará disponível na pasta **Target** do projeto. 



Figura - Arquivo de distribuição **_JAR_** do projeto 

Fonte: Elaborada pelo autor (2024). 

Esse arquivo também pode ser visualizado pela opção “explorador de arquivos” de seu sistema operacional. Veja, por exemplo, a figura a seguir. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**274** 





Figura - Visualização do arquivo **JAR** no explorador de arquivos do Windows Fonte: Elaborada pelo autor (2024). 

#### **Um pouco sobre a pasta** **_Target_ e os arquivos** **_JAR_ e** **_Fat JAR_** 

A **pasta target** e os arquivos de distribuição, como o **JAR** ou **Fat JAR** , são importantes no ciclo de vida de um projeto **Maven** e no desenvolvimento com **Spring Boot** . Entenda o que são e como funcionam. 

###### **<mark>A pasta TARGET</mark>** 

A pasta **target** é criada automaticamente pelo **Maven** como parte do processo de _build_ . Ela contém os **artefatos gerados** durante a compilação, como arquivos compilados (.class), pacotes de distribuição (JAR, WAR), relatórios de testes, entre outros. A pasta **target** é onde o Maven armazena o resultado do processo de build, então, a maioria dos artefatos temporários e finais do build são salvos lá. 

**O que está dentro da pasta target** : 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**275** 



###### **<mark>01 Classes compiladas</mark>** 

O Maven compila o código-fonte Java e gera arquivos **.class** , que são armazenados na subpasta **target/classes** . 

###### **<mark>02 Arquivos de distribuição</mark>** 

O resultado final do build (um **JAR** , **WAR** , ou outro formato de pacote) é gerado e colocado na pasta **target** . 

###### **<mark>03 Relatórios de testes</mark>** 

Se o projeto inclui testes automatizados, o Maven executa esses testes e gera relatórios de execução, geralmente na pasta **target/surefire-reports.** 

###### **<mark>04 Recursos empacotados</mark>** 

Se o projeto inclui arquivos de recursos como propriedades, configurações, imagens ou arquivos estáticos, eles também são copiados para a pasta **target** . 

###### **<mark>Arquivo JAR</mark>** 

O **JAR** (Java ARchive) é o formato padrão para empacotamento de uma aplicação Java. Ele contém todas as classes e bibliotecas necessárias para executar o aplicativo, junto com metadados, como o arquivo MANIFEST.MF. Em projetos **Spring Boot** , o Maven gera o JAR na pasta target como resultado do processo de build. Confira os tipos de **JAR** no Spring Boot: 

# **<mark>01</mark>** 

###### **<mark>JAR tradicional:</mark>** 

○ Um **JAR tradicional** contém apenas as classes da aplicação e depende que todas as bibliotecas necessárias estejam disponíveis no classpath do ambiente em que será executado. 

○ Ideal para ambientes onde você gerencia manualmente as dependências ou usa um servidor de aplicação já configurado. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**276** 



# **<mark>02</mark>** 

###### **<mark>Fat JAR (ou Uber JAR):</mark>** 

○ Um Fat JAR é um **JAR** especial que inclui **todas as dependências** da aplicação. No caso de um projeto **Spring Boot** , o **Fat JAR** contém todas as bibliotecas externas (como o Spring framework e qualquer outra dependência), além do código da sua aplicação. 

○ Este formato facilita a distribuição e execução da aplicação, pois você não precisa se preocupar em configurar manualmente o classpath ou instalar bibliotecas adicionais. Você pode simplesmente executar o Fat JAR com um único comando no prompt de comando do seu sistema operacional, por exemplo: 

java -jar nome-do-projeto.jar 

A tabela mostra a diferença entre um **_JAR_** tradicional e um **_Fat JAR_** . 

|**Tipo de arquivo**|**Descrição**|
|---|---|
||●<br>Contém apenas o código do seu projeto.|
|**JAR tradicional**|●<br>Exige que as dependências sejam instaladas no<br>ambiente onde a aplicação será executada.|
||●<br>Inclui todas as dependências necessárias para|
|**Fat JAR (Uber JAR)**|rodar o projeto.<br>●<br>Não requer que dependências externas sejam|
||instaladas no ambiente, pois tudo já está embutido no<br>arquivo.|



<mark>Fonte: Elaborada pelo autor (2024).</mark> 

No cenário do **Spring Boot** pode-se destacar alguns benefícios do **Fat JAR** : 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**277** 

**<mark>Requisitos funcionais</mark>** 



##### **01 Fácil distribuição** 

Como o Fat JAR inclui todas as dependências, você pode distribuí-lo facilmente para qualquer ambiente e executá-lo sem configurar o ambiente. 

##### **Portabilidade 02** 

Você pode mover o Fat JAR para diferentes servidores, sem se preocupar em copiar ou configurar bibliotecas adicionais. 

##### **03 Execução rápida** 

Você pode executar o Fat JAR diretamente com o comando java -jar, sem precisar configurar o classpath manualmente. 

Resumindo, esses conceitos tornam o processo de construção e distribuição de aplicações Java muito mais eficiente e simples. 

## **<mark>FINALIZANDO</mark>** 

Ao longo do conteúdo, você pôde explorar de maneira abrangente os conceitos, as ferramentas e as práticas envolvidas no desenvolvimento e consumo de serviços web, com foco no uso do Spring Boot. No início, viu uma introdução aos fundamentos dos serviços web e APIs, discutiu conceitos como REST e RESTful, e avançou para a implementação prática de APIs robustas e seguras. A aplicação de práticas de mercado, como o uso de DTOs para separação de modelos, a integração de ferramentas como Lombok para redução de código boilerplate e Jakarta Bean Validation para validação de dados, foram amplamente discutidas. 

No front-end, aprendeu como consumir APIs REST e exibir os dados de forma interativa, destacando a importância da interação entre cliente e servidor. Também explorou como documentar APIs com Swagger, facilitando a comunicação entre equipes e integradores. A segurança, um aspecto crucial de qualquer sistema web, 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**278** 



foi apresentada em um contexto prático, com exemplos de autenticação e controle de acesso. 

Além disso, compreendeu temas importantes como o uso do padrão Repository para abstração de persistência, integração de banco de dados com JPA e Flyway, e a construção de APIs escaláveis e confiáveis. Por fim, conheceu a configuração do Swagger, que permite documentação e testes interativos das APIs, promovendo maior transparência e eficiência no desenvolvimento. 

Este material fornece uma base sólida para você que busca criar serviços web modernos, escaláveis e seguros. Ele também reflete a importância da integração entre front-end e back-end para fornecer soluções completas, utilizando as melhores práticas e ferramentas do mercado. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**279** 



## **<mark>Referências</mark>** 

AEVILISAGUIAR. **Modelagem de REST API** . [202-]. GitHub. Disponível em: <u><mark>https://github.com/aevilesaguiar/delivery-api.</mark></u> Acesso em: 27 fev. 2025. 

APACHE Maven. _In_ : WIKIPEDIA: a enciclopédia livre. [São Francisco, CA: Fundação Wikimedia], 2024. Disponível em: <u><mark>https://pt.wikipedia.org/wiki/Apache_Maven.</mark></u> Acesso em: 27 fev. 2025. 

APACHE Tomcat. **Apache Tomcat** . [2024]. Disponível em: <u><mark>https://tomcat.apache.org/.</mark></u> Acesso em: 27 fev. 2025. 

APACHE Tomcat. _In_ : WIKIPEDIA: a enciclopédia livre. [São Francisco, CA: Fundação Wikimedia], 2023. Disponível em: <u><mark>https://pt.wikipedia.org/wiki/Apache_Tomcat.</mark></u> Acesso em: 27 fev. 2025. 

ASP.NET Core 3.1 - CRUD: Web API com EF Core e Tokens JWT. **Macoratti.net** . [2024]. Disponível em: <u><mark>https://macoratti.net/20/06/aspc_apijwt2.htm.</mark></u> Acesso em: 27 fev. 2025. 

BHANDARI, Binod. **Ttmind** . 2018. Disponível em: 

<u><mark>https://www.ttmind.com/TechPost/WEB-SERVICES-REST-VS-gRPC.</mark></u> Acesso em: 27 fev. 2025. 

BOLETO.Cloud. **API** - Documentação. [2024]. Disponível em: <u><mark>https://boleto.cloud/app/dev/api.</mark></u> Acesso em: 27 fev. 2025. 

CONSULTE CEPs de todo o Brasil. **Viacep** . [2025]. Disponível em: <u><mark>https://viacep.com.br/.</mark></u> Acesso em: 27 fev. 2025. 

DICIO, Dicionário Online de Português. Porto: 7Graus, 2025. Disponível em: <u><mark>https://www.dicio.com.br/servico/.</mark></u> Acesso em: 27 fev. 2025. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**280** 



FREITAS, P. H. C.; BIRNFELD, K.; SARAIVA, M. de O. **Programação back end III** . Porto Alegre: Grupo A, 2021. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9786581492274/.</mark></u> Acesso em: 27 fev. 2025. 

INTRODUÇÃO ao Maven. **DevMedia** . [2024]. Disponível em: <u><mark>https://www.devmedia.com.br/introducao-ao-maven/25128.</mark></u> Acesso em: 27 fev. 2025. 

JAKARTA Validation. **Jakarta EE** . [2024]. Disponível em: <u><mark>https://jakarta.ee/specif</mark></u> i <u><mark>cations/bean-validation/.</mark></u> Acesso em: 27 fev. 2025. 

JAVA Downloads. **Oracle** . [2024].  Disponível em: <u><mark>https://dev.mysql.com/downloads/mysql/.</mark></u> Acesso em: 27 fev. 2025. 

JSON Viewer. **Chrome Web Store** . [2024]. Disponível em: <u><mark>https://chromewebstore.google.com/detail/json-viewer/gbmdgpbipfallnf</mark></u> l <u><mark>gajpaliibnhd gobh?hl=pt-BR.</mark></u> Acesso em: 27 fev. 2025. 

LEDUR, C. L.; SARAIVA, M. O. FREITAS, P. H. C. **Programação back end II** . Porto Alegre: Grupo A, 2019. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9788533500242/.</mark></u> Acesso em: 27 fev. 2025. 

LOGANATHAN, Pradeep. **Rest API** - Communicating with Verbs and status codes. 2016. Pradeepl. Disponível em: <u><mark>https://pradeepl.com/blog/rest/rest-communicating-with-verbs-and-status-codes/.</mark></u> Acesso em: 27 fev. 2025. 

MODELAGEM de REST API. **GitHub** . [2022]. Disponível em: <u><mark>https://github.com/aevilesaguiar/delivery-api.</mark></u> Acesso em: 27 fev. 2025. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**281** 



PADRÃO MVC - Java Magazine. **DevMedia** . [2024]. Disponível em: <u><mark>https://www.devmedia.com.br/padrao-mvc-java-magazine/21995.</mark></u> Acesso em: 27 fev. 2025. 

PESSONI, Vinicius. Curso testando APIs do zero: visão geral do POSTMAN - Aula 1. YouTube, 23 mar. 2022. Disponível em: <u><mark>https://www.youtube.com/watch?v=8KsDpCpUPqI.</mark></u> Acesso em: 24 de fev. 2025 

RODRIGUES, T. N.; SILVA, L. P. C.; NEUMANN, F. B. _et al_ . **Integração de aplicações** . Porto Alegre: Grupo A, 2020. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9786556900216/.</mark></u> Acesso em: 27 fev. 2025. 

SAUDATE, A. **APIs REST** : seus serviços prontos para o mundo real. São Paulo: Casa do Código, 2021. 

SAUDATE, A. **REST** : construa APIs inteligentes de maneira simples. São Paulo: Casa do Código, 2017. 

SPRING Initializr. **Spring** . [2024]. Disponível em: <u><mark>https://start.spring.io/.</mark></u> Acesso em: 27 fev. 2025. 

SPRING makes Java. **Spring** . [2024]. Disponível em: <u><mark>https://spring.io/.</mark></u> Acesso em: 27 fev. 2025. 

SPRING Tools. **Spring** . [2024]. Disponível em: <u><mark>https://spring.io/tools.</mark></u> Acesso em: 27 fev. 2025. 

THE BEAN Validation reference implementation. **Hibernate** . [2025]. Disponível em: <u><mark>https://hibernate.org/validator/.</mark></u> Acesso em: 24 de fev. 2025. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**282** 



URANO, Laís. **Postman** : saiba como instalar e dar seus primeiros passos. 2022. Alura. Disponível em: 

<u><mark>https://www.alura.com.br/artigos/postman-como-instalar-dar-seus-primeiros-passos.</mark></u> Acesso em: 24 de fev. 2025. 

VITOR, O. **O que é Flyway e por que usá-lo?** Com Java e Spring! 2024. Medium. Disponível em: <u><mark>https://medium.com/@perez_vitor/o-que-%C3%A9-fyway</mark></u> l <mark>-e-por-que-usa-lo-com-java-</mark> <u><mark>e-spring-312219ebf840.</mark></u> Acesso em: 27 fev. 2025. 

WEB SERVICES: REST VS gRPC. **Ttmind** . [2024]. Disponível em: <u><mark>https://www.ttmind.com/TechPost/WEB-SERVICES-REST-VS-gRPC</mark></u> Acesso em: 27 fev. 2025. 

XML Tree. **Chrome Web Store** . [2024]. Disponível em: <u><mark>https://chromewebstore.google.com/detail/xml-tree/gbammbheopgpmaagmckhpjbf gdfkpadb?hl=e.</mark></u> Acesso em: 27 fev. 2025. 

**<mark>Serviços Web  -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**283** 





