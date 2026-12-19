

**SEGURANÇA DA INFORMAÇÃO CURSO TÉCNICO EM INFORMÁTICA PARA INTERNET** 





## **<mark>Créditos</mark>** 

**Equipe IFSC - Santa Catarina Professor** 

Hamilcar Boing Orlando Oliveira dos Santos Underlea Cabreira Correa 

**Equipe Designa Design Instrucional** 

**Coordenação de Projeto** 

Cíntia Costa 

Ester Konig 

**Coordenação Design Instrucional** Emily Mercuri 

**Design Instrucional** 

Claudete Andries 

**Design Gráfico** 

Ayrin Barboza 

**Revisão ortográfica** 

Priscila Verçosa 

**Todas as imagens deste livro são usadas sob Licença Envato Elements.** 

**Este trabalho está licenciado sob CC BY-NC 4.0** 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Ficha catalográf</mark> i** **<mark>ca</mark>** 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Apresentação</mark>** 

Neste conteúdo, serão abordados diversos aspectos da segurança da informação, como as normas de boas práticas, características fundamentais de sua compreensão, linguagens técnicas comunicadas nos ambientes profissionais de trabalho, além de uma breve introdução à prática de SI, para que você assimile esses importantes conceitos estudados. Com todo esse ensinamento, você estará apto para identificar vulnerabilidades e aplicar medidas de proteção adequadas, seguindo padrões e normas estabelecidas para garantir a confidencialidade, a integridade e a disponibilidade das informações. 

Ao final do curso, espera-se que você esteja capacitado para atuar com competência em diferentes contextos de segurança da informação, utilizando os conhecimentos adquiridos para melhorar práticas e processos relacionados à segurança em suas futuras posições profissionais. 

### **<mark>Objetivos</mark>** 

- Conhecer os principais conceitos de segurança da informação, visando preservar o sigilo, a integridade e a disponibilidade da informação. 

- Projetar e aplicar recursos de segurança da informação em desenvolvimento de sistemas. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Sumário</mark>** 



|1<br>. Segurança da Informação|**3**|
|---|---|
|2. Mitigando problemas de segurança|**12**|
|3. Design de segurança|**17**|
|4<br>. Implementando segurança no sistema - Parte 1|**22**|
|5<br>. Implementando segurança no sistema - Parte 2|**33**|
|6<br>. Modelos de segurança em ambientes corporativos|**42**|
|Finalizando|**51**|
|Referências|**52**|



**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>1. Segurança da informação</mark>** 

Para começar, é importante que você saiba mais sobre a segurança da informação. É uma área que tem por função estabelecer estratégias de proteção da informação contra vários tipos de ameaças que podem se originar interna ou externamente à organização. Essa proteção deve contemplar pessoas, processos e tecnologias. Portanto precisa considerar um conjunto de muitos elementos que envolvem a definição de controles, políticas, processos, procedimentos, diretrizes técnicas ou não técnicas, estruturas organizacionais, software, hardware etc. (ISO/IEC 27002, 2022). 

**Pensar em segurança da informação é antes de mais nada pensar numa cadeia de definições que estabelecem etiquetas que representam uma política de conduta que regulamenta a forma de se relacionar e de utilizar os ativos de negócios de uma organização.** 

Embora esses ativos não tenham de estar digitalmente sistematizados e na internet, neste curso o foco de estudo de segurança da informação será esse. 

Genericamente falando, um sistema de informação pode ser reconhecido como um conjunto de componentes inter-relacionados, que trabalham para, por exemplo, coletar, processar, armazenar, recuperar e distribuir dados/informação com a finalidade específica de realizar uma tarefa orientada a uma aplicação. Portanto, os sistemas de informação podem conter informações sobre pessoas, empresas, transações comerciais, financeiras, objetos, lugares, coisas de interesse etc., no ambiente, ao redor e dentro da própria organização (Cautela; Poloni, 2000). 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>3</mark>** 



### **<mark>Dado, informação e conhecimento</mark>** 

Você sabe a diferença entre dados e informação? Os dados são a matéria-prima da informação e os principais ativos de um sistema de informação. E embora muito se pareçam, para um sistema de informação, dado e informação têm características sutis, mas bastante distintas entre si. 

Podemos definir dados como um conjunto de fatos discretos, sem significado específico que servem como base para construção de um significado, isto é, como base de construção da informação que quando associada a um tipo de processamento neural pode vir a produzir/reproduzir algum tipo de conhecimento (Cruz, 2000; Bio, 1996). Portanto, dentro de um sistema, a informação seria um dado já sistematizado dentro de uma cadeia de relações significativas. 

**Por exemplo, nome e número são apenas dados quando não possuem associação com um tipo de significado, mas passam a ser uma informação quando se encontram associados ou relacionados a rua, pessoas, objetos, lugares etc.** 

Na definição clássica, um sistema de informação é composto de interfaces de entrada e processamento de dados cuja saída terá como resultado uma informação. Ou seja, algo com um significado específico. 

Assim, os sistemas de informação se tornaram repositórios cheios de grandes valores, altamente visados, e diariamente atacados pela chamada ciberespionagem, que busca obter acesso não autorizado a informações confidenciais de indivíduos, empresas ou governos. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>4</mark>** 





A ciberespionagem é uma atividade ilegal, realizada por hacker ou grupo de hackers independentes ou associados inclusive a governos, com objetivos de roubar segredos comerciais, informações estratégicas e/ou políticas, para obter vantagens competitivas. 

A seguir você conhecerá características fundamentais da segurança da informação, vamos lá? 

### **Características fundamentais na segurança da informação** 

Desenvolver sistemas seguros é um dever para qualquer organização que trabalha com dados pessoais. Proteger os dados virou lei no Brasil e em mais de 137 países, o que corresponde a 70% das nações do mundo (IAPP, 2024). Para garantir a proteção desses dados, é necessário que os sistemas sejam desenvolvidos a partir de critérios de segurança bem definidos. Portanto, durante o processo de desenvolvimento de software, todos os requisitos devem ser avaliados e estruturados considerando um conjunto de camadas que visam oferecer segurança da informação. 

Independentemente da complexidade da aplicação, a segurança da informação precisa ser pensada para garantir a tríade de qualquer sistema de informação. Isto é, **integridade** , **confiabilidade** e **disponibilidade** (Hintzbergen; Smulders; Baars, 2018). O sistema de informação deve executar sua tarefa de forma íntegra e confidencial, sem interferências internas ou externas que comprometam a sua disponibilidade. Isso significa, garantir que os dados ou as informações armazenadas pelo sistema de informação: 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>5</mark>** 



**<mark>(i)</mark>** <mark>não sejam passíveis de serem corrompidos, ou adulterados;</mark> **(ii)** sejam protegidos e mantidos de acesso exclusivo a usuários de áreas restritas do negócio; e 

**(iii)** estejam sempre disponíveis para que possam ser utilizados pela aplicação e seus respectivos usuários (ABNT ISO, 27001). 

Dentro do conjunto básico de requisitos que auxiliam o processo de desenvolvimento de software seguro sustentando a tríade de integridade, confidencialidade e disponibilidade, destacam-se: o desempenho, a escalabilidade, a elasticidade, a confiabilidade, a tolerância a falhas, a usabilidade e a segurança (Santana, 2024). 

Exemplos de requisitos não funcionais que envolvem o processo de projeto e desenvolvimento de software 

A aplicação deve responder em um tempo que seja aceitável para o usuário. Por exemplo, uma página web não pode **<mark>Desempenho</mark>** demorar mais do que alguns segundos para carregar, senão o usuário entenderá que a aplicação não está funcionando e acabará abandonado a aplicação. 

**<mark>Escalabilidade</mark>** 

Uma aplicação funcionará bem se o número de usuários for pequeno, mas deve estar preparada para o processamento e aumento repentino da carga. Uma aplicação é escalável quando, mesmo com o aumento de usuários (ou transações), ela suportar a demanda, sem que o seu desempenho se deteriore. 

**<mark>Elasticidade</mark>** 

Se refere a reserva de recursos de processamento computacionais. Alguns tipos de aplicações têm uma variabilidade muito grande no número de usuários em diferentes períodos. Por exemplo, uma aplicação que lave carros poderá ter muito mais requisições nos horários de 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>6</mark>** 



almoço, final de tarde e finais de semana. Nesses casos, rs recursos computacionais usados devem flutuar de acordo com a demanda para evitar que a aplicação desperdice recursos em períodos de pouco uso ou tenha problemas de desempenho e escalabilidade por falta de recursos nos horários de pico. Uma aplicação confiável deve sempre retornar uma resposta válida quando for requisitada. Uma disponibilidade de 100% é praticamente impossível, mas ela deve ser a mais alta **<mark>Conf</mark> i** **<mark>abilidade</mark>** possível. Além disso, quando houver uma falha, a aplicação deve retornar uma boa mensagem para o usuário, indicando o que aconteceu e o que o usuário pode fazer para contornar o problema. Por mais confiável que a aplicação seja, sempre haverá falhas, seja porque o usuário enviou dados inválidos, fez alguma ação inadequada, entre outras causas. Uma aplicação deve **<mark>Tolerância a falhas</mark>** saber lidar com falhas e ser recuperada para um estado válido, e nunca permitir que uma falha cause outros problemas. Toda aplicação tem algum modo de interação com o usuário, que pode ser no formato de telas ou via linhas de comandos. **<mark>Usabilidade</mark>** Independentemente da forma que for feita, a interação do usuário com a aplicação deve ser simples e fruída, de modo a facilitar o uso e o entendimento da aplicação por parte dos usuários. Praticamente toda aplicação vai coletar dados dos usuários tais como nome, e-mail ou até mesmo dados financeiros. É obrigação da aplicação garantir a segurança dos dados e **<mark>Segurança</mark>** informações dos seus usuários. Além disso, qualquer aplicação disponibilizada na internet pode ser alvo de ataques cibernéticos. Por isso é essencial garantir a segurança da aplicação e de sua infraestrutura. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>7</mark>** 



Para construir o pilar da disponibilidade, as decisões iniciais do projeto devem ter como foco o desempenho, a escalabilidade, a tolerância a falhas, a elasticidade, e a usabilidade da aplicação. Todas as decisões que envolveram a definição da arquitetura de software deverão responder às dimensões que atendam à disponibilidade. 

