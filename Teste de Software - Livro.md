**TESTE DE SOFTWARE CURSO TÉCNICO EM INFORMÁTICA PARA INTERNET** 





## **<mark>CRÉDITOS</mark>** 

**Equipe IFSC - Santa Catarina Professor** 

Underléa Cabreira Correa 

Raquel Nitsche dos Santos 

**Equipe Designa Design Instrucional Coordenação de Projeto** 

Cíntia Costa 

Ester Konig 

**Coordenação Design Instrucional** Emily Mercuri 

**Design Instrucional** 

Claudete Maria Cossa 

**Design Gráfico** 

Wandrey Matheus 

**Revisão ortográfica** 

Priscila Verçosa 

**Este trabalho está licenciado sob CC BY-NC 4.0** 



**TESTE DE SOFTWARE -** Curso Técnico em Informática para Internet 



## **<mark>Ficha catalográf</mark> i** **<mark>ca</mark>** 

**TESTE DE SOFTWARE - Curso Técnico em Informática para Internet** 



## **<mark>Apresentação</mark>** 

### <mark>Bem -vindo(a)</mark> 

Olá, estudante! Esta unidade curricular tem por objetivo oferecer conhecimento básico fundamental sobre a área de teste para estudantes em processo formativo na área de desenvolvimento de software. 

Ao finalizar com êxito esta unidade curricular, você será capaz de compreender a abrangência de todas as etapas que envolvem o processo de Teste de Software, podendo criar e escrever testes básicos de unidades e de sistemas. 

Bons estudos! 

### <mark>Objetivos</mark> 

- Planejar, projetar e executar Testes de Software. 

- Preparar o estudante para a aplicação de testes de software no desenvolvimento de sistemas, evidenciando critérios para a melhoria na qualidade da atividade de desenvolvimento. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **<mark>SUMÁRIO</mark>** 



|O que é Teste de Software?|**3**|
|---|---|
|Por que investir em teste?|**6**|
|Quando devemos começar os testes de software?|**8**|
|Níveis de testes de software|**22**|
|Elaborando os testes de software|**30**|
|Desenvolvendo software orientado a teste|**41**|
|Relatórios de defeitos|**52**|
|Finalizando|**54**|



**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



## **O que é Teste de Software?** 

Os softwares estão presentes em praticamente todos os aspectos da vida cotidiana, desde utensílios domésticos até atividades profissionais, abrangendo diversas áreas, como saúde, agricultura, transporte, segurança e educação. A maior parte da informação utilizada pela humanidade está armazenada digitalmente, o que indica uma crescente dependência das tecnologias digitais (Conselho Nacional de Educação, 2022). 

**A maioria das pessoas já teve experiência com software que não funcionou como esperado. Um software que não funciona corretamente pode causar muitos problemas, inclusive perda de dinheiro, tempo ou reputação comercial e, em casos extremos, até mesmo lesões ou morte. O Teste de Software avalia a qualidade do software e ajuda a reduzir o risco de falha do software em operação. (International Software Testing Qualifications Board, 2023, p. 14.)** 

Pressman (2021) considera que a qualidade de software é resultado de uma gestão eficaz ao longo do processo de desenvolvimento, assegurando o suporte necessário para a criação de um produto que gere valor tanto aos usuários finais quanto à equipe que o produziu. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**3** 



**A intenção do Teste de Software é reduzir a probabilidade de ocorrência de falhas quando o sistema atingir a fase de produção, ou seja, quando o software é entregue para ser utilizado pelo usuário final.** 

O Teste de Software não é apenas uma atividade técnica. Fazer teste é muito mais do que executar um passo a passo de atividades que validam uma funcionalidade do sistema. Testar é um processo que visa executar o software em desenvolvimento de maneira controlada, com o objetivo de avaliar o seu comportamento de acordo com o que foi especificado na etapa de definição e análise de requisitos do processo de desenvolvimento do software (Delamaro; Maldonado, 2007). 



**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**4** 



Segundo Moreira Filho e Rios (2023), testar é verificar se o software está fazendo o que deveria fazer de acordo com seus requisitos e se não está fazendo o que não deveria fazer. Myers (1979) define que testar é o processo de executar um programa ou sistema com a intenção de encontrar defeitos. 

Dessa forma, testamos porque sabemos que erros, defeitos e falhas fazem parte do processo e estão presentes durante todas as fases de elaboração e concepção de um sistema de software. Não existe software sem defeito, o que pode existir é um defeito de software que não foi encontrado. 

**Deu bug?** 

**<mark>Mas o que são defeitos?</mark>** 

Para entender a ideia de defeito, primeiro você precisa conhecer a diferença entre defeito, erro e falha (veja a figura a seguir). De acordo com Syllabus, material-base para obtenção da Certificação Tester Foundation Level (ISTQB - International Software Testing Qualifications Board, 2023), erro pode ser definido como uma ação humana que produz um resultado incorreto. E ele pode ser causado por fatores como pressão, complexidade, cansaço e falta de treinamento. 

**Erros conduzem diretamente à injeção de defeitos nos artefatos (código-fonte ou documentos), ou seja, o defeito, é o resultado do erro humano. Quando uma pessoa comete um erro, isso pode introduzir um defeito no software, como um bug no código, um problema em uma especificação ou uma inconsistência em um documento.** 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**5** 





Figura - Diferença entre Erro, Defeito e Falha 

Fonte: Devmedia (2025, on-line). 

A falha acontece quando o defeito no software é executado e o sistema não faz o que deveria ou faz algo errado. Por 

exemplo, uma falha pode ocorrer se um botão de "Salvar" não funcionar corretamente porque o código que o controla está com um defeito. 

###### **Cyberpedia** 

**Depurar:** significa descobrir e corrigir defeitos no código. 

Para diminuir as chances de ocorrência de 

falhas, executamos atividade de 

**depuração** . Essa depuração é feita sempre com base nos requisitos do sistema, isto é, no conjunto de definições que explicam as funcionalidades dos sistemas e as suas necessidades de caráter técnico. A seguir, veja como os testes de software são essenciais para garantir a qualidade e um bom funcionamento do sistema. 

## **Por que investir em teste?** 

É praticamente impossível que uma empresa consiga eliminar totalmente os erros e defeitos nos seus processos produtivos (Zanin _et al_ ., 2018). Testamos para verificar se o software está funcionando conforme esperado, mas sabemos que o fato de não encontrarmos um defeito, não indica que esse defeito não exista. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**6** 



**Sabendo que é praticamente impossível eliminar todos os tipos de defeitos e possíveis falhas do software, porque ainda assim temos bons motivos para investir em Teste de Software?** 

A experiência histórica do desenvolvimento de software nos ensina que o custo da falha é muito alto, a ausência de teste aumenta o risco de falhas e as falhas têm como consequência a perda de receita das empresas comprometendo a confiabilidade e até existência dos sistemas. 

Como você poderá acompanhar adiante, grande parte dos defeitos podem ser encontrados e eliminados já nas primeiras etapas de desenvolvimento do software. Assim, mesmo não sendo possível encontrar todos os defeitos, a atividade de teste quando corretamente implementada: 



<!-- Start of picture text -->
1 Reduz até 70% o índice de retrabalho de correção<br>de falhas do sistema em produção.<br>Reduz em 50% o tempo de homologação de uma<br>2<br>nova versão.<br>Aumenta em 90% o índice de falhas detectadas<br>3<br>antes da etapa de produção.<br>Diminui em 95% as interrupções inesperadas do<br>4<br>sistema em produção.<br><!-- End of picture text -->

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**7** 





