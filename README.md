# CAD Currency Converter

A lightweight, console-based Java application that converts Canadian Dollars (CAD) to major world currencies with real-time input validation.

⚠️ **Disclaimer:** This is a beginner-level project built to practice core Java concepts. Exchange rates are hardcoded and not updated in real time, so results may not reflect current market values. Do not use this tool for financial decisions.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Supported Currencies](#supported-currencies)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
  - [Running the App](#running-the-app)
- [Usage](#usage)
- [Project Structure](#project-structure)
- [Future Improvements](#future-improvements)

---

## Overview

This project is a Java command-line currency converter that takes a CAD amount as input and outputs the equivalent value in a user-selected foreign currency. It demonstrates core Java concepts including `HashMap` for data mapping, input validation with `Scanner`, and formatted output using `String.format()`.

Originally built as a learning exercise, the project has been refactored to follow clean code principles — replacing repetitive `if/else` chains with a data-driven approach for easy extensibility.

---

## Features

- ✅ Converts CAD to 5 major currencies
- ✅ Input validation with re-prompt on invalid entries
- ✅ Clean, formatted output (2 decimal places)
- ✅ Currency symbols displayed alongside ISO codes
- ✅ Single `Scanner` instance for efficient I/O
- ✅ Easy to extend — just add an entry to the `HashMap.`

---

## Supported Currencies

| Code | Currency          | Symbol |
|------|-------------------|--------|
| USD  | US Dollar         | US$    |
| PKR  | Pakistani Rupee   | ₨      |
| GBP  | British Pound     | £      |
| EUR  | Euro              | €      |
| MXN  | Mexican Peso      | MX$    |
| CAD  | Canadian Dollar   | CA$    |

> **Note:** Exchange rates are hardcoded approximations. For production use, integrate a live rates API such as [ExchangeRate-API](https://www.exchangerate-api.com/) or [Open Exchange Rates](https://openexchangerates.org/).

---

## Getting Started

### Prerequisites

- Java Development Kit (JDK) **8 or higher**
- A terminal or IDE (IntelliJ IDEA, Eclipse, VS Code, etc.)

Verify your Java installation:

```bash
java -version
```

### Installation

1. Clone the repository:

```bash
git clone https://github.com/your-username/cad-currency-converter.git
cd cad-currency-converter
```

2. Compile the source file:

```bash
javac CurrencyConverter.java
```

### Running the App

```bash
java CurrencyConverter
```

---

## Usage

```
=== CAD Currency Converter ===
Supported: [CAD, USD, PKR, GBP, EUR, MXN]

Convert CAD to: USD
Enter CAD amount: 250

CA$250.00 CAD → US$187.50 USD
```

**Input is case-insensitive** — `usd`, `USD`, and `Usd` are all valid.

If an unsupported currency or invalid number is entered, the app re-prompts rather than crashing:

```
Convert CAD to: xyz
  ✗ Unsupported currency. Try again.
Convert CAD to: usd
Enter CAD amount: -50
  ✗ Amount must be positive.
Enter CAD amount: 100

CA$100.00 CAD → US$75.00 USD
```

---

## Project Structure

```
cad-currency-converter/
│
├── CurrencyConverter.java   # Main application class
└── README.md                # Project documentation
```

---

## Future Improvements

- [ ] Fetch live exchange rates from a public API
- [ ] Support reverse conversion (foreign currency → CAD)
- [ ] Add a GUI using Java Swing or JavaFX
- [ ] Support multi-currency batch conversion
- [ ] Unit tests with JUnit

---
