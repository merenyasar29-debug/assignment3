public class VolvoFactory extends VehicleFactory{
    @Override
    public Vehicle createVehicle() {
        Volvo240 volvo = new Volvo240();
        return volvo;
    }
}
