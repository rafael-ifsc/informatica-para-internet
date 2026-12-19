

**Tópicos Especiais em Informática para Internet - Ciência de Dados** 

**CURSO TÉCNICO EM INFORMÁTICA PARA INTERNET** 





## **<mark>CRÉDITOS</mark>** 

**Equipe IFSC - Santa Catarina Professor** 

Glauco Cardozo 

Egon Sewald Júnior 

**Equipe Designa Design Instrucional Coordenação de Projeto** 

Cíntia Costa 

Ester Konig 

**Coordenação Design Instrucional** 

Emily Mercuri 

**Design Instrucional** 

Sabrina Federici 

**Design Gráfico** 

Wandrey Matheus 

**Revisão ortográfica** 

Priscila Verçosa 

**Este trabalho está licenciado sob CC BY-NC 4.0** 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 





## **<mark>Ficha catalográf</mark> i** **<mark>ca</mark>** 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 



## **<mark>Apresentação</mark>** 

Olá, estudante! O foco desta Unidade Curricular (UC) é a Ciência de Dados, suas definições, papéis dos diversos atores envolvidos nesse processo, técnicas, ferramentas e bases para seu funcionamento. 

Por isso, você terá acesso a conteúdos como estatística e linguagem Python e suas bibliotecas, que juntos podem tratar dados e gerar informações valiosas. 

Além disso, será possível compreender como construir visualizações para esses dados. 

Bons estudos! 

### <mark>Objetivo</mark> 

- Conhecer novas tecnologias e metodologias relacionadas ao 

desenvolvimento de sistemas para Web. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 



## **<mark>SUMÁRIO</mark>** 



|Introdução à Ciência de Dados|**3**|
|---|---|
|Introdução ao Python|**12**|
|ETL e Pré-Processamento de Dados|**46**|
|Introdução aos Dados|**66**|
|Medidas de Tendência Central|**73**|
|Comparação das Medidas de Dispersão|**84**|
|Representação gráfica dos Dados|**96**|
|Aplicações Práticas|**108**|
|Business Intelligence (BI)|**119**|
|Finalizando|**150**|
|Referências|**151**|



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 



## **Introdução à Ciência de Dados** 

A Ciência de Dados está transformando a forma como sistemas são desenvolvidos e mantidos. Com a compreensão dos conceitos básicos e o uso das ferramentas adequadas, os desenvolvedores podem integrar a análise de dados em soluções tecnológicas, melhorando a tomada de decisão e otimizando processos. 

### **<mark>O que é Ciência de Dados?</mark>** 

A Ciência de Dados é uma área interdisciplinar dedicada à análise, interpretação e extração de conhecimento a partir de dados. Combinando técnicas de estatística, matemática e computação, seu objetivo é transformar grandes volumes de informações em insights valiosos para apoiar a tomada de decisões e resolver problemas complexos. 

**O processo de Ciência de Dados geralmente segue as etapas de coleta, limpeza, análise, modelagem e comunicação dos resultados. Durante esse ciclo, os profissionais utilizam ferramentas e linguagens de programação, como Python, R e SQL, para automatizar tarefas e tornar as análises mais eficientes.** 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**3** 



No gráfico a seguir, você conhecerá quais são as principais atividades relacionadas à esta área: 



Identificação de padrões e correlações em conjuntos de dados. 

###### **Exploração de Dados** 



Criação de modelos de Machine Learning para prever comportamentos futuros. 

**Modelagem Preditiva** 



Comunicação dos resultados por meio de gráficos e dashboards interativos. 

###### **Visualização de Dados** 



Fornecimento de insights para melhorar processos e estratégias. 

**Tomada de Decisão Baseada em Dados** 

Observe que a Ciência de Dados é aplicada em diversos setores, como saúde, finanças, varejo, logística e tecnologia, desempenhando um papel crucial na inovação e otimização de processos. 

No contexto do curso de Desenvolvimento de Sistemas, o estudo da Ciência de Dados é essencial, porque complementa as habilidades de programação e análise de sistemas, permitindo que os desenvolvedores criem soluções mais inteligentes e eficientes. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**4** 



**Com a crescente digitalização das empresas e o aumento do volume de dados gerados diariamente, entender como coletar, processar e interpretar esses dados tornou-se uma competência importante.** 

### **Principais aplicações em Desenvolvimento de Sistemas** 

A integração da Ciência de Dados ao desenvolvimento de sistemas permite criar soluções mais inteligentes, adaptáveis e eficientes. 



Ao utilizar dados para entender o comportamento dos usuários, prever tendências e automatizar processos, os desenvolvedores conseguem construir aplicações que não apenas atendem às necessidades atuais, mas também se antecipam às futuras. 

A seguir, conheça as principais aplicações dessa integração no contexto do desenvolvimento de sistemas: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**5** 





###### **Análise de Comportamento do Usuário** 

A coleta e análise de dados de interação permitem compreender como os usuários utilizam um sistema, identificando padrões de navegação, preferências e dificuldades. Com essas informações, os desenvolvedores podem otimizar a interface do usuário (UI) e a experiência do usuário (UX), tornando o sistema mais intuitivo e eficaz. 



###### **Sistemas de Recomendação Personalizada** 

Utilizando algoritmos de Machine Learning, os sistemas podem recomendar produtos, serviços ou conteúdos de acordo com o perfil e histórico do usuário. Essa personalização aumenta o engajamento e a satisfação do cliente, tornando a experiência mais 

relevante. 



###### **Previsão de Demandas e Comportamentos** 

Modelos preditivos analisam dados históricos 

para prever eventos futuros, permitindo que as empresas se preparem para atender melhor às demandas do mercado. Essa capacidade é essencial para áreas como logística, gestão de estoque, marketing e recursos humanos. 



###### **Automação de Processos** 

A Ciência de Dados permite automatizar tarefas repetitivas por meio de algoritmos e inteligência artificial, aumentando a eficiência operacional. Essa automação pode ser aplicada em sistemas de suporte ao cliente, processamento de pedidos, monitoramento de desempenho e muito mais. 



###### **Monitoramento e Otimização de Desempenho** 

A coleta contínua de dados sobre o desempenho do sistema permite identificar gargalos e áreas de melhoria. Ao monitorar métricas como tempo de resposta, taxa de erro e uso de recursos, os desenvolvedores podem realizar ajustes para garantir um funcionamento mais ágil e estável. 



###### **Integração com Inteligência Artificial** 

A integração da IA ao desenvolvimento de sistemas permite criar aplicações mais autônomas e adaptáveis. Redes neurais, aprendizado de máquina e visão computacional são utilizados para reconhecer padrões complexos e tomar decisões de forma automática. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**6** 



### **Diferentes profissionais da área de Dados** 

A Ciência de Dados é um campo amplo que envolve coleta, processamento, análise e interpretação de dados para extrair insights valiosos. No entanto, esse trabalho não é realizado apenas por cientistas de dados. 



Outras áreas correlatas, como Engenharia de Dados, Análise de Dados e Engenharia de Machine Learning, desempenham papéis essenciais em todo o ciclo de vida dos dados. 

A seguir, serão apresentadas as principais diferenças e responsabilidades de cada uma dessas áreas. 

O **Cientista de Dados** é o profissional responsável por transformar dados brutos em insights acionáveis. Utilizando estatística, Machine Learning e programação, ele cria modelos preditivos e identifica padrões ocultos nos dados para resolver problemas de negócios. Observe a tabela a seguir para obter mais informações sobre essa área de atuação: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**7** 



|**Principais Atividades**|**Ferramentas Comuns**|**Exemplo**|
|---|---|---|
|•<br>Coletar e limpar<br>dados para análise.|||
|•<br>Construir<br>modelos de Machine|•<br>Python, R, SQL,<br>|Um Cientista de Dados<br>em uma plataforma de|
|Learning para prever|Jupyter Notebook<br>|streaming analisa o|
|eventos futuros.<br>•<br>Visualizar dados<br>usando gráficos e|•<br>Bibliotecas como<br>Pandas, NumPy,<br>Scikit-Learn, TensorFlow|comportamento dos<br>usuários para<br>recomendar filmes e|
|dashboards.||séries com base em seus|
|•<br>Comunicar||interesses.|
|insights de forma clara<br>para diferentes públicos.|||



O **Engenheiro de Dados (** **_Data Engineer_ )** cria a infraestrutura necessária para <mark>coletar, armazenar e process</mark> **<mark>Requisitos do usuário</mark>** ar grandes volumes de dados. Ele desenvolve pipelines de dados que garantem que as informações estejam disponíveis de forma rápida e segura para os demais profissionais da área. Na tabela a seguir, é possível obter mais informações sobre essa área de atuação: 

|**Principais Atividades**|**Ferramentas Comuns**|**Exemplo**|
|---|---|---|
|●<br>Construir||Em um e-commerce, o|
|pipelines de ETL (Extract,||Engenheiro de Dados|
|Transform, Load) para|●<br>SQL, Apache|garante que as|
|integrar dados de|Spark, Hadoop, Kafka|informações de vendas,|
|**Restrições lógicas**<br>diferentes fontes.|●<br>Bancos de Dados|clientes e produtos|
|●<br>Gerenciar bancos|como MySQL,|sejam coletadas em|
|de dados e sistemas de|PostgreSQL, MongoDB,|tempo real e<br>|
|armazenamento.|AWS Redshift|armazenadas em um|
|●<br>Garantir a<br>qualidade, segurança e||Data Warehouse para<br>análise posterior.|
|integridade dos dados.|||



**Tópicos Especiais em Informática para Internet - Ciência de** 

**8** 

**Dados -** Curso Técnico em Informática para Internet 



|●<br>Otimizar o|
|---|
|desempenho das|
|plataformas de dados.|



O **Analista de Dados (** **_Data Analyst_ )** transforma dados brutos em relatórios e dashboards que ajudam as empresas a entender seu desempenho e tomar decisões estratégicas. Diferentemente do Cientista de Dados, o Analista foca mais na análise descritiva e visualização de dados do que em modelos preditivos. 

|**Principais Atividades**|**Ferramentas Comuns**|**Exemplo**|
|---|---|---|
|●<br>Coletar e|||
|organizar dados de|||
|fontes internas e<br>externas.|●<br>Excel, Power BI,<br>|Um Analista de Dados<br>em uma rede de|
|●<br>Criar relatórios e<br>dashboards para<br>monitorar|Tableau, Google Data<br>Studio<br>●<br>SQL, Python (para<br>|supermercados<br>monitora o volume de<br>vendas de cada loja para|
|indicadores-chave de|análise simples)|identificar quais|
|desempenho (KPIs).<br>i||produtos têm maior|
|●<br>Identificar||saída em diferentes|
|tendências e padrões||regiões.|
|nos dados.<br>|||
|●<br>Fornecer insights|||
|para diferentes áreas da<br>empresa.|||



O **Engenheiro de Machine Learning (** **_Machine Learning Engineer_ )** desenvolve, treina e implementa modelos de Machine Learning em produção. Enquanto o Cientista de Dados cria protótipos de modelos, o Engenheiro de ML garante que esses modelos funcionem de forma eficiente e escalável em ambientes reais. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**9** 



|**Principais Atividades**|**Ferramentas Comuns**|**Exemplo**|
|---|---|---|
|●<br>Construir e|||
|treinar modelos de|||
|Machine Learning||Em um banco, o|
|usando grandes volumes<br>de dados.|●<br>TensorFlow,<br>PyTorch, Scikit-Learn<br>|Engenheiro de Machine<br>Learning desenvolve um|
|●<br>Otimizar o<br>desempenho dos|●<br>Kubernetes,<br>Docker, AWS SageMaker|modelo de IA capaz de<br>detectar transações|
|modelos para garantir||suspeitas e prevenir|
|alta precisão.||fraudes em tempo real.|
|●<br>Integrar os<br>modelos em sistemas de<br>produção.|||
|●<br>Monitorar o|||
|desempenho dos<br>modelos ao longo do<br>tempo.|||



Já o **Administrador de Banco de Dados (** **_Database Administrator - DBA_ )** é 

responsável por gerenciar e manter os bancos de dados de uma organização, garantindo a segurança, integridade e desempenho das informações armazenadas. 

|**Principais Atividades**|**Ferramentas Comuns**|**Exemplo**|
|---|---|---|
|●<br>Configurar e<br>otimizar bancos de<br>dados relacionais e não<br>relacionais.|●<br>MySQL,<br>PostgreSQL, Oracle,|Em uma empresa d<br>telecomunicações,<br>garante que o banc<br>dados de clientes e|
|●<br>Garantir a<br>|MongoDB<br>|<br>sempre disponível e|
|segurança dos dados|●<br>Ferramentas de|funcione sem|
|contra acessos não|monitoramento como|interrupções, mesm|
|autorizados.|Prometheus, Grafana|<br>|



Em uma empresa de telecomunicações, o DBA garante que o banco de dados de clientes esteja sempre disponível e funcione sem interrupções, mesmo durante períodos de alto tráfego. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**10** 



● Realizar backups periódicos e recuperação de dados em caso de falhas. ● Monitorar o desempenho do banco de dados e resolver problemas de lentidão. 

Agora, analise a seguir, o quadro comparativo de cada área: 

###### <mark>Comparação das funções</mark> 

|**Função**|**Foco**|**Ferramentas**|**Exemplo de**|
|---|---|---|---|
||**Principal**|**Comuns**|**Aplicação**|
||Análise preditiva e|Python,|Recomendação de|
|**Cientista de Dados**|extração de|Scikit-Learn,|produtos em|
||insights|TensorFlow|e-commerce|
|**Engenheiro de**|Construção de<br>infraestrutura para|SQL, Apache Spark,<br>Hadoop|Coleta e<br>processamento de|
|**Dados**|dados||dados em tempo<br>real|
|**Analista de Dados**|Análise descritiva e<br>visualização de<br>dados|Excel, Power BI,<br>Tableau|Relatórios de<br>desempenho para<br>a diretoria|
|**Engenheiro de**|Desenvolvimento e<br>implementação de|TensorFlow,<br>PyTorch, AWS|Detecção de<br>fraudes em|
|**Machine Learning**|modelos de ML|SageMaker|transações<br>financeiras|



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**11** 



**Administrador de Banco de Dados (DBA)** 

Gerenciamento e manutenção de bancos de dados 

MySQL, PostgreSQL, Oracle, MongoDB 

Garantia da segurança e integridade dos dados corporativos 

## **<mark>Introdução ao Python</mark>** 

Uma das linguagens mais usadas para a Ciência de Dados é o Python, que é uma das linguagens de programação mais populares e amplamente utilizadas no campo da Ciência de Dados. Sua popularidade se deve à combinação de simplicidade, versatilidade e um ecossistema robusto de bibliotecas especializadas, tornando-a uma escolha ideal tanto para iniciantes quanto para profissionais experientes. 

Mas por que usar o Python na ciência de Dados? 



###### **Simplicidade e Facilidade de Aprendizado** 

O Python tem uma sintaxe clara e legível, semelhante à linguagem natural, o que facilita o aprendizado e o desenvolvimento de códigos. Essa característica é especialmente vantajosa para profissionais de outras áreas que estão migrando para a Ciência de Dados. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**12** 



Observe um exemplo de Sintaxe Simples: 



<!-- Start of picture text -->
</> Código na área<br># Cálculo da média de uma lista de números<br>numeros = [10, 20, 30, 40, 50]<br>media = sum(numeros) / len(numeros)<br>print(f"A média é: {media}")<br><!-- End of picture text -->

Esse código realiza um cálculo básico de forma direta, demonstrando a clareza da linguagem. 

Além disso, uma característica importante é a **versatilidade** , pois o Python é uma linguagem multiparadigma, que suporta programação orientada a objetos, funcional e procedural. Essa versatilidade permite seu uso em diferentes etapas da Ciência de Dados, desde a coleta e limpeza dos dados até a construção de modelos de Machine Learning e visualização dos resultados. 

As principais áreas de aplicação são: 



**<mark>Análise de Dados</mark>** 

Manipulação e exploração de conjuntos de dados com Pandas e NumPy. 

**<mark>Machine Learning</mark>** Criação e treinamento de modelos com Scikit-Learn e TensorFlow. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**13** 



**Visualização de Automatização de Dados Tarefas** Gráficos e dashboards interativos com Web scraping, automação de processos e Matplotlib, Seaborn e Plotly. integração com APIs. 

Outro ponto importante são os ecossistemas de bibliotecas especializadas. O Python oferece uma vasta coleção de bibliotecas e frameworks que simplificam o trabalho do cientista de dados, eliminando a necessidade de desenvolver soluções do zero. Algumas das bibliotecas mais utilizadas incluem: 



