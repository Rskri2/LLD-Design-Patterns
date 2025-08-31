package Pattern.Adapter.Adapter;


import Pattern.Adapter.Adaptee.Machine;
import Pattern.Adapter.Adaptee.WeightingMachine;

public class Adapter implements WeightingMachineAdapter {
    WeightingMachine weightingMachine;
    public Adapter(WeightingMachine weightingMachine){
        this.weightingMachine = weightingMachine;
    }
    @Override
    public double weightInKg() {
           double weight = weightingMachine.measureWeightInPounds();
           return weight * 40;
    }
}
