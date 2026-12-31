# 🌌 ExoDiscover AI

### AI-Assisted Exoplanet Exploration and TESS Light-Curve Analysis

ExoDiscover AI is an astronomy data-analysis project that explores potential exoplanet transit signals using NASA TESS light-curve observations, Databricks, and Java Spring Boot. It combines scientific data analysis with an interactive 3D space-themed dashboard.

## 🚀 Project Overview

When a planet passes in front of its host star, the star's observed brightness can decrease slightly. ExoDiscover AI analyzes stellar brightness measurements to explore these transit-like signals.

The project uses **Pi Mensae (TIC 261136679)** as its demonstration target and performs a preliminary recovery analysis of the known exoplanet Pi Mensae c.

## ✨ Features

- 🌌 Interactive galaxy-themed welcome page.
- 🪐 3D planetary visualization with rotation and interaction.
- 📊 NASA TESS light-curve visualization.
- 🔍 Advanced light-curve filtering and statistics.
- 📈 Phase-folded light-curve visualization.
- 🔬 Exploratory period-search visualization.
- ☁️ Databricks integration for astronomical data retrieval.
- 📄 PDF research report generation.
- 📥 Filtered CSV data export.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot | REST API development |
| Databricks | Data storage and SQL queries |
| Apache Spark SQL | Astronomical data querying |
| NASA TESS | Source of light-curve observations |
| HTML, CSS, JavaScript | Frontend |
| Three.js | 3D visualization |
| Chart.js | Scientific graphs |
| jsPDF | PDF report generation |
| Maven | Build management |

## 🏗️ System Architecture

```text
NASA TESS Light-Curve Data
           |
           v
       Databricks
    (Delta Table / SQL)
           |
           v
   Java Spring Boot API
           |
           v
    ExoDiscover AI UI
           |
     +-----+------+
     |            |
  3D Explorer   Analysis
     |            |
     +-----+------+
           |
      PDF Report
```

## 🔭 Demonstration Target: Pi Mensae

- **Target star:** Pi Mensae
- **TIC ID:** 261136679
- **Planet:** Pi Mensae c
- **Data source:** NASA TESS
- **Analysis method:** Box Least Squares (BLS)
- **Preliminary measured period:** 6.2672 days
- **Preliminary transit duration:** 0.116 days
- **BLS power:** 6.725058654428011e-06

**Scientific note:** Pi Mensae c is an already-known exoplanet. This project demonstrates a preliminary recovery and validation exercise, not a new planet discovery. The signal requires further scientific validation.

## ⚙️ Setup and Installation

### Requirements

- Java 17
- Maven
- IntelliJ IDEA
- Databricks Free Edition account
- Git

### 1. Clone the repository

```bash
git clone https://github.com/mkale7834-gif/ExoDiscover-AI.git
cd ExoDiscover-AI
```

### 2. Configure Databricks environment variables

Configure these environment variables on your computer:

```text
DATABRICKS_HOST
DATABRICKS_TOKEN
DATABRICKS_WAREHOUSE_ID
```

Use your own Databricks credentials. Never publish access tokens or passwords in GitHub.

### 3. Run the application

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

### 4. Open the dashboard

Visit:

```text
http://localhost:8080/
```

## 🔗 API Endpoints

| Endpoint | Description |
|---|---|
| `/api/health` | Backend health check |
| `/api/analysis/summary` | Analysis summary |
| `/api/analysis/lightcurve` | Local light-curve endpoint |
| `/api/databricks/lightcurve` | Light-curve data from Databricks |

## 📊 Scientific Limitations

- The reported BLS signal is preliminary.
- The browser-based period search is exploratory and is not a replacement for formal Astropy BLS analysis.
- The phase-folded graph uses the first observation as its reference epoch because a validated transit epoch is not currently supplied by the API.
- The 3D planetary visualization is an artistic educational model, not a scale-accurate orbital representation.
- Further scientific validation is required before interpreting the signal as a confirmed detection.

## 👩‍💻 Project Information

**Project:** ExoDiscover AI  
**Developer:** Maithili Sachin Kale  
**GitHub:** https://github.com/mkale7834-gif/ExoDiscover-AI

## 📜 License

This project is licensed under the MIT License. See the `LICENSE` file for details.
## 🚀 Live Demo

**Explore ExoDiscover AI online:**

🌐 [Launch ExoDiscover AI](https://exodiscover-ai.onrender.com/)

📂 [View Source Code on GitHub](https://github.com/mkale7834-gif/ExoDiscover-AI)

> Note: The application is hosted on Render's free tier. The service may take a little time to wake up after inactivity.
