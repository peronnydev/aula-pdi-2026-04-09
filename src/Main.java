import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Main {

    private static BufferedImage paraPB(BufferedImage image, String nomeArquivoSalvo) throws IOException {
        int altura = image.getHeight();
        int largura = image.getWidth();

        for (int lin = 0; lin < largura; lin++){
            for (int col = 0; col < altura; col++) {

                int pixel = image.getRGB(lin, col);
                Color cor = new Color(pixel);

                int pixelCorCinza = (int) ((cor.getRed() * .3) + (cor.getGreen() * .6) + (cor.getBlue() * .1));

                Color novaCor = new Color(pixelCorCinza);
                Color cinza = new Color(novaCor.getBlue(),novaCor.getBlue(),novaCor.getBlue());

                image.setRGB(lin, col, cinza.getRGB());

            }
        }

        ImageIO.write(image, "png", new File(nomeArquivoSalvo));
        return image;
    }

    private static BufferedImage binarizacao(BufferedImage image, int limiar, String nomeArquivoSalvo) throws IOException{

        BufferedImage imagemBin = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_3BYTE_BGR);

        int altura = imagemBin.getHeight();
        int largura = imagemBin.getWidth();


        for (int lin = 0; lin < largura; lin++){
            System.out.println("for 1");
            for (int col = 0; col < altura; col++){
                System.out.println("for 2");
                int pixel = image.getRGB(lin, col);

                Color cor = new Color(pixel);

                System.out.println(cor.getRed());

                if (cor.getRed() >= limiar){
                    System.out.println("AQUI");
                    imagemBin.setRGB(lin, col, Color.white.getRGB());
                } else {
                    imagemBin.setRGB(lin, col, Color.black.getRGB());
                }

            }

        }

        ImageIO.write(imagemBin, "png", new File(nomeArquivoSalvo));
        return imagemBin;

    }

    public static void main(String[] args) throws IOException {

        BufferedImage image = ImageIO.read(new File("src/imgs/lena.png"));
        int limiar = 127;

        BufferedImage imagemCinza = paraPB(image, "src/imgs/lena_cinza.png");
        BufferedImage imagemBinarizada = binarizacao(imagemCinza, limiar, "src/imgs/lena_bin.png");

        JFrame frame = new JFrame("Lenna PhotoShow");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon imgCinza = new ImageIcon("src/imgs/lena_cinza.png");
        ImageIcon imgBin = new ImageIcon("src/imgs/lena_bin.png");

        JLabel label = new JLabel(imgBin);
        frame.add(label, BorderLayout.CENTER);

        JButton botaoCinza = new JButton("Ver cinza");
        JButton botaoBinarizado = new JButton("Ver binarizada");

        JPanel painel = new JPanel();
        painel.add(botaoBinarizado);
        painel.add(botaoCinza);

        botaoCinza.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setIcon(imgCinza);
            }
        });

        botaoBinarizado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setIcon(imgBin);
            }
        });

        frame.add(painel, BorderLayout.SOUTH);
        frame.add(label, BorderLayout.CENTER);

        frame.pack();
        frame.setVisible(true);


    }

}
