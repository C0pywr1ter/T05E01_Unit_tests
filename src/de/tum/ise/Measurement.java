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
		// TODO Implement this method
		return null;
	}

	public Measurement subtract(Measurement measurement) {
		// TODO Implement this method
		return null;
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
