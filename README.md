# Programação Orientada a Objetos

[![Licença](https://img.shields.io/github/license/pedroiff0/programacao-orientada-a-objetos)](LICENSE)
[![Estrelas](https://img.shields.io/github/stars/pedroiff0/programacao-orientada-a-objetos?style=flat&logo=github)](https://github.com/pedroiff0/programacao-orientada-a-objetos/stargazers)
[![Status](https://img.shields.io/badge/status-em_andamento-informational)](#status)

Códigos em Java das aulas e atividades de POO, com um guia para iniciantes na wiki.

[Resumo](#resumo) · [Começando](#começando) · [Reprodução](#reprodução-dos-resultados) · [Como usar](#como-usar) · [Como citar](#como-citar) · [Trabalhando no projeto](#trabalhando-no-projeto)

## Sumário

- [Resumo](#resumo)
- [Contexto](#contexto)
- [Tecnologias](#tecnologias)
- [Começando](#começando)
- [Como usar](#como-usar)
- [Reprodução dos resultados](#reprodução-dos-resultados)
- [Metodologia](#metodologia)
- [Dados](#dados)
- [Estrutura do repositório](#estrutura-do-repositório)
- [Trabalhando no projeto](#trabalhando-no-projeto)
- [Status](#status)
- [Como citar](#como-citar)
- [Como contribuir](#como-contribuir)
- [Código de conduta](#código-de-conduta)
- [Segurança](#segurança)
- [Suporte](#suporte)
- [Estrelas e atividade](#estrelas-e-atividade)
- [Autor](#autor)
- [Contribuidores](#contribuidores)
- [Agradecimentos](#agradecimentos)
- [Referências](#referências)
- [Licença](#licença)

## Resumo

Repositório das disciplinas de Programação Orientada a Objetos I (2026) e II (próximo semestre). Reúne os códigos de aula e as atividades em projetos do Eclipse, e uma [wiki](https://github.com/pedroiff0/programacao-orientada-a-objetos/wiki) que explica os conceitos para quem está começando. O pacote `quiz` ainda é um esboço.

## Contexto

| Campo | Valor |
| :--- | :--- |
| Instituição | Instituto Federal Fluminense, campus Bom Jesus do Itabapoana |
| Curso e disciplina | Engenharia de Computação · Programação Orientada a Objetos I e II |
| Período | 6º período em diante, desde 2026 |
| Professor ou orientador | Professor da disciplina |
| Autor | Pedro Henrique Rocha de Andrade |
| Enunciado ou edital | Atividades práticas propostas em aula |

### Objetivos

1. Guardar e revisar o que foi feito nas aulas e atividades.
2. Ensinar POO de forma didática a quem está começando a programar.

## Tecnologias

![Java_21](https://img.shields.io/badge/Java_21-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Eclipse](https://img.shields.io/badge/Eclipse-2C2255?style=flat&logo=eclipseide&logoColor=white)
![Mermaid](https://img.shields.io/badge/Mermaid-FF3670?style=flat&logo=mermaid&logoColor=white)

## Começando

Tempo estimado: 10 minutos.

### Pré-requisitos

| Item | Versão testada |
| :--- | :--- |
| Sistema operacional | Linux, macOS ou Windows |
| JDK | 21 ou superior |
| Git | 2.40 ou superior |

### Instalação

```bash
git clone https://github.com/pedroiff0/programacao-orientada-a-objetos.git
cd programacao-orientada-a-objetos
# abrir no Eclipse: File > Import > Existing Projects into Workspace
```

### Conferindo que funcionou

```bash
cd AtividadesPOO
javac -d bin $(find src -name "*.java")
java -cp bin excecoes.Principal
```

Saída esperada:

```text
Conta 1 deposita R$ 500,00 -> sucesso
...
Saldo final Conta 1: R$ 1000,00
Saldo final Conta 2: R$ 800,00
```

## Como usar

### Exemplo 1: rodar a lista sequencial genérica

```bash
cd AtividadesPOO
javac -d bin $(find src -name "*.java")
java -cp bin lista.Principal
```

Resultado: as operações da lista e as exceções para índices inválidos. No Eclipse, **Run As > Java Application**.

### Opções principais

| Opção | Padrão | Efeito |
| :--- | :--- | :--- |
| `-cp bin` | `pasta atual` | indica onde estão as classes compiladas |

## Reprodução dos resultados

Cada figura e tabela do relatório pode ser regenerada com um comando. Detalhes de ambiente, sementes e tempo de execução em [guia de reprodutibilidade](https://github.com/pedroiff0/programacao-orientada-a-objetos/wiki).

| Resultado | Comando | Saída | Tempo estimado |
| :--- | :--- | :--- | :--- |
| Exceções bancárias | `java -cp bin excecoes.Principal` | `terminal` | segundos |
| Lista genérica | `java -cp bin lista.Principal` | `terminal` | segundos |

Hardware usado nas medições: não se aplica.

## Metodologia

Os temas seguem a ordem das aulas. A wiki acompanha a mesma trilha.

```mermaid
flowchart LR
    A[Classes e objetos] --> B[Encapsulamento] --> C[Relacionamentos] --> D[Coleções] --> E[Herança] --> F[Interfaces] --> G[Exceções] --> H[Generics]
```

## Dados

| Conjunto | Origem | Licença | Como obter |
| :--- | :--- | :--- | :--- |
| Códigos de aula e atividades | escritos durante a disciplina | MIT | já estão no repositório |

Dados sensíveis ou grandes não ficam no repositório; o comando de obtenção está em [guia de reprodutibilidade](https://github.com/pedroiff0/programacao-orientada-a-objetos/wiki).

## Estrutura do repositório

```text
programacao-orientada-a-objetos/
├── AtividadesPOO/src/   cursos, encurtador, xadrez, lista, excecoes, animais, figura, quiz
├── Aulas/src/           introducao, aula09, heranca, interfaces, excecoes
└── CITATION.cff         metadados de citação
```

## Trabalhando no projeto

### Ambiente de desenvolvimento

```bash
git clone https://github.com/pedroiff0/programacao-orientada-a-objetos.git
```

### Fluxo de trabalho

1. Crie uma branch a partir de `main`: `git checkout -b feat/<assunto-curto>`.
2. Faça commits pequenos no padrão [Conventional Commits](https://www.conventionalcommits.org/pt-br/).
3. Rode `as classes com `main` do pacote alterado` antes de abrir o pull request.
4. Abra o pull request com o modelo do repositório e vincule a issue.

### Convenções

- Um pacote por assunto ou atividade, dentro do projeto Eclipse correspondente.
- Sem dependências externas: só o JDK.
- Todo exemplo da wiki é executado antes de ser publicado.

## Status

POO I em encerramento; POO II continua neste repositório.

- [x] Atividades de POO I: cursos, encurtador, xadrez, lista e exceções
- [ ] Completar o `quiz`
- [ ] Conteúdo de POO II

## Como citar

Se este trabalho ajudou a sua pesquisa, cite-o. O GitHub mostra o botão "Cite this repository" a partir de [CITATION.cff](CITATION.cff).

```bibtex
@software{poo2026,
  author  = {Pedro Henrique Rocha de Andrade},
  title   = {Programação Orientada a Objetos},
  year    = {2026},
  url     = {https://github.com/pedroiff0/programacao-orientada-a-objetos},
  version = {0.1.0}
}
```

## Como contribuir

Contribuições são bem-vindas. Antes de começar, leia o [guia de contribuição](CONTRIBUTING.md).

1. Abra uma issue descrevendo o problema ou a ideia.
2. Crie uma branch a partir de `main`: `git checkout -b feat/<assunto-curto>`.
3. Faça commits no padrão [Conventional Commits](https://www.conventionalcommits.org/pt-br/).
4. Abra o pull request e registre a mudança em [CHANGELOG.md](CHANGELOG.md).

## Código de conduta

Este projeto adota o [Código de Conduta](CODE_OF_CONDUCT.md). Ao participar, você concorda em segui-lo.

## Segurança

Não abra issue pública para vulnerabilidades. Siga o procedimento de [SECURITY.md](SECURITY.md) para reportar de forma confidencial.

## Suporte

Dúvidas e pedidos de ajuda: veja [SUPPORT.md](SUPPORT.md).

## Estrelas e atividade

[![Histórico de estrelas](https://api.star-history.com/svg?repos=pedroiff0/programacao-orientada-a-objetos&type=Date)](https://star-history.com/#pedroiff0/programacao-orientada-a-objetos&Date)

[![Commits por mês](https://img.shields.io/github/commit-activity/m/pedroiff0/programacao-orientada-a-objetos?logo=github)](https://github.com/pedroiff0/programacao-orientada-a-objetos/graphs/commit-activity) [![Último commit](https://img.shields.io/github/last-commit/pedroiff0/programacao-orientada-a-objetos?logo=git&logoColor=white)](https://github.com/pedroiff0/programacao-orientada-a-objetos/commits) [![Issues](https://img.shields.io/github/issues/pedroiff0/programacao-orientada-a-objetos)](https://github.com/pedroiff0/programacao-orientada-a-objetos/issues) [![Pull requests](https://img.shields.io/github/issues-pr/pedroiff0/programacao-orientada-a-objetos)](https://github.com/pedroiff0/programacao-orientada-a-objetos/pulls)

<div align="center">

## Autor

<table>
  <tr>
    <td align="center"><a href="https://github.com/pedroiff0"><img src="https://github.com/pedroiff0.png?size=120" width="96" height="96" alt="Pedro Henrique Rocha de Andrade" /><br /><sub><b>Pedro Henrique Rocha de Andrade</b></sub></a><br />Autor e mantenedor</td>
  </tr>
</table>

## Contribuidores

[![Contribuidores](https://contrib.rocks/image?repo=pedroiff0/programacao-orientada-a-objetos)](https://github.com/pedroiff0/programacao-orientada-a-objetos/graphs/contributors)

## Licença

Código sob MIT (veja [LICENSE](LICENSE)). Texto e figuras sob CC BY 4.0, salvo indicação contrária. Dados de terceiros mantêm a licença de origem listada na seção [Dados](#dados).

## Agradecimentos

Ao professor da disciplina e aos colegas de turma.

## Referências

1. DEITEL, P.; DEITEL, H. Java: como programar.
2. ORACLE. The Java Tutorials. https://docs.oracle.com/javase/tutorial/

</div>

## Licença

Distribuído sob a licença MIT. Texto completo do arquivo [LICENSE](LICENSE):

```txt
MIT License

Copyright (c) 2026 Pedro Henrique Rocha de Andrade

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

<div align="center">

<img src="https://api.iconify.design/mdi/star-shooting.svg?color=%23c678dd" width="20" valign="middle" /> *"Keep looking up."*

<img src="https://raw.githubusercontent.com/pedroiff0/pedroiff0/main/assets/pedroiff0.gif" width="480" alt="pedroiff0" />

<br>

<sub>© 2026 Pedro Rocha — Computer Engineering & Computational Astrophysics · IFF / PIBIC-CNPq, made with <img src="https://api.iconify.design/mdi/coffee-outline.svg?color=%23c678dd" width="22" valign="middle" />, <img src="https://api.iconify.design/mdi/code-tags.svg?color=%23c678dd" width="22" valign="middle" /> and <img src="https://api.iconify.design/mdi/star-four-points-outline.svg?color=%23c678dd" width="22" valign="middle" /> by Pedro Henrique Rocha de Andrade</sub>

</div>
