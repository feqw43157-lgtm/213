package com.arcaneorigins;

import com.arcaneorigins.items.ArcaneStaffItem;
import com.arcaneorigins.items.FrostRuneItem;
import com.arcaneorigins.items.ManaCrystalItem;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(ArcaneOriginsMod.MODID)
public class ArcaneOriginsMod {
    public static final String MODID = "arcane_origins";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredBlock<Block> ARCANE_CRYSTAL_BLOCK = BLOCKS.registerSimpleBlock(
            "arcane_crystal_block",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST));
    public static final DeferredItem<BlockItem> ARCANE_CRYSTAL_BLOCK_ITEM =
            ITEMS.registerSimpleBlockItem("arcane_crystal_block", ARCANE_CRYSTAL_BLOCK);

    public static final DeferredItem<ArcaneStaffItem> ARCANE_STAFF =
            ITEMS.register("arcane_staff", () -> new ArcaneStaffItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<FrostRuneItem> FROST_RUNE =
            ITEMS.register("frost_rune", () -> new FrostRuneItem(new Item.Properties().stacksTo(16)));
    public static final DeferredItem<ManaCrystalItem> MANA_CRYSTAL =
            ITEMS.register("mana_crystal", () -> new ManaCrystalItem(new Item.Properties().stacksTo(16)));

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ARCANE_TAB = CREATIVE_MODE_TABS.register(
            "arcane_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.arcane_origins"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> ARCANE_STAFF.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ARCANE_STAFF.get());
                        output.accept(FROST_RUNE.get());
                        output.accept(MANA_CRYSTAL.get());
                        output.accept(ARCANE_CRYSTAL_BLOCK_ITEM.get());
                    })
                    .build());

    public ArcaneOriginsMod(IEventBus modEventBus, ModContainer modContainer) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.addListener(this::onPlayerTick);
        LOGGER.info("Arcane Origins loaded");
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Arcane Origins common setup");
    }

    private void onPlayerTick(PlayerTickEvent.Post event) {
        var player = event.getEntity();
        if (player.level().isClientSide || player.tickCount % 20 != 0) {
            return;
        }
        int regen = Config.MANA_REGEN_PER_SECOND.getAsInt();
        if (regen > 0) {
            Mana.add(player, regen);
        }
    }
}