<!-- Start of picture text -->
5 Diminui o custo f i nal do projeto.<br>6 Aumenta a qualidade dos sistemas de software.<br><!-- End of picture text -->

Portanto, embora seja praticamente impossível eliminar todos os defeitos, os testes de software desempenham um importante papel na melhoria da qualidade do sistema em desenvolvimento. 

Você já percebeu a importância dos testes de software, mas quando eles devem ser feitos? É o que verá a seguir. 

## **Quando devemos começar os testes de software?** 

É recomendado que o processo de teste inicie acompanhado do processo de desenvolvimento de software. Quanto mais cedo se iniciam as atividades de teste, mais “barato” fica o custo do defeito encontrado durante o processo. 

Myers (1979), ao tratar do custo da propagação do defeito, argumenta que quanto mais tarde os erros são identificados, maior é o custo de sua correção. Myers (1979) aplica a chamada “regra de 10”, segundo a qual os custos de correção de um erro aumentam dez vezes a cada fase em que o erro permanece sem ser identificado. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**8** 





O autor Myers demonstra que o custo do defeito pode ser equivalente a $ 1 se encontrado na fase de requisitos, $ 10 se encontrado na fase de análise, $ 100 se encontrado durante a codificação do sistema, $ 1.000 se encontrado na fase de Teste de Software e $ 10.000 se encontrado em fase de produção. 

Portanto, testar nas fases iniciais, sai mais barato do que nas fases mais tardias do processo de desenvolvimento (Bartié, 2002). Confira na figura a seguir. 



Figura - Custo da Propagação do Defeito: Regra 10 de Myers Fonte: Bartié (2002, p. 31). 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**9** 



Para prevenir a ocorrência de erros na produção, é recomendado realizar atividades de verificação e validação ao longo do processo de desenvolvimento de software. As atividades de **verificação** e **validação** estão associadas ao processo de garantia da qualidade de software. De acordo com Bartié (2002), o processo de qualidade de software é decomposto em fases que se organizam em formato de U, evidenciando que algumas atividades do processo de desenvolvimento de software estão relacionadas aos testes de verificação e outras aos testes de validação, como mostra a figura a seguir. 



Figura - Modelo de processo de qualidade de software em "U" 

Fonte: Bartié (2002, p. 36). 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**10** 



Desta forma, as atividades de verificação são realizadas, de maneira geral, com base na documentação do software, esta documentação pode incluir documentos como a especificação do modelo de negócios, a especificação de requisitos, a análise e modelagem e o código-fonte, como pode-se observar na figura anterior. De acordo com Bartié (2002), os testes de verificação podem ser entendidos como um processo de auditoria e avaliação dos documentos gerados durante todas as fases do processo de engenharia de software. 

###### **Exemplos de atividades verificação: revisões de documentos de requisitos e inspeções de código.** 

A validação está mais relacionada ao produto final. De acordo com Bartié (2002), o objetivo dos testes de validação é avaliar a conformidade do software desenvolvido com os requisitos e especificações elaboradas nas etapas iniciais do projeto. Para isso, deve-se avaliar se o sistema atende aos requisitos especificados por meio de testes funcionais e estruturais, classificados como teste caixa preta e teste caixa branca, respectivamente. 

###### **1.** 



###### **<mark>Testes de Caixa Branca</mark>** 

São avaliadas características internas do sistema, como linhas de código, validando as unidades e suas integrações. 

###### **<mark>Testes de Caixa Preta</mark>** 

<mark>Avaliam as funções no nível de sistema e no nível de aceite do sistema.</mark> 



###### **2.** 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**11** 



Alguns exemplos de atividades de validação são: execução de testes funcionais, testes de aceitação pelo usuário, testes unitários e testes de integração. 





**<mark>Teste = Verif</mark> i** **<mark>cação + Validação</mark>** <mark>. (Bartié, 2002, p. 37).</mark> 





Desta forma, para apoiar o processo de desenvolvimento de software orientado a teste, você pode seguir o que sugere o Modelo V (validação e verificação), apresentado na figura a seguir. O objetivo desse modelo é determinar que para cada etapa do processo de desenvolvimento de software, deve existir uma atividade de teste correspondente, contemplando, assim, artefatos das atividades de verificação e validação. 



Figura - Correspondência entre as atividades de desenvolvimento e níveis de testes - Modelo V Fonte: Adaptada de Ammann e Offutt (2017, p. 23). 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**12** 



Observe na figura anterior que existe uma atividade de teste correspondente para cada atividade de desenvolvimento. Enquanto no ciclo de vida do desenvolvimento do software o time de desenvolvimento concentra suas atividades no fazer, o ciclo de vida do teste tem atividades correspondentes com o objetivo de verificar ou “checar” validando as atividades programadas, portanto, o desenvolvimento "faz", o teste "checa". 

Cada nível de teste tem um objetivo específico e, por isso, a análise e o planejamento dos testes devem iniciar junto ou próximo ao momento em que acontece a especificação de requisitos. Cada nível de teste produz um ou mais insumos, o termo utilizado para designar os insumos produzidos em cada nível é 

###### **Cyberpedia** 

**Testware:** refere-se ao conjunto de todos os artefatos produzidos ou utilizados durante o processo de teste de software. 

**Testware** . 

Esses artefatos são criados para planejar, executar e gerenciar as atividades de teste, além de documentar os resultados obtidos. Assim como o software é o produto final do processo de desenvolvimento, o Testware é considerado o produto do processo de teste. 



**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**13** 



Desta forma, o recomendado é que o ciclo de vida dos testes se inicie ao mesmo tempo que o ciclo de vida do desenvolvimento. Os testadores devem se envolver na revisão dos documentos de requisitos o mais cedo possível, utilizando as primeiras versões disponíveis ao longo do ciclo de desenvolvimento. Deve existir um projeto para os testes e um projeto para o desenvolvimento e uma equipe formalmente definida para realizar os testes. 

A seguir, você poderá explorar as etapas do processo de teste, desde a definição inicial até a entrega da documentação, compreendendo como cada fase contribui para garantir a qualidade e a eficácia dos testes de software. 

### **<mark>Etapas do processo de teste</mark>** 

<mark>O ciclo de vida do processo de teste é composto por seis diferentes etapas, que são:</mark> 

# **<mark>01</mark>** 

###### **<mark>Procedimentos iniciais</mark>** 

Etapa em que são feitos os estudos dos requisitos, um esboço do processo de teste e uma assinatura do acordo de nível de serviço entre as áreas de teste, de desenvolvimento e de usuários. 

# **<mark>02</mark>** 

###### **<mark>Planejamento</mark>** 

Etapa em que são definidas estratégia de testes, plano de testes e análise de riscos. 

**<mark>03</mark>** 

###### **<mark>Preparação</mark>** 

Nessa etapa, nos envolvemos com a definição do ambiente de testes (pessoas, ferramentas de software, hardware, equipamentos, treinamento etc.). 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**14** 



# **<mark>04</mark>** 

###### **<mark>Especif</mark> i** **<mark>cação</mark>** 

A função desta etapa é elaborar e revisar os casos, roteiros e scripts de Teste. 

# **<mark>05</mark>** 

###### **<mark>Execução</mark>** 

<mark>Aqui é feita a execução dos testes e registro dos resultados.</mark> 

# **<mark>06</mark>** 

###### **<mark>Entrega</mark>** 

É a etapa final com a entrega da documentação e dos registros de melhoria do processo. 

<mark>Observe as seis etapas na f</mark> i <mark>gura a seguir.</mark> 

