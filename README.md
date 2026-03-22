# Customized Spring PetClinic

A customized version of the open-source Spring PetClinic application with refreshed UI styling, MySQL support, Docker-based local startup, and GitHub Actions CI/CD for container build and cloud deployment automation.

## Project Overview

This project keeps the original Spring PetClinic domain and Spring Boot architecture, while improving the presentation and deployment story around it.

Main focus areas:

- Spring Boot 4 and Java 17
- Spring MVC, Thymeleaf, and Spring Data JPA
- MySQL-backed runtime support
- Dockerized local development
- GitHub Actions CI/CD for build, test, image publish, and deployment
- Push-to-deploy automation for AWS ECS and Azure Web App after one-time cloud setup

This repository should be presented honestly as a **customized open-source Spring PetClinic application**, not as a from-scratch product.

## What Was Customized

Compared with the original sample project, this version has been adapted with:

- a cleaner landing page and improved visual presentation
- updated navigation and branding polish
- Docker Compose support for running the application and MySQL together
- a multi-stage `Dockerfile` for container builds
- GitHub Actions workflows for Maven verification, Docker image publishing, and cloud deployment
- portfolio-friendly documentation and project cleanup

## Tech Stack

- Java 17
- Spring Boot
- Spring MVC
- Thymeleaf
- Spring Data JPA
- MySQL
- Maven
- Docker
- GitHub Actions
- AWS ECS
- Azure Web App for Containers

## Run Locally

Java 17 or later is required.

Start the app with the default local configuration:

```bash
./mvnw spring-boot:run
```

Then open:

```text
http://localhost:8080/
```

## Run With Docker Compose

Run both MySQL and the Spring PetClinic application together:

```bash
docker compose up -d --build
```

Then open:

```text
http://localhost:8080/
```

Stop everything with:

```bash
docker compose down
```

## Run With MySQL Locally

If you want MySQL in Docker but the app on your machine:

```bash
docker compose up -d mysql
```

Then run the app with the MySQL profile.

PowerShell:

```powershell
$env:SPRING_PROFILES_ACTIVE="mysql"
.\mvnw.cmd spring-boot:run
```

## Docker

This project includes a multi-stage Docker build.

Build the image locally:

```bash
docker build -t spring-petclinic:local .
```

Run the container:

```bash
docker run -p 8080:8080 spring-petclinic:local
```

You can also build an OCI image with Spring Boot:

```bash
./mvnw spring-boot:build-image
```

## GitHub Actions CI/CD

The repository includes these workflows:

- `.github/workflows/docker-publish.yml`
  Runs Maven verification, builds the Docker image, and publishes it to GitHub Container Registry on `main`
- `.github/workflows/deploy-aws-ecs.yml`
  Deploys the latest published image to AWS ECS after the Docker pipeline succeeds, and can also be run manually
- `.github/workflows/deploy-azure-webapp.yml`
  Deploys the latest published image to Azure Web App after the Docker pipeline succeeds, and can also be run manually

Published image pattern:

```text
ghcr.io/<github-owner>/<repository>
```

Published tags include:

- `latest` for the default branch
- branch-based tags when applicable
- commit SHA tags for traceable releases

## Push-To-Deploy Flow

After the one-time cloud setup is completed, deployment works like this:

1. Push code to `main`
2. GitHub Actions runs Maven verification
3. GitHub Actions builds and publishes the Docker image to `ghcr.io`
4. AWS ECS and Azure Web App deployment workflows pick up the image and deploy it

That means the project supports a practical **push-to-deploy flow**, but it still requires one-time cloud provisioning before the first deployment.

## One-Time Setup For AWS ECS

Create and configure these resources before expecting automatic deployment to work:

- an ECS cluster
- an ECS service
- an ECS task execution role
- a MySQL database, typically Amazon RDS for MySQL
- networking and security group rules so the application can reach the database

Add these GitHub repository secrets:

- `AWS_ACCESS_KEY_ID`
- `AWS_SECRET_ACCESS_KEY`
- `AWS_REGION`
- `AWS_ECS_CLUSTER`
- `AWS_ECS_SERVICE`

Update [deploy/aws/task-definition.json](deploy/aws/task-definition.json) with real values for:

- `executionRoleArn`
- `taskRoleArn`
- `awslogs-region`
- log group name if needed

Add real application runtime values in the task definition environment:

- `SPRING_PROFILES_ACTIVE=mysql`
- `MYSQL_URL=jdbc:mysql://<rds-endpoint>:3306/petclinic`
- `MYSQL_USER=<db-user>`
- `MYSQL_PASS=<db-password>`

If your GitHub Container Registry package is private, ECS also needs permission to pull the image.

## One-Time Setup For Azure Web App

Create and configure these resources before expecting automatic deployment to work:

- an Azure Web App for Containers
- an Azure Database for MySQL instance, if you want MySQL in Azure
- firewall and networking rules so the application can reach the database

Add these GitHub repository secrets:

- `AZURE_CREDENTIALS`
- `AZURE_WEBAPP_NAME`

Configure these application settings in Azure Web App:

- `SPRING_PROFILES_ACTIVE=mysql`
- `MYSQL_URL=jdbc:mysql://<azure-mysql-endpoint>:3306/petclinic`
- `MYSQL_USER=<db-user>`
- `MYSQL_PASS=<db-password>`

If your GitHub Container Registry package is private, Azure also needs permission to pull the image.

## Important Deployment Note

This repository is set up for **automated deployment after one-time cloud configuration**.

So the honest project claim is:

- local startup is one command with Docker Compose
- CI/CD is automated with GitHub Actions
- AWS and Azure support push-to-deploy after cloud resources, secrets, and database settings are configured

## Frontend Styling

This project keeps the original PetClinic frontend base and adds custom styling on top of it. If you change the SCSS source files, regenerate the CSS with:

```bash
./mvnw package -P css
```

## Recommended Project Description

If you want to describe this project on GitHub, LinkedIn, or your resume, this wording is safe and accurate:

> Customized the open-source Spring PetClinic application by improving the UI, containerizing the app with Docker, and implementing GitHub Actions CI/CD for image publishing and push-to-deploy workflows on AWS ECS and Azure Web App.

## IDE Setup

Recommended tools:

- IntelliJ IDEA
- VS Code

Open the project using `pom.xml`, import Maven dependencies, and run the main Spring Boot application class or the Maven command shown above.
