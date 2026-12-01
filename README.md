# Padrão Memento: responsável: Cauã Bezerra Gomes
# grupo : solo. Falei com o senhor

## Como executar o projeto

Abra o terminal na pasta do projeto e execute:

```powershell
javac -d out -encoding UTF-8 (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName })
java -cp out br.edu.clinica.main.ClinicaMain
```

A demonstração do Memento aparece na seção:

```text
Memento — Histórico / Desfazer
```

## Como executar o teste do Memento

Na pasta do projeto, execute:

```powershell
javac -d out -encoding UTF-8 (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName })
java -cp out br.edu.clinica.main.MementoTest
```

O teste passou quando aparecer:

```text
Teste do Memento concluído com sucesso!
```

Também é possível executar `ClinicaMain.java` ou `MementoTest.java` no VS Code clicando no botão **Run** acima do método `main`.
