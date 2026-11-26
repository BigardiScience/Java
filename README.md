# Java

Estudos de Programação Orientada a Objetos (POO) em Java.

## 💼 Folha de pagamento

Um sistema simples que soma o salário de funcionários de tipos diferentes numa folha mensal.

| Classe | Papel |
|---|---|
| [funcionario](./funcionario.java) | Classe base: código, nome e salário |
| [operador](./operador.java) | Herda de `funcionario` e soma o salário-família |
| [gerente](./gerente.java) | Herda de `funcionario` e soma um bônus ao salário |
| [folhaPagto](./folhaPagto.java) | Recebe funcionários e calcula o total da folha do período |
| [Main](./Main.java) | Cria os funcionários e imprime a folha |

**Conceitos praticados:** classes e objetos, encapsulamento (`private` + getters), herança (`extends`) e `super()`.

## ▶️ Como rodar

```bash
javac *.java
java Main
```
