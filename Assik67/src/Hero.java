public abstract class Hero extends Observable {
    private String name;
    private int health;
    private AttackStrategy attackStrategy;

    public Hero(String name, int health, AttackStrategy attackStrategy) {
        this.name = name;
        this.health = health;
        this.attackStrategy = attackStrategy;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setAttackStrategy(AttackStrategy strategy) {
        this.attackStrategy = strategy;
        notifyObservers(name + " switched to a new attack strategy: " + strategy.getClass().getSimpleName());
    }

    public void attack(Hero target) {
        if (health <= 0) {
            System.out.println(name + " cannot attack because they're dead!");
            return;
        }
        attackStrategy.attack(this, target);
    }

    public void takeDamage(int damage) {
        health -= damage;
        notifyObservers(name + " took " + damage + " damage. Remaining HP: " + health);
        if (health <= 0) {
            notifyObservers(name + " has died!");
        }
    }

    public boolean isAlive() {
        return health > 0;
    }
}
