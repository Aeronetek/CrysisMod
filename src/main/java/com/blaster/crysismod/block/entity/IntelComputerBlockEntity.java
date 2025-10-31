package com.blaster.crysismod.block.entity;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.custom.IntelComputerBlock;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.living.Soldier;
import com.blaster.crysismod.inventory.intel_computer.IntelComputerMenu;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.PrintIntelC2SPacket;
import com.blaster.crysismod.networking.packet.C2S.SetDownloadingC2SPacket;
import com.blaster.crysismod.networking.packet.S2C.ComputerSyncHandelingSoldierS2CPacket;
import com.blaster.crysismod.networking.packet.S2C.TrySetComputerS2CPacket;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class IntelComputerBlockEntity extends BlockEntity implements MenuProvider {

    public static float SOLDIER_SEARCH_RADIUS = 25;
    public static int MAX_NECCESARY_SOLDIER_COUNT = 10;
    public static final float CANCELATION_DISTANCE = 1.5f;
    public static final float CANCELATION_DISTANCE_SQUARED = CANCELATION_DISTANCE*CANCELATION_DISTANCE;
    public static final float CANCELATION_SPEED = 10;
    public static final float SOLDIER_ANIMATION_TO_POS_LENGTH_SECONDS = 1;
	
    public final float maxProgress;
    public final float maxCancelationProgress;
       
    private float progress;
    private float cancelationProgress;
    private Random random = new Random();
    
    // Honestly, I am not sure if I need all these things.
    // some of it is necessary, probably, but I got it from a Tutorial so:
    // TODO: Look into this stuff \/
    private LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();
    public final ItemStackHandler itemHandler = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };
    public final ContainerData data;

    // Although this is bad practice in a serious project such as a Game Engine,
    // in Minecraft, hard-coded interaction like this is the norm.
    // So in my mod I embraced this design pattern for this particular feature of Soldiers trying to stop the download
    // It is important to note that these soldiers only live on the Server and will be null on the Client
    private ArrayList<Soldier> soldiersStoppingDownload = new ArrayList<>();
    private Soldier intrepidHeroSoldier = null;
    private LivingEntity target = null;

    public IntelComputerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.INTEL_COMPUTER.get(), pos, state);
        this.maxProgress = 1500;
        this.maxCancelationProgress = 100;
        this.data = new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> 0;
                    case 1 -> 0;
                    default -> throw new IllegalStateException("Unexpected value: " + index);
                };
            }

            @Override
            public void set(int index, int value) {
                switch (index) {
                    case 0 -> CrysisMod.LOGGER.debug("Jokes On You!");
                    case 1 -> CrysisMod.LOGGER.debug("Jokes On You");
                    default -> throw new IllegalStateException("Unexpected value: " + index);
                }
                ;

            }

            @Override
            public int getCount() {
                return 2;
            }
        };
    }

    public static void tick(Level level, BlockPos pos, BlockState state, IntelComputerBlockEntity entity) {
        if (state.getBlock() instanceof IntelComputerBlock block) {
            if (block.isDownLoading(state)) {
            	entity.downloadTick(level, pos, state, block);
            }
        }
    }
    
    private void downloadTick(Level level, BlockPos pos, BlockState state, IntelComputerBlock block) {
    	if ((this.intrepidHeroSoldier == null || this.intrepidHeroSoldier.isRemoved()) && !this.level.isClientSide()) {
    		this.setHandelingSoldier(this.getRandomSoldier());
    		return;
    	}
    	 // see if we are the closest downloading computer to each client, so that we may display a loading bar
    	if (!level.isClientSide && this.progress % 5 == 0 )
            Messages.sendToClients(new TrySetComputerS2CPacket(pos));
    	
    	Vec3 location = this.worldPosition.getCenter();
    	// tick the download progress.
    	if (!this.isComplete()) {
        	this.progress++;
        }
        if (level.isClientSide) {
             if (this.isComplete()) {
            	// else we stop downloading
                Messages.sendToServer(new SetDownloadingC2SPacket(pos, false));
                Messages.sendToServer(new PrintIntelC2SPacket(this.itemHandler, pos));
                this.setProgress(0);
            }
            // animate the screen of the computer
            if (this.getProgress() % 20 == 0 && !(this.getProgress() % 40 == 0)) {
                block.setDownloadDisplayIndex(level, pos, 2);
            } else if (this.getProgress() % 40 == 0) {
                block.setDownloadDisplayIndex(level, pos, 1);
            }
        } else {
        	// Maliciously, and deviously mind control the soldiers to the demise of the Player
        	this.intrepidHeroSoldier.getMoveControl().setWantedPosition(this.worldPosition.getX(), this.worldPosition.getY(), this.worldPosition.getZ(), 1.5);
        	this.intrepidHeroSoldier.getLookControl().setLookAt(location);
        }
        if (this.intrepidHeroSoldier != null && !this.intrepidHeroSoldier.isRemoved()) {
	        if (location.distanceToSqr(this.intrepidHeroSoldier.getPosition(1)) < CANCELATION_DISTANCE_SQUARED) {
	        	this.cancelationProgress += CANCELATION_SPEED * CrysisMod.getDelta();
	        	if (!intrepidHeroSoldier.isStoppingDownload())
	        		intrepidHeroSoldier.setStoppingDownload(true);
	        	
	        	positionPawnOfEvil();
	        	
	    		if (cancelationProgress >= maxCancelationProgress) {
	    			intrepidHeroSoldier.setStoppingDownload(false);
	    			block.setDownloading(level, pos, false);
	    		}
			} else if (this.cancelationProgress > 0){
				this.cancelationProgress--;
			}
        }
    }
    
    public void positionPawnOfEvil() {
    	Direction directionTheBlockIsFacing = getBlockState().getValue(IntelComputerBlock.FACING);
    	float requieredRotationToFaceThisBlock = directionTheBlockIsFacing.toYRot();
    	Vec3 standHere = Vec3.atBottomCenterOf(
				this.worldPosition.relative(directionTheBlockIsFacing)
			);

	    intrepidHeroSoldier.setPos(standHere);
	    intrepidHeroSoldier.setYRot(requieredRotationToFaceThisBlock);
	    intrepidHeroSoldier.setYHeadRot(requieredRotationToFaceThisBlock + 180);
	    intrepidHeroSoldier.setYBodyRot(intrepidHeroSoldier.getYHeadRot());
    }
    
    public Soldier getRandomSoldier() {
    	this.removeDeadSoldiers();
    	if (!level.isClientSide()) {
	    	if (soldiersStoppingDownload.size() <= 0) {
	    		this.deployMindlessDrones();
	    	}
	    	if (soldiersStoppingDownload.size() > 0) {
	    		Soldier choice = null; {
	    			double minSquareDistance = Float.POSITIVE_INFINITY;
		    		Vec3 location = this.worldPosition.getCenter();
		    		for (Soldier soldier : soldiersStoppingDownload) {
		    			double distanceSquared = location.distanceToSqr(soldier.getPosition(1));
		    			if (distanceSquared < minSquareDistance) {
		    				choice = soldier;
		    				minSquareDistance = distanceSquared;
		    			}
		    		}
	    		}
	    		if (choice == null) {
	    			choice = soldiersStoppingDownload.get(0);
	    		}
	    		
	    		Messages.sendToClients(new ComputerSyncHandelingSoldierS2CPacket(choice, this));
	    		
	    		return choice;
	    	}
    	}
    	return null;
    }

    @SuppressWarnings("deprecation")
	public void deployMindlessDrones() {
    	List<Soldier> nearbySoldiers = level.getEntitiesOfClass(Soldier.class, this.getBlockState().getCollisionShape(level, this.worldPosition).bounds().move(worldPosition).inflate(SOLDIER_SEARCH_RADIUS));
    	soldiersStoppingDownload.addAll(nearbySoldiers);
        BlockPos pos = findRandomSpawnPos(0, 20);
        if (pos == null)
            return;
        for (int i = nearbySoldiers.size(); i < MAX_NECCESARY_SOLDIER_COUNT; i++) {
            Soldier soldier = new Soldier(ModEntityTypes.SOLDIER.get(), level);
            soldier.setPos(pos.getCenter().add(random.nextInt(-8, 8), 0, random.nextInt(-8, 8)));
            soldier.getMoveControl().setWantedPosition(this.worldPosition.getX(), this.worldPosition.getY(), this.worldPosition.getZ(), 1.0f);
            soldier.setTarget(target);
            soldier.finalizeSpawn((ServerLevelAccessor) level, level.getCurrentDifficultyAt(worldPosition), MobSpawnType.TRIGGERED, (SpawnGroupData) null, new CompoundTag());
            level.addFreshEntity(soldier);
            soldiersStoppingDownload.add(soldier);
        }
	}

    @javax.annotation.Nullable
    private BlockPos findRandomSpawnPos(int pOffsetMultiplier, int pMaxTry) {
        int i = pOffsetMultiplier == 0 ? 2 : 2 - pOffsetMultiplier;
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

        if (this.level != null)
            for(int i1 = 0; i1 < pMaxTry; ++i1) {
                float f = this.level.random.nextFloat() * ((float)Math.PI * 2F);
                int j = this.worldPosition.getX() + Mth.floor(Mth.cos(f) * 32.0F * (float)i) + this.level.random.nextInt(5);
                int l = this.worldPosition.getZ() + Mth.floor(Mth.sin(f) * 32.0F * (float)i) + this.level.random.nextInt(5);
                int k = this.level.getHeight(Heightmap.Types.WORLD_SURFACE, j, l);
                blockpos$mutableblockpos.set(j, k, l);
                if (this.level instanceof ServerLevel serverLevel) {
                    int j1 = 10;
                    if (this.level.hasChunksAt(blockpos$mutableblockpos.getX() - 10, blockpos$mutableblockpos.getZ() - 10, blockpos$mutableblockpos.getX() + 10, blockpos$mutableblockpos.getZ() + 10) && serverLevel.isPositionEntityTicking(blockpos$mutableblockpos) && (NaturalSpawner.isSpawnPositionOk(SpawnPlacements.Type.ON_GROUND, this.level, blockpos$mutableblockpos, EntityType.RAVAGER) || this.level.getBlockState(blockpos$mutableblockpos.below()).is(Blocks.SNOW) && this.level.getBlockState(blockpos$mutableblockpos).isAir())) {
                        return blockpos$mutableblockpos;
                    }
                }
            }
        return null;
    }


    private void removeDeadSoldiers() {
		for (int i = 0; i < soldiersStoppingDownload.size(); i++) {
			if (soldiersStoppingDownload.get(i) == null || soldiersStoppingDownload.get(i).isDeadOrDying()) {
				soldiersStoppingDownload.remove(i);
				i--;
			}
		}
	}

	public void onDownloadComplete() {
		setProgress(0);
		this.cancelationProgress = 0;
    	this.soldiersStoppingDownload.clear();
    	this.intrepidHeroSoldier = null;
	}
    
    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) {
            return lazyItemHandler.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        lazyItemHandler.invalidate();
    }

    @Override
    public void onLoad() {
        super.onLoad();
        lazyItemHandler = LazyOptional.of(() -> itemHandler);
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        nbt.put("inventory", itemHandler.serializeNBT());
        nbt.putFloat("progress", this.getProgress());

        super.saveAdditional(nbt);
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        itemHandler.deserializeNBT(nbt.getCompound("inventory"));
        setProgress(nbt.getFloat("progress"));
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }

        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.intel_computer");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new IntelComputerMenu(id, inventory, this, this.data);
    }

    private boolean isComplete() {
        return (getProgress() >= maxProgress);
    }

    public float getProgress() {
        if (level != null && level.getBlockState(worldPosition).getBlock() instanceof IntelComputerBlock)
            return progress;
        return 0;
    }

    public void setProgress(float value) {
        if (level != null)
        	progress = value;
    }
    public LivingEntity getTarget() {
    	return target;
    }
    public void setTarget(LivingEntity target) {
    	this.target = target;
    }
    public float getCancelationProgress() {
    	return cancelationProgress;
    }
    public void setHandelingSoldier(Soldier soldier){
    	this.intrepidHeroSoldier = soldier;
    }

}
