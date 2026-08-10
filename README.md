# Country Lookup API

Small Spring Boot project to practice consuming an external REST API using `RestClient`.

## Technologies

* Java
* Spring Boot
* Spring Web
* RestClient

## What it does

You can search for a country by name:

```text
GET /country/{name}
```

Example:

```text
GET /country/Brazil
```

The API gets the country information from `countries.dev` and returns:

* Name
* Capital
* Region
* Population
* Area
* Flag
* Languages
* Currencies

## Structure

```text
Controller
    ↓
Service
    ↓
RestClient
    ↓
External API
```

## Why I made it

This was a small practice project to learn how to consume external APIs with Spring Boot and `RestClient`.
