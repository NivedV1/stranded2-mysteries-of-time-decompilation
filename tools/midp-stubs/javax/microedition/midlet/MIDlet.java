package javax.microedition.midlet;

public abstract class MIDlet {
    public String getAppProperty(String key) { return null; }
    public void notifyDestroyed() {}
    public void notifyPaused() {}
    public void resumeRequest() {}
    protected abstract void startApp() throws MIDletStateChangeException;
    protected abstract void pauseApp();
    protected abstract void destroyApp(boolean unconditional)
            throws MIDletStateChangeException;
}