<!-- Start of picture text -->
Pandas NumPy Matplotlib e<br>Seaborn<br>Manipulação e análise de  Operações matemáticas e  Visualização de dados com<br>dados tabulares. manipulação de arrays  gráficos personalizados.<br>multidimensionais.<br><!-- End of picture text -->



<!-- Start of picture text -->
Scikit-Learn TensorFlow<br>e PyTorch<br>Algoritmos de Machine  Desenvolvimento de redes<br>Learning para classificação,  neurais e Deep Learning.<br>regressão e clusterização.<br><!-- End of picture text -->

Agora, acompanhe um exemplo de uso do Pandas para carregar um arquivo CSV: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**14** 



###### **<mark></> Código na área</mark>** 

**import** pandas **as** pd 

_# Carregar um conjunto de dados_ df = pd.read_csv('dados.csv') _# Visualizar as primeiras linhas_ print(df.head()) 

# **<mark>01</mark>** 

###### **<mark>Grande Comunidade e Suporte Técnico</mark>** 

A popularidade do Python gerou uma comunidade global ativa que compartilha conhecimentos, desenvolve novas ferramentas e oferece suporte em fóruns como Stack Overflow e GitHub. Essa comunidade é uma vantagem significativa, especialmente para iniciantes, pois permite encontrar soluções para a maioria dos problemas de forma rápida. Além disso, a linguagem é continuamente atualizada, garantindo o acesso a recursos modernos e compatibilidade com as tecnologias mais recentes. 

# **<mark>02</mark>** 

###### **<mark>Integração com Outras Tecnologias</mark>** 

Python se integra facilmente com outras linguagens, sistemas e bancos de dados, tornando-se uma peça fundamental em projetos complexos. Ele pode ser usado para acessar APIs, conectar-se a bancos de dados SQL e NoSQL, processar arquivos de diferentes formatos (CSV, JSON, XML) e até automatizar tarefas de ETL. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**15** 



Um exemplo de conexão com um banco de dados SQL é: 

###### **<mark></> Código na área</mark>** 

**import** sqlite3 

_# Conectar ao banco de dados_ conexao = sqlite3.connect('banco_de_dados.db') _# Consultar dados_ df = pd.read_sql_query("SELECT * FROM usuarios", conexao) _# Exibir o resultado_ print(df.head()) 

Existem, também, as ferramentas de desenvolvimento interativo que tornam a linguagem Phyton umas das mais procuradas por quem trabalha com ciência de dados: 

# **<mark>01</mark>** 

###### **<mark>Ferramentas de Desenvolvimento Interativo</mark>** 

O uso de ambientes interativos como **Jupyter Notebook** e **Google Colab** facilita a visualização dos dados e o desenvolvimento incremental dos projetos. Esses ambientes permitem combinar código, gráficos e explicações em um único documento, tornando o processo de análise mais intuitivo e organizado. 

**<mark>02</mark>** 

###### **<mark>Exemplo de Visualização em Jupyter Notebook</mark>** 

<mark>import matplotlib.pyplot as plt</mark> 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**16** 



###### **<mark></> Código na área</mark>** 

_# Gráfico de barras_ categorias = ['A', 'B', 'C', 'D'] valores = [23, 45, 56, 78] plt.bar(categorias, valores) plt.title('Exemplo de Gráfico de Barras') plt.show() 

Por fim, outros recursos exclusivos do python são: 

# **<mark>01</mark>** 

###### **<mark>Código Aberto e Gratuito</mark>** 

Python é uma linguagem de código aberto, o que significa que qualquer pessoa pode usá-la, modificá-la e distribuí-la livremente. Esse fator contribuiu para sua ampla adoção tanto em instituições acadêmicas quanto em empresas privadas, consolidando seu papel como uma ferramenta essencial para a Ciência de Dados. 

# **<mark>02</mark>** 

###### **<mark>Reconhecimento no Mercado de Trabalho</mark>** 

A demanda por profissionais que dominam Python cresce constantemente. Empresas de todos os setores buscam cientistas de dados e desenvolvedores capazes de extrair insights a partir de grandes volumes de dados, o que torna o domínio dessa linguagem um diferencial competitivo no mercado de trabalho. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**17** 



Segundo o relatório 2023 Developer Survey da Stack Overflow, Python está entre as linguagens mais populares e desejadas pelos desenvolvedores em todo o mundo. Esse sucesso se deve não apenas à sua versatilidade, mas também às ferramentas de desenvolvimento que tornam sua utilização ainda mais prática e eficiente, tema de que trataremos a seguir. 

### **Diferentes profissionais da área de Dados** 

Um notebook é composto por células que podem ser de dois tipos principais: 

**<mark>01 Células de Código 02</mark> Células de Texto (Markdown)** Permitem escrever e executar Usadas para escrever scripts em Python, exibindo o explicações, títulos, listas, tabelas resultado imediatamente abaixo e fórmulas matemáticas usando a do código. sintaxe Markdown. 

Essa combinação torna o notebook uma ferramenta essencial para a Ciência de Dados, pois permite documentar o processo de análise de forma clara e reprodutível. Confira, a seguir alguns exemplos de como o notebook é utilizado em projetos de ciências de dados: 

**Tópicos Especiais em Informática para Internet - Ciência de** 

**18** 

**Dados -** Curso Técnico em Informática para Internet 





##### **Google Colab (Colaboratory)** 

O Google Colab é um ambiente de desenvolvimento online baseado em Jupyter Notebook, oferecido gratuitamente pelo Google. Ele permite escrever e executar códigos em Python diretamente no navegador, sem a necessidade de instalação ou configuração local. 



Algumas vantagens são: 

###### **<mark>Acesso Online</mark>** 

**1.** Funciona diretamente no navegador, sem necessidade de instalação. **<mark>Execução em Nuvem 2.</mark>** 



<mark>Permite o uso de GPUs e TPUs para acelerar cálculos complexos.</mark> 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**19** 



**<mark>Integração com o Google Drive</mark> 3.** <mark>Facilita o armazenamento e compartilhamento de projetos.</mark> **<mark>Ambiente Interativo 4.</mark>** <mark>Suporte para gráf</mark> i <mark>cos, tabelas e visualização de dados.</mark> 



E como acessar? Acompanhe! 



<!-- Start of picture text -->
Acesse  Faça login  Clique em<br>Google Colab. com uma  Novo<br>conta do  notebook<br>Google. para iniciar<br>um projeto.<br>Entenda como funciona:<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**20** 





Elaborada pelos autores (2025). 





##### **Jupyter Notebook** 

O Jupyter Notebook é uma das ferramentas mais populares para a Ciência de Dados. Ele permite escrever e executar códigos em blocos, combinando explicações em texto, gráficos e visualizações no mesmo documento. 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**21** 



Suas vantagens são: 







**Ambiente Visualização Documentação Interativo Integrada Reproduzível** Permite executar Suporte para gráficos Ideal para código em células e tabelas diretamente compartilhar projetos separadas. no notebook. e tutoriais. 





##### **Anaconda** 

O Anaconda é uma plataforma completa que inclui o Python, Jupyter Notebook e várias bibliotecas essenciais para a Ciência de Dados. É recomendado para quem deseja configurar um ambiente local robusto sem precisar instalar cada ferramenta separadamente. 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**22** 



As vantagens são: 



Inclui todas as ferramentas principais em um único pacote. 

**Instalação Simplificada** 



Usa o Conda para instalar e gerenciar pacotes. 

**Gerenciamento de Bibliotecas** 



Permite criar ambientes isolados para diferentes projetos. 

**Ambientes Virtuais** 

Para baixar e instalar: 



<!-- Start of picture text -->
1. Acesse o site  2. Siga as instruções<br>Anaconda e faça o  de instalação para o<br>download. seu sistema<br>operacional.<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**23** 



### **<mark>IDEs para desenvolvimento local</mark>** 

Além das plataformas interativas, é possível desenvolver projetos em Python usando IDEs (Ambientes de Desenvolvimento Integrado). As principais opções incluem: 

# **<mark>01</mark>** 

###### **<mark>VS Code (Visual Studio Code)</mark>** 

- IDE leve e altamente customizável. 

- Suporte a extensões para Python, Jupyter Notebooks e Git. 

- Download em <u><mark>VS Code.</mark></u> 

# **<mark>02</mark>** 

###### **<mark>PyCharm</mark>** 

- IDE robusta com recursos avançados para projetos de grande 

- escala. 

- Versão gratuita (Community) e versão paga (Professional). 

- Download em <u><mark>PyCharm.</mark></u> 

# **<mark>03</mark>** 

###### **<mark>Spyder</mark>** 

- IDE voltada para ciência de dados e computação científica. 

- Interface semelhante ao MATLAB, ideal para quem vem dessa 

área. 

### **<mark>Conceitos básicos de Python</mark>** 

Neste tópico, abordaremos os conceitos fundamentais da linguagem Python, essenciais para qualquer aplicação em Ciência de Dados: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**24** 





<!-- Start of picture text -->
01 02 03<br>Variáveis e Tipos de  Controle de Fluxo  Funções<br>Dados (Condicionais e Laços de<br>Repetição)<br><!-- End of picture text -->

###### **<mark>Mão na Massa</mark>** 

Chegou a hora de pôr a mão na massa! Acesse a sala do curso para realizar a atividade prática sobre esse conteúdo. 



##### **<mark>Variáveis e tipos de Dados</mark>** 

Uma variável é um espaço na memória que armazena um valor. Em Python, não é necessário declarar o tipo da variável, pois a linguagem é dinamicamente tipada. 

A sintaxe básica é: 



<!-- Start of picture text -->
</> Código na área<br># Atribuição de variáveis<br>nome = "Ana"<br>idade = 25<br>altura = 1.68<br>estudante =  True<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**25** 



Observe, agora, algumas regras para nomes de variáveis: 

**Devem começar com uma letra ou sublinhado (_), mas não com um número.** 

**Não podem conter espaços ou caracteres especiais além do sublinhado.** 

**São sensíveis a maiúsculas e minúsculas (idade é diferente de Idade).** 

E quanto aos tipos de dados? A Python tem diversos tipos, que são divididos em categorias principais, observe: 

# **<mark>01</mark>** 

###### **<mark>Tipos Numéricos</mark>** 

- int (inteiro): números inteiros, como 5, 100, -3 

- float (ponto flutuante): números decimais, como 3.14, -2.5 

- complex (números complexos): como 2 + 3j 

# **<mark>02</mark>** 

###### **<mark>Tipos de Texto</mark>** 

- str (string): sequência de caracteres, como "Python" ou 'Ciência de 

Dados' 

**<mark>03</mark>** 

###### **<mark>Tipos Booleanos</mark>** 

- bool: representa valores lógicos True ou False 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**26** 



# **<mark>04</mark>** 

###### **<mark>Tipos de Coleção</mark>** 

- list (lista): coleção ordenada e mutável de elementos, como [1, 2, 3] 

- tuple (tupla): coleção ordenada e imutável, como (1, 2, 3) 

- set (conjunto): coleção não ordenada e sem elementos duplicados, 

- como {1, 2, 3} 

- dict (dicionário): pares chave-valor, como {"nome": "Ana", "idade": 

- 25} 

# **<mark>05</mark>** 

###### **<mark>Tipo Nulo</mark>** 

- <mark>None: representa a ausência de valor ou valor nulo</mark> 

Acompanhe um exemplo completo de tipos de dados: 

###### **<mark></> Código na área</mark>** 

_# Tipos numéricos_ inteiro = 10 decimal = 3.14 complexo = 2 + 3j _# Tipo string_ texto = "Python para Ciência de Dados" _# Tipo booleano_ verdadeiro = **True** falso = **False** 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**27** 



_# Tipos de coleção_ lista = [1, 2, 3, 4, 5] tupla = (1, 2, 3, 4, 5) conjunto = {1, 2, 3, 3, 4} dicionario = {"nome": "Ana", "idade": 25} _# Tipo nulo_ nulo = **None** _# Exibindo os valores e tipos_ print(type(inteiro), inteiro) print(type(decimal), decimal) print(type(complexo), complexo) print(type(texto), texto) print(type(verdadeiro), verdadeiro) print(type(lista), lista) print(type(tupla), tupla) print(type(conjunto), conjunto) print(type(dicionario), dicionario) print(type(nulo), nulo) 

##### **Controle de Fluxo** 

O controle de fluxo permite que o programa tome decisões e execute diferentes blocos de código dependendo das condições. Sobre as condicionais ( **if** , **elif** , **else** ): 

**<mark>01</mark>** 

**if** 

**<mark>02</mark>** 

**elif** 

Executa um bloco de código se a condição for verdadeira. 

Define uma nova condição se a anterior for falsa. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**28** 





<!-- Start of picture text -->
else<br>03<br>Executa um bloco de código se todas as<br>condições anteriores forem falsas.<br><!-- End of picture text -->

A sintaxe básica é a seguinte: 



<!-- Start of picture text -->
</> Código na área<br>idade = 18<br>if  idade >= 18:<br>    print("Você é maior de idade.")<br>elif  idade >= 16:<br>    print("Você pode votar, mas não pode dirigir.")<br>else :<br>    print("Você é menor de idade.")<br><!-- End of picture text -->

Observe as características dos operadores relacionais e operadores lógicos: 

###### **<mark>Operadores Características</mark>** 

- **==** (igual) 

- ● **!=** (diferente) 

- **<mark>Operadores relacionais</mark>** ● **>** (maior que), < (menor que) ● **>=** (maior ou igual), **<=** (menor ou igual) 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**29** 



● **and** (e) ● **or** (ou) **<mark>Operadores lógicos</mark>** ● **not** (não) 

Confira um exemplo com operadores lógicos: 

**<mark></> Código na área</mark>** idade = 18 **if** idade >= 18: print("Você é maior de idade.") **elif** idade >= 16: print("Você pode votar, mas não pode dirigir.") **else** : print("Você é menor de idade.") 



<!-- Start of picture text -->
</> Código na área<br>idade = 20<br>tem_carteira =  True<br>if  idade >= 18 and  tem_carteira:<br>    print("Pode dirigir.")<br>else :<br>    print("Não pode dirigir.")<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**30** 



Já os laços de repetição ( **for** , **while** ) permitem repetir a execução de blocos de código. O laço for é usado para iterar sobre sequências como listas, tuplas, strings e intervalos numéricos. 

A sintaxe básica é esta: 

**<mark></> Código na área</mark>** _# Iterando sobre uma lista_ numeros = [1, 2, 3, 4, 5] **for** numero **in** numeros: print(numero) 

Observe um exemplo com range(): 

**<mark></> Código na área</mark>** _# Usando a função range() para gerar uma sequência de números_ **for** i **in** range(5): _# Gera os números de 0 a 4_ print(i) 

O laço while executa um bloco de código, enquanto a condição especificada for verdadeira. 

A sintaxe básica é: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**31** 





<!-- Start of picture text -->
</> Código na área<br>contador = 0<br>while  contador < 5:<br>    print(contador)<br>    contador += 1<br><!-- End of picture text -->

E o uso do break e continue funciona da seguinte maneira: 



<!-- Start of picture text -->
break continue<br>Interrompe o laço  Pula a execução do bloco<br>imediatamente. atual e continua com a<br>próxima iteração.<br><!-- End of picture text -->

###### **<mark></> Código na área</mark>** 



<!-- Start of picture text -->
for  numero  in  range(10):<br>if  numero == 5:<br>break # Interrompe o laço quando o número for 5<br>    print(numero)<br>print("Fim do laço.")<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de** 

**32** 

**Dados -** Curso Técnico em Informática para Internet 



##### **<mark>Funções</mark>** 

As funções permitem organizar o código em blocos reutilizáveis. Elas tornam o código mais legível, modular e eficiente. 

A respeito das **funções simples** , para definir uma função em Python, usamos a palavra-chave def. Sintaxe básica: 

###### **<mark></> Código na área</mark>** 

**def saudacao** (nome): """Função que exibe uma saudação personalizada.""" print(f"Olá, {nome}!") _# Chamando a função_ saudacao("Ana") 

As **funções com retorno** dizem respeito às funções que podem retornar um valor 

usando a palavra-chave return. 

###### **<mark></> Código na área</mark>** 

**def soma** (a, b): """Função que retorna a soma de dois números.""" **return** a + b resultado = soma(3, 5) print(f"A soma é: {resultado}") 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**33** 



Já as **funções com parâmetros opcionais** são usadas para definir parâmetros com valores padrão, a fim de torná-los opcionais. 

