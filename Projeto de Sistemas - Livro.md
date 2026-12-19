

**<mark>PROJETO DE SISTEMAS</mark> CURSO TÉCNICO EM INFORMÁTICA PARA INTERNET** 





## **<mark>Créditos</mark>** 

**Equipe IFSC - Santa Catarina Professores** 

Clélio Marcos Ferreira Juliano Lucas Gonçalves Raquel Nitsche dos Santos 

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

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Ficha catalográf</mark> i** **<mark>ca</mark>** 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Apresentação</mark>** 

Nesta Unidade Curricular de Projeto de Sistemas, mergulharemos em uma jornada para que você possa se capacitar no desenvolvimento de sistemas de forma eficiente e organizada. Em um mundo onde a tecnologia desempenha um papel crucial em todas as esferas da vida, é essencial que os profissionais de informática dominem metodologias e ferramentas adequadas para o desenvolvimento de sistemas robustos e eficazes. 

O objetivo é que você consiga utilizar metodologias de desenvolvimento, como o Modelo em Cascata, Modelo Incremental e Scrum, permitindo que escolha a mais adequada para cada projeto e acompanhe seu progresso de forma eficaz. Além disso, exploraremos técnicas de prototipagem rápida e suas vantagens no desenvolvimento de software, além de ferramentas de prototipação para visualização e validação de conceitos. 

Discutiremos a importância do Diagrama de Classes na modelagem de sistemas orientados a objetos, bem como o Diagrama de Objetos para uma visão detalhada das instâncias de classes em tempo de execução. Por fim, abordaremos o Diagrama de Sequência para representar interações entre objetos ao longo do tempo, permitindo descrever o comportamento dinâmico de sistemas complexos de forma clara e precisa. 

Ao final desta Unidade Curricular, você estará equipado com habilidades práticas e conhecimentos teóricos para planejar, projetar e gerenciar sistemas de informação de forma eficaz, utilizando metodologias de desenvolvimento e ferramentas de prototipação para garantir o sucesso de seus projetos. 

### **<mark>Objetivos</mark>** 

- Permitir ao estudante a utilização de metodologias de desenvolvimento de sistemas para acompanhamento e gerenciamento de seu projeto. 

- Permitir ao estudante a utilização de ferramentas de prototipação. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>Sumário</mark>** 



|1. Metodologias de desenvolvimento de sistemas|**6**|
|---|---|
|2. Métodos ágeis|**12**|
|3. Prototipação|**22**|
|4. Diagrama de classes|**46**|
|5. Diagrama de objetos|**58**|
|6. Diagrama de sequência|**63**|
|Finalizando|**75**|
|Referências|**77**|



**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **1. Metodologias de desenvolvimento de sistemas** 

As metodologias de desenvolvimento de sistemas referem-se a abordagens estruturadas utilizadas para planejar, projetar, implementar, testar e manter sistemas de software. Essas metodologias são fundamentais na busca do desenvolvimento de um produto que atenda às necessidades do cliente. Neste contexto, um conceito central é o processo de software, definido como uma sequência de passos previsíveis que orientam a criação de um produto de qualidade dentro do prazo estabelecido (Pressman _et al_ ., 2021). 

O processo de software proporciona estabilidade, controle e organização para o projeto (Pressman _et al_ ., 2021). 

Um processo bem estruturado ajuda a coordenar as atividades a serem desenvolvidas, assegura que todos os membros da equipe sigam as mesmas diretrizes e ajuda a reduzir a probabilidade de problemas contribuindo para a qualidade do produto final. 



Em diversos aspectos, o desenvolvimento de um software pode ser comparado à construção de uma casa, destacando-se quatro etapas principais. Primeiramente, o proprietário compartilha sua visão da casa com o arquiteto. Em seguida, essa ideia é transformada em croquis, e os desenhos esquemáticos são refinados em várias 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>6</mark>** 



iterações, até que o proprietário esteja satisfeito e concorde que as figuras descrevem o que ele deseja. Posteriormente, são desenvolvidas plantas detalhadas, fornecendo informações específicas sobre a estrutura, como o posicionamento dos quartos, a definição dos pontos hidráulicos e das tomadas elétricas. Por fim, a construção é executada conforme essas plantas, geralmente sujeita a ajustes e decisões adicionais do cliente durante o processo (Dennis; Wixom; Roth, 2017). 

No contexto do software, essas etapas estão relacionadas ao ciclo de vida do desenvolvimento de sistemas, que envolve o Planejamento, a Análise, o Projeto (Design) e a Implementação (figura a seguir). 

<mark>Ciclo de vida do desenvolvimento de sistemas</mark> 

<mark>Fonte: Dennis, Wixom e Roth (2017).</mark> 

Na perspectiva de Sommerville (2011), o ciclo de vida do software é delineado pelas fases do modelo Cascata. Além disso, o autor destaca a existência de três modelos principais de processo de software: 

###### **<mark>Modelo Cascata</mark>** 

As fases, como Especificação, Projeto e Implementação, são executadas de forma sequencial. Tomando como exemplo o desenvolvimento de um Sistema de Gestão Escolar, imagine que uma escola precisa de um sistema para gerenciar as informações dos alunos, professores, turmas etc. Usando o Modelo Cascata, a equipe de desenvolvimento primeiro entrevistaria os gestores da escola e outros stakeholders para entender todas as necessidades (fase de Especificação). Depois que todos os requisitos fossem definidos e documentados, passariam para a fase de Projeto, onde seriam criados os diagramas e a estrutura do sistema. Em seguida, viriam as fases de Implementação, em que o sistema seria codificado conforme o projeto, e Testes, quando o sistema seria testado em busca de erros. Por fim, após a conclusão de todas as fases anteriores, o sistema seria entregue à escola para uso. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>7</mark>** 



Pontos principais: o processo é linear e sequencial, o que significa que cada fase deve ser concluída completamente antes que a próxima possa começar. Uma vez que uma fase é finalizada, não há retorno a ela. 

|**Desenvolvimento**<br>**Incremental**|As fases Especificação, Projeto, Implementação e Testes são<br>intercaladas. Como exemplo deste modelo, imagine que<br>uma startup quer criar um aplicativo para entrega de<br>comida. Em vez de tentar construir o aplicativo completo de<br>uma vez, a equipe decide lançar uma versão inicial com<br>funcionalidades básicas, como cadastro de usuários e<br>visualização de restaurantes próximos. Essa versão é<br>implementada, testada e lançada para o público (um<br>Incremento). Com base no feedback dos usuários, a equipe<br>volta a trabalhar em novos incrementos, adicionando<br>recursos como pagamento online, rastreamento de pedidos,<br>e avaliações de restaurantes, iterando continuamente e<br>melhorando o sistema a partir do feedback dos usuários.<br>Pontos principais: o desenvolvimento é feito em partes, com<br>versões funcionais entregues periodicamente. O sistema<br>evolui com base no feedback, permitindo melhoria contínua<br>do sistema.|
|---|---|
|**Engenharia de software**<br>**orientada a reúso**|O sistema é montado utilizando componentes já existentes.<br>Como exemplo,  suponha que uma empresa precise de um<br>sistema de e-commerce. Em vez de desenvolver tudo do<br>zero, a equipe decide utilizar uma plataforma de<br>e-commerce existente, integrando e customizando<br>componentes já disponíveis, como módulos de pagamento,<br>carrinho de compras, e gerenciador de estoque. O foco aqui<br>está em reunir e customizar componentes reutilizáveis,<br>economizando tempo e esforço, já que boa parte das<br>funcionalidades já está pronta e testada.<br>Pontos principais: o sistema é montado a partir de<br>componentes existentes, o que acelera o desenvolvimento e<br>reduz custos. O esforço está na integração e customização<br>dos componentes.|



Esses exemplos mostram como cada modelo pode ser aplicado em diferentes tipos de projetos, destacando seus os pontos principais. 

Na realidade, a maioria dos grandes sistemas são desenvolvidos usando um processo que incorpora elementos de todos esses modelos (Sommerville, 2011). 

As próximas seções discutem o Modelo Cascata e o RUP (Rational Unified Process), sendo que o RUP incorpora elementos destes três modelos genéricos. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>8</mark>** 



### **<mark>Modelo Cascata</mark>** 

O Modelo Cascata é o mais antigo de processo de software, publicado pela primeira vez em 1970. Nesse modelo, cada fase do desenvolvimento deve ser concluída de forma sequencial, uma fase deve terminar antes que a próxima comece (Sommerville, 2011). As fases do Modelo Cascata são as seguintes: 

###### <mark>Fases do Modelo Cascata</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Acompanhe cada uma delas:</mark> 

**1** 

**Especificação** : nessa fase, identifica-se o que o sistema precisa fazer, suas restrições e objetivos, normalmente são realizadas entrevistas com o cliente e usuários finais. As informações são detalhadas e servem como uma especificação do sistema. 

**2** 

**Projeto** : decide-se como os requisitos serão distribuídos entre o hardware e o software, definindo uma arquitetura geral do software. As principais partes do sistema são identificadas, descritas e relacionadas. 

**3** 

**Implementação** : a especificação e o projeto são convertidos em código executável. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>9</mark>** 



**4** 

**Integração e Testes** : todas as unidades de programa são integradas e o sistema completo é testado verificando se o sistema atende aos requisitos e, após os testes, o sistema é entregue ao cliente. 

**5** 

**Operação e Manutenção** : o sistema é instalado e começa a ser utilizado. Corrigem-se erros que não foram descobertos antes, melhoram-se partes do sistema e adicionam-se novas funcionalidades conforme necessário. Essa fase geralmente é a mais longa no ciclo de vida do sistema, uma vez que o software pode ser utilizado e mantido durante muitos anos. 

##### <mark>Modelo Cascata: f</mark> l <mark>exibilidade e limitações</mark> 

O desenvolvimento de software, ao contrário do que pode parecer à primeira vista, não é uma sequência linear simples (como apresentado na figura anterior). Na prática, as fases frequentemente se sobrepõem e influenciam umas às outras. Problemas nos requisitos podem ser descobertos durante o Projeto, e problemas de Projeto podem ser identificados durante a Implementação. Isso faz com que o processo envolva feedbacks constantes entre as fases, e os documentos e artefatos produzidos em cada fase podem ser revisados para refletir mudanças. 

Na fase final, de Operação e Manutenção, o software é colocado em uso, e erros ou novas necessidades são identificados. Isso pode requerer revisitar fases anteriores do processo para corrigir e melhorar o sistema. 



O maior problema do modelo cascata é a divisão rígida em fases distintas, dificultando a resposta a mudanças nos requisitos do cliente. Ele é mais adequado quando os requisitos são bem compreendidos e não devem mudar significativamente. O modelo cascata ainda é utilizado, especialmente em projetos de grande escala, alta segurança ou quando os requisitos são bem compreendidos. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>10</mark>** 



Para a maioria dos sistemas, esse modelo não é tão vantajoso, mas, em casos específicos, como manutenção de sistemas existentes, ele pode ser apropriado. 

### **<mark>Rational Unif</mark> i** **<mark>ed Process (RUP)</mark>** 

O Rational Unified Process (RUP) é um exemplo de processo moderno de desenvolvimento de software, que se baseia na UML (Unified Modeling Language), ele integra as três abordagens de modelos de processos de software genéricos mencionados anteriormente (Sommerville, 2011). 

