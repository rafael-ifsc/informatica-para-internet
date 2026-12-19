

**<mark>BANCO DE DADOS II</mark> CURSO TÉCNICO EM INFORMÁTICA PARA INTERNET** 





# **<mark>Créditos</mark>** 

**Equipe IFSC - Santa Catarina Professores** 

Bruno Panerai Velloso Clelio Marcos Ferreira Glauco Cardozo 

**Equipe Designa Design Instrucional Coordenação de Projeto** 

Cíntia Costa 

Ester Konig 

**Coordenação de Design Instrucional** Emily Mercuri 

**Design Instrucional** 

Laura Penedos 

Natácia Federici 

**Design Gráfico** 

Ayrin Barboza 

**Revisão ortográfica** 

Priscila Verçosa 

**Todas as imagens deste livro são usadas sob Licença Envato Elements.** 

**Este trabalho está licenciado sob CC BY-NC 4.0** 



**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



# **<mark>Ficha catalográf</mark> i** **<mark>ca</mark>** 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



# **<mark>Apresentação</mark>** 

A disciplina "Banco de Dados II" oferece uma compreensão aprofundada de conceitos e práticas fundamentais para o gerenciamento de dados em sistemas de informação. Entre os principais tópicos abordados, estão a implementação de relacionamentos em **SQL** , como 1-N, 1-0:1 e N-N, essenciais para organizar e vincular dados em diferentes tabelas de forma eficiente. Também são explorados os mecanismos de integridade relacional, que 

###### **Cyberpedia** 

**SQL** : linguagem padrão para gerenciar bancos de dados relacionais; é essencial para desenvolvedores e analistas. 

garantem a consistência dos dados, além das formas normais (FN1, FN2, FN3), que promovem a organização lógica dos dados, minimizando redundâncias. Outro ponto crucial é o estudo de fundamentos de álgebra relacional e teoria dos conjuntos, que embasam o uso do SQL Join e visões para consultas otimizadas. Adicionalmente, a disciplina introduz o NoSQL, um modelo de banco de dados voltado para grandes volumes de dados não estruturados. 

Esses conhecimentos são de grande importância para um Técnico em Informática para Internet, pois permitem desenvolver e gerenciar sistemas de banco de dados robustos e escaláveis, essenciais para aplicações web, comércio eletrônico, redes sociais, entre outras áreas da internet, em que o armazenamento e a recuperação eficiente de dados são críticos para o desempenho e a experiência do usuário. 

Vamos começar? 

## **<mark>Objetivo</mark>** 

- <mark>Aplicar linguagem para a criação e manipulação de dados.</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



# **<mark>Sumário</mark>** 



|1. Implementação de relacionamentos em<br>bancos de dados|**3**|
|---|---|
|2.<br>Integridade Referencial - criação do modelo<br>de dados|**6**|
|3. Integridade referencial - eventos de delete<br>update|**15**|
|4. Fundamentos de álgebra relacional|**17**|
|5. Formas Normais|**18**|
|6. Introdução de álgebra relacional|**27**|
|7. Junções - Join|**42**|
|8<br>.<br>Visões - Views|**58**|
|9<br>.<br>NoSQL|**64**|
|Finalizando|**75**|
|Referências|**76**|



**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 



# **1. Implementação de relacionamentos em bancos de dados** 

A implementação de relacionamentos entre entidades de um modelo Entidade-Relacionamento (ER) em um banco de dados relacional envolve a tradução das relações do modelo ER em tabelas e chaves que o banco de dados relacional possa usar para manter a integridade referencial e permitir consultas eficientes. Aqui está uma visão geral de como isso é feito: 

## **<mark>Identif</mark> i** **<mark>cação de Entidades e Atributos</mark>** 

No modelo ER, as entidades são representadas como tabelas no banco de dados relacional. Para entender melhor essa relação, <mark>confra o infográf</mark> i <mark>co a seguir:</mark> i 



Cada entidade se torna uma tabela, e os atributos da entidade se tornam colunas dessa tabela. 



A entidade deve ter uma chave primária (PK) que identifica unicamente cada registro na tabela. 

## **<mark>Relacionamentos</mark>** 

Em um banco de dados relacional, as tabelas e as chaves estrangeiras são utilizadas para representar a estrutura de todos os relacionamentos entre entidades do modelo. Para tanto, existem cardinalidades específicas utilizadas como base para a construção desse mecanismo de funcionamento. Os relacionamentos podem ser de três tipos, acompanhe a seguir cada um deles. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>3</mark>** 



### **<mark>Um para Muitos (1:N)</mark>** 

Nos relacionamentos um para muitos, ou 1 para N, a chave primária (PK) da tabela "um" é adicionada como uma chave estrangeira (FK) na tabela "muitos". Por exemplo, se temos um relacionamento entre "Fornecedor" e "Produto", em que um fornecedor é responsável por mais de um produto, a chave primária da tabela "Fornecedores" será uma chave estrangeira na tabela "Produtos". Veja o exemplo a seguir: 

##### Relacionamento 1:N entre tabelas Fornecedores e Produtos 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

### **<mark>Muitos para Muitos (N:N)</mark>** 

Para implementar um relacionamento muitos para muitos, ou N para N, cria-se uma tabela intermediária (também chamada de tabela de associação) que contém chaves estrangeiras das duas tabelas relacionadas. 

**E essas chaves estrangeiras juntas formam a chave primária composta da tabela intermediária.** 

Por exemplo, um produto pode pertencer a várias categorias, e uma categoria tem vários produtos. Desta forma, criamos uma tabela associativa 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>4</mark>** 



PRODUTOS_CATEGORIAS, que implementa o relacionamento Muito para Muitos. Veja um exemplo a seguir: 

<mark>Relacionamento N:N entre Produtos e Categorias</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

### **<mark>Um para Um(1:1)</mark>** 

Nos relacionamentos um para um, ou 1 para 1, a chave primária de uma tabela é usada como chave estrangeira na outra tabela. Alternativamente, as duas tabelas podem ser combinadas em uma única tabela se o relacionamento for estritamente um para um e a separação das tabelas não for necessária por motivos de performance ou lógica de negócio. 

**Na prática, a implementação de um relacionamento Um para Um inclui uma restrição de valor único na chave estrangeira.** 

Por exemplo, um fornecedor pode ter somente um CNPJ, se esses dados são representados em tabelas diferentes dentro do nosso banco de dados, é necessária a implementação do relacionamento um para um. Para ilustrar esse caso, veja o 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>5</mark>** 



<mark>seguinte exemplo:</mark> 

<mark>Relacionamento entre fornecedores e CNPJ</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

De acordo com o exemplo apresentado, é possível que algum fornecedor, representado na tabela Fornecedores, possa NÃO ter um CNPJ? 



**Neste caso a Cardinalidade Um para Um (1:1) é a correta? Ou seria mais correto uma cardinalidade Um para Zero ou Um (1:0,1)?** 

# **2. Integridade referencial - criação do modelo de dados** 

Para garantir a integridade referencial, o banco de dados deve ser configurado para impor restrições de chave estrangeira. Isso significa que qualquer valor em uma coluna de chave estrangeira deve corresponder a um valor existente na coluna de chave primária associada ou ser nulo, se permitido. Para exemplificar a integridade referencial, observe o modelo a seguir: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>6</mark>** 



<mark>Modelo de banco de dados completo</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Esse modelo é apropriado para um banco de dados que represente **Fornecedores** , que possuem **CNPJ** , fornecem **Produtos** organizados em **Categorias** . Nesse modelo, temos três tipos de relacionamento ~~<u>s:</u>~~ 



<!-- Start of picture text -->
1.<br><!-- End of picture text -->

**Um para Muitos (1:N)** Um Fornecedor pode fornecer diversos Produtos. 



<!-- Start of picture text -->
2.<br>Um para Um (1:1)<br>Um Fornecedor só pode ter um CNPJ.<br><!-- End of picture text -->

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>7</mark>** 



###### **3.** 



**Muitos para Muitos (N:N)** Um Produto pode fazer parte de diversas Categorias, e uma Categoria possui diversos Produtos. 

Há uma consideração com relação à integridade referencial que deve ser observada neste momento: 



As tabelas que possuem chaves estrangeiras só podem ser criadas depois que as tabelas referenciadas existam. Ou seja, só podemos criar a tabela _CNPJ_ depois de criar a tabela Fornecedor, o mesmo vale para a tabela _Produtos_ . 



No caso da tabela associativa _Produtos_Categorias_ , esta só pode ser criada depois das tabelas _Produtos e Categorias_ . 

<mark>Desta forma, precisamos def</mark> i <mark>nir uma ordem em que as tabelas devem ser criadas:</mark> 



**Tabela Fornecedores e Categorias** 

Estas tabelas não possuem chaves estrangeiras e podem ser criadas conforme já foi abordado no curso. 



**<mark>Tabela CNPJ</mark>** 

Esta tabela tem a FK idFornecedor e implementa um relacionamento Um para Muitos (1:N) entre as entidades Fornecedores e CNPJ. 



###### **<mark>Tabela Produtos</mark>** 

Esta tabela tem a FK idFornecedor e implementa um relacionamento Um para Um (1:1) entre as entidades Fornecedores e Produtos. 



###### **Tabela** **_Produtos_Categorias_** 

Esta tabela tem duas FK idFornecedor e idCategoria e implementa um relacionamento Muitos para Muitos (N:N) entre as entidades Produtos e Categorias. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>8</mark>** 



Para criar o modelo proposto, devemos começar criando o banco de dados, utilizando o código: 

**<mark></> Código na área</mark>** 

-- ------------------------------------------------------ Schema Vendas -- ----------------------------------------------------CREATE SCHEMA IF NOT EXISTS `Vendas` ; USE `Vendas` ; 

