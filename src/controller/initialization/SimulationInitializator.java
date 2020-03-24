package controller;

import data.DataProgramImpl;
import model.entity.cell.Cell;
import model.entity.cell.standard.prefabCell.CellCreatorImpl;
import model.genome.decryptor.GeneDecryptor;
import model.genome.decryptor.GeneDecryptorImpl;
import model.genome.factory.GenesFactory;
import model.genome.factory.GenesFactoryImpl;
import model.genome.factory.GenesTable;
import model.genome.factory.GenesTableImpl;
import model.properties.cells.CellData;
import model.properties.cells.CellDataBuilder;
import model.properties.cells.CellDataBuilderImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.genes.GenesData;
import model.properties.genes.GenesDataBuilder;
import model.properties.genes.GenesDataBuilderImpl;
import model.world.World;
import model.world.WorldImp;
import view.start.world.Start;

public class TempSimulationController {

    public TempSimulationController() {
        World world = new WorldImp(DataProgramImpl.getWorldWidth(), DataProgramImpl.getWorldHeight());
        GenesDataBuilder genesDataBuilder = new GenesDataBuilderImpl(world);
        GenesData genesData = genesDataBuilder.build();
        GenesFactory genesFactory = new GenesFactoryImpl(genesData);
        GenesTable genesTable = new GenesTableImpl(genesFactory);

        GeneDecryptor decryptor = new GeneDecryptorImpl(
                CellsDefaultDataEnum.NUMBER_GENE_TYPES.getData().getDafaultValue().intValue(),
                genesTable);

        CellDataBuilder cellDataBuilder = new CellDataBuilderImpl(decryptor, genesTable);
        System.out.print("-2");
        CellData cellData = cellDataBuilder.build();

        Cell cell = new CellCreatorImpl(cellData).newAllPhotosyntesisCell(world.getWorldWidth() / 2, world.getWorldHeight() / 4);

        world.putCell(cell.getX(), cell.getY(), cell);
        new Thread(new Start(world)).start();
    }

}