**Planejar Testes Preparar Testes Projetar Testes Executar Testes / Gerenciar Testes Analisar Testes** 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**15** 



Na fase de **Especificação de Testes** , existe a atividade que orienta a criação dos testes. Essa fase envolve o estudo das funcionalidades que compõem os níveis de unidade, integração e sistema como um todo. A partir das funcionalidades definidas nos casos de uso ou de diagrama de classes do sistema, serão listadas as situações ou cenários de teste que derivaram os casos de teste do sistema. 

Vale lembrar que os casos de teste não saem da nossa cabeça, existem métodos e técnicas que orientarão a construção desses **_testware_** . Mas, antes de especificar os testes, é preciso definir quais partes dos softwares serão testadas. Isso será feito na fase de planejamento logo a seguir. 

###### **Cyberpedia** 

**Testware:** é um software que é produzido durante o processo de Teste de Software, com o objetivo de avaliar e verificar se o software está funcionando corretamente. 

### **<mark>Planejamento de Teste de Software</mark>** 

A primeira etapa do processo de teste consiste em definir o planejamento das atividades e coberturas de teste que serão executadas no software que será testado. O resultado desta etapa de planejamento será a construção de um documento chamado de **Plano de Teste** , em que serão definidos os objetivos do teste, o escopo, bem como as atividades que compõem todo o processo de teste, como por exemplo as abordagens do teste e o ambiente do teste. 





Um bom plano de testes é fundamental para um projeto de software bem-sucedido. Na ausência de um bom plano, é altamente improvável que o nível desejado de testes de software seja realizado dentro do prazo estipulado e sem o uso excessivo de recursos (mão de obra e dinheiro). Além disso, na falta de um bom plano, é muito provável que seja entregue um produto de baixa qualidade, com alto custo e com atraso no prazo de entrega. (Naik; Tripathy, 2011, p. 355, tradução livre) 





**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**16** 



De acordo com o International Software Testing Qualifications Board (2023), o conteúdo típico de um plano de teste inclui: 

**<mark>Níveis de teste. Técnicas de teste. Produtos de teste. Critérios de entrada e de saída. Requisitos que serão testados. Estratégias de testes.</mark> Pessoas e suas respectivas responsabilidades. Ambiente e ferramentas necessárias para a execução do teste.** 

Deve-se considerar também as atividades de identificação, análise de riscos, estimativas e estratégia de teste que serão realizadas no software. É preciso levar em conta e definir as restrições existentes para que se consiga executar o teste. 

A seguir, você vai conhecer um exemplo de plano de testes para um sistema e-commerce. 

### **Exemplo de plano de teste para um sistema e-commerce** 

Para exemplificar, agora você conhecerá um exemplo que identifica a relação de etapas básicas que deve conter um plano de teste. Observe que na introdução, devemos descrever qual produto será testado. Em seguida, temos de delimitar o escopo do teste, descrevendo tudo o que está dentro do escopo do plano de teste e tudo aquilo que está fora do escopo. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**17** 



Na etapa de definir o método, é preciso determinar quais serão as áreas de cobertura que o plano de teste pretende cobrir bem como as técnicas que serão aplicadas. Em seguida, é necessário definir o ambiente de teste e, neste caso, vamos discriminar quais recursos de hardware, software, e peopleware serão necessários para realização dos testes. 



Por fim, temos de identificar e avaliar os riscos que poderão impossibilitar a criação ou execução dos testes, criar o cronograma de execução das atividades e especificar os artefatos de entrega. 

<mark>Para compreender essa ideia na prática, acompanhe o exemplo a seguir.</mark> 

##### **<mark>Introdução</mark>** 

O software a ser testado é um sistema de e-commerce desenvolvido para permitir a venda de produtos on-line, possibilitando que usuários finais naveguem entre produtos, visualizem seus detalhes, adicionem itens ao carrinho de compras e finalizem pedidos com pagamento via cartão de crédito e boleto. 

**O e-commerce é um sistema Web projetado para ser responsivo e acessível nos navegadores Google Chrome e Firefox, podendo ser acessado via computadores ou smartphones, sendo compatível com o sistema operacional Windows e Android.** 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**18** 



# **<mark>01</mark>** 

###### **<mark>Escopo</mark>** 

Devem ser testados os seguintes requisitos no sistema e-commerce: registro de usuário, login, logout, busca de produtos, navegação em diferentes produtos, exibição dos detalhes dos produtos e adição ao carrinho de compras. 

# **<mark>02</mark>** 

###### **<mark>Fora do escopo</mark>** 

O pagamento não deve ser testado, pois a funcionalidade encontra-se em desenvolvimento. 

##### **<mark>Método de teste</mark>** 

Confira um exemplo de plano de teste para um sistema e-commerce, com nível de teste e teste caixa preta como técnica de teste. 

**<mark>01 Nível de Teste</mark>** 

###### **<mark>02 Técnica de Teste</mark>** 

Realizar teste de sistema, simulando o uso do sistema por um usuário real. 

Devem ser realizados testes utilizando a técnica caixa preta para as funcionalidades descritas no escopo deste documento. 

##### **<mark>Recursos necessários</mark>** 

<mark>Os recursos necessários são:</mark> 

#### **01 Recursos Humanos** 

**02** 

###### **Recursos Computacionais** 

Para o planejamento, a execução e a documentação dos testes serão necessários um gerente de teste e dois testadores. 

Especifica os recursos computacionais necessários para a realização dos testes, tanto de hardware quanto de software. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**19** 



<mark>Observe o quadro a seguir.</mark> 

|**SOFTWARE**|**DESCRIÇÃO**|
|---|---|
|**Sistema Operacional**<br>**Windows**|Windows 11 (ou última versão estável)|
|**Selenium**|Selenium (última versão estável) para automação de<br>testes de interface|
|**Google Chrome**|Versão 130 (ou última versão estável)|
|**Firefox Browser**|Versão 128 (ou última versão estável)|
|**Android**|Para o smartphone, instalado na versão 13 (ou última<br>versão estável)|
|**HARDWARE**|**DESCRIÇÃO**|
|**Computador (2**<br>**unidades)**|Processador Intel Core i5, com 8 GB de memória RAM,<br>armazenamento de SSD 256 GB|
|**Smartphone**|Motorola Moto G Power com Android (ou outro<br>smartphone popular com Android)|



**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**20** 



##### **<mark>Riscos e restrições</mark>** 

O maior risco identificado é o desenvolvimento atrasar e restar pouco tempo para os testes. 

|**TAREFA**|**MEMBRO**<br>**ESFORÇO ESTIMADO (h)**|
|---|---|
|Elaboração do plano de<br>testes|Testador<br>30|
|Elaboração dos casos de testes||
|e configuração do ambiental|Testador<br>60|
|para o teste||
|Execução dos testes e<br>elaboração do relatório de<br>defeitos|Testador<br>60|
|Reteste|Testador<br>10|
|Acompanhamento do projeto|Gerente de testes<br>30|
||**TOTAL**<br>**190h**|



##### **<mark>Produtos gerados (Testware)</mark>** 

<mark>Conf</mark> i <mark>ra a lista de artefatos gerados antes, durante e após o processo de teste:</mark> 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**21** 





<!-- Start of picture text -->
Antes<br>Casos de teste.<br>Durante<br>Dados de teste.<br>Após<br>Relatório com os resultados dos<br>testes e relatório de defeitos.<br><!-- End of picture text -->

Não é possível testar o software inteiro. No entanto, você precisa estabelecer uma estratégia de teste que ofereça uma cobertura que assegure um nível de qualidade mínimo aceitável. 

