# CutestWeatherForecast 🌤️

A cute desktop weather pet for Windows. A little character sits on your desktop and changes with the weather outside: sunny, cloudy, rainy or snowy, each with its own animation and background sound. Click the pet to see the detailed forecast, or ask an AI about the weather.

<p align="center">
  <img src="screenshot/sunny.gif" alt="Sunny weather pet" width="260">
  <img src="screenshot/cloudy.gif" alt="Cloudy weather pet" width="260">
</p>

## Features

- **Weather pet**: shows the city, the current temperature and the weather type, with an animation for each kind of weather
- **Weather sounds**: relaxing background audio that matches the weather, with adjustable volume
- **Detailed forecast**: current temperature and "feels like" temperature, an hourly forecast and a daily forecast with highs and lows
- **Ask AI**: ask a question in plain language ("How's the weather today?", "Do I need an umbrella?") and get a friendly answer based on the live weather data
- **Any city**: change the location to any city in the world
- **Desktop friendly**: drag the pet anywhere on the screen and scroll to resize it

## Screenshots

### Detailed forecast
Left-click the pet to open or close the forecast window.

<img src="screenshot/weather_forcast_details.gif" alt="Detailed forecast window" width="320">

### Ask AI

<img src="screenshot/ask_ai.png" alt="Ask AI answer window" width="380">

## Installation

1. Download `CutestWeatherForecast-1.0.0.exe` from the [Releases](../../releases) page.
2. Double-click it and follow the installer. Java is bundled with the installer, so you don't need to install it yourself.
3. Open **CutestWeatherForecast** from the desktop shortcut or the Start menu.

> If an older version is already installed, uninstall it first under **Settings → Apps → Installed apps**.

## How to use

| Action | What it does |
| --- | --- |
| **Left-click** the pet | Open or close the detailed forecast |
| **Drag** the pet | Move it anywhere on the screen |
| **Scroll** on the pet | Make it bigger or smaller |
| **Right-click** the pet | Open the menu (see below) |

Right-click menu:

- **Refresh**: get the latest weather data
- **Adjust volume**: change the background sound volume
- **Change location**: enter any city name
- **Ask AI**: ask a question about the weather
- **Set Groq API key**: save your API key for Ask AI
- **Exit the program**

## Setting up Ask AI

Ask AI uses [Groq](https://groq.com/), which gives free API keys.

1. Sign in at [console.groq.com/keys](https://console.groq.com/keys) and create an API key. It starts with `gsk_`.
2. Right-click the pet, choose **Set Groq API key**, paste your key and press **OK**.

The key is saved on your own computer, so you only need to enter it once. It is never stored in the source code.

## Building from source

Requirements: JDK 17 or newer and Maven.

```bash
# Run the app
mvn javafx:run

# Build a runnable jar (target/weather_forecast-1.0.0.jar)
mvn clean package
```

To build the Windows installer, you also need [WiX Toolset v3](https://wixtoolset.org/). Copy the jar into an empty folder (here called `jar-input`) and run:

```bash
jpackage --type exe --name CutestWeatherForecast --app-version 1.0.0 \
  --input jar-input --main-jar weather_forecast-1.0.0.jar \
  --main-class com.summative.AppLauncher --icon icon.ico \
  --dest output --win-shortcut --win-menu --win-dir-chooser
```

## Built with

- [JavaFX](https://openjfx.io/): user interface
- [Open-Meteo](https://open-meteo.com/): weather and geocoding data (free, no key needed)
- [LangChain4j](https://github.com/langchain4j/langchain4j) + [Groq](https://groq.com/): AI answers
- [Jackson](https://github.com/FasterXML/jackson): JSON parsing
