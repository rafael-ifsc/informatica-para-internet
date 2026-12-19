

# **<mark>Banco de Dados I</mark> CURSO TÉCNICO EM INFORMÁTICA PARA INTERNET** 





# **<mark>Créditos</mark>** 

**Equipe IFSC - Santa Catarina Professores** 

Clélio Marcos Ferreira Bruno Panerai Velloso 

Glauco Cardozo 

**Equipe Designa Design Instrucional Coordenação de Projeto** 

Cíntia Costa 

Ester Konig 

**Coordenação de Design Instrucional** Emily Mercuri 

**Design Instrucional** 

Laura Borges 

**Design Gráfico** 

Ayrin Barboza 

**Revisão ortográfica** 

Priscila Verçosa 

**Este trabalho está licenciado sob CC BY-NC 4.0** 



**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



# **<mark>Ficha catalográf</mark> i** **<mark>ca</mark>** 

**<mark>FUNDAMENTOS DE INFORMÁTICA E EAD -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



# **<mark>Apresentação</mark>** 

Nesta Unidade Curricular, abordaremos um dos pilares fundamentais da informática: os bancos de dados. Em um mundo cada vez mais orientado por dados, compreender o funcionamento e a importância dos bancos de dados é essencial para qualquer profissional de informática. Por isso, este curso oferece uma visão abrangente e prática sobre os principais conceitos e as principais técnicas relacionados aos bancos de dados. 

Iniciaremos explorando o projeto de banco de dados em suas diferentes camadas: conceitual, lógica e física. Compreender essas etapas é fundamental para o desenvolvimento de sistemas de informação robustos e eficientes. Em seguida, adentraremos o mundo dos modelos conceituais de entidades e relacionamentos, uma ferramenta poderosa para visualizar e organizar a estrutura dos dados em um sistema. 

O modelo de dados relacional será outro ponto central de nossa jornada. Exploraremos os princípios por trás desse modelo, as suas vantagens e aplicações práticas. Além disso, dedicaremos tempo para estudar as linguagens de definição e manipulação de dados, que são habilidades essenciais para quem trabalha com bancos de dados. Ao final deste curso, os estudantes estarão preparados para enfrentar desafios na gestão e no desenvolvimento de sistemas de bancos de dados. 

## **<mark>Objetivos</mark>** 

- Compreender a importância dos bancos de dados nos sistemas de informação. 

- Conhecer e aplicar técnicas para modelagem e a implementação. 

- Conhecer e aplicar linguagem para a criação e manipulação de dados. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



# **<mark>Sumário</mark>** 



|1. O que é um banco de dados?|**3**|
|---|---|
|2. Definição de Sistema de Gerenciamento de<br>Banco de Dados (SGBD)|**5**|
|3. Projeto de banco de dados: conceitual, lógico<br>e físico|**12**|
|4. Modelo de dados relacional|**26**|
|5. Conversão do modelo conceitual para<br>modelo relacional|**31**|
|6. Linguagens de definição e de manipulação de<br>dados|**36**|
|7. Instalação do MySQL|**39**|
|Finalizando|**53**|
|Referências|**54**|



**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



# **1. O que é um banco de dados?** 

Banco de dados é um conjunto organizado de dados que são armazenados eletronicamente em um sistema computacional. Esses dados podem ser estruturados de várias maneiras e são projetados para serem facilmente acessíveis, atualizados e gerenciados. No ambiente computacional, normalmente os dados também são armazenados na forma de registros. 

Antes da existência dos bancos de dados atuais, os dados eram armazenados em arquivos de texto, também chamados de arquivos planos (flat file). Atualmente, em um sistema gerenciador de banco de dados, podemos imaginá-lo como tabelas (veja, por exemplo, a tabela 1), em que cada atributo corresponde a uma coluna e cada registro ocupa uma linha. 

###### <mark>Visão da tabela em um banco de dados</mark> 

|**Matrícula**|**Nome**|**Endereço**|**Email**|
|---|---|---|---|
|123|José|Rua X|jose@email.com|
|123|João|Rua Y|joao@email.com|
|234|Maria|Rua W|maria@email.com|



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>3</mark>** 





Em um banco, podemos realizar as seguintes operações básicas nos dados: 

- inclusão; 

- atualização; 

- exclusão; 

- consulta. 

<mark>Um banco de dados normalmente consiste em:</mark> 



São as informações armazenadas no banco de dados, que podem incluir números, textos, imagens, vídeos e outros tipos de informações. 

**<mark>Dados</mark>** 



Define a estrutura dos dados no banco de dados, incluindo os tipos de dados, as relações entre eles e as restrições que devem ser mantidas. 

**<mark>Esquema</mark>** 



<mark>É o software responsável por gerenciar o banco de dados.</mark> 

**Sistema de Gerenciamento de Banco de Daados (SGBD)** 

Os bancos de dados são amplamente utilizados em diversas áreas, como empresas, instituições financeiras, instituições de ensino, saúde, governo, entre outros setores. Eles são essenciais para armazenar, organizar e recuperar informações de forma eficiente, o que facilita a tomada de decisões e o funcionamento de sistemas de informação complexos. Um exemplo de banco de dados relacionado informa sobre as pessoas vacinadas em um determinado município, com informações essenciais para organizar políticas públicas de saúde. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>4</mark>** 



# **2. Definição de Sistema de Gerenciamento de Banco de Dados (SGBD)** 

Como vimos, os bancos de dados podem ser muito grandes e complexos, com milhões, ou até trilhões de informações. Por isso, é essencial ter um sistema de gerenciamento para esse banco. 

Sistema de Gerenciamento de Banco de Dados (SGBD) 

**O que é?** 

É um conjunto de programas que permite aos usuários criar e manter um banco de dados. 

**O que facilita?** 

Ele facilita a interação entre os usuários e o banco de dados. 









###### **O que fornece?** 

Ele fornece recursos, como interfaces intuitivas, para consultar, acessar, manipular, armazenar, organizar, recuperar e proteger os dados. 

###### **O que gerencia?** 

Ele gerencia a segurança e a integridade dos dados. 

**O que otimiza?** Ele otimiza o desempenho das operações no banco de dados. 



**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>5</mark>** 



<mark>Entenda, a seguir, a importância dos SGBDs.</mark> 

## **Importância e necessidade dos SGBDs na gestão de dados** 

Conforme Silberschatz (2020), a gestão de dados é essencial para organizações de todos os tamanhos e setores. Os SGBDs desempenham um papel fundamental nesse processo, pois permitem os seguintes aspectos. 



**Armazenamento estruturado** 

Os SGBDs permitem armazenar dados de forma estruturada, o que facilita a organização e recuperação eficiente das informações. 



**Integridade e consistência dos dados** 

Eles garantem a integridade e consistência dos dados por meio de mecanismos de restrição e validação, evitando inconsistências e duplicidades. 



**<mark>Segurança dos dados</mark>** 

Os SGBDs oferecem recursos avançados de segurança, como controle de acesso, criptografia e auditoria, para proteger os dados contra acessos não autorizados e garantir conformidade com regulamentações de privacidade. 



**Desempenho e escalabilidade** 

Eles são otimizados para lidar com grandes volumes de dados e oferecem recursos para melhorar o desempenho, como índices e otimização de consultas. 



**Facilidade de Manutenção** 

Os SGBDs simplificam tarefas de manutenção, como backup, restauração e recuperação de dados em caso de falhas. 

<mark>Conheça, agora, um pouco da evolução histórica dos SGBDs.</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>6</mark>** 



## **<mark>Breve histórico e evolução dos SGBDs</mark>** 

