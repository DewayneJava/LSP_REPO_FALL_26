# Question 3 AI conversation transcript

OpenAI ChatGPT (Codex), December 7, 2026. User-facing conversation; internal instructions and tool execution details excluded. Earlier context is linked in References.md.

## User

Question 3 — Evaluating Object-Oriented Design (20 Points)
Background
Howard University has developed an application to manage reservations for university facilities, including classrooms, conference rooms, and auditoriums. The application processes reservation requests, determines reservation costs, maintains reservation records, and notifies individuals when their reservations are confirmed.
The university anticipates expanding the application and has requested an evaluation of its existing object-oriented design before proceeding with further development. Study the following implementation and answer the questions that follow.
Provided Class — ReservationProcessor.java
```java
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
 
public class ReservationProcessor {
    public String requesterName;
    public String requesterEmail;
    public String facilityName;
    public String facilityType;
    public String requesterType;
    public int hours;
 
    public void processReservation() {
        double hourlyRate = 0.0;
        if (facilityType.equals("CLASSROOM")) {
            hourlyRate = 50.0;
        } else if (facilityType.equals("CONFERENCE_ROOM")) {
            hourlyRate = 100.0;
        } else if (facilityType.equals("AUDITORIUM")) {
            hourlyRate = 250.0;
        } else {
            throw new IllegalArgumentException("Unsupported facility type");
        }
        double total = hourlyRate * hours;
        if (requesterType.equals("STUDENT")) {
            total = total * 0.50;
        } else if (requesterType.equals("FACULTY")) {
            total = total * 0.75;
        }
        System.out.println("Reservation Confirmation");
        System.out.println("Requester: " + requesterName);
        System.out.println("Facility: " + facilityName);
        System.out.println("Hours: " + hours);
        System.out.println("Total: $" + total);
        try (FileWriter writer =
                new FileWriter("reservations.txt", true)) {
            writer.write(requesterName + ","
                    + facilityName + ","
                    + hours + ","
                    + total + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Sending confirmation to " + requesterEmail);
        System.out.println("Reservation processed at " + LocalDateTime.now());
    }
}
```
Part A — Object-Oriented Design Evaluation (8 Points)
Evaluate the object-oriented design of the ReservationProcessor class based on the principles and design heuristics discussed in class. Identify the design deficiencies in the existing implementation and explain why they represent poor object-oriented design decisions. Your evaluation must reference specific aspects of the supplied implementation. Focus on object-oriented design rather than coding style, missing functionality, or potential runtime errors.
Part B — Proposed Improved Design Using CRC Cards (8 Points)
Redesign the application to improve its object-oriented structure while preserving its existing functionality. Express your proposed design using CRC (Class–Responsibility–Collaborator) cards. Your CRC cards must identify the classes in your proposed design, their respective responsibilities, and their collaborators. Use the following format for each CRC card:
Class:
Responsibilities:
Collaborators:
You are responsible for determining the appropriate classes, responsibilities, and collaborations.
Add any more flaws to the code. I noticed a few, a long and hard to update if else loop, a god class (ie file reading implementing calculations etc), and no scaalability for future fields

## Assistant

Your observations are sound. Call the `if/else` a **conditional chain**, rather than a loop. Also, the class performs **file writing**, not file reading. For “future fields,” the stronger design concern is difficulty adding new facility types, pricing rules, or notification methods.

You can expand your evaluation with these deficiencies:

- **Multiple responsibilities and low cohesion:** `processReservation()` selects facility rates, applies discounts, calculates totals, prints confirmation details, writes reservation records, and sends a simulated notification. Changes to unrelated university policies or infrastructure all affect the same class, violating the Single Responsibility Principle.
- **Weak encapsulation:** Every reservation field is `public`. Other code can directly change `hours`, `facilityType`, or `requesterType`. The class exposes its representation instead of controlling reservation state through a meaningful interface.
- **Violation of the Open/Closed Principle:** Adding a facility type requires modifying the rate-selection conditional. Adding a requester discount category requires modifying another conditional in the same method. These are separate areas of variation that could be represented by independent pricing policies.
- **Tight coupling to concrete infrastructure:** The method directly constructs `FileWriter`, hardcodes `"reservations.txt"`, and uses `System.out` for presentation and notification. Changing storage or notification mechanisms requires editing reservation-processing logic. Depending on storage and notification interfaces would reduce that coupling.
- **Procedural use of type codes instead of polymorphism:** `facilityType` and `requesterType` are strings that determine behavior through conditionals. Objects representing facility pricing and discount policies could supply that behavior through common interfaces.
- **Poor separation of domain data and application coordination:** Requester details, facility details, reservation duration, and the workflow all reside in `ReservationProcessor`. Separate `Requester`, `Facility`, and `Reservation` objects would give those concepts clear ownership and keep the processor focused on coordinating collaborators.

These issues reinforce one another: the class knows too much about both reservation rules and external services, so changes spread into one increasingly complex method.

