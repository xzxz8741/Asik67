public class Announcer implements Observer {
    @Override
    public void update(String event) {
        System.out.println("[ANNOUNCER]: " + event);
    }
}
