.DEFAULT_GOAL := help

.PHONY: help \
        db-up db-down db-reset db-logs db-psql db-status \
        migrate migrate-info migrate-clean \
        build run test clean

help: ## Show this help
	@awk 'BEGIN {FS = ":.*##"; printf "\nUsage:\n  make \033[36m<target>\033[0m\n\nTargets:\n"} /^[a-zA-Z_-]+:.*?##/ { printf "  \033[36m%-18s\033[0m %s\n", $$1, $$2 }' $(MAKEFILE_LIST)

# ---- Database (docker compose) ----

db-up: ## Start PostgreSQL in the background
	docker compose up -d

db-down: ## Stop PostgreSQL (keep data)
	docker compose down

db-reset: ## Stop PostgreSQL and wipe the volume (destructive)
	docker compose down -v
	docker compose up -d

db-logs: ## Follow PostgreSQL logs
	docker compose logs -f postgres

db-psql: ## Open a psql shell inside the container
	docker compose exec postgres psql -U users -d users

db-status: ## Show container status
	docker compose ps

# ---- Flyway migrations ----

migrate: ## Apply pending migrations
	mvn flyway:migrate

migrate-info: ## Show migration status
	mvn flyway:info

migrate-clean: ## Drop all schema objects (dev only, destructive)
	mvn flyway:clean -Dflyway.cleanDisabled=false

# ---- Maven / app ----

build: ## Compile the project
	mvn compile

run: ## Run the main class (set MAIN_CLASS=org.example.Main)
	mvn exec:java -Dexec.mainClass=$(or $(MAIN_CLASS),org.example.Main)

test: ## Run tests
	mvn test

clean: ## Clean Maven build artifacts
	mvn clean
