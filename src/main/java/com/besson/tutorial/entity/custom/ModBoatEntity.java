package com.besson.tutorial.entity.custom;

import com.besson.tutorial.block.ModBlocks;
import com.besson.tutorial.entity.ModEntities;
import com.besson.tutorial.item.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.function.IntFunction;

public class ModBoatEntity extends Boat {
    private static final EntityDataAccessor<Integer> DATA_ID_TYPE = SynchedEntityData.defineId(ModBoatEntity.class, EntityDataSerializers.INT);
    public ModBoatEntity(EntityType<? extends Boat> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }
    
    public ModBoatEntity(Level level, double x, double y, double z) {
        this(ModEntities.MOD_BOAT.get(), level);
        this.setPos(x, y, z);
        this.xo = x;
        this.yo = y;
        this.zo = z;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_ID_TYPE, Type.ICE_ETHER.ordinal());
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag pCompound) {
        ModBoatEntity.Type type = getModVariant();
        pCompound.putString("Type", type.getSerializedName());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag pCompound) {
        if (pCompound.contains("Type", 8)) {
            this.setModVariant(ModBoatEntity.Type.byName(pCompound.getString("Type")));
        }
    }
    
    public ModBoatEntity.Type getModVariant() {
        return ModBoatEntity.Type.byId(this.entityData.get(DATA_ID_TYPE));
    }
    
    public void setModVariant(ModBoatEntity.Type type) {
        this.entityData.set(DATA_ID_TYPE, type.ordinal());
    }

    @Override
    public Item getDropItem() {
        switch (getModVariant()) {
            case ICE_ETHER -> ModItems.ICE_ETHER_BOAT.get();
        }
        return super.getDropItem();
    }

    public enum Type implements StringRepresentable {
        ICE_ETHER(ModBlocks.ICE_ETHER_PLANKS.get(), "ice_ether");
        
        private final String name;
        private final Block planks;
        public static final StringRepresentable.EnumCodec<ModBoatEntity.Type> CODEC = StringRepresentable.fromEnum(ModBoatEntity.Type::values);
        public static final IntFunction<Type> BY_ID = ByIdMap.continuous(Enum::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
        
        private Type(Block planks, String name) {
            this.name = name;
            this.planks = planks;
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }

        public String getName() {
            return name;
        }

        public Block getPlanks() {
            return planks;
        }

        @Override
        public String toString() {
            return this.name;
        }
        
        public static ModBoatEntity.Type byId(int id) {
            return BY_ID.apply(id);
        }
        
        public static ModBoatEntity.Type byName(String name) {
            return CODEC.byName(name, ICE_ETHER);
        }
    }
}
