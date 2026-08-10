package com.besson.tutorial.item;

import com.besson.tutorial.TutorialMod;
import com.besson.tutorial.block.ModBlocks;
import com.besson.tutorial.entity.custom.ModBoatEntity;
import com.besson.tutorial.fluid.ModFluids;
import com.besson.tutorial.item.custom.*;
import com.besson.tutorial.sound.ModSounds;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TutorialMod.MOD_ID);

    public static final RegistryObject<Item> ICE_ETHER =
            ITEMS.register("ice_ether", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_ICE_ETHER =
            ITEMS.register("raw_ice_ether", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CARDBOARD =
            ITEMS.register("material/cardboard", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CORN =
            ITEMS.register("corn", () -> new ItemNameBlockItem(ModBlocks.CORN_CROP.get(), new Item.Properties().food(ModFoods.CORN)));
    public static final RegistryObject<Item> STRAWBERRY =
            ITEMS.register("strawberry", () -> new Item(new Item.Properties().food(ModFoods.STRAWBERRY)));
    public static final RegistryObject<Item> CHEESE =
            ITEMS.register("cheese", () -> new Item(new Item.Properties().food(ModFoods.CHEESE)));

    public static final RegistryObject<Item> ANTHRACITE =
            ITEMS.register("anthracite", () -> new ModFuelItem(new Item.Properties(), 1600));

    public static final RegistryObject<Item> PROSPECTOR =
            ITEMS.register("prospector", () -> new ProspectorItem(new Item.Properties().durability(127)));

    public static final RegistryObject<Item> FIRE_ETHER =
            ITEMS.register("fire_ether", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_SWORD = ITEMS.register("fire_ether_sword",
            () -> new SwordItem(ModToolTiers.FIRE_ETHER, 2, 3, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_PICKAXE = ITEMS.register("fire_ether_pickaxe",
            () -> new PickaxeItem(ModToolTiers.FIRE_ETHER, 1, 2, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_SHOVEL = ITEMS.register("fire_ether_shovel",
            () -> new ShovelItem(ModToolTiers.FIRE_ETHER, 2, 3, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_AXE = ITEMS.register("fire_ether_axe",
            () -> new AxeItem(ModToolTiers.FIRE_ETHER, 2, 3, new Item.Properties()));
    public static final RegistryObject<Item> FIRE_ETHER_HOE = ITEMS.register("fire_ether_hoe",
            () -> new HoeItem(ModToolTiers.FIRE_ETHER, 2, 3, new Item.Properties()));

    public static final RegistryObject<Item> PICKAXE_AXE_ITEM = ITEMS.register("pickaxe_axe_item",
            () -> new PickaxeAxeItem(ModToolTiers.FIRE_ETHER, 6.0F, -2.8F, new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> ICE_ETHER_HELMET = ITEMS.register("ice_ether_helmet",
            () -> new CustomArmorItem(ModArmorMaterials.ICE_ETHER, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> ICE_ETHER_CHESTPLATE = ITEMS.register("ice_ether_chestplate",
            () -> new ArmorItem(ModArmorMaterials.ICE_ETHER, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> ICE_ETHER_LEGGINGS = ITEMS.register("ice_ether_leggings",
            () -> new ArmorItem(ModArmorMaterials.ICE_ETHER, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> ICE_ETHER_BOOTS = ITEMS.register("ice_ether_boots",
            () -> new ArmorItem(ModArmorMaterials.ICE_ETHER, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> STRAWBERRY_SEEDS = ITEMS.register("strawberry_seeds",
            () -> new ItemNameBlockItem(ModBlocks.STRAWBERRY_CROP.get(), new Item.Properties()));

    public static final RegistryObject<Item> BASEBALL_BAT = ITEMS.register("baseball_bat",
            () -> new Item(new Item.Properties()));
    
    public static final RegistryObject<Item> SEWAGE_BUCKET = ITEMS.register("sewage_bucket",
            () -> new BucketItem(ModFluids.STILL_SEWAGE, new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> ICE_ETHER_SIGN = ITEMS.register("ice_ether_sign",
            () -> new SignItem(new Item.Properties().stacksTo(16), ModBlocks.ICE_ETHER_SIGN.get(), ModBlocks.ICE_ETHER_WALL_SIGN.get()));
    public static final RegistryObject<Item> ICE_ETHER_HANGING_SIGN = ITEMS.register("ice_ether_hanging_sign",
            () -> new HangingSignItem(ModBlocks.ICE_ETHER_HANGING_SIGN.get(), ModBlocks.ICE_ETHER_WALL_HANGING_SIGN.get(),
                    new Item.Properties().stacksTo(16)));
    
    public static final RegistryObject<Item> ICE_ETHER_BOAT = ITEMS.register("ice_ether_boat",
            () -> new ModBoatItem(false, ModBoatEntity.Type.ICE_ETHER, new Item.Properties()));
    public static final RegistryObject<Item> ICE_ETHER_CHEST_BOAT = ITEMS.register("ice_ether_chest_boat",
            () -> new ModBoatItem(true, ModBoatEntity.Type.ICE_ETHER, new Item.Properties()));

    public static final RegistryObject<Item> A_MOMENT_APART_MUSIC_DISC =
            ITEMS.register("a_moment_apart_music_disc",
                    () -> new RecordItem(15, ModSounds.A_MOMENT_APART, new Item.Properties().stacksTo(1), 234 * 20));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
