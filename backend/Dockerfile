# ── Stage 1: build ──────────────────────────────────────────────────────────
FROM golang:1.22-alpine AS builder

WORKDIR /app

# Instala dependências de build
RUN apk --no-cache add ca-certificates

COPY go.mod go.sum ./
RUN go mod download

# Compila o binário do migrate CLI (mesma versão do go.mod)
RUN go install -tags 'postgres' github.com/golang-migrate/migrate/v4/cmd/migrate@v4.19.1

COPY . .

RUN CGO_ENABLED=0 GOOS=linux go build -ldflags="-s -w" -o thoth-api ./cmd/api

# ── Stage 2: runtime ─────────────────────────────────────────────────────────
FROM alpine:3.19

RUN apk --no-cache add ca-certificates tzdata postgresql-client

WORKDIR /app

COPY --from=builder /app/thoth-api          ./thoth-api
COPY --from=builder /go/bin/migrate         /usr/local/bin/migrate
COPY --from=builder /app/migrations         ./migrations
COPY --from=builder /app/scripts/entrypoint.sh ./entrypoint.sh

RUN chmod +x ./entrypoint.sh

EXPOSE 8080

ENTRYPOINT ["./entrypoint.sh"]
