package org.example.wajbik.service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class ImageLoader {

    public BufferedImage load(Path path) throws IOException {

        File file = path.toFile();

        // Only read operation → safe design principle
        return ImageIO.read(file);
    }
}