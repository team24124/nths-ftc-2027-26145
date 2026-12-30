package org.firstinspires.ftc.teamcode.utility;

import java.util.Map;
import java.util.TreeMap;

public class ShooterTable {
    private final TreeMap<Double, Double> rpmTable = new TreeMap<>();

    public ShooterTable() {
        rpmTable.put(48.0, 2600.0);
        rpmTable.put(72.0, 2950.0);
        rpmTable.put(96.0, 3350.0);
        rpmTable.put(120.0, 3800.0);
        rpmTable.put(144.0, 4300.0);
    }

    public double getTargetRPM(double distanceInches) {
        if (rpmTable.isEmpty()) return 0.0;

        Map.Entry<Double, Double> low = rpmTable.floorEntry(distanceInches);
        Map.Entry<Double, Double> high = rpmTable.ceilingEntry(distanceInches);

        if (low == null && high == null) return 0.0;
        if (low == null) return high.getValue();
        if (high == null) return low.getValue();
        if (low.getKey().equals(high.getKey())) return low.getValue();

        double t = (distanceInches - low.getKey()) / (high.getKey() - low.getKey());
        return low.getValue() + t * (high.getValue() - low.getValue());
    }
}