Algumas decisões são bem de alto nível, como escolher a linguagem de programação; o provedor de nuvem onde a aplicação será executada; o banco de dados que será utilizado; a arquitetura geral da aplicação (monólitos ou microsserviços). Outras já são de bem mais baixo nível, como decidir os dados dos quais será necessário fazer cache e como será implementada a comunicação com um serviço externo (Santana, 2024). 

**Note que aqui temos requisitos direcionados a diferentes níveis e camadas do processo de desenvolvimento de software.** 

O desempenho e a escalabilidade se referem ao tempo de resposta no processo de tarefas e otimização do tempo de execução dos algoritmos que estruturam a aplicação. Já a elasticidade associa-se à capacidade de a aplicação consumir os recursos de memória e processamento de forma adaptativa. 

Porém, como você sabe, não é possível garantir 100% de disponibilidade e portanto você deve assegurar que a aplicação seja capaz de tolerar falhas restaurando todos os processos originais desde o seu começo. Além de ser fácil e intuitivo para o usuário, deve atender ao requisito de segurança, isto é, proteger os dados e as informações dos usuários, a fim de construir o pilar de confiabilidade e integralidade. Ou seja, o código e os dados da aplicação devem permanecer acessíveis e íntegros para os usuários autênticos durante todo o processo de execução. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>8</mark>** 



### **Atendendo aos requisitos de segurança** 

Para atender a tais requisitos de segurança, é necessário criar políticas que implementem três diferentes camadas: 



**Camada de controle de acessos** 



**Camada de auditoria** 



**Camada de monitoramento** 

A primeira é a de **controle de acessos** para realizar controles de autenticação e autorização, mantendo os dados fechados e acessíveis apenas para usuários específicos. Depois vem uma **camada de auditoria** criando trilhas de rastreamento para as ações dos usuários dentro do sistema. E, então, a **camada de monitoramento** e supervisão para detectar intrusão e vulnerabilidades da aplicação. 

A camada de controle de acessos deve ter dois objetivos principais: o primeiro objetivo é o de **autenticação** para verificar se o usuário pode entrar na aplicação; e o segundo é a **autorização** para verificar se o usuário tem permissão para acessar um recurso. 

Os mecanismos de autenticação mais utilizados são os de login. Porém, dependendo do nível de segurança de que uma aplicação necessita, apenas pedir o usuário e a senha pode ser insuficiente, pois esse método possui várias vulnerabilidades — por exemplo, usuários que usam senhas extremamente simples ou ataques que interceptam a comunicação entre o cliente e o servidor. Portanto, além de identificar se o usuário é autêntico, é necessário verificar também se ele tem algum acesso aos recursos, exigindo que a construção de acesso seja suficientemente segura. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>9</mark>** 



Além das aplicações, os servidores também precisam ser protegidos e acessados apenas por usuários autorizados. Então, na autenticação de servidores, é preciso também definir políticas que identifiquem quais usuários podem acessar a infraestrutura da aplicação, como servidores e banco de dados, e quais serão os níveis de acesso que esse usuário vai ter na infraestrutura, isto é, o nível de autorização não pode ser padrão para todos os usuários. Procure usar padrões que implementem autenticação. 

Para implementar autenticação, será necessário criar políticas que descrevam os mecanismos de gestão de acessos (Access Maneger – AM) com: 



<!-- Start of picture text -->
Uma rota para o  Uma rota para<br>cadastro de novos  alteração de dados de<br>usuários usuários<br>Uma rota de<br>Uma rota que efetue a<br>autenticação na<br>verificação do token,<br>aplicação verificando<br>quando esse for<br>usuário e senha, ou<br>utilizado<br>usando token<br><!-- End of picture text -->

Caso o controle de autenticação falhe e um usuário acesse o sistema indevidamente, é necessário que esse usuário não tenha autorização para acessar os dados. Para isso, os dados devem estar encapsulados em uma nova camada, na qual permaneçam indisponíveis a tal usuário e íntegros no sistema. Isto é, os dados não podem estar abertos dentro da aplicação. Eles precisam ser fechados e protegidos com algum esquema que implique o uso de uma chave para acesso. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>10</mark>** 



Na camada de monitoramento, ferramentas de controles de detecção e intrusão serão essenciais para identificar o mais rápido possível anomalias advindas de possíveis ataques ou verificação de vulnerabilidade da própria aplicação. Na camada de auditoria, o objetivo é criar uma trilha que permita o rastreamento das ações executadas pelos usuários criando um histórico de como a aplicação atingiu o estado atual. Por meio da criação de fluxos contínuos de ações, podemos definir diversos rituais de revisões e aprovações para os acessos que podem diminuir muito o risco de problemas e oferecer um caminho para rastrear e localizar o problema. Um exemplo são as aplicações que utilizam assinaturas digitais. 



Quando um usuário deseja acessar um recurso, a aplicação gera um contrato e o envia para as partes assinarem e confirmarem a assinatura. As assinaturas podem ser realizadas pela validação de um número de telefone, e-mail, abertura de uma aplicação etc. As assinaturas, por sua vez, devem ser salvas em uma trilha na qual identifica quem foram as pessoas e quando essas assinaturas foram realizadas. Nem sempre será possível atender a 100% de todos os requisitos. Por exemplo, uma escolha pode ter um desempenho melhor, mas com a execução muito mais custosa que outra; assim como uma pode ter um custo baixo, mas a complexidade para o desenvolvimento dela ser muito alta. Existe sempre um ajuste para que se possa equilibrar os benefícios e as consequências das escolhas a serem feitas no projeto de desenvolvimento de software seguro. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>11</mark>** 



Para apoiar essas decisões, existem vários **_frameworks_** que orientam sobre o controle da privacidade e segurança da informação. Dentre os principais destacam-se a ABNT e ISO/IEC através da norma de segurança 27002. O National Institute of Standards and Technology (NIST), com padrões e boas práticas de segurança; o Center of Internet Control (CIS), com política para os 

###### **Cyberpedia** 

**Framework** : é uma estrutura predefinida que ajuda os desenvolvedores, ela que serve como base para a criação de um programa, serve para organizar e construir um código. 

vários níveis de controle de segurança; e a Open Web Application Security Project (OWASP), uma comunidade aberta, iniciada em 2001 com o objetivo de capacitar as organizações sobre como desenvolver, adquirir, operar e manter suas aplicações confiáveis em relação à segurança. 

A seguir você verá como diminuir os problemas de segurança mas antes, que tal fazer algumas atividades? Para isso, vá até a sala do curso e faça as atividades deste conteúdo para colocar em prática o que aprendeu. 

## **2. Mitigando problemas de segurança** 

Dando continuidade ao conteúdo de proteção e segurança, você vai conhecer agora situações em que sistemas e dispositivos de internet possam estar vulneráveis. Isso acontece devido a tentativas ou ações invasivas praticadas por usuários da mesma rede, ou redes externas, a sistemas ou dispositivos alvos. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>12</mark>** 



Acontecimentos como esses, que se surgem devido o uso da internet, são chamados de ataques cibernéticos. 



Um exemplo de ocorrências desse tipo aconteceu no ano de 2018, quando uma rede social renomada teve diversos dados pessoais de seus usuários acessados (Barreto, 2018). 

Siga em frente para conhecer mais sobre os ataques e as suas classificações. 

### **<mark>Ataques e classifcações</mark> i** 

Os ataques podem ser classificados em ativos e passivos: 

- Ataques passivos são os que fazem descobertas com o intuito de buscar informações do sistema. 

**Ex.:** um anúncio de ganhos de premiações, em que o usuário tenha de fornecer informações pessoais para que receba o prêmio. 

- Ataques ativos são os que executam ações nos sistemas invadidos com o intuito de prejudicar seu funcionamento. 

**Ex.:** Download de um arquivo que, ao ser acessado, habilita o agente invasor a percorrer todas as documentações de um sistema, alocando arquivos maliciosos que comprometerão as documentações do sistema, seja as deletando ou alterando suas informações de alguma forma. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>13</mark>** 





**Você conhece o termo Engenharia Social?** É o termo utilizado na definição da área que estuda as técnicas e práticas utilizadas para  a  obtenção  de informações  importantes,  ou  sigilosas  de  uma organização,  através  das  pessoas, funcionários e colaboradores de uma corporação ou de uma sociedade (Coelho, 2013). 

Dessa forma são realizados testes de acesso a contas bancárias, redes sociais, e até venda dessas informações para empresas que queiram se beneficiar desses dados. Esse agente pode se disfarçar como membro de empresas telefônicas, consultorias, efetuando ligações ou até mesmo realizando uma abordagem pessoal. 

Diversos acontecimentos na segurança da informação podem ocorrer a todo tempo, pois o fluxo de usuários é muito grande. O site Statista.com disponibiliza dados abertos sobre questões socioeconômicas, e no mês de abril de 2024, o total de usuários de internet no mundo foi de, aproximadamente, 5,44 bilhões de pessoas. 



<mark>Fonte: Statista (2024, on-line).</mark> 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>14</mark>** 



Tal fato traz uma reflexão, no sentido de quais maneiras se pode mitigar os possíveis problemas que surgem por meio dessa rede. Algumas delas são: 

**<mark>01</mark>** Não acessar contas **<mark>02</mark>** Atualizar o antivírus do pessoais quando navegar dispositivo em uso. em redes públicas. **<mark>03</mark>** Não acessar links que **<mark>04</mark>** Criar senhas que unem chegam via SMS, e-mail, caracteres especiais, números e letras etc. sem a confirmação segura do remetente. maiúsculas e minúsculas. 

No caso de auditoria da segurança, os agentes fiscalizadores vão minimamente buscar pela existência de uma política de segurança da informação que apoie controles relacionados ao tratamento de dados pessoais, tais como: controles de acesso, existência de cópias de segurança, uso de senhas e dados protegidos, compartilhamento de dados fechados, softwares atualizados, uso de correio eletrônico ou outras estratégias para autenticação de mais de um fator, e uso de antivírus atualizado, realização de revisões periódicas da política de segurança da informação, treinamento periódico de funcionários, gerenciamento de contratos e aquisições com observância ao tratamento adequado dos dados pessoais (Imoniana, 2016). 