Para compreender melhor, podemos perceber que utilizamos o comando CREATE SCHEMA no MySQL, que equivale a **CREATE DATABASE** . 

**Conceitualmente o SCHEMA diz respeito à estrutura de um Banco de Dados (Formato de tabelas, tipos de dados, relacionamentos etc), já o termo DATABASE pode ser utilizado para representar além do SCHEMA o conjunto de dados armazenados.** 

Também podemos ver o uso de comentários (iniciados por – ). Esses comentários servem para incluir anotações que facilitem o entendimento do código SQL e são ignorados pelo SGBD(Sistema de Gestão de Banco de Dados). 

Agora, podemos criar a tabela Fornecedores: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>9</mark>** 



#### **<mark></> Código na área</mark>** 

-- ------------------------------------------------------ Table `Fornecedores` -- ----------------------------------------------------CREATE TABLE IF NOT EXISTS `Fornecedores` ( `idFornecedor` INT UNSIGNED NOT NULL AUTO_INCREMENT, `nome` VARCHAR(100) NOT NULL, `email` VARCHAR(100) NOT NULL, `fone` VARCHAR(25) NOT NULL, PRIMARY KEY (`idFornecedor`)) ENGINE = InnoDB; 

É importante observar que, no final do comando CREATE é informado “ENGINE = InnoDB;”, e isso é necessário para garantir o funcionamento dos mecanismos de integridade relacional. O InnoDB compreende uma série de algoritmos utilizados no armazenamento dos dados para garantir  integridade e disponibilidade, e ele será o padrão que utilizaremos em todas as tabelas criadas no MySQL. 



<mark>Seguimos criando a tabela Categorias:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>10</mark>** 



#### **<mark></> Código na área</mark>** 

-- ------------------------------------------------------ Table `Categorias` -- ----------------------------------------------------CREATE TABLE IF NOT EXISTS `Categorias` ( `idCategoria` INT UNSIGNED NOT NULL AUTO_INCREMENT, `descricao` VARCHAR(45) NOT NULL, PRIMARY KEY (`idCategoria`)) ENGINE = InnoDB; 

<mark>Com as tabelas Fornecedores e Categorias criadas, podemos criar a tabela CNPJ:</mark> 

**<mark></> Código na área</mark>** 

-- ------------------------------------------------------ Table `CNPJ` -- ----------------------------------------------------CREATE TABLE IF NOT EXISTS `CNPJ` ( `idCNPJ` INT NOT NULL AUTO_INCREMENT, `numero` VARCHAR(45) NULL, `idFornecedor` INT UNSIGNED UNIQUE NOT NULL, PRIMARY KEY (`idCNPJ`, `idFornecedor`), FOREIGN KEY (`idFornecedor`) REFERENCES `Fornecedores` (`idFornecedor`)) ENGINE = InnoDB; 

Na criação da tabela CNPJ, podemos notar a definição da chave estrangeira idFornecedor pelo comando: 

**<mark></> Código na área</mark>** 

FOREIGN KEY (`idFornecedor`) REFERENCES `Fornecedores` (`idFornecedor`) A sintaxe deste comando é: FOREIGN KEY ( NOME_COLUNA_FK ) REFERENCES NOME_TABELA_ORIGEM (NOME_COLUNA_PK) 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>11</mark>** 



O relacionamento Um para Um (1:1) é garantido pelo comando UNIQUE na criação da coluna “idFornecedor”, como os valores não podem ser repetidos, isso garante que teremos no máximo um CNPJ para cada Fornecedor. 

**Desta forma, podemos entender o comando como: “Criar uma chave estrangeira na coluna idFornecedor”, que faz referência a tabela “Fornecedores”, coluna “idFornecedor”.** 

<mark>Seguindo o planejamento, podemos criar a tabela Produtos:</mark> 

**<mark></> Código na área</mark>** 

-- ------------------------------------------------------ Table `Produtos` -- ----------------------------------------------------CREATE TABLE IF NOT EXISTS `Produtos` ( `idProduto` INT UNSIGNED NOT NULL AUTO_INCREMENT, `nome` VARCHAR(100) NOT NULL, `descricao` VARCHAR(45) NOT NULL, `preco` DECIMAL(10,2) NULL, `idFornecedor` INT UNSIGNED NOT NULL, PRIMARY KEY (`idProduto`, `idFornecedor`), FOREIGN KEY (`idFornecedor`) REFERENCES `Fornecedores` (`idFornecedor`)) ENGINE = InnoDB; 

Da mesma forma que o CNPJ, a tabela Produtos também tem uma FK para a tabela Fornecedores. 

Para concluir, criamos a tabela associativa Produtos_Categorias: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>12</mark>** 



#### **<mark></> Código na área</mark>** 

-- ------------------------------------------------------ Table `Produtos_Categorias` -- ----------------------------------------------------CREATE TABLE IF NOT EXISTS `Produtos_Categorias` ( `idProduto` INT UNSIGNED NOT NULL, `idCategoria` INT UNSIGNED NOT NULL, PRIMARY KEY (`idProduto`, `idCategoria`), FOREIGN KEY (`idProduto`) REFERENCES `Produtos` (`idProduto`), FOREIGN KEY (`idCategoria`) REFERENCES `Categorias` (`idCategoria`)) ENGINE = InnoDB; 

Agora, observe que a tabela seguinte tem duas chaves estrangeiras e, como vimos, implementa o relacionamento **Muitos para Muitos** no banco de dados. Com o banco criado, podemos testar as seguintes situações com sucesso: 



<!-- Start of picture text -->
Incluir Fornecedores e  Incluir um CNPJ para cada<br>Categorias; Fornecedor;<br>Incluir Produtos para  Incluir Produtos em<br>determinado Fornecedor  Categorias, definindo os<br>definindo o idFornecedor; idProduto e idCategoria na<br>Tabela Produtos_Categorias.<br><!-- End of picture text -->

Da mesma forma, o SGBD deve evitar que determinadas ações possam ser executadas, mantendo a integridade dos dados. <mark>Observe</mark> o modelo seguinte: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>13</mark>** 



<mark>Incluir mais de um CNPJ para um mesmo Fornecedor; Incluir CNPJ sem um Fornecedor def</mark> i <mark>nido; Incluir Produtos sem um Fornecedor def</mark> i <mark>nido;</mark> 

<mark>Apagar um Fornecedor que tenha Produtos registrados; Apagar um Fornecedor que tenha um CNPJ cadastrado; Apagar uma Categoria que Possua Produtos;</mark> 

<mark>Apagar um Produto que seja parte de uma Categoria.</mark> 

As restrições garantem que o Banco de Dados nunca esteja em um estado inconsistente, ou seja, tenha dados que não sejam compatíveis com o modelo implementado. Por exemplo, manter armazenados produtos de um fornecedor que foi apagado. 

Por padrão, o MySQL, impede que operações como modificação e remoção sejam executadas se elas forem criar inconsistências nos dados. Nesses casos, um erro parecido com este será exibido: 

_“Error Code: 1451. Cannot delete or update a parent row: a_ **_foreign key constraint fails_** _(`Vendas`.`CNPJ`, CONSTRAINT `CNPJ_ibfk_1` FOREIGN KEY (`idFornecedor`) REFERENCES `Fornecedores` (`idFornecedor`))”_ 

Esse erro foi gerado tentando remover um fornecedor que tem um CNPJ cadastrado. A forma possível de fazer esta remoção é removendo todas as FK que fazem referência ao dado. Ou seja, removemos o CNPJ e só depois o Fornecedor. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>14</mark>** 



# **3. Integridade referencial - eventos de delete update** 

Existem formas de alterar o comportamento padrão do mecanismo de integridade referencial do banco de dados. Podemos definir o comportamento padrão, alterando a criação da chave estrangeira, incluindo as diretrizes ON DELETE e ON UPDATE. 

Por exemplo, se desejarmos que o CNPJ do Fornecedor seja apagado juntamente com o Fornecedor, podemos utilizar o seguinte comando CREATE: 

**<mark></> Código na área</mark>** 

-- ------------------------------------------------------ Table `CNPJ` -- ----------------------------------------------------CREATE TABLE IF NOT EXISTS `CNPJ` ( `idCNPJ` INT NOT NULL AUTO_INCREMENT, `numero` VARCHAR(45) NULL, `idFornecedor` INT UNSIGNED UNIQUE NOT NULL, PRIMARY KEY (`idCNPJ`, `idFornecedor`), FOREIGN KEY (`idFornecedor`) REFERENCES `Fornecedores` (`idFornecedor`) **ON DELETE CASCADE** )ENGINE = InnoDB; 

Desta forma, quando apagamos um Fornecedor que tenha um CNPJ cadastrado, em vez de recebermos o erro referente a FK, o CNPJ é apagado, e a integridade do banco é mantida. 

Além do evento de DELETE, podemos definir o comportamento para o evento de UPDATE também. <mark>Os comportamentos possíveis são:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>15</mark>** 



