// CLASS: myVehicle
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: implements Vehicle
//
//-----------------------------------------
public class myRoadSimulatorSettings implements RoadSimulatorSettings{
    private int rLength;
    private int spLim;
    private TimeUnitInstant maxTime;
    @Override
    public void setRoadLength(int roadLength) {
        rLength = roadLength;
    }

    @Override
    public int getRoadLength() {
        return rLength;
    }

    @Override
    public void setSpeedLimit(int limit) {
        spLim = limit;
    }

    @Override
    public int getSpeedLimit() {
        return spLim;
    }

    @Override
    public void setMaxTimeInstant(TimeUnitInstant maxTime) {
        this.maxTime = maxTime;
    }

    @Override
    public TimeUnitInstant getMaxTimeInstant() {
        return maxTime;
    }
}
