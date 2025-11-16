package ants.on.a.meter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Meter {

	List<Slot> slots;
	List<Ant> ants;


	Meter(int slotCount) {
		ants = new ArrayList<>();
		slots = new ArrayList<>();
		
		Slot first = new Slot();
		slots.add(first);

		for (int i = 0; i < slotCount - 2; i++) {
			slots.add(new Slot());
		}

		Slot last = new Slot();
		slots.add(last);

		for (int i = 1; i < slotCount - 1; i++) {
			Slot s = slots.get(i);
			if (i == 1) {
				first.right(s);
				s.left(first);
				Slot right = slots.get(i + 1);
				s.right(right);
			} else if (i == slotCount - 2) {
				Slot left = slots.get(i - 1);
				s.right(last);
				s.left(left);
				last.left(s);
			} else {
				Slot left = slots.get(i - 1);
				Slot right = slots.get(i + 1);
				s.right(right);
				s.left(left);
			}
		}
	}

	public boolean allAntsDrop() {
		return slots.stream().filter(s -> s.hasAnt()).findFirst().isEmpty();
	}

	public void tick() {
		ants.stream().forEach(Ant::prepareNextMove);
		ants.stream().forEach(Ant::move);
	}

	void placeAnt(int slotIndex, Ant ant) {
		Slot slot = slots.get(slotIndex);
		placeAnt(slot, ant);
	}
	
	void placeAnt(Slot slot, Ant ant) {
		slot.placeAnt(ant);
		ant.slot = slot;
		this.ants.add(ant);
	}

	void moveAnts() {
		ants.forEach(Ant::move);
	}
	
	void randomlyPlaceAnts(List<Ant> ants) {
		ants.forEach(ant -> placeAnt(aEmptyRandomSlot(), ant));
	}

	Slot aRandomSlot() {
		return slots.get(randomSlotIndex());
	}
	
	private int randomSlotIndex() {
		return new Random().nextInt(slots.size());
	}

	Slot aEmptyRandomSlot() {
		Slot s;
		while ((s = aRandomSlot()).hasAnt());
		return s;
	}

	public String toString() {
		StringBuffer sb = new StringBuffer();
		slots.stream().forEach(slot -> sb.append(slot));
		return sb.toString();
	}
}