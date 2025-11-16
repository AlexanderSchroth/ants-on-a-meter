package ants.on.a.meter;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

public class Simulator {

	Ant randomDirectionAnt() {
		int nextInt = new Random().nextInt(Direction.values().length);
		return new Ant(Direction.values()[nextInt]);

	}

	List<Ant> oneHunderetAntsInRandomDirections() {
		return IntStream.range(0, 100).mapToObj(n -> randomDirectionAnt()).toList();
	}

	Meter randomMeter() {
		List<Ant> ants = oneHunderetAntsInRandomDirections();
		Meter meter = new Meter(1000);
		meter.randomlyPlaceAnts(ants);
		return meter;
	}

	Meter twoAntsThatMustGoFromLeftToRight() {
		Meter meter = new Meter(1000);
		meter.placeAnt(0, new Ant(Direction.RIGHT));
		meter.placeAnt(1, new Ant(Direction.RIGHT));
		return meter;
	}

	Meter twoAntsCrossing() {
		Meter meter = new Meter(1000);
		meter.placeAnt(0, new Ant(Direction.RIGHT));
		meter.placeAnt(999, new Ant(Direction.LEFT));
		return meter;
	}

	void run() {
		Meter meter = randomMeter();
		System.out.println(meter);
		for (int i = 0; i < 1100; i++) {
			meter.tick();
			System.out.println(meter);
			if (meter.allAntsDrop()) {
				System.out.println(i);
				break;
			}
		}
	}

	public static void main(String[] args) {
		new Simulator().run();
	}

}
