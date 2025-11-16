package ants.on.a.meter;

class Slot {
	private Ant ant;

	Slot right;
	Slot left;

	public void right(Slot next) {
		this.right = next;
	}

	public boolean isFreeForNextMove(Ant ant) {
		if (hasAnt()) {
			if (this.ant.direction == ant.direction) {
				return true;
			} else {
				return false;
			}
		} else {
			return true;
		}
	}

	boolean hasLeft() {
		return this.left != null;
	}

	boolean hasRight() {
		return this.right != null;
	}

	public void left(Slot left) {
		this.left = left;
	}

	public boolean hasAnt() {
		return ant != null;
	}

	public boolean isEmpty() {
		return ant == null;
	}

	void placeAnt(Ant a) {
		this.ant = a;
	}

	void removeAnt(Ant ant) {
		if (this.ant == ant) {
			this.ant = null;
		}
	}

	public String toString() {
		if (ant == null) {
			return "_";

		} else {
			return ant.toString();
		}
	}
}