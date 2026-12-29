# Smart Traffic Control

OOP semester project in Java and Java Swing.

| Name | Registration No. |
|---|---|
| Gulraiz Zafar | L1F25BSSE0078 |
| Muzamil Hussain | L1F25BSSE0150 |
| Faiq Rehan | L1F25BSSE0373 |

A traffic control room for one intersection. The lights change by themselves, vehicles drive on a
map, and drivers who break a rule get an e-ticket. The idea comes from our emu8086 traffic light
program (red 1, yellow 2, green 4).

## AI assistance

Our group made the first version of this project. Claude, an AI assistant, helped us to extend it and
then to write this shorter version. We studied every class, and the later commits are our own changes.

## Features

- Login as Admin or Operator (only an Admin can delete)
- Dashboard with statistics
- Add, update, delete and search intersections
- Register, search and delete vehicles
- Traffic simulation with the registered vehicles, and priority for ambulances
- Automatic e-tickets, saved in `data/tickets.txt`
- Search and pay tickets

## How to run

IntelliJ: open the folder, mark `src` as Sources Root, run `Main.java`.

Terminal:

```
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

Login: `admin` / `admin123` or `faiq` / `op123`. The passwords are written in the code because this is
a student demo. A real system must store hashed passwords.

## Fines

| Violation | Fine |
|---|---|
| Red light | Rs. 2000 |
| Over speed | Rs. 1000 + Rs. 50 for every km/h above the limit |

1 box per second on the map = 40 km/h.

## The four pillars

| Pillar | Where |
|---|---|
| Encapsulation | All fields are private. `Person` has no getter for the password. |
| Inheritance | `Car`, `Bike`, `Truck`, `Ambulance` extend `Vehicle`; `RedLightViolation`, `OverSpeedViolation` extend `Violation`; `Admin`, `Operator` extend `Person` |
| Polymorphism | `calculateFine()`, `getSpeedLimit()`, `canDelete()` |
| Abstraction | `Person`, `Vehicle` and `Violation` are abstract; `ActionListener` is an interface |

## Packages

| Package | Classes |
|---|---|
| models | Person, Admin, Operator, Signal, Intersection, Vehicle, Car, Bike, Truck, Ambulance, Violation, RedLightViolation, OverSpeedViolation, Ticket, InvalidDataException |
| services | FileManager, AuthService, IntersectionService, VehicleService, TicketService, TrafficService |
| gui | LoginFrame, DashboardFrame, IntersectionFrame, VehicleFrame, SimulationFrame, TicketsFrame |

## Demo workflow

1. Log in as admin.
2. Add an intersection.
3. Register a vehicle.
4. Start the simulation and press **Over Speed** or **Break Red Light**. A ticket is made.
5. Open E-Tickets, search the plate and mark the ticket as paid.
6. Press Refresh on the dashboard: the unpaid tickets go down and the collected fines go up.
