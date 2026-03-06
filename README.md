# 🦅 Boids Flocking Simulation (Emergent AI)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Artificial Intelligence](https://img.shields.io/badge/AI-Emergent_Behavior-4CAF50?style=for-the-badge)
![Physics Engine](https://img.shields.io/badge/Physics-Vector_Math-007396?style=for-the-badge)

A real-time artificial life simulation based on Craig Reynolds' famous **Boids** algorithm, built entirely from scratch in core Java. It demonstrates **Emergent Intelligence** by applying simple vector-based rules to individual agents (boids), resulting in complex, fluid flocking behavior without any central control.

## 🎥 Simulation in Action

![Simulation Demo](BoidAIGif.gif)

## ✨ Key Features & Mechanics

- **Custom Physics Engine:** Includes a hand-coded `Vector2D` class to handle all mathematical forces, velocities, and accelerations.
- **The 3 Golden Rules of Flocking:**
  - **Separation:** Boids steer to avoid crowding local flockmates.
  - **Alignment:** Boids steer towards the average heading of local flockmates.
  - **Cohesion:** Boids steer to move towards the average position (center of mass) of local flockmates.
- **Predator Evasion (The 110% Touch):** A custom `flee` mechanic where boids detect a predator (controlled by the user's mouse) and scatter using maximum force.
- **60 FPS Rendering:** Utilizes Java Swing and AWT for smooth, real-time graphical rendering.

## 💻 How to Run

1. Clone the repository and compile the Java files:
   ```bash
   git clone [https://github.com/0zan0cak/Boids-Flocking-Simulation.git](https://github.com/0zan0cak/Boids-Flocking-Simulation.git)
   javac FlockSimulation.java Boid.java Vector2D.java
   ```
