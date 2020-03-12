package controller;

import model.entity.cell.standard.CellStandardBuilder;
import model.entity.cell.standard.CellStandardBuilderImpl;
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
import view.start.world.Start;

public class TempSimulationController {
    
    public TempSimulationController() {
        World world = new WorldImp(WorldDefaultDataEnum.WORLD_WIDTH.getData().getDafaultValue(),
                                   WorldDefaultDataEnum.WORLD_HEIGHT.getData().getDafaultValue());
        GenesDataBuilder genesDataBuilder = new GenesDataBuilderImpl(world);
        GenesData genesData = genesDataBuilder.build();
        GenesFactory genesFactory = new GenesFactoryImpl(genesData);
        GenesTable genesTable = new GenesTableImpl(genesFactory);
        
        GeneDecryptor decryptor = new GeneDecryptorImpl(CellsDefaultDataEnum.NUMBER_GENE_TYPES.getData().getDafaultValue(),
                                                        genesTable);
        CellDataBuilder cellDataBuilder = new CellDataBuilderImpl(decryptor, genesTable);
        CellData cellData = cellDataBuilder.build();
        
        
        new Thread(new Start(/*world*/)).start();
        
    }

}
