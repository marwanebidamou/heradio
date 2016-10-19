# HeRadio

A small Android app for listening to live Moroccan and Arabic radio stations. I built it as a student in October 2016. The messages are mostly in French.

## Features

- 33 stations, each with its own button
- Live streaming with Android's `MediaPlayer`
- Stop button in the menu
- Checks the internet connection before playing
- Asks for confirmation before closing

A second screen with social buttons was started but is not connected to the app.

## Built with

- Java and the Android SDK (minimum API 15, target API 24)
- Android support library 24.2.1
- Gradle 2.14.1

## Running it

Open the project in Android Studio. It uses Android tools from 2016, so the Gradle and SDK versions need updating before it builds with a current release.

The stream addresses are in `app/src/main/res/values/strings.xml`. Many of them no longer work and would need replacing.

## Note

The buttons show station names instead of logos. The names belong to their owners, and this project is not affiliated with any station.
