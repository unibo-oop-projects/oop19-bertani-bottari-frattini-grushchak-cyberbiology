package model.entity.cell.standard.history;

import java.util.EnumMap;

import model.entity.cell.standard.obtainable.EnergyTypeEnum;

public class HistoryImpl implements HistoryManipulation {
    
    private final EnumMap<EnergyTypeEnum, Integer> energyMap = new EnumMap<EnergyTypeEnum, Integer>(EnergyTypeEnum.class);
    private int totalEnergy;
    
    @Override
    public int getTotalEnergyGained() {
        return this.totalEnergy;
    }

    @Override
    public int getSpecificEnergyGained(EnergyTypeEnum energyType) {
        return this.energyMap.get(energyType);
    }

    @Override
    public void addEnergy(int value, EnergyTypeEnum energyType) {
        this.totalEnergy+=value;
        this.energyMap.put(energyType, this.energyMap.get(energyType)+value);
    }

}
