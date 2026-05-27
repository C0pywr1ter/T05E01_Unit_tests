package de.tum.ise;

import java.util.Objects;

public class Measurement {
    
    private final int distance;
	private final Units units;

	public Measurement(int distance, Units units) {
		this.distance = distance;
		this.units = units;
	}

	public Measurement add(Measurement measurement) {
        if(measurement.units != units){
            throw new IllegalArgumentException("Units must be the same");
        }
        return new Measurement(this.distance + measurement.distance, measurement.units);
	}

	public Measurement subtract(Measurement measurement) {
        if(measurement.units != units){
            throw new IllegalArgumentException("Units must be the same");
        }
		return new Measurement(this.distance - measurement.distance, measurement.units);
	}

	@Override
	public int hashCode() {
		return Objects.hash(distance, units);
	}

	@Override
	public boolean equals(Object obj) {
		// DO NOT EDIT this method!
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		Measurement other = (Measurement) obj;
		return distance == other.distance && units == other.units;
	}
}