###### **<mark></> Código na área</mark>** 



<!-- Start of picture text -->
def apresentar (nome, idade=18):<br>"""Função com parâmetro opcional."""<br>    print(f"Nome: {nome}, Idade: {idade}")<br>apresentar("Carlos")   # Usa o valor padrão para idade<br>apresentar("Ana", 25)   # Sobrescreve o valor padrão<br><!-- End of picture text -->

Por fim, as funções com número variável de argumentos envolvem: 

- *args permite passar vários argumentos posicionais. 

- **kwargs permite passar vários argumentos nomeados. 

###### **<mark></> Código na área</mark>** 



<!-- Start of picture text -->
def apresentar (nome, idade=18):<br>"""Função com parâmetro opcional."""<br>    print(f"Nome: {nome}, Idade: {idade}")<br>apresentar("Carlos")   # Usa o valor padrão para idade<br>apresentar("Ana", 25)   # Sobrescreve o valor padrão<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**34** 





<!-- Start of picture text -->
</> Código na área<br>def soma_total (*numeros):<br>"""Soma uma quantidade variável de números."""<br>return  sum(numeros)<br>print(soma_total(1, 2, 3, 4, 5))   # 15<br></> Código na área<br>def exibir_informacoes (**info):<br>"""Exibe informações de forma flexível."""<br>for  chave, valor  in  info.items():<br>        print(f"{chave}: {valor}")<br>exibir_informacoes(nome="Ana", idade=25, cidade="São Paulo")<br><!-- End of picture text -->

##### **Vetores** 

Os vetores são estruturas fundamentais em programação, especialmente em Ciência de Dados, pois permitem armazenar e manipular coleções ordenadas de valores. Em Python, os vetores podem ser representados de diversas formas, sendo as mais comuns o uso de **listas** e, posteriormente, o uso da biblioteca **NumPy** , que oferece recursos avançados para operações matemáticas. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**35** 



**Em Python, os vetores podem ser criados usando listas, que permitem armazenar vários valores em uma única variável.** 

Agora você conhecerá o conceito básico de vetores usando listas de Python. Em seguida, acompanhará o uso de **NumPy** , que é mais eficiente para cálculos em grandes conjuntos de dados. 

##### **Operações Básicas com Vetores** 

Os vetores permitem realizar diversas operações úteis, como acessar elementos, calcular a soma e o tamanho e iterar sobre seus valores. Cada elemento em um vetor tem uma posição (ou índice), começando em 0. 

###### **<mark></> Código na área</mark>** 

_# Acessando elementos pelo índice_ print("Primeiro elemento:", vetor[0]) _# Índice 0_ print("Último elemento:", vetor[-1]) _# Índice negativo para o último elemento_ 

Podemos usar um laço for para percorrer todos os elementos de um vetor. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**36** 





<!-- Start of picture text -->
</> Código na área<br># Iterando sobre o vetor<br>for  elemento  in  vetor:<br>    print(elemento, end=" ")<br><!-- End of picture text -->

As listas permitem realizar operações básicas, embora não sejam tão eficientes quanto os vetores do **NumPy** . 



<!-- Start of picture text -->
</> Código na área<br># Soma dos elementos<br>soma = sum(vetor)<br>print("Soma dos elementos:", soma)<br># Tamanho do vetor<br>tamanho = len(vetor)<br>print("Tamanho do vetor:", tamanho)<br># Média dos elementos<br>media = soma / tamanho<br>print("Média dos elementos:", media)<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**37** 



### **<mark>NumPy: Arrays e operações básicas</mark>** 

O **NumPy** (Numerical Python) é uma biblioteca otimizada para cálculos matemáticos, oferecendo suporte para arrays multidimensionais e funções de álgebra linear, estatísticas e transformações matemáticas. 

##### **Arrays em NumPy** 

Em NumPy, os vetores são chamados de **arrays** . Eles são mais eficientes do que as listas comuns do Python, especialmente para operações numéricas. 

###### **<mark></> Código na área</mark>** 

_# Array unidimensional (vetor)_ vetor = np.array([1, 2, 3, 4, 5]) print("Vetor:", vetor) _# Array bidimensional (matriz)_ matriz = np.array([[1, 2, 3], [4, 5, 6]]) print("Matriz:\n", matriz) _# Array com valores zeros ou uns_ zeros = np.zeros(5) uns = np.ones(5) print("Zeros:", zeros) print("Uns:", uns) _# Array com uma sequência de números_ sequencia = np.arange(1, 11, 2) _# De 1 a 10, pulando de 2 em 2_ print("Sequência:", sequencia) 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**38** 



Os arrays do NumPy permitem realizar operações matemáticas de forma rápida e eficiente, sem a necessidade de laços. 

###### **<mark></> Código na área</mark>** 

_# Arrays para operações_ a = np.array([1, 2, 3, 4, 5]) b = np.array([10, 20, 30, 40, 50]) _# Operações básicas_ soma = a + b subtracao = a - b multiplicacao = a * b divisao = a / b print("Soma:", soma) print("Subtração:", subtracao) print("Multiplicação:", multiplicacao) print("Divisão:", divisao) 

NumPy oferece diversas funções prontas para cálculos estatísticos e matemáticos. 

###### **<mark></> Código na área</mark>** 

_# Dados de exemplo_ dados = np.array([1, 2, 3, 4, 5, 6, 7, 8, 9]) _# Estatísticas básicas_ media = np.mean(dados) mediana = np.median(dados) 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**39** 



desvio_padrao = np.std(dados) soma_total = np.sum(dados) minimo = np.min(dados) maximo = np.max(dados) print("Média:", media) print("Mediana:", mediana) print("Desvio Padrão:", desvio_padrao) print("Soma:", soma_total) print("Mínimo:", minimo) print("Máximo:", maximo) 

Os arrays podem ser indexados e fatiados de maneira similar às listas, mas com mais eficiência. 

**<mark></> Código na área</mark>** 

_# Array de exemplo_ vetor = np.array([10, 20, 30, 40, 50, 60]) _# Acessando elementos_ print("Primeiro elemento:", vetor[0]) print("Último elemento:", vetor[-1]) _# Fatiamento_ print("Elementos do índice 1 ao 4:", vetor[1:5]) print("Elementos até o índice 3:", vetor[:4]) print("Elementos do índice 3 em diante:", vetor[3:]) 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**40** 



As vantagens do NumPy são: 

Mais rapidez e eficiência do que as listas comuns do Python. 

- Suporta operações matemáticas vetorizadas sem a necessidade de laços. 

<mark>Ideal para cálculos científ</mark> i <mark>cos, estatísticas e álgebra linear.</mark> 

**Pandas: DataFrames e Manipulação de Dados** 

O **Pandas** é a principal biblioteca para manipulação de dados em Python. Seu principal recurso é o **DataFrame** , uma estrutura de dados bidimensional semelhante a uma tabela do Excel ou uma tabela SQL. 



- A estruturas de dados no Pandas é a seguinte: ● **Series** : um vetor unidimensional com rótulos (índices). 

- ● **DataFrame** : uma tabela bidimensional com linhas e colunas, semelhante a uma planilha. 

**<mark></> Código na área</mark>** 

**import** pandas **as** pd 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**41** 



Criando uma série: 

###### **<mark></> Código na área</mark>** 

_# Série simples_ serie = pd.Series([10, 20, 30, 40, 50]) print("Série:\n", serie) 

A seguir, confira um exemplo prático de como elaborar DataFrames, um dos principais elementos para manipulação de dados em Python. 

**<mark></> Código na área</mark>** 

Os DataFrames podem ser criados a partir de listas, dicionários ou arquivos externos. _# Criando um DataFrame a partir de um dicionário_ dados = { "Nome": ["Ana", "Bruno", "Carlos", "Diana"], "Idade": [25, 30, 35, 28], "Cidade": ["São Paulo", "Rio de Janeiro", "Belo Horizonte", "Curitiba"] } df = pd.DataFrame(dados) print("DataFrame:\n", df) 

O Pandas facilita a importação e exportação de dados em diversos formatos, como CSV e Excel. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**42** 





<!-- Start of picture text -->
</> Código na área<br>JSON.<br># Lendo um arquivo CSV<br>df = pd.read_csv("arquivo.csv")<br># Salvando um DataFrame em um arquivo CSV<br>df.to_csv("saida.csv", index= False )<br><!-- End of picture text -->

No Google Colab, é possível fazer o upload de arquivos diretamente para o ambiente de execução. 

Conheça alguns exemplos de aplicação dos códigos em DataFrames: 



<!-- Start of picture text -->
</> Código na área<br># Exibindo as primeiras linhas do DataFrame<br>print(df.head())<br># Exibindo informações gerais<br>print(df.info())<br># Descrevendo as estatísticas básicas<br>print(df.describe())<br><!-- End of picture text -->

Acessando colunas específicas: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**43** 



###### **<mark></> Código na área</mark>** 

print(df["Nome"]) _# Acessa a coluna Nome_ print(df[["Nome", "Idade"]]) _# Acessa múltiplas colunas_ 

###### Acessando linhas específicas: 

###### **<mark></> Código na área</mark>** 

print(df.iloc[0]) _# Acessa a primeira linha pelo índice numérico_ print(df.loc[0]) _# Acessa a primeira linha pelo índice do DataFrame_ 

O Pandas permite realizar transformações nos dados de forma simples e rápida. 

###### **<mark></> Código na área</mark>** 

_# Adicionando uma nova coluna_ df["Salario"] = [3000, 4000, 5000, 3500] print(df) 

_# Filtrando dados_ df_filtrado = df[df["Idade"] > 30] print(df_filtrado) _# Calculando estatísticas_ media_idade = df["Idade"].mean() print("Média de idade:", media_idade) 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**44** 



Assim como os arrays do NumPy, os DataFrames do Pandas permitem acessar partes específicas dos dados. 

###### **<mark></> Código na área</mark>** 

_# Acessando uma célula específica_ print(df.at[1, "Nome"]) _# Acessando um subconjunto de linhas e colunas_ print(df.iloc[1:3, 0:2]) _# Linhas de 1 a 2, colunas de 0 a 1_ print(df.loc[0:2, ["Nome", "Cidade"]]) _# Linhas de 0 a 2, colunas específicas_ 

O Pandas oferece funções simples para identificar e tratar valores ausentes. 

###### **<mark></> Código na área</mark>** 

_# Verificando valores ausentes_ print(df.isnull().sum()) _# Removendo linhas com valores ausentes_ df_limpo = df.dropna() 

_# Preenchendo valores ausentes_ 

df_preenchido = df.fillna("Desconhecido") 

As bibliotecas **NumPy** e **Pandas** são ferramentas indispensáveis em Ciência de Dados. O **NumPy** oferece arrays eficientes para cálculos numéricos, enquanto o 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**45** 



**Pandas** facilita a manipulação de tabelas e séries de dados. O domínio dessas bibliotecas permite realizar análises exploratórias, limpar e transformar dados, e preparar conjuntos de dados para modelagem em Machine Learning. 

A seguir, você poderá explorar o pré-processamento de dados e a estatística descritiva, utilizando o que aprendemos até agora com o **NumPy** e o **Pandas** . 

## **ETL e Pré-Processamento de Dados** 

O processo de **ETL (Extract, Transform, Load)** , ou **Extração, Transformação e Carga** , em português, é uma etapa essencial em projetos de Ciência de Dados e Business Intelligence (BI). 



Ele envolve a coleta de dados de diferentes fontes, o processamento e a transformação desses dados em um formato adequado e, por fim, o carregamento em um sistema de armazenamento para análise. 

O ETL garante que os dados estejam limpos, estruturados e prontos para serem usados em relatórios, dashboards e modelos de Machine Learning. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**46** 



### **<mark>Extração (Extract)</mark>** 

A etapa de **extração** consiste em coletar dados de diferentes fontes, como arquivos locais, bancos de dados e serviços online. Em Python, a biblioteca **Pandas** facilita a leitura de diversos formatos de arquivo, enquanto as bibliotecas **Requests** e **BeautifulSoup** são usadas para acessar APIs e realizar web scraping. 



<!-- Start of picture text -->
1 Arquivos locais (CSV, Excel, JSON)<br>Bancos de dados relacionais (MySQL,<br>2<br>PostgreSQL, SQL Server)<br>3 APIs de serviços online<br>Web Scraping (extração de dados de páginas<br>4<br>da web)<br><!-- End of picture text -->

O objetivo é reunir os dados necessários em seu formato original, preservando todas as informações relevantes. Observe a extração de arquivos locais: CSV, JSON e Excel. 

CSV (Comma-Separated Values): 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**47** 



CSV (Comma-Separated Values): 

###### **<mark></> Código na área</mark>** 

**import** pandas **as** pd _# Lendo um arquivo CSV_ df_csv = pd.read_csv("dados.csv") print(df_csv.head()) 

JSON (JavaScript Object Notation): 



<!-- Start of picture text -->
</> Código na área<br><!-- End of picture text -->

_# Lendo um arquivo JSON_ df_json = pd.read_json("dados.json") print(df_json.head()) 

Excel: 

###### **<mark></> Código na área</mark>** 

_# Lendo uma planilha Excel_ df_excel = pd.read_excel("dados.xlsx") print(df_excel.head()) 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**48** 



As **APIs (Application Programming Interfaces)** permitem acessar dados de 

serviços online de forma programática. A biblioteca **Requests** facilita esse processo. 

**<mark></> Código na área</mark> import** requests **import** pandas **as** pd _# Extraindo dados de uma API_ url = "https://jsonplaceholder.typicode.com/posts" response = requests.get(url) **if** response.status_code == 200: dados = response.json() df_api = pd.DataFrame(dados) print(df_api.head()) **else** : print("Erro ao acessar a API:", response.status_code) 

O **Web Scraping** é usado para extrair dados de páginas da web. Para isso, utilizamos 

as bibliotecas **BeautifulSoup** e **Selenium** . Com BeautifulSoup: 

**<mark></> Código na área</mark>** 

**from** bs4 **import** BeautifulSoup **import** requests _# Extraindo dados de uma página web_ url = "https://example.com" response = requests.get(url) soup = BeautifulSoup(response.content, "html.parser") 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**49** 





_# Coletando os títulos dos artigos_ titulos = [elemento.text **for** elemento **in** soup.find_all("h2")] print(titulos) 

Com Selenium (para páginas dinâmicas): 

**<mark></> Código na área</mark> from** selenium **import** webdriver _# Inicializando o navegador_ driver = webdriver.Chrome() driver.get("https://example.com") _# Extraindo o conteúdo_ elementos = driver.find_elements_by_tag_name("h2") titulos = [elemento.text **for** elemento **in** elementos] driver.quit() print(titulos) 

Cabe destacar as boas práticas na Extração de Dados: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**50** 





<!-- Start of picture text -->
1 2<br>Use APIs sempre que possível,<br>Sempre respeite os termos de uso<br>pois são mais estáveis e rápidas.<br>ao realizar web scraping.<br>3<br>Valide os dados extraídos para<br>garantir a qualidade.<br><!-- End of picture text -->

### **Transformação de Dados** 

A etapa de **transformação** é crucial para limpar e formatar os dados, tornando-os consistentes e prontos para análise. Utilizaremos a biblioteca **Pandas** para realizar operações como remoção de valores nulos, padronização de escalas e conversão de tipos de dados. 

A limpeza de dados inclui a remoção de Valores Nulos: 



<!-- Start of picture text -->
</> Código na área<br># Removendo linhas com valores nulos<br>df = df.dropna()<br># Preenchendo valores nulos com a média da coluna<br>df['coluna'] = df['coluna'].fillna(df['coluna'].mean())<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**51** 



Remoção de Duplicatas: 



<!-- Start of picture text -->
</> Código na área<br># Removendo linhas duplicadas<br>df = df.drop_duplicates()<br><!-- End of picture text -->

Tratamento de Inconsistências: 



<!-- Start of picture text -->
</> Código na área<br># Substituindo valores inválidos<br>df['categoria'] = df['categoria'].replace({'inválido': 'desconhecido'})<br><!-- End of picture text -->

A **normalização** e a **padronização** garantem que os dados estejam em escalas comparáveis, o que é essencial para modelos de Machine Learning. 

Normalização para o Intervalo [0, 1]: 

**<mark></> Código na área</mark> import** numpy **as** np df['valor_normalizado'] = (df['valor'] - df['valor'].min()) / (df['valor'].max() - df['valor'].min()) 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**52** 



Padronização com Média 0 e Desvio Padrão 1: 

