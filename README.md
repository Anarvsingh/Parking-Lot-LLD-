# Parking Lot System - Low-Level Design

A clean, extensible Java implementation of a **multi-level parking lot system** commonly asked in system design / low-level design interviews.

Supports different vehicle types (Motorcycle, Car, Bus), spot types (Small, Compact, Large), and special rules (Bus needs 5 consecutive large spots).

## Features

- Multi-floor parking lot
- Different vehicle sizes & spot compatibility
- Bus parking requires **5 consecutive large spots** on the same floor
- Parking ticket generation
- Unparking using ticket
- Availability status per floor
- Clean separation of concerns (SOLID principles)

## Design Patterns Used

| Pattern              | Where Used                                      | Why / Benefit                                                                 |
|----------------------|--------------------------------------------------|-------------------------------------------------------------------------------|
| **Factory** (implicit) | Vehicle creation (can be extended)              | Easy to add new vehicle types without changing parking logic                  |
| **Strategy** (partial) | `canFitIn(SpotType)` method per vehicle         | Each vehicle defines its own fitting strategy (polymorphic behavior)         |
| **Template Method** (light) | Parking flow in `ParkingLot.parkVehicle()`     | Common parking algorithm with variation in Bus vs normal vehicles            |
| **Single Responsibility** | Each class has one clear job                    | `ParkingSpot`, `Level`, `Vehicle`, `ParkingTicket` — all focused              |
| **Encapsulation**    | State hidden, behavior exposed via methods      | No direct manipulation of `vehicle` field outside `ParkingSpot`              |
| **Composition over Inheritance** | `Level` contains `ParkingSpot`s               | Flexible structure, easy to change spot distribution per floor               |

**Not used (intentionally avoided):**
- Abstract Factory — only one "family" of spots/vehicles
- Observer — no real-time display board or notification requirement
- Decorator — no dynamic addition of spot features (e.g. handicapped, EV charging)

## Code Flow – How Parking Works

```text
Client
   ↓
calls ParkingLot.parkVehicle(vehicle)
   ↓
loops through each Level (from 0 to top floor)
   ↓
   if vehicle is Bus:
      Level.parkBus() → looks for 5 consecutive LARGE available spots
   else:
      Level.parkVehicle() → finds first compatible available spot
   ↓
      success? → parks vehicle(s), creates ParkingTicket
                 adds ticket to activeTickets map
                 returns Optional<ParkingTicket>
   ↓
      fail all levels? → returns Optional.empty()  (parking full)


***********************************************************************************************************

      Unparking flow:
Client → ParkingLot.unparkVehicle(ticketId)
   ↓
finds ticket in activeTickets
   ↓
gets floor from ticket
   ↓
gets Level → clears vehicle from the spot(s)
   ↓
removes ticket from map
   ↓
prints success message