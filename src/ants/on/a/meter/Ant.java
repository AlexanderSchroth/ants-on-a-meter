package ants.on.a.meter;

class Ant {

	Direction direction;
	Slot slot;
	NextAction nextAction;

	public Ant(Direction direction) {
		this.direction = direction;
	}

	void prepareNextMove() {
		if (this.slot != null) {
			this.nextAction = nextAction(direction.neighbour(slot));
		}
	}

	private NextAction nextAction(Slot neighbour) {
		if (neighbour != null) {
			if (neighbour.isFreeForNextMove(this)) {
				return NextAction.MOVE;
			} else {
				return NextAction.TURN;
			}
		} else {
			return NextAction.JUMP;
		}
	}

	void move() {
		if (this.nextAction == null) {
			return;
		}
		if (this.nextAction == NextAction.JUMP) {
			this.slot.removeAnt(this);
			this.slot = null;
		} else if (this.nextAction == NextAction.MOVE) {
			Slot neighbour = this.direction.neighbour(slot);
			neighbour.placeAnt(this);
			this.slot.removeAnt(this);
			this.slot = neighbour;
		} else if (this.nextAction == NextAction.TURN) {
			this.direction = this.direction.oposit();
		}
		this.nextAction = null;
	}

	public String toString() {
		return direction.toString();
	}
	
	enum NextAction {
		JUMP, TURN, MOVE
	}
}