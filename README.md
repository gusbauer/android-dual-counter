# Dual Counter – Android App

A simple Android application developed with Kotlin and XML as part of my Multimedia and Mobile Development coursework.

## Features

- Increment and decrement a counter using two buttons.
- Display the current counter value.
- Change the text color dynamically:
    - Green for positive numbers.
    - Black for zero.
    - Red for negative numbers.
- Update the interface through a reusable Kotlin method.

## Technologies

- Kotlin
- Android SDK
- XML layouts
- Android Studio
- Git and GitHub

## How It Works

The application stores the counter value in a class property called `contador`.

Both buttons use `setOnClickListener` to increment or decrement the value. After each interaction, the `actualizarPantalla()` method updates the displayed number and its color.

## Project Structure

- `MainActivity.kt` – Counter logic, button listeners, and color handling.
- `activity_main.xml` – User interface layout.

## Learning Objectives

This project helped me practice event handling, mutable variables, class properties, XML layouts, and reusable methods in Kotlin.