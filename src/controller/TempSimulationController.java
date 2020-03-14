package controller;

import model.direction.DirectionDecryptor;
import model.entity.cell.Cell;
import model.entity.cell.standard.CellStandardBuilder;
import model.entity.cell.standard.CellStandardBuilderImpl;
import model.entity.cell.standard.FirstCellImpl;
import model.genome.decryptor.GeneDecryptor;
import model.genome.decryptor.GeneDecryptorImpl;
import model.genome.factory.GenesEnum;
import model.genome.factory.GenesFactory;
import model.genome.factory.GenesFactoryImpl;
import model.genome.factory.GenesTable;
import model.genome.factory.GenesTableImpl;
import model.properties.cells.CellData;
import model.properties.cells.CellDataBuilder;
import model.properties.cells.CellDataBuilderImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.defaultdata.DefaultDataEnum;
import model.properties.defaultdata.WorldDefaultDataEnum;
import model.properties.genes.GenesData;
import model.properties.genes.GenesDataBuilder;
import model.properties.genes.GenesDataBuilderImpl;
import model.world.World;
import model.world.WorldImp;
import view.clock.ControlClockImpl;
import view.start.world.ApplicationFrame;
import view.start.world.ApplicationFrameImpl;
import view.start.world.Start;

public class TempSimulationController {
    
    public TempSimulationController() {
        System.out.print("-9");
        World world = new WorldImp(WorldDefaultDataEnum.WORLD_WIDTH.getData().getDafaultValue(),
                                   WorldDefaultDataEnum.WORLD_HEIGHT.getData().getDafaultValue());
        System.out.print("-8");
        GenesDataBuilder genesDataBuilder = new GenesDataBuilderImpl(world);
        System.out.print("-7");
        GenesData genesData = genesDataBuilder.build();
        System.out.print("-6");
        GenesFactory genesFactory = new GenesFactoryImpl(genesData);
        System.out.print("-5");
        GenesTable genesTable = new GenesTableImpl(genesFactory);
        System.out.print("-4");
        GeneDecryptor decryptor = new GeneDecryptorImpl(CellsDefaultDataEnum.NUMBER_GENE_TYPES.getData().getDafaultValue(),
                                                        genesTable);
        System.out.print("-3");
        CellDataBuilder cellDataBuilder = new CellDataBuilderImpl(decryptor, genesTable);
        System.out.print("-2");
        CellData cellData = cellDataBuilder.build();
        System.out.print("-1");
        Cell cell = new FirstCellImpl().build(world.getWorldWidth()/2, world.getWorldHeight()/3, cellData);
        System.out.print("0");
        world.putCell(cell.getX(), cell.getY(), cell, DirectionDecryptor.getDirection(4));

        System.out.print("1");
        Thread t = new Thread(new Start(world));
        System.out.print("2");
        t.start();
        new TurnOver().start(world);
        System.out.print("3");
    }

}