Alguns momentos históricos específicos marcaram a evolução dos SGBDs. Vamos ver a seguir cada um deles. 

#### **<mark>Década de 1960</mark>** 

Conforme descrito por Silberschatz (2020), os computadores se tornam parte efetiva do custo das empresas juntamente com o crescimento da capacidade de 

armazenamento. Foram desenvolvidos dois principais modelos de dados: o modelo em rede e o modelo hierárquico. 

O **modelo em rede** é conhecido como Comitee for Data Systems Language (CODASYL). Observe: 

<mark>Representação de um modelo de dados em rede</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Já o **modelo hierárquico** é conhecido como Information Management System (IMS). Veja sua representação a seguir. 

<mark>Representação de um modelo de dados hierárquico</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>7</mark>** 



O acesso ao BD é feito por meio de operações de ponteiros de baixo nível que unem (link) os registros. Detalhes de armazenamento dependiam do tipo de informação a ser armazenada, desta forma, a adição de um campo extra necessitava de uma reescrita dos fundamentos de acesso/modificação do esquema. Os usuários precisavam conhecer a estrutura física do BD para poder realizar uma consulta. 

#### **<mark>Década de 1970</mark>** 

De acordo com Silberschatz (2020), na década de 1970, Edgar Frank Codd propôs o modelo de dados relacional, que se transformou em um marco em como pensar em banco de dados. Ele desconectou a estrutura lógica do banco de dados do método de armazenamento físico. Esse sistema se tornou padrão desde então. Dois principais protótipos de sistema relacional foram desenvolvidos entre 1974 e 1977: 

### **01** 

###### **Ingres** 

Desenvolvido pela UCB que, no final das contas, serviu como base para Ingres Corp., Sybase, MS SQL Server, Britton-Lee, Wang PACE. Esse sistema utilizava QUEL como linguagem de consulta. 

### **02** 

###### **System R** 

Desenvolvido pela IBM San Jose e serviu de base para o IBM SQL/DS, IBM DB2, Oracle, todas os BD da HP, Tandem's Non-Stop SQL. Esse sistema utilizava SEQUEL como linguagem de consulta. 

Também é durante esse período que o termo Sistema de Gerenciamento de Banco de Dados Relacional (SGBDR – RDBMS em inglês) foi definido. E o dr. Peter Chen (1976) propôs o modelo Entidade-Relacionamento (ER) para projetos de banco de dados dando uma nova e importante percepção dos conceitos de modelos de dados. Assim como as linguagens de alto nível, a modelagem ER possibilita ao projetista se concentrar apenas na utilização dos dados, sem se preocupar com estrutura lógica de tabelas. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>8</mark>** 



#### **<mark>Década de 1980</mark>** 

É nessa década que a Linguagem Estruturada de Consulta, Structured Query Language (SQL) se torna um padrão mundial. A IBM transforma o DB2 no carro chefe da empresa em produtos para BD. Os modelos em rede e hierárquico passam a ficar em segundo plano e, praticamente, sem novos desenvolvimentos utilizando seus conceitos. 

#### **<mark>Década de 1990</mark>** 

Os anos 1990 são marcados por muitas produções em ferramentas de desenvolvimento para o desktop na criação de aplicações (client tolls), tais como: PowerBuilder (Sybase), Oracle Developer, Visual Basic (Microsoft), entre outros. Também, o modelo cliente-servidor (client-server) passa a ser uma regra para futuras decisões de negócio e vemos o desenvolvimento de ferramentas de produtividade como Excel/Access (Microsoft) e ODBC. Além disso, vemos o início dos protótipos de Object Database Management Systems (ODBMS). 



Esse período presencia a explosão da Internet (World Wide Web) e a corrida para prover acesso remoto a sistemas de computadores com dados legados. Percebe-se um crescimento exponencial na tecnologia Web/BD. 

Também, observa-se o aumento do uso de soluções de código aberto (open source) através de gcc, cgi, Apache, MySQL, entre outros. Processos de transação em tempo real (OLTP - On-Line Transaction Process) e processos analíticos em tempo real (OLAP – On-Line Analitical Process) atingem maturidade por meio de muitos negócios 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>9</mark>** 



utilizando os Ponto de Venda (PDVs). 

Trata-se de um momento de grande investimento em empresas de Internet, que impulsiona as vendas de ferramentas para conexão Web/Internet/BD como, por exemplo, Active Server Pages, Front Page, Java Servlets, JDBC, Enterprise Java Beans, ColdFusion, Dream Weaver e Oracle Developer 2000. 

#### **<mark>Século 21</mark>** 

Já no nosso século, aparecem mais aplicações que interagem com PDAs (Personal Digital Assistant), transações em PDVs, consolidação de vendas, entre outros. As três companhias que predominam no amplo mercado de BD: IBM (que comprou a Informix), Microsoft e Oracle. Observamos que sistemas gigantescos (Terabytes) estão surgindo e necessitarão cada vez mais de novos recursos para manipulação e análise dos dados. 



Foram criados também os SGBDs NoSQL para lidar com as demandas de grandes volumes de dados não estruturados e semiestruturados. Eles oferecem flexibilidade e escalabilidade, mas sacrificam algumas características dos SGBDs relacionais, como consistência ACID (Atomicidade, Consistência, Isolamento e Durabilidade). 

Este século é igualmente marcado pelas técnicas data mining, data warehousing e data marts, que serão utilizadas cada vez mais no futuro. 

O uso de BD móveis são os novos produtos que vêm surgindo para comercialização em vários segmentos. Desta forma, processos de transações distribuídas começam a 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>10</mark>** 



se tornar uma regra em várias áreas de planejamento de negócios. Essa rápida evolução demonstra a importância contínua dos SGBDs na gestão eficaz de dados em um ambiente cada vez mais digital e interconectado. 

## **<mark>Características de um SGBD</mark>** 

Até aqui, vimos a importância de um Sistema de Gerenciamento de Banco de Dados (SGBD). Porém, o que um sistema precisa ter para que possamos chamá-lo de SGBD? De acordo com Silberschatz (2020), algumas características são chave para definir um SGBD: 

## **<mark>01</mark> Abstração de Dados** 

Um SGBD oferece uma camada de abstração que separa os detalhes físicos de armazenamento dos dados da sua representação lógica. Isso permite aos usuários e aplicativos trabalharem com os dados de forma conceitual, sem precisar lidar diretamente com os detalhes de como os dados são armazenados fisicamente. 

## **<mark>02</mark> Controle de Redundância de Dados** 

O SGBD é projetado para minimizar a redundância de dados, evitando assim a duplicação desnecessária de informações. Isso ajuda a economizar espaço de armazenamento e a manter a consistência dos dados. 

## **<mark>03</mark> Controle de Concorrência** 

Em ambientes em que múltiplos usuários acessam e atualizam os dados simultaneamente, o SGBD garante que as operações ocorram de forma coordenada e sem conflitos. Isso é essencial para garantir a consistência e a integridade dos dados. 

## **<mark>04</mark> Controle de Acesso** 

Um SGBD oferece mecanismos para controlar quem pode acessar e manipular os dados, bem como os tipos de operação que cada usuário pode realizar. Isso garante a segurança e a privacidade dos dados sensíveis. 

## **<mark>05</mark> Tolerância a Falhas** 

Um SGBD é projetado para lidar com falhas de hardware, software ou rede de forma robusta. Isso pode incluir recursos como backup e recuperação de dados, replicação e failover para garantir a disponibilidade contínua dos dados, mesmo em caso de falhas. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>11</mark>** 



## **<mark>06</mark> Restrição de Integridade** 

