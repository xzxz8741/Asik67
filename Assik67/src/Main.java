public class Main {
    public static void main(String[] args) {
        Hero hero1 = HeroFactory.createHero("warrior", "Arthas");
        Hero hero2 = HeroFactory.createHero("mage", "Jaina");

        GameLogger logger = new GameLogger();
        Announcer announcer = new Announcer();

        hero1.registerObserver(logger);
        hero1.registerObserver(announcer);
        hero2.registerObserver(logger);
        hero2.registerObserver(announcer);

        GameEngine game = GameEngine.getInstance();
        game.startBattle(hero1, hero2);
    }
}
