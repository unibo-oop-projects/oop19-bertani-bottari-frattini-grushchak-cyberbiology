package model.genome.factory;

import java.util.function.Function;

import model.genome.genes.ChangeDirectionGene;
import model.genome.genes.DigestMineralsGene;
import model.genome.genes.HorizontallyAligningGene;
import model.genome.genes.MineralsAbsorptionGene;
import model.genome.genes.MutationGene;
import model.genome.genes.PhotosynthesisGene;
import model.genome.genes.externals.EatAllGene;
import model.genome.genes.externals.GiveResourcesGene;
import model.genome.genes.externals.LookAheadGene;
import model.genome.genes.externals.ControlSpaceAroundGene;
import model.genome.genes.externals.DeathGene;
import model.genome.genes.externals.MovementGene;
import model.genome.genes.externals.ReproductionGene;
import model.genome.genes.externals.ShareEnergyGene;
import model.genome.genes.externals.ShareMineralsGene;
import model.properties.genes.GenesData;
import model.world.World;

/**
 * 
 * A simple instance of GenesFactory.
 *
 */
public class GenesFactoryImpl implements GenesFactory {
    private final Function<String, String> interpreter;
    private final World world;
    private final int worldHeight;
    private final int sunPenetration;
    private final int sunEnergy;
    private final int mutationRate;
    private final int mineralsAbsorption;
    private final int mineralsDepth;

    /**
     * @param genesData {@link GenesData} is a instance with the genes data utilized
     *                  for creating genes.
     */
    public GenesFactoryImpl(final GenesData genesData) {
        this.interpreter = a -> a;

        this.world = genesData.getWorld();
        this.worldHeight = this.world.getWorldHeight();
        this.sunPenetration = genesData.getSunPenetration();
        this.sunEnergy = genesData.getSunEnergy();
        this.mutationRate = genesData.getMutationRate();
        this.mineralsAbsorption = genesData.getMineralsAbsorption();
        this.mineralsDepth = genesData.getMineralsDepth();
    }

    @Override
    public final PhotosynthesisGene createPhotosynthesisGene() {
        return new PhotosynthesisGene(interpreter, worldHeight, sunPenetration, sunEnergy);
    }

    @Override
    public final MutationGene createMutationGene() {
        return new MutationGene(interpreter, mutationRate);
    }

    @Override
    public final DeathGene createDeathGene() {
        return new DeathGene(interpreter, world);
    }

    @Override
    public final MineralsAbsorptionGene createMineralsAbsorptionGene() {
        return new MineralsAbsorptionGene(interpreter, worldHeight, mineralsAbsorption, mineralsDepth);
    }

    @Override
    public final MovementGene createMovementGene() {
        return new MovementGene(interpreter, world);
    }

    @Override
    public final ChangeDirectionGene createChangeDirectionGene() {
        return new ChangeDirectionGene(interpreter);
    }

    @Override
    public final DigestMineralsGene createDigestMineralsGene() {
        return new DigestMineralsGene(interpreter);
    }

    @Override
    public final HorizontallyAligningGene createHorizontallyAligningGene() {
        return new HorizontallyAligningGene(interpreter);
    }

    @Override
    public final EatAllGene createEatAllGene() {
        return new EatAllGene(interpreter, world);
    }

    @Override
    public final ReproductionGene createReproductionGene() {
        return new ReproductionGene(interpreter, world, createMutationGene());
    }

    @Override
    public final LookAheadGene createLookAheadGene() {
        return new LookAheadGene(interpreter, world);
    }

    @Override
    public final ControlSpaceAroundGene createControlSpaceAroundGene() {
        return new ControlSpaceAroundGene(interpreter, world);
    }

    @Override
    public final ShareEnergyGene createShareEnergyGene() {
        return new ShareEnergyGene(interpreter, world);
    }

    @Override
    public final ShareMineralsGene createShareMineralsGene() {
        return new ShareMineralsGene(interpreter, world);
    }

    @Override
    public final GiveResourcesGene createGiveResourcesGene() {
        return new GiveResourcesGene(interpreter, world);
    }

}