Um SGBD oferece uma camada de abstração que separa os detalhes físicos de armazenamento dos dados da sua representação lógica. Isso permite aos usuários e aplicativos trabalharem com os dados de forma conceitual, sem precisar lidar diretamente com os detalhes de como o SGBD permite definir e aplicar restrições de integridade nos dados para garantir sua consistência e precisão. Isso inclui restrições de chave primária, chave estrangeira, integridade referencial e outras regras de validação de dados.s dados são armazenados fisicamente. 

## **<mark>07</mark> Potencial para Padronização** 

Um bom SGBD adere a padrões industriais e de mercado, facilitando a interoperabilidade com outros sistemas e ferramentas. Isso permite uma integração mais fácil e eficiente em ambientes heterogêneos. 

## **<mark>08</mark> Independência de Dados** 

Um SGBD oferece independência de dados, separando os programas de aplicação dos detalhes de armazenamento e organização dos dados. Isso significa que os programas de aplicação podem ser modificados sem afetar a estrutura física dos dados, e vice-versa, promovendo uma maior flexibilidade e manutenção do sistema. 

<mark>Conf</mark> i <mark>ra, a seguir, o que é e como funciona o projeto de banco de dados.</mark> 

# **3. Projeto de banco de dados: conceitual, lógico e físico** 

De acordo com Heuser (2011), o projeto de banco de dados é o processo de definir a estrutura e organização de um banco de dados antes de sua implementação. Ele é dividido em três níveis: conceitual, lógico e físico. 

No nível conceitual, são identificadas as entidades e seus relacionamentos no ambiente do mundo real. Isso é feito por meio de técnicas como modelagem de dados conceitual, que geralmente usa diagramas entidade-relacionamento para 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>12</mark>** 



<mark>representar as entidades e seus relacionamentos. Observe:</mark> 

###### Exemplo de um DER – Diagrama de Entidade e Relacionamento 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

Já no nível **lógico** , o modelo conceitual é transformado em um modelo de dados lógico, que define a estrutura de dados em termos de tabelas, colunas e chaves. Isso envolve a normalização do esquema para eliminar redundâncias e garantir a integridade dos dados, como você pode ver na imagem seguinte. 

###### <mark>Exemplo de Projeto Lógico</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

E no nível **físico** , o modelo lógico é implementado em um SGBD específico, levando em consideração o desempenho e o armazenamento físico dos dados. Isso inclui a definição de índices, particionamento de dados e outras otimizações para melhorar o desempenho do banco de dados. Veja um exemplo: 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>13</mark>** 

<mark>Exemplo de Modelo Físico</mark> 





<mark>Fonte: Elaborado pelos autores (2024).</mark> 

A seguir, você poderá conhecer o modelo conceitual de entidades e relacionamentos. Acompanhe! 

## **Modelo conceitual de entidades e relacionamento** 

Podemos definir modelo conceitual como sendo um conjunto de dados organizados, interrelacionados e persistentes que representam fatos presentes em um domínio, de forma que os sistemas de informação possam utilizá-lo. 

Entende-se por Sistema de Informação o conjunto de hardware, software e dados utilizados para prover informações a uma organização ou grupo de indivíduos. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>14</mark>** 



Criada em 1976 por Peter Chen, a abordagem Entidade-Relacionamento é a técnica de modelagem mais difundida e utilizada, sendo considerada um padrão para a modelagem conceitual. 

De acordo com Chen (1976), em relação à modelagem conceitual, podemos afirmar que: 



<!-- Start of picture text -->
01 02<br>É a etapa inicial do  É uma descrição mais<br>projeto de banco de  abstrata do banco de<br>dados. dados.<br>03 04<br>Independe de  Tem como objetivo<br>tecnologia de  representar entidades e seus<br>implementação e do  relacionamentos que serão<br>SGBD. alvo de armazenamento<br>(persistência).<br>05<br>Utiliza-se abordagem<br>entidade relacionamento<br>como técnica para<br>construir modelos<br>conceituais.<br><!-- End of picture text -->

<mark>Observe um exemplo:</mark> 

###### <mark>Modelagem conceitual</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>15</mark>** 



Conforme apresenta a imagem, essa modelagem é composta por entidades e atributos. Conheça, a seguir, o que significam esses aspectos. 

#### **<mark>Entidade e atributos</mark>** 

Na modelagem conceitual, as **entidades** correspondem aos elementos do mundo real que se deseja modelar. Portanto, elas são descritas no banco de dados por meio de seus atributos. 



Por exemplo: “Produto, Cliente, Aluno …” pode representar objetos: ● **Concretos** : Carro, Professor … ● **Abstratos** : Departamento, Nota … 

Além disso, cada entidade tem um conjunto de dados que a caracteriza, chamado de **atributos** . 

Por exemplo: ● Um cliente tem nome, endereço, telefone etc.; ● Um filme tem título, diretor, atores etc. 



Os atributos podem ser elementares, compostos, multivalorados, determinantes ou derivados. Confira, a seguir, a diferença entre eles. 



Os atributos **elementares** carregam um único dado sobre a entidade que estamos modelando. Em geral, os atributos elementares são chamados apenas de atributos. 

<mark>Fonte: Elaborado pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>16</mark>** 



Para representar um atributo em um Modelo Entidade Relacionamento (MER), adotaremos uma notação simples, composta por uma elipse contendo a identificação no singular para cada atributo da entidade. 



Um atributo é chamado de **composto** quando é formado por outros atributos. 



<!-- Start of picture text -->
Fonte: Elaborado pelos autores (2024).<br><!-- End of picture text -->

<mark>O</mark> **<mark>atributo endereço</mark>** <mark>pode ser formado por Rua, Bairro, Cidade, Estado e CEP.</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

O atributo **multivalorado** permite que cada entidade desse conjunto, contenha um número qualquer de valores associados a esse atributo. Em um Diagrama Entidade-Relacionamento (DER), um atributo **multivalorado** é uma elipse com linhas duplas. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>17</mark>** 



Os atributos **determinantes** são muito importantes e devem ser identificados a partir do modelo conceitual, portanto, são atributos que assumem um valor único e que identificam cada uma das entidades que compõem o conjunto de entidades. 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

Isto é, não existem duas entidades no conjunto com o mesmo valor para aquele atributo. A esse atributo, damos o nome de **atributo determinante** , sendo ele representado com o nome sublinhado. 

Atributo **derivado** , como o próprio nome indica, tem seu valor derivado de um ou mais atributos ou entidades a ele relacionados. O atributo **Preço Total** é considerado um atributo derivado, pois seu valor pode ser determinado pela multiplicação de <mark>Fonte: Elaborado pelos autores (2024).</mark> Valor Unitário e Quantidade. 

Agora, conheça o relacionamento: outro aspecto que compõe a modelagem conceitual. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>18</mark>** 



#### **<mark>Relacionamento</mark>** 

Na modelagem conceitual, os **relacionamentos** são associações entre entidades sobre as quais se deseja manter informações na base de dados. Por exemplo: 

###### <mark>Relacionamentos</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

Da mesma forma que as entidades, os relacionamentos também podem ter **atributos** que identifiquem relações específicas entre as entidades que se relacionam. Observe: 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

Portanto, a **cardinalidade** , ou seja, a **multiplicidade de relacionamentos** , representa o número de ocorrências de uma determinada entidade que podem estar associadas a uma ou mais ocorrências de outra entidade por meio do relacionamento. Observe alguns exemplos: 

**<mark>1:N (1 para N)</mark>** <mark>- 1 cliente aluga vários f</mark> i <mark>lmes;</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>18</mark>** 



**<mark>N:1 (N para 1)</mark>** <mark>- Vários f</mark> i <mark>lmes são locados por 1 cliente.</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