O gráfico a seguir ilustra como o RUP organiza o desenvolvimento de software em fases e disciplinas, evidenciando como o trabalho é distribuído ao longo do tempo nas diversas disciplinas. 

###### <mark>Fases do RUP</mark> 



<mark>Fonte: Wiki IFSC do Campus São José (2006).</mark> 

As fases apresentadas no gráfico representam o ciclo de vida do desenvolvimento de software. As fases são: 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>11</mark>** 



**<mark>01 Iniciação 02 Elaboração</mark>** Foca no planejamento inicial e na Trata da arquitetura do sistema, verificação da viabilidade do da identificação dos maiores riscos projeto. e do levantamento dos requisitos. 

**<mark>03 Construção 04 Transição</mark>** Envolve o projeto, implementação Concentra-se na implantação e e testes do sistema. aceitação do sistema pelo usuário final. 

As disciplinas apresentadas no gráfico correspondem às atividades que podem ser executadas nas diferentes fases, como requisitos, análise, implementação, teste e assim por diante. 

A curva no gráfico mostra a carga de trabalho estimada para cada disciplina ao longo do tempo. Isso ajuda a visualizar quanto cada tipo de trabalho é mais intenso. Por exemplo, no RUP, o trabalho de definição de requisitos nunca para completamente, mas tem picos em determinados momentos. No início do projeto, há um foco maior em coletar e definir os requisitos. Mais tarde, a atividade de requisitos diminui, à medida que o projeto avança e se aproxima da finalização. 

## **<mark>2. Métodos Ágeis</mark>** 

Na década de 1980 e início da de 1990, predominava a crença de que a melhor forma de desenvolver softwares era por meio de planejamento meticuloso, qualidade garantida formalmente, e métodos de análise e projeto suportados por ferramentas CASE (Computer-Aided Software Engineering). No entanto, essa abordagem, que lidava com projetos de longa duração e grande complexidade, como o de controle de uma aeronave, que pode demorar mais de dez anos desde a especificação até a implementação, tornava-se excessivamente burocrática quando aplicada a projetos 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>12</mark>** 



corporativos menores (Sommerville, 2011). 

Processos burocráticos resultavam em mais tempo gasto na concepção e documentação do sistema do que em seu desenvolvimento real. Como resposta a essa insatisfação, surgiram os métodos ágeis na década de 1990, que enfatizavam a entrega rápida de software funcional e adaptável às mudanças nos requisitos. A essência dos métodos ágeis é refletida no Manifesto Ágil, escrito por líderes influentes na área: 





###### **Manifesto para Desenvolvimento Ágil de Software** 

“Estamos descobrindo maneiras melhores de desenvolver software, fazendo-o nós mesmos e ajudando outros a fazerem o mesmo. Através deste trabalho, passamos a valorizar: indivíduos e interações mais que processos e ferramentas; software em funcionamento mais que documentação abrangente; colaboração com o cliente mais que negociação de contratos; responder a mudanças mais que seguir um plano. Ou seja, mesmo havendo valor nos itens à direita,valorizamos mais os itens à esquerda.” (Beck _et al_ ., 2001, <u><mark>online.</mark></u> ) 





Os métodos ágeis privilegiam a interação entre indivíduos, software em funcionamento, colaboração com o cliente e a capacidade de resposta a mudanças, em detrimento de processos rígidos, documentação extensiva e negociações contratuais. O manifesto ágil reflete essa filosofia, destacando a valorização desses princípios sobre os tradicionais métodos de desenvolvimento de software. São especialmente indicados para o desenvolvimento de sistemas em que os requisitos sofrem alterações frequentes ao longo do processo de desenvolvimento, característica comum em sistemas corporativos de pequeno e médio porte (Sommerville, 2011). 

Dentre os métodos ágeis mais conhecidos e utilizados, encontram-se o XP (Extreme Programming) e Scrum, que serão abordados nas próximas seções. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>13</mark>** 



### **<mark>Extreme Programming (XP)02 Elaboração</mark>** 

O Extreme Programming (XP) é um dos métodos ágeis mais conhecidos. Ele incorpora diversas práticas e princípios dos métodos ágeis, como o desenvolvimento incremental, o envolvimento do cliente, a valorização de pessoas em vez de processos, a aceitação de mudanças através de releases contínuos e a manutenção da simplicidade do código por meio de refatorações constantes (Sommerville, 2011). 

Uma das práticas mais conhecidas no XP é a programação em pares. Isso significa que dois programadores trabalham juntos no mesmo computador, escrevendo o código juntos. Os pares mudam regularmente para que todos da equipe tenham a chance de trabalhar uns com os outros, compartilhando conhecimentos e experiências (Sommerville, 2011). 



No XP, a especificação do sistema é baseada em histórias de usuário (Sommerville, 2011). Histórias de usuários são descrições concisas de uma funcionalidade ou requisito do sistema, escritas na perspectiva do usuário final. Elas são utilizadas no desenvolvimento ágil de software para capturar as necessidades e expectativas dos usuários de uma forma simples e compreensível. Uma história de usuário geralmente consiste em três elementos principais (Cohn, 2004): 

1. **Descrição da história** : uma breve descrição da funcionalidade esperada por parte do usuário. O exemplo pode ser visualizado no texto a seguir. 

2. **Conversas** : diálogos e discussões entre os membros da equipe de 

desenvolvimento e os stakeholders para detalhar e esclarecer os detalhes sobre a história de usuário. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>14</mark>** 



3. **Critérios de aceitação** : condições específicas que devem ser atendidas para que a história de usuário seja considerada completa e satisfatória. Esses critérios ajudam a definir quando a funcionalidade está pronta para ser entregue. 

Histórias de usuários típicas são escritas usando a seguinte sintaxe (Gothelf; Seiden, 2013): 

Como um **[perfil/tipo do usuário]** , eu quero **[fazer algo]** , para **[benefício/valor]** . 

**Exemplos de histórias de usuário:** 

###### <mark>Exemplo 1</mark> 

|**Descrição da história**|**Característica**<br>"Como um cliente, eu quero adicionar produtos ao meu<br>carrinho de compras para facilitar a revisão e o ajuste das<br>minhas escolhas antes de completar a compra."<br>A partir da história de usuário, são realizadas as conversas e<br>definidos os critérios de aceitação.|
|---|---|
|**Conversas**|Os membros da equipe de desenvolvimento e os<br>stakeholders conversam para definir detalhes como o fluxo<br>de adição ao carrinho e outras características que<br>posteriormente podem ser incluídas nos critérios de<br>aceitação da história.|



|**Critérios de aceitação**|●<br>O produto é adicionado ao carrinho quando o botão<br>"Adicionar ao carrinho" é selecionado.<br>●<br>O cliente pode adicionar/remover produtos do<br>carrinho.<br>●<br>Após adicionar/remover um produto, o número de<br>itens no carrinho deve ser atualizado e exibido em<br>tempo real no ícone de carrinho de compras.<br>●<br>O cliente deve poder visualizar todos os itens<br>adicionados ao carrinho.<br>●<br>A tela do carrinho deve exibir informações detalhadas<br>sobre cada produto, incluindo nome, preço, quantidade<br>e imagem.|
|---|---|
||●<br>O cliente deve poder aumentar ou diminuir a<br>quantidade de cada item no carrinho<br>●<br>O preço total deve ser atualizado automaticamente ao<br>adicionar/remover a quantidade de itens.<br>●<br>O carrinho deve estar associado à conta do cliente<br>registrado para que ele possa acessá-lo sempre que<br>realizar o login em sua conta.<br>●<br>O conteúdo do carrinho deve ser salvo e persistir se o<br>cliente sair do sistema e retornar mais tarde.|



**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>15</mark>** 

<mark>Acompanhe, agora, outro exemplo:</mark> 



###### <mark>Exemplo 2</mark> 

|**Descrição da história**|**Característica**<br>Como um cliente, eu quero visualizar os detalhes de um<br>produto para me certificar de que estou escolhendo o item<br>certo para mim.|
|---|---|
|**Conversas**|Os membros da equipe de desenvolvimento e os<br>stakeholders conversam para definir detalhes como quais<br>informações devem ser exibidas, como descrição, preço,<br>avaliações de clientes e outras características que<br>posteriormente podem ser incluídas nos critérios de<br>aceitação da história.|
|**Critérios de aceitação**|●<br>O cliente deve poder ver o nome, preço e<br>disponibilidade do produto na tela de detalhes do<br>produto.<br>●<br>O cliente deve poder visualizar imagens de alta<br>qualidade do produto, incluindo múltiplos ângulos e, se<br>aplicável, variações de cor e estilo.<br>●<br>As imagens devem ser ampliáveis para ver detalhes<br>mais precisos.<br>●<br>O cliente deve poder ler uma descrição detalhada do<br>produto que inclua características principais, benefícios<br>e usos recomendados.<br>●<br>O cliente deve poder acessar especificações técnicas<br>detalhadas do produto, como dimensões, peso,<br>materiais, compatibilidades e outras informações<br>relevantes.<br>●<br>O cliente deve poder ver as avaliações e os comentários<br>de outros clientes que compraram o produto, incluindo<br>as classificações por estrelas e o feedback textual.<br>●<br>Se o produto tiver variantes (como tamanho, cor, ou<br>modelo), o cliente deve poder selecionar entre essas<br>opções e ver como a escolha afeta o preço e a<br>disponibilidade.<br>●<br>A página de detalhes do produto deve indicar<br>claramente a disponibilidade do item, incluindo<br>notificações se o produto estiver esgotado ou com<br>estoque limitado.|



Histórias de usuário costumam ser utilizadas por equipes de desenvolvimento de software, especialmente aquelas que adotam o uso de métodos ágeis. A sintaxe adotada para a escrita dessas histórias pode variar de uma equipe para outra e de um projeto para outro. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>16</mark>** 



Cada equipe pode definir qual sintaxe usar e quais informações a história deve conter, de forma a atender melhor às suas necessidades. O importante é estabelecer um padrão que apresente informações relevantes para a equipe de desenvolvimento e os _stakeholders_ e garantir que esse padrão seja seguido em todas as histórias do projeto. 

### **<mark>Scrum</mark>** 

Scrum é uma metodologia ágil usada para gerenciar projetos, estruturada em torno de sprints, que são períodos geralmente de 2-4 semanas, dedicados ao desenvolvimento de partes do sistema. O planejamento envolve priorizar um _backlog_ dos itens mais importantes, com foco no que é necessário para melhorar o produto (Sommerville, 2011). 

**Cabe destacar que o backlog do produto é uma lista priorizada de todos os itens que precisam ser desenvolvidos, corrigidos ou ajustados em um produto. Cada equipe de desenvolvimento pode organizar esta lista utilizando a ferramenta que funcionar melhor para ela, a lista poderia estar por exemplo em uma planilha eletrônica, ou em um documento de texto, ou em ferramentas como o Trello, Jira, entre outras.** 

O termo “priorizada” indica que os primeiros itens que estão na lista são os mais prioritários e precisam ser desenvolvidos primeiro. A ordem em que os itens aparecem na lista é aquela em que eles serão implementados. 

Confira alguns exemplos de itens de _backlog_ do produto que poderiam existir para um sistema de _e-commerce_ : 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>17</mark>** 



