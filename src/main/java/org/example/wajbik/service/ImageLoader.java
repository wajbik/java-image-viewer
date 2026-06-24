package org.example.wajbik.service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import static java.nio.file.Files.exists;

public class ImageLoader {

    public BufferedImage load(Path path) throws IOException {

        if (path == null) {
            throw new IOException("Path is null");
        }

        if (!exists(path)) {
            throw new IOException("File does not exist");
        }

        BufferedImage image = ImageIO.read(path.toFile());

        if (image == null) {
            throw new IOException("Unsupported image format");
        }

        return image;
    }
}