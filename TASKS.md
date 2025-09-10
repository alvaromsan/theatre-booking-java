# Theatre Booking Service - JAVA

## Part 1

Suppose a seat reservation system for an amphitheater. The theater has **10 rows** with **10 seats each**. You need to develop a system (without using databases, only logical data handling) that allows the following:

1. **Load the seat map**
    - Indicate occupied seats with an `"X"` and free seats with an `"L"`.
    - When the program starts, all seats should be free.

2. **Handle seat reservations**
    - A seat **can only be reserved** if it is in `"L"` (free) status.
    - If the seat is `"X"` (occupied), the buyer must be allowed to choose another seat.
    - If the seat is `"L"`, it should automatically change to `"X"`.

3. **Program termination**
    - The program should terminate when a particular value is entered.
    - There is no fixed number of times the program can run; it should continue until termination is requested.

4. **Seat limitations**
    - There are **only 10 rows** and **10 seats per row**.
    - Seats outside these numbers cannot be sold.
    - **Overbooking is not allowed**.

### Notes
- GUI or databases are **not required**.
- The evaluation will be **100% based on logical handling** in the program.

### Extra Feature
- If a client requests to see which seats are free, the system should display the **seat map graphically** in the console.
- **Do not use GUI**; only logic and console output.

---

## Part 2 – P00

Based on the same seat reservation system scenario for an amphitheater, it’s time to design the **“ticket system”** that each person will receive when reserving a seat. Keep the following in mind:

1. **Create a ticket template**
    - Store the following data for each ticket:
        - Ticket number
        - Row
        - Seat
        - Purchase date
        - Validity date
        - Price

2. **Use a “logical database”**
    - Use a data structure that allows storing an indefinite number of tickets.
    - Load a series of tickets into this structure.

3. **Calculate total ticket price**
    - Create a method that traverses the data structure, selects all tickets, and sums their prices.
    - Display the total on the screen. GUI is not required.

4. **Filter tickets by row**
    - Ask the user to enter a row number.
    - Display all tickets belonging to that row on the screen. GUI is not required.

### Notes
- GUI or real database implementation is **not required**.
- The evaluation will be **100% based on logical handling** in the program.

### Extra Feature
- Optionally, create a **client template** with the following data:
    - DNI (ID)
    - First name
    - Last name

- Considerations for implementation:
    - How would this relate to the tickets?
    - Are all tickets of a row assigned to the same client?
    - Implement this relationship logically in the program.

