public class RangedAttack implements AttackStrategy {
    @Override
    public void attack(Hero attacker, Hero target) {
        int damage = 10;
        System.out.println(attacker.getName() + " shoots an arrow at " + target.getName() + " for " + damage + " damage!");
        target.takeDamage(damage);
    }
}
