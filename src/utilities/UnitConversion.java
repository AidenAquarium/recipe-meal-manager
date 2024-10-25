package utilities;

public class UnitConversion {

	public double convert(Unit startUnit, double startAmount, Unit endUnit) {
		return (startAmount * startUnit.getAmountofBase()) / endUnit.getAmountofBase();
	}
}