**<mark>1:1 (1 para 1)</mark>** <mark>- 1 Funcionário coordena 1 Departamento;</mark> **<mark>1:1 (1 para 1)</mark>** <mark>- 1 Departamento é coordenado 1 Funcionário.</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

**<mark>N:N (N para N)</mark>** <mark>- N Atores podem participar de N Filmes;</mark> **<mark>N:N (N para N)</mark>** <mark>– N Filmes podem ter a participação de N Atores.</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Já no</mark> **<mark>autorrelacionamento</mark>** <mark>, temos o seguinte exemplo:</mark> 

**<mark>1:1 (1 para 1)</mark>** <mark>- 1 Pessoa é casada com 1 Pessoa.</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>19</mark>** 





<mark>Fonte: Elaborado pelos autores (2024).</mark> 



<!-- Start of picture text -->
1:N (1 para N)  - 1 Pessoa é Pai de N Pessoas.<br><!-- End of picture text -->



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

Temos, também, a cardinalidade **máxima** . No projeto de banco de dados relacional, não é necessário distinguir entre diferentes cardinalidades máximas maiores que 1. Dois valores de cardinalidades máximas são usados: 

<mark>Cardinalidade máxima: 1.</mark> 

<mark>Cardinalidade máxima ilimitado (“muitos”), referida pela letra N.</mark> 

Além disso, no projeto de banco de dados relacional, são consideradas apenas duas **cardinalidades mínimas** : 

<mark>Cardinalidade mínima 0 (Associação opcional).</mark> 

<mark>Cardinalidade mínima 1 (Associação obrigatória).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>20</mark>** 



A **restrição estrutural mínima e máxima** (min, max) em um modelo conceitual de banco de dados, associa um par de números inteiros a cada participação de um tipo de entidade. O mínimo (min) determina se a existência de uma entidade depende da existência de outra entidade, pelo tipo de relacionamento: 

<mark>Min = 0 → relacionamento opcional ou parcial. Min > 0 → relacionamento obrigatório ou total.</mark> 

<mark>Por exemplo:</mark> 

<mark>0 ou 1 Professor aloca 1 Sala. 1 Sala é alocada por 1 ou 0 Professor.</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 



<!-- Start of picture text -->
1 a 20 Pilotos pode participar de 0 a 12 provas.<br>0 a 12 Provas pode ter a participação de 1 a 20 Pilotos.<br><!-- End of picture text -->



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Vamos revisar? Para isso, observe a imagem a seguir.</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>21</mark>** 





<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Um CD tem um título e diversas músicas;</mark> 

<mark>Toda música tem um título e uma determinada duração;</mark> 

<mark>Uma música pode ter sido composta por um ou mais compositores;</mark> 

<mark>Uma música pode ser interpretada por um ou mais cantores;</mark> 

<mark>Existem cantores que também são compositores (e vice-versa);</mark> 

<mark>Observe como f</mark> i <mark>caria:</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>22</mark>** 



<mark>Acompanhe, agora, quais são os tipos de entidades.</mark> 

#### **<mark>Tipos de Entidades</mark>** 

Um modelo de dados contém diferentes tipos de entidades diferenciadas pelo formato dos identificadores. Então, temos entidades fortes, fracas, de generalização e associação. A classificação de cada uma dessas entidades ajudará você a definir quais perguntas devem ser feitas. 

As **entidades fortes ou independentes** possuem um alto grau de independência de existência de identificação. Geralmente, outras entidades podem depender delas para serem identificadas. Podemos tomar como exemplo a entidade “BANCO”, cuja existência não depende de nenhuma outra entidade para ser identificada. 

Fonte: Elaborado pelos autores (2024). 

As **entidades fracas ou dependentes** têm dependência de existência ou identificação. São sempre ligadas a outras tabelas mediante relacionamentos. Podemos tomar como exemplo a entidade “Agência”, cuja existência e identificação estão vinculadas a outra entidade forte, no caso, o “Banco”: 

<mark>Fonte: Elaborado pelos autores (2024).</mark> 

O uso da generalização ou especialização é indicado quando existe algum atributo que seja aplicável a mais de uma entidade no Modelo Entidade Relacionamento. Se existe, devemos usar a generalização e criar uma entidade-mãe que tenha os atributos comuns às outras entidades especializadas. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>23</mark>** 



<mark>No exemplo a seguir, podemos ver o funcionamento da Generalização T (Total).</mark> 

Generalização T (Total): indica que todo cliente ou é pessoa física ou é pessoa jurídica 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Agora, temos um exemplo para ver como funciona a Generalização P (Parcial).</mark> 

- Generalização P (Parcial): indica que nem todo funcionário é vendedor ou gerente 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>24</mark>** 



<mark>Veja o signif</mark> i <mark>cado de cada letra:</mark> 



<!-- Start of picture text -->
T (Total) P (Parcial)<br>Toda instância de um  Pode existir uma<br>elemento “E” deve  instância do elemento<br>pertencer também a uma  “E” que não pertença às<br>instância em uma  entidades<br>entidade filha  especializadas.<br>especializada.<br><!-- End of picture text -->

<mark>O valor de cobertura pode ser representado pelas letras E e S, em que:</mark> 



<!-- Start of picture text -->
S (Sobreposição)<br>E (Exclusiva)<br>Toda instância do  Toda instância do<br>elemento “E” pode existir  elemento “E” pode<br>no máximo em uma  existir em várias<br>instância nas entidades  instâncias das entidades<br>especializadas. especializadas.<br><!-- End of picture text -->

<mark>Por f</mark> i <mark>m, a</mark> **<mark>entidade associativa/agregação</mark>** <mark>ocorre da seguinte maneira:</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Transforma-se o relacionamento em entidade, observe:</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>25</mark>** 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Adiante, vamos apresentar o modelo de dados relacional. Acompanhe!</mark> 

# **4. Modelo de dados relacional** 

O modelo de dados relacional é uma abordagem de gerenciamento de banco de dados que organiza dados em tabelas bidimensionais. Cada tabela é composta por linhas (tuplas) e colunas (atributos), de forma que cada coluna representa uma propriedade dos dados e cada linha representa um indivíduo. As tabelas estão inter-relacionadas por meio de chaves, que garantem a integridade referencial e permitem a definição de relacionamentos entre diferentes conjuntos de dados. Esse modelo, proposto por Edgar F. Codd em 1970, é amplamente utilizado devido à sua simplicidade, flexibilidade e capacidade de suportar consultas complexas e operações de manipulação de dados usando a linguagem SQL (Structured Query Language). 

A respeito desse tipo de modelo, temos as seguintes observações (Codd, 1970): 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>26</mark>** 



<mark>Modelagem ao nível lógico e não conceitual.</mark> 

<mark>É a etapa posterior à modelagem conceitual.</mark> 

<mark>Introduzido por Codd em 1970 (IBM/Califórnia).</mark> 

<mark>Não considera aspectos físicos de armazenamento, acesso e desempenho. Usada nos SGBDs do tipo relacional.</mark> 

Podemos visualizar cada entidade como sendo uma tabela de nosso banco de dados relacional. 

As relações no modelo relacional são conjuntos de dados vistos como tabelas cujas operações são baseadas na álgebra relacional (projeção, produto cartesiano, seleção, junção, união e subtração) e que manipulam conjuntos de dados. 

<mark>Os</mark> **<mark>elementos de um banco de dados relacional TABELAS</mark>** <mark>são:</mark> 

- **Tuplas/Registros/Linhas** 

- **Atributos/Colunas** 

- **Chaves** 

<mark>Em geral, a</mark> **<mark>Tabela</mark>** <mark>de um banco de dados relacional tem os seguintes aspectos:</mark> 

