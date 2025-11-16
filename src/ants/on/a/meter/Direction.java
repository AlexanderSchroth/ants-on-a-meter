package ants.on.a.meter;

enum Direction {
	LEFT, RIGHT;

	Direction oposit() {
		if (this == LEFT) {
			return RIGHT;
		} else {
			return LEFT;
		}
	}

	Slot neighbour(Slot s) {
		if (this == LEFT) {
			return s.left;
		} else {
			return s.right;
		}
	}
	
	public String toString() {
		if (this == LEFT) {
			return "<";
		} else {
			return ">";
		}
	}
}