|**Funcionalidades**<br>**(requisitos, casos de uso,**<br>**histórias de usuário)**|●<br>Cadastro de Usuário: permitir que os usuários se<br>cadastrem e criem contas.<br>●<br>Carrinho de Compras: implementar um sistema de<br>carrinho de compras em que os usuários podem<br>adicionar e remover itens.<br>●<br>Sistema de Avaliações e Comentários: permitir que os<br>usuários avaliem produtos e deixem comentários.<br>●<br>Recuperação de Senha: implementar funcionalidade<br>para recuperação de senha por e-mail.<br>●<br>Checkout: como cliente, quero poder finalizar minha<br>compra com diferentes métodos de pagamento (cartão<br>de crédito, boleto), para escolher a opção mais<br>conveniente para mim.|
|---|---|
|**Correções de Bugs**|●<br>Correção de Erro de Pagamento: resolver o erro<br>apresentado ao utilizar cartão de crédito, os<br>pagamentos não são processados corretamente.|
||●<br>Bug no Carrinho: corrigir um erro que impede a adição<br>de produtos ao carrinho em dispositivos móveis.|
|**Melhorias**|●<br>Melhoria no Tempo de Carregamento: otimizar o<br>desempenho do site para reduzir o tempo de<br>carregamento das páginas.<br>●<br>Atualização do Design do Site: refazer a interface da<br>listagem de produtos para melhorar a experiência de<br>compra.<br>●<br>Aprimoramento da Busca: implementar um sistema de<br>busca mais inteligente com sugestões e correções<br>automáticas.|



Scrum é uma metodologia amplamente reconhecida e utilizada por equipes de desenvolvimento de software ao redor do mundo. A figura seguinte apresenta os principais artefatos e eventos do Scrum. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>18</mark>** 



###### <mark>Artefatos e eventos do Scrum</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Dentre os principais conceitos do Scrum, estão:</mark> 

É composto por três papéis principais: 

**<mark>Time Scrum</mark>** 

- **Product Owner** (Dono do Produto): define o que o time precisa desenvolver e prioriza o trabalho. O Product Owner (PO) é a pessoa que cuida da lista de funcionalidade de um projeto. Ele decide o que é mais importante para o produto ou serviço que está sendo desenvolvido e prioriza as tarefas que a equipe precisa fazer. Basicamente, o PO é o "dono do produto" e garante que o que está sendo construído realmente atende às necessidades dos usuários e da empresa. Ele se comunica com todos os envolvidos para entender o que é necessário e ajusta as prioridades conforme o projeto avança. 

- **● Scrum Master** : ajuda a equipe a seguir as práticas do Scrum e remove obstáculos que possam atrapalhar o trabalho. 

- **Developers** : grupo que realiza o trabalho de desenvolvimento, como programadores, designers, e testadores. 

O Backlog do Produto, que é uma lista priorizada de todas as funcionalidades, requisitos e melhorias desejadas para o **<mark>Backlog do Produto</mark>** produto. O Product Owner é responsável por criar e manter o Backlog do Produto. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>19</mark>** 



|**Sprint Planning**|No início de cada Sprint, a equipe realiza o Sprint Planning,<br>que contém alguns itens, selecionados a partir do Product<br>Backlog. Durante o Sprint Planning, a equipe define o objetivo<br>da Sprint e cria o Sprint Backlog, que é a lista das atividades a<br>serem realizadas durante a Sprint.|
|---|---|
|**Sprint**|São ciclos de tempo curtos, geralmente de duas a quatro<br>semanas, em que uma parte do trabalho é concluída<br>(Incremento) conforme o plano estabelecido no Sprint<br>Backlog. Os desenvolvedores colaboram para criar as<br>funcionalidades e garantir que o Incremento atenda à<br>Definição de Pronto.|
|**Reunião Diária**|Todos os dias, a equipe realiza a Reunião Diária (Daily<br>Scrum), uma reunião curta de 15 minutos para sincronizar as<br>atividades, discutir o progresso em direção ao objetivo da<br>Sprint e identificar possíveis impedimentos.|
|**Revisão da Sprint**|Ao final da Sprint, a equipe realiza uma reunião de Revisão<br>da Sprint, na qual demonstra o Incremento desenvolvido e<br>recebe feedback dos stakeholders. Com base nesse<br>feedback, a equipe pode ajustar o Product Backlog.|
|**Retrospectiva da Sprint**|Após a Revisão da Sprint, a equipe realiza a Retrospectiva da<br>Sprint para refletir sobre o processo de trabalho, identificar<br>melhorias e definir ações para aumentar a eficiência e a<br>qualidade nas próximas Sprints.|
|**Próxima Sprint**|Após a Retrospectiva, a equipe inicia uma nova Sprint,<br>repetindo o ciclo de trabalho iterativo e incremental para<br>desenvolver novos Incrementos do produto.|



A abordagem iterativa e incremental no Scrum significa que o trabalho é realizado em ciclos curtos e repetitivos, com entregas graduais de incrementos ao longo do tempo. Em vez de esperar até o final do projeto para entregar o produto completo, o Scrum preconiza a entrega de incrementos funcionais em cada Sprint. 

No contexto do Scrum, um incremento é uma parte do produto que foi desenvolvida e concluída durante um sprint (um ciclo de trabalho normalmente de uma a quatro semanas). Cada incremento é uma versão utilizável e funcional do produto, que inclui todas as melhorias e funcionalidades novas ou atualizadas feitas durante a Sprint. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>20</mark>** 





Nem sempre o incremento será uma versão utilizável e funcional, mas o recomendado é que seja. O guia do scrum diz "A fim de fornecer valor, o incremento deve ser utilizável." 

O incremento deve ser algo que pode ser mostrado aos _stakeholders_ (pessoas interessadas no projeto) e, idealmente, estar em um estado que possa ser lançado ou entregue ao cliente. Ele é uma combinação de todas as tarefas completadas durante o sprint, junto com os incrementos de todos os sprints anteriores. Cada novo incremento se soma ao anterior para formar o produto completo ou uma parte substancial dele, sempre em evolução e melhoria contínua. 

Cada incremento adiciona novas funcionalidades ou melhorias ao produto, permitindo que os _stakeholders_ tenham acesso a versões utilizáveis e testáveis do produto em intervalos regulares. Dessa forma, o produto evolui progressivamente os benefícios são percebidos mais cedo no processo (Sutherland; Schwaber, 2020). 



Mais detalhes sobre o funcionamento do Scrum podem ser visualizados no guia oficial do Scrum. **Acesse** 

### **Reflexões sobre o uso de metodologia tradicionais e ágeis** 

Enquanto os modelos de desenvolvimento de sistemas tradicionais fornecem uma abordagem estruturada e linear para o desenvolvimento de software, as metodologias ágeis oferecem flexibilidade e capacidade de resposta rápida às mudanças. Ambas as abordagens têm suas vantagens e desvantagens, e a escolha entre elas pode depender da natureza do projeto, das necessidades do cliente e da experiência da equipe de desenvolvimento. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>21</mark>** 



Na realidade, a maioria dos grandes sistemas são desenvolvidos usando uma combinação de elementos de diversas metodologias e modelos (SOMMERVILLE, 2011). O processo de engenharia de software moderno deve ser "ágil", incluindo apenas as atividades, controles e produtos que sejam relevantes para a equipe do projeto e para a entrega de um produto final de qualidade para o cliente (Pressman et al., 2021). 



A abordagem adotada depende do software a ser desenvolvido. Um processo pode ser adequado para o desenvolvimento de um software de uma aeronave, mas pode não funcionar bem para a criação de um aplicativo móvel ou de um videogame. A qualidade, o cumprimento de prazos e a viabilidade em longo prazo do produto que se desenvolve são os melhores indicadores do sucesso do processo utilizado (Pressman _et al_ ., 2021). 

## **<mark>3. Prototipação</mark>** 

Prototipação é o processo de criar a versão preliminar de um produto ou sistema para testar conceitos, funcionalidades e design antes da implementação final. 

Esse processo, também conhecido como prototipagem, tem como objetivos principais: 

**1** 

<mark>Testar e validar ideias iniciais com usuários e stakeholders.</mark> 

Identificar e corrigir problemas de usabilidade, design e funcionalidade antes de **2** avançar para a implementação final. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>22</mark>** 

**3** 

**4** 



Facilitar a comunicação e envolvimento dos stakeholders, permitindo que interajam com uma versão tangível do sistema. 

<mark>Ref</mark> i <mark>nar/melhorar o produto com base no feedback recebido.</mark> 

Reduzir custos e tempo de desenvolvimento ao solucionar problemas nas fases **5** iniciais do projeto. 

A prototipação ajuda os envolvidos (desenvolvedores e clientes) a terem uma ideia mais clara sobre o funcionamento do produto final. Em vez de apenas discutir teorias ou ler documentos, os usuários podem interagir com o protótipo, ter uma noção melhor de como funciona e, então, fornecer um feedback para melhorar os requisitos do software. 

Quando os requisitos de um projeto de software não estão claros ou são difíceis de entender, o paradigma da prototipação pode ser muito útil (Pressman _et al_ ., 2021). Essa abordagem ajuda a minimizar as diferenças entre o entendimento dos desenvolvedores e o cliente, na busca de desenvolver um software útil, que atenda às necessidades e expectativas do cliente. 

Existem várias abordagens para a criação de protótipos. Uma das estratégias mais comumente adotadas pelas empresas de desenvolvimento de software é a elaboração de protótipos para a interface do sistema. 

**A interface do software é fundamental em qualquer sistema de computador, pois é a parte visível e interativa para a maioria dos usuários. Enquanto o código do software fica oculto, a interface deve ser projetada para ser agradável e fácil de usar (Galitz, 2007).** 

A prototipação de interfaces pode ser realizada em diferentes níveis de fidelidade, veja a seguir. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>23</mark>** 



### **<mark>Níveis de f</mark> i** **<mark>delidade</mark>** 

A prototipação de interfaces pode ser realizada em diferentes níveis de fidelidade: **baixa, média e alta** . A fidelidade refere-se à similaridade do protótipo com o produto final, levando em conta aspectos como design, funcionalidade e experiência do usuário. Para definir o nível de fidelidade mais adequado, é importante entender as características, vantagens e desvantagens de cada um. Nem sempre é necessário utilizar um protótipo de alta fidelidade. 

##### <mark>Prototipação de baixa f</mark> i <mark>delidade</mark> 

Os protótipos de baixa fidelidade podem ser criados tanto em papel ( _sketches_ ) quanto em forma de _wireframes_ , utilizando ferramentas digitais. Acompanhe, a seguir, a descrição sobre os protótipos em papel e _wireframes_ . 

**O protótipo em papel e feito à mão (** **_sketch_ ) é frequentemente o primeiro tipo de protótipo criado para um sistema. É um esboço simples, de baixa fidelidade, que representa maquetes (** **_mockup_ ) das telas. Esses esboços são criados no início do processo de design, antes de usar qualquer ferramenta digital de interface.** 

Os esboços devem indicar a funcionalidade, interação e o layout das telas de maneira geral, sem a exigência de detalhes refinados. Eles são úteis para definir e refinar a organização de tarefas, ideias conceituais e o layout geral das telas (Galitz, 2007). É ideal para explorar conceitos iniciais e coletar feedback rapidamente, sem investir muito tempo e recursos. 

Protótipos de papel são feitos com materiais simples de escritório como papel, canetas e fita adesiva, permitindo simular experiências de forma rápida e econômica (Gothelf; Seiden, 2013). 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>24</mark>** 