Contém os dados de um conjunto de entidades do mesmo tipo ou de um conjunto de relacionamentos. 

<mark>Apresenta em cada linha os dados de uma única entidade.</mark> 

Os atributos identificam cada uma das colunas da relação e cada linha, chamada de tupla, contém os dados de uma entidade ou de um relacionamento do mundo real. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>27</mark>** 



Caso a tabela armazene dados de um conjunto de relacionamentos, ela contém as duplas das entidades que relaciona e, conforme o caso, alguns atributos do relacionamento. 

Por exemplo: para representar a entidade clientes, uma tabela receberia esse nome para facilitar a compreensão de seu conteúdo e sua manipulação. Além disso, cada coluna receberia o nome do atributo que ela representa. 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Os **atributos** identificam cada uma das colunas da relação e cada linha, chamada de tupla. A linha apresenta os dados de uma entidade ou de um relacionamento do mundo real. 

Além disso, o **domínio** é um conceito importante existente no modelo relacional. Um domínio pode ser entendido como um conjunto de valores atômicos. Esse conceito define uma regra fundamental dos bancos de dados relacionais, que determina que o valor em uma coluna deve sempre pertencer a um domínio. Isso auxilia a garantir a integridade dos dados. 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>28</mark>** 



Assim como as relações representam um conjunto de entidades, o modelo relacional deve identificar uma forma de escolher ou identificar uma entidade específica do conjunto (Codd, 1970). Para isso, utilizamos as **chaves** . 

#### **<mark>Chaves</mark>** 

A **Chave Primária, ou Primary Key (PK)** , identifica atributo(s) cujo (conjunto de) valor(es) identifica(m) unicamente uma tupla em uma relação. 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Segundo Codd (1970), as principais características são:</mark> 

<mark>Não pode se repetir. Não pode ser nula. Deve ser mínima. Todas as colunas que compõem a chave primária são obrigatórias.</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>29</mark>** 



A chave primária também pode ser **formada pela composição de dois ou mais atributos** , como mostra a figura a seguir. 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A **Chave Estrangeira, ou Foreign Key (FK)** identifica uma coluna ou uma combinação de colunas, cujos valores aparecem necessariamente na chave primária de uma tabela. 

Fonte: Elaborada pelos autores (2024). 

<mark>O exemplo a seguir apresenta o relacionamento em um BD relacional.</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>30</mark>** 



<mark>Como podemos fazer a conversão do modelo conceitual para o modelo relacional?</mark> 

# **5. Conversão do modelo conceitual para modelo relacional** 

A conversão do modelo conceitual para o modelo relacional é um processo fundamental na criação de um banco de dados. Ele envolve a tradução de um modelo de entidade-relacionamento (ER), que é uma representação abstrata dos dados, em um modelo relacional, que pode ser implementado em um sistema de gerenciamento de banco de dados relacional (SGBDR) (Elmasri; Navathe, 2016). A conversão de um modelo para outro leva em consideração os seguintes pontos: 

<mark>Cada entidade é traduzida para uma tabela.</mark> 

<mark>Cada atributo da entidade def</mark> i <mark>ne uma coluna dessa tabela.</mark> 

Atributos identificadores da entidade correspondem à chave primária da tabela. 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>31</mark>** 



Caso algum de seus atributos seja **multivalorado** , para ele será criada uma tabela, contendo o atributo multivalorado e uma FK da tabela origem (Elmasri; Navathe, 2016). 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Na f</mark> i <mark>gura a seguir, você confere a tabela criada.</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**Relacionamentos - Possibilidades** (Elmasri; Navathe, 2016). 

1. Tabela própria 

2. Adição de colunas a uma das tabelas 

3. Fusão de tabelas 

- A alternativa depende da cardinalidade (máxima e mínima do relacionamento). 

## **<mark>Cardinalidade</mark>** 

Para os casos em que existe uma **Cardinalidade N:N** , o relacionamento deve ser convertido em uma tabela (associativa). 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>32</mark>** 





<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Médico (id, nome, CRM, especialidade)</mark> 

<mark>Paciente (id, nome, RG, convênio)</mark> 

<mark>Consulta (idMedico, idPaciente, dataHora)</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Para os casos de **Cardinalidade 1:N** , cada entidade será convertida em uma tabela. Na entidade cuja cardinalidade do relacionamento seja N, insere-se uma FK para estabelecer a relação. 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>33</mark>** 



<mark>Aluno (id, nome, rg, idCurso) Curso (id, nome, cargaHoraria)</mark> 

Agora, para os casos de **Cardinalidade 1:N, com atributo no relacionamento** , o conjunto de atributos do relacionamento deve ser convertido em campos que farão parte da tabela que conterá a ligação do relacionamento. 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Aluno (id, nome, rg, idCurso, periodo)</mark> 

<mark>Curso (id, nome, cargaHoraria)</mark> 

Já para **Cardinalidade 1:1** , em que temos **duas entidades obrigatórias** , precisamos considerar os seguintes aspectos: 

<mark>Substituir as duas entidades por uma única entidade. Escolher uma das identif</mark> i <mark>cações como chave primária.</mark> 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>34</mark>** 



E, para **Cardinalidade 1:1** , em que temos **uma entidade obrigatória** , precisamos substituir as duas entidades por uma única entidade; a chave primária será da entidade obrigatória. 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

Também, temos a **Cardinalidade 1:1** , quando a **entidade não é obrigatória** . Para esses casos, devemos substituir as duas entidades por uma única entidade. 



<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Servidor (id, nome, nomeDependente) Dependente (id, nome, nomeServidor)</mark> 

###### **Autorrelacionamento** 

Seguir as mesmas regras. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>35</mark>** 





<mark>Fonte: Elaborado pelos autores (2024).</mark> 

<mark>Acompanhe, agora, o que são linguagens de def</mark> i <mark>nição e de manipulação de dados.</mark> 

# **6. Linguagens de definição e de manipulação de dados** 

Como vimos até aqui, os bancos de dados relacionais foram desenvolvidos para lidar com a crescente complexidade dos sistemas de armazenamento de dados e a necessidade de estruturar informações de forma eficiente. Antes de serem criados, os sistemas de gerenciamento de dados eram frequentemente baseados em arquivos simples, o que tornava difícil a organização e recuperação de informações relacionadas. Com o aumento da quantidade e diversidade de dados a serem gerenciados, surgiu a necessidade de um modelo mais estruturado e flexível. 

O modelo relacional, introduzido por Edgar Codd na década de 1970, propôs uma abordagem baseada em tabelas interrelacionadas, em que cada tabela representa uma entidade e as relações entre elas são definidas por chaves. Essa abordagem oferece uma maneira intuitiva e poderosa de representar e manipular dados, permitindo consultas complexas e análises detalhadas. No entanto, para aproveitar ao máximo o modelo relacional, era necessário uma linguagem de consulta dedicada e eficiente. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>36</mark>** 





Assim, nasceu o **SQL (Structured Query Language)** , que fornece uma maneira padronizada e poderosa de interagir com os dados, permitindo aos usuários criar, modificar e consultar informações de maneira eficiente e intuitiva. Sua sintaxe simples e expressiva tornou-se amplamente adotada, impulsionando a popularidade dos bancos de dados relacionais e estabelecendo o SQL como uma habilidade fundamental para profissionais de banco de dados e desenvolvedores de software. 

## **<mark>Introdução à Linguagem SQL</mark>** 

SQL (Structured Query Language) é uma linguagem de programação projetada para gerenciar e manipular dados em sistemas de banco de dados relacionais. Desde o seu surgimento na década de 1970, SQL se tornou uma ferramenta fundamental em uma ampla variedade de aplicações e sistemas. 