Antes de continuar, que tal verificar o que foi estudado? Para isso, vá até a sala do curso e faça as atividades deste material, a fim de colocar em prática o que aprendeu. 

### **<mark>Normas e certif</mark> i** **<mark>cações</mark>** 

Você já sabe que a internet é consumida por usuários a todo momento, não é mesmo? Então, foi necessário criar regras que fossem aplicadas mundialmente, e 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>15</mark>** 



mantivessem um padrão em comum para a segurança da informação. Essas regras foram criadas com a Norma 27000, e com ela abriu-se a oportunidade de possíveis normas complementares: 

<mark>27000 - Princípios e vocabulário 27001 - SGSI Requerimentos 2005 27002 - 17799:2005 (até abril de 2007) 27003 - SGSI Guia de Boas Práticas 27004 - SGSI Monitorização, medição, análise e avaliação 27005 - Gerenciamento de risco</mark> 

<mark>Fonte: Moretti; Hungaro (2022, p. 4).</mark> 

Para aprimorar os conhecimentos na proteção de dados, existem cursos e treinamentos, que ao final de suas realizações, disponibilizam certificados que registram a aptidão para uma possível carreira profissional, as informações a seguir são do site <u><mark>https://seginfo.com.br.</mark></u> 

#### **01** 

###### **ISFS (** **_Information Security Foundation_ ) baseada na ISO 27002** 

Indicada àqueles que pretendem iniciar sua carreira na área de Segurança da Informação. São mostrados os conceitos básicos de Segurança da Informação contribuindo para o entendimento de quais informações são vulneráveis e quais medidas são necessárias para protegê-las. 

#### **02** 

###### **CompTIA Security+** 

Certificação internacional que demonstra competência em: Segurança de Redes; Conformidade e Segurança Operacional; Ameaças e Vulnerabilidades; Segurança de Aplicações, Dados e Estações; Controle de Acesso e Gerência de Identidade; e Criptografia. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>16</mark>** 



#### **03** 

###### **CEH (** **_Certified Ethical Hacker_ )** 

Uma das principais certificações internacionais e tem sido uma certificação de normalização. Além disso, o novo lançamento, CEHv8, é credenciado ANSI 17024. O programa de treinamento CEH tem sido amplamente utilizado pelo Pentágono a fim de treinar os profissionais que atuam na área de defesa de redes, como parte da Diretiva 8570 do Departamento de Defesa de Americano. 

A seguir, você verá pontos específicos de uma lei da segurança da informação, que auxilia os usuários e os responsáveis pelos dados a estabelecerem uma boa comunicação e parceria, em se tratando de proteção dos dados. 

## **<mark>3. Design de segurança</mark>** 

Em 2006 o matemático e cientista de dados britânico Clive Humby afirmou que o recurso mais valioso do mundo não é mais o petróleo, mas os dados (Wikipedia, 2024). Saber o que as pessoas consomem, como elas se comportam e quais são suas preferências é uma vantagem estratégica e competitiva muito poderosa. 



Quer saber mais sobre essa história? Acesse o site e conheça mais sobre **<mark>Clive Humby</mark>** <mark>.</mark> 

Nesta última década, os sistemas de informação passaram a sofrer ataques cibernéticos como nunca registrados. Segundo Checkpoint Research de 2024, os ataques cibernéticos globais aumentaram em 38% em 2022. O Brasil aparece como sendo o segundo país com mais registros de ataques cibernéticos. Foram 103,1 bilhões de tentativas, um aumento de 16% em relação ao que foi registrado em 2021. Informações como as anteriores introduzem um novo tópico neste estudo: a abordagem à lei que protege os ativos do usuário. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>17</mark>** 



### **<mark>Lei Geral de Proteção de Dados(LGPD)</mark>** 

Considerando o direito à privacidade conquistado no artigo 12 da Lei Universal dos Direitos Humanos; no artigo 5° da Constituição brasileira de 1988, na Lei Geral de Proteção de Dados Pessoais (LGPD) 13.709/2018 e mais recentemente atualizada na Emenda Constitucional n.° 115 de 2022, proteger dados pessoais virou uma obrigação com regimento jurídico para as organizações. 



Diferentemente da definição utilizada dentro de um sistema de informação, dados, para a LGPD, são tudo aquilo que identifica ou pode identificar alguém. Por exemplo: nome, CPF, endereço etc. Esses dados podem ser classificados como dados pessoais, e dados pessoais sensíveis. Esse último se refere a qualquer categoria de dado pessoal que guarda uma informação que exponha, por exemplo, preferência, opinião política, gênero, saúde, vida sexual, origem étnica, convicção religiosa etc. 

A Lei Geral de Proteção de Dados foi promulgada em 2018, mas entrou em eficácia plena somente em Setembro de 2020, e com sanções e multas válidas somente a partir de Agosto de 2021. Conforme estabelece o Art. 1º essa Lei: 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>18</mark>** 







dispõe sobre o tratamento de dados pessoais, inclusive nos meios digitais, por pessoa natural ou pessoa jurídica de direito público ou privado, com o objetivo de proteger os direitos fundamentais de liberdade e de privacidade e o livre desenvolvimento da personalidade da pessoa natural. 





Desde então, as organizações, os chamados agentes de tratamento (controlador e/ou operador) ganham o direito de continuar tratando os dados pessoais, mas agora sob condições bem definidas. Isto é, apesar de poderem tratá-los, as organizações não são donas dos dados das pessoas, e desde então são juridicamente responsáveis pela proteção e garantia constitucional de sua privacidade, podendo receberem sanções de multas caso não cumpram com o estabelecido pela lei. 

Para efetuar o tratamento de dados, a LGPD permite que as organizações realizem 20 tipos de tratamento diferentes, que são: coleta, processamento, produção, recepção, armazenamento, acesso, extração, difusão, classificação, utilização, modificação, reprodução, transmissão, distribuição, transferência, comunicação, arquivamento, eliminação, controle e avaliação. 

**Mas antes que esses dados possam entrar num processo de tratamento, a Lei Geral de Proteção de Dados determina que o agente de tratamento tenha o consentimento prévio do titular do dado. Ou seja, o consentimento da pessoa à qual um determinado dado pertence.** 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>19</mark>** 



Os agentes de tratamento têm por obrigação oferecer ao titular do dado acesso facilitado, claro e ostensivo acerca das informações sobre como seus dados serão tratados. Assim devem deixar claro ao titular: 

<mark>A f</mark> i <mark>nalidade específca do tratamento.</mark> i 

A forma e duração do tratamento, observados os segredos comercial e industrial. 

<mark>A identif</mark> i <mark>cação do controlador.</mark> 

<mark>As informações de contato do controlador.</mark> 

As informações acerca do uso compartilhado de dados pelo controlador a sua finalidade. 

<mark>As responsabilidades dos agentes que realizarão o tratamento.</mark> 

<mark>Os direitos do titular. (LGPD, 2024).</mark> 

Para tanto, todos os sistemas de informação que coletam, processam e armazenam dados pessoais deverão obrigatoriamente, conforme determinado na LGPD n.° 13.709/2018, incluir no seu processo de políticas regras de controle para consentimento sobre o tratamento, prazo de retenção de dados, segurança da informação, identificação e coleta de dados necessários e classificação dos dados que não podem ficar abertos ou acessíveis a um determinado setor interno da empresa. 

Tornar o usuário ciente da política de privacidade e do termo de uso desses dados deve ser um requisito obrigatório antes de permitir que o usuário inicie a interação com um sistema. O usuário deve ter uma opção de escolha na qual ele possa consentir ou retirar seu consentimento em relação a interação com o sistema, a qualquer momento. Por isso, é importante que haja um consentimento para cada finalidade. 

Por exemplo, consentimento para aceitar a comunicação por e-mail sobre a empresa; um consentimento para receber a comunicação de parceiros quando for o 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>20</mark>** 



caso; permitir compartilhar dados com terceiros para a prestação e melhoria de serviços, etc. Cada um desses termos devem estar disponíveis antes da interação do usuário com o sistema, mas para ter segurança jurídica, é importante registrar todo o processo. Ferramentas como AdOpt podem oferecer apoio para realizar esses requisitos. 

Dentre os tratamentos de informações, a seguir estão elencados alguns tópicos fundamentais da LGPD: 

O Art. 18 desta Lei, determina que o titular dos dados pessoais tem direito a obter do agente controlador, a qualquer momento e mediante requisição: a confirmação da existência de tratamento; acesso aos dados; correção de dados incompletos, inexatos ou desatualizados; anonimidade, bloqueio ou eliminação de dados desnecessários, excessivos ou tratados em desconformidade com o disposto nesta Lei etc. 

No Art. 49, a lei determina que os sistemas utilizados para o tratamento de dados devem ser estruturados de forma a atender aos requisitos de segurança, aos padrões de boas práticas e de governança e aos princípios gerais previstos nesta lei e às demais normas regulamentares. (LGPD, 2024) 







No Art. 46 da LGPD, os agentes de tratamento devem adotar medidas de segurança técnicas e administrativas aptas a proteger dados pessoais de acessos não autorizados e de situações acidentais ou ilícitas de destruição, perda, alteração, comunicação ou qualquer forma de tratamento inadequado ilícito. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>21</mark>** 



A Lei Geral de Proteção de Dados exige que as **medidas preventivas das empresas sejam maiores do que as medidas corretivas** . Treinamento periódico a funcionários e terceiros; obter e manter as ferramentas de segurança atualizadas; usar controle de acesso lógico e físico a áreas restritas do sistema; manter contratos atualizados com fornecedores de produtos/serviços críticos etc., são exemplos de ações obrigatórias para as organizações que utilizam dados pessoais em sua base. 

A seguir, você estudará mais sobre o tratamento dos tipos de vulnerabilidade que os sistemas de informação podem sofrer e quais estratégias podem ser adotadas para a construção da camada de segurança. 

Siga em frente, mas, antes, que tal fazer algumas atividades para verificar o que estudou? Para isso, você já sabe, vá até a sala do curso! 

## **4. Implementando segurança no sistema - parte 1** 

Agora você conhecerá informações relacionadas a ataques cibernéticos, incluindo os principais tipos de ataques e os principais conceitos relacionados ao protocolo TCP-IP. 

