package Question1;


/**
 * Write a description of class Wheat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Wheat extends Crop {

public Wheat(double landArea) {
super("Wheat", "Winter", landArea);
}

@Override
public double calculateYield() {
return landArea * 2.5;
}

@Override
public double calculateWaterRequirement() {
return landArea * 800;
}
}