A figura seguinte apresenta um protótipo feito à mão ( _sketch_ ) para uma tela de login de um aplicativo mobile, o local em que posteriormente pretende-se adicionar uma imagem é representado por um quadrado com um X. Os materiais utilizados foram papel e caneta. 

Protótipo de baixa fidelidade em papel para uma tela de login 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Esse protótipo tem vantagens e desvantagens, veja quais são elas:</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>25</mark>** 







<!-- Start of picture text -->
Vantagens<br><!-- End of picture text -->



**<mark>Desvantagem</mark>** 

Ele pode ser criado de A simulação pode ser forma fácil e rápida. artificial, pois não utiliza mecanismos de É um protótipo barato, entrada reais (mouse, pois utiliza materiais teclado etc.). comuns de escritório. 

Os protótipos _wireframes_ são uma forma de protótipo de baixa fidelidade que oferece uma experiência mais realista do que os _sketches_ ao simular as telas do sistema. 

**Eles são elaborados utilizando uma ferramenta de prototipagem. Os wireframes permitem que os usuários interajam com o protótipo usando mecanismos de entrada digitais, como cliques, toques e digitação, proporcionando melhor percepção e feedback (Gothelf; Seiden, 2013).** 

A figura a seguir apresenta o _wireframe_ de uma tela de login mobile. As imagens são representadas por um quadrado com um X e são utilizadas apenas cores preto e branco ou em escala cinza. A seta azul indica o fluxo de navegação, ou seja, indica que ao clicar no botão Continuar, o usuário é direcionado para outra tela. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>26</mark>** 



Protótipo de baixa fidelidade wireframe para uma tela de login 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Outro exemplo de protótipo de baixa fidelidade pode ser visualizado na figura seguinte. 

<mark>Protótipo de baixa f</mark> i <mark>delidade</mark> 

<mark>Fonte: Freitas (2015, p. 14).</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>27</mark>** 



As figuras a seguir apresentam exemplos de _wireframes_ para um sistema de _e-commerce_ . 

<mark>Wireframe do login e senha</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Wireframe de listagem de produtos e detalhes do produto 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>28</mark>** 



Wireframe do carrinho de compras e confirmação do pedido 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A figura a seguir apresenta todos os _wireframes_ telas, incluindo o fluxo de navegação entre as telas. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>29</mark>** 



Wireframe do sistema _e-commerce_ : incluindo o fluxo de navegação entre as telas 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

O protótipo de baixa fidelidade _wireframe_ também tem vantagens e desvantagens (Gothelf; Seodem, 2013). Veja quais são elas: 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>30</mark>** 





<!-- Start of picture text -->
Vantagens Desvantagem<br>Oferece uma boa noção da  Os usuários experientes<br>duração do fluxo de  podem facilmente<br>trabalho. identificar que o<br>wireframe é um produto<br>Permite avaliar a  inacabado. Desta forma,<br>localização dos elementos  é importante informar<br>principais. aos usuários<br>antecipadamente que o<br>Este protótipo pode ser  que será apresentado é<br>rapidamente criado. uma versão preliminar<br>do sistema.<br><!-- End of picture text -->

<mark>Agora, conheça os protótipos de média e alta f</mark> i <mark>delidade. Vamos lá?</mark> 

##### <mark>Protótipos de média e alta f</mark> i <mark>delidade</mark> 

Protótipos de média e alta fidelidade oferecem um nível de detalhe significativamente maior do que _wireframes_ , permitindo demonstrar e testar as telas de forma interativa, com visual e conteúdo semelhantes à experiência do produto final. Esses protótipos podem incluir elementos funcionais como formulários, menus suspensos, botões de ação, até animações e transições (Gothelf; Seiden, 2013). 

A figura seguinte apresenta um exemplo comparativo entre a tela de login na versão _wireframe_ de baixa fidelidade e a tela de login na versão média/alta fidelidade. O protótipo de média/alta-fidelidade tem imagens e cores semelhantes, ou até iguais, ao layout final da tela. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>31</mark>** 



Exemplo comparativo entre a tela de login de baixa (à esquerda) e média/alta-fidelidade (à direita). 





<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Assim como nos outros casos, o protótipo de média ou alta-fidelidade possui vantagens e desvantagens (Gothelf; Seiden, 2013). Veja quais são elas: 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>32</mark>** 





<!-- Start of picture text -->
Vantagens Desvantagem<br>Produz protótipos realistas e de  Interatividade ainda é limitada,<br>alta qualidade. comparado com protótipos<br>codificados.<br>Permite testar o design visual.<br>Usuários e  stakeholders  podem<br>Avalia o fluxo de trabalho e as  confundir o protótipo com o<br>interações da interface do usuário. produto final, criando expectativas<br>irreais sobre o estágio do projeto e<br>suas funcionalidades.<br>Criar protótipos de média ou alta<br>fidelidade exige mais tempo e<br>esforço, o que pode atrasar o<br>processo de desenvolvimento.<br><!-- End of picture text -->

Além dos protótipos apresentados até aqui, existem, também, os protótipos codificados. Acompanhe mais informações sobre eles a seguir. 

##### <mark>Protótipos codif</mark> i <mark>cados</mark> 

Os protótipos codificados oferecem o mais alto nível de fidelidade para experiências simuladas. Para todos os efeitos, as pessoas que interagem com esse tipo de protótipo não devem ser capazes de distingui-lo do produto final, a menos que esbarrem nos limites do seu âmbito (ou seja, cliquem em um link para uma página que não foi prototipada). 

Além disso, os protótipos codificados existem no ambiente nativo (o navegador, o sistema operacional, o dispositivo etc.) e fazem uso de todos os elementos interativos esperados. Botões, menus suspensos e campos de formulário funcionam conforme o usuário espera. Esses protótipos recebem informações do mouse, teclado e tela. Eles criam um padrão de interação o mais natural possível para os avaliadores do protótipo (Gothelf; Seiden, 2013). 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>33</mark>** 





**<mark>Vantagens</mark>** 

Têm potencial para reutilizar código para o produto final. 

Oferecem o mais alto nível de fidelidade para simular a experiência do usuário. 

Podem ser geradas a partir de códigos já existentes. 



**<mark>Desvantagem</mark>** 

A equipe pode ficar sobrecarregada em debater os pontos mais delicados do protótipo. 

A equipe pode ter a tentação de aperfeiçoar o código antes de liberá-lo para os clientes, o que pode demandar muito tempo para ficar pronto. 

Agora que você já conhece os níveis de protótipos, conheça também algumas regras gerais para a criação de interfaces, as heurísticas de usabilidade. 

### **<mark>Heurísticas de usabilidade</mark>** 

Para criar e avaliar interfaces de usuário, pode-se utilizar **heurísticas de usabilidade** . 

As heurísticas mais comumente aplicadas no desenvolvimento de interfaces foram desenvolvidas por Nielsen (1994), que definiu um conjunto de dez princípios amplamente reconhecidos para a avaliação da usabilidade. A seguir, serão apresentada três dessas heurísticas: 

###### **Cyberpedia** 

**Heurísticas de usabilidade** : “Heurística: regra geral que descreve uma propriedade comum em interfaces usáveis.” (Lacerda et al., 2018). “Para guiar o projeto e avaliação de interfaces existem heurísticas de usabilidade.” (Lacerda et al., 2018). 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>34</mark>** 





<!-- Start of picture text -->
1 2 3<br>Compatibilidade entre o  Consistência e  Estética e design<br>sistema e o mundo real padronização minimalista<br><!-- End of picture text -->

##### <mark>Compatibilidade entre sistema e mundo real</mark> 

A heurística de compatibilidade entre sistema e mundo real define que a interface deve usar a linguagem dos usuários, evitando jargões técnicos e seguindo convenções do mundo real para apresentar informações de maneira natural e lógica. Os usuários devem entender os termos utilizados na interface, sem precisar pesquisar por definições (Nielsen, 2024). 

**Essa heurística é amplamente utilizada nos mais diversos sistemas, como quando fazem uso de ícones.** 

Por exemplo, em sites de _e-commerce_ , o ícone de um carrinho de compras é frequentemente usado (figura a seguir). Esse ícone remete ao conceito do mundo real, no qual as pessoas estão acostumadas a usar carrinhos de compras para separar os produtos que desejam comprar em estabelecimentos como supermercados. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>35</mark>** 



Wireframe Listagem de produtos – apresenta ícones na parte inferior da tela, que remetem a conceitos do mundo real 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Confira, a seguir,  outros exemplos da utilização da heurística compatibilidade entre sistema e mundo real para a definição da interface de um sistema _e-commerce_ : 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>36</mark>** 





<!-- Start of picture text -->
1 2<br>Apresente informações de frete com  Utilize campos com rótulos/labels<br>termos que os usuários entendem,  familiares como "Nome Completo",<br>como "Entrega em 5-7 dias úteis",  "Endereço de Entrega" e "Número do<br>em vez de "Processamento de  Cartão de Crédito" em vez de<br>remessa em período de 5 a 7 dias  "Identificação do Pagador" ou<br>úteis". "Código de Localização".<br>3 4<br>Use termos compreensíveis como  Use termos comuns nos filtros,<br>"Desconto de 20% em compras  como "Tamanho", "Cor", "Marca" e<br>acima de R$100" em vez de  "Preço", em vez de "Parâmetros de<br>"Promoção com percentual de  Filtro" ou "Opções de Seleção".<br>redução aplicável em compras<br>qualificadas".<br>5<br>Escreva mensagens de erro de<br>maneira compreensível, como "Ops,<br>algo deu errado! Por favor, tente<br>novamente." em vez de "Erro no<br>sistema: Código 404".<br><!-- End of picture text -->

Quando a interface segue convenções do mundo real, ela se torna mais intuitiva e fácil de aprender. 



<!-- Start of picture text -->
Para complementar este conteúdo, assista ao<br>vídeo de 3 minutos: Compatibilidade entre sistema<br>e mundo real. O vídeo está em inglês, mas é<br>possível habilitar legendas em português, se<br>necessário.<br>Acesse<br><!-- End of picture text -->

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>37</mark>** 



Lembre-se de que a validação da interface com o usuário é essencial para identificar se a terminologia utilizada é familiar (Nielsen, 2024). 

##### <mark>Consistência e padronização</mark> 

Os sites e aplicativos que utilizamos no dia a dia utilizam convenções, como o texto sublinhado em azul para links clicáveis, ícone do carrinho de compras para acessar e visualizar os produtos selecionados para comprar, logotipo do site posicionado no canto superior esquerdo, ícone de lupa para indicar pesquisa (Krause, 2021). 

Esses são exemplos de consistência e padrões usados em softwares que utilizamos no nosso dia a dia e que facilitam a vida do usuário, pois são facilmente reconhecíveis e aproveitam o conhecimento prévio dos usuários, permitindo que compreendam instantaneamente o que cada padrão representa sem precisar de explicações adicionais, desta forma, a capacidade de aprendizagem aumenta, e a confusão é reduzida. A consistência e padronização pode ser interna ou externa (Krause, 2021). 



A **consistência e padronização interna** se refere à uniformidade dentro de um único produto ou entre produtos de uma mesma família, garantindo que elementos como menus, botões e ícones sigam um padrão reconhecível. 

<mark>A f</mark> i <mark>gura a seguir apresenta um exemplo de consistência e padronização interna.</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>38</mark>** 