### **<mark>O que é um ataque cibernético?</mark>** 

Os ataques cibernéticos são ações promovidas por pessoas que visam causar danos ou obter o controle ou o acesso a documentos e sistemas importantes em uma rede de computadores pessoais ou comerciais (Microsoft, on-line). 

Esses ataques têm diferentes métodos e objetivos e exploram diversos tipos de vulnerabilidades de sistemas computacionais. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>22</mark>** 



E quais os principais tipos de ataque cibernético? A origem das vulnerabilidades que possibilitam ataques cibernéticos pode estar nas redes de computadores e/ou hardware, programação/codificação de softwares e no comportamento dos usuários. 

Os principais tipos de ataques cibernéticos, classificados pela estratégia e o objetivo de ataque estão listados a seguir. 

##### **<mark>Redes de computadores/ hardware</mark>** 

Nessas redes, os tipos de ataque são a negação de serviço e _ransomware_ . E o que é cada um deles? 



###### **<mark>Negação de serviço</mark>** 

Os ataques de negação de serviço visam sobrecarregar um equipamento conectado em rede e impedir o acesso aos serviços prestados por este equipamento. Em geral, botnets (redes de computadores infectados com um malware que podem ser controlados a distância) são utilizadas para realizar um DDOS (ataque de negação de serviço distribuído), onde uma grande quantidade de computadores infectados são utilizados para atacar algum equipamento com uma quantidade gigantesca de requisições de serviços. 



###### **<mark>Ransomware</mark>** 

É uma técnica que, após a invasão de um sistema computacional, criptografa todos os dados presentes nos dispositivos de armazenamento conectados a este sistema e “exige um resgate” para poder liberar a senha de decifragem. Esta é uma das técnicas que mais causam prejuízos a empresas na atualidade. 

##### **<mark>Programação/codifcação de softwares</mark> i** 

Na programação ou codificação de softwares, os tipos de ataque são os _malwares_ e a injeção de código. Veja o que são eles: 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>23</mark>** 



# **<mark>01</mark>** 

###### **<mark>Malwares</mark>** 

São softwares que exploram vulnerabilidades de hardware ou software que permitam a execução de softwares não autorizados. Após instalados, estes softwares permitem exercer o controle de várias funções do computador e acesso a dados. 

# **<mark>02</mark>** 

###### **<mark>Injeção de código</mark>** 

O desenvolvimento de sistemas computacionais exige um trabalho prolongado e meticuloso. Porém, em muitos casos, podem existir vulnerabilidades em sistemas computacionais por falhas na codificação ou das ferramentas computacionais utilizadas para a produção destes sistemas de software. O invasor se aproveita destas vulnerabilidades para realizar a inserção e execução de código não autorizado que poderá expor dados sensíveis de uma empresa e seus usuários. O ataque pode utilizar ferramentas específicas para essa finalidade que automatizem os testes para a detecção das vulnerabilidades ou para que seja realizado manualmente. 

A prevenção desse tipo de ataque envolve a correta codificação de sistemas, o uso de ferramentas confiáveis e o uso de testes específicos de penetração (pentest) para testar a integridade dos sistemas a esse tipo de ataque. 

##### **<mark>Comportamento dos usuários</mark>** 

Em relação ao comportamento dos usuários, os ataques podem ser com engenharia social, _phishing_ , _spoofing_ e ataques de senha. Veja detalhes a seguir. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>24</mark>** 



###### **A engenharia social** 

é um conjunto de ações de coleta de dados em locais públicos para tentar identificar padrões comportamentais de um usuário. Estas informações são utilizadas como base para outros tipos de ataques. 

###### **Spoofing** 

consiste no uso de informações falsas tentando fingir ser uma fonte confiável de informações. Pode estar associado a um e-mail falso (spam), a uma página falsa de conteúdo similar a uma página de dados verdadeira ou a falsificação de endereços IP. 







###### **Phishing** 

é a estratégia de “enganar” o usuário, utilizando informações falsas que, por falta de conhecimento ou por confiança da vítima, induza-o a fornecer dados sensíveis ou a executar ações ou programas maliciosos. As principais estratégias para disseminar phishings são aplicativos de comunicação (WhatsApp, Telegram etc.), e-mails, SMS e redes sociais, muitas vezes utilizando técnicas de engenharia social. 

Em relação aos ataques de senha, podem ser de força bruta e ataque de dicionário. 

- **Ataque de força bruta** consiste no uso de um algoritmo para testar todas as senhas possíveis para acesso a um sistema computacional. 

- **Ataque de dicionário** consiste no uso de uma base de dados contendo nomes de usuários e senhas mais utilizados para tentar acessar um sistema computacional. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>25</mark>** 



Algumas bases de dados contendo nomes de usuários e senhas que são encontradas na Internet podem ter tamanhos de megabytes a gigabytes. 



Leia mais em Segurança de sistemas de informação (Agra; Barboza, 2019, p. 25-44). 

### **<mark>Varredura de portas TCP-IP</mark>** 

A internet é a infraestrutura da maioria dos ataques cibernéticos. Sua estrutura, baseada no protocolo TCP/IP oferta diversos serviços, baseados em diferentes protocolos, que são acessados por um recurso conhecido como portas. Como exemplos, podemos citar o protocolo HTTP (hypertext transfer protocol), que utiliza a porta 128 (80 em hexadecimal) para acesso às páginas web e o protocolo FTP (file transfer protocol), que utiliza as portas 32 e 33 (20 e 21 em hexadecimal), que permite fazer transferência de arquivos. 



A varredura de portas ou escaneamento de portas é o nome dado à técnica para avaliar as portas de serviços do protocolo TCP-IP de um determinado equipamento conectado à internet e identificar o estado delas, se estão disponíveis (abertas) ou indisponíveis (fechadas) para uso. A partir da relação de portas abertas do protocolo TCP-IP, um usuário malicioso pode definir estratégias para promover ataques cibernéticos. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>26</mark>** 



**O objetivo do escaneamento é verificar se o estado de uma ou mais portas é aberto e se é possível explorar vulnerabilidades a partir daquela porta aberta. A varredura de portas também pode ser utilizada como parte do processo de checagem de segurança de um determinado sistema web.** 

A varredura de portas de serviços do protocolo TCP-IP é realizada por ferramentas de software e envolvem três principais técnicas: 

###### **Ping scans** 

Este tipo de varredura utiliza o protocolo ICMP para avaliar se um destino está ativo ou não e pode ser direcionado a um endereço IP específico ou um grupo de endereços IP. Tem como função avaliar se um ataque a um ou mais alvos específicos é viável. Caso o retorno da varredura seja um resultado negativo significa que aqueles endereços IP não possuem computadores/equipamentos de rede correspondentes e não justificam um ataque. 

###### **TCP scan** 

A varredura de protocolo TCP verifica o status de um destino. Sua função é avaliar se determinado serviço está disponível em uma determinada porta de um equipamento (computador ou equipamento de rede). Para tal, é enviada uma requisição de serviço e é avaliado se ocorre um retorno do equipamento alvo para aquela requisição, indicando que aquele serviço está em funcionamento ou não naquele equipamento alvo. 

###### **UDP scan** 

A varredura de protocolo UDP visa encontrar portas abertas em um equipamento na rede Internet. Um pacote contendo dados aleatórios é enviado a um equipamento alvo e é avaliado se existe uma resposta do destino, via protocolo ICMP. A partir da resposta é possível identificar o status daquela porta, se aberta ou fechada. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>27</mark>** 



Conheça, a seguir, as etapas básicas no processo de estabelecimento de uma comunicação por meio da Internet, na qual um processo de escaneamento de portas se baseia. 

Etapas básica do estabelecimento da comunicação entre um computador cliente e um servidor na Internet 



<!-- Start of picture text -->
Etapas básicas de uma<br>Computador do<br>comunicação na  Servidor**<br>usuário*<br>Internet via TCP-IP<br>O computador de um<br>usuário envia um pedido de<br>sincronização, ou seja, uma<br>solicitação de comunicação<br>com um servidor na internet<br>Passo 1<br>SYN<br>»»»»»<br>O servidor recebe a requisição<br>e, se o serviço requisitado está<br>disponível, responde com um<br>SYN ACK, ou seja, com o aceite<br>de estabelecimento de<br>comunicação<br>Passo 2<br>««««««« SYN ACK<br>O computador do usuário<br>recebe o aceite do servidor e<br>envia um sinal que recebeu a<br>Passo 3 informação<br>SYN ACK »»»»»<br><!-- End of picture text -->

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>28</mark>** 



Após o estabelecimento da conexão inicia a comunicação **<mark>Passo 4</mark>** de dados entre computador e servidor 

<mark>Fonte: Elaborado pelo autor.</mark> 

<mark>A seguir, você vai saber mais sobre a criptograf</mark> i <mark>a.</mark> 



Conheça algumas **Técnicas de varredura de portas** : **Acesse** E aproveite para ler o capítulo 5 do livro **Fundamentos de segurança da informação** (Barreto, 2018). **Acesse** 

### **<mark>Criptograf</mark> i** **<mark>a</mark>** 

Criptografia é uma técnica de proteção de dados que utiliza algoritmos para cifrar (criptografar) e decifrar (descriptografar) um conjunto de dados a partir de chaves de acesso (senhas). Essa técnica permite “embaralhar” os dados, dificultando o acesso a dados críticos, tanto na transmissão como no armazenamento de dados. Após o processo de criptografia, apenas os detentores da chave de acesso e do algoritmo utilizado poderão realizar o processo de decifrar dados para ter acesso às informações originárias, garantindo a segurança das mesmas contra acessos indevidos. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>29</mark>** 



**A técnica de criptografia é amplamente utilizada e existem diversos algoritmos de criptografia conhecidos, que podem ser classificados como simétricos ou assimétricos. Um algoritmo de criptografia simétrica utiliza apenas uma chave para os dois processos de cifragem e decifragem.** 

Muitos softwares permitem o armazenamento de dados criptografados, utilizando apenas uma chave (criptografia simétrica). Já em um algoritmo assimétrico, existem duas chaves, a chave pública e a chave privada, sendo que existe a necessidade de cifrar com uma chave e decifrar com a outra chave. Nem mesmo a chave utilizada para cifrar consegue decifrar um conjunto de dados. 