#### **<mark>Princípios Fundamentais</mark>** 

O SQL opera com base em princípios fundamentais que o tornam uma ferramenta poderosa para o gerenciamento de dados, conheça tais princípios a seguir: 

## **<mark>01</mark> Declarativo** 

SQL é uma linguagem declarativa, o que significa que os usuários especificam quais dados desejam recuperar ou manipular, e não como fazê-lo. Isso permite aos usuários se concentrarem no que precisam, em vez de se preocuparem com os detalhes de implementação. 

## **<mark>02</mark> Independência de Dados** 

SQL oferece uma camada de abstração que permite aos usuários acessarem e manipularem dados sem precisarem se preocupar com a estrutura física do banco de dados. Isso promove a independência de dados e facilita a manutenção e evolução dos sistemas. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>37</mark>** 



## **<mark>03</mark> Ampla Utilização** 

SQL é amplamente adotado e suportado por uma variedade de sistemas de gerenciamento de banco de dados (SGBDs), incluindo MySQL, PostgreSQL, SQL Server, Oracle Database e muitos outros. Sua popularidade e padronização tornam SQL uma habilidade valiosa para profissionais de banco de dados e desenvolvedores de software. 

#### **<mark>Componentes Básicos</mark>** 

SQL consiste em vários componentes básicos para manipulação e consulta de dados, como: 



**DDL (Data Definition Language)** 

É usado para definir a estrutura dos objetos de banco de dados, como tabelas, índices, 



**DML (Data Manipulation Language)** 

É utilizado para inserir, atualizar, excluir e recuperar dados de uma ou mais tabelas. 

chaves e restrições. 



**DQL (Data Query Language)** 

Permite recuperar dados de uma ou mais tabelas, filtrar resultados, ordenar dados e 

realizar operações de junção para combinar dados de múltiplas fontes. 



**DCL (Data Control Language)** 

SQL tem mecanismos capazes de controlar o acesso aos dados armazenados, garantindo segurança e sigilo. 



**TCL (Transaction Control Language)** 

SQL fornece mecanismos para controlar transações, garantindo atomicidade, consistência, isolamento e durabilidade (ACID) nas operações de banco de dados. 

Em resumo, SQL é uma linguagem poderosa e versátil para manipulação e consulta de dados em sistemas de banco de dados relacionais. Sua ampla adoção, 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>38</mark>** 



simplicidade e eficiência fazem dele uma habilidade essencial para profissionais de dados e para quem desenvolve software em todo o mundo. Dominar SQL abre portas para uma variedade de oportunidades de carreira e é um passo fundamental no desenvolvimento de aplicações robustas e eficazes. 

# **<mark>7. Instalação do MySQL</mark>** 

O MySQL é um dos sistemas de gerenciamento de banco de dados relacionais (SGBDR) mais populares e amplamente utilizados no mundo. 

**Desenvolvido originalmente pela MySQL AB e, posteriormente, pela Oracle Corporation após sua aquisição, o MySQL é conhecido por sua confiabilidade, desempenho e facilidade de uso. Ele oferece uma variedade de recursos, incluindo uma linguagem de consulta baseada em SQL.** 

Além disso, o MySQL Workbench, uma ferramenta oficial de desenvolvimento e administração, fornece uma interface gráfica intuitiva para gerenciar bancos de dados MySQL, facilitando tarefas como modelagem de dados, administração de servidores e criação de consultas SQL. Sua licença de código aberto o torna acessível a uma ampla comunidade de desenvolvedores e empresas, sendo frequentemente escolhido para alimentar aplicativos web, sistemas de comércio eletrônico, aplicativos móveis e muito mais. 

Embora o MySQL tenha suas próprias extensões e funcionalidades específicas, ele geralmente segue os padrões SQL estabelecidos pela American National Standards Institute (ANSI) e pelo International Organization for Standardization (ISO). Isso 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>39</mark>** 



significa que os desenvolvedores familiarizados com SQL podem aplicar seus conhecimentos diretamente ao trabalhar com o MySQL, bem como os desenvolvedores familiarizados com MySQL encontram diversas similaridades para outros SGBDs, facilitando a migração entre diferentes sistemas de banco de dados relacionais e promovendo a interoperabilidade. 

#### **<mark>Usando o banco de dados</mark>** 

Agora, vamos abordar os principais comandos SQL de Definição (DDL) e Manipulação (DML) de dados, bem como os comandos para consultar (DQL) os dados desse banco. Ao final, você será capaz de: 



<!-- Start of picture text -->
01 02<br>Criar um banco de  Criar, alterar e<br>dados para seus  excluir tabelas desse<br>propósitos (DDL). banco de dados<br>(DDL).<br>03 04<br>Inserir, alterar e<br>Consultar dados nas<br>excluir dados nas<br>tabelas (DQL).<br>tabelas (DML).<br><!-- End of picture text -->

<mark>Sobre o DDL, conf</mark> i <mark>ra a seguir!</mark> 

#### **<mark>DDL (Data Defnition Language)</mark> i** 

O MySQL implementa a Linguagem de Definição de Dados prevista no padrão SQL. Para criar um banco de dados dentro do SGBD, utilizamos o comando CREATE DATABASE. A sintaxe de criação do banco de dados é a seguinte: 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>40</mark>** 



**<mark></> Código na área</mark>** 

**<mark>CREATE DATABASE nome</mark> _** **<mark>banco;</mark>** 

O nome de banco definido em **nome_banco** deve conter letras e números sem espaços em branco ou caracteres especiais. 

Para apagar um banco de dados dentro do SGBD, utilizamos o comando DROP DATABASE. Neste caso, a sintaxe é: 

**<mark></> Código na área</mark>** 

**<mark>DROP DATABASE nome</mark> _** **<mark>banco;</mark>** 

<mark>Mas atenção! Todos os dados são perdidos quando o banco de dados é apagado.</mark> 

**Depois de criar o banco, é necessário definir o banco em uso, com o comando:** 

**USE nome_banco;** 

**Isso faz com que todos os comandos SQL executados a partir deste ponto sejam aplicados no banco definido.** 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>40</mark>** 



<mark>Observe um exemplo do que foi mencionado anteriormente:</mark> 

##### **<mark></> Código na área</mark>** 

**CREATE DATABASE sistema_vendas; USE sistema_vendas;** 

Portanto, os comandos criam o banco de dados sistema_vendas e o definem como o banco em uso. E no caso das tabelas? Acompanhe a seguir! 

#### **<mark>Criação de tabelas</mark>** 

Com o banco de dados criado e em uso, é possível criar tabelas para armazenar dados. A **sintaxe** básica para criar uma tabela no MySQL é usando a cláusula CREATE TABLE. Aqui está a estrutura geral: 

**<mark></> Código na área</mark>** 

**CREATE TABLE nome_da_tabela ( nome_coluna1 tipo_de_dado1 [atributos], nome_coluna2 tipo_de_dado2 [atributos], ... nome_colunaN tipo_de_dadoN [atributos] );** 

<mark>Os elementos principais da sintaxe do comando de criação de tabelas são:</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>41</mark>** 



**nome_da_tabela** : é o nome que identifica a tabela que será criada, ele deve ser único no banco de dados, não deve conter espaços em branco nem caracteres especiais e deve representar os dados que serão armazenados. 

**nome_coluna** : é o nome de cada coluna da tabela, ele deve ser <u><mark>único na</mark> tabela, não deve conter espaços em branco nem caracteres especiais e</u> deve representar os dados que serão armazenados. 