- Consistência e padronização interna entre as telas prototipadas para um site de _e-commerce_ 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Observe que na figura há duas telas diferentes, uma de listagem de produtos e outra de carrinho de compras. 

Apesar de serem telas diferentes, alguns componentes permanecem consistentes entre elas, como: 

**1** 

Barra de Pesquisa: em ambas as telas, a barra de pesquisa fica localizada na parte superior da tela, mantendo a mesma posição e aparência. 

**2** 

Barra de Ícones: em ambas as telas, a barra de ícones fica posicionada na parte inferior da tela, mantendo a mesma posição  e aparência. 

Imagens e descrição do produto: em ambas as telas, as imagens são posicionadas à **3** esquerda e as descrições à direita na tela. 

Formatação do Preço: em ambas as telas, a parte inteira do preço do produto é **4** apresentada em fonte maior em negrito, o R$ e a parte decimal do valor do produto são apresentados em fonte menor e sobrescrito. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>39</mark>** 

**5** <mark>Botões: em ambas as telas, é mantido o mesmo estilo visual para todos os botões.</mark> 



De maneira geral, é essencial decidir quais elementos podem ser padronizados e garantir que permaneçam consistentes em todas as páginas, sempre que for aplicável (Krause, 2021). 

Já a  consistência e padronização externa envolve seguir convenções amplamente aceitas na web e no setor, atendendo às expectativas dos usuários com base em suas experiências em outros sites. 



A Lei de Jakob afirma que as pessoas trazem expectativas de outros sites ou aplicativos, destacando a importância de aderir a padrões para reduzir a confusão e aumentar a capacidade de aprendizagem dos usuários. Por exemplo, a posição do link da página inicial e os padrões de navegação em sites de comércio eletrônico são convenções que os usuários esperam encontrar (Krause, 2021). 

A figura a seguir ilustra exemplos de consistência e padronização externa, comparando diferentes sites de comércio eletrônico utilizados no Brasil. 

###### Consistência e padronização externa entre sites de comércio eletrônicos 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>40</mark>** 



Na figura, é possível observar que diversos elementos comuns entre os diferentes sites de comércio eletrônico, como: 

Campo de Pesquisa com Ícone de Lupa: posicionado em destaque, ao lado da logo da empresa. 

Opções de Cadastro e Login: posicionada ao lado do campo de busca, em dois exemplos com a presença de ícone correspondente. 

Carrinho de Compras: representado por ícones de carrinho ou cesta, todos posicionados no canto direito da tela. 

<mark>Ícone de Localização: todos posicionados próximo ao logo da empresa.</mark> Logotipo da empresa: todos posicionados no canto superior esquerdo, padrão presente em praticamente todos os sites, com a finalidade de facilitar a navegação de volta à página inicial. 

A consistência e a padronização são essenciais em sites e aplicativos para melhorar a usabilidade, pois os usuários encontram uma interface familiar e intuitiva, independentemente do software utilizado. 



Para complementar este conteúdo, assista ao vídeo de 3 minutos: Consistência e padronização. O vídeo está em inglês, mas é possível habilitar legendas em português, se necessário. 

**Acesse** 

Portanto, durante o processo de elaboração de protótipos de telas, é importante estudar como sites ou aplicativos do setor estão organizados, bem como avaliar os softwares mais populares. Isso ajuda a adoção desses padrões nas telas que estão sendo desenvolvidas, garantindo que os protótipos sigam os padrões estabelecidos e, assim, facilitando a usabilidade do sistema. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>41</mark>** 



##### <mark>Estética e design minimalista</mark> 

As interfaces não devem conter informações irrelevantes ou raramente necessárias. Cada informação extra em uma interface compete com informações relevantes e diminui a visibilidade do que é essencial (Fessenden, 2021). Os elementos visuais da interface devem apoiar os objetivos principais do usuário. 

- Mantenha o conteúdo e o design visual da interface focados no essencial. 

- Evite que elementos desnecessários distraiam os usuários das informações importantes. 

- Priorize o conteúdo e os recursos que suportam os principais objetivos dos usuários. 



Um design minimalista, segundo essa heurística, é aquele que limita a quantidade de “ruído” em uma interface para enfatizar as informações necessárias, simplificando-a ao remover elementos desnecessários ou conteúdos que não suportam as tarefas do usuário. Em outras palavras, um bom design deve se esforçar para maximizar a utilidade e a usabilidade com os elementos suficientes na página. 

A figura seguinte apresenta o protótipo de uma tela de listagem de produtos para um _e-commerce_ , projetada para exibir apenas as informações essenciais que permitem ao usuário visualizar os produtos retornados após a busca pelo termo "garrafa de água". 

Durante a elaboração do protótipo, o foco foi mostrar somente as informações relevantes e necessárias para a tarefa de visualização e escolha dos produtos que atendem ao filtro de pesquisa, priorizando o conteúdo e os recursos que suportam esses objetivos do usuário evitando a apresentação de informações irrelevantes ou raramente necessárias. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>42</mark>** 



Protótipo de tela da Listagem de produtos de um aplicativo e-commerce 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Nessa figura, observe que, além das informações que obedecem ao filtro de pesquisa, a tela mantém um ícone de navegação para que o usuário possa voltar à tela anterior. A barra de pesquisa e os ícones na parte inferior da tela também são mantidos, garantindo consistência na navegação e acesso fácil a outras funcionalidades que são essenciais no contexto em que o usuário se encontra. 

Ter poucos elementos pode tornar a interface menos útil, enquanto muitos elementos podem esconder o que é essencial. Mesmo com boas intenções, sobrecarregar os usuários com informações dificulta encontrar o que realmente importa. Portanto, é crucial encontrar um equilíbrio: apresentar apenas os elementos necessários sem omitir informações importantes para os usuários (Fessenden, 2021). 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>43</mark>** 





Existem diversas ferramentas de prototipagem digital que auxiliam no processo de criação e validação de ideias, conceitos, organização de informações do sistema e design. Exemplos de ferramentas incluem Figma, Sketch, Adobe XD, Axure RP, Balsamiq e Quant-UX. Essas ferramentas variam entre pagas e gratuitas, com algumas oferecendo recursos básicos gratuitamente e recursos avançados disponíveis por assinatura. A escolha da ferramenta ideal depende das necessidades específicas do projeto, da equipe, do nível de fidelidade e interatividade desejados. 

### **<mark>Mínimo produto viável (MVP)</mark>** 

No contexto de desenvolvimento de software, o mínimo produto viável (MVP, do inglês,  "minimum viable product") é uma versão inicial de um produto que inclui apenas as funcionalidades essenciais para que ele possa ser utilizado e testado pelos primeiros usuários. 



A ideia central do MVP é disponibilizar para os usuários um produto com o mínimo de esforço e tempo possível, a fim de obter feedback real dos usuários e validar suposições sobre o mercado, as necessidades dos clientes e a viabilidade do produto. 

O objetivo principal do MVP é minimizar riscos e investimentos iniciais enquanto se aumenta o aprendizado sobre o que realmente funciona e o que os usuários realmente precisam. Esse processo iterativo de desenvolvimento, feedback e aprimoramento ajuda a criar um produto final mais alinhado com as expectativas e necessidades dos clientes. 

A prototipagem é uma maneira eficaz de criar MVPs ao simular a experiência de uso de um produto ou serviço. O objetivo é criar o protótipo com o mínimo de esforço 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>44</mark>** 



necessário, escolhendo o nível de fidelidade e a ferramenta de prototipagem mais adequada (Gothelf; Seiden, 2013). 

A escolha do nível de fidelidade e a ferramenta depende de: 



Quem irá interagir com o protótipo. 





O que você espera O tempo disponível para aprender com ele. criá-lo. 

É importante identificar o público-alvo do protótipo para garantir um feedback adequado. Por exemplo, um protótipo feito para equipe de desenvolvimento do software pode omitir detalhes como navegação e itens de menu, enquanto um protótipo feito para demonstrar um software para cliente precisa ser mais detalhado para que o cliente possa entender os conceitos. Portanto, é importante conhecer uma variedade de ferramentas e métodos de prototipagem para atender às diferentes necessidades dos usuários (Gothelf; Seiden, 2013). 

##### <mark>Zappos: Um MVP de Sucesso</mark> 

Um case prático de MVP é a Zappos, uma loja online de sapatos, com vendas anuais superiores a 1 bilhão de dólares. Inicialmente começou modesta com um MVP, posteriormente conquistou renome como uma das empresas de _e-commerce_ mais bem-sucedidas e centradas no cliente (Ries, 2012). 

O fundador, Nick Swinmurn, optou por não esperar muito tempo nem investir uma grande quantia de dinheiro, pois não tinha certeza se os clientes estavam prontos e interessados em comprar sapatos on-line. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>45</mark>** 





Para validar essa hipótese, ele decidiu criar um MVP específico para venda de sapatos pela internet. Adotou uma abordagem minimalista, tirou fotos de sapatos em lojas locais, obteve permissão para vendê-los on-line e criou um site básico no qual listou os sapatos com descrições e preços. Quando um cliente fazia um pedido, ele comprava o sapato na loja local e o enviava para o cliente, atualizando o estoque de forma manual (Ries, 2012). 

O propósito do MVP da Zappos era testar se os consumidores estariam dispostos a comprar sapatos on-line, coletar feedback dos primeiros clientes e minimizar os riscos financeiros. As vendas iniciais confirmaram a demanda e o feedback positivo dos clientes mostrou que eles apreciavam a conveniência da compra online. Com a validação do conceito, Swinmurn e sua equipe puderam investir e melhorar a infraestrutura do site, levando à expansão e ao sucesso da Zappos. 

## **<mark>4. Diagrama de classes</mark>** 

Você já ouviu falar no   diagrama de classes? Essa é uma das principais representações visuais usadas na modelagem de sistemas orientados a objetos. Ele mostra a estrutura de um sistema, incluindo as classes que o compõem, seus atributos, métodos e os relacionamentos entre essas classes. Esse diagrama é 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>46</mark>** 



parte integrante da Unified Modeling Language (UML), que é uma linguagem padrão para a modelagem de software. 

Os objetivos do diagrama de classes são: 



<!-- Start of picture text -->
1 2<br>Visualizar a estrutura  Definir claramente os<br>estática de um sistema. atributos e métodos das<br>classes.<br>3 4<br>Mostrar as relações entre  Facilitar a comunicação<br>as diferentes classes,  entre os membros da<br>como associações,  equipe de<br>herança e dependência. desenvolvimento.<br>5<br>Servir como base para a<br>implementação do<br>sistema.<br><!-- End of picture text -->

<mark>Conheça, a seguir, os elementos que compõem o diagrama de classes.</mark> 

### **Elementos básicos do diagrama de classes** 

Os elementos do diagrama de classes incluem: classes, atributos e métodos, conforme você pode acompanhar a seguir. 

Uma classe é a descrição de um conjunto de objetos que compartilham a mesma estrutura e comportamento. No diagrama de classes, uma classe é representada por um retângulo dividido em três partes, como mostra a figura a seguir: 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>47</mark>** 



###### <mark>Classe</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Veja um exemplo de representação de uma classe na f</mark> i <mark>gura seguinte:</mark> 

<mark>Classe: Carro</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Já os **atributos** são características ou propriedades das classes. Eles são representados na segunda seção do retângulo da classe. 

Visibilidade para os atributos (e métodos também): 