Um exemplo de aplicação de **criptografia simétrica** é a utilizada por softwares de compactação de arquivos, tais como o Winrar, da empresa Rarlab. Outro exemplo é de softwares de criptografia de arquivos para armazenamento, como o AxCrypt, da empresa de mesmo nome. Nesses exemplos, é possível, por meio do respectivo software, criptografar ou compactar um arquivo e utilizar uma senha de proteção para o arquivo gerado, que será a mesma senha para reverter o processo adotado. 

Um exemplo de aplicação de **criptografia assimétrica** é o uso no processo de certificação digital. No modelo brasileiro de certificação digital, estabelecido pela lei federal Lei n.º 14.063 /2020, existem instituições certificadoras que emitem certificados digitais, gerando uma chave privada (que é entregue ao usuário e a este cabe a guarda com segurança desta chave) e uma chave pública (que é armazenada em um repositório de uma empresa certificada). Essas chaves podem ser utilizadas de duas diferentes formas: 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>30</mark>** 



# **<mark>01</mark>** 

###### **<mark>Autoria e integridade</mark>** 

um usuário criptografa um conjunto de dados e envia a um determinado serviço do governo federal, por exemplo. O acesso a esses dados só será possível utilizando a chave pública específica daquele usuário (armazenada em uma empresa certificada, conforme a legislação). Se a chave pública daquele usuário puder decifrar os dados, isto garante que a sua chave privada foi utilizada para gerar os dados criptografados, reconhecendo a autenticidade e integridade do conjunto de dados. 

# **<mark>02</mark>** 

###### **<mark>Sigilo</mark>** 

um usuário criptografa um conjunto de dados com uma chave pública de um outro usuário e envia estes dados para o segundo usuário. Apenas a chave privada do segundo usuário poderá decifrar os dados, garantindo o sigilo no envio das informações. 

A figura a seguir mostra as diferenças nos dois métodos de uso de chaves assimétricas, autenticidade e confidencialidade. Nos dois exemplos, a principal diferença é qual chave é utilizada para cifrar e decifrar os dados. Ressalta-se que a chave privada é restrita ao usuário, e a chave pública fica armazenada em um repositório de chaves públicas. 

###### <mark>Uso de chaves assimétricas</mark> 





**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>31</mark>** 



As chaves (senhas) dos algoritmos de criptografia de dados são dimensionadas em bits e, quanto maior o tamanho de uma chave, maior a segurança do processo de criptografia. Contudo, a segurança dos dados está diretamente relacionada à força da senha, que representa o grau de dificuldade em descobrir a senha, e à guarda da senha, que deve ser mantida em local seguro. 

Um algoritmo de criptografia não produz resultados em série, ou seja, se uma determinada cadeia de dados for criptografada com apenas uma única letra ou número diferente, o resultado da criptografia será completamente diferente. Por meio do site **<u><mark>MD5 Hash Generator</mark></u>** é possível realizar testes. 

Acompanhe no exemplo como foram utilizadas duas palavras-chave idênticas, diferindo apenas na primeira letra (uma usa letra maiúscula e a outra usa letra minúscula) e os resultados gerados: 



a) palavra-chave: InstitutoFederaldeSantaCatarina resultado MD5 hash: f1627f9e12e34c1c632077371fb069d0 resultado SHA1 hash: fbdc86d3a2f50b738b9b1c8218522ff47 edcb3cf b) palavra-chave: institutoFederaldeSantaCatarina resultado MD5 hash: 0cd506cf1b8bf400174b8ed13b3b88a3 resultado SHA1 hash: 943181dc02912001f0352974f0e2c3d42 2ebaca2 

O uso de algoritmos tradicionais de criptografia pode representar um risco à segurança, em especial no caso do uso de “senhas fracas”. Uma solução conhecida 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>32</mark>** 



para minimizar o problema é a técnica conhecida como “ **salt** ”, que consiste em, após o processo de criptografia, adicionar campos com valores aleatórios em posições específicas na cadeia de dados criptografados, alterando o valor criptografado e impedindo o uso de engenharia reversa para identificar a senha original. 

O algoritmo que decifra dados deverá, quando do uso da técnica de “salt”, antes de aplicar a chave de decifragem, remover os dados aleatórios inseridos. Essa técnica insere um grau de dificuldade mesmo quando o algoritmo de criptografia é conhecido, pois somente com o conhecimento das posições adicionadas com valores aleatórios será possível a decifragem. 



Leia mais sobre criptografia em: **Segurança de dados** (Terada, 2008, p. 44-181), da bibliografia complementar. 

## **5. Implementando segurança no sistema - parte 2** 

Agora você vai estudar alguns conceitos relacionados a vulnerabilidades de sistemas computacionais e técnicas de prevenção ou minimização de riscos de segurança da informação. 

### **<mark>Assinatura digital</mark>** 

É um recurso que permite a assinatura e autenticação de documentos no formato digital, dispensando a assinatura física de documentos. No Brasil, a Lei federal n.º 14.063, de 2020, regulamenta “o uso de assinaturas eletrônicas entre entes 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>33</mark>** 



públicos, em atos de pessoas jurídicas e em questões de saúde e sobre as licenças de softwares desenvolvidos por entes públicos…”. A assinatura digital e a checagem de autenticidade de documentos é realizada por um sistema de autenticação sendo, no Brasil, pelo sistema gov.br. 

### **Conceito e modelos de chaves públicas - Infraestrutura de Chaves Públicas (PKI)** 

A infraestrutura de chaves públicas é a base do uso de certificados digitais, que possibilitam recursos como criptografar e assinar documentos digitalmente. A função dos certificados digitais é garantir a autenticação de usuários, dados e equipamentos conectados a Internet, evitando fraudes. As principais aplicações desta tecnologia são a autenticação de conexões VPN, de computadores em redes Wi-Fi, de arquivos e e-mails transmitidos e recebidos, dentre outros. 

No Brasil, a estrutura pública criada para gerir os certificados digitais chama-se ICP-Brasil e é composta por diversas empresas, tanto públicas quanto privadas, que dividem as atividades de emissão, armazenamento, backup e as demais atividades de manutenção do sistema. O uso dos certificados digitais está, por exemplo, na transmissão de dados entre empresas e governo federal, na declaração de dados fiscais, impostos e demais informações contábeis. 



A conexão, transmissão e recepção ou o simples armazenamento de dados utilizando recursos de assinatura digital garantem uma camada extra de proteção a sistemas computacionais e tendem a ser amplamente utilizados para minimizar os 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>34</mark>** 



riscos de segurança da informação e é altamente recomendável que seu uso esteja previsto nas etapas de desenvolvimento de softwares. 



Leia mais em **Fundamentos de segurança da informação** (Barreto, 2018, p. 111-122). 

### **Tipos de vulnerabilidade e ferramentas de análise** 

Vulnerabilidades são possíveis falhas ou fragilidades em um sistema informatizado (pessoas, computadores, redes e demais recursos) que podem permitir o acesso a dados sensíveis de uma pessoa ou corporação. São as portas de entrada para ataques que devem ser identificadas e eliminadas, para reduzir os riscos associados em ataques hackers. 

Existem diversos tipos de vulnerabilidades, dentre os quais podemos destacar como principais falhas: **as vulnerabilidades humanas** ; **as vulnerabilidades em sistemas de software** ; e **a vulnerabilidade de hardware** . Veja mais detalhes sobre cada uma delas a seguir. 

##### **Vulnerabilidades humanas: segurança e autenticação de usuários** 

O acesso a dados e sistemas sempre exige um processo de autenticação, determinando a disponibilização ou não de acesso a dados, sistemas, níveis de privilégios e outros recursos de sistemas computacionais. Uma das principais formas de quebra de segurança da informação é por meio de acesso não autorizado a sistemas computacionais, utilizando credenciais de usuários legítimos pela quebra dos mecanismos de proteção, em especial, as senhas. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>35</mark>** 



Esse tipo de ataque pode ser realizado por diversas técnicas, como a engenharia social, a instalação de _malwares_ que capturam a tela e ou teclado de um determinado computador, os ataques de força bruta (quando um software testa a totalidade de combinações de senhas possíveis) ou os ataques de dicionário (quando uma base de dados enorme com senhas retiradas de outras fontes). Tudo isso serve para testar de que forma é possível quebrar a segurança de um determinado computador ou serviço. 



A prevenção envolve, em especial, atividades de educação de usuários em relação à segurança da informação, tais como o uso de senhas fortes, a identificação de _phishings_ e _spoofings_ , dentre outros. Outras ações podem envolver a correta proteção de sistemas operacionais contra a instalação de _malwares_ , a criptografia de dados e  conexões de redes e, no âmbito do desenvolvimento de sistemas, o uso de sistemas de autenticação em diversas etapas (sistemas que utilizam mais de um sistema de segurança além dos tradicionais usuário e senha). 

O processo de autenticação de usuários deve considerar as diversas possibilidades de acesso a sistemas computacionais e informações, incluindo acesso local e acesso remoto. A prevenção de vulnerabilidades deve avaliar e estabelecer ações preventivas contra o uso de senhas frágeis de acesso a redes e softwares, a falta de autenticação de dois ou mais fatores para acesso a softwares; priorizar o uso de VPNs em conexões remotas à sistemas críticos, avaliar sistemas de segurança de equipamentos, e o uso de ferramentas como antivírus e firewalls. 



Leia mais sobre autenticação de usuários e segurança em **Segurança de Dados** (Terada, 2008, p. 182-193), da bibliografia complementar. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>36</mark>** 



Ações importantes de prevenção a riscos humanos devem prever a capacitação de usuários para identificar possíveis fontes de ataques, como _malwares_ , _phishing_ e _spoofing_ . Nenhum sistema de segurança será eficaz se o usuário não souber identificar os ataques baseados em vulnerabilidades humanas. 

##### **<mark>Vulnerabilidades em sistemas de software</mark>** 

Algumas ações devem ser previstas e executadas para garantir a segurança de sistemas computacionais relacionados aos softwares em uso. 

