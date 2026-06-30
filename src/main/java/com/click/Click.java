package com.click;
import com.botmaker.sdk.api.BotMaker;
import com.botmaker.sdk.api.vision.ImageClicker;
import com.botmaker.sdk.api.vision.ImageTemplate;

public class Click {
    public static void main(String[] args) {
        BotMaker.print("Hello from Click!");
		ImageClicker.click(new ImageTemplate("src/main/resources/images/accept_button.png"));
		ImageClicker.clickAll(new ImageTemplate("src/main/resources/images/maven.png"));
    }
}
