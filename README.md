# Job Briefing Generator

A web app for creating railroad job briefings, built with Spring Boot, Thymeleaf, and MySQL.

## Why I built it

I've worked in the railroad industry since 2017 as a track inspector. Job briefings are vital to roadway worker safety, but writing one out by hand can take 15 minutes or more. This app makes them faster to complete while keeping the safety information front and center.

It's also how I'm practicing Spring, JPA, and full-stack development, and it's the first piece of a larger maintenance-of-way platform I'm planning.

## What it does

- Creates, saves, and displays job briefings
- Lets the roadway worker in charge (RWIC) pick safety and operating rules from dropdowns filled from the database
- Blocks any briefing that fouls the track without on-track protection, and explains why

## Running it

You'll need Java 25 and MySQL.

1. Create a database named `job_briefing`
2. Create a `.env` file in the project root:

   ```
   DB_USER=your_user
   DB_PASS=your_password
   ```

3. Run `./mvnw spring-boot:run`
4. Open `http://localhost:8080/briefing/new`

## Planned

- Foreman logins and validation
- Checking that the type of on-track safety is compliant for the work
- Random rule selection
- A more polished interface