Na sequência, você poderá compreender como identificar os níveis em que um software pode ser testado. 

## **Níveis de testes de software** 



<!-- Start of picture text -->
1 2<br>Unidade. Integração.<br>3 4<br>Sistema. Aceitação.<br><!-- End of picture text -->

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**22** 



Quanto mais cedo se iniciar o processo de teste, maiores serão as chances de mitigar o erro. Glenford Myers no seu livro _The art of Software Testing_ , de 1979, demonstra que: 

**Testes no nível da unidade (testes unitários)** podem remover entre 30% e 50% dos defeitos dos softwares. 

**Testes no nível do sistema** podem remover entre 30% e 50% dos defeitos que sobraram. 

Mesmo assim, os testes **de sistema** podem ir para o nível de produção (teste de aceitação) ainda com 49% de defeitos. 

**Revisões de código** podem ainda reduzir entre 20% e 30% desses defeitos. 

Segundo a área de Auditoria de Qualidade Interna, a QIA ( _Qualified Internal Auditor_ ), 36% dos erros nos softwares são provenientes de codificação e 64% dos erros de desenho e análise. A maior parte dos erros está nas fases em que os corrigir custa muito menos. 



Portanto, quanto antes iniciarmos os testes, maior será a cobertura de qualidade que oferecemos ao software. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**23** 



A seguir, veja detalhes dos quatro níveis que você pode escolher para criar e executar os testes. 



**Testes no nível da unidade** 

Vão testar o comportamento da classe e seus respectivos métodos. O objetivo é garantir que os componentes de código atendam às especificações funcionais e de arquitetura da classe. Esses testes são os mais elementares e básicos, criados pelo gerente de qualidade, mas executados pelo próprio desenvolvedor do sistema. São os primeiros testes que podemos fazer em um software. 

**<mark>Testes de Integração</mark>** 

No segundo nível, aparecem os testes de integração, ou testes de serviços, que verificam uma funcionalidade ou transação completa de um sistema. Nesse nível, o objetivo é verificar e validar o comportamento da relação de duas ou mais classes ou o comportamento do sistema com outras partes do sistema. Essa atividade pode ser realizada tanto pelo desenvolvedor quanto pelo testador do sistema. 

**<mark>Testes de Sistema</mark>** 

No nível 3, temos os testes de sistema, também chamados de testes de interface com o usuário. Eles simulam, da forma mais fiel possível, uma sessão de uso do sistema por um usuário real. O objetivo desse tipo de teste é validar e verificar o comportamento do sistema de uma perspectiva mais macro. Essa tarefa é realizada pelo testador, e a interação deixa de ser diretamente com o código e passa a ser exclusivamente com telas, botões, links etc. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>24</mark>** 



No último nível, temos os testes de aceitação. Aqui o sistema já tem suas funções desenvolvidas e, portanto, os testes estão para passarem pela fase de **<mark>Testes de Aceitação</mark>** homologação dos usuários. Nessa fase, o ambiente não é mais o de teste, e sim o ambiente do próprio usuário, ou o mais próximo possível. 

Tanto os testes em nível de unidade, quanto os em nível de integração são classificados como sendo do tipo **caixa branca** . Essa denominação se dá pelo fato de estarmos trabalhando diretamente com o teste do código do sistema. Já os testes realizados no nível de sistema e de aceitação são chamados de teste **caixa preta** , pois a função é testar o sistema a partir de suas interfaces. 

Depois de definir **onde** vamos testar o software, isso é, quais serão as dimensões que a atividade de teste será realizada, será necessário determinar **o que** vamos testar? Nesta dimensão temos a sigla FURBPS como orientação dos tipos de teste que podem ser definidos. 



<!-- Start of picture text -->
F U R<br>Funcionalidade Usabilidade Reliable (Conf i abilidade)<br><!-- End of picture text -->



<!-- Start of picture text -->
P S<br>Performance (Desempenho) Suportabilidade<br><!-- End of picture text -->

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**25** 



<mark>Para testar a</mark> **<mark>funcionalidade</mark>** <mark>do sistema, são utilizados os seguintes tipos de testes:</mark> 

**<mark>01</mark>** 

###### **<mark>De função</mark>** 

Têm como foco a função do elemento a ser testado. 

###### **<mark>02 De regressão</mark>** 

Têm o objetivo de verificar se as funcionalidades previamente implementadas foram afetadas ou continuam funcionando. 

###### **<mark>03 De volume</mark>** 

Submetem aplicação ao volume definido nos seus requisitos. 

###### **<mark>04 De segurança</mark>** 

Buscam garantir que os dados (ou sistema) possam ser acessados apenas por autorizados. 

<mark>Os testes de</mark> **<mark>usabilidade podem ser:</mark>** 



<!-- Start of picture text -->
1.<br><!-- End of picture text -->

###### **<mark>Testes de interface</mark>** 

Verificam a interação do usuário com o aplicativo, garantindo acesso à navegação apropriado, verificam a utilização dos padrões de interface da organização. 



<!-- Start of picture text -->
2.<br><!-- End of picture text -->

###### **<mark>Testes de usabilidade</mark>** 

Estarão orientados mais à verificação e validação da ênfase ao usuário e aos aspectos de uso amigável, como, por exemplo, a existência de ajuda on-line e contextual, assistentes e agentes de apoio, documentação do usuário, material de treinamento etc. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**26** 



<mark>Já dentro da</mark> **<mark>confabilidade, os testes são:</mark> i** 

# **<mark>01</mark>** 

###### **<mark>Testes de integridade (robustez)</mark>** 

Verificam a resistência a falhas e a compatibilidade técnica em relação à linguagem, sintaxe e utilização de recursos. 

# **<mark>02</mark>** 

###### **<mark>Testes de estresse</mark>** 

Têm por objetivo verificar qual é a resposta do sistema em condições anormais. Isto é, com uma carga de trabalho maior do que a normalmente esperada. O objetivo aqui é avaliar se o sistema, mesmo com um alto nível de acessos, ainda assim apresenta hardware suficiente para responder e atender às requisições dos usuários, sem ficar fora do ar. 

**<mark>03</mark>** 

###### **<mark>Testes de estrutura</mark>** 

Irão avaliar o sistema quanto ao design e formação. Esse tipo de teste pode ser realizado, por exemplo, em aplicativos web, visando garantir que todos os links estejam conectados; que o conteúdo apropriado seja exibido quando um link é oferecido; e que não haja conteúdo órfão, isto é, links que conduzem a páginas não existentes. 

**<mark>04</mark>** 

###### **<mark>Testes de fumaça</mark>** 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**27** 



<mark>Conf</mark> i <mark>ra, agora, os testes de</mark> **<mark>desempenho</mark>** <mark>:</mark> 

###### **<mark>01 Testes de</mark>** **_<mark>benchmark</mark>_** 

São aqueles em que se pode comparar o desempenho de um item de teste (novo ou desconhecido) a um sistema e uma carga de trabalho de referência conhecidos. 

###### **<mark>02 Testes de carga</mark>** 

São usados para validar e avaliar a aceitabilidade dos limites operacionais de um sistema de acordo com cargas de trabalho variáveis, enquanto o sistema em teste permanece constante. 

**<mark>03</mark>** 

###### **Testes de contenção para determinar o perfil de desempenho do sistema** 

Podem ser executados para verificar se os itens de teste são capazes lidar de forma aceitável com as demandas de vários atores no mesmo recurso (registro de dados, memória etc.). 