|**CASCADE**|●<br>ON DELETE CASCADE: quando uma linha na tabela pai é<br>excluída, todas as linhas correspondentes na tabela filha são<br>automaticamente excluídas.<br>●<br>ON UPDATE CASCADE: quando a chave primária em uma<br>linha na tabela pai é atualizada, todas as linhas<br>correspondentes na tabela filha são automaticamente<br>atualizadas para refletir essa mudança.|
|---|---|
|**SET NULL**|●<br>ON DELETE SET NULL: quando uma linha na tabela pai é<br>excluída, todas as linhas correspondentes na tabela filha são<br>atualizadas para NULL no campo da chave estrangeira.<br>●<br>ON UPDATE SET NULL: quando a chave primária em uma<br>linha na tabela pai é atualizada, todas as linhas<br>correspondentes na tabela filha são atualizadas para NULL<br>no campo da chave estrangeira.|
|**SET DEFAULT (não**<br>**suportado no**<br>**MySQL)**|●<br>ON DELETE SET DEFAULT: quando uma linha na tabela pai é<br>excluída, todas as linhas correspondentes na tabela filha são<br>atualizadas para um valor padrão no campo da chave<br>estrangeira.<br>●<br>ON UPDATE SET DEFAULT: quando a chave primária em uma<br>linha na tabela pai é atualizada, todas as linhas<br>correspondentes na tabela filha são atualizadas para um<br>valor padrão no campo da chave estrangeira.|
|**RESTRICT**|●<br>ON DELETE RESTRICT: impede a exclusão de uma linha na<br>tabela pai se houver linhas correspondentes na tabela filha.<br>A operação de exclusão falhará.<br>●<br>ON UPDATE RESTRICT: impede a atualização de uma chave<br>primária na tabela pai se houver linhas correspondentes na<br>tabela filha. A operação de atualização falhará.|
|**NO ACTION**|●<br>ON DELETE NO ACTION: semelhante a RESTRICT, mas a<br>verificação de restrições é diferida até o final da transação.<br>●<br>ON UPDATE NO ACTION: semelhante a RESTRICT, mas a<br>verificação de restrições é diferida até o final da transação.|



**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>16</mark>** 



# **4. Fundamentos de álgebra relacional** 

Acompanhe, a seguir, os conceitos fundamentais relacionados à álgebra relacional. Para começar, conheça o conceito de **normalização** . 

## **<mark>Introdução à normalização</mark>** 

A normalização é um método estruturado de organizar dados em um banco de dados com o objetivo de reduzir a redundância e aumentar a integridade dos dados. Esse processo envolve a decomposição de tabelas grandes e complexas em tabelas menores e mais simples, que são inter-relacionadas por meio de chaves primárias e estrangeiras. 



<mark>Conheça, agora, os principais objetivos da normalização:</mark> 

<mark>Eliminar a redundância de dados. Minimizar a duplicidade de dados.</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>17</mark>** 



<mark>Assegurar a integridade dos dados.</mark> 

<mark>Simplif</mark> i <mark>car a manutenção do banco de dados.</mark> 

Melhorar o desempenho das operações de inserção, atualização e exclusão de dados. 

<mark>Veja, a seguir, os riscos potenciais em projetos de bancos de dados relacionais:</mark> 







**Redundância de dados** 

Dados duplicados ocupam espaço de armazenamento e complicam as atualizações. 

**Incapacidade de representar informações** Ocorrência de valores nulos. 

**Perda de informações** Projetos mal planejados podem resultar na fragmentação inadequada de esquemas relacionais com muitos atributos. 

# **<mark>5. Formas normais</mark>** 

<mark>Agora, conheça quando uma tabela estará na primeira forma nominal.</mark> 

## **<mark>Primeira Forma Normal (1FN)</mark>** 

<mark>Uma tabela está na primeira forma normal se:</mark> 

<mark>Todos os atributos contêm apenas valores atômicos (indivisíveis).</mark> 

<mark>Todos os registros são únicos.</mark> 

<mark>Veja um exemplo na imagem a seguir:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>18</mark>** 



Reprova atributos multivalorados, compostos e suas combinações 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>A seguir, veja como converter a tabela para Primeira Forma Normal:</mark> 

<mark>Convertendo para Primeira Forma Normal (1FN)</mark> 

<mark>Decomposição de coluna composta “endereço”</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Para compreender a correção de atributos multivalorados, observe o exemplo seguinte: 

<mark>Correção de atributos multivalorados</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Além correção de atributos multivalorados, podemos definir o modelo de dados do projeto, conforme o exemplo a seguir: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>19</mark>** 



<mark>Dados do Projeto</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Conheça agora como organizar os dados em planilha para ajustar e otimizar as informações: 

##### <mark>Ajustando os dados em um planilha</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Como podemos perceber, a organização adequada de dados em uma planilha é essencial para garantir a clareza e a eficiência na análise de informações. Vamos, agora, compreender como converter para primeira forma normal (FN): 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>20</mark>** 



<mark>Convertendo para Primeira Forma Normal (1FN)</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>Segunda Forma Normal (2FN)</mark>** 

A dependência parcial é quando ocorre quando uma coluna depende apenas de parte de uma chave primária composta. Vamos agora compreender como colocar uma tabela na segunda forma normal. 

<mark>Uma tabela está na segunda forma normal se:</mark> 

<mark>Está na 1FN.</mark> 

Todos os atributos não chave são funcionalmente dependentes de toda a chave primária, ou seja, não contém dependências parciais. 

<mark>Observe um exemplo:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>21</mark>** 





<mark>Fonte: Elaborada pelos autores (2024).</mark> 

No exemplo seguinte, podemos perceber que a identificação ou a relação de um dado específico está atrelada ao campo "CodEmp" (código da empresa), em vez de ser determinada pela chave primária da tabela. 

**Para cada coluna não chave é importante fazer a seguinte pergunta: ”a coluna depende de toda a chave ou de apenas parte dela?”** 

A conversão de uma tabela para a segunda forma normal (2FN) é um processo de normalização que visa eliminar dependências parciais. E, para que uma tabela esteja em 2FN, ela deve primeiramente estar na primeira forma normal (1FN) , conforme exemplo seguinte: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>22</mark>** 



<mark>Convertendo para Segunda Forma Normal (2FN)</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>Terceira Forma Normal (3FN)</mark>** 

<mark>Uma tabela está na terceira forma normal se:</mark> 

<mark>Está na 2FN.</mark> 

Não possui **dependências transitivas** (um atri ~~bu~~ to não chave não depende de outro atributo não chave). 



<!-- Start of picture text -->
Cyberpedia<br><!-- End of picture text -->

**Dependência transitiva** : uma dependência funcional transitiva ocorre quando uma coluna, além de depender da chave primária da tabela, depende de outra coluna ou conjunto de colunas da tabela. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>23</mark>** 



<mark>A seguir, confra um exemplo de tabela da terceira forma normal (3FN):</mark> i 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Para tabelas com duas ou mais colunas não chaves, faça a seguinte pergunta “a coluna depende de alguma outra coluna não chave?”. Acompanhe o exemplo a seguir: 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Sobre conversão para terceira forma normal (3FN), observe:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>24</mark>** 





<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>Forma Normal de Boyce-Codd (FNBC)</mark>** 

Uma tabela está na FNBC se, e somente se, todo atributo não chave depender funcionalmente diretamente da chave primária, ou seja, não há dependências entre atributos não chave. 

<mark>Uma tabela está na FNBC se:</mark> 

<mark>Está na 3FN.</mark> 

Para cada dependência funcional X→YX \rightarrow YX→Y, X é uma superchave. 

Por exemplo, considere uma relação em que uma tabela violaria a FNBC, mas está na 3FN. A tabela deve ser reorganizada para garantir que cada dependência seja em relação a uma super chave. 

## **<mark>Quarta Forma Normal (4FN)</mark>** 

<mark>Uma tabela está na quarta forma normal se:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>25</mark>** 



<mark>Está na FNBC e 3FN.</mark> 

<mark>Não possui dependências multivaloradas.</mark> 

A 4FN tem como objetivo eliminar a redundância de valores em uma tabela, isto é, caso um determinado valor possa ser obtido por meio de operações com outros valores, não é necessário criar um campo exclusivo para este resultado. 

A quarta forma normal (4FN) é uma etapa avançada de normalização que elimina dependências multivaloradas em uma tabela. Para que uma tabela esteja em 4FN, ela deve primeiramente estar na terceira forma normal (3FN) e não conter conjuntos de atributos independentes, conforme exemplo seguinte: 

Veja o exemplo 1. 

Na tabela de “Pessoa” há um campo chamado “Data_Nascimento” e outro “Idade”. Essas informações refletem a mesma característica e, com isso, uma delas pode ser eliminada. 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>Quinta Forma Normal (5FN)</mark>** 

<mark>Uma tabela está na quinta forma normal se:</mark> 

###### <mark>Está na 4FN.</mark> 

Não possui dependências de junção, ou seja, a decomposição da tabela em outras tabelas menores deve permitir a reconstrução exata da tabela original. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>26</mark>** 



# **6. Introdução à álgebra relacional** 

A álgebra relacional é uma linguagem de consulta formal que permite a manipulação e a recuperação de dados armazenados em bancos de dados relacionais. Desenvolvida por Edgar F. Codd, a álgebra relacional usa operações matemáticas para realizar consultas e modificações nos dados. 

A linguagem SQL é baseada nos conceitos da álgebra relacional. SQL, Álgebra Relacional e Cálculo Relacional de Tuplas são equivalentes para expressar consultas, porém o SQL é mais poderoso por causa dos recursos de contagem, ordenação (cláusula order by ) e agrupamento (cláusula group by ). 



As operações da álgebra relacional são normalmente divididas em dois grupos. O primeiro deles inclui um conjunto de operações da teoria de conjuntos. As operações são UNION, INTERSECTION, DIFFERENCE e CARTESIAN PRODUCT. 

O segundo grupo consiste em operações desenvolvidas especificamente para bases de dados relacionais, tais como: SELECT, PROJECT e JOIN entre outras. 

## **Operações básicas da álgebra relacional-seleção** 

A operação de seleção filtra as tuplas de uma relação que satisfazem a uma determinada condição. É representada pela letra grega σ (sigma). 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>27</mark>** 



A operação SELECT é usada para selecionar um subconjunto de tuplas de uma relação, as quais devem satisfazer uma condição de seleção. 

