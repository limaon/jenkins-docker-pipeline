# Terceira Atividade Prática — Usando Containers com Integração Contínua (2026-2)

## Condições de conclusão

|                     |                                           |
| ------------------- | ----------------------------------------- |
| **Tema**            | Jenkins com Docker!                       |
| **Objetivo**        | Usar o Jenkins com Docker em um pipeline! |
| **Data de entrega** | Até o dia **07/12/2026**                  |

---

## O que fazer

Adaptar o Jenkins para realizar o **build** dos fontes em um container Docker e a **execução de testes** em outro container.

## Diretivas a serem executadas

1. Configurar uma máquina local com o Jenkins e integrá-lo com um projeto pessoal no GitHub.
2. Criar um fonte em Java (ou qualquer linguagem da preferência do aluno) com 2 métodos simples (por exemplo, conversão de temperatura de Fahrenheit (F) para Celsius (C) e outro de F para C).
3. Criar (no mínimo) 2 casos de teste para o método implementado.
4. Configurar o Jenkins com o projeto no GitHub e realizar os cenários abaixo.

> [!IMPORTANT]
> Tanto o build quanto os testes devem ser feitos em **containers Docker isolados** — um container para build e outro para teste. Isto é, **cada etapa do pipeline deve ser isolada da outra!**

### Cenários

- 🎥 **Cenário 1 — Tudo certo!**
  Executar o job manualmente: o build é feito com sucesso e o teste (o conjunto de casos de teste) também é executado com sucesso.

- 🎥 **Cenário 2 — Deu ruim!**
  Executar o job manualmente: o build falha durante o processo de compilação dos fontes!

---

## O que entregar

1. **Uma apresentação no Google Slides** descrevendo o processo de adaptação da estratégia anterior para a estratégia utilizando os containers — mostrar os arquivos de configuração do **Docker Compose** para cada etapa do pipeline e como eles foram integrados no Jenkins.
2. **Um vídeo da execução do pipeline** — dos containers subindo e realizando suas funções em cada etapa.

---

## Observações

- Não haverá limite máximo de slides.
- Imaginem que vocês estão montando um curso/apresentação para alguém da nossa área (amigos de trabalho ou chefe) — isso pode até ser utilizado como algo para o portfólio de vocês!
- Sejam objetivos, mas não omitam passos importantes do processo — o objetivo é mostrar para alguém que já conhece o Jenkins como fazer a integração da ferramenta Jenkins, usando seus pipelines, com o Docker.
- Para os vídeos, usem uma ferramenta de captura de tela (recomendo usar o [OBS](https://obsproject.com/)), coloquem no Google Drive/canal do YouTube e coloquem os links dos vídeos na apresentação.
- Essa atividade pode ser feita **INDIVIDUALMENTE** ou em **DUPLAS** — no caso de duplas, somente um membro da equipe deve submeter o trabalho (mas no título do trabalho devem aparecer **todos os membros da equipe**)!
