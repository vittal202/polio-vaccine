# 💉 PolioTrack — Polio Vaccine Dashboard

A **Spring Boot** government health dashboard for tracking polio vaccination drives, child records, and field worker reports across Karnataka rural districts.

---

## 🖥️ Screenshots

| Dashboard | Children Registry | Field Workers |
|---|---|---|
| Stats, Weekly Chart, District Map | Search, Filter, CRUD | Worker List, Coverage Chart |

---

## ✨ Features

- 📊 **Dashboard** — Live stats: Total Registered, Vaccinated Today, Pending/Missed, Coverage %
- 👶 **Children Registry** — Add, edit, search, and filter 100+ child records
- 💉 **Vaccination Drives** — Schedule and manage vaccination drives by district
- 👷 **Field Workers** — Register workers, track vaccinated counts per worker
- 🗺️ **District Coverage Map** — Bar chart showing vaccination coverage by district
- 📈 **Weekly Progress Chart** — Line chart of vaccinations over the last 7 days

---

## 🗂️ Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot 3.2.5, Java 17 |
| Frontend | Thymeleaf, Vanilla CSS, Chart.js, Lucide Icons |
| Database | MySQL 8.0 |
| ORM | Spring Data JPA / Hibernate |
| Build | Maven |

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0 (via XAMPP or standalone)

### 1. Clone the repository
```bash
git clone https://github.com/vittal202/polio-vaccine.git
cd polio-vaccine
```

### 2. Create the database
Open MySQL and run:
```sql
CREATE DATABASE poliotrack CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Configure credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/poliotrack?useSSL=false&serverTimezone=Asia/Kolkata
spring.datasource.username=root
spring.datasource.password=your_password
```

### 4. Run the app
```bash
mvn spring-boot:run
```
The app will start at **http://localhost:8080**

### 5. Seed the database
After the app boots once (Hibernate creates the tables), run the seed script in MySQL:
```bash
mysql -u root -p poliotrack < mysql-seed.sql
```
This loads **100 children** across 10 Karnataka rural villages, 3 field workers, and 5 vaccination drives.

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/poliotrack/
│   │   ├── controller/      # MVC Controllers
│   │   ├── dto/             # Form & Data Transfer Objects
│   │   ├── entity/          # JPA Entities
│   │   ├── repository/      # Spring Data Repositories
│   │   └── service/         # Business Logic
│   └── resources/
│       ├── templates/       # Thymeleaf HTML Templates
│       ├── static/css/      # Stylesheet
│       ├── static/js/       # Chart.js & app logic
│       └── application.properties
└── mysql-seed.sql           # 100 children seed data
```

---

## 🗺️ Karnataka Rural Data Coverage

| District | Villages | Children |
|---|---|---|
| Mysuru | Nanjangud, Hunsur | 20 |
| Mandya | Krishnarajapet, Pandavapura | 20 |
| Raichur | Lingsugur, Manvi | 20 |
| Kalaburagi | Sedam | 5 |
| Koppal | Koppal Town, Gangavathi | 20 |
| Tumkur | Sira | 10 |

---

## 📝 License

This project is built for educational and government health tracking demonstration purposes.