Uma ação essencial refere-se a manutenção e atualização de computadores e sistemas operacionais. Deve-se manter sistemas operacionais atualizados, realizar os upgrades de sistemas operacionais e instalar as atualizações de segurança disponibilizadas pelo desenvolvedor do sistema operacional e de softwares aplicativos. Muitos ataques exploram vulnerabilidades que, em muitos casos, já têm correções disponíveis. 



A proteção de dados também exerce uma função fundamental. Uma das formas de reduzir riscos é ter uma política de armazenamento e segurança de dados que inclua o uso de criptografia, a manutenção de cópias de segurança, dentre outros. Tais políticas vão eliminar ou reduzir os riscos associados a segurança da informação, impedindo ou dificultando o acesso a dados críticos que, segundo a Lei Geral de Proteção de Dados, devem ser protegidos. Em caso de vazamento de informações, a empresa que armazena esses dados poderá ser responsabilizada judicialmente. 

Algumas estratégias para prevenir a perda de dados também podem ser importantes. Além da realização de cópias de segurança e do uso de criptografia, 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>36</mark>** 



existe, por exemplo, a opção de redundância de dados, em que as informações são armazenadas em diferentes equipamentos dispersos geograficamente, permitindo a rápida localização e recuperação de dados, mesmo em casos de panes físicas de equipamentos, incêndios ou ataques criminosos. A opção de armazenamento virtual também é viável, sendo também conhecida como computação em nuvem. 

##### **<mark>Vulnerabilidade de hardware</mark>** 

As redes de computadores e os sistemas computacionais são formados basicamente por equipamentos computacionais, como computadores, _tablets_ , celulares etc., e equipamentos de redes, incluindo _switches_ , roteadores Wi-Fi, cabos etc. 

A segurança destes equipamentos também deve ser alvo de ações preventivas, tais como o uso e a atualização de _firewalls_ (softwares ou hardwares que controlam a entrada e saída de dados de um equipamento ou rede), IDS (sistemas de detecção de intrusão) e antivírus. 

Outras ações importantes que podem ser necessárias são a atualização de _firmware_ (software interno de um equipamento que controla o seu funcionamento), como no caso de roteadores e _switches_ de acesso à internet. 



Conheça mais sobre o assunto em **Sistemas de segurança da informação** (Agra; Barboza, 2019, p. 55-64). 

### **Autenticação e gerenciamento de senhas** 

A autenticação de usuários é o processo de reconhecimento de um usuário para acesso a recursos computacionais. Esse processo pode ser realizado no formato de 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>37</mark>** 



um único fator (1FA), baseado em nome de identificação de usuário e senha, que é pouco seguro nos dias atuais, ou por processos de autenticação multifator (MFA), nos quais existem uma série de recursos adicionais ao sistema de fator único para garantir a autenticação do usuário. 

Dentre os métodos para autenticação de usuários, podemos destacar: 

###### **Nome de usuário e senha** 

**<mark>1</mark>** mecanismos tradicionais para identificação de um usuário, compostos por um ID (identificação do usuário) e um _password_ (senha). 

###### **Sistemas de biometria** 

recursos que reconhecem características físicas de um usuário, utilizando, **<mark>2</mark>** como exemplo, impressões digitais, reconhecimento de íris ou voz, biometria facial, dentre outros. 

###### **Sistema de autenticação em duas etapas** 

**<mark>3</mark>** 

utiliza o recurso de autenticação utilizando dois equipamentos distintos, como computador e celular, minimizando os riscos de acesso indevido por ampliar o grau de complexidade para um ataque. 

###### **Tokens de criptografia** 

**<mark>4</mark>** 

dispositivos de hardware conectados a computadores que possuem uma chave de criptografia personalizada, como, por exemplo, uma chave privada de certificação digital. Por meio desses dispositivos, os dados enviados ou recebidos em uma comunicação são criptografados e mantidos seguros. 

###### **Captcha e similares** 

recursos utilizados em logins de serviços pela Internet que obrigam o **<mark>5</mark>** usuário a digitar dados aleatórios gerados por um software. Essa técnica impede ataques do tipo DOS e DDOS, evitando que múltiplos acessos de login sejam executados por um software automatizado. 

Quando você for desenvolver um software, é importante prever no seu projeto os métodos de autenticação. A segurança de um software ou dispositivo estará diretamente ligada à quantidade e eficácia dos métodos de autenticação de usuário. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>38</mark>** 





Aprofunde seus conhecimentos em **Segurança de dados** (Terada, 2008, p. 182-193). 

### **<mark>Técnicas de defesa da informação</mark>** 

As estratégias de defesa de informações devem ser baseadas em um conjunto de ações que visam proteger dados e mitigar riscos de ataques. Dentre as estratégias utilizadas para proteger dados, podemos destacar: 

**<mark>01</mark>** 

Uso de criptografia, manutenção de backups e redundância de dados e servidores, protegendo o acesso a dados e reduzindo riscos de vazamento de dados. Essas estratégias visam preservar a integridade dos dados e também a sua segurança. 

**<mark>02</mark>** 

Treinamento de usuários em métodos de segurança da informação e detecção de tentativas de fraudes e ataques. Estatísticas mostram que grande parte dos golpes são ocasionados por falha humana. Realizar o devido treinamento fazendo com que o usuário saiba reconhecer os riscos e as estratégias de ataques, reduzirá drasticamente o risco de segurança da informação, este treinamento de ver constante. 

**<mark>03</mark>** 

Investimento em tecnologia de ponta e atualização de sistemas. Sistemas mais recentes e atualizados incorporam novas tecnologias de segurança da informação e corrigem possíveis vulnerabilidades de sistemas computacionais. 

**<mark>04</mark>** 

Manutenção de estratégias de mitigação de riscos e vulnerabilidades, tais como manter equipe atualizada em segurança da informação, execução programada de pentest’s (testes preventivos de invasão para identificação de vulnerabilidades). 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>39</mark>** 



A segurança da informação e os riscos associados a ela estão sempre em constante mudança e exigem atualização permanente de pessoal, equipamentos e políticas de segurança. Conhecer os riscos e manter estratégias de prevenção são uma importante estratégia de prevenção. 



Leia mais sobre esse tema em **Fundamentos de segurança da informação** (Barreto, 2018, p. 123-136). 

### **<mark>Ataques na Web</mark>** 

A internet é um recurso que se popularizou e, nos dias atuais, está presente em quase todas as atividades econômicas, empresariais ou domésticas. Essa facilidade de acesso a informações também é acompanhada de riscos que têm se tornado cada vez mais complexos e de difícil detecção por usuários comuns. Falhas constantes de vulnerabilidades de hardware e software, o uso de engenharia social e a possibilidade de acesso não identificado estimulam a aplicação de golpes, muitas vezes gerando grandes prejuízos. 

Vários casos de ataques que provocaram danos significativos são conhecidos na literatura. Alguns dos mais conhecidos são: 

**No Brasil** - no ano de 2022, segundo o site Box Tecnologia, os três maiores casos de ataques cibernéticos foram: 



###### **<mark>Record TV</mark>** 

Sofreu um ataque de ransomware quando ocorreu a invasão de servidores de dados e a criptografia dos dados nele armazenados, sendo solicitado um resgate para liberar a chave de criptografia. 



###### **<mark>Banco de Brasília (BRB)</mark>** 

<mark>Sofreu um ataque de ransomware.</mark> 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>40</mark>** 





###### **<mark>Golden Cross</mark>** 

Sofreu um ataque com a implementação de um _backdoor_ ( _malware_ ), que permite o acesso e controle dos servidores por um hacker. 

No ano de 2021, segundo a Forbes Brasil, alguns dos principais ataques envolveram as empresas Lojas Renner, CVC, Porto Seguro, Atento, Serasa Experian e plataformas como Facebook e LinkedIn. 

**Em nível mundial** - segundo o canal Canaltech, os principais ataques da história envolveram empresas como Yahoo (2013), Sony (2011 e 2014), Ebay (2014), Partido Democrata dos EUA (2016) e Equifax (2017). 

Além dessas, diversas outras empresas conhecidas já foram alvo de ataques, como Google, Facebook, Binance, Ferrari, Lojas Americanas, Mercado Livre, Submarino, Renner, dentre outras. 

### **Testes de penetração (** **_pentests_ ) em sistemas computacionais** 

_Pentests_ são testes controlados para detectar análise de vulnerabilidades em sistemas computacionais. São fundamentais para que empresas possam detectar e corrigir vulnerabilidades em seus sistemas computacionais antes que um ataque possa explorá-los e gerar prejuízos. A realização dos _pentests_ deve ser conduzida por especialistas em segurança da informação e devem simular ataques reais. 

##### **<mark>Ambiente de testes – Kali Linux</mark>** 

Kali Linux é uma distribuição Linux baseada em Debian, que concentra uma grande quantidade de ferramentas de software usadas em testes de penetração e hacking ético, sendo usado para testes de segurança e auditoria de sistemas. Dentre as principais categorias de software disponíveis, encontram-se ferramentas para auditoria de sistemas, análise de vulnerabilidades, coleta de informações e as mais 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>41</mark>** 



variadas ferramentas de ataque a computadores, celulares e redes de computadores e extração de dados. 

##### **<mark>Consultar vulnerabilidades conhecidas</mark>** 

Em segurança da informação, existe uma espécie de código de ética para pesquisadores e usuários que se preocupam em tornar a internet um ambiente mais seguro. Ao encontrar uma vulnerabilidade, a empresa desenvolvedora ou usuária do recurso deve ser comunicada, para que providencie as correções e, após o tempo de correção, essas vulnerabilidades são divulgadas. Sites na internet como o **exploit-db.com** e o **<mark>https://nvd.nist.gov/</mark>** são grandes bases de dados sobre vulnerabilidades que podem ser consultadas por profissionais de segurança da informação para avaliarem vulnerabilidades, riscos e ações de contenção dos riscos em segurança da informação. 



Leia mais em **Sistemas de segurança da informação** (Agra; Barboza, 2019, p. 45-54). 

## **6. Modelos de segurança em ambientes corporativos** 

Estamos falando sobre modelos de segurança em ambientes computacionais, então, é importante que você conheça conceitos técnicos, testes de penetração, atualizações sobre o antivírus, tipos de invasão e protocolo de internet. Vamos lá? 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>42</mark>** 



### **<mark>Conceituando termos técnicos</mark>** 

