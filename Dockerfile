# ════════════════════════════════════════════════════
# Dockerfile — Selenium AWS SDET Project
# Base image: Maven + Java 17 (official image)
# ════════════════════════════════════════════════════

FROM maven:3.9.6-eclipse-temurin-17

# ── Metadata ──
LABEL maintainer="SDET Engineer"
LABEL description="Selenium TestNG Framework for AWS CI/CD Demo"

# ── Install system dependencies ──
RUN apt-get update && apt-get install -y \
    wget \
    curl \
    unzip \
    gnupg \
    ca-certificates \
    fonts-liberation \
    libappindicator3-1 \
    libasound2 \
    libatk-bridge2.0-0 \
    libatk1.0-0 \
    libcups2 \
    libdbus-1-3 \
    libgdk-pixbuf2.0-0 \
    libnspr4 \
    libnss3 \
    libx11-xcb1 \
    libxcomposite1 \
    libxdamage1 \
    libxrandr2 \
    xdg-utils \
    --no-install-recommends \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

# ── Install Google Chrome ──
RUN wget -q -O - https://dl.google.com/linux/linux_signing_key.pub | apt-key add - \
    && echo "deb [arch=amd64] http://dl.google.com/linux/chrome/deb/ stable main" \
       > /etc/apt/sources.list.d/google-chrome.list \
    && apt-get update \
    && apt-get install -y google-chrome-stable \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

# ── Verify Chrome is installed ──
RUN google-chrome --version

# ── Set working directory ──
WORKDIR /app

# ── Copy project files ──
COPY pom.xml .
COPY testng.xml .
COPY src ./src

# ── Pre-download Maven dependencies (caches them in image layer) ──
RUN mvn dependency:go-offline -q

# ── Run the tests ──
# headless=true → Chrome runs headless (no display needed in Docker)
CMD ["mvn", "clean", "test", "-Dheadless=true", "-Dsurefire.useFile=false"]