- + público: visível em qualquer classe de qualquer pacote 

- # protegido: visível para classes do mesmo pacote 

- privado: visível somente para classe 

Por fim, os **métodos** são as funcionalidades ou os comportamentos das classes. Eles são representados na terceira seção do retângulo da classe, com a mesma notação de visibilidade dos atributos. 

Na prática, normalmente, os métodos são funções ou procedimentos definidos pelas classes, com o objetivo de disponibilizar o acesso de leitura e/ou alteração aos seus atributos. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>48</mark>** 



### **<mark>Relacionamentos entre classes</mark>** 

Os relacionamentos definem como as classes interagem entre si. Existem seis tipos principais: associação, composição, agregação, herança, realização ou implementação e dependência. Os relacionamentos entre classes são representados por setas, conforme a figura seguinte: 

###### <mark>Tipos de relacionamentos</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>A seguir, você verá detalhes dos tipos de relacionamentos entre classes.</mark> 

##### <mark>Associação (associação simples)</mark> 

Existem alguns tipos de associação, como: simples, unidirecional, bidirecional e reflexiva. Veja mais informações sobre cada uma delas a seguir. 

A **associação simples** é um vínculo estrutural entre duas classes. Pode ser unidirecional ou bidirecional. Ela indica que existe uma ligação direta entre os objetos das entidades envolvidas e é representada por uma linha contínua simples. 

Por exemplo: em um sistema de vendas, pode-se ter uma associação simples entre as entidades Produto e Categoria, indicando que um produto pertence a uma categoria. A figura  a seguir apresenta um exemplo para esse tipo de associação. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>49</mark>** 



<mark>Exemplo de associação simples</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Já a associação unidirecional é a vinculação entre as entidades é unilateral, ou seja, apenas uma das entidades está conectada à outra. Na associação unidirecional, uma seta de navegabilidade indica o sentido da relação, apontando a interpretação da associação. 

Por exemplo: em um sistema de pedidos online, pode haver uma associação unidirecional entre as entidades Venda e Cliente, indicando que uma Venda está associada a um Cliente, mas o Cliente pode não estar diretamente associado ao Pedido. Veja na figura a seguir. 

<mark>Exemplo de associação simples unidirecional</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

No caso da **associação bidirecional** , ambas as entidades estão conectadas uma à outra. Vale lembrar que as associações simples são bidirecionais (o uso das setas não é obrigatório). 

Por exemplo: cada extremidade da linha indica o sentido da relação, indica que possui  navegabilidade da leitura e compreensão da relação entre as classes, em que 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>50</mark>** 



cada Produto conhece o seu Fornecedor, e cada Fornecedor conhece os Produtos que fornece. Em termos de implementação de código, isso implicará a declaração de variáveis em ambas as classes, conforme mostra a figura seguinte. 

###### <mark>Exemplo de associação simples bidirecional</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Por fim, a **associação reflexiva** ocorre quando uma entidade está associada a ela mesma. 

Por exemplo: em um sistema de gerenciamento de funcionários, pode haver uma associação reflexiva na entidade Funcionário para representar o relacionamento de supervisão, de forma que um funcionário pode supervisionar outros funcionários, conforme figura a seguir. 

###### <mark>Exemplo de associação ref</mark> l <mark>exiva</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Agregação</mark> 

<mark>Agregação, ou associação de agregação, é uma entidade que é composta de outras</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>51</mark>** 



entidades menores. Essa associação representa a relação “tem-um” ou “parte-de”, em que a classe que agrega pode conter um ou mais entidades de outra classe, com a característica de que cada entidade envolvida pode existir de forma independente. 

**Essa relação é representada por um losango vazio na linha de associação junto a classe (conceito) agregadora.** 

Por exemplo: em um sistema de vendas, uma classe Produto pode agregar uma classe Categoria, e uma entidade Categoria pode existir separadamente do Produto. A figura a seguir mostra essa representação. 

###### <mark>Exemplo de agregação</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

##### <mark>Composição</mark> 

Composição ou associação de composição mantém uma relação de dependência de vida. Essa associação também é conhecida como “todo-parte”, ou seja, uma entidade é composta de outras entidades menores. 

**Neste sentido, se uma entidade que é composta por outras for destruída, todas as entidades menores que a compõem serão destruídas também.** 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>52</mark>** 



Graficamente, essa relação é representada por um losango fechado na linha de associação junto a classe (conceito) que leva as entidades associadas. Por exemplo: em um sistema de vendas, uma entidade Venda é composta pelos Itens de Venda, assim sendo, se Venda for destruída, todos os Itens de Venda também serão. A figura a seguir mostra esse tipo de associação. 

###### <mark>Exemplo de composição</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

##### <mark>Herança</mark> 

A herança mostra que uma classe (subclasse) herda os atributos e métodos de outra classe (superclasse). É representada por uma linha com um triângulo apontando para a superclasse. 

Na herança, uma classe herda os conceitos de outra classe. É um tipo de relação entre classes e não se caracteriza como uma associação. 

**A classe herdeira é chamada de subclasse (classe especializada) enquanto que a classe herdada se chama superclasse (classe genérica).** 

Em outras palavras, no modelo conceitual, esse processo de abstração se chama de generalização e especialização. Graficamente, a herança é representada por uma seta fechada na direção da superclasse. A figura a seguir apresenta esse tipo de relação. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>53</mark>** 



Por exemplo: em um sistema de vendas, podemos assumir dois subtipos de Fornecedor, o Nacional e o Internacional. Neste sentido, Nacional e Internacional são entidades que herdam características comuns da superclasse Fornecedor. 

###### <mark>Exemplo de herança</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

##### <mark>Dependência</mark> 

A dependência indica que uma classe usa outra. É representada por uma linha tracejada com uma seta apontando para a classe dependente. Portanto, a dependência ocorre quando uma mudança na classe A, obrigatoriamente também gera uma alteração na classe B, ou seja, a classe B depende diretamente da classe A. 

Podemos afirmar que uma relação de dependência é uma relação de “uso”. Na maioria dos casos, as dependências são refletidas em métodos de uma classe que usam o objeto de outra classe como parâmetro. 

Por exemplo: o carro depende de uma quantidade de gasolina. Se não houver gasolina, o carro não poderá andar, conforme a próxima figura. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>54</mark>** 



<mark>Exemplo de dependência</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

##### <mark>Realização/Implementação</mark> 

Realização ou implementação visa principalmente a realizar o vínculo entre interfaces e classes concretas. Uma interface (ou classe abstrata) consiste em um conjunto de métodos. Quando falamos de um relacionamento de implementação, significa que uma classe concreta implementa uma interface, garantindo que todos os métodos definidos na interface sejam concretamente realizados na classe. 

Por exemplo: carros e motos são tipos específicos de veículos. O conceito de veículo é abstrato, representando apenas uma ideia geral de um meio de transporte. Já o carro e a moto realizam, de maneira concreta, as funções de transporte. Veja a ilustração a seguir na figura. 

<mark>Exemplo de realização</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Agora que você conhece os tipos de relacionamento, a seguir vamos descrever a multiplicidade dos objetos que ocorrem entre as associações das classes. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>55</mark>** 



### **<mark>Multiplicidade da associação</mark>** 

A **multiplicidade de associação** define o número de instâncias de uma classe que podem estar relacionadas com uma única instância de outra classe. Ela é representada por números ou intervalos mínimos e máximos de objetos. Vejamos agora quais são as formas de especificação da multiplicidade: 

**<mark>1 -</mark>** Indica uma relação um-para-um. Por exemplo, um Produto possui uma Categoria, ou seja, está associado a uma Categoria. 

Significa zero ou um. Neste caso uma instância de uma classe A pode **<mark>0..1</mark>** estar associada a no máximo 1 da classe B. Relação um para muitos. Neste caso uma instância pode estar associada a uma ou mais instância de outro tipo associado a ele. Por exemplo, uma **<mark>1..*</mark>** Venda deve ter um ou mais itens de venda. 

Essa multiplicidade indica zero ou muitos. Um Fornecedor pode estar cadastrado mas não necessariamente fornecer Produtos, logo, é possível **<mark>0..*</mark>** afirmar que um Fornecedor pode fornecer zero ou mais produtos. 

O asterisco sozinho indica uma representação de muitos, mas é usado **<mark>*</mark>** quando não há necessidade de especificar o limite inferior. Por exemplo, um produto pode estar em muitas vendas. 

### **<mark>Exemplo de um diagrama de classes</mark>** 

Como exemplo, iremos considerar um  Sistema de E-commerce. Portanto, nesta seção, é apresentado o diagrama de classes de um e-commerce contendo atributos, relações por associações, herança e a multiplicidade. A figura a seguir apresenta algumas das classes e relacionamentos vistos neste capítulo. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>56</mark>** 



<mark>Diagrama de classe de um e-commerce</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

### **Ferramentas para criação de diagramas de classes** 

Existem ferramentas gratuitas e ferramentas pagas para a criação de diagrama de classes. Veja a seguir algumas delas. 

###### **<mark>Ferramentas Gratuitas</mark>** 

- Lucidchart: ferramenta on-line que permite criar diagramas de classes de forma colaborativa. 

- Draw.io: outra ferramenta on-line gratuita e poderosa para criação de diagramas UML. 

- StarUML: aplicativo de desktop para modelagem UML, compatível com Windows, macOS e Linux. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>57</mark>** 



###### **<mark>Ferramentas Pagas</mark>** 

- Enterprise Architect: ferramenta robusta para modelagem UML e engenharia de software. 

- MagicDraw: oferece recursos avançados para modelagem UML e outras linguagens de modelagem. 

- Visual Paradigm: software completo para modelagem UML com suporte a vários tipos de diagramas e integrações. 

## **<mark>5. Diagrama de objetos</mark>** 

Um diagrama de objetos é um tipo de diagrama UML (Unified Modeling Language) que representa a estrutura estática de um sistema de software em um momento específico durante a execução ou em um determinado contexto. 

Ao contrário de outros diagramas UML que se concentram nas interações entre os elementos do sistema, como os diagramas de sequência e diagramas de colaboração, o diagrama de objetos destaca os objetos individuais e suas relações em um determinado momento. 

Aqui estão alguns pontos-chave sobre os diagramas de objetos: 

#### **Representação de 01 objetos** 

#### **Relacionamentos 02 entre objetos** 

Os diagramas de objetos representam os objetos do sistema, que são instâncias de classes específicas. Cada objeto é mostrado com seu nome e, opcionalmente, seus atributos e valores. 

Os diagramas de objetos mostram os relacionamentos entre os objetos, como associações, agregações, composições e dependências. Esses relacionamentos podem ser indicados por linhas conectando os objetos correspondentes. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>58</mark>** 



#### **Estado dos objetos 03** 

#### **02** 

###### **Contexto específico** 

Os diagramas de objetos podem incluir informações sobre o estado dos objetos em um determinado momento, como os valores de seus atributos. 

Os diagramas de objetos capturam a estrutura estática do sistema em um momento específico ou em um contexto particular de execução. Isso significa que os objetos mostrados no diagrama são relevantes para aquele contexto específico. 

#### **05** 

###### **Utilização** 

Os diagramas de objetos são úteis durante a fase de design e modelagem de sistemas de software, permitindo aos desenvolvedores visualizar e compreender a estrutura de objetos e suas relações. Eles também são úteis para comunicação entre membros da equipe e stakeholders, ajudando a ilustrar a arquitetura e o design do sistema. 

