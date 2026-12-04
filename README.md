## Windows

```
javac --release 17 -encoding UTF-8 -d out src/br/com/controleacesso/*.java src/br/com/controleacesso/modelo/*.java src/br/com/controleacesso/contrato/*.java src/br/com/controleacesso/excecao/*.java src/br/com/controleacesso/servico/*.java
java -cp out br.com.controleacesso.Main
```

## Linux

```
javac --release 17 -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out br.com.controleacesso.Main
```
