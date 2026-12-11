public interface PositionUpdater {

    void updatePosition(Vehicle car,int x,int y);
    void carAdded(Vehicle vehicle);
    void carRemoved(Vehicle vehicle);
}
