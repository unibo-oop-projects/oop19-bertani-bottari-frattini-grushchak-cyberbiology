package controller.initialization;

import data.DataProgramImpl;
import model.entity.cell.standard.prefabCell.CellCreatorImpl;
import model.genome.decryptor.GeneDecryptor;
import model.genome.decryptor.GeneDecryptorImpl;
import model.genome.factory.GenesFactoryImpl;
import model.genome.factory.GenesTableImpl;
import model.properties.cells.CellData;
import model.properties.cells.CellDataBuilderImpl;
import model.properties.defaultdata.CellsDefaultDataEnum;
import model.properties.genes.GenesData;
import model.properties.genes.GenesDataBuilderImpl;
import model.world.World;
import model.world.WorldImp;
import model.world.initialization.WorldInitialization;
import view.start.world.Start;

/**
 * 
 * Initialize and launch simulation.
 *
 */
public class SimulationInitializator {

    /**
     * build and lunch simulation.
     */
    public SimulationInitializator() {
        //create world
        final World world = new WorldImp(DataProgramImpl.getWorldWidth(), DataProgramImpl.getWorldHeight());
        //create the data needed for creating genes by GenesFactory
        final GenesData genesData = new GenesDataBuilderImpl(world)
                                .setSunEnergy(DataProgramImpl.getMaxLight())
                                .setSunPenetration(DataProgramImpl.getSunPenetration())
                                .setMineralsDepth(DataProgramImpl.getMineralDepth())
                                .build();

        //create a gene decryptor needed for creating CellData. 
        final GeneDecryptor decryptor = new GeneDecryptorImpl(
                CellsDefaultDataEnum.NUMBER_GENE_TYPES.getData().getDafaultValue().intValue(),
                new GenesTableImpl(new GenesFactoryImpl(genesData)));

        //create cell data needed for creating a first cell.
        final CellData cellData = new CellDataBuilderImpl(decryptor)
                                .setMaxAge(DataProgramImpl.getMaxAge())
                                .setGenomeSize(DataProgramImpl.getSizeGenoma())
                                .build();

        //initialize world with the first cells.
        new WorldInitialization(world, new CellCreatorImpl(cellData), DataProgramImpl.getModProg());
        //start simulation.
        new Thread(new Start(world)).start();
    }

}
