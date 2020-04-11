package model.color.filter;

import static org.junit.Assert.assertEquals;

import java.awt.Color;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import controller.StartingMode;
import controller.file.data.input.DataProgramUtils;
import controller.file.data.input.FileSet;
import controller.file.data.input.FileSetImpl;
import model.entity.cell.Cell;
import model.entity.cell.cellDead.CellDeadImpl;
import model.entity.cell.standard.CellStandard;
import model.entity.cell.standard.CellStandardImpl;
import model.entity.stone.Stone;
import model.square.Square;
import model.square.SquareImp;

class TestColorFilter {

    @Test
    void test() {
        FileSet f = new FileSetImpl();
        f.addtoFile(100, 100, 1, 100, 1, 1, 1, 0, StartingMode.SINGLE_PHOTOSYNTHESIS_CELL, 0, 0, 0);

        Filter ageFilter = new AgeFilter();
        Filter energyFilter = new EnergyFilter();
        Filter nutritionFilter = new NutritionFilter();

        //Test whit SQUARE EMPTY
        Square squareEmpty = new SquareImp(Optional.empty());
        assertEquals(ColorProgram.BACKGROUND_COLOR.getColor(), ageFilter.getColor(squareEmpty.getEntity()));
        assertEquals(ColorProgram.BACKGROUND_COLOR.getColor(), energyFilter.getColor(squareEmpty.getEntity()));
        assertEquals(ColorProgram.BACKGROUND_COLOR.getColor(), nutritionFilter.getColor(squareEmpty.getEntity()));

        //Test whit STONE
        Square squareStone = new SquareImp(Optional.of(new Stone(0, 0)));
        assertEquals(ColorProgram.STONE_COLOR.getColor(), ageFilter.getColor(squareStone.getEntity()));
        assertEquals(ColorProgram.STONE_COLOR.getColor(), energyFilter.getColor(squareStone.getEntity()));
        assertEquals(ColorProgram.STONE_COLOR.getColor(), nutritionFilter.getColor(squareStone.getEntity()));

        //Test whit CELL DEAD
        Square squareCellDead = new SquareImp(Optional.of(new CellDeadImpl(0, 0)));
        assertEquals(ColorProgram.CELL_DEATH_COLOR.getColor(), ageFilter.getColor(squareCellDead.getEntity()));
        assertEquals(ColorProgram.CELL_DEATH_COLOR.getColor(), energyFilter.getColor(squareCellDead.getEntity()));
        assertEquals(ColorProgram.CELL_DEATH_COLOR.getColor(), nutritionFilter.getColor(squareCellDead.getEntity()));

    }

}
