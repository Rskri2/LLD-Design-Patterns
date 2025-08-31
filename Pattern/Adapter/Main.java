package Pattern.Adapter;

import Pattern.Adapter.Adaptee.Machine;
import Pattern.Adapter.Adapter.Adapter;
import Pattern.Adapter.Adapter.WeightingMachineAdapter;

public class Main {
    public static void main(String[] args) {
        WeightingMachineAdapter weightingMachineAdapter = new Adapter(new Machine());
        System.out.println(weightingMachineAdapter.weightInKg());
    }
}