Por último, temos os testes que irão verificar a compatibilidade do sistema com o ambiente de produção, os testes de **suportabilidade** , veja quais são eles: 

#### **<mark>01</mark> Testes de configuração** 

#### **<mark>02</mark>** 

###### **Testes de instalação** 

Visam garantir que o item de teste funcione conforme o esperado em diferentes configurações de hardware ou software. 

Destinados a garantir que o item de teste seja instalado conforme o esperado em diferentes configurações de hardware e/ou software sob diferentes condições. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**28** 



Outra dimensão necessária para criação de teste é definir quais técnicas de teste serão usadas. A **técnica de teste** é uma forma estruturada de identificar o que você precisa testar no software. Trata-se de um passo a passo que, quando seguido corretamente, auxilia a descobrir quais são os testes que precisam ser executados. O passo a passo é um método, um algoritmo que precisa ser seguido. 

As técnicas de teste podem ser estruturais ou funcionais. Quando queremos avaliar o desempenho, os níveis de execução e recuperabilidade do sistema, a conformidade com padrões e segurança, escolhemos técnicas do tipo estruturais. Mas no caso de ter como objetivo a verificação dos requisitos do sistema, isto é, as funcionalidades a que o sistema deve atender, optaremos por técnicas de teste do tipo funcionais. 

As técnicas funcionais estão relacionadas aos requisitos funcionais da aplicação e se envolveram com os casos de uso que serão derivados para criação de casos de teste. Nesta unidade curricular, nosso foco se apoia no desenvolvimento de técnicas do tipo funcional, considerando que é um curso de desenvolvimento de sistema, por isso, optamos por limitar o escopo de elaboração do processo de teste dentro do nível de teste de unidade. 



Muito embora todo esse conhecimento possa ser aplicado ao nível de teste de integração e sistema, nossos exemplos estarão sempre voltados para o escopo do teste de unidade, pois saber desenvolver testes unitários é cada vez mais uma habilidade desejada e requisitada para quem escreve código. 

A seguir, você vai mergulhar ainda mais na elaboração dos testes de software, siga em frente! 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**29** 



## **Elaborando os testes de software** 

Agora, aprofundaremos o nosso conhecimento sobre a etapa de elaboração dos testes de software. Não temos a pretensão de esgotar o assunto, mas de oferecer uma base para a compreensão dos passos necessários para a criação de um teste de unidade. Esse conhecimento poderá ser aplicado aos outros níveis de teste, mas nossos exemplos estarão centrados no primeiro nível de cobertura de teste, que é quando o programador de sistemas participa mais. 



<!-- Start of picture text -->
Precondições 1. 2. Entradas<br>Ações (quando  3. 4. Resultados<br>aplicável) esperados<br>Pós-condições 5.<br><!-- End of picture text -->

Segundo o ISTBQ, os casos de teste devem ser desenvolvidos tendo como base **uma condição de teste** . Esses casos podem ser do tipo baixo nível, nos quais os valores de entrada serão explícitos, ou podem ser do tipo de caso de teste de alto nível, em que o valor de entrada dos dados são genéricos ou implícitos. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**30** 





Para chegar à criação do caso de teste, o primeiro passo, depois de identificar o nível de teste, é identificar as funcionalidades que participam do nível do teste. 

Por exemplo, se estivermos planejando testes para o nível de unidade, vamos buscar as funcionalidades existentes dentro de cada classe do diagrama de classe. Se o nível de teste for de integração, então, vamos olhar para as funcionalidades e os relacionamentos de dependência entre as classes, já se estamos no nível de teste de sistema, vamos buscar por requisitos e diagramas que se relacionam às funções de uma interface com as demais partes do sistema. 

**Claro, você já deve saber o que é uma funcionalidade, mas, mesmo assim, na atividade de teste, precisamos definir que funcionalidade é qualquer função ou situação que pode ser testada em qualquer nível do software (i.e. no nível de unidade, integração, sistema, ou aceitação). As funcionalidades são mais abstratas do que o caso de teste, mas servem como ponto de partida para a escrita dos casos de teste. A funcionalidade apenas representa uma ideia do que pode ser testado.** 

As funcionalidades normalmente descrevem condições de teste. Então, precisamos ir até a lista de requisitos dos sistemas, ou ao diagrama de casos de uso, ou mesmo ao diagrama de unidades de classe, se já existir, e estudar cada funcionalidade dos requisitos do caso de uso ou da classe. O primeiro passo é olhar para um requisito dentro do nível de teste e se perguntar: 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**31** 



**Deu bug?** 

**Qual é a função desse requisito? Ela é testável?** 

**Se a resposta for “sim”, quais são as situações ou condições de teste dessa funcionalidade?** 

Note que a situação ou condição de teste é um aspecto testável de um componente ou sistema identificado como base para teste. Assim, a funcionalidade descreve uma **condição de teste** , que é a base para se chegar aos casos de teste. 

###### **Cyberpedia** 

Segundo a ISTQB (2023), a **condição de teste** é uma ideia do que testar, e do como testar um componente ou sistema. 

Então, um texto que representa uma condição de teste (popularmente 

chamada de cenário de teste) conterá as 

<mark>derivações de situação nas quais essa funcionalidade poderá ser testada.</mark> 

**Deu bug?** 

**Como criar um caso ou uma situação de teste a partir de uma condição de teste?** 

A primeira coisa que você deve entender é que o caso de teste não brota da nossa cabeça. A gente não inventa o caso de teste. Para criar os casos de teste, precisamos definir uma técnica a partir das funções de requisitos, ou dos próprios casos de uso criados durante o processo de desenvolvimento de software. 

É a **técnica de teste** que revela quais e quantos casos de teste você tem de fazer para uma determinada condição de teste. A técnica de teste dará suporte ao testador na análise de teste, identificando o que testar, e no projeto do teste, mostrando como testar. Mais informações sobre técnicas de teste podem ser 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**32** 



encontradas no padrão ISO/IEC/IEEE29119-4. Aqui nesta unidade, vamos estudar sobre técnica de teste caixa preta e técnica de teste caixa branca. 

**Técnicas de teste caixa-preta são estruturadas na análise do comportamento específico de um objeto de teste sem fazer referência a sua estrutura interna (o código). Portanto, os casos de teste são independentes de como o software é implementado.** 

<mark>Como exemplo dessa técnica de teste caixa preta, temos:</mark> 



<!-- Start of picture text -->
01 02<br>Particionamento de  Análise de valor limítrofe(AL).<br>equivalência (PE).<br>03 04<br>Teste de tabela de  Teste de transição de estado<br>decisão(TD). (TE).<br><!-- End of picture text -->

Acompanhe, agora, um exemplo desta técnica de teste caixa preta aplicado a regras de negócios, também conhecidas como requisitos não funcionais. 

Toda técnica baseada em **regras de negócios** indica que devemos começar a ler a situação ou o cenário de teste e efetuar a **identificação das entradas** . Por exemplo, considere o seguinte **requisito/funcionalidade** : transferências via Pix podem ser realizadas apenas na faixa de **horário** entre 8h até 20h, com **valor** de até R$ 5.000,00, para **destinatários** não cadastrados. Aqui temos três entradas: o horário, o valor e os destinatários. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**33** 





Para identificar o caso de teste, usaremos a técnica partição de equivalência: técnica de partição de equivalência, que pode ser textual ou numérica. Para cada entrada, sempre teremos ao menos duas partições: uma válida e uma inválida. A partição válida vai conter valores que são permitidos pela regra, e as entradas inválidas terão valores que estão fora da regra que permite que o sistema execute a funcionalidade solicitada. 