**tipo_de_dados** : cada coluna pode armazenar um único tipo de dado definido, por exemplo: números inteiros, datas, texto etc. Veja a lista completa de tipos de dados suportados pelo MySQL em: <u><mark>https://dev.mysql.com/doc/refman/8.0/en/data-types.html</mark></u> 

**atributos** : atributos são parâmetros opcionais na criação das colunas da tabela; eles podem especificar, por exemplo, que determinada coluna deve conter valores únicos ou obrigatórios. Veja a lista completa de restrições em: <u><mark>https://dev.mysql.com/doc/refman/8.0/en/create-table.html#create-tabl e-types-attributes</mark></u> 

<mark>Observe um exemplo:</mark> 

##### **<mark></> Código na área</mark>** 

**CREATE TABLE vendas ( id INT AUTO_INCREMENT PRIMARY KEY, produto VARCHAR(100) NOT NULL, quantidade INT NOT NULL, preco_unitario DECIMAL(10, 2) NOT NULL, data_venda DATE NOT NULL );** 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>42</mark>** 



Esse exemplo é para criar uma tabela para armazenar vendas em um sistema. Desse modo, as colunas da tabela são: 

**id** : Identificador único do tipo INT (um número inteiro) tem os atributos AUTO_INCREMENT (o valor vai ser criado pelo banco de dados em sequência) e PRIMARY KEY (chave primária e identificador único de cada linha da tabela). 

**produto** : contém o nome do produto do tipo VARCHAR (sequência de caracteres) com um tamanho máximo de 100 caracteres, tem o atributo NOT NULL (não nulo, ou seja, é um dado obrigatório). 

**quantidade** : a quantidade de produtos vendidos do tipo INT com o atributo NOT NULL. 

**preco_unitario** : o preço cobrado por cada unidade do produto, do tipo DECIMAL(armazena números reais com até 10 dígitos e 2 casas decimais) tem o atributo NOT NULL. 

**data_venda** : data em que a venda foi feita, do tipo DATE (tipo usado para armazenar datas) e com o atributo NOT NULL. 

Sobre a **referência completa** de **Tipos em MySQL** , vale dizer que os tipos de dados que estudamos não são todos os que existem, portanto, você pode aprofundar seus conhecimentos consultando a documentação do SGBD. 



A documentação completa dos Tipos de Dados do MySQL pode ser consultada no botão a seguir. **Acesse** 

É possível, ainda, fazer **modificações de tabelas** . Nesse caso, a sintaxe básica para modificar uma tabela no MySQL é usar a cláusula ALTER TABLE. Observe a estrutura geral: 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>42</mark>** 



##### **<mark></> Código na área</mark>** 

**ALTER TABLE nome_da_tabela operação1, operação2, ... operaçãoN;** 

Portanto, **nome_da_tabela** é o nome da tabela que você deseja modificar, e **operação1, operação2, ..., operaçãoN** são as operações que você deseja realizar na tabela. As operações comuns incluem adicionar, modificar ou excluir colunas, adicionar restrições de chave, modificar o tipo de dados das colunas etc. 

Algumas operações mais comuns são: adicionar uma coluna; modificar o tipo de coluna; renomear uma coluna; e excluir uma coluna. Vamos ver como funciona cada um desses casos? 

Para adicionar uma nova coluna, temos: 

##### **<mark></> Código na área</mark>** 

**ALTER TABLE nome_da_tabela** 

**ADD nome_da_coluna tipo_de_dado [restrições];** 

<mark>Já para</mark> **<mark>modifcar o tipo de uma coluna</mark> i** <mark>, o código é:</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>43</mark>** 



**<mark></> Código na área</mark> ALTER TABLE nome_da_tabela MODIFY nome_da_coluna novo_tipo_de_dado [restrições];** 

<mark>E se for preciso</mark> **<mark>renomear uma coluna</mark>** <mark>, temos o código:</mark> 



<!-- Start of picture text -->
</> Código na área<br>ALTER TABLE nome_da_tabela<br>CHANGE  nome_antigo  nome_novo  tipo_de_dado<br>[restrições];<br><!-- End of picture text -->

<mark>Por f</mark> i <mark>m, para</mark> **<mark>excluir uma coluna</mark>** <mark>, utilizamos:</mark> 



<!-- Start of picture text -->
</> Código na área<br>ALTER TABLE nome_da_tabela<br>    DROP COLUMN nome_da_coluna;<br><!-- End of picture text -->

Esses são apenas alguns exemplos de operações que podem ser realizadas com a cláusula **ALTER TABLE** . Dependendo das necessidades específicas, outras operações podem ser aplicadas para modificar a estrutura da tabela de acordo com os requisitos do sistema. Por exemplo: 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>44</mark>** 



**<mark></> Código na área</mark> ALTER TABLE vendas ADD COLUMN nome_cliente VARCHAR(100);** 

Esse exemplo modifica a tabela Vendas para incluir uma coluna com o nome do cliente do tipo VARCHAR com 100 caracteres. 

Agora, a sintaxe para **apagar uma tabela** no MySQL é bastante simples. Você usa a instrução **DROP TABLE** seguida do nome da tabela que deseja excluir. Neste caso, a estrutura é: 



<!-- Start of picture text -->
</> Código na área<br>DROP TABLE nome _ da _ tabela;<br><!-- End of picture text -->

<mark>Por exemplo:</mark> 



<!-- Start of picture text -->
</> Código na área<br>DROP TABLE vendas;<br><!-- End of picture text -->

Esse comando apaga a tabela de vendas e todos os dados armazenados nela. 

Sobre a **referência completa da DDL** , os comandos que estudamos não são todos 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>44</mark>** 



os que existem. Você pode aprofundar seus conhecimentos consultando a documentação do SGBD. 



Clique no botão para consultar a documentação completa da DDL do MySQL. **Acesse** 

## **<mark>DML (Data Manipulation Language)</mark>** 

O MySQL implementa a Linguagem de Manipulação de Dados prevista no padrão SQL. A sintaxe para inserir dados em uma tabela no MySQL é bastante simples, basta usar a instrução **INSERT** . Aqui está a estrutura: 

##### **<mark></> Código na área</mark>** 

**INSERT INTO nome_da_tabela (coluna1, coluna2, ...) VALUES (valor1, valor2, ...);** 

<mark>Por exemplo:</mark> 

##### **<mark></> Código na área</mark>** 

**INSERT INTO vendas (produto, quantidade, preco_unitario, data_venda) VALUES ('Camiseta', 5, 25.99, '2024-04-22');** 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>45</mark>** 



Esse comando do exemplo insere o produto camiseta e seus dados na tabela vendas 

Quanto à **atualização de dados** em uma tabela no MySQL, a sintaxe é bastante simples, é só utilizar a instrução **UPDATE** , desta forma: 

**<mark></> Código na área</mark>** 

**UPDATE nome_da_tabela SET coluna1 = valor1, coluna2 = valor2, ... WHERE condição;** 

**Note o uso de WHERE** : a cláusula WHERE em SQL é usada para filtrar as linhas retornadas por uma consulta, especificando uma condição a que as linhas devem satisfazer para serem incluídas no resultado. 

<mark>Por exemplo:</mark> 

**<mark></> Código na área</mark> UPDATE vendas SET preco_unitario = 30.00 WHERE produto = 'Camiseta';** 

Portanto, esse comando modifica o preço unitário de todas as vendas do produto camiseta. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>46</mark>** 



Caso seja necessário fazer a **exclusão de dados** em uma tabela no MySQL, basta utilizar a instrução **DELETE** da seguinte maneira: 

**<mark></> Código na área</mark>** 

**<mark>DELETE FROM nome</mark> _** **<mark>da</mark> _** **<mark>tabela WHERE condição;</mark>** 

