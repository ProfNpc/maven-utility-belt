package com.professornpc.ubelt;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

public class TecladoUtil {
	public void enviarCtrlV() {
        try {
            Robot robot = new Robot();

            // Simulate pressing Ctrl key
            robot.keyPress(KeyEvent.VK_CONTROL);

            // Simulate pressing V key
            robot.keyPress(KeyEvent.VK_V);

            // Simulate releasing V key
            robot.keyRelease(KeyEvent.VK_V);

            // Simulate releasing Ctrl key
            robot.keyRelease(KeyEvent.VK_CONTROL);

            System.out.println("Ctrl+V simulated successfully.");

        } catch (AWTException e) {
            e.printStackTrace();
        }
	}
}
