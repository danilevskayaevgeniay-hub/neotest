package com.example.examplemod;
import com.example.examplemod.item.MagicWandItem;
import com.example.examplemod.item.SeaMagicWandItem;
import com.example.examplemod.item.SeekingMagicWandItem;
import com.example.examplemod.item.FlameMagicWandItem;
import com.example.examplemod.item.WindMagicWandItem;
import com.example.examplemod.item.LightMagicWandItem;
import com.example.examplemod.item.RedstoneMagicWandItem;
import com.example.examplemod.entity.FlameProjectile;
import com.example.examplemod.entity.WindProjectile;
import com.example.examplemod.entity.LightProjectile;
import com.example.examplemod.entity.RedstoneProjectile;
import com.example.examplemod.entity.CrystalSpider;
import com.example.examplemod.block.AlchemyTableBlock;
import com.example.examplemod.block.RedstonePulseBlock;
import com.example.examplemod.block.entity.ModBlockEntities;
import com.example.examplemod.menu.ModMenuTypes;
import com.example.examplemod.entity.ModEntitySpawns;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Spider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ExampleMod.MODID)
public class ExampleMod {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "examplemod";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    // Create a Deferred Register to hold Blocks which will all be registered under the "examplemod" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "examplemod" namespace
    public static final DeferredBlock<AlchemyTableBlock> ALCHEMY_TABLE = BLOCKS.registerBlock("alchemy_table", AlchemyTableBlock::new, BlockBehaviour.Properties.of().strength(2.5f, 6.0f).sound(SoundType.WOOD).noOcclusion());
    public static final DeferredBlock<RedstonePulseBlock> REDSTONE_PULSE = BLOCKS.registerBlock("redstone_pulse", RedstonePulseBlock::new, BlockBehaviour.Properties.of().noCollission().noOcclusion());
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "examplemod" namespace
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE,MODID);
    //public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final DeferredHolder <EntityType<?>, EntityType<FlameProjectile>> FLAME_PROJECTILE = ENTITY_TYPES.register(
            "flame_projectile",
            () -> EntityType.Builder.<FlameProjectile>of(FlameProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("flame_projectile")
    );
    public static final DeferredHolder <EntityType<?>, EntityType<WindProjectile>> WIND_PROJECTILE = ENTITY_TYPES.register(
            "wind_projectile",
            () -> EntityType.Builder.<WindProjectile>of(WindProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("wind_projectile")
    );
    public static final DeferredHolder <EntityType<?>, EntityType<LightProjectile>> LIGHT_PROJECTILE = ENTITY_TYPES.register(
            "light_projectile",
            () -> EntityType.Builder.<LightProjectile>of(LightProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("light_projectile")
    );
    public static final DeferredHolder <EntityType<?>, EntityType<RedstoneProjectile>> REDSTONE_PROJECTILE = ENTITY_TYPES.register(
            "redstone_projectile",
            () -> EntityType.Builder.<RedstoneProjectile>of(RedstoneProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("redstone_projectile")
    );
    public static final DeferredHolder<
        EntityType<?>,
        EntityType<CrystalSpider>
        > CRYSTAL_SPIDER =
        ENTITY_TYPES.register(
                "crystal_spider",
                () -> EntityType.Builder
                        .<CrystalSpider>of(
                                CrystalSpider::new,
                                MobCategory.MONSTER
                        )
                        .sized(
                                1.4F,
                                0.9F
                        )
                        .clientTrackingRange(4)
                        .build("crystal_spider")
        );


    // Creates a new Block with the id "examplemod:example_block", combining the namespace and path
    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.registerSimpleBlock("example_block", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    // Creates a new BlockItem with the id "examplemod:example_block", combining the namespace and path
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", EXAMPLE_BLOCK);
    public static final DeferredItem<BlockItem> ALCHEMY_TABLE_ITEM = ITEMS.registerSimpleBlockItem("alchemy_table", ALCHEMY_TABLE
            );

    // Creates a new food item with the id "examplemod:example_id", nutrition 1 and saturation 2
    public static final DeferredItem<MagicWandItem> MAGIC_WAND = ITEMS.registerItem("magic_wand", MagicWandItem::new, new Item.Properties().stacksTo(1)
            );
    public static final DeferredItem<SeaMagicWandItem> SEA_MAGIC_WAND = ITEMS.registerItem("sea_magic_wand", SeaMagicWandItem::new, new Item.Properties().stacksTo(1).durability(8)
            );
    public static final DeferredItem<SeekingMagicWandItem> SEEKING_MAGIC_WAND = ITEMS.registerItem("seeking_magic_wand", SeekingMagicWandItem::new, new Item.Properties().stacksTo(1).durability(8)
            );
    public static final DeferredItem<FlameMagicWandItem> FLAME_MAGIC_WAND = ITEMS.registerItem("flame_magic_wand", FlameMagicWandItem::new, new Item.Properties().stacksTo(1).durability(8)
            );
    public static final DeferredItem<WindMagicWandItem> WIND_MAGIC_WAND = ITEMS.registerItem("wind_magic_wand", WindMagicWandItem::new, new Item.Properties().stacksTo(1).durability(8)
            );
    public static final DeferredItem<LightMagicWandItem> LIGHT_MAGIC_WAND = ITEMS.registerItem("light_magic_wand", LightMagicWandItem::new, new Item.Properties().stacksTo(1).durability(8)
            );
    public static final DeferredItem<RedstoneMagicWandItem> REDSTONE_MAGIC_WAND = ITEMS.registerItem("redstone_magic_wand", RedstoneMagicWandItem::new, new Item.Properties().stacksTo(1).durability(8)
            );

    // Creates a creative tab with the id "examplemod:example_tab" for the example item, that is placed after the combat tab
    //public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            //.title(Component.translatable("itemGroup.examplemod")) //The language key for the title of your CreativeModeTab
            //.withTabsBefore(CreativeModeTabs.COMBAT)
            //.icon(() -> MAGIC_WAND.get().getDefaultInstance())
            //.displayItems((parameters, output) -> {
                //output.accept(MAGIC_WAND.get());// Add the example item to the tab. For your own tabs, this method is preferred over the event
           // }).build());

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public ExampleMod(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so blocks get registered
        BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ITEMS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        ENTITY_TYPES.register(modEventBus);
        //CREATIVE_MODE_TABS.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
        ModMenuTypes.MENU_TYPES.register(modEventBus);

        modEventBus.addListener(this::registerAttributes);

        modEventBus.addListener(ModEntitySpawns::registerSpawnPlacements);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
    private void registerAttributes(
            EntityAttributeCreationEvent event
        ) {
            event.put(
            CRYSTAL_SPIDER.get(),
            Spider.createAttributes().build()
            );
        }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }

        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());

        Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(MAGIC_WAND);
            event.accept(SEA_MAGIC_WAND);
            event.accept(SEEKING_MAGIC_WAND);
            event.accept(FLAME_MAGIC_WAND);
            event.accept(WIND_MAGIC_WAND);
            event.accept(LIGHT_MAGIC_WAND);
            event.accept(REDSTONE_MAGIC_WAND);
        }
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(ALCHEMY_TABLE_ITEM);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
