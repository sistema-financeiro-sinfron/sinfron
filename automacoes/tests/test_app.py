from fastapi.testclient import TestClient

from sinfron_automacoes.app import app


def test_as_automacoes_estao_no_ar():
    resposta = TestClient(app).get("/saude")

    assert resposta.status_code == 200
    assert resposta.json() == {"status": "UP"}
