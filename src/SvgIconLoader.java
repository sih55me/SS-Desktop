import org.apache.batik.transcoder.TranscoderException;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.ImageTranscoder;

import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class SvgIconLoader {

    public static ImageIcon loadSvgIcon(String filePath, int width, int height) throws TranscoderException, IOException {
        try (InputStream in = new FileInputStream(new File(filePath))) {
            return loadSvgIcon(in, width, height);
        }
    }

    public static ImageIcon loadSvgIcon(InputStream svgStream, int width, int height) throws TranscoderException {
        BufferedImageTranscoder transcoder = new BufferedImageTranscoder();
        
        // Set the desired output dimensions (keeps aspect ratio if you only set one)
        transcoder.addTranscodingHint(ImageTranscoder.KEY_WIDTH, (float) width);
        transcoder.addTranscodingHint(ImageTranscoder.KEY_HEIGHT, (float) height);

        TranscoderInput input = new TranscoderInput(svgStream);
        transcoder.transcode(input, null);

        return new ImageIcon(transcoder.getBufferedImage());
    }

    // Custom transcoder that captures the BufferedImage in memory
    private static class BufferedImageTranscoder extends ImageTranscoder {
        private BufferedImage bufferedImage;

        @Override
        public BufferedImage createImage(int width, int height) {
            // TYPE_INT_ARGB preserves transparency
            return new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        }

        @Override
        public void writeImage(BufferedImage img, TranscoderOutput output) {
            this.bufferedImage = img;
        }

        public BufferedImage getBufferedImage() {
            return bufferedImage;
        }
    }
}