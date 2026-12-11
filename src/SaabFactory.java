public class SaabFactory extends VehicleFactory {
    @Override
    public Vehicle createVehicle() {
        Saab95 saab = new Saab95();
        return saab;
    }
}