Após a contextualização sobre o diagrama de objetos, a seguir, mostramos como se dá a sua representação gráfica. 

### **<mark>Representação gráfca</mark> i** 

A representação gráfica de um diagrama de objetos é uma ferramenta valiosa que melhora a compreensão, comunicação e eficiência no desenvolvimento e manutenção de sistemas complexos. 

Confira, a seguir, a sintaxe para nomear um objeto: 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>59</mark>** 





<!-- Start of picture text -->
Sintaxe Exemplo<br>nome do objeto : Nome da Classe produto1: Produto<br>onde produto1 é o nome do objeto e<br>Produto é o nome da classe.<br><!-- End of picture text -->



<!-- Start of picture text -->
Sintaxe<br><!-- End of picture text -->

<mark>Veja a representação gráf</mark> i <mark>ca:</mark> 



<!-- Start of picture text -->
Representação Gráf i ca<br>nomedoobjeto : NomedaClasse<br>: NomedaClasse<br>nomedoobjeto<br><!-- End of picture text -->



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

### **<mark>Como criar um diagrama de objetos</mark>** 

<mark>É possível criar um diagrama de objetos seguindo estes passos:</mark> 

**Identifique os Objetos Relevantes** 

Liste os objetos principais que compõem o sistema que você está modelando. Esses objetos são geralmente instâncias de classes do seu sistema. 

###### **Identifique os Relacionamentos entre os Objetos** 

**<mark>1</mark>** 

**<mark>3</mark>** 

**<mark>2</mark>** 

###### **Identifique os atributos dos Objetos** 

Para cada objeto identificado, liste os atributos relevantes que o objeto possui. Isso pode incluir propriedades como nome, ID, estado etc. 

Determine como os objetos estão relacionados entre si. Isso pode incluir associações, agregações, composições ou dependências entre os objetos. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>60</mark>** 



**Adicione Detalhes aos Objetos** Para cada objeto no diagrama, adicione detalhes relevantes, como nome do objeto, atributos e valores dos atributos, se aplicável. 

**Documente o Diagrama** Uma vez que o diagrama esteja completo, documente-o adequadamente, incluindo uma legenda que explique os elementos do diagrama e quaisquer outras informações relevantes. 

**Esboce o Diagrama de** **<mark>4</mark> Objetos** Com base nas informações coletadas nos passos anteriores, esboce o diagrama de objetos. Coloque os objetos no diagrama e conecte-os com linhas para representar os relacionamentos entre eles. 



<!-- Start of picture text -->
5<br>6<br>7<br><!-- End of picture text -->

###### **Revise e Refine o Diagrama** 

Revise o diagrama para garantir que ele capture com precisão a estrutura estática do sistema. Faça ajustes conforme necessário para tornar o diagrama claro e compreensível. 

**Compartilhe e Colabore** Compartilhe o diagrama com outros membros da equipe de desenvolvimento e stakeholders para revisão e feedback. Colabore para garantir que o diagrama represente com precisão o sistema. 

### **<mark>8</mark>** 

**Mantenha o Diagrama Atualizado** **<mark>9</mark>** À medida que o sistema evolui ao longo do tempo, certifique-se de manter o diagrama de objetos atualizado para refletir quaisquer mudanças na estrutura do sistema. 

<mark>Como exemplo, veja a f</mark> i <mark>gura a seguir, que apresenta uma classe chamada Produto e</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>61</mark>** 



<mark>um objeto chamado produto 1 da classe Produto.</mark> 

###### <mark>Classe e Objeto</mark> 

<mark>Classe Produto Objeto produto 1 da classe Produto</mark> 





<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Note que o diagrama de objeto apresenta os valores para cada atributo da classe. A figura seguinte apresenta um exemplo de objetos da classe Cliente. 

<mark>Diagrama de objetos da Classe Cliente</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

No diagrama de objetos apresentado na figura anterior, temos os objetos cliente1 e cliente2, ambos do tipo Cliente (Classe). Cada objeto tem os atributos codCliente, nome, e-mail e telefone, com valores diferentes. Temos, também, os objetos produto1, produto2 e produto3, ambos do tipo Produto (Classe), os quais possuem 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>62</mark>** 



os seguintes atributos: codProd, nome, qtdEstoque e valUnit. Notem que o objeto cliente1 está associado a dois objetos, produto1 e produto2 e o objeto cliente2 está associado ao objeto produto3. Obtemos esses relacionamentos a partir do diagrama de classe do sistema. 

Nesse sentido, os diagramas de objetos são uma ferramenta poderosa para representar a estrutura estática de um sistema de software em um determinado momento, destacando os objetos e suas relações. Eles complementam outros tipos de diagramas UML, fornecendo uma visão detalhada da arquitetura e design do sistema. 



## **<mark>6. Diagrama de sequência</mark>** 

O diagrama de sequência “é um diagrama de interação que mostra como os objetos operam uns com os outros e em que ordem. É uma construção de um gráfico de sequência de mensagens. Assim, um diagrama de sequência mostra as interações dos objetos dispostos na sequência temporal. Ele retrata os objetos e as classes envolvidas no cenário e a sequência de mensagens trocadas entre os objetos necessários para executar a funcionalidade do cenário” (Sarma; Kundu; Mall, 2008 _apud_ Ledur, 2018, p. 122). 





Os diagramas de sequência, geralmente, estão associados a realizações de casos de uso na visão lógica do sistema em desenvolvimento. Às vezes eles são chamados de diagramas de eventos ou cenários de eventos. (Fowler, 2003 apud Ledur, 2018, p. 122). 





<mark>A representação visual do diagrama de sequência é constituída por linhas verticais</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>63</mark>** 



paralelas (chamadas de linhas de vida), que representam diferentes processos ou objetos dispostos em paralelo. As setas horizontais representam as mensagens trocadas entre eles e seguem a ordem cronológica dos eventos. Essa estrutura possibilita a descrição gráfica de cenários de execução simples. Na figura seguinte, são destacados os principais elementos de um diagrama de sequência. 

###### <mark>Elementos de um diagrama de sequência</mark> 



<mark>Fonte: Ledur (2018).</mark> 

### **<mark>Linhas de Vida</mark>** 

A linha de vida, ou "lifeline", é um componente que representa a participação de um participante específico em um diagrama de sequência. Apesar de partes e características estruturais poderem ter uma multiplicidade maior que 1, cada linha de vida reflete apenas uma entidade interagindo durante as operações. 

Se o elemento referenciado for multivalorado (ou seja, tiver uma multiplicidade maior que 1), a linha de vida pode incluir uma expressão (ou seletor) para indicar qual parte específica está sendo representada. Caso o seletor seja omitido, isso implica que um representante arbitrário do elemento conectivo multivalorado será selecionado. A figura a seguir apresenta o exemplo de uma linha de vida: 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>64</mark>** 



###### <mark>Exemplo de linha de vida</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Uma linha de vida é delineada por um símbolo que consiste em um objeto, frequentemente, um retângulo, que forma sua cabeça, seguido por uma linha vertical que pode ser tracejada para indicar a duração da participação do elemento. 

Por vezes, um diagrama de sequência pode apresentar uma linha de vida com um símbolo de elemento de ator em sua cabeça. Isso ocorre principalmente quando o diagrama de sequência está associado a um caso de uso. Além disso, elementos de fronteira, controle e entidade em diagramas de robustez também podem ter linhas de vida. Na imagem seguinte, é possível observar as diferentes representações das linhas de vida conforme os diferentes tipos de elementos mencionados. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>65</mark>** 



<mark>Diferentes representações de linhas de vida</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

### **<mark>Mensagens</mark>** 

Dentro do diagrama de sequência, um dos elementos fundamentais é aquele que viabiliza a descrição da interação entre os objetos. Esses elementos são representados pelas mensagens, que basicamente consistem em setas que simbolizam a comunicação entre os objetos. Devido à variedade de mensagens que podem ocorrer, diferentes tipos são descritos utilizando diferentes formatos de setas. 

A seguir, serão apresentados os tipos de mensagens, acompanhados de seus respectivos formatos de seta. 

##### <mark>Mensagem síncrona</mark> 

Uma mensagem síncrona requer uma resposta antes que a interação possa continuar. Geralmente, é desenhado usando-se uma linha com uma seta de flecha sólida apontando de um objeto para outro (Ledur, 2018). 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>66</mark>** 



<mark>Mensagem síncrona</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

##### <mark>Mensagem assíncrona</mark> 

As mensagens assíncronas não precisam de uma resposta para a interação para continuar. Assim como as mensagens síncronas, elas são desenhadas com uma seta conectando duas linhas de vida. No entanto, a ponta da flecha geralmente está aberta e não há nenhuma mensagem de retorno descrita (Ledur, 2018). 

<mark>Mensagem assíncrona</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>67</mark>** 



##### <mark>Mensagem de resposta ou de retorno</mark> 

Uma mensagem de resposta é desenhada com uma linha pontilhada e uma seta aberta apontando de volta para a linha de vida original (Ledur, 2018). 

###### <mark>Mensagem de resposta ou de retorno</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

##### <mark>Mensagem Self</mark> 

Uma mensagem que um objeto envia a si mesmo, normalmente mostrada com uma flecha em forma de U, voltada para si mesma (Ledur, 2018). 

###### <mark>Mensagem Self</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>68</mark>** 



##### <mark>Mensagem de criação</mark> 

Esta é uma mensagem que cria objetos. De maneira semelhante a uma mensagem de retorno, é retratada com uma linha tracejada e uma seta aberta que aponta para o retângulo, que representa o objeto criado (Ledur, 2018). 

###### <mark>Mensagem de criação</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

##### <mark>Mensagem de destruição</mark> 

Esta é uma mensagem que destrói um objeto. Pode ser mostrado por meio de uma seta com um x no final (Ledur, 2018). 

###### <mark>Mensagem de destruição</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>69</mark>** 



##### <mark>Mensagem encontrada</mark> 

“É uma mensagem enviada de um destinatário desconhecido, mostrada por uma seta de um ponto final para uma linha de vida” (Ledur, 2018, p. 127). 

###### <mark>Mensagem encontrada</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

##### <mark>Mensagem perdida</mark> 

“É uma mensagem enviada para um destinatário desconhecido. É mostrada por uma flecha que vai de uma linha de vida para um ponto final, como um círculo preenchido”  (Ledur, 2018, p. 128). 

###### <mark>Mensagem perdida</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>70</mark>** 



### **Como elaborar um Diagrama de Sequência** 

<mark>Conf</mark> i <mark>ra o que diz Ledur (2018, p. 134) sobre isso:</mark> 





existem alguns passos que devem ser realizados para a elaboração de um diagrama de sequência. De forma geral, é interessante que exista um ou mais diagramas ou especificações de casos de uso. Além disso, a pré-existência de uma especificação/diagrama de classes facilita na hora de criar um diagrama de sequência, já que os métodos, atributos e classes estão bem definidos. 





<mark>Acompanhe o passo a passo para criar um diagrama de sequência:</mark> 

**1 2 3 4 5** Escolher um Identificar os Identificar o Identificar as Identificar a caso de uso. objetos que objeto que mensagens sequência fazem parte da começa a trocadas entre destas interação. interação. os objetos. mensagens. 

Observe a seguir um exemplo de diagrama de sequência para cadastrar uma conta em um sistema de vendas online, analise  o caso de uso expandido: 