**<mark></> Código na área</mark>** df['valor_padronizado'] = (df['valor'] - df['valor'].mean()) / df['valor'].std() 

Para a conversão de Tipos de Dados, manter os tipos de dados corretos é essencial, a fim de garantir o desempenho das operações. 



<!-- Start of picture text -->
</> Código na área<br># Convertendo uma coluna para o tipo numérico<br>df['idade'] = pd.to_numeric(df['idade'], errors='coerce')<br># Convertendo uma coluna para o formato de data<br>df['data'] = pd.to_datetime(df['data'], format='%d/%m/%Y')<br><!-- End of picture text -->

A criação de novas colunas pode enriquecer os dados e melhorar a performance dos modelos de Machine Learning. 

###### **<mark></> Código na área</mark>** 

_# Criando uma nova coluna baseada em condições_ df['faixa_etaria'] = df['idade'].apply( **lambda** x: 'Adulto' **if** x >= 18 **else** 'Menor') 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**53** 



_# Combinando colunas existentes_ df['nome_completo'] = df['nome'] + ' ' + df['sobrenome'] 

Boas práticas na transformação de dados: 



<!-- Start of picture text -->
Documente  Mantenha  Use funções<br>todas as  uma cópia dos  reutilizáveis<br>transformações  dados  para tornar o<br>realizadas. originais para  código mais<br>referência. limpo e<br>eficiente.<br><!-- End of picture text -->

### **Carga de Dados** 

A etapa de **carga** consiste em armazenar os dados transformados em arquivos ou bancos de dados para análise posterior. Em Python, o **Pandas** facilita o salvamento em diferentes formatos, enquanto o **SQLAlchemy** permite a integração com bancos de dados relacionais. 

**Deu bug?** 

**Como salvar dados em arquivos locais?** 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**54** 



Salvando em CSV: 



<!-- Start of picture text -->
</> Código na área<br>df.to_csv("dados_transformados.csv", index= False )<br>Salvando em Excel:<br></> Código na área<br>df.to_excel("dados_transformados.xlsx", index= False )<br>Salvando em JSON:<br></> Código na área<br>df.to_json("dados_transformados.json", orient="records")<br>O  armazenamento  em bancos de dados permite acessar grandes volumes de<br>dados de forma rápida e segura. O  SQLAlchemy  facilita a integração com diferentes<br>bancos, como SQLite e MySQL<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**55** 



###### **<mark></> Código na área</mark>** 

**import** sqlite3 

_# Conectando ao banco de dados SQLite_ conexao = sqlite3.connect("banco_de_dados.db") 

_# Salvando o DataFrame como uma tabela_ df.to_sql("tabela_dados", conexao, if_exists="replace", index= **False** ) _# Fechando a conexão_ conexao.close() 

Para integrar os dados com ferramentas de BI como Power BI ou Google Data Studio, é comum salvar os dados em arquivos CSV ou conectá-los diretamente ao banco de dados. 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**56** 







**Salve os dados em No Power BI, selecione um arquivo CSV. Obter Dados > Arquivo > Texto/CSV e importe o arquivo.** 

### **Automação do Processo ETL com Python** 

O processo ETL pode ser automatizado para que seja executado periodicamente, garantindo que os dados estejam sempre atualizados. 

**A automação do processo ETL (Extract, Transform, Load) é essencial para garantir que os dados sejam extraídos, transformados e carregados de maneira eficiente e periódica.** 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**57** 



Python oferece diversas ferramentas para automatizar esse processo, desde **agendadores de tarefas até RPA (Robotic Process Automation)** , que permite interagir com sistemas e aplicativos como se fosse um usuário humano. 

###### **Cyberpedia** 

**RPA:** tecnologia que permite criar bots de software para executar tarefas repetitivas de forma autônoma, como acessar sistemas, extrair dados, interagir com planilhas e até enviar relatórios automaticamente. 

A automação via RPA pode ser usada para: 

<mark>Baixar relatórios automaticamente de um sistema web.</mark> 

<mark>Ler e extrair dados de e-mails e anexos. Interagir com sites e preencher formulários.</mark> 

<mark>Automatizar o carregamento de dados em bancos e planilhas.</mark> 

Podemos automatizar o ETL utilizando **agendadores de tarefas** , como: 

**<mark>Cron Jobs</mark>** <mark>(Linux)</mark> **<mark>Task Scheduler</mark>** <mark>(Windows)</mark> 

**<mark>Scripts Python</mark>** <mark>executados periodicamente</mark> 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**58** 



Confira, a seguir, um **exemplo de automação do ETL** para rodar automaticamente 

uma vez por dia. 

###### **<mark></> Código na área</mark>** 

**import** pandas **as** pd **import** requests **import** sqlite3 **import** schedule **import** time **def etl_processo** (): print("Iniciando ETL...") _# 1. EXTRAÇÃO - Pegando dados de uma API_ url = "https://jsonplaceholder.typicode.com/posts" response = requests.get(url) dados = response.json() df = pd.DataFrame(dados) _# 2. TRANSFORMAÇÃO - Tratando os dados_ df = df[['userId', 'id', 'title', 'body']] df['title'] = df['title'].str.capitalize() df['body'] = df['body'].str.replace('\n', ' ') _# 3. CARGA - Salvando em um banco de dados SQLite_ conexao = sqlite3.connect("etlexemplo.db") df.to_sql("posts", conexao, if_exists="replace", index= **False** ) conexao.close() print("ETL concluído com sucesso!") _# Agendando para rodar diariamente às 08h00_ schedule.every().day.at("08:00").do(etl_processo) 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**59** 



**while True** : schedule.run_pending() time.sleep(60) _# Verifica a cada minuto se há alguma tarefa agendada para ser executada_ 

Se o processo ETL envolver **interação com aplicativos** , como abrir um navegador, fazer login em um site e baixar arquivos, podemos usar **RPA com Python** , por meio de bibliotecas como: 







**Selenium PyAutoGUI** **<mark>UiPath</mark>** Para interagir Para automação de Ferramenta automaticamente cliques e teclas no profissional de RPA, com navegadores e sistema operacional. com integração sites. Python. 

Exemplo 1: automação RPA para baixar arquivos da web. Este script usa **Selenium** para acessar um site, fazer login e baixar um arquivo. 

###### **<mark></> Código na área</mark>** 

**from** selenium **import** webdriver **from** selenium.webdriver.common.keys **import** Keys **import** time 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**60** 



_# Inicializando o navegador_ driver = webdriver.Chrome() driver.get("https://exemplo.com/login") _# Fazendo login automaticamente_ usuario = driver.find_element("id", "username") senha = driver.find_element("id", "password") botao_login = driver.find_element("id", "login-button") usuario.send_keys("meu_usuario") senha.send_keys("minha_senha") botao_login.click() time.sleep(5) _# Aguardar o login ser processado # Baixando um arquivo após o login_ botao_download = driver.find_element("id", "download-report") botao_download.click() time.sleep(10) _# Espera o download ser concluído_ driver.quit() 

Exemplo 2: Automação com PyAutoGUI para interagir com o sistema operacional. 

Este script simula **teclados** e **cliques** no Windows, útil para abrir aplicativos e mover arquivos. 

###### **<mark></> Código na área</mark>** 

**import** pyautogui **import** time 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**61** 



_# Abrir o Explorador de Arquivos (Windows)_ pyautogui.hotkey("win", "e") time.sleep(2) _# Navegar até uma pasta específica_ pyautogui.write("C:\\Usuarios\\Documentos\\Relatorios", interval=0.1) pyautogui.press("enter") _# Clicar em um arquivo específico_ time.sleep(2) pyautogui.click(x=300, y=200) _# Coordenadas do arquivo_ 

Quando usar automação ETL x RPA? 

|**Automação ETL**|**Automação RPA**|
|---|---|
|Melhor para processamento de<br>grandes volumes de dados|Melhor para tarefas manuais repetitivas|
|Usado para coletar e transformar dados|Usado para interagir com sistemas e<br>interfaces gráficas|
|Integração direta com APIs e|Substitui ações humanas (clicar, digitar,|
|bancos de dados|abrir programas)|
|Exemplo: extração e limpeza de dados de<br>um CSV|Exemplo: preenchimento de formulários<br>automaticamente|





**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**62** 



A automação do processo **ETL** com **Python** é essencial para garantir que os dados estejam sempre atualizados e preparados para análise. Já o **RPA** complementa essa automação, ao permitir que robôs interajam com sistemas e interfaces gráficas, substituindo tarefas manuais. 

**Ao combinar ETL com RPA, podemos criar processos totalmente automatizados, desde a extração de dados até a carga em bancos de dados ou ferramentas de BI.** 

A seguir, você conhecerá a **Estatística Descritiva e Visualização de Dados** , 

aplicando os conceitos de manipulação e transformação aprendidos até agora 

## **Estatística Descritiva e Visualização de Dados** 

A estatística é uma ciência essencial para a análise de dados, permitindo organizar, resumir e interpretar informações para compreender fenômenos e embasar a tomada de decisões. No contexto da ciência de dados, a estatística fornece as bases teóricas para identificar padrões, testar hipóteses e criar modelos preditivos. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**63** 





A estatística pode ser definida como o ramo da matemática dedicado ao estudo da coleta, organização, análise, interpretação e apresentação de dados. 

Ela é aplicada em diversas áreas do conhecimento, como economia, saúde, ciências sociais e tecnologia, desempenhando um papel crucial na era digital devido ao crescente volume de dados gerados diariamente. 

Segundo Triola (2018), a estatística é essencial para transformar dados brutos em informações úteis, permitindo que empresas, governos e pesquisadores tomem decisões embasadas em evidências. 

### **Diferença entre Estatística Descritiva e Inferencial** 

A estatística é geralmente dividida em duas áreas principais. No gráfico a seguir, é possível identificá-las: 

# **<mark>01</mark>** 

###### **<mark>Estatística Descritiva</mark>** 

Concentra-se em organização, resumo e apresentação dos dados coletados. 

Utiliza tabelas, gráficos e medidas numéricas (como média, mediana e desvio padrão) para descrever as características de um conjunto de dados. Por exemplo: em uma pesquisa de satisfação de clientes, a estatística descritiva é usada para calcular a porcentagem de clientes satisfeitos e visualizar os resultados em gráficos. 

**Tópicos Especiais em Informática para Internet - Ciência de** 

**64** 

**Dados -** Curso Técnico em Informática para Internet 



# **<mark>02</mark>** 

###### **<mark>Estatística Inferencial</mark>** 

Baseia-se em técnicas para fazer generalizações sobre uma população a partir de uma amostra. Utiliza conceitos como estimativas, testes de hipóteses e intervalos de confiança para tirar conclusões. Por exemplo: em uma pesquisa eleitoral, a estatística inferencial é usada para prever a intenção de voto de toda a população com base em uma amostra de eleitores. 

Essa divisão é fundamental porque, enquanto a estatística descritiva organiza os dados de forma compreensível, a inferencial permite extrapolar conclusões para além do que foi observado diretamente (Moore; McCabe; Craig, 2017). 

### **Importância da estatística para a Ciência de Dados** 

A estatística é indispensável na Ciência de Dados, pois fornece os métodos necessários para entender e interpretar os dados. Algumas das principais aplicações da estatística nesse campo incluem: 

###### **Identificação de Padrões** 

Permite detectar tendências e anomalias em grandes volumes 

de dados. 





**Validação de Modelos de Machine Learning** 

Ajuda a avaliar o desempenho dos modelos por meio de métricas como acurácia, precisão e recall. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**65** 



**Tomada de Decisão Baseada em Dados** 

Garante que as decisões sejam fundamentadas em evidências, reduzindo o impacto de vieses subjetivos. 





**Avaliação de Incertezas** Permite quantificar o grau de confiança nos resultados obtidos, essencial para prever eventos futuros. 

Como destaca Montgomery e Runger (2018), o conhecimento estatístico é essencial para qualquer profissional de Ciência de Dados, pois possibilita transformar dados em insights acionáveis e melhorar a eficácia dos modelos preditivos. 

## **<mark>Introdução aos Dados</mark>** 

Dados são registros brutos de eventos, características ou fatos que, isoladamente, não têm significado, mas, quando organizados e analisados, fornecem insights valiosos. Eles podem estar em diferentes formatos, como números, textos, imagens e vídeos. 

Segundo Davenport e Prusak (1998), os dados representam a base do processo de tomada de decisão nas organizações modernas, sendo o ponto de partida para a construção do conhecimento. 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**66** 



A qualidade dos dados é um fator determinante para o sucesso das análises, pois informações imprecisas ou incompletas podem levar a conclusões errôneas. 

### **<mark>Tipos de Dados</mark>** 

A classificação dos dados é essencial para definir os métodos de análise e as ferramentas estatísticas adequadas. Em Ciência de Dados, a escolha do tipo correto de dados impacta diretamente a construção de modelos e a interpretação dos resultados. Os dados podem ser agrupados em duas categorias principais: **qualitativos (categóricos)** e **quantitativos (numéricos)** . A seguir, serão detalhados cada tipo de dados com exemplos e principais aplicações. 

##### **<mark>Dados Qualitativos (Categóricos)</mark>** 

Os dados qualitativos representam características ou atributos que não podem ser quantificados diretamente, eles descrevem qualidades ou categorias e são frequentemente utilizados para classificar ou agrupar observações. Esse tipo de dado é essencial para entender características demográficas, preferências de consumidores, opiniões e outros aspectos subjetivos. 

##### **<mark>Subtipos de Dados Qualitativos</mark>** 

Os dados nominais não têm uma ordem natural ou hierarquia determinada. Por exemplo: 

**Tópicos Especiais em Informática para Internet - Ciência de** 

**67** 

**Dados -** Curso Técnico em Informática para Internet 



#### **01** 

###### **Cores** 

Vermelho, azul, verde. 

###### **Gênero** 

#### **02** 

Masculino, feminino, não binário. 

#### **03** 

###### **Estado civil** 

Solteiro, casado, divorciado. 

###### **Aplicações** 

**04** 

Classificação de clientes em grupos demográficos, categorização de produtos em um catálogo. 

#### **05** 

###### **Dados Ordinais** 

Têm uma ordem ou hierarquia, mas as diferenças entre os valores não são mensuráveis de forma precisa. 

###### Confira alguns exemplos: 

**<mark>01 Grau de satisfação</mark>** Ruim, regular, bom, excelente. 

**<mark>02 Escolaridade</mark>** Fundamental, médio, superior. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**68** 



**<mark>03 Nível de dor</mark>** 

<mark>Leve, moderada, intensa.</mark> 

**<mark>04 Aplicações</mark>** Avaliação de feedback de clientes, classificação de desempenho. 

##### **Dados Quantitativos (Numéricos)** 

Os dados quantitativos são representados por números e permitem realizar operações matemáticas, como soma, média e desvio padrão. Eles são fundamentais para análises estatísticas, modelagem preditiva e Machine Learning. Conheça os subtipos de Dados Quantitativos. 

Os **Dados Discretos** representam valores contáveis, geralmente, números inteiros, sem frações ou decimais. Exemplos: 

Número de filhos em uma família. 

Quantidade de produtos vendidos em um dia. 

Número de acessos a um site. 

Podem ser utilizados na contagem de eventos, análise de frequência de ocorrências, estatísticas de produção. 

Já os **Dados Contínuos** podem assumir qualquer valor dentro de um intervalo, incluindo frações e decimais. Exemplos: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**69** 



Altura de uma pessoa (1,75 m, 1,82 m). 

Peso de um objeto (3,2 kg, 4,75 kg). 

Temperatura ambiente (22,5 °C, 25,3 °C). 

Podem ser usados na análise de variações climáticas, medições físicas em processos industriais e monitoramento de sinais biométricos. 

Os **Dados Temporais** representam eventos ou medições registrados ao longo do tempo. Eles são essenciais para análises de séries temporais, previsão de tendências e monitoramento de desempenho. Eles apresentam uma sequência cronológica, com registros organizados em intervalos regulares (diário, mensal, anual) ou irregulares. Por exemplo: variação do preço de ações ao longo dos meses. 

Esses dados podem ser aplicados para: 

Previsão de vendas sazonais em empresas de varejo. 

Monitoramento de sensores em sistemas de IoT. 

Análise de tráfego em sites ao longo do dia. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**70** 



No caso dos **Dados Espaciais** , eles representam informações geográficas ou de localização, essenciais para mapear padrões e identificar relações em diferentes regiões. Eles incluem coordenadas geográficas (latitude e longitude) e informações associadas a áreas específicas. 

Por exemplo: localização de lojas de uma rede varejista. 

Esses dados podem ser aplicados para: 

