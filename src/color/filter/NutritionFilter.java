package color.filter;

import java.awt.Color;

import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.obtainable.EnergyTypeEnum;
import model.properties.defaultdata.ViewDefaultDataEnum;

/**
 * Calculates the color of a standard cell based on the type of nutrition,
 * in percentage, which the cell has exploited since it was born.
 * 
 */
public class NutritionFilter extends FilterImpl implements Filter {

    private static final int MAX_RANGE_COLOR = ViewDefaultDataEnum.COLOR_RGB_RANGE.getData().getMaximumValue().intValue();
    private int red;
    private int green;
    private int blue;

    /**
     * Calculates the color of the past STANDARD_CELL as a parameter based on the nutrition during the life of the cell.
     * In phase to the percentage nourishment the cell will assume colors tending:
     * RED COLORS-> NOURISHMENT FROM OTHER CELLS
     * GREEN COLORS-> PHOTOSYNTHETIC NOURISHMENT
     * BLUE COLORS-> MINERAL NOURISHMENT
     * @param cellstandard cell whose color you want to know the color
     * @return cell color 
     * 
     */
    @Override
    protected final Color getCellStandardColor(final CellStandard cellstandard) {
        setValue(cellstandard);
        Color c = new Color(red, green, blue);
        return c;
    }

    private void setValue(final CellStandard cellstandard) {
        int r = cellstandard.getSpecificEnergyGained(EnergyTypeEnum.ALTRUISM) + cellstandard.getSpecificEnergyGained(EnergyTypeEnum.EATING);
        int g = cellstandard.getSpecificEnergyGained(EnergyTypeEnum.PHOTOSYNTHESIS);
        int b = cellstandard.getSpecificEnergyGained(EnergyTypeEnum.CONVERTING_MINERAL);
        int energyTot = r + g + b;
        if(energyTot == 0) {
            red = MAX_RANGE_COLOR;
            green = MAX_RANGE_COLOR;
            blue = MAX_RANGE_COLOR;
        } else {
            red = getValue(r, energyTot);
            green = getValue(g, energyTot);
            blue = getValue(b, energyTot);
        }
    }

    private int getValue(final int val, final int energyTot) {
        return val * MAX_RANGE_COLOR / energyTot;
    }
}
