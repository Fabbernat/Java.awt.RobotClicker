import java.awt.*;
import java.awt.event.KeyEvent;

void main() throws AWTException, InterruptedException {
    Robot robot = new Robot();
    Random random = new Random();

    IO.println("Beginning mouse chaos...");

    // Shake the mouse like crazy for 15 seconds
    long endTime = System.currentTimeMillis() + 15000;
    while (System.currentTimeMillis() < endTime) {
        int x = random.nextInt(1920);
        int y = random.nextInt(1280);
        robot.mouseMove(x, y);
        Thread.sleep(10);
    }

    // Send a keyboard shortcut to open a new browser tab
    robot.keyPress(KeyEvent.VK_CONTROL);
    robot.keyPress(KeyEvent.VK_T);
    robot.keyRelease(KeyEvent.VK_T);
    robot.keyRelease(KeyEvent.VK_CONTROL);

    IO.println("Chaos finished!");
}