Otimização de rotas para entregas logísticas. 

Mapeamento de áreas de risco em estudos ambientais. 

Análise de padrões de consumo em diferentes bairros. 

Os **dados binários (booleanos)** têm apenas dois valores possíveis, geralmente representados como verdadeiro/falso, sim/não ou 0/1. Eles são comuns em sistemas de decisão e algoritmos de classificação. Por exemplo: 

<mark>Cliente fez uma compra? (Sim/Não)</mark> 

<mark>Produto está em estoque? (Sim/Não)</mark> 

<mark>E-mail é spam? (Sim/Não)</mark> 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**71** 



Esses dados podem ser aplicados para: 

Filtragem de e-mails em sistemas de correio eletrônico. 

Identificação de fraudes em transações financeiras. 

Detecção de falhas em equipamentos industriais. 

Além da **classificação por natureza** , os dados podem ser agrupados de acordo com sua **organização** , conforme você poderá acompanhar na sequência: 

Esses dados são organizados em tabelas com linhas e colunas, facilitando o armazenamento e a análise. Por **<mark>Dados Estruturados</mark>** exemplo: planilha de vendas com nome do cliente, produto e valor da compra. 

Têm uma organização parcial, mas não seguem o **Dados** formato rígido de tabelas. Por exemplo: arquivos JSON, **Semiestruturados** XML e logs de sistemas. 

**<mark>Dados Não Estruturados</mark>** 

Não têm uma organização definida, exigindo técnicas específicas para análise. Por exemplo: textos em redes sociais, vídeos, imagens e áudios. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**72** 



## **Medidas de Tendência Central** 

As medidas de tendência central são estatísticas que representam o valor típico ou central de um conjunto de dados. Elas fornecem um resumo dos dados ao indicar o ponto em torno do qual os valores tendem a se concentrar. As três principais medidas de tendência central são **média** , **mediana** e **moda** , cada uma com características específicas e aplicações distintas. 

**Essas medidas são fundamentais na Ciência de Dados, pois ajudam a entender o comportamento geral dos dados, facilitando a interpretação e a tomada de decisões.** 

A escolha da medida adequada depende do tipo de dados e do objetivo da análise. 

### **<mark>Média</mark>** 

A média é a soma de todos os valores dividida pelo número de elementos do conjunto. Ela é a medida de tendência central mais utilizada, especialmente para dados quantitativos contínuos. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**73** 



Fórmula 



Onde: 



<!-- Start of picture text -->
●  é a média;<br>●<br>são os valores do conjunto;<br>● é o número total de elementos.<br><!-- End of picture text -->

Por exemplo: se os salários de cinco funcionários são R$ 2.000, R$ 3.000, R$ 4.500, R$ 5.000 e R$ 6.500, a média salarial é calculada desta foram: 



Observe as características da média: 

<mark>Fácil de calcular e interpretar.</mark> 

Representa o centro da distribuição de forma equilibrada quando não há outliers. 

Sensível a valores extremos (outliers), que podem distorcer o resultado. 

<mark>Nem sempre é representativa em distribuições assimétricas.</mark> 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**74** 



### **<mark>Mediana</mark>** 

A mediana é o valor central de um conjunto de dados ordenados. Ela divide os dados em duas metades iguais, sendo uma medida mais robusta em relação a outliers. Como calcular: 

Para um número ímpar de elementos, a mediana é o valor do meio. 

Para um número par de elementos, a mediana é a média dos dois valores centrais. 

Exemplo (número ímpar de elementos) - notas de cinco alunos: 7, 8, 9, 10, 10. 



Exemplo (número par de elementos) - notas de seis alunos: 7, 8, 9, 10, 10, 10. 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**75** 



### **<mark>Moda</mark>** 

A moda é o valor que ocorre com maior frequência em um conjunto de dados. Ela é a única medida de tendência central aplicável a dados qualitativos, além de ser útil para identificar padrões de repetição. 

Exemplo (dados qualitativos) - cores preferidas de um grupo de pessoas: azul, azul, verde, vermelho, azul, verde. 



Exemplo (dados quantitativos) - notas de uma turma: 7, 8, 8, 9, 9, 9, 10. 



Distribuições com múltiplas modas: 

**<mark>01</mark>** 

**<mark>Unimodal 02 Bimodal</mark>** Apenas um valor ocorre com Dois valores têm a mesma maior frequência. frequência máxima. 

**<mark>03 Multimodal</mark>** Mais de dois valores têm a mesma frequência máxima. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**76** 



Suas vantagens e desvantagens são: 

###### **<mark>Vantagens</mark>** 

###### **<mark>Desvantagens</mark>** 

Simples de identificar em conjuntos Pode não existir ou não ser única em alguns conjuntos de dados. pequenos. Útil para descrever categorias e identificar Não leva em conta a magnitude dos valores comuns. valores, apenas a frequência. 

A escolha da medida de tendência central depende da natureza dos dados e do objetivo da análise: 



<!-- Start of picture text -->
1 Use a  média  quando os dados forem<br>quantitativos e simétricos, sem valores extremos.<br>Pref i ra a  mediana  quando houver outliers ou<br>2<br>quando a distribuição for assimétrica.<br>3 Utilize a  moda  para identif i car valores mais<br>frequentes ou para descrever dados qualitativos.<br><!-- End of picture text -->

Vamos a um exemplo prático? 

Em um conjunto de salários de uma empresa, a média pode ser distorcida por um executivo com remuneração muito alta. Nesse caso, a mediana fornece uma visão mais realista do salário típico dos funcionários. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**77** 



**As medidas de dispersão são estatísticas que indicam o grau de variação ou espalhamento dos dados em torno de uma medida de tendência central, como a média ou a mediana.** 

Elas são essenciais para compreender a distribuição dos dados, pois dois conjuntos com a mesma média podem ter comportamentos completamente diferentes se a dispersão for distinta. As principais medidas de dispersão são: variância, desvio padrão, amplitude e intervalo interquartílico. 

Aplicação Prática em Python: 

###### **<mark></> Código na área</mark>** 

**import** pandas **as** pd **import** numpy **as** np _# Dados de exemplo_ dados = [2, 3, 4.5, 5, 6.5, 10] _# Média_ media = np.mean(dados) _# Mediana_ mediana = np.median(dados) _# Moda_ moda = pd.Series(dados).mode().values[0] 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**78** 



_# Resultados_ print(f"Média: {media}") print(f"Mediana: {mediana}") print(f"Moda: {moda}") 

Resultado esperado: 

###### **<mark></> Código na área</mark>** 

Média: 5.666666666666667 Mediana: 4.75 Moda: 2.0 

### **Medidas de Dispersão** 

As medidas de dispersão são estatísticas que indicam o grau de variação ou espalhamento dos dados em torno de uma medida de tendência central, como a média ou a mediana. Elas são essenciais para compreender a distribuição dos dados, pois dois conjuntos com a mesma média podem ter comportamentos completamente diferentes se a dispersão for distinta. As principais medidas de dispersão são: **variância** , **desvio padrão** , **amplitude** e **intervalo interquartílico** . 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**79** 



##### **<mark>Variância</mark>** 

A variância mede o quão distantes os valores estão da média. Ela é calculada somando-se os quadrados das diferenças entre cada valor e a média, dividindo-se o resultado pelo número total de elementos (ou pelo número de elementos menos um, no caso de uma amostra). 

Fórmula para uma população: 



Fórmula para uma amostra: 



Em que: 



<!-- Start of picture text -->
1<br>é a variância populacional;<br>2 é a variância amostral;<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**80** 





<!-- Start of picture text -->
3<br>são os valores do conjunto de dados;<br>4 é a média;<br>5 é o número total de elementos.<br><!-- End of picture text -->

Confira um exemplo: 

Considerando o conjunto de dados {2,4,6,8,10}, calcule a variância. 



Agora, calculamos as diferenças ao quadrado: 



Dividindo pelo número de elementos: 



A variância é 8, indicando o grau de dispersão dos dados em relação à média. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**81** 



##### **<mark>Desvio Padrão</mark>** 

O desvio padrão é a raiz quadrada da variância. Ele é mais fácil de interpretar, pois está na mesma unidade dos dados originais. Um desvio padrão baixo indica que os valores estão próximos da média, enquanto um desvio padrão alto indica maior variação. 

Fórmula para uma população: 



Fórmula para uma amostra: 



Por exemplo: 

Utilizando o mesmo conjunto de dados anterior {2,4,6,8,10}: 



O desvio padrão é aproximadamente 2,83, indicando que, em média, os valores se desviam da média em 2,83 unidades. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**82** 



##### **<mark>Amplitude</mark>** 

A amplitude é a diferença entre o maior e o menor valor do conjunto de dados. Ela é uma medida simples e rápida de dispersão, mas não considera como os valores estão distribuídos entre esses extremos. 

A fórmula é: 



Por exemplo, para o conjunto {2,4,6,8,10}: 



##### **Intervalo Interquartílico (IQR)** 

O intervalo interquartílico mede a dispersão dos dados ao redor da mediana, excluindo os valores extremos. Ele é calculado como a diferença entre o terceiro quartil ( ) e o primeiro quartil ( ). 

A fórmula é: 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**83** 



Por exemplo, dado o conjunto {2,4,6,8,10}: 



= 4 (25% dos dados estão abaixo de 4) 



= 8 (75% dos dados estão abaixo de 8) 

Observe o exemplo a seguir: 



Note que o intervalo interquartílico é 4, indicando a dispersão dos valores centrais. 

## **Comparação das Medidas de Dispersão** 

Observe, agora, as características das medidas de dispersão. 

**<mark>Medida Vantagens Desvantagens Aplicações</mark>** <mark>Variância</mark> Mede o Difícil de Controle de espalhamento em interpretar devido qualidade, análise torno da média às unidades ao de risco quadrado 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**84** 



|Desvio Padrão|Fácil de interpretar,|Sensível a outliers|Avaliação de|
|---|---|---|---|
||na mesma unidade||desempenho,|
||dos dados||variabilidade em|
||||processos|
|Amplitude|Simples de calcular|Influenciada por|Comparação rápida|
||e entender|valores extremos|entre conjuntos de|
||||dados|
|Intervalo|Não é afetado por|Não considera toda|Análise de renda,|
|Interquartílico|outliers, foca nos|a distribuição dos|estudo de tempos|
||valores centrais|dados|de espera|



Confira o exemplo a seguir: 



Elaborada pelos autores (2025). 

Verifique a aplicação Prática em Python: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**85** 





<!-- Start of picture text -->
</> Código na área<br>import numpy as np<br>import pandas as pd<br># Conjunto de dados<br>dados = [2, 4, 6, 8, 10]<br># Variância e desvio padrão<br>variancia = np.var(dados, ddof=0)  # População<br>desvio_padrao = np.std(dados, ddof=0)<br># Amplitude<br>amplitude = max(dados) - min(dados)<br># Intervalo Interquartílico<br>q1 = np.percentile(dados, 25)<br>q3 = np.percentile(dados, 75)<br>iqr = q3 - q1<br># Resultados<br>print(f"Variância: {variancia}")<br>print(f"Desvio Padrão: {desvio_padrao}")<br>print(f"Amplitude: {amplitude}")<br>print(f"Intervalo Interquartílico (IQR): {iqr}")<br><!-- End of picture text -->

Saída esperada: 

**Tópicos Especiais em Informática para Internet - Ciência de** 

**86** 

**Dados -** Curso Técnico em Informática para Internet 



###### **<mark></> Código na área</mark>** 

Variância: 8.0 Desvio Padrão: 2.8284271247461903 Amplitude: 8 Intervalo Interquartílico (IQR): 4.0 

### **Quando utilizar cada Medida de Dispersão?** 

As medidas de dispersão complementam as medidas de tendência central, proporcionando uma visão mais completa dos dados. Enquanto média, mediana e moda indicam o valor típico de um conjunto, a variância, o desvio padrão, a amplitude e o IQR mostram o grau de variação desses valores. 

Combinadas, essas métricas permitem entender não apenas onde os dados se concentram, mas também o quão distantes eles estão desse ponto central, o que é essencial para análises estatísticas, modelagem preditiva e tomada de decisões baseada em dados. Avalie, a seguir como cada uma dessas medidas pode ser aplicada na prática: 

###### **<mark>01</mark> Variância e Desvio Padrão** 

Use-os quando quiser medir o espalhamento dos dados em torno da média. O desvio padrão é mais interpretável, pois está na mesma unidade dos dados. 

###### **<mark>02 Amplitude</mark>** 

É útil para uma visão rápida da variação total, mas pode ser distorcida por valores extremos. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**87** 



###### **<mark>03</mark> Intervalo Interquartílico (IQR)** 

É ideal quando há outliers, pois foca na dispersão dos valores centrais, ignorando os extremos. 

### **Distribuição de Dados** 

A distribuição de dados descreve a forma como os valores de um conjunto estão organizados, indicando a frequência com que eles ocorrem em diferentes intervalos. Compreender a distribuição é essencial para identificar padrões, prever 

comportamentos futuros e aplicar corretamente técnicas estatísticas e de Machine Learning. 

Você conhecerá, agora, os principais tipos de distribuição: distribuição normal, distribuição assimétrica e a identificação de outliers. 

##### **<mark>Distribuição Normal</mark>** 

A distribuição normal, também chamada de distribuição Gaussiana, é uma das mais importantes na estatística devido à sua ampla aplicação. Ela tem um formato de sino simétrico em torno da média, onde a maioria dos valores se concentra próxima ao centro e a frequência diminui à medida que se afasta da média. 

As características principais são: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**88** 



A curva é simétrica em relação à média. 

A média, a mediana e a moda são iguais. 

A maior parte dos dados (aproximadamente 68%) está dentro de um desvio padrão da média, 95% dentro de dois desvios padrões e 99,7% dentro de três desvios padrões (Regra Empírica ou Regra 68-95-99,7). 

Compare as informações acima com o gráfico a seguir: 



Elaborada pelos autores (2025). 

Agora, observe a fórmula da Distribuição Normal: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**89** 





Em que: 



<!-- Start of picture text -->
1 é o valor da variável<br>2 é a média<br>3<br>é o desvio padrão<br>4 é a base do logaritmo natural (  )<br>5 é o número pi (  )<br><!-- End of picture text -->

Por exemplo: a altura das pessoas em uma população geralmente segue uma distribuição normal. Se a altura média é de 170 cm, com um desvio padrão de 10 cm, aproximadamente 68% das pessoas terão entre 160 cm e 180 cm. 

Gráfico da Distribuição Normal em Python: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**90** 





<!-- Start of picture text -->
</> Código na área<br>#Gráfico da Distribuição Normal em Python:<br>import numpy as np<br>import matplotlib.pyplot as plt<br>import scipy.stats as stats<br># Dados para o gráfico<br>mu, sigma = 0, 1  # Média e desvio padrão<br>x = np.linspace(-4, 4, 100)<br>y = stats.norm.pdf(x, mu, sigma)<br># Plotagem<br>plt.plot(x, y)<br>plt.title('Distribuição Normal Padrão')<br>plt.xlabel('Valores')<br>plt.ylabel('Densidade de Probabilidade')<br>plt.show()<br><!-- End of picture text -->

###### Observe a aplicação no gráfico a seguir: 



<!-- Start of picture text -->
Elaborada pelos autores (2025).<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**91** 



##### **<mark>Distribuição Assimétrica</mark>** 

Quando a distribuição não é simétrica em torno da média, ela é chamada de assimétrica. A assimetria pode afetar a escolha das medidas de tendência central, tornando a média menos representativa. Existem dois tipos principais, a primeira é assimetria positiva (à direita): 

A cauda da distribuição se estende para o lado direito. 

A média é maior que a mediana, que é maior que a moda. Exemplo: distribuição da renda em uma população em que poucos indivíduos têm rendimentos muito altos. 

E a outra é a assimetria negativa (à esquerda). Suas principais características são: 

A cauda da distribuição se estende para o lado esquerdo. 

A média é menor que a mediana, que é menor que a moda. 

Exemplo: idade de aposentadoria, pois a maioria das pessoas se aposenta em uma faixa etária similar, com poucos se aposentando muito cedo. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**92** 



Por exemplo: 



Elaborada pelos autores (2025). 

### **Outliers e sua Identificação** 

Os outliers são valores que se desviam significativamente da maioria dos dados. Eles podem ocorrer devido a erros de medição, anomalias ou eventos raros e, em alguns casos, podem distorcer análises e modelos estatísticos. Por isso, é crucial identificá-los e decidir se devem ser mantidos ou removidos. 

