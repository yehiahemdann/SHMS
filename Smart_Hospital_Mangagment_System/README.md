# Smart Hospital Management System

Java Swing desktop application (Programming II final project, Fall 2026).

## Run

Open the project in NetBeans and press **Run** (main class `app.Main`).
Data is saved in the `data` folder next to the project. Delete that folder to start from scratch.

On the first run these accounts are created:

| Role          | Username   | Password     |
|---------------|------------|--------------|
| Administrator | admin      | admin123     |
| Receptionist  | reception  | reception123 |
| Doctor        | doctor     | doctor123    |
| Pharmacist    | pharmacist | pharma123    |
| Accountant    | accountant | account123   |

Several users can work at the same time: use **Sign in another user** in the sidebar.

## Packages

| Package       | Contents                                                        |
|---------------|-----------------------------------------------------------------|
| `model`       | Entities and status enums                                       |
| `service`     | Business logic (facade, proxy, strategy, observer, builder)     |
| `storage`     | File persistence                                                |
| `gui`         | NetBeans GUI Builder forms (`.java` + `.form`)                  |
| `gui.support` | Theme, shared table/feedback helpers, chart, status renderer    |
| `app`         | `Main` and the first-run data seeder                            |

## Editing the GUI

Every window, screen and dialog in `gui` is a NetBeans form. Open it and use the
**Design** tab to drag and drop components. Colours set in the Properties window are
picked up by `gui.support.Theme` at run time:

- a `JPanel` with a white background becomes a rounded card
- a `JButton` keeps its background colour as a rounded flat button
- tables, text fields and combo boxes get the theme automatically

Add new screen logic in the class's own code (outside the grey generated blocks).