Assim, voltando ao exemplo de transferência via Pix, para cada entrada acima identificada, faremos uma linha reta e distribuiremos as condições definidas como regra de negócio para que a transação seja realizada com sucesso. 

No primeiro exemplo a seguir, temos de entrada a **faixa de horário** , e para essas três entradas possíveis, sendo duas delas consideradas inválidas: antes de 8 horas da manhã, e depois das 8 horas da noite. E uma entrada válida: entre 8 horas da manhã e 8 horas da noite. 

<mark>Fonte: Elaborada pelos autores (2025).</mark> 

A segunda entrada do exemplo é a **entrada de valores** . Neste caso, temos uma entrada válida que deve ser menor ou igual a R$ 5.000,00 e um teste com uma entrada inválida para tudo o que for maior R$ 5.000,00. 



<mark>Fonte: Elaborada pelos autores (2025).</mark> 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**34** 



A última entrada a ser testada são os **destinatários** . Neste caso, também temos dois testes: um com entrada válida para o caso de ser um destinatário cadastrado, e uma entrada inválida para usuários que não são cadastrados. 



<mark>Fonte: Elaborada pelos autores (2025).</mark> 

Depois de identificar as entradas usando essa técnica de equivalência, você precisa identificar se essas entradas têm alguma relação entre si. Se sim, é necessário usar a outra técnica chamada de tabela de decisão, que apontará o número de casos de teste que teremos. 

**No nosso exemplo, você pode perceber que as entradas estão correlacionadas, isto é, uma depende da condição da outra para que se possa tomar uma decisão.** 

Assim, para criar essa tabela de decisão, agrupamos as informações conforme o quadro a seguir: entradas e partições, e o agrupamento dessas partições e entradas resultarão em um conjunto de casos de testes. A quantidade de casos de teste será estabelecida pela multiplicação entre o número de partições. Neste exemplo, temos 3 entradas x 2 entradas x 2 duas entradas, resultando em 12 casos de testes. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**35** 





Figura: Tabela de decisão para elaboração de casos de teste 

Fonte: Elaborada pelos autores (2025). 

Após executar a técnica, temos um caso de teste válido e 11 casos de teste com resultados inválidos. 

Agora que já sabemos quais serão os casos de teste, podemos formalizar sua apresentação seguindo um modelo estrutural de escrita para um caso de teste. Aqui, vamos apresentar três exemplos: o **ISTQB** , o **ISO-291119-3** , e o **TestLink** . 

Para a escrita desse artefato de caso de teste, o **ISTQB** sugere que o modelo de apresentação contenha cinco elementos ou características básicos divididos em: 



<!-- Start of picture text -->
1 Precondição<br>2 Entrada<br>3 Ações<br>4 Resultados esperados<br><!-- End of picture text -->

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**36** 





<!-- Start of picture text -->
5 Pós-condições<br><!-- End of picture text -->

Já o modelo de caso de teste para o ISO-291119-3 exige o preenchimento de oito diferentes campos, que são: 



<!-- Start of picture text -->
1 2<br>Objetivo<br>Id<br>3 4<br>Prioridade Rastreabilidade<br>5 6<br>Precondição Entrada<br>7 8<br>Ações Resultados esperados<br><!-- End of picture text -->

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**37** 



O modelo do **TestLink** , que é uma ferramenta de Teste de Software, determina que um caso de teste deve ser estruturado pelos seguintes elementos: 



<!-- Start of picture text -->
1 Id<br>2 Título<br>3 Resumo<br>Precondições<br>4<br>Status<br>5<br>Importância<br>6<br>Tipo de execução<br>7<br>Palavra-chave<br>8<br><!-- End of picture text -->

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**38** 



Diferentemente da do ISO-291119-3, o ISTQB, não prevê ID do caso de teste. Ele supõe que o ID seja algo que deva ser definido no plano de teste e não no caso de teste. Porém, o campo “rastreabilidade” terá essa mesma função. Os casos de teste derivarão de condições de testes, que, por sua vez, derivam de funcionalidades que estão descritas no plano de teste. 

O campo “objetivo existente” na ISO-291119-3 é o mesmo que o título do caso de teste, no modelo da ferramenta TestLink. O campo “resumo” também tem o mesmo significado que o campo “ações e entradas” dos modelos ISO-291119-3 e ISTQB, o qual define que as entradas são valores ou um passo a passo que descreva a ação a ser executada. 



As precondições são as condições básicas necessárias para que uma determinada ação seja ou não executada/testada. Esse campo vai estar ligado ao campo de resultados esperados. A ferramenta TesteLink pede que seja informado o status do caso de teste para que se possa rastrear se os testes já passaram por alguma fase de execução, se devem ser retestados ou não. Para exemplificar, vamos preencher o exemplo de caso de teste, seguindo o exemplo anterior e usando o modelo do ISO-291119-3, como segue: 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**39** 



**<mark>ID</mark>** <mark>: CT01.</mark> 

**Objetivo** : validar que não é possível transferir um valor acima do permitido para terceiros (valor máximo permitido R$ 5.000,00). 

**<mark>Prioridade</mark>** <mark>: alta.</mark> 

**Rastreabilidade** : cond. ID-XX (verificar qual é a condição de teste que gerou esse caso de teste). 

**Precondição** : ter saldo acima do valor a ser pago (no exemplo >=R$ 5.000,01). 

**Entradas:** escolher um destinatário que não seja o próprio favorecido e transferir o valor de R$ 5.000,01. 

**Resultado** : usuário avisado de que o valor excede o limite e não pode ser realizada a transferência. 

O **modelo da ISO-291119-3** pede que informemos uma prioridade. Isso pode ser interessante para o caso de não se ter tempo ou recursos suficientes para executar todos os testes do conjunto e casos de teste. Então, o testador saberá que poderá escolher o que testar conforme o critério de prioridade. 

A seguir, conheça como funciona o processo de desenvolvimento de software orientado a teste e a funcionalidade desta ferramenta. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**40** 



## **Desenvolvendo software orientado a teste** 

O ciclo de desenvolvimento que se inicia na codificação das classes de testes antes mesmo de iniciar a codificação das unidades de classe do projeto se chama **desenvolvimento orientado ou guiado por teste (TDD –** **_Test Driven Development_ )** (Cardoso; Aniche, 2015). Agora, você verá com mais detalhes como funciona essa abordagem de desenvolvimento, aplicando a ela o uso de ferramentas de automação de um teste de unidade. 

Uma unidade pode ser uma função, uma classe, um pacote ou um subsistema. Portanto, o termo “teste unitário” refere-se à prática de testar pequenas unidades do código, para validar se uma saída devolve o resultado esperado a partir de algumas condições de entrada que pode representar uma condição verdadeira ou falsa. 



Mas como poderíamos escrever uma unidade de teste antes de escrever uma unidade de código? A ideia do TDD é que em primeiro lugar, codificamos o caso de teste; depois, rodamos e o vimos falhar; em seguida, escrevemos o código mais simples possível; e então, rodamos novamente, e dessa vez ele então deverá passar, caso nosso caso de teste seja válido. Por fim, reescrevemos nosso código para que ele fique melhor e mais claro. No ciclo de desenvolvimento orientado a teste, destacam-se algumas das seguintes vantagens: 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**41** 



Se escrevermos o teste da classe antes de escrever a classe, garantimos que todo nosso código já “inicia” testado. 

Temos segurança para escrever nosso código, pois este já contém uma bateria de testes que garante que não quebraremos o comportamento já existente. 

Como teste é a primeira classe que usa o código, há uma tendência de se conseguir escrever código mais fácil de ser usado e mantido. 