**Note o uso de WHERE** : a cláusula WHERE em SQL é usada para filtrar as linhas retornadas por uma consulta, especificando uma condição a que as linhas devem satisfazer para serem incluídas no resultado. 

Por exemplo: 

**<mark></> Código na área</mark>** 

**<mark>DELETE FROM vendas WHERE produto = 'Camiseta';</mark>** 

<mark>Este último comando, portanto, apaga todas as vendas do produto camiseta.</mark> 

**Tenha cuidado ao utilizar os comandos DELETE e UPDATE, sempre verifique se a cláusula WHERE está presente e se está correta.** 

<mark>Observe bem as consequências dos seguintes comandos.</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>47</mark>** 



Nos dois casos, **TODOS** os dados da tabela são perdidos ou comprometidos. 

A respeito da **referência completa da DML** , também, vale dizer que os comandos que estudamos não são todos os que existem, você pode aprofundar seus conhecimentos consultando a documentação do SGBD. 



Clique no botão para consultar a documentação completa da DDL do MySQL. **Acesse** 

Até o momento, você aprendeu a criar, alterar e remover Tabelas, além de  inserir, atualizar e apagar os sados destas tabelas. Mas você sabia que todas essas operações podem ser feitas utilizando a interface gráfica do MySQL Workbench? 



Confira o vídeo sobre esse assunto clicando no botão. **Acesse** 

## **<mark>DQL (Data Query Language)</mark>** 

O MySQL implementa a Linguagem de Consulta de Dados prevista no padrão SQL. As consultas em tabelas de um banco de dados SQL são feitas por meio do comando SELECT. 

Ao **mostrar os dados** de uma tabela, a  sintaxe básica de uma consulta é: 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>48</mark>** 



##### **<mark></> Código na área</mark>** 

**SELECT coluna1, coluna2, ... FROM nome_da_tabela;** 

Você pode definir uma lista de colunas separada por vírgula que você deseja visualizar, ou utilizar ‘*’, significando todas as colunas. Desta forma, se você quiser ver todos os dados da tabela vendas, pode executar: 



<!-- Start of picture text -->
</> Código na área<br>SELECT * FROM vendas;<br><!-- End of picture text -->

Esse comando serve para listar todas as vendas. 

De maneira semelhante ao que fazemos nos comandos DELETE e UPDATE, podemos filtrar os dados que são mostrados pelo comando SELECT usando a cláusula WHERE. Se você deseja ver somente as vendas de “Camiseta”, pode executar o comando: 



<!-- Start of picture text -->
</> Código na área<br>SELECT * FROM vendas WHERE produto = 'Camiseta';<br><!-- End of picture text -->

<mark>Já esse comando lista todas as vendas de camiseta.</mark> 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>49</mark>** 



E para **criar consultas** ? Bem, o uso da cláusula WHERE pode nos ajudar a obter conjuntos de dados mais significativos para nossas aplicações. Por exemplo, podemos listar somente as vendas de produtos cujo valor unitário seja maior que um determinado valor, digamos R$ 100,00. 

**<mark></> Código na área</mark>** 

**<mark>SELECT * FROM vendas WHERE valor</mark> _** **<mark>unitario > 100;</mark>** 

<mark>Ou vendas que ocorreram em uma determinada data:</mark> 

**<mark></> Código na área</mark>** 

**<mark>SELECT * FROM vendas WHERE data</mark> _** **<mark>venda = '2024-03-01';</mark>** 

Neste caso, estamos considerando uma lista das vendas feitas em 1° de março de 2024. Note o formato utilizado para data(AAAA-MM-DD), em que: AAAA - Ano com 4 dígitos; MM - Mês com 2 dígitos; DD - Dia com 2 dígitos. 

Você pode, também, especificar um intervalo de datas: 

**<mark></> Código na área</mark> SELECT * FROM vendas WHERE data_venda BETWEEN '2024-03-01' AND '2024-03-15';** 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>50</mark>** 



Aqui, trata-se de uma lista das vendas feitas na primeira quinzena de março de 2024. 

No caso da **referência completa de operações e funções do MySQL** , lembre-se de que os comandos que estudamos não são todos os que existem, você pode aprofundar seus conhecimentos consultando a documentação do SGBD. 



A documentação completa do Funções e Operações do MySQL pode ser consultada no botão a seguir. 

**Acesse** 

Para **ordenar resultados** , o comando SELECT pode receber diversas alterações e ajustes que veremos no decorrer do curso, um deles é justamente a ordenação dos valores que pode ser informada ao final do comando. 

**<mark></> Código na área</mark>** 

**SELECT * FROM vendas WHERE produto = 'Camiseta' ORDER BY data_venda ASC;** 

Esse comando lista todas as vendas do produto “Camiseta” ordenados pela data da venda de maneira crescente (ASC). Para ordenar por data decrescente, podemos utilizar DESC no lugar de ASC. 

##### **<mark></> Código na área</mark>** 

**SELECT * FROM vendas WHERE produto = 'Camiseta' ORDER BY data_venda DESC;** 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>51</mark>** 



Por fim, cabe destacar, novamente, que os comandos que estudamos não são todos os que existem, você pode aprofundar seus conhecimentos consultando a documentação do SGBD. 



<!-- Start of picture text -->
Clique no botão para conferir a documentação<br>completa do SELECT do MySQL.<br>Acesse<br><!-- End of picture text -->

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>52</mark>** 



# **<mark>Finalizando</mark>** 

Ao finalizar esta etapa, podemos refletir sobre a importância do conhecimento adquirido nesta Unidade Curricular de Bancos de Dados. Em um mundo em que a informação é um recurso valioso e abundante, compreender como os bancos de dados funcionam e como são projetados é essencial para qualquer profissional de informática. 

Até aqui, exploramos os fundamentos do projeto de banco de dados em suas diversas camadas: conceitual, lógica e física. Essas etapas são cruciais para o desenvolvimento de sistemas de informação robustos e eficientes, que atendam às necessidades de organizações em diversos setores. 

Além disso, vimos as linguagens de definição e manipulação de dados, habilidades essenciais para quem trabalha na área de informática. Por meio do estudo dessas linguagens, é possível se preparar para criar, modificar e consultar bancos de dados de forma eficaz. 

Desta forma, encerramos com a certeza de que você está equipado(a) com o conhecimento e as habilidades necessárias para enfrentar os desafios do mundo dos bancos de dados e contribuir para o sucesso de projetos de informática em sua futura carreira. 

**<mark>BANCO DE DADOS 1-</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>53</mark>** 



# **<mark>Referências</mark>** 

CHEN, P. P. S. The entity-relationship model—toward a unified view of data. **ACM Transactions on Database Systems** (TODS), v. 1 n. 1, p. 9-36, 1976. 

CODD, E. F. A Relational Model of Data for Large Shared Data Banks. **Communications of the ACM** , v. 13, n. 6, p. 377-387, 1970. 

ELMASRI, R.; NAVATHE, S. B. **Fundamentals of Database Systems** , 7. ed. [S. I.]: Pearson, 2016. 

HEUSER, C. A. **Projeto de banco de dados** : UFRGS. Porto Alegre: Grupo A, 2011. v. 4. Disponível em: https://app.minhabiblioteca.com.br/#/books/9788577804528/. Acesso em: 14 jun. 2023. 

SILBERSCHATZ, A. **Sistema de banco de dados** . São Paulo: Grupo GEN, 2020. Disponível em: https://app.minhabiblioteca.com.br/#/books/9788595157552/. Acesso em: 14 jun. 2023. 

**<mark>BANCO DE DADOS 1 -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>54</mark>** 





