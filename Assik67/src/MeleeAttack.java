public class MeleeAttack implements AttackStrategy {
    @Override
    public void attack(Hero attacker, Hero target) {
        int damage = 15;
        System.out.println(attacker.getName() + " strikes " + target.getName() + " with a sword for " + damage + " damage!");
        target.takeDamage(damage);
    }
}
