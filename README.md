# Country Lookup API

A simple Spring Boot REST API created to practice consuming external APIs with Spring's `RestClient`.

## Technologies

* Java 21+
* Spring Boot
* Spring Web
* RestClient
* Java Records

## Features

* Search for a country by name
* Consume country data from an external API
* Return selected country information through a REST endpoint
* Handle countries that are not found

## API Endpoint

### Get country by name

```http
GET /country/{name}
```

Example:

```http
GET /country/Brazil
```

The application queries the external Countries API and returns information such as:

* Name
* Capital
* Region
* Population
* Area
* Flag
* Languages
* Currencies

## Architecture

```text
Client
  ↓
CountryController
  ↓
CountryService
  ↓
RestClient
  ↓
External Countries API
```

## Purpose

This project was built as a small practical exercise to learn how to consume external REST APIs using `RestClient` in Spring Boot.
