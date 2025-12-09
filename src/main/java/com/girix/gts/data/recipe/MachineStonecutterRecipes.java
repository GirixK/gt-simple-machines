package com.girix.gts.data.recipe;

import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.world.item.crafting.Ingredient;

import com.girix.gts.GregTechSimplified;
import com.girix.gts.common.data.GTSMachines;
import org.apache.commons.lang3.tuple.Pair;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.common.data.machines.GTMachineUtils.*;
import static com.tterrag.registrate.providers.RegistrateRecipeProvider.has;

public class MachineStonecutterRecipes {

    public static void init(Consumer<FinishedRecipe> provider) {
        int[] tierLvToHv = GTValues.tiersBetween(LV, HV);
        int[] tierLvToLuv = GTValues.tiersBetween(LV, LuV);;
        int[] tierLvToUV = GTValues.tiersBetween(LV, UV);
        int[] tierEVToHighest = GTValues.tiersBetween(EV, GTCEuAPI.isHighTier() ? MAX : UHV);

        var machinesNormal = java.util.List.of(
                Pair.of(GTMachines.MACERATOR, ELECTRIC_TIERS),
                Pair.of(GTMachines.ELECTRIC_FURNACE, ELECTRIC_TIERS),
                Pair.of(GTMachines.ALLOY_SMELTER, ELECTRIC_TIERS),
                Pair.of(GTMachines.BENDER, ELECTRIC_TIERS),
                Pair.of(GTMachines.CANNER, ELECTRIC_TIERS),
                Pair.of(GTMachines.CENTRIFUGE, ELECTRIC_TIERS),
                Pair.of(GTMachines.COMPRESSOR, ELECTRIC_TIERS),
                Pair.of(GTMachines.CUTTER, ELECTRIC_TIERS),
                Pair.of(GTMachines.ELECTROMAGNETIC_SEPARATOR, ELECTRIC_TIERS),
                Pair.of(GTMachines.EXTRUDER, ELECTRIC_TIERS),
                Pair.of(GTMachines.FORGE_HAMMER, ELECTRIC_TIERS),
                Pair.of(GTMachines.FORMING_PRESS, ELECTRIC_TIERS),
                Pair.of(GTMachines.LATHE, ELECTRIC_TIERS),
                Pair.of(GTMachines.SCANNER, ELECTRIC_TIERS),
                Pair.of(GTMachines.PACKER, ELECTRIC_TIERS),
                Pair.of(GTMachines.POLARIZER, ELECTRIC_TIERS),
                Pair.of(GTMachines.LASER_ENGRAVER, ELECTRIC_TIERS),
                Pair.of(GTMachines.SIFTER, ELECTRIC_TIERS),
                Pair.of(GTMachines.THERMAL_CENTRIFUGE, ELECTRIC_TIERS),
                Pair.of(GTMachines.BLOCK_BREAKER, LOW_TIERS),
                Pair.of(GTMachines.ITEM_COLLECTOR, LOW_TIERS),
                Pair.of(GTMachines.BUFFER, tierLvToHv),
                Pair.of(GTMachines.SUPER_CHEST, LOW_TIERS),
                Pair.of(GTMachines.QUANTUM_CHEST, HIGH_TIERS),
                Pair.of(GTMachines.ITEM_IMPORT_BUS, GTMachineUtils.ALL_TIERS),
                Pair.of(GTMachines.ITEM_EXPORT_BUS, GTMachineUtils.ALL_TIERS),
                Pair.of(GTMachines.MUFFLER_HATCH, ELECTRIC_TIERS)

        );

        var machinesWaterproof = java.util.List.of(
                Pair.of(GTMachines.CHEMICAL_REACTOR, ELECTRIC_TIERS),
                Pair.of(GTMachines.FISHER, tierLvToLuv),
                Pair.of(GTMachines.AUTOCLAVE, ELECTRIC_TIERS),
                Pair.of(GTMachines.BREWERY, ELECTRIC_TIERS),
                Pair.of(GTMachines.CHEMICAL_BATH, ELECTRIC_TIERS),
                Pair.of(GTMachines.DISTILLERY, ELECTRIC_TIERS),
                Pair.of(GTMachines.ELECTROLYZER, ELECTRIC_TIERS),
                Pair.of(GTMachines.EXTRACTOR, ELECTRIC_TIERS),
                Pair.of(GTMachines.FERMENTER, ELECTRIC_TIERS),
                Pair.of(GTMachines.FLUID_HEATER, ELECTRIC_TIERS),
                Pair.of(GTMachines.FLUID_SOLIDIFIER, ELECTRIC_TIERS),
                Pair.of(GTMachines.MIXER, ELECTRIC_TIERS),
                Pair.of(GTMachines.ORE_WASHER, ELECTRIC_TIERS),
                Pair.of(GTMachines.GAS_COLLECTOR, ELECTRIC_TIERS),
                Pair.of(GTMachines.AIR_SCRUBBER, LOW_TIERS),
                Pair.of(GTMachines.PUMP, LOW_TIERS),
                Pair.of(GTMachines.SUPER_TANK, LOW_TIERS),
                Pair.of(GTMachines.QUANTUM_TANK, HIGH_TIERS),
                Pair.of(GTMachines.FLUID_IMPORT_HATCH, GTMachineUtils.ALL_TIERS),
                Pair.of(GTMachines.FLUID_IMPORT_HATCH_4X, MULTI_HATCH_TIERS),
                Pair.of(GTMachines.FLUID_IMPORT_HATCH_9X, MULTI_HATCH_TIERS),
                Pair.of(GTMachines.FLUID_EXPORT_HATCH, GTMachineUtils.ALL_TIERS),
                Pair.of(GTMachines.FLUID_EXPORT_HATCH_4X, MULTI_HATCH_TIERS),
                Pair.of(GTMachines.FLUID_EXPORT_HATCH_9X, MULTI_HATCH_TIERS),
                Pair.of(GTMachines.DUAL_IMPORT_HATCH, DUAL_HATCH_TIERS),
                Pair.of(GTMachines.DUAL_EXPORT_HATCH, DUAL_HATCH_TIERS)

        );

        var machinesAdvanced = java.util.List.of(
                Pair.of(GTMachines.ARC_FURNACE, ELECTRIC_TIERS),
                Pair.of(GTMachines.ASSEMBLER, ELECTRIC_TIERS),
                Pair.of(GTMachines.CIRCUIT_ASSEMBLER, ELECTRIC_TIERS),
                Pair.of(GTMachines.MINER, tierLvToHv),
                Pair.of(GTMachines.WORLD_ACCELERATOR, tierLvToUV),
                Pair.of(GTMachines.ENERGY_INPUT_HATCH_4A, tierEVToHighest),
                Pair.of(GTMachines.ENERGY_INPUT_HATCH_16A, tierEVToHighest),
                Pair.of(GTMachines.SUBSTATION_ENERGY_INPUT_HATCH, tierEVToHighest),
                // Pair.of(GTMachines.LASER_INPUT_HATCH_256 ,ELECTRIC_TIERS),
                // Pair.of(GTMachines.LASER_INPUT_HATCH_1024 ,ELECTRIC_TIERS),
                // Pair.of(GTMachines.LASER_INPUT_HATCH_4096 ,ELECTRIC_TIERS),
                Pair.of(GTMachines.ENERGY_OUTPUT_HATCH_4A, tierEVToHighest),
                Pair.of(GTMachines.ENERGY_OUTPUT_HATCH_16A, tierEVToHighest),
                Pair.of(GTMachines.SUBSTATION_ENERGY_OUTPUT_HATCH, tierEVToHighest)
        // Pair.of(GTMachines.LASER_OUTPUT_HATCH_256 ,ELECTRIC_TIERS),
        // Pair.of(GTMachines.LASER_OUTPUT_HATCH_1024 ,ELECTRIC_TIERS),
        // Pair.of(GTMachines.LASER_OUTPUT_HATCH_4096 ,ELECTRIC_TIERS)

        );

        var machinesEnergy = java.util.List.of(
                Pair.of(GTMachines.COMBUSTION, tierLvToHv),
                Pair.of(GTMachines.STEAM_TURBINE, tierLvToHv),
                Pair.of(GTMachines.GAS_TURBINE, tierLvToHv),
                Pair.of(GTMachines.TRANSFORMER, ELECTRIC_TIERS),
                Pair.of(GTMachines.HI_AMP_TRANSFORMER_2A, ELECTRIC_TIERS),
                Pair.of(GTMachines.HI_AMP_TRANSFORMER_4A, ELECTRIC_TIERS),
                Pair.of(GTMachines.POWER_TRANSFORMER, ELECTRIC_TIERS),
                Pair.of(GTMachines.BATTERY_BUFFER_4, ELECTRIC_TIERS),
                Pair.of(GTMachines.BATTERY_BUFFER_8, ELECTRIC_TIERS),
                Pair.of(GTMachines.BATTERY_BUFFER_16, ELECTRIC_TIERS),
                Pair.of(GTMachines.CHARGER_4, ELECTRIC_TIERS),
                Pair.of(GTMachines.DIODE, ELECTRIC_TIERS),
                Pair.of(GTMachines.ENERGY_INPUT_HATCH, GTMachineUtils.ALL_TIERS),
                Pair.of(GTMachines.ENERGY_OUTPUT_HATCH, GTMachineUtils.ALL_TIERS)

        );

        // Machines which use the normal hull
        for (var entry : machinesNormal) {
            MachineDefinition[] defs = entry.getLeft();
            int[] tiers = entry.getRight();

            for (int tier : tiers) {
                var machineDef = defs[tier];
                String machineName = machineDef.getName().toLowerCase();

                SingleItemRecipeBuilder
                        .stonecutting(Ingredient.of(GTMachines.HULL[tier].getItem()), RecipeCategory.BUILDING_BLOCKS,
                                machineDef.getItem(), 1)
                        .unlockedBy("has_hull_normal", has(GTMachines.HULL[tier].getItem()))
                        .save(provider, GregTechSimplified.id("cut_" + machineName + "_from_hull"));

                SingleItemRecipeBuilder
                        .stonecutting(Ingredient.of(machineDef.getItem()), RecipeCategory.BUILDING_BLOCKS,
                                GTMachines.HULL[tier].getItem(), 1)
                        .unlockedBy("has_hull_normal", has(GTMachines.HULL[tier].getItem()))
                        .save(provider, GregTechSimplified.id("recycle_" + machineName + "_into_hull"));

            }
        }

        // Machines which use the waterproof hull
        for (var entry : machinesWaterproof) {
            MachineDefinition[] defs = entry.getLeft();
            int[] tiers = entry.getRight();

            for (int tier : tiers) {
                var machineDef = defs[tier];
                String machineName = machineDef.getName().toLowerCase();

                SingleItemRecipeBuilder
                        .stonecutting(Ingredient.of(GTSMachines.WATERPROOF_HULL[tier].getItem()),
                                RecipeCategory.BUILDING_BLOCKS, machineDef.getItem(), 1)
                        .unlockedBy("has_hull_waterproof", has(GTSMachines.WATERPROOF_HULL[tier].getItem()))
                        .save(provider, GregTechSimplified.id("cut_" + machineName + "_from_waterproof_hull"));

                SingleItemRecipeBuilder
                        .stonecutting(Ingredient.of(machineDef.getItem()), RecipeCategory.BUILDING_BLOCKS,
                                GTSMachines.WATERPROOF_HULL[tier].getItem(), 1)
                        .unlockedBy("has_hull_waterproof", has(GTSMachines.WATERPROOF_HULL[tier].getItem()))
                        .save(provider, GregTechSimplified.id("recycle_" + machineName + "_into_hull"));

            }
        }

        // Machines which use the advanced hull
        for (var entry : machinesAdvanced) {
            MachineDefinition[] defs = entry.getLeft();
            int[] tiers = entry.getRight();

            for (int tier : tiers) {
                var machineDef = defs[tier];
                String machineName = machineDef.getName().toLowerCase();

                SingleItemRecipeBuilder
                        .stonecutting(Ingredient.of(GTSMachines.ADVANCED_HULL[tier].getItem()),
                                RecipeCategory.BUILDING_BLOCKS, machineDef.getItem(), 1)
                        .unlockedBy("has_hull_advanced", has(GTSMachines.ADVANCED_HULL[tier].getItem()))
                        .save(provider, GregTechSimplified.id("cut_" + machineName + "_from_advanced_hull"));

                SingleItemRecipeBuilder
                        .stonecutting(Ingredient.of(machineDef.getItem()), RecipeCategory.BUILDING_BLOCKS,
                                GTSMachines.ADVANCED_HULL[tier].getItem(), 1)
                        .unlockedBy("has_hull_advanced", has(GTSMachines.ADVANCED_HULL[tier].getItem()))
                        .save(provider, GregTechSimplified.id("recycle_" + machineName + "_into_hull"));

            }
        }

        // Machines which use the energy hull
        for (var entry : machinesEnergy) {
            MachineDefinition[] defs = entry.getLeft();
            int[] tiers = entry.getRight();

            for (int tier : tiers) {
                var machineDef = defs[tier];
                String machineName = machineDef.getName().toLowerCase();

                SingleItemRecipeBuilder
                        .stonecutting(Ingredient.of(GTSMachines.ENERGY_HULL[tier].getItem()),
                                RecipeCategory.BUILDING_BLOCKS, machineDef.getItem(), 1)
                        .unlockedBy("has_hull_energy", has(GTSMachines.ENERGY_HULL[tier].getItem()))
                        .save(provider, GregTechSimplified.id("cut_" + machineName + "_from_energy_hull"));

                SingleItemRecipeBuilder
                        .stonecutting(Ingredient.of(machineDef.getItem()), RecipeCategory.BUILDING_BLOCKS,
                                GTSMachines.ENERGY_HULL[tier].getItem(), 1)
                        .unlockedBy("has_hull_energy", has(GTSMachines.ENERGY_HULL[tier].getItem()))
                        .save(provider, GregTechSimplified.id("recycle_" + machineName + "_into_hull"));

            }
        }
    }
}