**1** <mark>O funcionário requisita ao sistema a criação de um novo usuário</mark> O funcionário seleciona o tipo de conta de usuário (conta de funcionário ou **2** usuário) **3** <mark>O funcionário fornece os dados do usuário</mark> **4** <mark>Sistema verifca os dados no banco de dados</mark> i 

**4** 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>71</mark>** 

**5** 

**6** <mark>Sistema confrma a criação da conta</mark> i 



- <mark>Nova conta de usuário é criada e gravada no Banco de Dados</mark> 

A partir do caso de uso, é necessário elaborar o diagrama de sequência utilizando os passos apresentados anteriormente. 

# **<mark>01</mark>** 

**Escolher o caso de uso** 

Caso de uso escolhido foi criar conta de usuário. 

# **<mark>02</mark>** 

###### **Objetos que fazem parte da interação** 

Funcionário, sistema e banco de dados. Note que o funcionário será responsável por iniciar o caso de uso, a interação será feita com o sistema que por sua vez precisará consultar o banco de dados para verificar e armazenar os dados. 

**<mark>03 04</mark>** 

###### **Objeto que começa a interação** 

Quem começa a interação é o funcionário. 

###### **Mensagens trocadas entre os objetos** 

Nesse passo, levamos em consideração o caso de uso, serão necessário uma mensagem de criação de nova conta, uma mensagem para selecionar o tipo de conta, uma vez que temos dois tipos (funcionário e usuário), mensagem para informar os dados do usuário, mensagem que irá verificar os dados junto ao banco de dados, uma mensagem informando que os dados estão ok (corretos), uma mensagem para criar o novo usuário, mensagem para gravar os dados no banco de dados e também uma mensagem de confirmação de que a conta foi criada. 

**<mark>05</mark>** 

###### **Sequência das mensagens** 

A sequência das mensagens será a seguinte: mensagem de criação de nova conta, mensagem para selecionar o tipo de conta, mensagem para informar os dados do usuário, mensagem que irá verificar os dados junto ao banco de dados, uma mensagem informando que os dados estão ok (corretos), uma mensagem para criar o novo usuário, mensagem para gravar os dados no banco de dados e também uma mensagem de confirmação de que a conta foi criada. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>72</mark>** 



Veja, agora, o diagrama de sequência de acordo com os passos determinados anteriormente. 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

No diagrama, observe  que a interação começa pelo ator Funcionário, que solicita a criação de uma nova conta (mensagem assíncrona). Após a criação de uma nova conta, é solicitada a escolha do tipo de conta, que pode ser de funcionário ou de usuário (mensagem assíncrona). Nesse exemplo, nosso objetivo foi a criação de uma nova conta de usuário. 

O próximo passo foi o preenchimento dos dados, que depende das regras de negócio (quais as informações são necessárias - mensagem assíncrona). Após esse preenchimento, os dados são verificados no banco de dados (mensagem síncrona), para checar se o usuário não existe ou tem alguma inconsistência no preenchimento. Vamos partir do princípio que está tudo correto e o banco de dados retorna que os dados estão ok (mensagem de retorno). 

Nesse momento, temos uma _self_ -f mensagem message (automensagem), pois o sistema receberá os dados e fará a formatação para que a conta seja posteriormente criada e registrada no banco de dados. Após essa formatação, é enviada uma mensagem síncrona para gravar os dados, já formatados, no banco de 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>73</mark>** 



dados. E, para finalizar, é enviada uma mensagem de retorno para confirmar que a conta foi criada com sucesso. 

- É importante reforçar que quando se fala em mensagem, estamos nos referindo a um método que irá realizar alguma função do sistema. 



O próximo passo seria, a partir do diagrama de sequência, começar a codificar os elementos (uma rotina que cria a conta, uma rotina que faz a verificação, uma rotina que faz os avisos), dando prosseguimento ao desenvolvimento. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>74</mark>** 



## **<mark>Finalizando</mark>** 

Nesta Unidade Curricular, você viu o que são e para que servem as metodologias de desenvolvimento de sistemas, bem como métodos ágeis, prototipagem, diagrama de classes, diagrama de objetos e diagrama de sequência. 

Conhecer diferentes metodologias de desenvolvimento e gestão de sistemas permite ao técnico em informática para internet auxiliar na escolha da abordagem mais adequada para o contexto específico de cada projeto. 

Diferentes metodologias oferecem diferentes ferramentas e práticas para abordar problemas e desafios no desenvolvimento de software. Se os membros da equipe estão familiarizados com várias abordagens, eles podem aplicar a metodologia ou combinar práticas de diferentes métodos para resolver problemas específicos de forma mais eficaz. 

O conhecimento sobre prototipagem é essencial para o técnico em informática para internet, pois permite testar e validar conceitos, funcionalidades e o design da interface antes de construir o produto final, bem como identificar e resolver problemas de usabilidade, alinhar as expectativas dos _stakeholders_ e obter feedback dos usuários de forma antecipada, reduzindo custos e evitando retrabalho na fase de desenvolvimento. 

O diagrama de classes fornece uma visão clara da estrutura do sistema, enquanto o diagrama de objetos mostra como as instâncias reais das classes interagem. O diagrama de sequência detalha o fluxo de controle e as interações ao longo do tempo. 

Em suma, a prototipação e os diagramas de classes, objetos e sequência são ferramentas indispensáveis para um desenvolvimento de software eficaz. Elas facilitam a compreensão e o planejamento do sistema, melhoram a comunicação 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>75</mark>** 



entre as partes envolvidas e ajudam a minimizar riscos e erros durante o processo de desenvolvimento. 

Investir na criação e análise desses artefatos pode resultar em um sistema mais robusto, eficiente e alinhado com as necessidades dos usuários e _stakeholders_ . 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>76</mark>** 



## **<mark>Referências</mark>** 

BECK, K. _et al_ . **Manifesto for Agile Software Development** . [2024]. Disponível em: <u><mark>https://agilemanifesto.org/.</mark></u> Acesso em: 7 jun. 2024. 

CICLO de vida iterativo e incremental. **Wiki IFSC do Câmpus São José** . 2006. Disponível em: <u><mark>https://wiki.sj.ifsc.edu.br/index.php/Ciclo_de_Vida_Iterativo_e_Incremental.</mark></u> Acesso em: 15 out. 2024. 

COHN, M. **User Stories Applied: For Agile Software Development** . Indianápolis: Addison-Wesley Professional, 2004. 

DENNIS, A.; WIXOM, B. H.; ROTH, R. M. **Análise e Projeto de Sistemas** . 5. ed. Rio de Janeiro: LTC, 2017. 

ENGINEERING Method Composer. **IBM** . 2021. Disponível em: <u><mark>https://www.ibm.com/docs/pt-br/engineering-lifecycle-management-suite/lifecycle-optimization-meth od-composer/7.6.0?topic=composer-overview-engineering-method.</mark></u> Acesso em: 6 jun. 2024. 

FESSENDEN, T. Aesthetic and Minimalist Design (Usability Heuristic #8). **NN Group** , 2021. Disponível em: <u><mark>https://www.nngroup.com/articles/aesthetic-minimalist-design/.</mark></u> Acesso em: 21 jun. 2024. 

FOWLER, M. Sequence Diagrams. _In_ : FOWLER, M. UML **Distilled** : a brief guide to the stan-dard object modeling language. 3. ed. Indianápolis: Addison-Wesley Professional, 2003. 

FREITAS, D. **Projeto de Interface do Usuário** – Prototipagem. IFSC Rio Grande do Norte. 2015. Disponível em: 

<u><mark>https://docente.ifrn.edu.br/daniellefreitas/disciplinas/projeto-de-interfaces-g1/arquivos/prototipo.pdf.</mark></u> Acesso em: 15 out. 2024. 

GALITZ, W. O. **The essential guide to user interface design** : an introduction to GUI design principles and techniques. 3. ed. Indianápolis: Wiley Pub, 2007. 

GAMBAROTTO, F. L.; PADILHA, A. M. Atendendo à KPA requisitos do CMM através do RUP e ferramentas rational. **Revista Terra & Cultura** : Cadernos de Ensino e Pesquisa, v. 20, n. 39, p. 145–154, abr. 2020. 

GOTHELF, J.; SEIDEN, J. **Lean UX** : Applying Lean Principles to Improve User Experience. Sebastopol: O’Reilly Media, Inc., 2013. 

KRAUSE, R. Maintain Consistency and Adhere to Standards (Usability Heuristic #4). **NN Group** , 2021. Disponível em: <u><mark>https://www.nngroup.com/articles/consistency-and-standards/.</mark></u> Acesso em: 20 jun. 2024. 

LACERDA, T. C.; NUNES, J. V.; VON WANGENHEIM, C. G. **Customização de Heurísticas de Usabilidade para Celulares** . Encontro da Qualidade e Produtividade em Software-EQPS. 2020. Disponível em: 

<u><mark>https://softwarequalitygroup.paginas.ufsc.br/files/2020/03/Customizando-Heuristicas-de-Usabilidad e-para-Celulares_EQPS2013_vf.pdf.</mark></u> Acesso em: 15 out. 2024. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>77</mark>** 



LEDUR, C. L. **Análise e projeto de sistemas** . Porto Alegre: Grupo A, 2018. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9788595021792/.</mark></u> Acesso em: 24 abr. 2024. 

NIELSEN, J. 10 Usability Heuristics for User Interface Design. **NN Group** , 2024. Disponível em: <u><mark>https://www.nngroup.com/articles/ten-usability-heuristics/.</mark></u> Acesso em: 24 maio. 2024. 

NIELSEN, J. Enhancing the explanatory power of usability heuristics. _In_ : CONFERENCE ON HUMAN FACTORS IN COMPUTING SYSTEMS. 1., 1994. **Anais** […]. Nova York: Association for Computing Machinery, 1994. Disponível em: <u><mark>https://dl.acm.org/doi/10.1145/191666.191729.</mark></u> Acesso em: 24 maio. 2024 

PRESSMAN, R. S. _et al_ . **Engenharia de software** . 9. ed. Porto Alegre: AMGH, 2021. 

RIES, E. **A startup enxuta** : como os empreendedores atuais utilizam a inovação contínua para criar empresas extremamente bem-sucedidas. São Paulo: Leya, 2012. 

SARMA, M.; KUNDU, D.; MALL, R. Automatic Test Case Generation from UML Sequence Diagram. _In_ : INTERNATIONAL CONFERENCE ON ADVANCED COMPUTING AND COMMU-NICATIONS. 15., 2007. **Anais** […]. Washington: IEEE, 2008. p. 60-67. 

SCHAEFERS, K.; LICHTENSTEIN, S. **Quant-UX** . [2024]. Disponível em: <u><mark>https://www.quant-ux.com/></mark></u> . Acesso em: 15 maio. 2024. 

SOMMERVILLE, I. **Engenharia de Software** . 9. ed. São Paulo: Pearson Universidades, 2011. SUTHERLAND, J.; SCHWABER, K. **O guia definitivo para o Scrum** : as regras do jogo. 2020. Disponível em: <u><mark>https://scrumguides.org/docs/scrumguide/v2020/2020-Scrum-Guide-PortugueseBR-3.0.pdf.</mark></u> Acesso em: 7 jun. 2024. 

**<mark>PROJETO DE SISTEMAS -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>78</mark>** 