##### **<mark>Métodos para Identif</mark> i** **<mark>cação de Outliers</mark>** 

O **Método do Intervalo Interquartílico (IQR)** utiliza o primeiro quartil ( ) e o terceiro quartil ( ) para definir limites além dos quais os valores são considerados outliers. Sua fórmula é: 





Qualquer valor fora desses limites é considerado um outlier. Um exemplo em Python: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**93** 





<!-- Start of picture text -->
</> Código na área<br># Conjunto de dados com outliers<br>dados = [10, 12, 13, 13, 14, 15, 16, 18, 100]<br># Cálculo do IQR<br>q1 = np.percentile(dados, 25)<br>q3 = np.percentile(dados, 75)<br>iqr = q3 - q1<br># Limites<br>limite_inferior = q1 - 1.5 * iqr<br>limite_superior = q3 + 1.5 * iqr<br># Identificação dos outliers<br>outliers = [x for x in dados if x < limite_inferior or x > limite_superior]<br>print("Outliers:", outliers)<br>Resultado esperado:<br></> Código na área<br>Outliers: [100]<br><!-- End of picture text -->

###### Resultado esperado: 

O **boxplot** é uma representação gráfica que destaca a mediana, os quartis e os outliers de um conjunto de dados. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**94** 





Elaborada pelos autores (2025). 

O Z-score mede o número de desvios padrões que uma medida está distante da média. Medidas cujo Z-score é superior a 3 ou inferior a -3 são geralmente considerados outliers. 



**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**95** 



A compreensão da distribuição dos dados é essencial para aplicar corretamente as técnicas estatísticas e construir modelos preditivos eficazes. A distribuição normal é a mais comum, mas é importante reconhecer e lidar com distribuições assimétricas e outliers. Ferramentas gráficas, como histogramas e boxplots, são fundamentais para visualizar a forma dos dados, enquanto métodos como o IQR e o Z-score ajudam a identificar valores atípicos que podem influenciar as análises. 

## **Representação gráfica dos dados** 

A representação gráfica é essencial na estatística e na ciência de dados, pois facilita a visualização de padrões, tendências e relações nos dados. Neste tópico, abordaremos os principais tipos de gráficos usados em análise de dados, explicando quando e como utilizá-los: 



<!-- Start of picture text -->
1<br>Histogramas<br>2 Boxplots<br>3 Scatter Plots (Gráf i cos de Dispersão)<br>4 Gráf i cos de Barras<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**96** 



###### **5** **<mark>Gráf</mark> i** **<mark>cos de Setores (Pizza)</mark>** 

### **Histogramas** 

O histograma é um gráfico de barras que representa a distribuição de frequências de um conjunto de dados quantitativos. Cada barra representa a quantidade de valores que pertencem a um determinado intervalo. O histograma é: 

<mark>Ideal para visualizar a distribuição dos dados e sua dispersão.</mark> Útil para identificar a forma da distribuição (normal, assimétrica etc.) e detectar outliers. 

Confira um exemplo em Python: 

###### **<mark></> Código na área</mark>** 

import matplotlib.pyplot as plt import numpy as np 

# Dados simulados 

dados = np.random.normal(loc=50, scale=10, size=1000) 

# Criando o histograma plt.hist(dados, bins=20, color='skyblue', edgecolor='black') plt.title('Histograma da Distribuição dos Dados') plt.xlabel('Valor') plt.ylabel('Frequência') plt.show() 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**97** 



Saiba como aplicar em um gráfico: 



Elaborada pelos autores (2025). 

Quando usar? Ao analisar a distribuição de dados contínuos, como alturas, pesos ou tempos de resposta. 

### **<mark>Boxplots (Gráf</mark> i** **<mark>co de Caixa)</mark>** 

O boxplot, ou gráfico de caixa, resume a distribuição de um conjunto de dados, 

mostrando a mediana, os quartis e possíveis outliers. Seus elementos principais são: 

Caixa central: representa o intervalo interquartílico (IQR, entre Q1 e Q3). 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**98** 



Linha dentro da caixa: representa a mediana. 

"Bigodes": se estendem até os valores mínimos e máximos **Tópicos Especiais em Informática para Internet - Ciência de** dentro de 1,5 vezes o IQR. **Dados - Curso Técnico em Informática para Internet** 

<mark>Pontos fora dos bigodes: Representam outliers.</mark> 

Exemplo em Python: 

**<mark></> Código na área</mark>** import matplotlib.pyplot as plt import numpy as np # Dados simulados dados = np.random.normal(loc=50, scale=10, size=100) #incluindo outlier dados = np.append(dados, 100) # Criando o boxplot plt.boxplot(dados) plt.title('Boxplot da Distribuição dos Dados') plt.show() 

Observe um exemplo a seguir: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**99** 





Elaborada pelos autores (2025). 

Quando usar? Para visualizar a dispersão dos dados, identificar outliers e comparar diferentes grupos. 

### **Scatter Plots (Gráficos de Dispersão)** 

O scatter plot exibe a relação entre duas variáveis quantitativas, com cada ponto representando uma observação. É útil para identificar correlações e padrões. Suas características são: 

Eixo X: variável independente. 

**<mark>Dados Qualitativos (Categóricos)<</mark>** Eixo Y: variável dependente. **Tópicos Especiais em Informática para Internet - Ciência de** 

**Dados - Curso Técnico em Informática para Internet** Cada ponto no gráfico representa uma combinação de valores X <mark>e Y.</mark> 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**100** 



Exemplo em Python: 



<!-- Start of picture text -->
</> Código na área<br>import matplotlib.pyplot as plt<br>import numpy as np<br># Dados simulados<br>x = np.random.rand(100)<br>y = 2 * x + np.random.normal(0, 0.1, size=100)<br># Criando o scatter plot<br>plt.scatter(x, y, color='purple', alpha=0.7)<br>plt.title('Scatter Plot - Relação entre X e Y')<br>plt.xlabel('X')<br>plt.ylabel('Y')<br>plt.show()<br><!-- End of picture text -->

###### Exemplo de gráfico: 



<!-- Start of picture text -->
Elaborada pelos autores (2025).<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**101** 



Quando usar? Para explorar a correlação entre duas variáveis, como idade e renda, ou tempo de estudo e nota em uma prova. 

### **<mark>Gráf</mark> i** **<mark>cos de barras</mark>** 

O gráfico de barras representa a frequência ou proporção de diferentes categorias. As barras são desenhadas horizontal ou verticalmente e seu comprimento é proporcional ao valor que representam. Suas características são: 

Eixo X: categorias (qualitativas). 

Eixo Y: frequência ou valor numérico. **<mark>Dados Qualitativos (Categóricos)<</mark>** 

Exemplo em Python: 

###### **<mark></> Código na área</mark>** 

import matplotlib.pyplot as plt import numpy as np # Dados categóricos categorias = ['A', 'B', 'C', 'D', 'E'] valores = [5, 8, 3, 7, 6] # Criando o gráfico de barras plt.bar(categorias, valores, color='coral') plt.title('Gráfico de Barras - Frequência por Categoria') plt.xlabel('Categoria') plt.ylabel('Frequência') plt.show() 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**102** 





Elaborada pelos autores (2025). 

Quando usar? Para comparar a frequência ou valor de diferentes categorias, como número de vendas por região ou tipo de produto. 

### **<mark>Gráf</mark> i** **<mark>cos de Setores (Pizza)</mark>** 

O gráfico de setores, ou gráfico de pizza, divide um círculo em fatias proporcionais aos valores de cada categoria. É útil para mostrar a composição percentual de um todo. Suas características são: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**103** 



Cada fatia representa uma categoria. 

O tamanho da fatia é proporcional ao percentual da categoria **<mark>Dados Qualitativos (Categóricos)<</mark>** em relação ao total. 

Exemplo em Python: 



<!-- Start of picture text -->
</> Código na área<br># Dados categóricos<br>categorias = ['A', 'B', 'C', 'D', 'E']<br>valores = [15, 30, 20, 25, 10]<br># Criando o gráfico de pizza<br>plt.pie(valores, labels=categorias, autopct='%1.1f%%',<br>startangle=140, colors=['gold', 'lightblue', 'lightgreen', 'coral',<br>'purple'])<br>plt.title('Gráfico de Setores - Distribuição Percentual')<br>plt.show()<br><!-- End of picture text -->

Observe como aplicar graficamente: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**104** 





Elaborada pelos autores (2025). 

Quando usar? Para exibir a participação percentual de diferentes categorias em um conjunto, como a participação de mercado de empresas concorrentes. 

### **<mark>Gráf</mark> i** **<mark>co de Linhas (Line Plot)</mark>** 

O gráfico de linhas é utilizado para exibir a evolução de uma variável ao longo do tempo ou em relação a outra variável contínua. Ele é formado por pontos conectados por linhas, facilitando a identificação de tendências, padrões sazonais e variações. Suas características são as seguintes: 

O eixo X representa o tempo ou uma sequência contínua. 

O eixo Y representa o valor da variável em análise. **<mark>Dados Qualitativos (Categóricos)<</mark>** 

A linha conecta os pontos, mostrando a tendência ao longo do tempo. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**105** 



###### Exemplo em Python: 



<!-- Start of picture text -->
</> Código na área<br>import matplotlib.pyplot as plt<br>import numpy as np<br>import pandas as pd<br># Gerando dados simulados<br>np.random.seed(10)<br>datas = pd.date_range(start='2023-01-01', periods=12, freq='M')<br>valores = np.cumsum(np.random.normal(loc=5, scale=2, size=12))<br># Criando o gráfico de linhas<br>plt.plot(datas, valores, marker='o', linestyle='-', color='blue')<br>plt.title('Gráfico de Linhas - Evolução Mensal')<br>plt.xlabel('Mês')<br>plt.ylabel('Valor')<br>plt.grid(True)<br>plt.xticks(rotation=45)<br>plt.show()<br><!-- End of picture text -->

Observe como aplicar: 

**Tópicos Especiais em Informática para Internet - Ciência de** 

**106** 

**Dados -** Curso Técnico em Informática para Internet 





Elaborada pelos autores (2025). 

Quando usar? Para visualizar séries temporais, como vendas mensais, temperatura diária ou número de acessos em um site, é ideal para detectar tendências de longo prazo e padrões sazonais e também pode ser usado para comparar várias séries temporais em um único gráfico, facilitando a análise comparativa. 

### **<mark>Resumo dos Gráf</mark> i** **<mark>cos</mark>** 

A tabela a seguir apresenta os principais tipos de gráficos, seus objetivos e exemplos de uso, facilitando a escolha do mais adequado para cada situação. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**107** 



|**Tipo de Gráfico**|**Objetivo**|**Exemplo de Uso**|
|---|---|---|
|**Histograma**|Visualizar a distribuição de<br>dados contínuos|Distribuição de alturas em<br>uma turma|
|**Boxplot**|Resumir a distribuição e<br>identificar outliers|Análise de salários em<br>uma empresa|
|**Scatter Plot**|Mostrar a relação entre<br>duas variáveis quantitativas|Correlação entre horas de<br>estudo e nota em uma<br>prova|
|**Gráfico de Barras**|Comparar a frequência ou<br>valor de diferentes<br>categorias|Número de vendas por<br>categoria de produto|
|**Gráfico de Setores**|Exibir a participação<br>percentual de diferentes<br>categorias|Participação de mercado<br>das empresas<br>concorrentes|
||Mostrar a evolução de uma|Evolução das vendas ao|
|**Gráfico de Linhas**|variável ao longo do tempo|longo dos meses|



## **<mark>Aplicações Práticas</mark>** 

Objetivo: analisar o desempenho de alunos em uma prova, usando medidas de tendência central e dispersão. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**108** 



- Média: determina a nota média da turma. 

- Mediana: identifica a nota central, menos afetada por outliers. 

- Desvio Padrão: mede a variação das notas em relação à média. 

- Boxplot: visualiza a distribuição das notas e possíveis outliers. 

###### Exemplo em Python: 

###### **<mark></> Código na área</mark>** 

import pandas as pd import numpy as np import seaborn as sns import matplotlib.pyplot as plt 

# Notas dos alunos notas = [6, 7, 8, 8, 9, 9, 9, 10, 10, 10, 10, 3, 4, 5] df = pd.DataFrame(notas, columns=['Notas']) # Medidas de tendência central media = df['Notas'].mean() mediana = df['Notas'].median() desvio_padrao = df['Notas'].std() print(f"Média: {media:.2f}") print(f"Mediana: {mediana}") print(f"Desvio Padrão: {desvio_padrao:.2f}") 

# Boxplot sns.boxplot(data=df, x='Notas', color='lightblue') plt.title('Distribuição das Notas dos Alunos') plt.show() 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**109** 



Resultado: 



<!-- Start of picture text -->
</> Código na área<br>Média: 7.71<br>Mediana: 8.5<br>Desvio Padrão: 2.37<br><!-- End of picture text -->

Como aplicar graficamente: 



Elaborada pelos autores (2025). 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**110** 



Interpretação: 

- A média mostra o desempenho geral da turma. 

- A mediana é útil quando há outliers que podem distorcer a média. 

- O boxplot identifica possíveis outliers que precisam de investigação. 

Um método bastante utilizado é a função describe do Pandas. ela traz um resumo das medidas centrais da base. 

**<mark></> Código na área</mark>** import pandas as pd import numpy as np # Notas dos alunos notas = [6, 7, 8, 8, 9, 9, 9, 10, 10, 10, 10, 3, 4, 5] df = pd.DataFrame(notas, columns=['Notas']) df.describe() 

Resultado: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**111** 





Elaborada pelos autores (2025). 

### **Análise de Vendas Mensais (Gráfico de Linhas)** 

Objetivo: visualizar a tendência de vendas ao longo do ano. 

- O gráfico de linhas mostra a evolução das vendas mês a mês. 

- Ajuda a identificar picos, quedas e sazonalidades. 

Exemplo em Python: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**112** 



###### **<mark></> Código na área</mark>** 

# Simulação de vendas mensais datas = pd.date_range(start='2023-01-01', periods=12, freq='M') vendas = [200, 220, 250, 230, 300, 320, 280, 350, 400, 420, 410, 450] df_vendas = pd.DataFrame({'Data': datas, 'Vendas': vendas}) # Gráfico de linhas plt.plot(df_vendas['Data'], df_vendas['Vendas'], marker='o', color='green') plt.title('Vendas Mensais em 2023') plt.xlabel('Mês') plt.ylabel('Quantidade Vendida') plt.xticks(rotation=45) plt.grid(True) plt.show() 

Resultado: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**113** 





Elaborada pelos autores (2025). 

Interpretação: 

- A linha ascendente indica crescimento nas vendas ao longo do ano. 

- Picos específicos podem indicar campanhas de marketing ou 

- sazonalidade. 

### **<mark>Análise dos dados do Enade 2021</mark>** 

Objetivo: analisar os dados referente às diferentes instituições de ensino superior que realizaram a prova do Enade em 2021. A base com os dados pode ser encontrada no repositório da disciplina no <u><mark>GitHub.</mark></u> 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**114** 



Para carregar os dados no Colab, é necessário conectar ao drive com a base ou fazer 

o upload dela para a plataforma. Exemplo em Python: 



<!-- Start of picture text -->
</> Código na área<br>import pandas as pd<br>import numpy as np<br>#carrega a base de dados de uma caminho específico<br>caminho =<br>"/content/drive/MyDrive/AULAS/IML/AULAS/Aula2/conceito_enade_2021.csv"<br>dt_enade = pd.read_csv(caminho)<br></> Código na área<br>#Para conhecer os dados vamos usar o método head().<br>#Ele retorna um prévia da tabela, mostrando suas colunas e valores<br>dt_enade.head()<br><!-- End of picture text -->

Retorno: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**115** 





Elaborada pelos autores (2025). 

###### **<mark></> Código na área</mark>** 

#Para ter uma ideia geral das características dos dados, usamos o método describe(). #Ele retorna alguns valores estatísticos para começarmos a conhecer os dados dt_enade.describe() 

###### Retorno: 



Elaborada pelos autores (2025). 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**116** 



**<mark></> Código na área</mark>** 

import matplotlib.pyplot as plt 

#Vamos contar na coluna "Área de Avaliação", as diferentes áreas das instituições avaliadas #Esta informação nos mostrará quais áreas mais realizaram provas cont_cursos = pd.DataFrame(dt_enade["Área de Avaliação"].value_counts()) 

