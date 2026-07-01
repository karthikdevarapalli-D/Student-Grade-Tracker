# Student Grade Tracker

A lightweight, modern web application built with **Spring Boot** and **Thymeleaf**, designed to help you organize and track student information, subjects, and grades.

## Features
- **Student Management:** Quickly add, edit, and search for students in the system.
- **Grades & Subjects:** Track individual subjects and calculate averages and overall percentages.
- **Dashboard Overview:** Dynamic interface for visualizing student academic summaries.
- **Modern UI:** Built with **Bootstrap 5**, providing a highly responsive and aesthetic interface.
- **Report Generation:** Easily view comprehensive report cards for each student directly from their profile.

## Tech Stack
- **Backend:** Java, Spring Boot (Spring Web)
- **Frontend / Templating:** Thymeleaf, HTML5, CSS3, JavaScript
- **Styling:** Bootstrap 5, Custom CSS (`style.css`), Bootstrap Icons
- **Build Tool:** Maven 

## Prerequisites
- **Java 21** or later installed on your machine.
- **Maven** installed (if running from the command line).

## How to Run

1. **Open your terminal** and navigate to the project directory:
   ```bash
   cd path/to/student-grade-tracker
   ```

2. **Run the application** using Maven:
   ```bash
   mvn spring-boot:run
   ```

3. **Open in Browser:**
   Once the application starts, it will output a link to the console. You can click on the link or manually navigate to:
   [http://localhost:8080](http://localhost:8080)

## Troubleshooting
- **Port 8080 is already in use:** If the application crashes on startup with a port error, it means an older instance is still running in the background. In PowerShell, you can stop the existing process by running:
  ```powershell
  Get-Process -Id (Get-NetTCPConnection -LocalPort 8080).OwningProcess | Stop-Process -Force
  ```
  After stopping it, try running `mvn spring-boot:run` again.

## Project Structure
- `src/main/java/com/tracker/model/` - Contains the core classes (e.g., `Student`, `Subject`).
- `src/main/java/com/tracker/service/` - Contains logic and temporary data stores (`StudentService`).
- `src/main/java/com/tracker/controller/` - Routes web requests to the appropriate templates.
- `src/main/resources/templates/` - Contains Thymeleaf HTML files for pages and components.
- `src/main/resources/static/` - Contains static assets including CSS, JS, and Images.
