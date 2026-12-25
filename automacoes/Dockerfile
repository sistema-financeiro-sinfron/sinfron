FROM python:3.14-slim
WORKDIR /app
COPY pyproject.toml ./
COPY sinfron_automacoes sinfron_automacoes
RUN pip install --no-cache-dir .
RUN useradd --system sinfron
USER sinfron
EXPOSE 8000
CMD ["uvicorn", "sinfron_automacoes.app:app", "--host", "0.0.0.0", "--port", "8000"]