# Plot o gráfico de barras cont_cursos.plot(kind='bar', figsize=(10, 6), legend=False) plt.title('Número de cursos por área de avaliação') plt.xlabel('Área de avaliação') plt.ylabel('Numero de cursos') plt.xticks(rotation=45, ha='right') # Ajusta os textos do eixo X em 45º plt.show() 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**117** 





Elaborada pelos autores (2025). 

Observe a base do Enade. Busque obter outras informações, como: 

Média das notas por categoria administrativa 

Média das notas por área de avaliação **<mark>Dados Qualitativos (Categóricos)<</mark>** 

Média das notas por instituição de ensino 

Outras informações que achar interessante 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**118** 



Analise quais gráficos se enquadram melhor em cada caso e gere o mesmo. 

## **<mark>Business Intelligence (BI)</mark>** 

O Business Intelligence (BI) refere-se ao conjunto de estratégias e tecnologias utilizadas pelas organizações para a coleta, análise e apresentação de dados empresariais de forma a apoiar a decisão. Muitas vezes, é ligado ao processo de visualização de dados, mas não se resume a isso apenas, sendo um guarda-chuva que abarca todo o processo de inteligência empresarial, inclusive de outros temas que já trabalhamos. 

O termo Business Intelligence (BI), Inteligência de Negócios em português, refere-se ao conjunto de estratégias e tecnologias utilizadas pelas organizações para a análise de dados de negócios. O principal objetivo do BI é apoiar a tomada de decisões informadas, permitindo que as empresas transformem dados brutos em informações significativas e úteis. Segundo Turban _et al_ . (2011), "Business Intelligence é um processo que envolve a coleta, análise e apresentação de informações que ajudam os gestores a tomar decisões mais eficazes". Apesar de não se resumir ao processo de visualização, é muito conhecido como tal e será o foco desta seção. 



Por fim, temos de identificar e avaliar os riscos com relação que poderão impossibilitar a criação ou execução dos testes; criar o cronograma de execução das atividades e especificar os artefatos de entrega. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**119** 



O processo de tomada de decisão consiste em escolher entre alternativas previamente elaboradas. Em uma organização, uma escolha pode afetar todos os setores de forma direta ou indireta, o que pode representar um risco ou uma oportunidade. As decisões dentro de uma empresa são tomadas pelo gestor ou pelo grupo de gestores e devem estar de acordo com o planejamento estratégico da empresa, para que os objetivos sejam alcançados (Prado, 2020). A tomada de decisão pode ser realizada de cinco formas, de acordo com Prado (2020): intuição ou instinto; valores pessoais; racional e lógica; meio coletivo; e especializada (no meio organizacional é a forma mais confiável). 

**Um bom processo de tomada de decisão é vital para uma visão clara do contexto e escopo que envolve a escolha a fazer, aumentando a chance de tomar a decisão correta, que irá beneficiar a empresa ou mitigar prejuízos inevitáveis.** 

A evolução do BI está intimamente ligada ao crescimento exponencial da quantidade de dados disponíveis, frequentemente referidos como Big Data. De acordo com Chen, Chiang e Storey (2012), um dos principais fatores impulsionadores de soluções de BI é a capacidade de coletar e analisar grandes volumes de dados, em uma variedade de formatos, em velocidade para fazê-lo em tempo real. Isso se deve ao fato de que, em um ambiente de negócios cada vez mais competitivo, a agilidade na tomada de decisões pode ser um diferencial. 

As ferramentas de BI incluem, mas não se limitam a, sistemas de relatórios, 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**120** 



dashboards (painel de indicadores), data mining (mineração de dados, ou descoberta de conhecimento) e análise preditiva (prever o futuro com base na análise de padrões de eventos passados). 

**Essas ferramentas permitem que as empresas identifiquem tendências, padrões e anomalias em seus dados, facilitando a formulação de estratégias mais eficazes.** 

Wixom e Watson (2010) apontam melhorias significativas na eficiência operacional e na capacidade de resposta ao mercado com a implementação de uma solução de BI eficaz. 

Além disso, a mudança da cultura organizacional é fundamental na adoção do BI, sobretudo a disposição dos colaboradores em utilizar dados para embasar suas decisões. Segundo Laursen e Thorlund (2010), essa cultura orientada a dados é necessária para que as ferramentas de BI tragam os resultados esperados. 

**Em suma, a introdução ao Business Intelligence revela-se essencial para compreender como as organizações podem utilizar dados para melhorar suas operações e decisões estratégicas.** 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**121** 



A integração de tecnologias de BI, aliada a uma cultura organizacional que valoriza a análise de dados, pode proporcionar vantagens competitivas significativas no cenário atual. 

### **<mark>Principais Ferramentas de BI</mark>** 

O uso de ferramentas de BI é essencial para ajudar as empresas a tomarem decisões informadas, baseadas em dados. Cada uma delas tem características únicas, e a escolha da ferramenta ideal depende das necessidades específicas de cada organização. 

Vários aspectos devem ser considerados na escolha da ferramenta de Bi, como o valor de licenças, o tempo e custo para o desenvolvimento das integrações com os dados existentes (bancos de dados, planilhas, e-mail ou outras ferramentas que tenham dados úteis) e a facilidade de uso para o perfil de usuários, que pode ser determinante para a geração de valor e determinar o processo de tomada de decisão. 

##### **<mark>Power BI</mark>** 

Desenvolvido pela Microsoft, o Power BI é uma ferramenta de visualização de dados que permite aos usuários criar relatórios interativos e dashboards. Ele se destaca pela sua integração com outras ferramentas da Microsoft, como Excel e Azure, o que facilita a importação e análise de dados. Além disso, tem uma interface amigável e recursos avançados de modelagem de dados, tornando-o acessível tanto para iniciantes quanto para analistas experientes. Essa ferramenta apresenta dificuldades no processamento de grandes volumes de dados. 

**Tópicos Especiais em Informática para Internet - Ciência de** 

**122** 

**Dados -** Curso Técnico em Informática para Internet 





Fonte: Power BI (2025, on-line). 

Link: <u><mark>https://www.microsoft.com/pt-br/power-platform/products/power-bi</mark></u> 

##### **<mark>Tableau</mark>** 

O Tableau é conhecido por suas poderosas capacidades de visualização de dados. Ele permite que os usuários criem gráficos e dashboards dinâmicos de forma intuitiva, arrastando e soltando elementos. O Tableau é amplamente utilizado em diversas indústrias, devido à sua capacidade de lidar com grandes volumes de dados e à sua flexibilidade em conectar-se a diferentes fontes de dados. A comunidade ativa e os recursos de aprendizado também são um grande atrativo. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**123** 





Fonte: Viana (2020, on-line). 

##### **<mark>Loocker Studio (antigo Google Data Studio)</mark>** 

Essa ferramenta gratuita do Google permite que os usuários criem relatórios e dashboards personalizados com facilidade. O Loocker Studio se integra bem com outras ferramentas do Google, como Google Analytics e Google Sheets, o que o torna uma escolha popular para empresas que já utilizam o ecossistema do Google. Sua interface é bastante intuitiva, permitindo que até mesmo usuários sem experiência em BI criem visualizações atraentes. Tem limitações no processamento de grande volume de dados, que pode tornar o seu funcionamento lento. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**124** 





Fonte: Looker Studio (2025, on-line). 

##### **Qlik Sense** 

O Qlik Sense é uma plataforma de BI que se destaca pela sua capacidade de análise associativa, permitindo que os usuários explorem dados de maneira interativa. Ele oferece recursos avançados de visualização e análise, além de permitir a criação de aplicativos personalizados. O Qlik Sense é ideal para empresas que buscam uma solução robusta e flexível para análise de dados em tempo real. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**125** 





Fonte: Qlik (2025, on-line). 

##### **BIRT** 

O BIRT (Business Intelligence and Reporting Tools) é uma ferramenta open source de BI desenvolvida pela Eclipse Foundation. Reconhecido por sua flexibilidade, o BIRT é ideal para a análise e geração de relatórios personalizáveis, permitindo a extração e a combinação de dados de diversas fontes, como bancos de dados e serviços on-line. 

**Sua adaptabilidade, especialmente em aplicativos Java, é um destaque, embora a falta de recursos padrão implique uma personalização mais livre, mas sem suporte técnico.** 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**126** 



A integração fácil e a capacidade de incorporar relatórios em sistemas existentes fazem do BIRT uma opção viável para empresas que buscam uma solução dinâmica e personalizada para análise de dados. 



Fonte: Birt (2025, on-line). 

##### **Adobe Analytics** 

O Adobe Analytics é uma ferramenta robusta de Business Intelligence focada em oferecer análises avançadas para a compreensão profunda da jornada do cliente. Ela se destaca por integrar-se a diversos canais de marketing, permitindo uma visão abrangente do desempenho on-line. 

**Com tecnologia de ponta, o Adobe Analytics utiliza machine learning e inteligência artificial para fornecer insights preditivos, facilitando a identificação de padrões e comportamentos.** 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**127** 



Sua flexibilidade permite a customização de relatórios de acordo com metas específicas, e sua capacidade de aceitar dados de múltiplos canais otimiza a análise da interação do cliente em toda a jornada. 



Fonte: Accu Ranker (2025, on-line). 

Para escolher uma ferramenta de Business Intelligence, alguns critérios devem ser observados, dentre os quais se destacam: 

# **<mark>01</mark>** 

###### **<mark>Facilidade de uso</mark>** 

A interface deve ser intuitiva, permitindo que usuários de diferentes níveis de habilidade possam utilizá-la sem dificuldades. 

**<mark>02</mark>** 

###### **<mark>Integração de dados</mark>** 

Verifique se a ferramenta pode se conectar facilmente a diversas fontes 

de dados, como bancos de dados, planilhas e APIs. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**128** 



# **<mark>03</mark>** 

###### **<mark>Capacidades de visualização</mark>** 

A ferramenta deve oferecer opções robustas de visualização de dados, permitindo criar gráficos e dashboards que ajudem na análise. 

# **<mark>04</mark>** 

###### **<mark>Escalabilidade</mark>** 

Considere se a ferramenta pode crescer com sua empresa, suportando um aumento no volume de dados e usuários, mantendo o desempenho e funcionalidade. 

# **<mark>05</mark>** 

###### **<mark>Custo</mark>** 

Avalie o custo total de propriedade, incluindo licenças, manutenção e possíveis custos adicionais. 

# **<mark>06</mark>** 

###### **<mark>Suporte e comunidade</mark>** 

Um bom suporte técnico e uma comunidade ativa podem ser muito úteis para resolver problemas e compartilhar conhecimentos. 

**<mark>07</mark>** 

###### **<mark>Recursos de análise avançada</mark>** 

Se necessário, verifique se a ferramenta oferece funcionalidades como análise preditiva, machine learning ou inteligência artificial, ou mesmo integração com códigos em linguagens que podem ser usadas, como R ou Python, que tratamos anteriormente. 

**<mark>08</mark>** 

###### **<mark>Segurança</mark>** 

A segurança dos dados é fundamental, então, verifique as opções de proteção e conformidade com regulamentações. 

**Tópicos Especiais em Informática para Internet - Ciência de** 

**129** 

**Dados -** Curso Técnico em Informática para Internet 



Esses critérios podem ajudar você a encontrar a ferramenta de business intelligence que melhor se adapta às suas necessidades e aos seus objetivos. 

### **Construção de Dashboards Interativos** 

Como abordado anteriormente, os dashboards interativos desempenham um papel importante na tomada de decisões empresariais, pois permitem a visualização de dados de forma dinâmica e intuitiva, facilitando o entendimento das informações que possibilitarão uma decisão mais assertiva. 

De acordo com Few (2006), um bom painel deve comunicar informações de maneira clara e eficiente, permitindo uma rápida compreensão da situação. 

##### **<mark>Elementos-Chave de um Dashboard Interativo</mark>** 

Para definição de um dashboard de sucesso, alguns critérios devem nortear o processo de implantação e seleção dos painéis, como: 

###### **Definição de Indicadores-chave de** 

###### **Desempenho** 



Selecionar métricas relevantes para o objetivo do negócio; 

Evitar sobrecarga de informações para manter a clareza - avaliando se o painel alcançou, ou não, seus 

objetivos. 



###### **Interatividade e Usabilidade** 

Permitir filtragem e exploração dos dados; 

Criar painéis responsivos e intuitivos. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**130** 



###### **Escolha da Ferramenta Adequada** 

Avaliar funcionalidades e 



integração com bases de dados, 

tema já tratado.. 

Com base nesse item, aumentamos a chance de criar um dashboard adequado e que promove retorno de valor à organização, apoiando a decisões. 

##### **Exemplo Prático: construção de um Dashboard no Power BI** 

O Power BI é uma das ferramentas de Business Intelligence mais populares, permitindo a criação de dashboards altamente interativos. 

Considere um exemplo prático de um dashboard para análise de vendas, definindo passos para criar um Dashboard de Vendas no Power BI. 

###### **1. Logar na Plataforma on-line do Power BI** 

No navegador, entre no endereço https://app.powerbi.com/, você pode usar a versão gratuita. Caso tenha usuário Microsoft, efetue o login; caso contrário, crie um usuário para abrir a tela inicial. Dê preferência para utilizar o seu usuário do IFSC para a conta Microsoft, pois assim também terá acesso ao Office 365+. 

###### **2. Criar um novo relatório** 

Clique no botão criar. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**131** 





Fonte: Elaborada pelos autores (2025). 

**3. Conectar-se a uma Fonte de Dados** Importar dados de um banco de dados SQL ou de um arquivo Excel. Usar a função "Obter Dados" para conectar a diversas fontes, ou utilizar as opções de seleção de dados no centro da tela. 



Fonte: Elaborada pelos autores (2025). 

**Dados -** Curso Técnico em Informática para Internet 

**Tópicos Especiais em Informática para Internet - Ciência de** 

**132** 



Aqui, selecionei uma pasta de trabalho de Excel, que simula planilha com dados de clientes, cidades e vendas. O arquivo (Excel, usado com base com os dados) está disponível e pode ser encontrados no repositório da disciplina no <u><mark>GitHub.</mark></u> 

###### **4. Transformar e Modelar os Dados, criando a relação entre tabelas** 

Ligar as tabelas por suas chaves, construindo suas relações, faz o modelo de dados ser inteligível e facilitar o processo. Usaremos o Power Query para limpar e transformar os dados e criar relações entre tabelas para facilitar as análises, clicando no botão “. 



Fonte: Elaborada pelos autores (2025). 

No canto superior direito, coloque o modelo em modo de edição. Para criar os 

relacionamentos, arraste a coluna de uma tabela até a coluna correspondente, para cada relacionamento, na outra tabela. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**133** 





Fonte: Elaborada pelos autores (2025). 

Na tela posterior, altere a propriedade do relacionamento. Nesse caso, em uma modelagem multidimensional (fato venda e várias dimensões), o relacionamento é “muitos para muitos”. 



Fonte: Elaborada pelos autores (2025). 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**134** 



Repita a operação com o produto e cidade. 

###### **5. Criar Visualizações** 

Crie um novo relatório. Adicionar gráficos de pizza para exibir vendas por produtos (selecione o gráfico de pizza e os campos “Valor” e “Linha de produto” da tabela fato “vendas”). Utilizar slicers para permitir filtragem por período, arrastando a coluna data para o espaço de filtros. 



Fonte: Elaborada pelos autores (2025). 

Salve o relatório. 

###### **6. Publicar e Compartilhar** 

Para publicar no Power BI Service para acesso via web, você deve clicar no menu Arquivo, Inserir Relatório e Publicar na Web. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**135** 





Fonte: Elaborada pelos autores (2025). 

Neste momento, você poderá configurar o layout da página, como tamanho, e terá acesso a um link e um código html para inserir, como frame, em uma página web. 

Nesse exemplo prático, foi desenvolvido um gráfico único e simples, mas você poderá criar painéis que abarquem gráficos de diferentes tipos, a visualização da tabela e até mesmo interação com mapas, caso dados sejam referenciados geograficamente. 

**A construção de dashboards interativos é essencial para uma análise eficiente dos dados empresariais.** 

Ferramentas como o Power BI proporcionam recursos avançados para visualização e interatividade, permitindo que usuários explorem informações de forma intuitiva e tomem decisões mais informadas. Assim, um dashboard bem projetado pode ser um diferencial competitivo para qualquer organização. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**136** 



### **Processamento de Dados para BI: Processos e Tecnologias utilizadas** 

O processamento de dados é um elemento essencial para a Business Intelligence (BI), porque permite a conversão de grandes volumes de informações brutas em insights acionáveis. 

