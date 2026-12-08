# Part B — Proposed Improved Design Using CRC Cards

Class: Reservation

Responsibilities:
- Encapsulate requester name, requester email, facility name, facility type, requester type, and hours.
- Provide controlled access to reservation details.

Collaborators: ReservationProcessor, ReservationCostCalculator, ConfirmationPrinter, ReservationRepository, NotificationService.

---

Class: ReservationProcessor

Responsibilities:
- Coordinate cost calculation, confirmation printing, reservation recording, notification, and reporting the processing timestamp.
- Preserve the existing workflow order: calculate, print confirmation, attempt recording, notify, then print the timestamp.

Collaborators: Reservation, ReservationCostCalculator, ConfirmationPrinter, ReservationRepository, NotificationService.

---

Class: ReservationCostCalculator

Responsibilities:
- Calculate the total using the facility's hourly rate, reservation hours, and requester discount.
- Use the appropriate facility-rate and requester-discount policies.

Collaborators: Reservation, FacilityRatePolicy, RequesterDiscountPolicy.

---

Class: FacilityRatePolicy (interface; implemented by ClassroomRate, ConferenceRoomRate, AuditoriumRate)

Responsibilities:
- Supply the appropriate hourly rate: $50 for classrooms, $100 for conference rooms, and $250 for auditoriums.
- Each concrete policy encapsulates its own facility's rate.

Collaborators: ReservationCostCalculator.

---

Class: RequesterDiscountPolicy (interface; implemented by StudentDiscount, FacultyDiscount, NoDiscount)

Responsibilities:
- Apply the existing pricing adjustment: students pay 50%, faculty pay 75%, and other requesters pay the full amount.
- Each concrete policy encapsulates its own adjustment.

Collaborators: ReservationCostCalculator.

---

Class: ConfirmationPrinter

Responsibilities:
- Print the confirmation heading, requester name, facility name, hours, and calculated total using the original labels and numeric formatting.
- Print the processing timestamp when requested by ReservationProcessor, after notification.

Collaborators: Reservation, ReservationProcessor.

---

Class: ReservationRepository (interface; implemented by FileReservationRepository)

Responsibilities:
- Append requester name, facility name, hours, and total to reservations.txt using the original comma-separated format and newline.
- Report storage errors while allowing the existing workflow to continue.

Collaborators: Reservation, ReservationProcessor.

---

Class: NotificationService (interface; implemented by ConsoleNotificationService)

Responsibilities:
- Preserve the simulated notification by printing "Sending confirmation to " followed by the requester's email.

Collaborators: Reservation, ReservationProcessor.

## Policy selection

The application setup associates CLASSROOM, CONFERENCE_ROOM, and AUDITORIUM with their rate policies, and STUDENT and FACULTY with their discount policies. Other requester types use NoDiscount. An unsupported facility type retains the IllegalArgumentException with message "Unsupported facility type". The selected policies are supplied to ReservationCostCalculator so calculation does not depend on concrete policy classes.

## References

See [doc/References.md](doc/References.md) for AI assistance and source acknowledgement.
