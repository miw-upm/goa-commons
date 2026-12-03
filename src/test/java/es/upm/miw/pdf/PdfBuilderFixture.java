package es.upm.miw.pdf;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

final class PdfBuilderFixture {
    private static final PdfBuilder.CompanyDetails COMPANY = new PdfBuilder.CompanyDetails(
            "Despacho de prueba", "Responsable de prueba", "00000000T", "Calle de prueba, 1",
            "+34 600 000 000", "contacto@example.com", "example.com"
    );

    private PdfBuilderFixture() {
    }

    static PdfBuilder builder() throws IOException {
        byte[] image = image();
        return new PdfBuilder(COMPANY, image, image);
    }

    static byte[] image() throws IOException {
        BufferedImage image = new BufferedImage(32, 16, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        try {
            graphics.setColor(Color.WHITE);
            graphics.fillRect(0, 0, image.getWidth(), image.getHeight());
            graphics.setColor(Color.BLUE);
            graphics.drawOval(1, 1, image.getWidth() - 3, image.getHeight() - 3);
        } finally {
            graphics.dispose();
        }
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ImageIO.write(image, "png", output);
        return output.toByteArray();
    }
}
