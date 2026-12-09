import java.awt.*;

public class Volvo240 extends Vehicle  {

    public final static double trimFactor = 1.25;

    Volvo240() {
        super(4, 100, Color.black, "Volvo240");
        stopEngine();
    }

    @Override
    public double speedFactor() {
        return enginePower * 0.01 * trimFactor;
    }
}
