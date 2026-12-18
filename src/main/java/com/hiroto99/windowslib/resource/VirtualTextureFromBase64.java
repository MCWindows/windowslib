package com.hiroto99.windowslib.resource;

import com.hiroto99.windowslib.util.list.List2D;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Base64;

public interface VirtualTextureFromBase64 extends VirtualTexture {
    default List2D<Color> getTexturePixels() {
        try {
            byte[] png = Base64.getDecoder().decode(getBase64());
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(png));
            if (image == null) throw new IOException("Invalid embedded PNG");
            List2D<Color> pixels = new List2D<>(image.getWidth(), image.getHeight());
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    pixels.set(x, y, new Color(image.getRGB(x, y), true));
                }
            }
            return pixels;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load embedded GUI texture", e);
        }
    }

    String getBase64();
}