<mark>Características:</mark> 

<mark>Retorna tuplas que satisfazem um predicado;</mark> 

<mark>Resultado: subconjunto horizontal de uma relação.</mark> 

<mark>Veja um exemplo:</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Em outras palavras, a sequência das operações de seleção não afeta o conjunto de resultados retornados, que pode ser expressa de forma compacta como uma única seleção onde todas as condições são combinadas por meio de operadores lógicos. Observe o exemplo seguinte: 

**SELECT é comutativo (pode ser aplicada em qualquer ordem): σ <cond1> (σ <cond2> (R))= σ<cond2> (σ<cond1> (R)) Ou pode ser escrito: σ <cond1> AND <cond2> AND ... AND <condn>(R)** 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>28</mark>** 



Acompanhe o **exemplo 1** : 

A seleção de um subconjunto de tuplas da relação EMPREGADOS que trabalham para o departamento 4 ou que tenham salário maior que 3000. Cada uma dessas condições é especificada individualmente, usando a operação SELECT como segue: 

σ NDEP = 4 (EMPREGADO) σ SALÁRIO > 3000 (EMPREGADO) 

Agora, veja o **exemplo 2** : 

As cláusulas podem ser utilizadas em conjunto com os operadores lógicos {AND, OR NOT} para formar uma condição de seleção composta. Por exemplo, suponha que se deseja selecionar as tuplas de todos os empregados que ou trabalham no departamento 4 com salário superior a R$ 2.500,00 ou trabalham no departamento 5 e ganham mais que R$ 3.000,00. Neste caso, pode-se especificar a consulta da seguinte forma: 

σ (NDEP = 4 AND SALÁRIO > 2500) OR (NDEP = 5 AND SALÁRIO > 3000) (EMPREGADO). 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

As cláusulas de seleção podem ser combinadas com operadores lógicos como **AND** , **OR** e **NOT** para formar condições compostas, permitindo filtrar registros de forma mais precisa em uma consulta, conforme modelo a seguir. 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>29</mark>** 



## **<mark>Projeção (π)</mark>** 

A projeção seleciona apenas certos atributos de uma relação, eliminando os duplicados. Pensando na relação como uma tabela, o operador SELECT seleciona algumas linhas da tabela, enquanto descarta outras. 

O operador PROJECT, por outro lado, seleciona certas colunas da tabela e descarta outras. Se existir o interesse sobre determinados atributos da relação, pode-se usar o PROJECT para “projetar” a relação sobre esses atributos. 

Por exemplo, suponha a necessidade de listar, para cada empregado, os atributos PNOME, SNOME e SALÁRIO; então pode-se usar o PROJECT como segue: π SNOME, PNOME, SALÁRIO (EMPREGADO) 

<mark>Características:</mark> 

<mark>Retorna um ou mais atributos de interesse; Resultado: subconjunto vertical de uma relação.</mark> 

<mark>Notação</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>30</mark>** 



<mark>Eliminação automática de duplicatas</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

O número de tuplas na relação resultante sempre será igual ou menor que a quantidade de tuplas na relação original. 

Note-se que: 



<!-- Start of picture text -->
π <lista1> (π <lista2> (R)) = π <lista1> ®<br><!-- End of picture text -->

caso <lista2> contenha os atributos de <lista1>; caso contrário, o lado esquerdo da igualdade acima estará incorreto. 

A comutatividade não é válida para PROJECT. 

##### <mark>Exemplo</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>31</mark>** 



<mark>π SNOME, PNOME, SALÁRIO (EMPREGADO)</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Agora, observe a tabela abaixo:</mark> 

<mark>π SEXO, SALÁRIO (EMPREGADO)</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Em geral, existe a necessidade de se aplicar várias operações da álgebra relacional, uma após a outra. Pode-se escrever essas operações em apenas uma única expressão da álgebra relacional ou aplicar uma única operação por vez e criar relações intermediárias. 

Neste último caso, deve-se dar nomes às relações intermediárias. Por exemplo, deseja-se recuperar o primeiro nome, o último nome e o salário de todos os empregados que trabalham no departamento 5. 

Isso pode ser feito aplicando-se os operadores SELECT e PROJECT: 

π PNOME, SNOME, SALÁRIO (σ NDEP=5 (EMPREGADO)) 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>32</mark>** 



Alternativamente, pode-se explicitar a sequência de operações, dando um nome para cada relação intermediária: 

DEP5_EMPS ← σ NDEP=5 (EMPREGADO) RESULT ← π PNOME, SNOME, SALÁRIO (DEP5_EMPS) 

<mark>Exemplo</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Sendo AR a base para a formação de operações sobre bancos de dados relacionais, <mark>pode-se concluir que:</mark> 

<mark>SQL deve permitir a seleção e a projeção de atributos em tabelas.</mark> SQL deve disponibilizar operadores relacionados tanto para a seleção como para a projeção em tabelas. 

<mark>Veja um modelo a seguir:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>33</mark>** 

<mark>Exemplos</mark> 







<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>União (</mark>** <mark>∪</mark> **<mark>)</mark>** 

A união de duas relações retorna uma nova relação contendo todas as tuplas que estão em pelo menos uma das relações. 

<mark>Características:</mark> 

<mark>Retorna a união das tuplas de duas relações R1 e R2;</mark> 

<mark>Eliminação automática de duplicatas.</mark> 

Notação: 

relação 1  U  relação 2 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>34</mark>** 



O resultado dessa operação representada por R1 U R2 é uma relação T que inclui todas as tuplas que se encontram em R1 e todas as tuplas que se encontram em R2: 

<mark>Exemplo</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Podemos perceber que a Implementando a união da álgebra relacional exige tabelas compatíveis. 

###### **Obs.: não existe um mapeamento direto das operações de União, Diferença e Intersecção para SQL!** 

<mark>Exemplo</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Buscar o código e nome dos pacientes e médicos.</mark> 

**<mark></> Código na área</mark>** 

SELECT cdPaciente, nmPaciente FROM paciente UNION 

SELECT cdMedico, nmMedico FROM medico 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>35</mark>** 



## **<mark>Diferença (−)</mark>** 

A diferença de duas relações retorna uma nova relação contendo as tuplas que estão em uma relação e não estão na outra. 

Característica: 

- Retorna as tuplas presentes em R1 e ausentes em R2. 

Notação: 



<!-- Start of picture text -->
relação 1    -     relação 2<br><!-- End of picture text -->

O resultado desta operação representada por R1 - R2 é uma relação T que inclui todas as tuplas que estão em R1 mas não estão em R2. 

##### <mark>Exemplo</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>Intersecção (</mark>** <mark>ᑎ</mark> **<mark>)</mark>** 

Retorna as tuplas comuns a R1 e R2. 

Notação: 



<!-- Start of picture text -->
                   relação 1    ᑎ   relação 2<br><!-- End of picture text -->

O resultado dessa operação representada por R1 ᑎ R2 é uma relação T que inclui as tuplas que se encontram em R1 e em R2 ao mesmo tempo. Observe o modelo 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>36</mark>** 



<mark>seguinte:</mark> 

##### <mark>Exemplo</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>Produto cartesiano (×)</mark>** 

O produto cartesiano é uma operação binária que combina todas as tuplas de duas tabelas. Diferentemente da operação união, o produto cartesiano não exige que as tuplas das tabelas tenham exatamente o mesmo tipo. O produto cartesiano permite, então, a consulta entre tabelas relacionadas, utilizando uma condição de seleção apropriada. <mark>Conheça</mark> suas principais características a seguir: 



<!-- Start of picture text -->
Retorna todas as combinações de  Grau do resultado (número de<br>tuplas de duas relações R1 e R2; colunas) : grau(R1) + grau(R2)<br>Cardinalidade do resultado  Notação : relação 1 X relação 2<br>(número de linhas) :<br>cardinalidade(R1) * cardinalidade(R2)<br><!-- End of picture text -->

O resultado de um produto cartesiano é uma nova tabela formada pela combinação das tuplas das tabelas sobre as quais aplicou-se a operação, conforme exemplo seguinte. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>37</mark>** 



<mark>Exemplo</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Agora, observe um modelo de como elaborar o Mapeamento Para SQL:</mark> 

<mark>Mapeamento Para SQL</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

O produto cartesiano é uma operação binária que combina todas as tuplas de duas tabelas. O produto cartesiano permite, então, a consulta entre tabelas relacionadas utilizando uma condição de seleção apropriada. O resultado de um produto cartesiano é uma nova tabela, formada pela combinação das tuplas das tabelas sobre as quais aplicou-se a operação. 

Considerando as seguintes tabelas: 

Paciente(#cdPaciente, nmPaciente, deEndPaciente, deTelPaciente, dtNasc, &cdPlanoSaude) Consulta(#cdConsulta, &cdMedico, &cdPaciente, deConsulta, dtConsulta, hrConsulta, 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>38</mark>** 



<mark>deMedicacao, deDiagnostico, nuValor):</mark> 

<mark>Exemplo</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>Junção (</mark>** <mark>⨝</mark> **<mark>)</mark>** 

A operação Junção atua de forma similar à operação produto cartesiano. Porém, neste caso, a tabela resultante conterá apenas as combinações das tuplas que se relacionam de acordo com uma determinada condição de junção. 

###### **A junção combina tuplas de duas relações com base em uma condição comum.** 

Característica: 

Retorna a combinação de tuplas de duas relações R1 e R2 que satisfazem a um predicado: 

##### <mark>Notação</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>39</mark>** 



<mark>Agora veja um modelo de aplicação, como no exemplo a seguir:</mark> 

<mark>Exemplo</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Ao elaborar o mapeamento SQL, é possível obter o seguinte resultado:</mark> 

