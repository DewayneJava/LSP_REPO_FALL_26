The Reservation class encapsulates the code so that the fields and data are not public. It also exists to separate reservation code.
The Reservation processor is a coordinator that can organize different sections, which fixes the god class issue.
The calculator class handles the calculations separately, addressing the god class.
The Rate policy and its implementations allow for each facility unique rates. Using polymorphism, it allows new policies without requiring the calculator code to change
The printer handles printing, which solves the god class.
The repositories are to separate storage contract from file-writing. It also allows scalability as an additional storage implementation does not require changing the work flow..
Finally, the notification Services allow future notification additions without requiring changes to everything else. 