Até pouco tempo atrás, para fazer testes de unidade, tínhamos de criar manualmente as classes de testes e implementar os métodos de teste partindo do zero. Por exemplo, nas figuras a seguir temos a classe Cliente implementando o método inicializaCliente() e o imprimeDados() e uma classe TesteCliente que cria um objeto cliente c e inicializa o objeto passando parâmetros de entrada, dentro de um método _main_ e por fim chama o método imprimeDados() que foram inicializados no objeto cliente c. 



**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**42** 





<mark>Fonte: Elaborada pelos autores (2025).</mark> 

O problema é que neste exemplo de teste, não temos um método para a validação dos dados. Para melhorar esse processo de criação de teste, surgiram _frameworks_ que têm como função exclusiva oferecer apoio a automação de testes no nível de unidade. Dentre os frameworks mais populares para a ajuda de automação de teste de unidade, temos o **JUnit** . 

**JUnit (Java Unit) é um framework de código aberto usado para escrever e executar testes automatizados com suporte a linguagem Java. O JUnit é amplamente utilizado na indústria e pode ser usado como um programa Java independente (a partir do comando linha) ou dentro de um IDE como o Eclipse.** 

<mark>JUnit fornece métodos como:</mark> 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**43** 





<!-- Start of picture text -->
Asserções para testar os  Recursos de teste para  Conjuntos de testes para<br>resultados esperados  compartilhar dados de  organizar e executar<br>( Assertions ). teste comuns ( Test  testes facilmente ( Test<br>Features ). Suites ).<br>Executores de testes<br>gráficos e textuais.<br><!-- End of picture text -->

O JUnit oferece métodos que auxiliam no processo de criação e interpretação do resultado dos testes. A ideia é que a classe de teste chame métodos de uma classe do JUnit, que verifica se eles retornam os resultados esperados. Assim, quando se usa testes de unidades, o código de um sistema pode ser dividido em dois grupos: um **conjunto de classes** — que implementam os requisitos do sistema — e um **conjunto de métodos** que testam os requisitos do método da classe. 

Ao executar um teste, o JUnit “pinta” uma barra de verde quando tudo deu certo, ou vermelha quando algum teste falhou. Além disso, ele nos mostra exatamente quais testes falharam e qual foi a saída incorreta produzida pelo método 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**44** 







<mark>Fonte: Elaborada pelos autores (2025).</mark> 

<mark>Antes de avançar, vamos apresentar algumas def</mark> i <mark>nições (Cardoso,2015):</mark> 

# **<mark>01</mark>** 

###### **<mark>Teste</mark>** 

É um método dentro da classe que implementa um teste. O nome deriva da anotação @Test. São também chamados de método de teste ( _test method_ ). 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**45** 



# **<mark>02</mark>** 

###### **<mark>Fixture</mark>** 

Estado do sistema que será testado por um ou mais métodos de teste, incluindo dados, objetos etc. O termo é de uso da indústria manufatureira, em que fixture é um equipamento que fixa uma peça que se pretende construir. No contexto de testes de unidade, a função de uma **fixture** é fixar o estado — isto é, os dados e objetos — exercitados no teste. 

# **<mark>03</mark>** 

###### **<mark>Suíte de Testes (Test Suite)</mark>** 

conjunto de casos de teste, os quais são executados pelo framework de testes de unidade (que no nosso caso é o JUnit). 

# **<mark>04</mark>** 

###### **<mark>Sistema sob Teste (System Under Test, SUT)</mark>** 

Sistema que está sendo testado. É um nome genérico, usado também em outros tipos de testes, não necessariamente de unidades. Às vezes, usa-se também o termo **código de produção** , ou seja, código que vai ser executado pelos clientes do sistema. 

O Framework JUnit é composto principalmente por marcadores chamados de annotation e métodos de afirmações, chamados de assertion(). Uma Annotation sempre começa com um @NomeDaAnotation. A Annotation no JUnit é uma forma poderosa de marcar um método dentro da classe teste e de determinar qual ação ele deve desempenhar. Dentre as principais @anotation do JUnit se destacam: @Test, @Before, @BeforeClass, @After, @AfterClass, e @Ignore, conforme descreve o quadro a seguir: 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**46** 



**<mark>Anotações JUnit DESCRIÇÃO</mark> @Test** A anotação Test indica que o método public void ao qual está anexado pode ser executado como um caso **public void method()** de teste. **@Before** A anotação **Before** indica que este método deve ser **public void method()** executado antes de cada teste na classe, de modo a executar algumas pré-condições necessárias para o teste. **@BeforeClass** A anotação BeforeClass indica que o método que recebe a notação  ao deve ser executado uma vez e **public static void method()** antes de todos os demais casos de testes. Isso acontece quando o teste métodos compartilham configurações computacionalmente caras (por exemplo conectar ao banco de dados). **@After** A anotação After indica que este método é executado **public void method()** após a execução de cada teste (por exemplo, definir algumas variáveis   após a execução de cada teste, exclua as temporárias variáveis  etc.) **@AfterClass** A anotação AfterClass pode ser usada quando um método **public static void method()** precisa ser executado após executar todos os testes em um JUnit Classe de caso de teste para limpar a configuração cara (por exemplo desconectar de um banco de dados). Atenção: O método anexado com esta anotação (semelhante a BeforeClass) deve ser definido como estático. **@Ignore** A anotação Ignore pode ser usada quando você quiser **public static void method()** desabilitar temporariamente a execução de um teste específico. Todo método anotado com @Ignore não será executado. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**47** 



Essas são apenas algumas das principais Annotations frequentemente utilizadas no JUnit, mas não são as únicas. 



<!-- Start of picture text -->
Existem muitas outras que você pode verificar e<br>testar no site do JUnit. Clique no botão seguinte<br>para acessar.<br>Acesse<br><!-- End of picture text -->

Os métodos de _assertion_ , ou afirmações são fornecidos pela classe Assert, que estende a classe java.lang,Objetct, e são úteis para escrever testes com objetivo de detectar falhas. Na tabela a seguir, temos uma explicação mais detalhada de alguns dos métodos de _assertion._ 

|**Anotações JUnit**|**DESCRIÇÃO**|
|---|---|
|**void**<br>**assertEquals([String**<br>**message], expected**<br>**value, actual value)**|Compara e afirma que dois valores são iguais. Os<br>valores podem ser do tipo int, short, long, byte, char<br>ou java.lang.Object. O primeiro argumento é uma<br>mensagem String e essa é opcional.|
|**void assertTrue([String**<br>**message], boolean**<br>**condition)**|Afirma que uma condição é verdadeira.|
|**void assertFalse([String**<br>**message],boolean**<br>**condition)**|Afirma que uma condição é falsa.|
|**void assertNotNull([String**|Afirma que um Objeto é nulo.|
|**message], java.lang.Object**<br>**object)**||



**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**48** 



|**void assertNull([String**<br>**message], java. lang.Object**<br>**object)**|Afirma que um Objeto não é nulo.|
|---|---|
|**void assertSame([String**|Afirma que dois Objetos se referem ao mesmo objeto.|
|**message], java.lang.Object**<br>**expected, java.lang.Object**<br>**actual)**||
|**void**<br>**assertNotSame([String**<br>**message],**|Afirma que dois Objetos se referem ao mesmo objeto.|
|**java.lang.Object**<br>**unexpected, java.lang.**<br>**Object actual)**||
|**void**|Afirma que a matriz esperada e a matriz resultante são|
|**assertArrayEquals([String**|iguais. O tipo de Array pode ser int, long, short, char,|
|**message], expectedArray,**<br>**resultArray)**|byte ou java.lang.Object.|



