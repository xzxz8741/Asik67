public class MagicAttack implements AttackStrategy {
    @Override
    public void attack(Hero attacker, Hero target) {
        int damage = 20;
        System.out.println(attacker.getName() + " casts a spell on " + target.getName() + " for " + damage + " damage!");
        target.takeDamage(damage);
    }
}
