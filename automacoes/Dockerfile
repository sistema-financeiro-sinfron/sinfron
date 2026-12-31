# O uv instala exatamente as versões do uv.lock.
FROM python:3.14-slim AS montagem
COPY --from=ghcr.io/astral-sh/uv:0.14.0 /uv /bin/
ENV UV_PYTHON_DOWNLOADS=never
WORKDIR /app
COPY pyproject.toml uv.lock ./
RUN uv sync --locked --no-dev --no-build --no-cache

FROM python:3.14-slim
WORKDIR /app
RUN useradd --system sinfron
COPY --from=montagem /app/.venv .venv
COPY sinfron_automacoes sinfron_automacoes
ENV PATH="/app/.venv/bin:$PATH"
USER sinfron
EXPOSE 8000
CMD ["uvicorn", "sinfron_automacoes.app:app", "--host", "0.0.0.0", "--port", "8000"]