<mark>Mapeamento Para SQL</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Agora, observe o exemplo seguinte:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>40</mark>** 





<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>Renomeação (ρ)</mark>** 

A operação de renomeação é usada para renomear os atributos de uma relação. Veja a seguir alguns modelos: 

<mark>Notação</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>A seguir, conheça outros modelos de aplicação:</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>41</mark>** 



Neste caso, é preciso selecionar código e nome dos pacientes como “Codigo” e “Nome”. 



<!-- Start of picture text -->
SQL<br><!-- End of picture text -->

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

Para facilitar a identificação e o gerenciamento de informações em um banco de dados de pacientes, é comum utilizar colunas específicas para armazenar dados essenciais. Nesse contexto, os atributos "Código" e "Nome" são utilizados para representar, respectivamente, o identificador único de cada paciente e o seu nome. Observe o modelo seguinte: 

**<mark></> Código na área</mark>** 

<mark>SELECT cdPaciente    AS Codigo, nmPaciente AS Nome FROM paciente</mark> 

# **7. Junções - JOIN** 

O comando JOIN no SQL é usado para combinar registros de duas ou mais tabelas com base em uma condição relacionada entre elas. Existem vários tipos de JOINs, cada um com suas particularidades. 

Para isso, vamos considerar as tabelas: **funcionários** e **departamentos** . As tabelas e seus dados serão os seguintes: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>42</mark>** 



##### <mark>Tabela funcionários</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Agora, observe a aplicação do modelo: Departamentos</mark> 

##### <mark>Tabela departamentos</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

<mark>Agora vamos ver os principais tipos de junções (JOINs).</mark> 

## **<mark>INNER JOIN</mark>** 

Considerando duas tabelas, o comando INNER JOIN retorna registros que têm valores correspondentes em determinada coluna de ambas as tabelas. 

**<mark></> Código na área</mark>** 

SELECT colunas FROM tabela1 INNER JOIN tabela2 ON tabela1.coluna_comum = tabela2.coluna_comum; 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>43</mark>** 



<mark>Veja a aplicação do modelo INNER JOIN:</mark> 

##### <mark>Junção do tipo INNER JOIN</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A imagem ilustra uma junção do tipo **INNER JOIN** entre duas tabelas. Ela é representada por dois círculos parcialmente sobrepostos, sendo que o círculo da esquerda simboliza a **Tabela 1** e o círculo da direita simboliza a **Tabela 2** . A área de interseção entre os dois círculos, destacada no centro, representa o resultado da junção, ou seja, os registros que têm correspondência em ambas as tabelas. Apenas essa área em comum é considerada no **INNER JOIN** , enquanto as partes externas dos círculos, que não se sobrepõem, representam os registros das tabelas que não têm correspondências e, portanto, não fazem parte do resultado. Observe o exemplo seguinte: 

#### **<mark></> Código na área</mark>** 

SELECT funcionarios.nome, departamentos.nome_departamento FROM funcionarios INNER JOIN departamentos ON funcionarios.id_departamento = departamentos.id; 

<mark>Veja a aplicação do resultado:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>44</mark>** 



<mark>Junção do tipo INNER JOIN</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>LEFT JOIN (ou LEFT OUTER JOIN)</mark>** 

Retorna todos os registros da tabela **funcionários** e os registros correspondentes da tabela **departamentos** . Se não houver correspondência, os resultados serão NULL do lado direito. 



<!-- Start of picture text -->
</> Código na área<br><!-- End of picture text -->

SELECT colunas FROM tabela1 LEFT JOIN tabela2 ON tabela1.coluna_comum = tabela2.coluna_comum; 

<mark>Exemplo</mark> 

##### <mark>LEFT JOIN</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>45</mark>** 



A imagem ilustra uma junção do tipo **LEFT JOIN** entre duas tabelas. Assim como na figura anterior, há dois círculos, sendo que o da esquerda representa a **Tabela 1** , e o da direita, a **Tabela 2** . A área de interseção entre os dois círculos, no centro, representa os registros que têm correspondência em ambas as tabelas. Além dessa interseção, todo o círculo da **Tabela 1** está destacado, indicando que o **LEFT JOIN** inclui todos os registros da **Tabela 1** , independentemente de haver correspondência na **Tabela 2** . As áreas do círculo da direita que não se sobrepõem não são consideradas, pois registros da **Tabela 2** sem correspondência na **Tabela 1** são ignorados. 

#### **<mark></> Código na área</mark>** 

SELECT funcionarios.nome, departamentos.nome_departamento FROM funcionarios LEFT JOIN departamentos ON funcionarios.id_departamento = departamentos.id; 

<mark>Agora, veja o resultado:</mark> 

##### <mark>Conclusão</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>RIGHT JOIN (ou RIGHT OUTER JOIN)</mark>** 

Retorna todos os registros da tabela **departamentos** e os registros correspondentes da tabela f **uncionarios** . Se não houver correspondência, os resultados serão NULL 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>46</mark>** 



<mark>do lado esquerdo.</mark> 

#### **<mark></> Código na área</mark>** 

SELECT colunas FROM tabela1 RIGHT JOIN tabela2 ON tabela1.coluna_comum = tabela2.coluna_comum; 

<mark>Observe a aplicação sobre o modelo a seguir:</mark> 

##### <mark>RIGHT JOIN</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A imagem ilustra uma junção do tipo **RIGHT JOIN** entre duas tabelas. Novamente, os dois círculos são usados, com o círculo da esquerda representando a **Tabela 1** e o da direita a **Tabela 2** . A área de interseção entre os dois círculos, no centro, representa os registros que têm correspondência em ambas as tabelas. Além dessa interseção, todo o círculo da **Tabela 2** está destacado, indicando que o **RIGHT JOIN** inclui todos os registros da **Tabela 2** , mesmo aqueles que não têm correspondência na **Tabela 1** . As áreas do círculo da esquerda que não se sobrepõem não fazem parte do resultado, pois registros da **Tabela 1** sem correspondência na **Tabela 2** são ignorados. 

Exemplo: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>47</mark>** 



**<mark></> Código na área</mark>** 

SELECT funcionarios.nome, departamentos.nome_departamento FROM funcionarios RIGHT JOIN departamentos ON funcionarios.id_departamento = departamentos.id; 

<mark>Neste contexto, observe a f</mark> i <mark>gura seguinte:</mark> 

##### <mark>Resultado</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>FULL JOIN (ou FULL OUTER JOIN)</mark>** 

Retorna todos os registros quando há uma correspondência em uma das tabelas. Se não houver correspondência, os resultados serão NULL no lado em que não houver correspondência. 

**<mark></> Código na área</mark>** 

SELECT colunas FROM tabela1 FULL JOIN tabela2 ON tabela1.coluna_comum = tabela2.coluna_comum; 

<mark>Observe o seguinte modelo de aplicação:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>48</mark>** 



##### <mark>FULL JOIN</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A imagem representa uma junção do tipo **FULL JOIN** entre duas tabelas. Dois círculos são utilizados, com o da esquerda representando a **Tabela 1** , e o da direita, a **Tabela 2** . A área de interseção entre os círculos, no centro, simboliza os registros que têm correspondência em ambas as tabelas. No entanto, tanto o círculo completo da **Tabela 1** quanto o círculo completo da **Tabela 2** estão destacados, indicando que o **FULL JOIN** inclui todos os registros de ambas as tabelas, independentemente de haver ou não correspondência entre elas 

###### Exemplo: 

#### **<mark></> Código na área</mark>** 

SELECT funcionarios.nome, departamentos.nome_departamento FROM funcionarios FULL JOIN departamentos ON funcionarios.id_departamento = departamentos.id; 

<mark>Para entender como funciona o procedimento, observe a imagem seguinte:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>49</mark>** 



<mark>Resultado</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>CROSS JOIN</mark>** 

Retorna o produto cartesiano das duas tabelas. Cada linha da tabela **funcionarios** é combinada com todas as linhas da tabela **departamentos** . 



<!-- Start of picture text -->
</> Código na área<br><!-- End of picture text -->

SELECT colunas FROM tabela1 CROSS JOIN tabela2; 

<mark>Para entender melhor esse processo, observe a seguinte imagem:</mark> 

##### <mark>CROSS JOIN</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>50</mark>** 



A imagem representa uma junção do tipo **CROSS JOIN** entre duas tabelas, visualizada com dois círculos: o círculo da esquerda simboliza a **Tabela 1** , e o da direita, a **Tabela 2** . No interior do círculo da **Tabela 1** , há **dois pontos** , representando os registros dessa tabela, enquanto o círculo da **Tabela 2** contém **três pontos** , que representam seus registros. Cada ponto da **Tabela 1** está conectado a todos os pontos da **Tabela 2** , ilustrando o conceito de **CROSS JOIN** , em que cada registro de uma tabela é combinado com todos os registros da outra tabela, formando o produto cartesiano. 

Exemplo: 

#### **<mark></> Código na área</mark>** 

SELECT funcionarios.nome, departamentos.nome_departamento FROM funcionarios CROSS JOIN departamentos; 

<mark>Observe a imagem seguinte, para compreender o produto cartesiano:</mark> 

##### <mark>Resultado</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>51</mark>** 



## **<mark>SELF JOIN</mark>** 

Um **SELF JOIN** é uma junção de uma tabela com ela mesma. Vamos supor que queremos encontrar funcionários que trabalham no mesmo departamento. 

#### **<mark></> Código na área</mark>** 

SELECT a.colunas, b.colunas FROM tabela1 a INNER JOIN tabela2 b ON a.coluna_comum = b.coluna_comum; 

<mark>Para compreender melhor, observe a imagem seguinte:</mark> 



