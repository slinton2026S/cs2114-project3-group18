## Reflection

### What changed from the spec, and why?
The main thing I wanted to change from the spec was to move the entire display code into a JFrame, which would allow me to do multiple things. The main thing it allowed me to do was support player movement without having to enter your movement into the console each time. It also allowed the solver to display updates much faster without causing issues like it did in the console display version.

### What does “separation of concerns” mean to you after this project?
It means keeping the project separated into distinct different parts, which makes it easier to understand and update, but also easy to change entire sections without having to do a total redesign of everything else.

### Where did keeping the model and view apart pay off?
Keeping the model and view separate was helpful to me in this project because it made the transition from console display to JFrame much simpler. The game logic and all of that is separate from the display and input handling.

### What did adding your D4 feature reveal about your design — and what would you draw differently if you started over?
Adding the character control support revealed that I needed to redesign my project to allow for easier user input. It would have been much less complicated to do so if I had known this beforehand, but because of how the project was structured, not much redesign was needed.

### Where did MVC feel like overhead, and how did you handle it?
The MVC felt like overhead in my simpler projects especially, because it wasn't really needed for projects at that scale. If a project is small scale enough or doesn't need to be updated later, a MVC can add unnecessary complexity.

### How did your approach to using GenAI shift across all three projects? (Draw on your GenAI notes from each deliverable.)
Throughout the projects, I used Gen AI more as time went on, because I felt that using it more wouldn't detract as much from my learning as time went on, when I already had the experience.