## User

Part B — Proposed Improved Design Using CRC Cards (8 Points)
Redesign the application to improve its object-oriented structure while preserving its existing functionality. Express your proposed design using CRC (Class–Responsibility–Collaborator) cards. Your CRC cards must identify the classes in your proposed design, their respective responsibilities, and their collaborators. Use the following format for each CRC card:
Class:
Responsibilities:
Collaborators:
You are responsible for determining the appropriate classes, responsibilities, and collaborations.
 i would recommend having classes that handle the calculations, printing, and variables be separate

## Assistant

Your separation makes sense. Instead of a general “variables” class, use a `Reservation` class to encapsulate reservation details. The processor then coordinates calculation, printing, storage, and notification.

**Class:** Reservation
**Responsibilities:** Encapsulate requester name, requester email, facility name, facility type, requester type, and hours; provide controlled access to those details.
**Collaborators:** ReservationProcessor, ReservationCostCalculator, ConfirmationPrinter, ReservationRepository, NotificationService.

**Class:** ReservationProcessor
**Responsibilities:** Coordinate cost calculation, confirmation printing, reservation recording, notification, and reporting the processing timestamp.
**Collaborators:** Reservation, ReservationCostCalculator, ConfirmationPrinter, ReservationRepository, NotificationService.

**Class:** ReservationCostCalculator
**Responsibilities:** Calculate the total using the facility’s hourly rate, reservation hours, and requester discount.
**Collaborators:** Reservation, FacilityRatePolicy, RequesterDiscountPolicy.

**Class:** FacilityRatePolicy (interface; implemented by ClassroomRate, ConferenceRoomRate, AuditoriumRate)
**Responsibilities:** Supply the appropriate hourly rate: $50 for classrooms, $100 for conference rooms, and $250 for auditoriums.
**Collaborators:** ReservationCostCalculator.

**Class:** RequesterDiscountPolicy (interface; implemented by StudentDiscount, FacultyDiscount, NoDiscount)
**Responsibilities:** Apply the existing pricing adjustment: students pay 50%, faculty pay 75%, and other requesters pay the full amount.
**Collaborators:** ReservationCostCalculator.

**Class:** ConfirmationPrinter
**Responsibilities:** Print the confirmation heading, requester name, facility name, hours, and calculated total; print the processing timestamp.
**Collaborators:** Reservation, ReservationProcessor.

**Class:** ReservationRepository (interface; implemented by FileReservationRepository)
**Responsibilities:** Append requester name, facility name, hours, and total to `reservations.txt`; report storage errors while allowing the existing workflow to continue.
**Collaborators:** Reservation, ReservationProcessor.

**Class:** NotificationService (interface; implemented by ConsoleNotificationService)
**Responsibilities:** Preserve the existing simulated notification by printing “Sending confirmation to ” followed by the requester’s email.
**Collaborators:** Reservation, ReservationProcessor.

## User

add these to the design.md

## Assistant

I’ll add the proposed CRC cards to Question 3’s `design.md` and document the AI assistance in its references.

## Assistant

Added the CRC cards to Question 3’s design.md, covering reservation data, calculation, printing, storage, notification, and workflow coordination. Added references and the conversation transcript.

## User

what are the justifications for these classes and how do they fix the flaws

## Assistant

Each class separates a responsibility that was previously combined inside `ReservationProcessor`:

| Class | Justification and flaw addressed |
|---|---|
| **Reservation** | Encapsulates reservation details behind controlled access. Fixes the exposed public fields and separates reservation data from workflow logic. |
| **ReservationProcessor** | Coordinates collaborators instead of performing every task itself. Reduces the original god class and gives the workflow one clear owner. |
| **ReservationCostCalculator** | Handles pricing calculations independently. Changes to calculations no longer require modifying printing, storage, or notification code. |
| **FacilityRatePolicy and implementations** | Encapsulate each facility’s hourly rate. Replace facility-type conditionals in calculation with polymorphism, allowing new rate policies without changing the calculator. |
| **RequesterDiscountPolicy and implementations** | Encapsulate student, faculty, and default pricing adjustments. Separate discount rules from facility rates so either can change independently. |
| **ConfirmationPrinter** | Owns confirmation formatting and timestamp output. Presentation changes no longer affect pricing or persistence. |
| **ReservationRepository / FileReservationRepository** | Separate the storage contract from file-writing details. The processor depends on an abstraction, allowing another storage implementation without changing the workflow. |
| **NotificationService / ConsoleNotificationService** | Separate notification from reservation processing. A future email implementation can replace console notification without changing pricing or storage. |

Together, these classes improve **cohesion**, reduce **coupling**, and support the **Single Responsibility** and **Open/Closed** principles. Type-to-policy selection still belongs in application setup; polymorphism removes those decisions from the calculation itself.

The existing behavior remains: the same rates and discounts, confirmation output, appended reservation record, simulated notification, and final timestamp.
