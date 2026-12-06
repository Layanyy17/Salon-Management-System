# Salon Management System

A Java desktop application for managing beauty salon appointments through a graphical interface and a Microsoft Access database.

## Features

- Add, view, edit and delete appointments (CRUD).
- Select salon services and appointment times.
- Validate booking inputs and check for scheduling conflicts.
- Store and retrieve appointment records using JDBC and UCanAccess.

## Technologies

- Java 17 and Swing
- JDBC and UCanAccess 5.0.1
- Microsoft Access (.accdb)
- Apache NetBeans and Ant

## Application screenshots

### Main menu
Navigate to the four appointment-management operations.

![Main menu](screenshots/main-page.png)

### Add appointment
Enter client details, select a service, date and time, and save the booking.

![Add appointment](screenshots/add-appointment.png)

### View appointments
Display stored booking records in a Swing table.

![View appointments](screenshots/view-appointments.png)

### Edit appointment
Select an existing booking, load its details and update the record.

![Edit appointment](screenshots/edit-appointment.png)

### Delete appointment
Select a booking and confirm its removal.

![Delete appointment](screenshots/delete-appointment.png)

## Validation and workflow demonstrations

<details>
<summary>Adding bookings and validating input</summary>

| Scenario | Screenshot |
| --- | --- |
| Invalid client name | ![Name validation](screenshots/validation-name.png) |
| Invalid phone number | ![Phone validation](screenshots/validation-phone.png) |
| Missing service | ![Service validation](screenshots/validation-service.png) |
| Missing time | ![Time validation](screenshots/validation-time.png) |
| Past appointment date | ![Date validation](screenshots/validation-date.png) |
| Successful save | ![Booking saved](screenshots/add-success.png) |
| Saved record in the table | ![Saved record](screenshots/added-booking.png) |

</details>

<details>
<summary>Editing bookings and preventing conflicts</summary>

| Scenario | Screenshot |
| --- | --- |
| No booking selected | ![Selection validation](screenshots/edit-no-selection.png) |
| Loading selected booking | ![Selected booking](screenshots/edit-selected.png) |
| Updated record | ![Updated record](screenshots/edit-updated.png) |
| Successful update | ![Update confirmation](screenshots/edit-success.png) |
| Scheduling conflict | ![Conflict detection](screenshots/edit-conflict.png) |

</details>

<details>
<summary>Deleting bookings safely</summary>

| Scenario | Screenshot |
| --- | --- |
| No booking selected | ![Selection validation](screenshots/delete-no-selection.png) |
| Confirmation prompt | ![Delete confirmation](screenshots/delete-confirmation.png) |
| Table after deletion | ![Deletion result](screenshots/delete-result.png) |

</details>

Phone numbers in screenshots are obscured where visible for privacy. The database contains sample records.

## Getting started

1. Install JDK 17 and Apache NetBeans with Java SE support.
2. Download the UCanAccess 5.0.1 binary distribution from https://ucanaccess.sourceforge.net/site.html.
3. Create a `lib` directory in the project root and copy these JAR files into it:
   - `ucanaccess-5.0.1.jar`
   - `commons-lang3-3.8.1.jar`
   - `commons-logging-1.2.jar`
   - `hsqldb-2.5.0.jar`
   - `jackcess-3.0.1.jar`
4. Open the project in NetBeans. Keep `salon.accdb` in the project root and run `saloon.Main` from the project directory.

## Project structure

- `src/saloon/` — Java source files, Swing forms and interface icons.
- `salon.accdb` — sample appointment database.
- `nbproject/` and `build.xml` — NetBeans and Ant configuration.

The included database contains demonstration data. Dependencies are not bundled. Calendar and editing icons are from Icons8 (https://icons8.com/).
