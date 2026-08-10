package com.besson.tutorial.renderer;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.entity.custom.ModBoatEntity;
import com.besson.tutorial.entity.custom.ModChestBoatEntity;
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.util.Pair;
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.ListModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Boat;

import java.util.Map;
import java.util.stream.Stream;

public class ModBoatRenderer extends BoatRenderer {
    private final Map<ModBoatEntity.Type, Pair<ResourceLocation, ListModel<Boat>>> boatResources;
    public ModBoatRenderer(EntityRendererProvider.Context pContext, boolean pChestBoat) {
        super(pContext, pChestBoat);
        this.boatResources = Stream.of(ModBoatEntity.Type.values()).collect(ImmutableMap.toImmutableMap((type) -> type,
                (type) -> Pair.of(ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, getTextureLocation(type, pChestBoat)),
                        createBoatModel(pContext, type, pChestBoat))));
    }
    
    public Pair<ResourceLocation, ListModel<Boat>> getModelWithLocation(Boat boat) {
        if (boat instanceof ModBoatEntity modBoat) {
            return this.boatResources.get(modBoat.getModVariant());
        } else if (boat instanceof ModChestBoatEntity modChestBoat) {
            return this.boatResources.get(modChestBoat.getModVariant());
        } else {
            return null;
        }
    }
    private static String getTextureLocation(ModBoatEntity.Type type, boolean chestBoat) {
        return chestBoat ? "textures/entity/chest_boat/" + type.getName() + ".png" : "textures/entity/boat/" + type.getName() + ".png";
    }
    
    private ListModel<Boat> createBoatModel(EntityRendererProvider.Context context, ModBoatEntity.Type type, boolean chestBoat) {
        ModelLayerLocation modelLayerLocation = chestBoat ? createChestBoat(type) : createBoat(type);
        ModelPart modelPart = context.bakeLayer(modelLayerLocation);
        return chestBoat ? new ChestBoatModel(modelPart) : new BoatModel(modelPart);
    }
    
    private static ModelLayerLocation createBoat(ModBoatEntity.Type type) {
        return createLocation("boat/" + type.getName(), "main");
    }
    
    private static ModelLayerLocation createChestBoat(ModBoatEntity.Type type) {
        return createLocation("chest_boat/" + type.getName(), "main");
    }
    
    private static ModelLayerLocation createLocation(String path, String model) {
        return new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, path), model);
    }
}