<!-- Start of picture text -->
SELF JOIN<br><!-- End of picture text -->



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A imagem ilustra uma junção do tipo **SELF JOIN** , representada por um único círculo que simboliza uma tabela. Do círculo, parte uma seta que sai dele e retorna ao próprio círculo, o que indica que a tabela está sendo combinada consigo mesma. 

**Isso representa o conceito de SELF JOIN, no qual uma tabela é unida a si mesma, permitindo que seus registros sejam relacionados entre si com base em uma condição específica.** 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>52</mark>** 



Veja um exemplo de aplicação a seguir 

Exemplo: 

**<mark></> Código na área</mark>** 

SELECT f1.nome AS Funcionario1, f2.nome AS Funcionario2 FROM funcionarios f1 INNER JOIN funcionarios f2 ON f1.id_departamento = f2.id_departamento AND f1.id != f2.id; 

<mark>Vamos analisar a imagem que segue:</mark> 

##### <mark>Resultado</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A seguir, veremos uma variação dos JOINs conhecidas como junções excluídas (Excluding Join). 

**Esses Joins são variações específicas que permitem selecionar registros que estão em uma tabela, mas não em outra.** 

## **<mark>LEFT EXCLUDING JOIN</mark>** 

<mark>Um</mark> **<mark>LEFT EXCLUDING JOIN</mark>** <mark>retorna todos os registros da tabela à esquerda</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>53</mark>** 



**<mark>funcionarios</mark>** <mark>que não têm correspondência na tabela à direita de</mark> **<mark>departamentos</mark>** <mark>.</mark> 

#### **<mark></> Código na área</mark>** 

SELECT a.colunas, b.colunas FROM tabela1 a LEFT JOIN tabela2 b ON a.coluna_comum = b.coluna_comum; **WHERE b.coluna_comum IS NULL** 

O **LEFT EXCLUDING JOIN** é uma operação que combina registros de duas tabelas, retornando todos os registros da tabela à esquerda. Observe a figura a seguir: 

##### <mark>LEFT EXCLUDING JOIN</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A imagem representa uma junção do tipo **LEFT EXCLUDING JOIN** entre duas tabelas, usando dois círculos. O círculo da esquerda representa a **Tabela 1** , e o da direita, a **Tabela 2** . Apenas a parte do círculo da **Tabela 1** que não se sobrepõe com o círculo da **Tabela 2** está destacada, simbolizando os registros exclusivos da **Tabela 1** , ou seja, aqueles que não têm correspondência na **Tabela 2** . A interseção e a área do círculo da **Tabela 2** estão vazias, o que indica que o **LEFT EXCLUDING JOIN** retorna apenas os registros da **Tabela 1** que não têm correspondência na **Tabela 2** . 

Exemplo: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>54</mark>** 





<!-- Start of picture text -->
</> Código na área<br>SELECT funcionarios.nome<br>FROM funcionarios<br>LEFT JOIN departamentos<br>ON funcionarios.id_departamento = departamentos.id<br>WHERE departamentos.id IS NULL;<br><!-- End of picture text -->

<mark>Veja o resultado</mark> 



<!-- Start of picture text -->
Resultado<br><!-- End of picture text -->



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

## **<mark>RIGHT EXCLUDING JOIN</mark>** 

Um **RIGHT EXCLUDING JOIN** retorna todos os registros da tabela à direita, e **departamentos** que não têm correspondência na tabela **funcionários** à esquerda. 

Sintaxe: 



<!-- Start of picture text -->
</> Código na área<br>SELECT a.colunas, b.colunas<br>FROM tabela1 a<br>RIGHT JOIN tabela2 b<br>ON a.coluna_comum = b.coluna_comum;<br>WHERE a.coluna_comum IS NULL<br><!-- End of picture text -->

A consulta SQL apresentada utiliza um **RIGHT JOIN** para combinar registros de duas tabelas, "tabela1" e "tabela2", com base em uma coluna comum que elas compartilham. Observe a ilustração seguinte: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>55</mark>** 



##### <mark>RIGHT EXCLUDING JOIN</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A imagem representa uma junção do tipo **RIGHT EXCLUDING JOIN** entre duas tabelas, ilustrada com dois círculos. O círculo da esquerda representa a **Tabela 1** e o da direita, a **Tabela 2** . Apenas a parte do círculo da **Tabela 2** que não se sobrepõe com o círculo da **Tabela 1** está destacada, simbolizando os registros exclusivos da **Tabela 2** , ou seja, aqueles que não têm correspondência na **Tabela 1** . A interseção e a área do círculo da **Tabela 1** estão vazias, indicando que o **RIGHT EXCLUDING JOIN** retorna somente os registros da **Tabela 2** que não têm correspondência na **Tabela 1** . 



<!-- Start of picture text -->
</> Código na área<br><!-- End of picture text -->

SELECT departamentos.nome_departamento FROM funcionarios RIGHT JOIN departamentos ON funcionarios.id_departamento = departamentos.id WHERE funcionarios.id_departamento IS NULL; 

<mark>Veja como se apresenta o resultado:</mark> 

##### <mark>Resultado</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>56</mark>** 



## **<mark>OUTER EXCLUDING JOIN</mark>** 

Um OUTER EXCLUDING JOIN retorna todos os registros que não têm correspondência entre as tabelas. Isso inclui registros da tabela à esquerda que não têm correspondência na tabela à direita e registros da tabela à direita que não têm correspondência na tabela à esquerda. 

O **OUTER EXCLUDING JOIN** é uma operação de junção que retorna todos os registros que não têm correspondência entre duas tabelas. 



<!-- Start of picture text -->
</> Código na área<br><!-- End of picture text -->

SELECT a.colunas, b.colunas FROM tabela1 a RIGHT JOIN tabela2 b ON a.coluna_comum = b.coluna_comum; WHERE a.coluna_comum IS NULL 

<mark>Observe o modelo seguinte:</mark> 

##### <mark>OUTER EXCLUDING JOIN</mark> 

<mark>Fonte: Elaborada pelos autores (2024).</mark> 

A imagem representa uma junção do tipo **OUTER EXCLUDING JOIN** entre duas tabelas, visualizada com dois círculos. O círculo da esquerda simboliza a **Tabela 1** , e o da direita, a **Tabela 2** . Nessa figura, apenas as áreas externas dos círculos que não se sobrepõem estão destacadas, representando os registros que estão presentes exclusivamente em uma das tabelas, mas não em ambas. A interseção entre os dois círculos está vazia, indicando que os registros que têm correspondência entre as 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>57</mark>** 



tabelas são excluídos do resultado dessa junção. O OUTER EXCLUDING JOIN retorna apenas os registros sem correspondência nas duas tabelas. 

Exemplo: 

**<mark></> Código na área</mark>** 

SELECT funcionarios.nome, departamentos.nome_departamento FROM funcionarios FULL JOIN departamentos ON funcionarios.id_departamento = departamentos.id WHERE funcionarios.id_departamento IS NULL OR departamentos.id IS NULL; 

<mark>Veja como se apresenta o resultado:</mark> 

<mark>Resultado</mark> 



<mark>Fonte: Elaborada pelos autores (2024).</mark> 

# **<mark>8. Visões - Views</mark>** 

Uma visão, ou _view_ no inglês, é uma tabela virtual baseada no resultado de uma consulta SQL. Ela não armazena dados fisicamente, mas apresenta dados de uma ou mais tabelas conforme a definição da view. As views são usadas para simplificar consultas complexas, melhorar a segurança dos dados e fornecer uma camada de abstração para os dados subjacentes. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>58</mark>** 





<!-- Start of picture text -->
As views são usadas para<br>simplificar consultas complexas,<br>melhorar a segurança dos dados<br>e fornecer uma camada de<br>abstração para os dados<br>subjacentes.<br><!-- End of picture text -->

<mark>Aqui estão algumas características e usos das views:</mark> 

##### <mark>Usos das views</mark> 

###### **<mark>Técnicas Características</mark>** 

Uma view pode simplificar consultas complexas ~~,~~ **<mark>Simplif</mark> i** **<mark>cação de Consultas</mark>** encapsulando uma consulta complexa em uma tabela virtual que pode ser usada como uma tabela normal. As  podem restringir o acesso a certos dados. Por exemplo, você pode criar uma view que mostra **<mark>Segurança</mark>** apenas algumas colunas de uma tabela, limitando o acesso às colunas sensíveis. As views podem fornecer uma camada de abstração, escondendo a complexidade e a **<mark>Abstração</mark>** estrutura subjacente do banco de dados. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>59</mark>** 



|**Reutilização de Consultas**|Uma view pode ser usada por várias consultas, o<br>que promove a reutilização de código SQL.|
|---|---|
|**Manutenção e Gestão**|Atualizar a view atualiza automaticamente os<br>resultados das consultas que a utilizam,<br>facilitando a manutenção.|



<mark>Aqui está um exemplo básico da sintaxe de como criar uma view em SQL:</mark> 



<!-- Start of picture text -->
</> Código na área<br><!-- End of picture text -->

CREATE VIEW view_nome AS SELECT coluna1, coluna2 FROM tabela WHERE condição; 

<mark>E um exemplo de como utilizá-la:</mark> 



<!-- Start of picture text -->
</> Código na área<br>SELECT * FROM view_nome;<br><!-- End of picture text -->

Uma view é atualizada dinamicamente quando os dados subjacentes nas tabelas das quais ela depende são alterados. Ou seja, a view sempre apresenta dados atualizados com base na consulta definida quando a view foi criada. No entanto, a própria definição da view não armazena dados fisicamente, ela simplesmente referencia os dados das tabelas subjacentes. 

Aqui estão alguns pontos importantes sobre a atualização das views: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>60</mark>** 



##### <mark>Atualização das views</mark> 