A respeito de ataques, você viu exemplos, procedimentos e seus processos. Contudo, para obter eficiência na proteção das informações, é necessário que se tenha um analisador à altura de possíveis processos protetivos. 

Softwares com essas funcionalidades são chamados de sistemas de detecção de intrusão (SDI) ou intrusion detection system (IDS), e uma de suas principais funcionalidades é monitorar a rede ou os computadores individuais. 

O termo “intruso” é empregado a invasores ou hackers de um sistema e, segundo Machado, podem ser classificados em três tipos: 

**<mark>01</mark> Mascarado (invasor de fora da rede ou sistema)** 

É quando o sistema é invadido por uma pessoa não autorizada que tem a intenção de obter privilégios de um usuário legítimo. 

**<mark>02</mark>** 

**Infrator (invasor de dentro da rede)** 

O caso não tem autorização para alguns recursos e mesmo assim os utiliza, ou quando está autorizado a utilizar estes recursos o utiliza de forma ilícita. 

##### **<mark>03</mark>** 

###### **Usuário clandestino (invasor de dentro ou de fora da rede)** 

Invasor que toma posse de privilégios de administrador de sistema para escapar das auditorias e dos controles de acesso ou até mesmo para alterar registros de auditorias contra ele (Machado, Felipe Nery R,2014). 

Os SDI são implantados pois podem detectar (identificar) ataques advindos de uma rede externa, ou até mesmo de uma rede interna. De todo modo, há uma prioridade em proteger dispositivos como os servidores, pois eles desempenham grandes funções nas empresas, em se tratando de armazenar serviços como prover e-mails, 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>43</mark>** 



ou aplicações web. Este último modelo é baseado em host ou Host Intrusion Detection System(HIDS). 

A figura a seguir exibe a arquitetura de sistemas de detecção com utilização do HIDS e o NIDS: 



<mark>Fonte: Machado (2014, p. 111).</mark> 

Existem dois tipos de IDS (Machado, 2014): 

- **Network Intrusion Detection System(NIDS)** : sistemas de detecção de intrusão, baseado na rede em questão. 

- **Host Intrusion Detection System(HIDS)** : sistemas de detecção de intrusão, baseado nos hosts em questão. O host é definido como todo dispositivo que se conecta a uma rede. 

### **<mark>Antivírus</mark>** 

É um programa que, se instalado no computador, atua na detecção, evitando e atuando na neutralização ou remoção de arquivos mal-intencionados, como: vírus, _backdoors_ , _rootkits_ , _trojans_ , _worms_ , _adwares_ e _spywares_ , entre outros. Ele também tem um banco de dados, com informações para a identificação de códigos, ou diferentes 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>44</mark>** 



<mark>arquivos que possam ser considerados maliciosos para o sistema.</mark> 

Essas informações são chamadas de assinaturas de vírus. Existe também a possibilidade de, ao identificar algum arquivo suspeito, um alerta ser exibido na tela, caso alguma alteração nos arquivos, ou no próprio sistema operacional chegue a ser tentado. Essa identificação específica recebe o nome de análise heurística (Machado, 2014). 



A chamada quarentena (ou mover para quarentena) é uma opção que a maioria dos antivírus oferece em determinados casos ou conforme o comportamento suspeito de algum arquivo aos seus usuários. Isso acontece porque, durante uma verificação ou varredura do programa de antivírus, alguns programas ou aplicativos encontrados têm uma conduta suspeita, mas não são identificados como um vírus pelo antivírus ao serem comparados com os dados de vírus em seu banco de dados. 

Antivírus que efetuam a análise heurística: Avira, AVG, Norton e outros. 

### **<mark>Teste de penetração</mark>** 

O teste de penetração é uma simulação com foco em encontrar vulnerabilidades em um sistema computacional (IBM, 2024). O enfoque desse processo é possibilitar, com a detecção de possíveis vulnerabilidades, o estudo aprofundado dos malwares envolvidos, explorando os seus pontos fracos, já reconhecendo uma futura ação de um hacker. Os especialistas recomendam sempre o teste de penetração, pois isso auxilia a prevenir um crescente ataque de ransomware, por exemplo. Os tipos de testes: 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>45</mark>** 



Procuram vulnerabilidades em aplicativos e sistemas relacionados, incluindo aplicativos da web e sites, aplicativos móveis e de IoT, aplicativos na nuvem e interfaces de programação de aplicativos (APIs). O Open Web Application Security Project (OWASP) é um site que lista e aborda os **Testes de penetração** ataques em ênfase do momento. O OWASP Top 10 é uma **de aplicativos** lista das vulnerabilidades mais críticas em aplicativos da web. A lista é atualizada periodicamente para refletir o cenário de cibersegurança em constante mudança, mas as vulnerabilidades comuns incluem injeções de código mal-intencionado, configurações incorretas e falhas de autenticação. 

###### **Testes de penetração de rede** 

Atacam toda a rede de computadores da empresa. Existem dois tipos amplos de testes de penetração de rede: testes externos e testes internos. Em testes externos, os testadores de penetração imitam o comportamento de hackers externos, tentando invadir externamente a rede, para encontrar problemas de segurança em ativos voltados para a Internet, como servidores, roteadores, sites e computadores de funcionários. Já no teste interno, os testadores de penetração imitam o comportamento de agentes internos maliciosos ou hackers com credenciais roubadas. O objetivo é descobrir vulnerabilidades que uma pessoa possa explorar de dentro da rede — por exemplo, abusar dos privilégios de acesso para roubar dados confidenciais. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>46</mark>** 



Buscam vulnerabilidades em dispositivos conectados à rede, como notebooks, dispositivos móveis e de IoT e tecnologia operacional (OT). Os testadores de penetração podem procurar falhas de software, como uma exploração do **Testes de penetração** sistema operacional, que permite que hackers obtenham **de hardware** acesso remoto a um _endpoint_ . Eles podem procurar vulnerabilidades físicas, como um data center inadequadamente protegido no qual agentes maliciosos possam entrar 

Procuram pontos fracos na higiene de cibersegurança dos funcionários. Em outras palavras, esses testes de segurança avaliam a vulnerabilidade de uma empresa a ataques de engenharia social. Os testadores de penetração de pessoal **Testes de penetração** usam _phishing_ , _vishing_ ( _phishing_ por voz) e _smishing_ ( _phishing_ **de pessoal** por SMS) para enganar os funcionários e fazê-los divulgar informações confidenciais. Os testes de penetração de pessoal também podem avaliar a segurança física dos escritórios. 

### **<mark>Tipos de invasão</mark>** 

<mark>Os testes de invasão podem ser dos seguintes tipos (IBM, 2024):</mark> 

# **<mark>01</mark>** 

**<mark>02</mark>** 

###### **<mark>Injeções de SQL</mark>** 

Os testadores de penetração tentam obter uma página da Web ou aplicativo para divulgar dados confidenciais inserindo códigos maliciosos nos campos de entrada. 

###### **<mark>Scripting entre sites</mark>** 

Os testadores de penetração tentam plantar código malicioso no site da empresa. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>47</mark>** 



# **<mark>03</mark>** 

###### **<mark>Ataques de denial-of-service</mark>** 

Os testadores de penetração tentam colocar servidores, aplicativos e outros recursos de rede off-line, inundando-os com tráfego. 

# **<mark>04</mark>** 

###### **<mark>Engenharia social</mark>** 

Os testadores de penetração usam _phishing_ , _baiting_ , _pretexting_ ou outras táticas para enganar os funcionários para comprometer a segurança da rede. 

# **<mark>05</mark>** 

###### **<mark>Ataques de força bruta</mark>** 

Os testadores de penetração tentam invadir um sistema executando scripts que geram e testam possíveis senhas até que uma funcione. 

# **<mark>06</mark>** 

###### **<mark>Ataques de intermediário</mark>** 

Os testadores de penetração interceptam o tráfego entre dois dispositivos ou usuários para roubar informações confidenciais ou plantar malware. 

A seguir, apresentamos alguns softwares que atuam nos testes de penetração (IBM, 2024): 



**Softwares para detecção de tráfego de pacotes em rede:** Metasploit, Wireshark, Nmap…. 



**Softwares para quebra de credenciais(Senhas, usuário e outros):** Medusa, Hydra, Hashcat e John the Ripper. 



**Softwares verificadores de vulnerabilidades:** Nessus, Core Impact, Netsparker, Burp Suite e o Zed Attack Proxy (ZAP) do OWASP. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>48</mark>** 



### **Abordagem ao Protocolo de Internet (IP)** 

Protocolos de Internet (IP) fazem parte de um grupo de regras, na área da telecomunicação, para que os dispositivos possam se comunicar entre si. O IP é associado à camada de rede, como visto na primeira fase, na qual são abordadas as camadas do modelo OSI e do TCP/IP. Esse protocolo em específico serve como um registro para os dispositivos que se conectam a uma rede de internet em questão. Contudo, temos as versões dos IPs comumente usados, em grande parte, atualmente: IPv4 (32 bits) e IPv6 (128 bits). 

A configuração de um IPv4: 

###### **192.168.0.1** 

São quatro octetos, separados por “.”, cada um limitado a 8 bits. Levando em consideração a interpretação da máquina em binário, sendo 0 ou 1, com duas possibilidades, temos a configuração de operação para encontrar o limite de endereços para cada octeto: 2⁸ = 256, pois o número zero pode ser utilizado. Iniciando-se a contagem do zero, temos 256 possibilidades, finalizando-as no valor de 255. 

O surgimento das máscaras de sub-rede foi para gerenciar a quantidade de bits disponíveis para hosts e para redes. Então, quando se vê a máscara de sub-rede na estrutura 255.255.255.0, significa que temos a possibilidade de 256 endereços na rede em específico. O valor 255 em uma máscara de sub-rede vai dizer quais octetos estão reservados para a rede, o que no caso acima são os três primeiros octetos, deixando livre para endereçamentos de dispositivos somente o último octeto, que fica da seguinte forma: 

###### **Rede: 192.168.0.1** 

###### **Máscara de sub-rede: 255.255.255.0** 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>49</mark>** 



Essa configuração permite apenas 256 endereços, de forma geral. Porém um endereço pertence à rede, para poder iniciá-la, e o outro endereço é para a comunicação “Broadcast”, que interliga a rede específica à rede global (internet). Desta forma, temos, para os dispositivos, apenas 254 endereços disponíveis. 

