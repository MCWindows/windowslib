package com.hiroto99.windowslib.instance.texture;

import com.hiroto99.windowslib.resource.VirtualTexture;
import com.hiroto99.windowslib.util.list.List2D;
import net.minecraft.resources.Identifier;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Base64;

/** Original 256x256 GUI image embedded as pixel data. */
public final class DefaultGuiTexture implements VirtualTexture {
    private static final String PNG_BASE64 =
            "iVBORw0KGgoAAAANSUhEUgAAAQAAAAEACAYAAABccqhmAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAAAJcEhZcwAADsMA"
            + "AA7DAcdvqGQAAAGHaVRYdFhNTDpjb20uYWRvYmUueG1wAAAAAAA8P3hwYWNrZXQgYmVnaW49J++7vycgaWQ9J1c1TTBNcENlaGlI"
            + "enJlU3pOVGN6a2M5ZCc/Pg0KPHg6eG1wbWV0YSB4bWxuczp4PSJhZG9iZTpuczptZXRhLyI+PHJkZjpSREYgeG1sbnM6cmRmPSJo"
            + "dHRwOi8vd3d3LnczLm9yZy8xOTk5LzAyLzIyLXJkZi1zeW50YXgtbnMjIj48cmRmOkRlc2NyaXB0aW9uIHJkZjphYm91dD0idXVp"
            + "ZDpmYWY1YmRkNS1iYTNkLTExZGEtYWQzMS1kMzNkNzUxODJmMWIiIHhtbG5zOnRpZmY9Imh0dHA6Ly9ucy5hZG9iZS5jb20vdGlm"
            + "Zi8xLjAvIj48dGlmZjpPcmllbnRhdGlvbj4xPC90aWZmOk9yaWVudGF0aW9uPjwvcmRmOkRlc2NyaXB0aW9uPjwvcmRmOlJERj48"
            + "L3g6eG1wbWV0YT4NCjw/eHBhY2tldCBlbmQ9J3cnPz4slJgLAAAD40lEQVR4Xu3cUU4qWRRA0csbldFpwEBMmIUfDATHAcOiP7rt"
            + "flSHMk+vibLXSkwEzPkgt3YoTM5m/Ofy2+/wnW2WT/Axb2/k5XJx/fMzbDabIQJz/HLx89OcTqfhE+scm2UAzufz1R/Ad3M4HMYY"
            + "YxyPx+GTwOf8+v2Bix9argIAtAgAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkA"
            + "hAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkA"
            + "hAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkA"
            + "hAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhG3GGJfL5TLGGON8Pl+9+Pz8fPX4I7bb7Xh9fV0+/cfMWXfPc56enq6eOxwOY4wxjsfj"
            + "+OcM80HvBmC73V4996f2+/14eHgw5wZz1u33+/+dSwGYxy0AhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkAhAkA"
            + "hAkAxF3enE6nq5+Xl5d/X/sMc9aZs255Lne73WW3213GGH8vsuDD3l0I8lkzN8OYc9s9z7ER6Ou8G4AZG11mbYYx57Z7nrM8lwIw"
            + "j+8AIEwAIEwAIEwAIEwAIEwAIEwAIEwAIEwAIEwAIEwAIEwAIEwAIEwAIEwAIO7m5pVZG13MWWfOuuW5tBFonncXgnzWzM0w5tx2"
            + "z3NsBPo67wZgxkaXWZthzLntnucsz6UAzOM7AAgTAAgTAAgTAAgTAAgTAAgTAAgTAAgTAAgTAAgTAAgTAAgTAAgTAAgTAIi7uXll"
            + "1kYXc9aZs255Lm0Emmd1IQh8RxaCzOMWAMIEAMIEAMJWvwOwFfg2c9bNnGMr8Nd5NwAztrrO2g5rzm33PGd5LgVgHrcAECYAECYA"
            + "ECYAECYAECYAECYAECYAECYAECYAECYAECYAECYAECYAECYAEHdz++qsra7mrDNn3fJc2go8z+pCEPiOLASZxy0AhAkAhAkAP8rb"
            + "x3/meLt/upxOJ28uP4rvAD7v7RPA5vHxcfESfF8u/jmWb6B/q/BTLM8uAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"
            + "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAADcgb8AgN/1s98dYFgAAAAASUVO"
            + "RK5CYII=";

    @Override
    public List2D<Color> getTexturePixels() {
        try {
            byte[] png = Base64.getDecoder().decode(PNG_BASE64);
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

    @Override
    public Identifier getLocation() {
        return Identifier.fromNamespaceAndPath("windowslib", "textures/gui/default_gui.png");
    }
}
