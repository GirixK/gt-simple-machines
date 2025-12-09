package com.girix.gts.common.data;

import com.gregtechceu.gtceu.common.data.GTCreativeModeTabs;
import com.gregtechceu.gtceu.common.data.GTMachines;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

import com.girix.gts.GregTechSimplified;
import com.tterrag.registrate.util.entry.RegistryEntry;

import static com.girix.gts.GregTechSimplified.GTS_REGISTRATE;
import static com.gregtechceu.gtceu.api.GTValues.HV;

public class GTSCreativeModeTabs {

    public static RegistryEntry<CreativeModeTab> GTS = GTS_REGISTRATE.defaultCreativeTab(GregTechSimplified.MOD_ID,
            builder -> builder
                    .displayItems(new GTCreativeModeTabs.RegistrateDisplayItemsGenerator(GregTechSimplified.MOD_ID,
                            GTS_REGISTRATE))
                    .title(Component.literal("GregTech Simplified"))
                    .icon(() -> GTMachines.HULL[HV].asStack())
                    .build())
            .register();
    static {
        GTS_REGISTRATE.creativeModeTab(() -> GTSCreativeModeTabs.GTS);
    }

    public static void init() {}
}