**O que influencia na quantidade de bits para redes e hosts, é a configuração da máscara de sub-rede, e não da rede. O nome “sub-rede” é devido a possibilidade de ramificação de uma rede principal em várias redes reduzidas. Porém não abordaremos esse tema neste módulo de Segurança da Informação.** 

Chegou a hora de colocar a mão na massa e para verificar o que foi aprendido nesta UC, para isso, vá até a sala do curso e pratique! 

### **<mark>Curiosidades</mark>** 

Bem, **_blockchain_** é uma tecnologia de registro distribuído que visa à descentralização como medida de segurança. É composta por blocos de informações encadeados e criptografados, o que garante transparência, segurança e integridade dos dados. 

Suas principais características são: 

- Descentralização: não depende de uma autoridade central. 

- Transparência: todas as transações são visíveis a todos os participantes. 

- Segurança: utiliza criptografia avançada para garantir a integridade dos dados. 

Conheça agora suas aplicações: 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>49</mark>** 



- Criptomoedas: exemplo mais conhecido é o Bitcoin. 

- Contratos inteligentes: automatização de contratos sem intermediários. 

- Supply chain: rastreamento transparente de produtos. 

- Injection (injeção): exemplos incluem SQL, NoSQL, LDAP injection. 

- Broken Authentication (autenticação quebrada): falhas em mecanismos de autenticação. 

- Sensitive data exposure (exposição de dados sensíveis): dados sensíveis expostos devido a configurações inadequadas. 

- XML external entities (XXE): uso malicioso de entidades XML. 

- Broken access control (controle de acesso quebrado): acesso indevido a funcionalidades ou dados. 

- Security misconfiguration (configuração de segurança incorreta): configurações de segurança inadequadas. 

- Cross-site scripting (XSS): injeção de scripts maliciosos em páginas web. 

- Insecure deserialization (desserialização insegura): manipulação maliciosa de objetos serializados. 

- Using components with known vulnerabilities (uso de componentes com vulnerabilidades conhecidas): falhas em componentes de software. 

- Insufficient logging & monitoring (logging e monitoramento insuficientes): falta de monitoramento e logs adequados. 

E o que é **Dark Web** ? É parte da World Wide Web que não é indexada por 

mecanismos de busca padrão e exige softwares específicos para ser acessada, como o Tor. 

Suas características são: 

- Anonimato: usuários e operações são frequentemente anônimos. 

- Atividades ilícitas: usada para venda de produtos ilegais, informações sigilosas etc. 

- Níveis de acesso: dividida em darknet, deep web e dark web (mais profundo). 

Esperamos que tenha gostado dessas informações e que elas possam ser úteis no seu dia a dia. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>50</mark>** 



## **<mark>Finalizando</mark>** 

Se você chegou até aqui, a Unidade Curricular de Segurança da Informação foi concluída. Nesta UC, você pôde conhecer conceitos fundamentais de segurança da informação, como a tríade SI, LGPD, classificações de ataques e termos técnicos da atualidade. Além de explorar técnicas e práticas para proteger informações contra ameaças e vulnerabilidades, incluindo criptografia, controle de acesso e políticas de segurança, também compreendeu os principais tipos de ataques cibernéticos e como implementar medidas para mitigá-los. 

Com os conhecimentos aqui adquiridos, você está apto a estruturar um raciocínio para pesquisar por informações complementares, assim como se aplicar em funções iniciantes na carreira de Segurança da Informação. O estudo no campo da tecnologia jamais se findará. Cabe a você manter sua evolução! 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>51</mark>** 



## **<mark>Referências</mark>** 

AGRA, A. D.; BARBOZA, F. F. M. **Segurança de sistemas da informação** . Porto Alegre: Grupo A, 2019. Disponível em: https://app.minhabiblioteca.com.br/#/books/9788595027084/. Acesso em: 14 jun. 2023. 

BARRETO, J. S. _<mark>et al</mark>_ <mark>.</mark> **<mark>Fundamentos de Segurança da Informação</mark>** <mark>.</mark> São Paulo: Grupo A, 2018. 

BIO, Sérgio Rodrigues. **Sistemas de informação** : um enfoque gerencial. São Paulo: Atlas, 1996. 

BRASIL. **Lei n.º 13.709, de 14 de agosto de 2018** . Lei Geral de Proteção de Dados (Redação dada pela Lei n.º 13.853 de 2019). Brasília, DF: Presidência da República, 2018. Disponível em: <u><mark>https://www.planalto.gov.br/ccivil_03/_ato2015-2018/2018/lei/l13709.htm.</mark></u> Acesso em: 9 out. 2024. 

BRASIL. **<mark>Lei n.º 14.063, de 23 de setembro de 2020</mark>** <mark>.</mark> Dispõe sobre o uso de assinaturas eletrônicas em interações com entes públicos, em atos de pessoas jurídicas e em questões de saúde e sobre as licenças de softwares desenvolvidos por entes públicos; e altera a Lei n.º 9.096, de 19 de setembro de 1995, a Lei n.º 5.991, de 17 de dezembro de 1973, e a Medida Provisória n.º 2.200-2, de 24 de agosto de 2001. Brasília, DF: Presidência da República, 2020. Disponível em: <u><mark>https://www.planalto.gov.br/ccivil_03/_ato2019-2022/2020/lei/l14063.htm.</mark></u> Acesso em: 2 ago. 2024. 

CAUTELA, A. L.; POLLONI, E. G. F. **Sistemas de informação na administração de empresas** . 4. ed. São Paulo: Atlas, 2001 

CERTIFICAÇÕES em Segurança da Informação. **<mark>Seginfo</mark>** <mark>.</mark> [2024]. Disponível em: <u><mark>https://seginfo.com.br/certificacoes-em-seguranca-da-informacao/.</mark></u> Acesso em: 9 jul. 2024. 

CHECK POINT research reports a 38% increase in 2022 global cyberattacks. **Check Point** . 5 jan. 2023. Disponível em: 

<u><mark>https://blog.checkpoint.com/2023/01/05/38-increase-in-2022-global-cyberattacks/.</mark></u> Acesso em: 9 out. 2024. 

CLIVE Robert Humby. In: WIKIPÉDIA: a enciclopédia livre. Disponível em: <u><mark>https://en.wikipedia.org/wiki/Clive_Humby.</mark></u> Acesso em: 9 out. 2024. 

COELHO, C. F.; RASMA, E. T.; MORALES, G. Engenharia Social: uma ameaça à sociedade da informação. **<mark>Exatas & Engenharias</mark>** <mark>,</mark> v. 3, n. 05, 2013. 

CRUZ, T. **Sistemas de informações gerenciais** : tecnologia da informação e a empresa do século XXI. 2. ed. São Paulo: Atlas, 2000. 

GARCIA, L. R. **Lei Geral de Proteção de Dados (LGPD):** guia de implantação. São Paulo: Blucher, 2020. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9786555060164/.</mark></u> Acesso em: 14 jun. 2023. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>52</mark>** 



HINTZBERGEN, J.; HINTZBERGEN, K.; SMULDERS, A.; BAARS, H. **Fundamentos de Segurança da Informação** : com Base na ISO 27001 e na ISO 27002. Rio de Janeiro: Brasport, 2018. 

IAPP. **International Association of Privacy Professional** . [2024]. <u><mark>https://iapp.org/resources/global-privacy-directory.</mark></u> Acesso em: 9 out. 2024. 

IBM. **O que é o teste de penetração?** [2024].Disponível em: <u><mark>https://www.ibm.com/br-pt/topics/penetration-testing.</mark></u> Acesso em: 9 jul. 2024 

IMONIANA, J. O. **Auditoria de Sistemas de Informação** . 3. ed. São Paulo: Atlas, 2016. 

ISO. **ISO/IEC 27002:2022** . Information security, cybersecurity and privacy protection — Information security controls. 2022. Disponível em: <u><mark>https://www.iso.org/obp/ui/en/#iso:std:iso-iec:27002:ed-3:v2:en.</mark></u> Acesso em: 9 out. 2024. 

KIM, D.; SOLOMON, M. G **. Fundamentos de segurança de sistemas de informação** . São Paulo: Grupo GEN, 2014. Disponível em: 

<u>https://app.minhabiblioteca.com.br/#/books/9788521635284/. Acesso em: 14 jun. 2023.</u> 

MACHADO, F. N. R. **<mark>Segurança da informação</mark>** - princípios e controle de ameaças. São José dos Campos, SP: SRV, 2014. 

MICROSOFT. **<mark>O que é um ataque cibernético?</mark>** [2024]. Disponível em: <u><mark>https://www.microsoft.com/pt-br/security/business/security-101/what-is-a-cyberattack.</mark></u> Acesso em: 13 nov. 2024. 

MORETTI, R. H. **<mark>Soluções de segurança da informação</mark>** <mark>.</mark> São Paulo: Senac São Paulo. 

NUMBER of internet and social media users worldwide as of July 2024. **<mark>Statista</mark>** <mark>.</mark> 2024. Disponível em: <u><mark>https://www.statista.com/statistics/617136/digital-population-worldwide/.</mark></u> Acesso em 9 de Julho de 2024. 

OWASP. **Explore the world of cyber security** . 2024. Disponível em: <u><mark>https://owasp.org/.</mark></u> Acesso em: 4 jun. 2024. 

SANTANA, E. F. Z. **Caixa de ferramentas da Arquitetura de Software** : como tornar suas aplicações mais escaláveis, confiáveis e seguras. São Paulo: Casa do Código., 2024. 

STATISTA. **Site institucional** . [2024]. Disponível em: <u><mark>https://www.statista.com. Acesso em: 13 nov. 2024.</mark></u> 

TERADA, R. **Segurança de dados** . São Paulo: Blucher, 2008. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9788521215400/.</mark></u> Acesso em: 14 jun. 2023. 

THE WORLD'S most popular network protocol analyzer. **<mark>Wireshark</mark>** <mark>.</mark> [2024]. Disponível em: <u><mark>https://www.wireshark.org/</mark></u> . Acesso em: 5 jun. 2024. 

**<mark>SEGURANÇA DA INFORMAÇÃO -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>53</mark>** 





