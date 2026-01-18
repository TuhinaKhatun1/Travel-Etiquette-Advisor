🌍 Travel Etiquette Advisor

A full-stack application for country-wise cultural etiquette & travel awareness

📌 Overview

Travel Etiquette Advisor is a full-stack web application that helps travelers understand local cultural norms, etiquette rules, and legal sensitivities of different countries.

It aims to prevent cultural misunderstandings, social offenses, and legal mistakes by providing structured, severity-based etiquette guidance for each country.

This is a problem-driven product, not a generic CRUD or demo application.

❓ Why This Project Exists

When traveling internationally, people often:

Offend locals unknowingly through gestures or behavior

Violate cultural or religious norms

Break local rules or laws due to lack of awareness

Rely on scattered and unreliable online information

Most travel apps focus on flights and hotels, not culture and etiquette — which often matters more.

Travel Etiquette Advisor fills this gap.

🚀 Key Features
🌍 Country Information

Browse available countries

View:

Country name

Capital

Language

Currency

Continent

Cultural overview

📚 Etiquette & Cultural Guidelines

For each country, etiquette rules are categorized into:

Greetings & Gestures

Dining & Table Manners

Dress Code

Public Behavior

Religious & Sacred Places

Tipping Culture

Taboo Topics

Laws & Local Rules

Each rule includes:

Title

Description

Do’s

Don’ts

Severity level (1–5)

⚠️ Severity-Based Awareness

1 → Minor social issue

3 → Important cultural rule

5 → Serious offense or legal trouble

This helps users prioritize what matters most instead of treating all rules equally.

🔍 Search & Navigation

Instant country search

Clean navigation using React Router

Fast, distraction-free UI

🌐 Full-Stack Architecture

React frontend communicates with Spring Boot backend

REST APIs designed for scalability

Clean separation of concerns (Controller, Service, Repository)

🛠 Tech Stack
Frontend

React.js

Vite

Tailwind CSS

React Router DOM

Axios

Backend

Java 21

Spring Boot

Spring Web

Spring Data JPA

Hibernate

H2 Database (in-memory for development)

Architecture

RESTful API design

MVC pattern

DTO-based API responses

Clear separation of entity and response models

🧠 Data Models
Country

id

name

code (ISO country code)

capital

language

currency

continent

description

createdAt

updatedAt

EtiquetteTip

id

country

category

title

description

doTips

dontTips

severity

createdAt

updatedAt

🔌 API Examples
GET /api/countries
GET /api/countries/{code}
GET /api/etiquette?countryCode=IN
GET /api/etiquette?countryCode=IN&category=GREETING


APIs are clean, predictable, and frontend-friendly.

🎨 UI & UX Philosophy

Clarity over clutter

Speed over unnecessary animations

Strong information hierarchy

Professional, non-template UI

This project focuses on usability, not visual noise.

🌟 What Makes This Project Stand Out

Most student projects are:

Todo apps

Notes apps

Basic CRUD demos

This project:

Solves a real-world problem

Uses an industry-relevant tech stack

Applies clean backend architecture

Shows product thinking, not just coding

🔮 Future Enhancements

AI-based etiquette Q&A assistant

Travel advisory integration

User-generated tips with moderation

Mobile app (React Native)

Offline country guides

Multilingual support