Para exemplificar, vamos agora recriar o mesmo exemplo do código anterior, mas desta vez vamos usar o framework do JUnit. O teste da classe Cliente poderia ser implementado criado no JUnit conforme figura a seguir. Note que, dentro da classe teste, temos a notação @Test para marcar que ali se inicia o caso de teste que se chama testInsereCliente(){}. Nele, criamos um objeto do tipo Cliente e depois inicializamos o objeto com um nome e um CPF. Em seguida, usamos o método de afirmações, o assertEquals() para comparar se o nome e CPF que atribuímos ao objeto é igual ao que queremos validar. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**49** 





<mark>Fonte: Elaborada pelos autores (2025).</mark> 

Perceba que, ao executar essa classe de teste, o JUnit informa que tem um erro. Isso acontece porque ainda não implementamos nada na classe cliente. Para fazer a verificação, descreveremos escrever a classe cliente da forma mais simples possível, só para verificar se o caso de teste é válido. Veja o código da classe Cliente na figura a seguir. Temos os atributos nome e CPF e o método inicializaCliente(String string, String string){} que está sendo testado na classe de teste. 



<mark>Fonte: Elaborada pelos autores (2025).</mark> 

Depois de codificado a classe Cliente com esse código básico, voltamos a repetir a execução do teste. Agora, observe a figura a seguir. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**50** 





<mark>Fonte: Elaborada pelos autores (2025).</mark> 

Isso acontece porque os métodos assertEquals() comparam e verificam que os dados que estamos usando como entrada dos atributos da classe Cliente são exatamente iguais. No entanto, como você pode ver na figura a seguir, quando os valores de entradas são diferentes do esperado, a ferramenta apresenta um relatório com a falha do teste. 



<mark>Fonte: Elaborada pelos autores (2025).</mark> 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**51** 



Note que, no fim, o teste é apenas uma classe que instancia a classe que invoca um comportamento (método), passando um determinado cenário. O teste serve como um rascunho para o desenvolvedor, no qual ele pode experimentar as diferentes maneiras de projetar a classe. Ele é o primeiro “cliente” da classe de código principal que está sendo criado e interagindo com ela. 

Após entender como os testes ajudam a projetar e a validar a classe principal, avançaremos para o relatório de defeitos, um documento essencial para registrar problemas encontrados durante os testes e apoiar a equipe de desenvolvimento na resolução de falhas de sistemas. 

## **Relatórios de defeitos** 

O relatório de defeitos é um documento usado para registrar e comunicar problemas encontrados durante a execução dos testes. Ele é essencial para que a equipe de desenvolvimento consiga identificar, reproduzir e corrigir falhas no sistema. 

**O defeito deve ser registrado no relatório assim que o testador identificar um comportamento inesperado, um erro, um defeito ou uma falha durante o processo de teste, o que pode ocorrer a partir da execução de qualquer tipo ou nível de teste que esteja sendo utilizado.** 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**52** 



A seguir é apresentada uma lista das informações que geralmente compõem um relatório de defeitos, adaptado de Syllabus (International Software Testing Qualifications Board, 2023): 



<!-- Start of picture text -->
1 ID do defeito<br>Um identificador único para o defeito.<br>Título<br>2 Um resumo claro e objetivo do problema.<br>Descrição<br>3<br>Detalhes sobre o defeito, incluindo o<br>comportamento esperado e o comportamento<br>atual.<br>Data<br>4 Data em que o problema foi identificado.<br>Passos para reproduzir<br>5 Instruções detalhando o passo a passo a ser<br>executado para reproduzir o problema.<br>Ambiente de teste<br>Informação sobre o ambiente (como sistema<br>6<br>operacional, versão do software, navegadores,<br>entre outros) em que o defeito foi encontrado.<br>Gravidade e prioridade<br>7 Classificação da importância e urgência de<br>correção do defeito.<br>Anexos<br>8 Imagens, vídeos, logs ou outras informações que<br>possam ajudar a entender o problema.<br><!-- End of picture text -->

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**53** 



O registro desses defeitos pode ser feito em um software específico para essa finalidade ou em um documento de texto que contenha as informações mencionadas acima. 

## **<mark>Finalizando</mark>** 

Parabéns por chegar até aqui. Agora você tem o conhecimento básico para iniciar a escrita de seus testes unitários de software. Além de saber criar um teste de unidade, você sabe distinguir as diferentes etapas e níveis de teste de software; reconhece o quão importante é investir em Teste de Software; qual é o momento em que o teste deve ser iniciado durante o processo de desenvolvimento e quais ferramentas podem auxiliar o processo de automação de testes unitários. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**54** 



## **<mark>Referências</mark>** 

AMMANN, Paul; OFFUTT, Jeff. **Introduction to software testing** . Cambridge: Cambridge University Press, 2017. 

BARTIÉ, Alexandre. **Garantia da qualidade de software** . Oxford: Gulf Professional Publishing, 2002. 

BRASIL. Conselho Nacional de Educação. **Parecer CNE/CEB no 2/2022** - Normas sobre Computação na Educação Básica – Complemento à Base Nacional Comum Curricular (BNCC). Brasília, DF: CNE, 2022. Disponível em: 

https://www.gov.br/mec/pt-br/cne/resolucoes/esolucoes-ceb-2022. Acesso em: 23 de out. 2024. 

CARDOSO, Andre; ANICHE, Maurício. **Test Driven Development** : teste de design do mundo real com php. São Paulo: Editora Casa do Código, 2015. Série Caelum. 

DELAMARO MALDONADO, Jino. **Introdução ao Teste de Software** . Rio de Janeiro: Campus, 2007. 

INTERNATIONAL SOFTWARE TESTING QUALIFICATIONS BOARD. **Certified Tester Foundation Level Syllabus v4.0** . 2023. Disponível em: 

https://bstqb.online/files/syllabus_ctfl_4.0br.pdf. Acesso em: 14 nov. 2024. 

JUNIT. **JUnit Guide** . [2024]. Disponível em: 

https://junit.org/junit5/docs/current/user-guide/. Acesso em: 14 nov. 2024. 

LAGARES, Vivian; ELIZA, Renata. **Gestão de defeitos no teste de software** . [2024]. Devmedia. Disponível em: 

https://www.devmedia.com.br/gestao-de-defeitos-no-teste-de-software/21940. Acesso em: 23 de dez. 2024. 

MOREIRA FILHO, Trayahú Rodrigues; RIOS, Emerson. **Projeto & engenharia de software** ; teste de software. Rio de Janeiro: Alta Books, 2003. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**55** 



MYERS, Glenford J. **The Art of Software Testing** . Hoboken: Wiley, 1979. 

NAIK, K.; TRIPATHY, **P. Software Testing and Quality Assurance: Theory and Practice** . Hoboken: Wiley, 2011. 

PRESSMAN, R. S. _et al_ . **Engenharia de software** . 9. ed. Porto Alegre: AMGH, 2021. 

REXLAB. **O Curso do Defeito** [Minicurso]. Seminário Catarinense de Teste de Software. Joinville, SC: UFSC, 2006. 

ZANIN, A.; JÚNIOR, P. A. P.; ROCHA, B. C. **Qualidade de software** . Porto Alegre: Grupo A, 2018. Disponível em: https://app.minhabiblioteca.com.br/#/books/9788595028401/. Acesso em: 16 nov. 2024. 

**<mark>TESTE DE SOFTWARE -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**56** 