|**Técnicas**|**Características**|
|---|---|
|**Dados em Tempo Real**|Sempre que uma consulta é feita a uma view, os<br>dados apresentados refletem o estado atual das<br>tabelas subjacentes. Portanto, qualquer alteração<br>nas tabelas (inserção, atualização ou exclusão de<br>dados) será automaticamente refletida na view.|
|**Views Materializadas**|Ao contrário das views regulares, uma view<br>materializada armazena fisicamente os dados.<br>Nesse caso, os dados não são automaticamente<br>atualizados. Você precisa atualizar manualmente<br>a view materializada usando comandos<br>específicos, como**REFRESH MATERIALIZED VIEW**<br>no PostgreSQL. Views materializadas são usadas<br>principalmente para melhorar o desempenho em<br>consultas complexas e frequentes, mas com o<br>custo de necessitar de atualizações manuais para<br>refletir os dados mais recentes.|
|**Desempenho**|Como as views são recalculadas sempre que são<br>consultadas, podem ter impacto no desempenho<br>se a consulta subjacente for complexa ou se as<br>tabelas envolvidas forem grandes.|
|**Atualização de Views**|Se a definição de uma view precisar ser alterada<br>(por exemplo, para adicionar ou remover colunas,<br>ou alterar a lógica da consulta), é necessário<br>descartar a view antiga e criar uma nova. Isso é<br>feito usando os comandos**DROP VIEW**e**CREATE**<br>**VIEW**.|



Aqui está um exemplo de como uma view reflete as alterações nas tabelas subjacentes: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>61</mark>** 



#### **<mark></> Código na área</mark>** 

-- Criação de uma tabela de exemplo CREATE TABLE funcionarios ( id INT PRIMARY KEY, nome VARCHAR(100), salario DECIMAL(10, 2) ); -- Inserção de dados na tabela INSERT INTO funcionarios (id, nome, salario) VALUES (1, 'Alice', 5000); INSERT INTO funcionarios (id, nome, salario) VALUES (2, 'Bob', 4500); -- Criação de uma view baseada na tabela de funcionários CREATE VIEW view_funcionarios AS SELECT nome, salario FROM funcionarios; -- Consulta à view SELECT * FROM view_funcionarios; 

<mark>Agora, vamos analisar o termo em destaque:</mark> 

**Se você executar a consulta SELECT * FROM view_funcionarios; após a inserção de novos dados ou atualização de dados na tabela funcionários, a view refletirá essas mudanças instantaneamente.** 

<mark>Existem alguns pontos adicionais sobre views que podem ser interessantes e úteis:</mark> 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>62</mark>** 



<mark>Views de Somente Leitura vs. Atualizáveis</mark> 

|**Técnicas**|**Características**|
|---|---|
|**Somente Leitura**|Por padrão, muitas views são apenas para leitura,<br>o que significa que você não pode inserir,<br>atualizar ou deletar dados diretamente através da<br>view.|
|**Atualizáveis**|Algumas views podem ser atualizáveis,<br>permitindo que você insira, atualize ou delete<br>dados diretamente através da view. No entanto,<br>isso depende de várias condições, como a<br>simplicidade da view e as capacidades do sistema<br>de gerenciamento de banco de dados (SGBD).|
|**Indexação e Desempenho**|As views regulares não podem ter índices<br>diretamente porque não armazenam dados<br>fisicamente. No entanto, algumas SGBDs<br>permitem a criação de índices em views<br>materializadas, melhorando significativamente o<br>desempenho de consultas.|
|**Segurança e Controle de Acesso**<br>**Encapsulamento de Lógica**<br>**de Negócios**|Views podem ser usadas para implementar<br>controle de acesso a dados sensíveis. Por<br>exemplo, você pode criar uma view que exclua<br>informações sensíveis e conceder acesso a essa<br>view a certos usuários, enquanto restringe o<br>acesso à tabela subjacente.<br>Views podem encapsular lógica de negócios<br>complexa, tornando as consultas mais simples e<br>consistentes. Isso é útil em ambientes onde a<br>lógica de negócios é frequentemente reutilizada.|
|**Compatibilidade entre SGBDs**|A implementação e as funcionalidades das views<br>podem variar entre diferentes sistemas de<br>gerenciamento de banco de dados (como MySQL,<br>PostgreSQL, SQL Server, Oracle etc.). É<br>importante consultar a documentação específica<br>do SGBD que você está utilizando.|



**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>63</mark>** 



**<mark>Uso de Funções e Agregações</mark>** 

As views podem incluir funções e agregações, permitindo criar resumos e relatórios de dados. Por exemplo, você pode criar uma view que mostre a soma de vendas por mês. 

**<mark>Views Aninhadas</mark>** 

Você pode criar views baseadas em outras views, permitindo um nível adicional de abstração. Isso pode ser útil para modularizar consultas complexas. 

**<mark>Dependências</mark>** 

Ao criar ou modificar tabelas e views, é importante estar ciente das dependências. Alterar uma tabela pode afetar as views que dependem dela. Ferramentas de gerenciamento de banco de dados geralmente oferecem maneiras de visualizar essas dependências. 

# **<mark>9. NoSQL</mark>** 

NoSQL refere-se a um conjunto de sistemas de gerenciamento de banco de dados que são diferentes dos bancos de dados relacionais tradicionais (SQL). Eles são projetados para lidar com grandes volumes de dados, alta velocidade de leitura e escrita e estruturas de dados flexíveis. Aqui estão alguns tipos de bancos de dados NoSQL: 

## **<mark>01</mark> Document Stores** 

Armazenam dados como documentos JSON, BSON ou XML. Exemplo: MongoDB. 

## **<mark>02</mark> Key-Value Stores** 

Armazenam dados como pares chave-valor. Exemplo: Redis, DynamoDB. 

## **<mark>03</mark> Column-Family Stores** 

Armazenam dados em colunas e são eficientes para consultas de agregação. Exemplo: Apache Cassandra. 

## **<mark>04</mark> Graph Databases** 

Armazenam dados em grafos, permitindo modelar relações complexas entre dados. Exemplo: Neo4j. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>64</mark>** 



Os bancos de dados NoSQL são conhecidos por sua capacidade de escalar horizontalmente, o que significa que você pode adicionar mais servidores para lidar com o aumento da carga, em vez de apenas melhorar o hardware de um único servidor (escalabilidade vertical). 

Cada tipo de banco de dados NoSQL é otimizado para diferentes tipos de carga de trabalho e casos de uso, permitindo que as organizações escolham a melhor solução para suas necessidades específicas. 

## **<mark>Document stores</mark>** 

**Armazenam dados como documentos, geralmente no formato JSON, BSON (uma versão binária do JSON) ou XML. Cada documento pode ter uma estrutura diferente, permitindo flexibilidade na maneira como os dados são armazenados e acessados.** 

Exemplos: 

- **MongoDB** : é um dos bancos de dados NoSQL mais populares, conhecido por sua flexibilidade e facilidade de uso. Ideal para aplicações que requerem consultas complexas e agregações. 

- **CouchDB** : armazena documentos no formato JSON e é conhecido por sua capacidade de replicação e sincronização entre dispositivos. 

Uso Comum: 

- Aplicações web e móveis que precisam de uma estrutura de dados flexível. 

- ● Sistemas de gerenciamento de conteúdo. 

- Catálogos de produtos. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>65</mark>** 



## **<mark>Key-Value stores</mark>** 

Armazenam dados como pares chave-valor. A chave é única e é usada para recuperar o valor correspondente. Muito rápidos e eficientes para leituras e escritas simples. 

###### Exemplos: 

- **Redis** : banco de dados em memória que oferece tempos de resposta muito rápidos, suportando vários tipos de dados como strings, hashes, listas e conjuntos. 

- **Amazon DynamoDB** : serviço gerenciado da AWS que oferece alta disponibilidade e escalabilidade automática. 

Uso comum: 

- Sessões de usuários. 

- Cache de dados. 

- Armazenamento de preferências e configurações de aplicativos. 

## **<mark>Column-Family stores</mark>** 

Armazenam dados em colunas em vez de linhas, o que permite que os dados sejam particionados e distribuídos de maneira eficiente. Muito eficazes para consultas de leitura pesadas e agregações em grandes volumes de dados. 

###### Exemplos: 

- **Apache Cassandra** : conhecido por sua escalabilidade e alta disponibilidade, ideal para grandes volumes de dados distribuídos em vários datace ~~nte~~ rs. 

- ● **HBase** : banco de dados distribuído baseado no Google Bigtable, que roda sobre o Hadoop. 

Uso comum: 

- Análise de grandes volumes de dados. 

- Armazenamento de logs. 

- Sistemas de recomendação. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>65</mark>** 



## **<mark>Graph databases</mark>** 

Armazenam dados em forma de grafos, em que os nós representam entidades e as arestas representam as relações entre essas entidades. Excelente para modelar e consultar relações complexas. 

Exemplos: 

- **Neo4j** : um dos bancos de dados de grafos mais populares, conhecido por sua capacidade de realizar consultas complexas e rápidas. 

- **Amazon Neptune** : um serviço gerenciado de banco de dados de grafos da AWS. 

Uso Comum: 

- Redes sociais e recomendações. 

- Gestão de fraudes. 

- Sistemas de gerenciamento de identidade e acesso. 

Agora vamos conhecer um pouco mais sobre MongoDB, aprendendo alguns dos seus principais comandos. 

## **<mark>CRUD (Create, Read, Update, Delete)</mark>** 

Comandos CRUD (Create, Read, Update, Delete) são fundamentais para operar em qualquer banco de dados, incluindo MongoDB. Aqui está um resumo dos comandos CRUD em MongoDB: 

**Create (Criar)** 

Para inserir documentos em uma coleção, você pode usar o comando **insertOne** ou **insertMany** . 

