# Car Sharing Service

Backend system for a car-sharing company managing fleet vehicles, user rentals, and payments. Features Telegram bot notifications and scheduled overdue-rental checks.

## Features

- **Fleet Management** — Track car inventory with status (AVAILABLE, RENTED, MAINTENANCE)
- **Rental System** — Create and manage rentals with pricing
- **Payment Integration** — Stripe checkout sessions
- **Notifications** — Telegram bot alerts for admins
- **Scheduled Tasks** — Automatic overdue-rental detection via @Scheduled

## Tech Stack

- Java 17 | Spring Boot 3.2
- MySQL | Spring Data JPA
- Spring Scheduling
- Stripe API | Telegram Bot API

API: `http://localhost:8083`
