import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.atomic.AtomicLong;
import javax.imageio.ImageIO;
import org.recompile.mobile.Mobile;
import org.recompile.mobile.MobilePlatform;

/** Feed input to the FreeJ2ME-Plus engine and capture its emulated LCD. */
public final class EmulatorProbe {
    private static final AtomicLong frames = new AtomicLong();

    private static void state(MobilePlatform platform) {
        String display = Mobile.getDisplay() == null || Mobile.getDisplay().getCurrent() == null
                ? "none" : Mobile.getDisplay().getCurrent().getClass().getName();
        System.out.println("STATE frames=" + frames.get() + " display=" + display);
        for (String owner : new String[] {"Engine", "x"}) {
            try {
                Class<?> type = Class.forName(owner, false, platform.loader);
                for (Field field : type.getDeclaredFields()) {
                    if (field.getType() == int.class
                            && field.getName().equals(owner.equals("Engine") ? "var_int_a" : "a")) {
                        field.setAccessible(true);
                        System.out.println("SCENE " + field.getInt(null));
                    }
                }
            } catch (ClassNotFoundException expected) {
                // Original and recovered JARs use different class names.
            } catch (Exception failure) {
                failure.printStackTrace();
            }
        }
    }

    public static void main(String[] arguments) throws Exception {
        Path output = Paths.get(arguments[1]).toAbsolutePath();
        Files.createDirectories(output);
        Thread.setDefaultUncaughtExceptionHandler((thread, failure) -> {
            System.err.println("UNCAUGHT " + thread.getName());
            failure.printStackTrace();
        });
        MobilePlatform platform = new MobilePlatform(480, 800);
        Mobile.setPlatform(platform, () -> {});
        platform.dataPath = output.resolve("data").toString() + File.separator;
        platform.setPainter(() -> frames.incrementAndGet());
        if (!platform.load(new File(arguments[0]).toURI().toString())) {
            throw new IllegalStateException("Emulator could not load the JAR");
        }
        Mobile.config.settings.put("scrwidth", "480");
        Mobile.config.settings.put("scrheight", "800");
        Mobile.config.sysSettings.put("sound", "off");
        Mobile.updateSettings();
        platform.resizeLCD(480, 800);
        Thread game = new Thread(platform::runJar, "emulator-start");
        game.start();
        System.out.println("READY commands: snapshot NAME, key CODE, tap X Y, state, quit");
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while ((line = input.readLine()) != null) {
            String[] command = line.trim().split(" +");
            if (command[0].equals("quit")) {
                break;
            } else if (command[0].equals("snapshot")) {
                if (!command[1].matches("[A-Za-z0-9_-]+")) {
                    throw new IllegalArgumentException("Invalid snapshot name");
                }
                Path image = output.resolve(command[1] + ".png");
                ImageIO.write(platform.getLcdFrontbuffer().getCanvas(), "png", image.toFile());
                System.out.println("SNAPSHOT " + image);
                state(platform);
            } else if (command[0].equals("key")) {
                int code = Integer.parseInt(command[1]);
                MobilePlatform.keyPressed(code);
                Thread.sleep(100);
                MobilePlatform.keyReleased(code);
            } else if (command[0].equals("tap")) {
                int x = Integer.parseInt(command[1]);
                int y = Integer.parseInt(command[2]);
                MobilePlatform.pointerPressed(x, y);
                Thread.sleep(100);
                MobilePlatform.pointerReleased(x, y);
            } else if (command[0].equals("state")) {
                state(platform);
            }
        }
        System.out.println("STOP frames=" + frames.get());
        System.exit(0);
    }
}