Para isso, técnicas como ETL (Extract, Transform, Load) e tecnologias como Data Warehouses, Data Marts, Data Lakes e conexão destes com bancos de dados são utilizadas para garantir a integração, organização e análise eficiente dos dados. Segundo Kimball e Ross (2013), "a qualidade do processamento de dados é determinante para a eficácia da tomada de decisão baseada em BI". 

##### **<mark>ETL (Extract, Transform, Load)</mark>** 

O processo de ETL é uma metodologia essencial para a extração de dados de fontes heterogêneas, transformação conforme regras de negócio e carregamento em um repositório final (Kimball; Caserta, 2011). Esse fluxo pode ser dividido nas seguintes etapas: 

**<mark>01 Extração</mark>** Dados são coletados de fontes como bancos de dados relacionais (MySQL, SQL Server), APIs e arquivos CSV. 



<!-- Start of picture text -->
02 Transformação<br>Aplicação de regras de limpeza,<br>padronização e agregação.<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**137** 





<!-- Start of picture text -->
03 Carga<br>Armazenamento dos dados<br>transformados em um Data<br>Warehouse ou Data Lake.<br><!-- End of picture text -->

Exemplo prático: utilização do Apache NiFi para orquestração de ETL, extraindo dados de um banco PostgreSQL, transformando e carregando em um Data Warehouse no Amazon Redshift. 

##### **<mark>Conexão com Bancos de Dados</mark>** 

A conexão com bancos de dados é fundamental para o consumo de dados em tempo real e integração com ferramentas de BI. Os principais métodos incluem: 



<!-- Start of picture text -->
1 Conexão direta<br>Ferramentas de BI como Power BI e Tableau<br>conectam-se a bancos como SQL Server via ODBC<br>ou JDBC.<br>APIs<br>2 Acesso a dados dinâmicos a partir de serviços<br>RESTful.<br>Streaming de Dados<br>3 Uso de Apache Kafka para transmissão de<br>eventos em tempo real.<br><!-- End of picture text -->

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**138** 



##### **<mark>Data Warehouse</mark>** 

O crescimento exponencial da quantidade de dados gerados pelas organizações tem tornado essencial o uso de estratégias para armazenamento e análise eficiente das informações. Nesse contexto, o Data Warehouse (DW) se destaca como uma solução estruturada para consolidar dados de múltiplas fontes e suportar a tomada de decisões estratégicas. Segundo Inmon (2005): 





Um Data Warehouse é um repositório centralizado, integrado, orientado por assunto e historicamente consistente de informações utilizadas para suporte à decisão. 





O Data Warehouse é um sistema de armazenamento de dados projetado para consolidar grandes volumes de informações, extraídos de diferentes fontes, transformá-los e disponibilizá-los para análises e relatórios empresariais. Sua principal função é facilitar a análise de dados de forma estruturada, permitindo que usuários obtenham insights sobre o desempenho do negócio. 

**O Data Warehouse é uma peça-chave para organizações que desejam extrair valor estratégico dos seus dados.** 

Ao oferecer um ambiente estruturado para a análise histórica e integrada das informações, ele possibilita decisões mais informadas e ágeis. Como destacado por Kimball e Ross (2013): 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**139** 







Um Data Warehouse bem projetado pode transformar a maneira como uma empresa analisa e utiliza seus dados. 





Suas principais características são: 

###### **<mark>01 Orientação por assunto</mark>** 

Os dados são organizados em torno de temas específicos, como vendas, finanças ou recursos humanos. 

**<mark>02 Integração</mark>** 

Os dados são extraídos de diferentes fontes e padronizados para garantir consistência. 

###### **<mark>03 Variação temporal</mark>** 

Armazena dados históricos, permitindo análises de tendências ao longo do tempo. 

###### **<mark>04 Não volatilidade</mark>** 

Os dados armazenados não sofrem alterações constantes, garantindo estabilidade nas análises. 

A estrutura ou arquitetura de um Data Warehouse pode ser dividida em diferentes camadas: 

**01** 

###### **Camada de extração e transformação** 

Utiliza processos ETL (Extract, Transform, Load) para coletar, limpar e transformar os dados. 

#### **Camada de 02 armazenamento** 

Banco de dados ou estruturas centralizados onde os dados transformados são armazenados. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**140** 



#### **01 Camada de acesso** 

Ferramentas de BI (Business Intelligence) acessam e processam os dados para análise. 

Os Data Warehouses (DWs) são bancos de dados centralizados, otimizados para análise histórica e relatórios estruturados (Inmon, 2005). S’uas características fundamentais são: 



<!-- Start of picture text -->
01 Modelagem  02 Consulta Otimizada<br>Dimensional<br>Uso de tabelas fato e dimensão  Indexação e particionamento para<br>(Kimball, 2013).  melhorar desempenho.<br><!-- End of picture text -->



<!-- Start of picture text -->
03 Histórico Consolidado<br>Armazena dados históricos para<br>tendências.<br><!-- End of picture text -->

Confira um exemplo: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**141** 





Fonte: Engenharia de Analytics (2025, on-line). 

A figura apresenta um exemplo de modelagem multidimensional: enquanto no modelo relacional você usa critérios de normalização de dados (formas normais) para garantir que os atributos estejam nas entidades de modo a diminuir a redundância, o modelo dimensional prioriza o processamento de dados. Nele, existe uma tabela fato (o fato ocorrido) que só tem chaves estrangeiras e variáveis numéricas (que poderão ser agregadas, com funções como soma, média, contagem). 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**142** 



**As chaves estrangeiras são primárias nas tabelas de dimensões, que explicam os fatos e guardam as características do que explica e são usados para realizar os “slices” ou cortes, filtros no processo de visualização.** 

A implementação de um Data Warehouse traz inúmeras vantagens para as organizações, como: 

Melhoria na tomada de decisão, com a consolidação de dados permite análises mais precisas e estratégicas. 

Acesso rápido a informações, visto que permite a consulta otimizada de grandes volumes de dados. 

Segurança e governança ao permitir controle sobre o acesso e integridade das informações. 

Suporte à análise histórica, facilitando a avaliação de tendências e padrões de comportamento ao longo do tempo. 

Para entender a escolha por um data warehouse, usaremos o caso hipotético de uma rede varejista, que pode utilizar um Data Warehouse para consolidar dados de vendas de diferentes lojas, permitindo análises detalhadas sobre desempenho de produtos, sazonalidade e comportamento do consumidor. Esse repositório pode ser 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**143** 



acessado por ferramentas de BI, como Power BI ou Tableau, para gerar relatórios interativos e dashboards dinâmicos. 

##### **Data Marts** 

No contexto de Business Intelligence (BI), a organização e estruturação dos dados são fundamentais para uma análise eficiente. Os Data Marts surgem como uma solução para facilitar o acesso e a análise de informações específicas dentro de grandes repositórios de dados. Segundo Kimball (2013), um **Data Mart** é uma versão especializada de um Data Warehouse, projetada para atender às necessidades de um grupo específico de usuários. 

###### **Cyberpedia** 

**Data Mart:** subconjunto de um Data Warehouse, armazenando dados voltados para um departamento ou área de negócios específica, como vendas, marketing ou finanças. 

Podemos dizer que é um conjunto do Data Warehouse voltado para um departamento ou objetivo específico. Ele é projetado para oferecer informações mais rápidas e acessíveis para usuários que necessitam de insights específicos sem a complexidade de um Data Warehouse completo. 



Os Data Marts possibilitam, portanto, a construção de soluções segmentadas para diferentes departamentos. Ao serem bem estruturados, garantem maior desempenho e acessibilidade, possibilitando tomadas de decisão mais ágeis e estratégicas. 

**Tópicos Especiais em Informática para Internet - Ciência de** 

**144** 

**Dados -** Curso Técnico em Informática para Internet 



Os Data Marts podem ser classificados em três categorias principais: 



###### **Independente** 



**Dependente** 



**Híbrido** 

Criado sem depender de um Extraído de um Data Warehouse Combina características dos dois Data Warehouse central, maior, garantindo consistência e anteriores, permitindo obtendo dados diretamente de padronização. integração e flexibilidade. fontes operacionais. 

Por sua vez, a implementação de Data Marts traz diversas vantagens, tais como: 

- **<mark>01</mark> Melhoria no desempenho** 

Considerando que reduz a carga de processamento no Data Warehouse principal, o que permite consultas mais rápidas. 

###### **<mark>02</mark> Facilidade de acesso** 

Visto que o Data Mart fornece um ambiente otimizado para a análise de dados por departamentos específicos. 

###### **<mark>03</mark> Implementação rápida** 

Ao comparar a um Data Warehouse, pois um Data Mart, por se tratar de um item específico para um departamento, pode ser implantado em menos tempo e com menor custo. 

###### **<mark>04</mark> Maior segurança e controle** 

Pois restringe o acesso apenas aos usuários que precisam das informações específicas. 

Considere, como exemplo para escolha do desenvolvimento de um Data Mart, o caso hipotético de uma empresa varejista que tem um Data Warehouse central contendo informações de todas as suas operações. O setor de marketing pode 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**145** 



precisar de um Data Mart focado em métricas como comportamento do cliente, campanhas promocionais e segmentação de mercado. Com isso, os analistas de marketing podem acessar rapidamente os dados relevantes sem sobrecarregar o Data Warehouse principal. 

##### **<mark>Data Lake</mark>** 

Com o crescimento exponencial da quantidade de dados gerados pelas empresas, tornou-se necessário adotar abordagens flexíveis para armazenamento e análise dessas informações. Nesse contexto, o Data Lake surge como uma alternativa robusta e escalável para armazenar grandes volumes de dados estruturados e não estruturados. Dixon (2010) apresenta pela primeira vez o termo em seu blog, como "um Data Lake é um grande repositório centralizado que permite armazenar dados brutos em seu formato original até que sejam necessários para análise". 

**O Data lake apresenta como vantagem a escalabilidade, custo reduzido e suporte a big data. Por sua vez, traz o desafio de governança de dados e qualidade das informações.** 

O Data Lake é uma solução importante para empresas que lidam com grandes volumes de dados e precisam de flexibilidade na análise e processamento das informações. Ao permitir o armazenamento de dados em seu formato original, ele se torna uma ferramenta poderosa para estratégias de Big Data e Inteligência Artificial. Como destacado por Sawant e Shah (2013), os Data Lakes oferecem a capacidade de armazenar qualquer tipo de dado e democratizar o acesso às informações dentro da organização. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**146** 



**O Data Lake é uma arquitetura de armazenamento de dados que permite a ingestão de informações de diversas fontes sem a necessidade de estruturação prévia. Diferentemente de um Data Warehouse, que organiza os dados em tabelas estruturadas, o Data Lake mantém os dados em seu estado original, permitindo maior flexibilidade na análise futura.** 

Ainda, difere-se de um Data Warehouse, no qual é feita a transformação de dados (junto com a extração e posterior carga), enquanto no data lake a carga é feita com o formato original extraído e, quando necessário, realizada a transformação e processamento que apoiam a decisão. Isso permite que grandes volumes sejam carregados (sem dedicar tempo de processamento) e o processamento seja realizado sob demanda, para um objetivo decisório específico. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**147** 





Fonte: Learn Microsoft (2024, on-line). 

A figura mostra as diversas fontes de dados, as quais podem estar em diferentes formatos, que serão armazenados no Data Lake. 

Inmon e Linstedt (2017, p. 24) argumentam que: 





Um Data Lake bem projetado é um componente fundamental do gerenciamento de dados moderno. 





O Data Lake tem como suas principais características: 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**148** 



# **<mark>01</mark>** 

###### **<mark>Armazenamento de Dados Brutos</mark>** 

<mark>Permite a ingestão de dados sem transformação prévia.</mark> 

# **<mark>02</mark>** 

###### **<mark>Escalabilidade</mark>** 

Pode armazenar grandes volumes de dados sem comprometer o desempenho. 

# **<mark>03</mark>** 

###### **<mark>Suporte a Diferentes Formatos</mark>** 

Aceita dados estruturados (bancos de dados), semiestruturados (JSON, XML) e não estruturados (imagens, vídeos, logs). 

# **<mark>04</mark>** 

###### **<mark>Baixo Custo</mark>** 

Utiliza tecnologias como Hadoop e Amazon S3, que oferecem armazenamento escalável e acessível. 

Para facilitar o entendimento, imagine uma empresa de e-commerce, que pode utilizar um Data Lake para armazenar dados de navegação dos usuários, históricos de compras e interações em redes sociais. Esses dados podem ser analisados por algoritmos de machine learning para oferecer recomendações personalizadas aos clientes, aumentando a taxa de conversão e melhorando a experiência do usuário. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**149** 



## **<mark>Finalizando</mark>** 

Encerramos a Unidade TÓPICOS ESPECIAS - Ciência de Dados, na qual exploramos os conceitos fundamentais sobre ciência de dados e o perfil dos papéis envolvidos e suas funções em um projeto de ciência de dados. Além disso, abordamos ferramentas de Extração, Transformação e Carga, linguagem Python e bibliotecas para o processamento dos dados e como utilizar cada tipo de processamento. Ainda, estudamos a visualização de dados de modo a oferecer apoio à decisão. 

Com esses conceitos, você poderá fornecer informações valiosas dentro de uma organização ou mesmo encontrar insights para solução de problema ou para apoiar decisão, que poderá gerar um sistema de apoio a decisão a ser usado na internet. 

**Lembre-se de que você aplicará o conteúdo desta unidade quando apoiar gestores da organização.** 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**150** 



## **<mark>Referências</mark>** 

CHENG, H.; CHIANG, R. H. L.; STOREY, V. C. Business Intelligence and Analytics: From Big Data to Big Impact. **MIS Quarterly** , v. 36, n. 4, p. 1165-1188, 2012. 

DIXON, James. **Pentaho, Hadoop, and Data Lakes** . 2010. James Dixon. Disponível em: 

<u><mark>https://jamesdixon.wordpress.com/2010/10/14/pentaho-hadoop-and-data-lakes.</mark></u> 

Acesso em: 23 fev. 2025. 

FEW, Stephen. **Information Dashboard Design** : The Effective Visual Communication of Data. Sebastopol: O'Reilly Media, 2006. 

GIEBLER, Michael _et al_ . Data Lakes: Challenges, Solutions and Future Directions. Journal of Big Data, 2019. 

INMON, B., LINSTEDT, D. **Data Lake Architecture** : Designing the Data Lake and Avoiding the Garbage Dump. Sedona: Technics Publications, 2017. 

INMON, Bill. **Building the Data Warehouse** . 4. ed. Indianapolis: Wiley, 2005. 

KIMBALL, Ralph; CASERTA, Joe. **The Data Warehouse ETL Toolkit** : Practical Techniques for Extracting, Cleaning, Conforming, and Delivering Data. Indianapolis: Wiley, 2011. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**151** 



KIMBALL, Ralph; ROSS, Margy. **The Data Warehouse Toolkit** : The Definitive Guide to Dimensional Modeling. 3. ed. Indianapolis: Wiley, 2013. 

LAURSEN, G. H. N.; THORLUND, J. **Business Analytics for Managers** : Take Charge of Your Company’s Data. Indianapolis: Wiley. 2010. 

McKINNEY, Wes. **Python for Data Analysis** : Data Wrangling with Pandas, NumPy, and Jupyter. 2. ed. Sebastopol: O'Reilly Media, 2018. 

MONTGOMERY, D. C.; RUNGER, G. C. **Applied Statistics and Probability for Engineers** . 7. ed. New York: Wiley, 2018. 

MOORE, D. S.; MCCABE, G. P.; CRAIG, B. A. **Introduction to the Practice of Statistics** . 9. ed. Nova York: W. H. Freeman, 2017. 

PRADO, Tatiana. **O que é a tomada de decisão e como ela pode ser estratégica para uma organização?** 2020. Voitto. Disponível em: <u><mark>https://www.voitto.com.br/blog/artigo/tomada-de-decisao.</mark></u> Acesso em: 20 mar. 2025. 

SAWANT, Nitin; SHAH, Himanshu. **Big Data Application Architecture Q&A** : A Problem: Solution Approach. Nova York: Apress, 2013. 

TRIOLA, M. F. **Elementary Statistics** . 13. ed. Boston: Pearson, 2018. 

TURBAN, E.; SHARDA, R.; DELEN, D. **Decision Support and Business Intelligence Systems** . Boston: Pearson: 2011. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**152** 



WIXON, B. J.; WATSON, H. J. The BI-Based Organization. **Computer** , v. 43, n. 10, p. 32-39, 2010. 

**Tópicos Especiais em Informática para Internet - Ciência de Dados -** Curso Técnico em Informática para Internet 

**153** 





