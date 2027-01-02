<p align="center">
  <img src="https://raw.githubusercontent.com/sistema-financeiro-sinfron/.github/main/marca/logo-azul.svg" width="100%" alt="Logo do Sinfron" />
</p>

<h3 align="center">Sistema financeiro para uma pessoa ou para o casal.</h3>

<p align="center">
  <a href="https://sistema-financeiro-sinfron.github.io/archify/">Arquitetura</a>
</p>

## Como rodar

Você só precisa do [Docker Desktop](https://www.docker.com/products/docker-desktop/).

```bash
cp .env.example .env
docker compose up --build
```

A primeira vez demora mais, porque baixa tudo. Depois, abra:

| Endereço | O que é |
| --- | --- |
| http://localhost:4200 | Aplicativo |
| http://localhost:8080/api/swagger-ui.html | Swagger, a documentação da API |
| http://localhost:8080/api/actuator/health | Saúde do servidor e do banco |
| `localhost:3306` | MySQL, para abrir no DataGrip com o usuário e a senha do `.env` |

Para desligar, use `docker compose down`. Os dados continuam guardados.
Para apagar também os dados, use `docker compose down -v`.

### Rodar a versão da esteira

Cada mudança aprovada na `develop` vira uma imagem Docker pronta. Para rodar essa versão sem
construir nada, troque para `SINFRON_VERSAO=develop` no `.env` e use:

```bash
docker compose pull
docker compose up --no-build
```

Para voltar ao código do seu computador, troque de novo para `local`.

## Homologação e produção

A esteira leva cada versão aprovada para dois ambientes, que rodam no seu computador:

| Ambiente | Endereço | Quando recebe uma versão |
| --- | --- | --- |
| Homologação | http://localhost:4300 | Depois de cada merge na `develop`, sozinha |
| Produção | http://localhost:4400 | Depois de um merge na `main` e da sua aprovação |

Para ligar, faça isto uma vez em cada computador:

```bash
cd ambientes
cp homologacao.env.example homologacao.env
cp producao.env.example producao.env
```

Troque a `BANCO_SENHA` nos dois arquivos novos, antes de ligar pela primeira vez. Depois:

```bash
docker compose --env-file homologacao.env up -d
docker compose --env-file producao.env up -d
```

Eles voltam sozinhos quando o Docker abre e conferem a cada minuto se há versão nova.
Cada ambiente de cada computador tem o próprio banco de dados, e eles não se misturam.

Para desligar, use `docker compose --env-file producao.env down`. Os dados continuam guardados.
Para voltar à versão anterior, abra a execução dela em **Actions**, clique em **Re-run jobs** no
passo **Produção** e aprove de novo.

## As pastas

```
sinfron/
  api-sinfron/        Back-end: Java 25, Spring Boot 4.2 e Maven
  web/                Front-end: Angular 22 e Tailwind
  automacoes/         Python: extratos e cópia de segurança
  ambientes/          Configuração da homologação e da produção
  docker-compose.yml  Liga todas as partes, para programar
```

No back-end, cada módulo é uma pasta em `br.com.sinfron`:

| Tipo | Módulos | Por dentro |
| --- | --- | --- |
| Regra de dinheiro | `lancamentos` `contas` `cartoes` `emprestimos` `reservas` `acertos` `previsao` | `dominio`, `aplicacao`, `adaptadores/web`, `adaptadores/banco` |
| Camadas simples | `planejamento` `painel` `categorias` `acesso` `importacao` `sincronizacao` | Arquivos juntos, sem subpastas |

As tabelas são criadas pelo Flyway, em `api-sinfron/src/main/resources/db/migration`.
O primeiro arquivo se chama `V1__cria_tabelas_de_acesso.sql`, por exemplo.

## Como programar

Ligue só o que você não está mexendo e rode o resto na IDE.

**Back-end**, com Java 25:

```bash
docker compose up -d banco
cd api-sinfron
./mvnw spring-boot:run
```

No IntelliJ, rode `SinfronApplication` com `local` em **Active profiles**.

**Front-end**, com Node 24:

```bash
docker compose up -d banco api
cd web
npm ci --ignore-scripts
npm start
```

**Automações**, com o [uv](https://docs.astral.sh/uv/getting-started/installation/), que instala o Python 3.14 e as bibliotecas:

```bash
cd automacoes
uv sync
uv run uvicorn sinfron_automacoes.app:app --reload
```

Para acrescentar uma biblioteca, use `uv add nome`. O `uv.lock` guarda a versão exata de cada uma.

## Como testar

| Parte | Comando |
| --- | --- |
| Back-end (com o Docker ligado) | `./mvnw verify` |
| Front-end | `npm test` e `npm run lint` |
| Automações | `uv run pytest` e `uv run ruff check .` |

O GitHub Actions roda tudo isso em cada pull request, pelo arquivo
[`esteira.yml`](.github/workflows/esteira.yml), e ainda liga o sistema completo no Docker.
Depois do merge, ele publica as imagens na página
[Packages](https://github.com/orgs/sistema-financeiro-sinfron/packages).
