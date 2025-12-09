package com.girix.gts.common.data;


import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils;
import com.gregtechceu.gtceu.common.machine.electric.HullMachine;
import net.minecraft.network.chat.Component;


import static com.girix.gts.GregTechSimplified.GTS_REGISTRATE;
import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.api.GTValues.UHV;


public class GTSMachines {

    static {
        GTS_REGISTRATE.creativeModeTab(() -> GTSCreativeModeTabs.GTS);
    }

    public static final MachineDefinition[] WATERPROOF_HULL = GTMachineUtils.registerTieredMachines("waterproof_hull",
            HullMachine::new,
            (tier, builder) -> builder
                    .rotationState(RotationState.ALL)
                    .abilities(PartAbility.PASSTHROUGH_HATCH)
                    .langValue("%s §fWaterproof Machine Hull".formatted(VNF[tier]))
                    .tooltips(Component.translatable("gts.machine.waterproof_hull.tooltip"))
                    .register(),
            GTValues.tiersBetween(ULV, GTCEuAPI.isHighTier() ? MAX : UHV));

    public static final MachineDefinition[] ADVANCED_HULL = GTMachineUtils.registerTieredMachines("advanced_hull",
            HullMachine::new,
            (tier, builder) -> builder
                    .rotationState(RotationState.ALL)
                    .abilities(PartAbility.PASSTHROUGH_HATCH)
                    .langValue("%s §fAdvanced Machine Hull".formatted(VNF[tier]))
                    .tooltips(Component.translatable("gts.machine.advanced_hull.tooltip"))
                    .register(),
            GTValues.tiersBetween(ULV, GTCEuAPI.isHighTier() ? MAX : UHV));

    public static final MachineDefinition[] ENERGY_HULL = GTMachineUtils.registerTieredMachines("energy_hull",
            HullMachine::new,
            (tier, builder) -> builder
                    .rotationState(RotationState.ALL)
                    .abilities(PartAbility.PASSTHROUGH_HATCH)
                    .langValue("%s §fEnergy Machine Hull".formatted(VNF[tier]))
                    .tooltips(Component.translatable("gts.machine.energy_hull.tooltip"))
                    .register(),
            GTValues.tiersBetween(ULV, GTCEuAPI.isHighTier() ? MAX : UHV));

    public static void init() {}
}
