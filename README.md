# Zelo
Zelo é um app que te ajuda a manter conta da manutenção de bens em geral. Você podera informar uma data ou unidade em que a manutenção deverá ser feita e o app informará o status de cada tarefa.

# Compilando Zelo
1. Crie um banco de dados **PostgreSQL** chamado **zelo**
2. Vá em [persistence.xml](src/main/resources/META-INF/persistence.xml) e modifique as propriedades para ser usuário e senha:
```
	<property name="jakarta.persistence.jdbc.user" value="postgres"/>	
	<property name="jakarta.persistence.jdbc.password" value="123456"/>
```

3. O código pode ser executado do vscode, apenas executando o arquivo Main.java após configuração

---
## Padrões implementados

|Padrão|Categoria|Problema resolvido|Classes|
|:---:|:---:|:---:|:---:|
|Builder|Criação|Criação de de classe tarefa, que possui muitos atributos|Tarefa.Builder|
|Strategy|Comportamental|Regra de vencimento diferente por tempo, por unidade ou por ambos| VencimentoPorTempo, VencimentoPorUnidade, VencimentoPorUnidadeETempo, VencimentoStrategy|
|Facade|Estrutural|Abstrair várias opeções das classes do banco de dados|BemFacade, PrestadorFacade, TarefaFacade, Facade|

---
## Árvore de classes
```
.
├── java
│   └── com
│       └── gabriel_vf
│           ├── Context.java
│           ├── DatabaseConnection.java
│           ├── Exceptions
│           │   ├── AtributoFaltandoException.java
│           │   └── TarefaInvalidaException.java
│           ├── Facade
│           │   ├── BemFacade.java
│           │   ├── Facade.java
│           │   ├── PrestadorFacade.java
│           │   └── TarefaFacade.java
│           ├── Main.java
│           ├── Models
│           │   ├── Bem.java
│           │   ├── Prestador.java
│           │   ├── StatusVencimento.java
│           │   └── Tarefa.java
│           └── Strategy
│               ├── VencimentoPorTempo.java
│               ├── VencimentoPorUnidadeETempo.java
│               ├── VencimentoPorUnidade.java
│               └── VencimentoStrategy.java
└── resources
    └── META-INF
        └── persistence.xml

```