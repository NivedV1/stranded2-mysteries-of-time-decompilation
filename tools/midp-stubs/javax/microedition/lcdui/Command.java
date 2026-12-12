package javax.microedition.lcdui;

public class Command {
    public static final int OK = 4, BACK = 2, EXIT = 7, SCREEN = 1;
    private final int priority;
    public Command(String label, int type, int priority) { this.priority = priority; }
    public int getPriority() { return priority; }
}