- insertOne 

Exemplo: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>66</mark>** 



#### **<mark></> Código na área</mark>** 

<mark>db.collection.insertOne({ "nome": "João", "idade": 30, "status": "A" })</mark> 

Isso insere um único documento na coleção. 

- insertMany 

Exemplo: 



<!-- Start of picture text -->
</> Código na área<br>db.collection.insertMany([<br>  { "nome": "Maria", "idade": 25, "status": "B" },<br>  { "nome": "Pedro", "idade": 20, "status": "A" }<br>])<br><!-- End of picture text -->

Isso insere múltiplos documentos na coleção. 

###### **Read (Ler)** 

- Para ler ou consultar documentos de uma coleção, você pode usar o comando **find** . ● find 

Exemplo: 



<!-- Start of picture text -->
</> Código na área<br>db.collection.find({ "nome": "João" })<br><!-- End of picture text -->

Isso retorna todos os documentos em que o campo nome é igual a "João". 

- findOne 

Exemplo: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>67</mark>** 



**<mark></> Código na área</mark>** 

<mark>db.collection.findOne({ "nome": "João" })</mark> 

Isso retorna um único documento em que o campo nome é igual a "João". 

Você também pode projetar campos específicos para retornar: 

###### **Operadores de Comparação** 

- $eq: Igual a 

- $ne: Diferente de 

- $gt: Maior que 

- $gte: Maior ou igual a 

- $lt: Menor que 

- $lte: Menor ou igual a 

###### Exemplo: 

**<mark></> Código na área</mark>** 

<mark>db.collection.find({ "idade": { "$gt": 18 } })</mark> 

Isso retorna todos os documentos em que o campo **idade** é maior que 18. 

###### **Operadores Lógicos** 

- $and: E 

- $or: Ou 

- $not: Não 

- $nor: Nem 

Exemplo: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>68</mark>** 



#### **<mark></> Código na área</mark>** 

db.collection.find({ "$or": [ { "idade": { "$lt": 18 } }, { "idade": { "$gt": 60 } } ] }) 

Isso retorna todos os documentos em que o campo idade é menor que 18 ou maior que 60. 

###### **Update (Atualizar)** 

Para atualizar documentos em uma coleção, você pode usar updateOne, updateMany ou replaceOne. 

###### **updateOne** 

###### Exemplo: 

**<mark></> Código na área</mark>** db.collection.updateOne( { "nome": "João" }, { "$set": { "idade": 31 } } ) 

Isso atualiza o campo idade para 31 no documento em que o campo nome é "João". 

- **updateMany** 

Exemplo: 

**<mark></> Código na área</mark>** db.collection.updateMany( { "status": "B" }, { "$set": { "status": "C" } } ) 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>69</mark>** 



Isso atualiza o campo status para "C" em todos os documentos em que o campo status é "B". 

- **replaceOne** 

Exemplo: 



<!-- Start of picture text -->
</> Código na área<br>db.collection.updateMany(<br>  { "status": "B" },<br>  { "$set": { "status": "C" } }<br>)<br><!-- End of picture text -->

Isso substitui completamente o documento em que o campo nome é "João" com o novo documento fornecido. 

###### **Delete (Deletar)** 

Para deletar documentos de uma coleção, você pode usar deleteOne ou deleteMany. 

- **deleteOne** 

Exemplo: 

**<mark></> Código na área</mark>** <mark>db.collection.deleteOne({ "nome": "João" })</mark> 

Isso deleta um único documento em que o campo nome é "João". 

- **deleteMany** 

Exemplo: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>70</mark>** 



#### **<mark></> Código na área</mark>** 

<mark>db.collection.deleteMany({ "status": "A" })</mark> 

Isso deleta todos os documentos em que o campo status é "A". Esses comandos CRUD são essenciais para a maioria das operações de banco de dados e permitem que você gerencie e manipule seus dados de maneira eficiente em MongoDB. 

## **Comandos de agregações em MongoDB** 

A agregação em MongoDB é usada para processar dados e retornar resultados computados. A framework de agregação usa um pipeline de dados que passa documentos por meio de várias etapas de processamento. 

**● $match** 

Filtra os documentos para passá-los para a próxima etapa do pipeline. 

Exemplo: 

**<mark></> Código na área</mark>** db.collection.aggregate([ { "$match": { "status": "A" } }]) 

Isso retorna todos os documentos em que o campo status é igual a "A". 

- **$group** 

Agrupa documentos por um campo específico e pode ser usado para calcular valores agregados. 

Exemplo: 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>71</mark>** 



**<mark></> Código na área</mark>** db.collection.aggregate([ { "$group": { "_id": "$status", "total": { "$sum": 1 } } } ]) 

Isso agrupa documentos pelo campo status e conta o número total de documentos em cada grupo. 

**● $project** 

Modifica a estrutura dos documentos de saída, incluindo ou excluindo campos. 

Exemplo: 

**<mark></> Código na área</mark>** db.collection.aggregate([ { "$project": { "nome": 1, "idade": 1, "_id": 0 } } ]) 

Isso retorna documentos com apenas os campos nome e idade, excluindo o campo _id. 

**● $sort** 

Ordena os documentos. 

Exemplo: 

**<mark></> Código na área</mark>** db.collection.aggregate([ { "$sort": { "idade": -1 } } ]) 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>72</mark>** 



Isso ordena os documentos pelo campo idade em ordem decrescente. 

- **$limit e $skip** 

Limitam o número de documentos retornados e pulam um número especificado de documentos, respectivamente. 

###### Exemplo: 



<!-- Start of picture text -->
</> Código na área<br>db.collection.aggregate([<br>  { "$sort": { "idade": -1 } },<br>  { "$limit": 5 }<br>])<br><!-- End of picture text -->

Isso retorna os cinco documentos mais velhos. Agora veja um exemplo de pipeline completo, combinando várias etapas: 

###### Exemplo: 



<!-- Start of picture text -->
</> Código na área<br>db.collection.aggregate([<br>  { "$match": { "status": "A" } },<br>  { "$group": { "_id": "$categoria", "total": { "$sum": "$quantidade" } }<br>},<br>  { "$sort": { "total": -1 } },<br>  { "$limit": 3 }<br>])<br><!-- End of picture text -->

Isso filtra os documentos com status igual a "A", agrupa-os pela categoria, soma a quantidade em cada grupo, ordena os grupos por total em ordem decrescente e limita a saída aos três principais grupos. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>73</mark>** 



No site a seguir, você encontrará guias sobre instalação e configuração, operações básicas de manipulação de dados (CRUD), modelagem eficiente de dados, consultas e agregações, além de informações sobre segurança, administração, replicação e sharding. O manual também oferece uma referência da API, tutoriais práticos e exemplos de código que ajudam a aplicar os conceitos em projetos reais. Com atualizações contínuas e recursos multimídia, como vídeos e fóruns de suporte, o site é um excelente recurso para aprofundar seus conhecimentos e desenvolver aplicações robustas utilizando o MongoDB. 



<!-- Start of picture text -->
Para saber mais sobre MongoDB, clique no botão a<br>seguir.<br>Acesse<br><!-- End of picture text -->

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>74</mark>** 



# **<mark>Finalizando</mark>** 

Chegamos ao final da disciplina Banco de Dados II. Aqui você teve a chance de mergulhar em temas essenciais para quem quer dominar o gerenciamento de dados. Ao longo do curso, passamos por assuntos como implementação de relacionamentos, garantindo que as tabelas conversem entre si, e mecanismos de integridade relacional, que mantém tudo organizado e seguro. Também vimos as formas normais, que ajudam a evitar bagunça nos dados, além de conceitos mais teóricos, como álgebra relacional e SQL Join, que facilitam consultas eficientes. Falamos também sobre visões, que permitem criar filtros personalizados, e demos uma espiada no mundo do NoSQL, para lidar com grandes volumes de dados. 

Tudo isso é crucial para você, que está se preparando para ser um Técnico em Informática para Internet, porque dominar esses conceitos vai te ajudar a criar soluções ágeis e bem estruturadas. Ao terminar esta disciplina, você está pronto para aplicar tudo isso na prática, seja em projetos de desenvolvimento web ou em sistemas que precisam de um gerenciamento de dados forte e eficiente. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>75</mark>** 



# **<mark>Referências</mark>** 

ALVES, W. P. **Banco de dados** . São Paulo: Saraiva, 2014. Disponível em: <u>https://app.minhabiblioteca.com.br/#/books/9788536518961/. Acesso em: 14 jun. 2023.</u> 

ALVES, W. P. **Projetos de sistemas web conceitos, estruturas, criação de banco de dados e ferramentas de desenvolvimento** . São Paulo: Saraiva, 2015. Disponível em: <u>https://app.minhabiblioteca.com.br/#/books/9788536532462/. Acesso em: 14 jun. 2023.</u> 

HEUSER, C. A. **Projeto de banco de dados** : UFRGS. Porto Alegre: Grupo A, 2011. v. 4. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9788577804528/.</mark></u> Acesso em: 14 jun. 2023. 

PICHETTI, R. F.; VIDA, E. S.; CORTES, V. S. M. P. **Banco de dados** . Porto Alegre: Grupo A, 2021. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9786556900186/.</mark></u> Acesso em: 14 jun. 2023. 

SILBERSCHATZ, A. **Sistema de banco de dados** . São Paulo: Grupo GEN, 2020. Disponível em: <u><mark>https://app.minhabiblioteca.com.br/#/books/9788595157552/.</mark></u> Acesso em: 14 jun. 2023. 

**<mark>BANCO DE DADOS II -</mark>** <mark>Curso Técnico em Informática para Internet</mark> 

**<mark>76</mark>** 





