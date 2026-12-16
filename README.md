\# Hotel Reservation System



A desktop application for managing hotel guests, rooms,

employees, and reservations.



\## Technologies



\- Java 11

\- Java Swing

\- SQL Server 2022 Express

\- JDBC

\- Eclipse IDE



\## Features



\### Admin

\- Manage employee accounts.

\- Add, update, and delete employees.

\- Change employee passwords.



\### Manager

\- Manage hotel rooms.

\- View reservation reports and booking occupancy rates.



\### Receptionist

\- Manage guest information.

\- Create, modify, and cancel reservations.

\- Search for available rooms.

\- Prevent overlapping reservations.



\## Project Structure



| Package | Description |

|---|---|

| app | Application entry point |

| model | Model classes and OOP hierarchy |

| dao | Database access operations |

| database | Database connection and initial account setup |

| service | Business logic and password hashing |

| exception | Custom exceptions |

| ui | Swing graphical user interfaces |



\## Installation



1\. Install a 64-bit Java 11 JDK, Eclipse, and SQL Server 2022 Express.

2\. Clone or download this repository.

3\. In SQL Server Management Studio, execute `database/schema.sql`

&#x20;  and then `database/seed.sql` on a new database.

4\. Configure SQL Server TCP/IP to listen on 127.0.0.1, port 1433.

5\. Ensure your Windows account has access to HotelReservationDB.

6\. Download Microsoft JDBC Driver 13.6.3 for SQL Server.

7\. Place the required driver files in these project folders:



&#x20;  - `lib/mssql-jdbc-13.6.3.jre11.jar`

&#x20;  - `lib/auth/mssql-jdbc\_auth-13.6.3.x64.dll`



8\. Import the project into Eclipse.

9\. Run `database.TestConnection` to verify connectivity.

10\. Run `database.SetupAdminPassword` to set the initial admin password.

11\. Run `app.Main` to start the application.



The JDBC binaries are not included in this repository and must

be installed separately. The Eclipse project name is

`hotel\_reservation\_system`.



\## User Accounts



\- Admin: admin

\- Manager: manager1

\- Receptionist: reception1



The initial admin password is configured locally.

Other account passwords can be configured by the administrator.



\## Database



The database contains four tables:



\- Guests

\- Rooms

\- Employees

\- Reservations



Foreign keys and constraints are used to maintain data integrity.



\## Documentation



Generated Javadoc HTML is available in `doc/index.html`.

Open this file in a web browser after downloading the project.



\## Testing



Manual tests cover database connectivity, CRUD operations,

login validation, room availability, invalid dates, and

reservation overlap prevention.



The DAO test classes may modify sample data.



\## Scope



This is an educational application designed for local use.

Role permissions are implemented in the graphical interface.

The database connection uses Windows authentication and a

local development certificate configuration.



\## Author



Saleh Ibrahim

