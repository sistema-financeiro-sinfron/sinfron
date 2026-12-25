"""A API que o servidor em Java chama. Não fica aberta para fora."""

from fastapi import FastAPI

app = FastAPI(title="Sinfron Automações", docs_url=None, redoc_url=None, openapi_url=None)


@app.get("/saude")
def saude() -> dict[str, str]:
    return {"status": "UP"}
