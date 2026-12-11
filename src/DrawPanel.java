import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.util.Map;
import java.util.HashMap;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel implements PositionUpdater {
    // Just a single image, TODO: Generalize
    BufferedImage volvoImage;
    BufferedImage saab95Image;

    private Map<Vehicle,BufferedImage> carImages = new HashMap<>();
    private Map<Vehicle, Point> carPositions = new HashMap<>();

    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        // Print an error message in case file is not found with a try/catch block
        try {
            // You can remove the "pics" part if running outside of IntelliJ and
            // everything is in the same folder.
            // volvoImage = ImageIO.read(new File("Volvo240.jpg"));
            volvoImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg"));
            saab95Image = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Saab95.jpg"));

        } catch (IOException ex)
        {
            ex.printStackTrace();
        }
    }

    public void addCar(Vehicle car,BufferedImage image){
        carImages.put(car,image);
        int x = (int) Math.round(car.getPositionX());
        int y = (int) Math.round(car.getPositionY());
        carPositions.put(car,new Point(x,y));
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    // TODO: Change to suit your needs.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Vehicle car : carImages.keySet()) {
            BufferedImage image = carImages.get(car);
            Point position = carPositions.get(car);

            if (position != null) {
                g.drawImage(image, position.x, position.y, null);
            }
        }
    }

    @Override
    public void updatePosition(Vehicle car, int x, int y) {
        carPositions.put(car,new Point(x,y));
        repaint();

    }

    @Override
    public void carAdded(Vehicle vehicle) {
        if (vehicle instanceof Saab95) {
            addCar(vehicle, saab95Image);
            repaint();
        }
        else if (vehicle instanceof Volvo240) {
            addCar(vehicle, volvoImage);
            repaint();
        }
    }

    @Override
    public void carRemoved(Vehicle vehicle) {
        carImages.remove(vehicle);
        carPositions.remove(vehicle);
        repaint();
    }
}
