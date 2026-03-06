
import java.util.List;
import java.util.Random;

public class Boid {

    Vector2D position;
    Vector2D velocity;
    Vector2D acceleration;
    double maxForce = 0.2; // Dönüş manevra kabiliyeti (Ne kadar sert dönebilir)
    double maxSpeed = 4.0; // Uçuş hızı

    public Boid(int width, int height) {
        Random rand = new Random();
        // Ekranda rastgele bir yerde doğur
        position = new Vector2D(rand.nextInt(width), rand.nextInt(height));
        // Rastgele bir yöne doğru hız ver (Örn: -2 ile 2 arası rastgele X ve Y)
        velocity = new Vector2D(rand.nextDouble() * 4 - 2, rand.nextDouble() * 4 - 2);
        // İvme başlangıçta sıfırdır
        acceleration = new Vector2D(0, 0);
    }

    // 1. KUVVET UYGULAMA METODU
    public void applyForce(Vector2D force) {
        acceleration.add(force);
    }

    // 2. FİZİK MOTORU (Her saniye (frame) çalışıp konumu güncelleyecek)
    public void update() {
        velocity.add(acceleration);
        velocity.limit(maxSpeed);
        position.add(velocity);
        acceleration.mult(0);
    }

    // 3. EKRANDAN ÇIKMAMA MATEMATİĞİ (Pac-Man Etkisi)
    public void edges(int width, int height) {
        if (position.x > width) {
            position.x = 0;
        } else if (position.x < 0) {
            position.x = width;
        }

        if (position.y > height) {
            position.y = 0;
        } else if (position.y < 0) {
            position.y = height;
        }
    }

    public Vector2D align(List<Boid> boids) {
        double perceptionRadius = 50;
        Vector2D steering = new Vector2D(0, 0);
        int total = 0;

        for (Boid other : boids) {
            double d = Vector2D.dist(this.position, other.position);

            if (other != this && d < perceptionRadius) {
                steering.add(other.velocity);
                total++;
            }
        }

        if (total > 0) {
            steering.div(total);

            steering.normalize();
            steering.mult(maxSpeed);

            steering.sub(this.velocity);
            steering.limit(maxForce);
        }

        return steering;
    }

    public Vector2D seperate(List<Boid> boids) {
        double perceptionRadius = 24;
        Vector2D steering = new Vector2D(0, 0);
        int total = 0;

        for (Boid other : boids) {
            double d = Vector2D.dist(this.position, other.position);

            if (other != this && d < perceptionRadius && d > 0) {
                Vector2D diff = Vector2D.sub(this.position, other.position);
                diff.div(d);

                steering.add(diff);
                total++;
            }
        }

        if (total > 0) {
            steering.div(total);

            steering.normalize();
            steering.mult(maxSpeed);

            steering.sub(this.velocity);
            steering.limit(maxForce);
        }
        return steering;
    }

    public Vector2D cohesion(List<Boid> boids) {
        double perceptionRadius = 50;
        Vector2D steering = new Vector2D(0, 0);
        int total = 0;

        for (Boid other : boids) {
            double d = Vector2D.dist(this.position, other.position);

            if (other != this && d < perceptionRadius) {
                steering.add(other.position);
                total++;
            }
        }
        if (total > 0) {
            steering.div(total);
            steering.sub(this.position);

            steering.normalize();
            steering.mult(maxSpeed);
            steering.sub(this.velocity);
            steering.limit(maxForce);
        }
        return steering;
    }

    public void flock(List<Boid> boids) {
        Vector2D alignment = align(boids);
        Vector2D cohesion = cohesion(boids);
        Vector2D seperation = seperate(boids);

        seperation.mult(1.5);
        alignment.mult(1);
        cohesion.mult(1);

        applyForce(alignment);
        applyForce(cohesion);
        applyForce(seperation);
    }

    public void flee(Vector2D predator) {
        double perceptionRadius = 100;
        double d = Vector2D.dist(this.position, predator);

        if (d < perceptionRadius) {
            Vector2D escape = Vector2D.sub(this.position, predator);
            escape.div(d);
            escape.normalize();
            escape.mult(maxSpeed);
            escape.sub(this.velocity);
            escape.limit(maxForce * 2.5);
            applyForce(escape);
        }

    }
}
