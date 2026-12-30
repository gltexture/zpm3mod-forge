/*
 *
 *  * zpm3forge
 *  * Copyright (C) 2026 gltexture
 *  *
 *  * This program is free software: you can redistribute it and/or modify
 *  * it under the terms of the GNU General Public License as published by
 *  * the Free Software Foundation, either version 3 of the License, or
 *  * (at your option) any later version.
 *  *
 *  * This program is distributed in the hope that it will be useful,
 *  * but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 *  * GNU General Public License for more details.
 *  *
 *  * You should have received a copy of the GNU General Public License
 *  * along with this program. If not, see <https://www.gnu.org/licenses/>.
 *
 */

package ru.gltexture.zpm3.modules.loot_cases;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import ru.gltexture.zpm3.engine.core.ZombiePlague3;
import ru.gltexture.zpm3.engine.core.api.modules.context.IModuleClientSetupContext;
import ru.gltexture.zpm3.engine.core.api.modules.context.IModuleInitContext;
import ru.gltexture.zpm3.engine.core.api.modules.context.IModulePostInitContext;
import ru.gltexture.zpm3.engine.core.api.modules.context.IModulePreInitContext;
import ru.gltexture.zpm3.engine.nbt.ZPTagID;
import ru.gltexture.zpm3.engine.service.ZPUtility;
import ru.gltexture.zpm3.modules.loot_cases.events.ZPLootTablesGatherDataEvent;
import ru.gltexture.zpm3.modules.loot_cases.events.ZPLootTablesReloadDataEvent;
import ru.gltexture.zpm3.modules.loot_cases.init.ZPBlockLootCaseEntities;
import ru.gltexture.zpm3.modules.loot_cases.init.ZPLootCaseBlockItems;
import ru.gltexture.zpm3.modules.loot_cases.init.ZPLootCases;
import ru.gltexture.zpm3.modules.loot_cases.loot_tables.ZPLootTable;
import ru.gltexture.zpm3.modules.loot_cases.loot_tables.nbt.container.IZPLootNbtContainer;
import ru.gltexture.zpm3.modules.loot_cases.loot_tables.random.ZPRandomization;
import ru.gltexture.zpm3.engine.core.api.modules.ZPModule;
import ru.gltexture.zpm3.engine.core.api.modules.ZPModuleData;
import ru.gltexture.zpm3.modules.loot_cases.loot_tables.synthetic.ZPSyntheticLootCaseDescription;

import java.util.List;

public class ZPLootCasesModule extends ZPModule {
    public ZPLootCasesModule(@NotNull ZPModuleData zpModuleData) {
        super(zpModuleData);
    }

    public ZPLootCasesModule() {
    }

    @Override
    public void commonSetup() {
    }

    @Override
    public void commonShutdown() {

    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void clientSetup(@NotNull IModuleClientSetupContext context) {
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void clientShutDown() {

    }

    //@Override
    //public void initMixins(ZombiePlague3.@NotNull IMixinEntry mixinEntry) {
    //    //mixinEntry.addMixinConfigData(new ZombiePlague3.IMixinEntry.MixinConfig("debug", "ru.gltexture.zpm3.modules.debug.mixins.impl"),
    //    //        new ZombiePlague3.IMixinEntry.MixinClass("client.ZPCameraMixin", ZPSide.CLIENT),
    //    //        new ZombiePlague3.IMixinEntry.MixinClass("client.ZPInputMixin", ZPSide.CLIENT));
    //}

    @Override
    public void initialize(@NotNull IModuleInitContext context) {
        //assetEntry.addEventClass(ZPFreeCameraEvents.class);
        ZPUtility.sides().onlyClient(() -> {
            if (ZPUtility.isDataGen()) {
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_junk);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__debris);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_village_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_village_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_village_tier2);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_village_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_village_tier3);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_village_tier3);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_city_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_city_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_city_tier2);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_city_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_city_tier3);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_city_tier3);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_garage_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_garage_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_kitchen_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_kitchen_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_restaurant_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_restaurant_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_bar_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_bar_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_building_store_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_building_store_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_building_store_tier2);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_building_store_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_home_stash);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_home_stash);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_construction_site);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_construction_site);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_firefighter_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_firefighter_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_firefighter_tier2);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_firefighter_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_police_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_police_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_police_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_police_tier2_for_tier3);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_police_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_police_tier3);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_police_tier3);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_fishing_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_fishing_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_fishing_tier2);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_fishing_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_pharmacy_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_pharmacy_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_pharmacy_tier2);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_pharmacy_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_hospital_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_hospital_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_hospital_tier2);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_hospital_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_ammunition_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_ammunition_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_ammunition_tier2);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_ammunition_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_ammunition_tier3);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_ammunition_tier3);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_submarine);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_submarine);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_military_tier1);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_military_tier1);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_military_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_military_tier2_for_tier3);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_military_tier2);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_military_tier3);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_military_tier3);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_radiation_zone);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_radiation_zone);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_toxic_zone);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_toxic_zone);
                context.registerSyntheticLootTable(ZPLootCasesModule.loot_chemzone_endgame);
                context.registerSyntheticLootCase(ZPLootCasesModule.Case__loot_chemzone_endgame);

                context.registerSyntheticLootCase(ZPLootCasesModule.Case__sample);
                context.registerSyntheticLootTable(ZPLootCasesModule.sample);
                context.registerSyntheticLootTable(ZPLootCasesModule.sampleExtension);
                context.registerSyntheticLootTableExtension("zpm3:sample", List.of(new ZPLootTable.TableExtension("zpm3:sampleExtension", new ZPLootTable.RollRules(0.5f, 1, 2, ZPRandomization.uniform()))));
            }
            context.registerForgeEventHandlerClass(ZPLootTablesGatherDataEvent.class);
        });
        context.registerForgeEventHandlerClass(ZPLootTablesReloadDataEvent.class);

        context.addCommonZp3RegistryClass(ZPLootCases.class);
        context.addCommonZp3RegistryClass(ZPBlockLootCaseEntities.class);
        context.addCommonZp3RegistryClass(ZPLootCaseBlockItems.class);
    }

    @Override
    public void preInitialize(@NotNull IModulePreInitContext context) {

    }

    @Override
    public void postInitialize(@NotNull IModulePostInitContext context) {

    }
    //36000

    public static final ZPSyntheticLootCaseDescription Case__debris = new ZPSyntheticLootCaseDescription(
            "zpm3:loot_junk",
            "loot_junk",
            "loot_junk/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_village_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_village_tier1"),
            "loot_village_tier1",
            "loot_village_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_village_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_village_tier2"),
            "loot_village_tier2",
            "loot_village_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_village_tier3 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_village_tier3"),
            "loot_village_tier3",
            "loot_village_tier3/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_city_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_city_tier1"),
            "loot_city_tier1",
            "loot_city_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_city_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_city_tier2"),
            "loot_city_tier2",
            "loot_city_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_city_tier3 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_city_tier3"),
            "loot_city_tier3",
            "loot_city_tier3/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_garage_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_garage_tier1"),
            "loot_garage_tier1",
            "loot_garage_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_kitchen_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_kitchen_tier1"),
            "loot_kitchen_tier1",
            "loot_kitchen_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_restaurant_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_restaurant_tier1"),
            "loot_restaurant_tier1",
            "loot_restaurant_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_bar_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_bar_tier1"),
            "loot_bar_tier1",
            "loot_bar_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_building_store_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_building_store_tier1"),
            "loot_building_store_tier1",
            "loot_building_store_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_building_store_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_building_store_tier2"),
            "loot_building_store_tier2",
            "loot_building_store_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_home_stash = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_home_stash"),
            "loot_home_stash",
            "loot_home_stash/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_construction_site = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_construction_site"),
            "loot_construction_site",
            "loot_construction_site/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_firefighter_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_firefighter_tier1"),
            "loot_firefighter_tier1",
            "loot_firefighter_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_firefighter_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_firefighter_tier2"),
            "loot_firefighter_tier2",
            "loot_firefighter_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_police_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_police_tier1"),
            "loot_police_tier1",
            "loot_police_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_police_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_police_tier2"),
            "loot_police_tier2",
            "loot_police_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_police_tier3 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_police_tier3"),
            "loot_police_tier3",
            "loot_police_tier3/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_fishing_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_fishing_tier1"),
            "loot_fishing_tier1",
            "loot_fishing_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_fishing_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_fishing_tier2"),
            "loot_fishing_tier2",
            "loot_fishing_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_pharmacy_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_pharmacy_tier1"),
            "loot_pharmacy_tier1",
            "loot_pharmacy_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_pharmacy_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_pharmacy_tier2"),
            "loot_pharmacy_tier2",
            "loot_pharmacy_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_hospital_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_hospital_tier1"),
            "loot_hospital_tier1",
            "loot_hospital_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_hospital_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_hospital_tier2"),
            "loot_hospital_tier2",
            "loot_hospital_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_ammunition_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_ammunition_tier1"),
            "loot_ammunition_tier1",
            "loot_ammunition_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_ammunition_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_ammunition_tier2"),
            "loot_ammunition_tier2",
            "loot_ammunition_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_ammunition_tier3 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_ammunition_tier3"),
            "loot_ammunition_tier3",
            "loot_ammunition_tier3/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_submarine = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_submarine"),
            "loot_submarine",
            "loot_submarine/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_military_tier1 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_military_tier1"),
            "loot_military_tier1",
            "loot_military_tier1/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_military_tier2 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_military_tier2"),
            "loot_military_tier2",
            "loot_military_tier2/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_military_tier3 = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_military_tier3"),
            "loot_military_tier3",
            "loot_military_tier3/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_radiation_zone = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_radiation_zone"),
            "loot_radiation_zone",
            "loot_radiation_zone/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_toxic_zone = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_toxic_zone"),
            "loot_toxic_zone",
            "loot_toxic_zone/tier",
            -1.0f,
            36000
    );
    public static final ZPSyntheticLootCaseDescription Case__loot_chemzone_endgame = new ZPSyntheticLootCaseDescription(
            ("zpm3:loot_chemzone_endgame"),
            "loot_chemzone_endgame",
            "loot_chemzone_endgame/tier",
            -1.0f,
            36000
    );
    // ====================================================
    // ====================================================
    // ====================================================
    // ====================================================

    public static final ZPLootTable loot_chemzone_endgame = ZPLootTable.builder("loot_chemzone_endgame")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    new ZPLootTable.TableExtension("zpm3:loot_military_tier3",
                            new ZPLootTable.RollRules(0.54f, 1, 2, ZPRandomization.power(6.0f))),
                    new ZPLootTable.TableExtension("zpm3:loot_radiation_zone",
                            new ZPLootTable.RollRules(0.18f, 1, 2, ZPRandomization.power(5.0f))),
                    new ZPLootTable.TableExtension("zpm3:loot_toxic_zone",
                            new ZPLootTable.RollRules(0.12f, 1, 2, ZPRandomization.power(5.0f))),
                    new ZPLootTable.TableExtension("zpm3:loot_submarine",
                            new ZPLootTable.RollRules(0.05f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_hospital_tier2",
                            new ZPLootTable.RollRules(0.22f, 1, 2, ZPRandomization.power(4.0f)))
            )
            .commonGroup("chemical_protection", 13,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(10.0f)), (g) -> g
                            .addBreakable("zpm3:radiation_costume_helmet",      11, 0.574f, 0.885f)
                            .addBreakable("zpm3:radiation_costume_chestplate",  11, 0.574f, 0.885f)
                            .addBreakable("zpm3:radiation_costume_leggings",    11, 0.574f, 0.885f)
                            .addBreakable("zpm3:radiation_costume_boots",       11, 0.574f, 0.885f)
                            .addBreakable("zpm3:aqualung_costume_helmet",        3, 0.52f, 0.885f)
                            .addBreakable("zpm3:aqualung_costume_chestplate",    3, 0.52f, 0.885f)
                            .addBreakable("zpm3:aqualung_costume_leggings",      3, 0.52f, 0.885f)
                            .addBreakable("zpm3:aqualung_costume_boots",         3, 0.52f, 0.885f)
                            .addBreakable("zpm3:oxygen",                         5, 0.535f, 0.97f)
            )
            .commonGroup("firearms", 8, (g) -> g
                    .addBreakable("zpm3:machinegun", 4, 0.689f, 0.881f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    3, 13, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:m16",        2, 0.607f, 0.881f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    2, 9, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:akm",        2, 0.607f, 0.881f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    2, 9, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:mp5",        1, 0.607f, 0.881f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    2, 9, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:deagle",     2, 0.607f, 0.881f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 2, ZPRandomization.power(1.25f)))
            )
            .commonGroup("ammunition", 21,
                    new ZPLootTable.RollRules(1f, 2, 3, ZPRandomization.power(2.6f)), (g) -> g
                            .addNonBreakable("zpm3:_machinegun", 10, 10, 24, ZPRandomization.power(1.15f))
                            .addNonBreakable("zpm3:_m16",          5, 10, 24, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_akm",          5, 10, 24, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_mp5",          4, 10, 24, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_deagle",       2, 6, 12, ZPRandomization.power(1.25f))
            )
            .commonGroup("endgame_medicine", 15,
                    new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(3.5f)), (g) -> g
                            .addNonBreakable("zpm3:anti_zplague_syringe",     9, 1)
                            .addNonBreakable("zpm3:antibiotics_syringe",      15, 1, 2)
                            .addNonBreakable("zpm3:adrenaline_syringe",       12, 1, 2)
                            .addNonBreakable("zpm3:aid_kit",                   9, 1)
                            .addBreakable("zpm3:bandage",                      18, 0.681f, 0.97f)
                            .addNonBreakable("zpm3:radiation_protection_pill", 16, 1, 1)
                            .addNonBreakable("zpm3:anti_hunger_pill",          9, 1, 1)
                            .addNonBreakable("zpm3:anti_poison_pill",          9, 1, 2)
                            .addNonBreakable("zpm3:anti_headache_pill",        9, 1, 2)
                            .addNonBreakable("zpm3:vitamin_pill",               10, 1, 2)
                            .addNonBreakable("zpm3:whiskey_medicine",           6, 1, 2)
                            .addNonBreakable("zpm3:vodka_medicine",             6, 1, 2)
            )
            .commonGroup("hazard_materials", 16,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:acid_bottle",       5, 1, 4)
                            .addNonBreakable("zpm3:acid_bucket",       3, 1, 2)
                            .addNonBreakable("zpm3:toxicwater_bucket", 2, 1)
                            .addNonBreakable("zpm3:cement_material",   5, 1)
                            .addNonBreakable("zpm3:steel_black",       3, 1, 6)
                            .addNonBreakable("zpm3:steel_gray",        3, 1, 6)
                            .addNonBreakable("zpm3:steel_hazard",      3, 1, 6)
                            .addNonBreakable("zpm3:steel_green",       2, 1, 6)
                            .addNonBreakable("zpm3:steel_orange",      2, 1, 6)
                            .addNonBreakable("zpm3:steel_white",       2, 1, 6)
            )
            .commonGroup("endgame_resources", 5,
                    new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(3.5f)), (g) -> g
                            .addNonBreakable("minecraft:diamond",        3, 1, 2, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:emerald",        4, 1, 3, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:gold_ingot",     2, 1, 2, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:iron_ingot",     3, 1, 4, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:netherite_scrap", 1, 1, 1)
                            .addNonBreakable("minecraft:ancient_debris", 1, 1)
                            .addNonBreakable("minecraft:redstone",       3, 2, 7, ZPRandomization.power(1.5f))
            )
            .commonGroup("construction", 10,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:armored_glass",       28, 1, 6)
                            .addNonBreakable("zpm3:armored_glasspane",   28, 1, 6)
                            .addNonBreakable("zpm3:block_lamp",          15, 1, 2)
                            .addNonBreakable("zpm3:wall_lamp",           27, 1, 2)
                            .addNonBreakable("zpm3:barbared_wire",       21, 1, 4)
                            .addNonBreakable("minecraft:iron_bars",      21, 2, 7)
                            .addNonBreakable("minecraft:chain",          21, 2, 7)
            )
            .bonusGroup("radiation_endgame_bonus", new ZPLootTable.RollRules(
                    0.00788f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:netherite_scrap", 4, 1, 1)
                    .addNonBreakable("minecraft:ancient_debris", 1, 1)
                    .addNonBreakable("minecraft:diamond",          4, 1, 2)
                    .addNonBreakable("zpm3:_machinegun",            8, 16, 22)
                    .addBreakable("zpm3:machinegun",                 2, 0.717f, 0.881f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 16, ZPRandomization.power(1.25f)))
                    .addNonBreakable("zpm3:anti_zplague_syringe",    3, 1)
                    .addNonBreakable("zpm3:radiation_protection_pill", 3, 1, 1))
            .bonusGroup("souvenir_chemzone_endgame", 0.018f, (g) -> g
                    .addNonBreakable("minecraft:experience_bottle", 2, 1)
                    .addNonBreakable("minecraft:amethyst_shard", 4, 1)
                    .addNonBreakable("minecraft:echo_shard", 1, 1)
            )
            .bonusGroup("sealed_gold_reserve", 0.0015f, (g) -> g
                    .addNonBreakable("minecraft:gold_block", 1, 1)
            )
            .build(new ZPLootTable.RollRules(0.92f, 2, 3, ZPRandomization.power(3.7f)));

    // ====================================================

    public static final ZPLootTable loot_toxic_zone = ZPLootTable.builder("loot_toxic_zone")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_city_tier2")
            )
            .commonGroup("aqualung", 16,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(8.0f)), (g) -> g
                            .addBreakable("zpm3:aqualung_costume_helmet",      6, 0.275f, 0.66f)
                            .addBreakable("zpm3:aqualung_costume_chestplate",  6, 0.275f, 0.66f)
                            .addBreakable("zpm3:aqualung_costume_leggings",    6, 0.275f, 0.66f)
                            .addBreakable("zpm3:aqualung_costume_boots",       6, 0.275f, 0.66f)
                            .addBreakable("zpm3:oxygen",                       5, 0.195f, 0.577f)
            )
            .commonGroup("toxic_materials", 25,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.75f)), (g) -> g
                            .addNonBreakable("zpm3:acid_bottle",       1, 1, 2, ZPRandomization.power(2.5f))
                            .addNonBreakable("zpm3:acid_bucket",        2, 1)
                            .addNonBreakable("zpm3:toxicwater_bucket",  3, 1)
                            .addNonBreakable("zpm3:cement_material",    1, 1)
                            .addNonBreakable("zpm3:scrap_material",     5, 2, 5, ZPRandomization.power(2.0f))
                            .addNonBreakable("minecraft:iron_ingot",   2, 1, 1, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:iron_nugget",  5, 2, 7, ZPRandomization.power(1.5f))
            )
            .commonGroup("toxic_construction", 18,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:steel_black",    21, 1, 1)
                            .addNonBreakable("zpm3:steel_gray",     21, 1, 1)
                            .addNonBreakable("zpm3:steel_green",    14, 1, 1)
                            .addNonBreakable("zpm3:steel_hazard",   28, 1, 1)
                            .addNonBreakable("zpm3:steel_orange",   14, 1, 1)
                            .addNonBreakable("zpm3:armored_glass",  14, 1, 1)
                            .addNonBreakable("zpm3:armored_glasspane", 14, 1, 7)
                            .addNonBreakable("zpm3:barbared_wire",  28, 1, 1)
                            .addNonBreakable("zpm3:chain_link",     21, 3, 13)
                            .addNonBreakable("zpm3:block_lamp",     10, 1, 2)
                            .addNonBreakable("zpm3:wall_lamp",      18, 1, 2)
            )
            .commonGroup("medical", 16,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:anti_poison_pill",       6, 1)
                            .addNonBreakable("zpm3:anti_hunger_pill",       4, 1)
                            .addNonBreakable("zpm3:radiation_protection_pill", 1, 1)
                            .addNonBreakable("zpm3:zplague_syringe",        2, 1)
                            .addNonBreakable("zpm3:morphine_syringe",       2, 1)
                            .addNonBreakable("zpm3:aid_kit",                1, 1)
                            .addBreakable("zpm3:bandage",                    7, 0.272f, 0.753f)
                            .addNonBreakable("zpm3:drugs",                   2, 1)
            )
            .commonGroup("equipment", 9,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addBreakable("zpm3:metal_cutters", 3, 0.224f, 0.59f)
                            .addBreakable("zpm3:wrench",        4, 0.224f, 0.623f)
                            .addBreakable("zpm3:hatchet",       2, 0.272f, 0.619f)
                            .addNonBreakable("zpm3:plate",      3, 1, 1)
                            .addNonBreakable("minecraft:bucket", 4, 1)
                            .addNonBreakable("minecraft:glass_bottle", 5, 1, 3)
            )
            .commonGroup("survival", 10,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:water",          42, 1, 2)
                            .addNonBreakable("zpm3:soda",           21, 1, 2)
                            .addNonBreakable("zpm3:chocolate",      21, 1, 3)
                            .addNonBreakable("minecraft:dried_kelp", 28, 2, 5)
                            .addNonBreakable("minecraft:torch",     30, 2, 5)
                            .addNonBreakable("minecraft:lantern",   14, 1, 2)
            )
            .bonusGroup("toxic_bonus", new ZPLootTable.RollRules(
                    0.006f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:diamond",       2, 1, 1)
                    .addNonBreakable("minecraft:emerald",       6, 1, 1)
                    .addNonBreakable("minecraft:gold_ingot",    3, 1, 1)
                    .addNonBreakable("minecraft:netherite_scrap", 1, 1)
                    .addNonBreakable("zpm3:radiation_protection_pill", 1, 1)
                    .addNonBreakable("zpm3:drugs",              2, 1))
            .bonusGroup("souvenir_toxic_zone", 0.016f, (g) -> g
                    .addNonBreakable("minecraft:slime_ball", 3, 1)
                    .addNonBreakable("minecraft:glow_ink_sac", 2, 1)
            )
            .bonusGroup("lamps_toxic_zone", 0.028f, (g) -> g
                    .addNonBreakable("zpm3:wall_lamp", 9, 1)
                    .addNonBreakable("zpm3:block_lamp", 5, 1)
            )
            .build(new ZPLootTable.RollRules(0.86f, 1, 2, ZPRandomization.power(2.5f)));

    // ====================================================

    public static final ZPLootTable loot_radiation_zone = ZPLootTable.builder("loot_radiation_zone")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    new ZPLootTable.TableExtension("zpm3:loot_military_tier2",
                            new ZPLootTable.RollRules(0.28f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_hospital_tier2",
                            new ZPLootTable.RollRules(0.16f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_city_tier2",
                            new ZPLootTable.RollRules(0.06f, 1, 1, ZPRandomization.uniform()))
            )
            .commonGroup("acid_protection", 13,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(8.0f)), (g) -> g
                            .addBreakable("zpm3:acid_costume_helmet",      12, 0.312f, 0.679f, ZPRandomization.power(1.5f))
                            .addBreakable("zpm3:acid_costume_chestplate",  12, 0.312f, 0.679f, ZPRandomization.power(1.5f))
                            .addBreakable("zpm3:acid_costume_leggings",    12, 0.312f, 0.679f, ZPRandomization.power(1.5f))
                            .addBreakable("zpm3:acid_costume_boots",       12, 0.312f, 0.679f, ZPRandomization.power(1.5f))
                            .addBreakable("zpm3:oxygen",                     4, 0.549f, 0.94f)
            )
            .commonGroup("hazard_materials", 20,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:steel_black",       5, 1, 7)
                            .addNonBreakable("zpm3:steel_white",       5, 1, 7)
                            .addNonBreakable("zpm3:steel_green",       5, 1, 7)
                            .addNonBreakable("zpm3:steel_orange",      5, 1, 7)
                            .addNonBreakable("zpm3:steel_gray",        5, 1, 7)
                            .addNonBreakable("zpm3:steel_hazard",      6, 1, 7)
                            .addNonBreakable("zpm3:armored_glass",     4, 1, 7)
                            .addNonBreakable("zpm3:armored_glasspane",  4, 1, 7)
                            .addNonBreakable("zpm3:cement_material",    4, 1)
                            .addNonBreakable("zpm3:plate",               4, 1, 2)
            )
            .commonGroup("industrial_equipment", 12,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.75f)), (g) -> g
                            .addBreakable("zpm3:metal_cutters",  3, 0.462f, 0.802f)
                            .addBreakable("zpm3:wrench",         4, 0.462f, 0.844f)
                            .addNonBreakable("zpm3:barbared_wire", 4, 1, 4)
                            .addNonBreakable("minecraft:iron_bars", 3, 3, 10)
                            .addNonBreakable("minecraft:chain",     3, 3, 10)
                            .addNonBreakable("minecraft:iron_block", 2, 1, 2, ZPRandomization.power(14.0f))
                            .addNonBreakable("minecraft:copper_block", 2, 1, 2)
            )
            .commonGroup("lighting", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:block_lamp",  165, 1, 2)
                            .addNonBreakable("zpm3:wall_lamp",   297, 1, 2)
                            .addNonBreakable("minecraft:lantern", 231, 1, 2)
                            .addNonBreakable("minecraft:torch",   336, 1, 6)
            )
            .commonGroup("hazard_survival", 12,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:acid_bottle",              5, 1, 2, ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:water",                     4, 1, 2)
                            .addNonBreakable("minecraft:milk_bucket",         2, 1)
                            .addNonBreakable("minecraft:glass_bottle",        4, 1, 3)
                            .addNonBreakable("zpm3:zplague_syringe",           2, 1)
                            .addBreakable("zpm3:bandage",                      4, 0.549f, 0.94f)
                            .addNonBreakable("zpm3:aid_kit",                   1, 1)
            )
            .commonGroup("advanced_materials", 7,
                    new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(3.5f)), (g) -> g
                            .addNonBreakable("minecraft:obsidian",        3, 1, 6)
                            .addNonBreakable("minecraft:crying_obsidian", 2, 1, 3)
                            .addNonBreakable("minecraft:quartz",           3, 1, 6)
                            .addNonBreakable("minecraft:redstone",         4, 3, 13)
                            .addNonBreakable("minecraft:iron_ingot",        3, 1, 3)
                            .addNonBreakable("minecraft:gold_ingot",        1, 1, 1)
                            .addNonBreakable("zpm3:scrap_material",         4, 1, 5)
            )
            .commonGroup("hazard_construction", 10,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.75f)), (g) -> g
                            .addNonBreakable("minecraft:stone",       4, 3, 13)
                            .addNonBreakable("minecraft:iron_block",  2, 1, 2, ZPRandomization.power(14.0f))
                            .addNonBreakable("minecraft:obsidian",    2, 1, 3)
                            .addNonBreakable("zpm3:cement_material",  5, 1)
                            .addNonBreakable("zpm3:armored_glass",    4, 1, 4)
                            .addNonBreakable("zpm3:armored_glasspane", 3, 1, 4)
            )
            .bonusGroup("radiation_bonus", new ZPLootTable.RollRules(
                    0.011f, 1, 2, ZPRandomization.power(1.75f)), (g) -> g
                    .addNonBreakable("minecraft:netherite_scrap", 3, 1, 1)
                    .addNonBreakable("minecraft:diamond",        2, 1, 1)
                    .addNonBreakable("minecraft:emerald",        3, 1, 3)
                    .addNonBreakable("minecraft:gold_ingot",     2, 1, 2)
                    .addNonBreakable("zpm3:radiation_protection_pill", 1, 1)
                    .addNonBreakable("zpm3:acid_bucket", 2, 1)
            )
            .bonusGroup("souvenir_radiation_zone", 0.017f, (g) -> g
                    .addNonBreakable("minecraft:amethyst_shard", 4, 1)
                    .addNonBreakable("minecraft:experience_bottle", 1, 1)
            )
            .bonusGroup("radiation_field_kit", 0.025f, (g) -> g
                    .addNonBreakable("zpm3:radiation_protection_pill", 2, 1)
                    .addNonBreakable("minecraft:experience_bottle", 3, 1)
                    .addBreakable("zpm3:metal_cutters", 3, 0.48f, 0.78f)
            )
            .build(new ZPLootTable.RollRules(0.95f, 1, 3, ZPRandomization.power(2.87f)));

    // ====================================================

    public static final ZPLootTable loot_military_tier3 = ZPLootTable.builder("loot_military_tier3")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    new ZPLootTable.TableExtension("zpm3:loot_military_tier2_for_tier3",
                            new ZPLootTable.RollRules(0.25f, 1, 1, ZPRandomization.uniform()))
            )
            .commonGroup("elite_firearms", 16, (g) -> g
                    .addBreakable("zpm3:deagle",     5, 0.449f, 0.752f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 2, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:machinegun", 1, 0.13f, 0.3f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 13, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:mp5",        3, 0.366f, 0.662f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 9, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:m16",        3, 0.366f, 0.662f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 9, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:akm",        3, 0.325f, 0.619f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 9, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:mosin",      2, 0.204f, 0.488f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(1.25f)))
                    .addBreakable("zpm3:shotgun",    3, 0.405f, 0.883f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(1.5f)))
            )
            .commonGroup("ammunition", 25,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.6f)), (g) -> g
                            .addNonBreakable("zpm3:_deagle",     5, 14, 29, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_akm",        5, 14, 29, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_mp5",        4, 14, 29, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_shotgun",   3, 13, 28, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_machinegun", 3, 14, 29, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_m16",        5, 14, 29, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_uzi",        3, 14, 29, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_shotgun",        4, 6, 13, ZPRandomization.power(1.5f))
            )
            .commonGroup("night_vision", 4, (g) -> g
                    .addBreakable("zpm3:night_vision_goggles", 4, 0.40f, 1.0f)
            )
            .commonGroup("military_medical", 13,
                    new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(3.5f)), (g) -> g
                            .addNonBreakable("zpm3:radiation_protection_pill", 13, 1)
                            .addBreakable("zpm3:bandage", 96, 0.38f, 0.787f)
                            .addNonBreakable("zpm3:whiskey_medicine", 60, 1, 2)
                            .addNonBreakable("zpm3:vodka_medicine",   60, 1, 2)
                            .addNonBreakable("zpm3:drugs",             48, 1, 2)
                            .addBreakable("zpm3:aid_kit",               24, 0.38f, 0.873f)
            )
            .commonGroup("elite_equipment", 4,
                    new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(3.5f)), (g) -> g
                            .addBreakable("minecraft:diamond_sword",   3, 0.217f, 0.54f)
                            .addBreakable("minecraft:diamond_axe",     3, 0.217f, 0.54f)
                            .addBreakable("minecraft:diamond_pickaxe", 2, 0.187f, 0.497f)
                            .addBreakable("minecraft:diamond_shovel",  2, 0.187f, 0.497f)
                            .addBreakable("minecraft:diamond_helmet",      2, 0.156f, 0.461f)
                            .addBreakable("minecraft:diamond_chestplate",  2, 0.156f, 0.461f)
                            .addBreakable("minecraft:diamond_leggings",    2, 0.156f, 0.461f)
                            .addBreakable("minecraft:diamond_boots",       2, 0.156f, 0.461f)
            )
            .commonGroup("military_blocks", 17,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.75f)), (g) -> g
                            .addNonBreakable("zpm3:armored_glass",     28, 1, 6)
                            .addNonBreakable("zpm3:armored_glasspane", 28, 1, 6)
                            .addNonBreakable("zpm3:steel_black",        21, 1, 1)
                            .addNonBreakable("zpm3:steel_green",        21, 1, 1)
                            .addNonBreakable("zpm3:steel_gray",         21, 1, 1)
                            .addNonBreakable("zpm3:steel_hazard",       21, 1, 1)
                            .addNonBreakable("zpm3:steel_orange",       14, 1, 1)
                            .addNonBreakable("zpm3:steel_white",        14, 1, 1)
                            .addNonBreakable("zpm3:wall_lamp",           18, 1)
                            .addNonBreakable("zpm3:block_lamp",          10, 1)
                            .addNonBreakable("zpm3:sandbag",             28, 1, 6)
                            .addNonBreakable("zpm3:barbared_wire",       21, 1, 3)
                            .addNonBreakable("zpm3:chain_link",          21, 3, 13)
                            .addNonBreakable("minecraft:iron_bars",      21, 2, 7)
                            .addNonBreakable("minecraft:chain",          21, 2, 7)
            )
            .commonGroup("military_materials", 7,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:cement_material",  4, 1)
                            .addNonBreakable("zpm3:plate",             4, 1, 2)
                            .addNonBreakable("zpm3:scrap_material",   8, 1, 4, ZPRandomization.power(2.0f))
                            .addNonBreakable("minecraft:iron_ingot",  3, 1, 3, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:gold_ingot",  1, 1, 1)
                            .addNonBreakable("minecraft:diamond",     1, 1, 1)
                            .addNonBreakable("minecraft:emerald",     1, 1, 1)
            )
            .commonGroup("survival", 11,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("minecraft:golden_carrot", 3, 1, 4)
                            .addNonBreakable("minecraft:cooked_beef",   5, 1, 4)
                            .addNonBreakable("minecraft:cooked_mutton", 4, 1, 4)
                            .addNonBreakable("zpm3:water",               5, 1, 3)
                            .addNonBreakable("zpm3:chocolate",           4, 1, 3)
            )
            .bonusGroup("military_bonus", 0.00532f, (g) -> g
                    .addNonBreakable("zpm3:_deagle",  3, 16, 24)
                    .addNonBreakable("zpm3:_m16",     3, 16, 24)
                    .addNonBreakable("zpm3:_machinegun", 2, 16, 24)
                    .addNonBreakable("minecraft:diamond", 1, 1, 1)
                    .addNonBreakable("zpm3:cement_material", 3, 1))
            .bonusGroup("souvenir_military_tier3", 0.027f, (g) -> g
                    .addNonBreakable("minecraft:spyglass", 3, 1)
                    .addNonBreakable("minecraft:experience_bottle", 2, 1)
                    .addNonBreakable("minecraft:clock", 2, 1)
            )
            .bonusGroup("night_vision_military_tier3", 0.004f, (g) -> g
                    .addBreakable("zpm3:night_vision_goggles", 1, 0.40f, 1.0f)
            )
            .bonusGroup("gasmask_military_tier3", 0.011f, (g) -> g
                    .addBreakable("zpm3:gasmask", 1, 0.3f, 0.65f)
            )
            .bonusGroup("spare_ammo_military_tier3", 0.45f, (g) -> g
                    .addNonBreakable("zpm3:_akm", 1, 11, 20)
                    .addNonBreakable("zpm3:_m16", 1, 11, 20)
                    .addNonBreakable("zpm3:_mp5", 1, 11, 20)
                    .addNonBreakable("zpm3:_deagle", 1, 11, 20)
            )
            .build(new ZPLootTable.RollRules(0.96f, 1, 3, ZPRandomization.power(1.32f)));

    // ====================================================

    public static final ZPLootTable loot_military_tier2 = buildMilitaryTier2("loot_military_tier2", 0.10f, 0.60f, 3, 0.003f);
    // Tier 3 also rolls this pool. Keep inherited goggles within its durability range.
    private static final ZPLootTable loot_military_tier2_for_tier3 = buildMilitaryTier2("loot_military_tier2_for_tier3", 0.40f, 1.0f, 2, 0.002f);

    private static ZPLootTable buildMilitaryTier2(String id, float minVision, float maxVision, int nightVisionWeight, float nightVisionChance) {
        return ZPLootTable.builder(id)
                .extendBy(
                        ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                        new ZPLootTable.TableExtension("zpm3:loot_military_tier1",
                                new ZPLootTable.RollRules(0.31f, 1, 1, ZPRandomization.uniform()))
                )
                .commonGroup("camo_equipment", 19,
                        new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(3.5f)), (g) -> g
                                .addNonBreakable("zpm3:camo_snow",   5, 4, 14)
                                .addNonBreakable("zpm3:camo_sand",   5, 4, 14)
                                .addNonBreakable("zpm3:camo_forest", 6, 4, 14)
                                .addBreakable("zpm3:forest_helmet",      3, 0.275f, 0.618f)
                                .addBreakable("zpm3:forest_chestplate",  3, 0.275f, 0.618f)
                                .addBreakable("zpm3:forest_leggings",    3, 0.275f, 0.618f)
                                .addBreakable("zpm3:forest_boots",       3, 0.275f, 0.618f)
                                .addBreakable("zpm3:sand_helmet",        3, 0.275f, 0.618f)
                                .addBreakable("zpm3:sand_chestplate",    3, 0.275f, 0.618f)
                                .addBreakable("zpm3:sand_leggings",      3, 0.275f, 0.618f)
                                .addBreakable("zpm3:sand_boots",         3, 0.275f, 0.618f)
                                .addBreakable("zpm3:winter_helmet",      3, 0.247f, 0.575f)
                                .addBreakable("zpm3:winter_chestplate",  3, 0.247f, 0.575f)
                                .addBreakable("zpm3:winter_leggings",    3, 0.247f, 0.575f)
                                .addBreakable("zpm3:winter_boots",       3, 0.247f, 0.575f)
                )
                .commonGroup("firearms", 14, (g) -> g
                        .addBreakable("zpm3:akm",        6, 0.166f, 0.445f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 10, ZPRandomization.power(1.5f)))
                        .addBreakable("zpm3:m16",        6, 0.166f, 0.445f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 10, ZPRandomization.power(1.5f)))
                        .addBreakable("zpm3:deagle",     8, 0.166f, 0.445f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 2, ZPRandomization.power(1.5f)))
                        .addBreakable("zpm3:shotgun",    6, 0.125f, 0.357f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 1, ZPRandomization.power(1.5f)))
                        .addBreakable("zpm3:machinegun", 1, 0.06f, 0.14f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 9, ZPRandomization.power(1.5f)))
                )
                .commonGroup("ammunition", 23,
                        new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.6f)), (g) -> g
                                .addNonBreakable("zpm3:_machinegun", 4, 9, 23, ZPRandomization.power(1.5f))
                                .addNonBreakable("zpm3:_shotgun",    5, 8, 15, ZPRandomization.power(1.25f))
                                .addNonBreakable("zpm3:_m16",        5, 9, 30, ZPRandomization.power(1.5f))
                                .addNonBreakable("zpm3:_akm",        5, 9, 23, ZPRandomization.power(1.5f))
                                .addNonBreakable("zpm3:_deagle",     4, 9, 23, ZPRandomization.power(1.5f))
                )
                .commonGroup("night_vision", nightVisionWeight, (g) -> g
                        .addBreakable("zpm3:night_vision_goggles", 2, minVision, maxVision))
                .commonGroup("medical", 10,
                        new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                                .addNonBreakable("zpm3:anti_hunger_pill",   4, 1)
                                .addNonBreakable("zpm3:anti_headache_pill", 3, 1)
                                .addNonBreakable("zpm3:adrenaline_syringe", 2, 1)
                                .addNonBreakable("zpm3:morphine_syringe",   2, 1)
                                .addNonBreakable("zpm3:aid_kit",             1, 1)
                                .addNonBreakable("zpm3:drugs",               4, 1, 2)
                                .addBreakable("zpm3:bandage",                 5, 0.227f, 0.655f)
                )
                .commonGroup("military_equipment", 12,
                        new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.75f)), (g) -> g
                                .addBreakable("zpm3:metal_cutters", 21, 0.247f, 0.575f)
                                .addBreakable("zpm3:wrench",        28, 0.247f, 0.618f)
                                .addNonBreakable("zpm3:cement_material", 21, 1)
                                .addNonBreakable("zpm3:armored_glass",    28, 1, 6)
                                .addNonBreakable("zpm3:armored_glasspane", 28, 1, 6)
                                .addNonBreakable("zpm3:wall_lamp", 18, 1)
                                .addNonBreakable("zpm3:block_lamp", 10, 1)
                                .addNonBreakable("zpm3:steel_black",   14, 1, 1)
                                .addNonBreakable("zpm3:steel_green",   14, 1, 1)
                                .addNonBreakable("zpm3:steel_gray",    14, 1, 1)
                                .addNonBreakable("zpm3:steel_hazard",  14, 1, 1)
                                .addNonBreakable("zpm3:steel_orange",  14, 1, 1)
                                .addNonBreakable("zpm3:steel_white",   14, 1, 1)
                )
                .commonGroup("materials", 6,
                        new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                                .addNonBreakable("minecraft:leather",    8, 2, 6)
                                .addNonBreakable("minecraft:iron_ingot", 2, 1, 1, ZPRandomization.power(1.5f))
                                .addNonBreakable("minecraft:gold_ingot", 1, 1)
                                .addNonBreakable("minecraft:diamond",    1, 1)
                                .addNonBreakable("minecraft:emerald",    1, 1)
                )
                .commonGroup("survival", 12,
                        new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                                .addNonBreakable("minecraft:suspicious_stew", 2, 1)
                                .addNonBreakable("minecraft:golden_carrot",   2, 1, 2)
                                .addNonBreakable("minecraft:cooked_beef",     5, 1, 4)
                                .addNonBreakable("minecraft:cooked_mutton",   4, 1, 4)
                                .addNonBreakable("minecraft:cooked_chicken",  4, 1, 4)
                                .addNonBreakable("zpm3:water",                5, 1, 2)
                                .addNonBreakable("zpm3:chocolate",            3, 1, 2)
                )
                .bonusGroup("military_bonus", 0.00328f, (g) -> g
                        .addNonBreakable("zpm3:_machinegun", 2, 11, 25)
                        .addNonBreakable("zpm3:_m16",        3, 11, 25)
                        .addNonBreakable("zpm3:_akm",        3, 8, 18)
                        .addNonBreakable("zpm3:_deagle",     3, 8, 18)
                        .addNonBreakable("minecraft:diamond", 1, 1, 1)
                        .addNonBreakable("minecraft:gold_ingot", 1, 1, 1)
                        .addBreakable("zpm3:night_vision_goggles", 1, minVision, maxVision))
                .bonusGroup("souvenir_military_tier2", 0.018f, (g) -> g
                        .addNonBreakable("minecraft:spyglass", 2, 1)
                        .addNonBreakable("minecraft:compass", 3, 1)
                )
                .bonusGroup("night_vision_military_tier2", nightVisionChance, (g) -> g
                        .addBreakable("zpm3:night_vision_goggles", 1, minVision, maxVision)
                )
                .bonusGroup("gasmask_military_tier2", 0.008f, (g) -> g
                        .addBreakable("zpm3:gasmask", 1, 0.24f, 0.55f)
                )
                .bonusGroup("spare_ammo_military_tier2", 0.44f, (g) -> g
                        .addNonBreakable("zpm3:_akm", 1, 9, 16)
                        .addNonBreakable("zpm3:_m16", 1, 9, 16)
                        .addNonBreakable("zpm3:_shotgun", 1, 5, 9)
                        .addNonBreakable("zpm3:_deagle", 1, 9, 16)
                )
                .build(new ZPLootTable.RollRules(0.87f, 1, 2, ZPRandomization.power(2.8f)));
    }

    // ====================================================

    public static final ZPLootTable loot_military_tier1 = ZPLootTable.builder("loot_military_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("camo_equipment", 23,
                    new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(3.5f)), (g) -> g
                            .addNonBreakable("zpm3:camo_snow",   5, 2, 10)
                            .addNonBreakable("zpm3:camo_sand",   5, 2, 10)
                            .addNonBreakable("zpm3:camo_forest", 6, 2, 10)
                            .addBreakable("zpm3:forest_helmet",      3, 0.152f, 0.461f)
                            .addBreakable("zpm3:forest_chestplate",  3, 0.152f, 0.461f)
                            .addBreakable("zpm3:forest_leggings",    3, 0.152f, 0.461f)
                            .addBreakable("zpm3:forest_boots",       3, 0.152f, 0.461f)
                            .addBreakable("zpm3:sand_helmet",        3, 0.152f, 0.461f)
                            .addBreakable("zpm3:sand_chestplate",    3, 0.152f, 0.461f)
                            .addBreakable("zpm3:sand_leggings",      3, 0.152f, 0.461f)
                            .addBreakable("zpm3:sand_boots",         3, 0.152f, 0.461f)
                            .addBreakable("zpm3:winter_helmet",      3, 0.152f, 0.461f)
                            .addBreakable("zpm3:winter_chestplate",  3, 0.152f, 0.461f)
                            .addBreakable("zpm3:winter_leggings",    3, 0.152f, 0.461f)
                            .addBreakable("zpm3:winter_boots",       3, 0.152f, 0.461f)
            )
            .commonGroup("firearms", 12, (g) -> g
                    .addBreakable("zpm3:usp",    5, 0.225f, 0.505f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 4, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:uzi",    4, 0.393f, 0.779f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 11, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:mp5",    2, 0.16f, 0.425f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 11, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:mosin",  3, 0.131f, 0.389f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:shotgun",    1, 0.065f, 0.238f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(1.5f)))
                    .addBreakable("zpm3:iron_club", 4, 0.21f, 0.536f)
            )
            .commonGroup("ammunition", 23,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.6f)), (g) -> g
                            .addNonBreakable("zpm3:_usp",   5, 8, 29, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_uzi",   5, 8, 29, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_mp5",   4, 8, 29, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_mosin", 3, 4, 15, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_shotgun", 1, 3, 5, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:arrow", 5, 4, 17, ZPRandomization.power(1.5f))
            )
            .commonGroup("weapons", 7,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.5f)), (g) -> g
                            .addBreakable("minecraft:iron_sword",   3, 0.152f, 0.461f)
                            .addBreakable("minecraft:iron_axe",     4, 0.152f, 0.461f)
                            .addBreakable("minecraft:iron_pickaxe", 3, 0.152f, 0.461f)
                            .addBreakable("minecraft:bow",           3, 0.159f, 0.484f)
                            .addBreakable("minecraft:crossbow",      3, 0.159f, 0.484f)
                            .addBreakable("minecraft:shield",        3, 0.186f, 0.494f)
                            .addBreakable("minecraft:diamond_sword", 1, 0.05f, 0.20f)
                            .addBreakable("minecraft:diamond_axe",   1, 0.05f, 0.20f)
            )
            .commonGroup("field_equipment", 19,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.75f)), (g) -> g
                            .addNonBreakable("zpm3:sandbag",       155, 1, 5)
                            .addNonBreakable("zpm3:barbared_wire", 124, 1, 2)
                            .addNonBreakable("zpm3:chain_link",    124, 2, 10)
                            .addNonBreakable("minecraft:campfire", 63, 1)
                            .addNonBreakable("minecraft:torch",    127, 1, 4)
                            .addNonBreakable("minecraft:lantern",  62, 1, 2)
                            .addNonBreakable("minecraft:iron_bars", 62, 1, 5)
            )
            .commonGroup("survival", 16,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("minecraft:cooked_beef",   5, 1, 3)
                            .addNonBreakable("minecraft:cooked_mutton",  4, 1, 3)
                            .addNonBreakable("minecraft:cooked_chicken", 4, 1, 3)
                            .addNonBreakable("minecraft:cooked_rabbit",  3, 1, 2)
                            .addNonBreakable("zpm3:water",                5, 1, 2)
                            .addNonBreakable("zpm3:chocolate",            3, 1, 2)
            )
            .bonusGroup("military_bonus", 0.00459f, (g) -> g
                    .addNonBreakable("zpm3:_usp",       3, 11, 24)
                    .addNonBreakable("zpm3:_uzi",       3, 11, 24)
                    .addNonBreakable("zpm3:_mp5",       2, 11, 24)
                    .addNonBreakable("zpm3:_mosin",     2, 5, 12)
                    .addNonBreakable("zpm3:sandbag",     3, 3, 8)
                    .addNonBreakable("minecraft:iron_ingot", 1, 1, 1)
                    .addBreakable("minecraft:diamond_sword", 1, 0.084f, 0.226f))
            .bonusGroup("souvenir_military_tier1", 0.009f, (g) -> g
                    .addNonBreakable("minecraft:map", 2, 1)
                    .addNonBreakable("minecraft:paper", 3, 1)
            )
            .bonusGroup("gasmask_military_tier1", 0.005f, (g) -> g
                    .addBreakable("zpm3:gasmask", 1, 0.18f, 0.45f)
            )
            .bonusGroup("spare_ammo_military_tier1", 0.39f, (g) -> g
                    .addNonBreakable("zpm3:_usp", 1, 7, 13)
                    .addNonBreakable("zpm3:_uzi", 1, 7, 13)
                    .addNonBreakable("zpm3:_mosin", 1, 4, 7)
                    .addNonBreakable("zpm3:_shotgun", 1, 4, 7)
            )
            .build(new ZPLootTable.RollRules(0.82f, 1, 1, ZPRandomization.power(2f)));

    // ====================================================

    public static final ZPLootTable loot_submarine = ZPLootTable.builder("loot_submarine")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("radiation_protection", 13,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(8.0f)), (g) -> g
                            .addBreakable("zpm3:radiation_costume_helmet",      11, 0.092f, 0.456f, ZPRandomization.power(1.25f))
                            .addBreakable("zpm3:radiation_costume_chestplate",  11, 0.092f, 0.456f, ZPRandomization.power(1.25f))
                            .addBreakable("zpm3:radiation_costume_leggings",    11, 0.092f, 0.456f, ZPRandomization.power(1.25f))
                            .addBreakable("zpm3:radiation_costume_boots",       11, 0.092f, 0.456f, ZPRandomization.power(1.25f))
                            .addBreakable("zpm3:oxygen",                        5, 0.114f, 0.442f))
            .commonGroup("firearms", 9, (g) -> g
                    .addBreakable("zpm3:usp",     4, 0.402f, 0.681f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 4, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:colt",    4, 0.402f, 0.681f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 2, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:uzi",     3, 0.345f, 0.645f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 11, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:mp5",     1, 0.28f, 0.573f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 11, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:shotgun", 3, 0.309f, 0.609f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 2, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:mosin",   2, 0.065f, 0.301f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:akm",     1, 0.05f, 0.25f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 11, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:m16",     1, 0.05f, 0.25f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 11, ZPRandomization.power(2.0f))))
            .commonGroup("ammunition", 15,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.6f)), (g) -> g
                            .addNonBreakable("zpm3:_usp",        4, 6, 17, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_colt",       4, 6, 17, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_uzi",        4, 6, 17, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_deagle",     2, 3, 9, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_mp5",        3, 6, 17, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_shotgun",    4, 3, 12, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_mosin",      2, 3, 12, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_akm",        3, 6, 17, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_m16",        3, 6, 17, ZPRandomization.power(1.5f)))
            .commonGroup("medical", 15, (g) -> g
                    .addNonBreakable("zpm3:radiation_protection_pill", 13, 1)
                    .addNonBreakable("zpm3:zplague_syringe",           8, 1)
                    .addNonBreakable("zpm3:morphine_syringe",          12, 1)
                    .addNonBreakable("zpm3:anti_headache_pill",          12, 1)
                    .addNonBreakable("zpm3:anti_poison_pill",          12, 1)
                    .addNonBreakable("zpm3:anti_hunger_pill",          12, 1)
                    .addNonBreakable("zpm3:whiskey_medicine",          12, 1)
                    .addNonBreakable("zpm3:aid_kit",                    4, 1)
                    .addBreakable("zpm3:bandage",                       24, 0.385f, 0.885f)
                    .addNonBreakable("zpm3:drugs",                      12, 1, 2))
            .commonGroup("submarine_equipment", 15,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.75f)), (g) -> g
                            .addNonBreakable("zpm3:cement_material",  28, 1)
                            .addBreakable("zpm3:metal_cutters",        21, 0.22f, 0.549f)
                            .addBreakable("zpm3:wrench",               28, 0.22f, 0.584f)
                            .addNonBreakable("zpm3:plate",             28, 1, 1)
                            .addBreakable("zpm3:hatchet",              21, 0.271f, 0.621f)
                            .addBreakable("zpm3:sledgehammer",         14, 0.156f, 0.463f)
                            .addNonBreakable("zpm3:barbared_wire",     21, 1, 2)
                            .addNonBreakable("zpm3:chain_link",        28, 2, 10)
                            .addNonBreakable("zpm3:wall_lamp",         18, 1)
                            .addNonBreakable("zpm3:block_lamp",        10, 1)
                            .addNonBreakable("minecraft:iron_bars",    21, 1, 4)
                            .addNonBreakable("minecraft:chain",        21, 1, 4))
            .commonGroup("submarine_survival", 12,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:fried_tropical_fish", 8, 1, 3)
                            .addNonBreakable("zpm3:minecake",             25, 1, 3)
                            .addNonBreakable("zpm3:water",                 30, 1, 2)
                            .addNonBreakable("minecraft:dried_kelp",      25, 1, 4)
                            .addNonBreakable("minecraft:kelp",            20, 1, 4)
                            .addNonBreakable("minecraft:cooked_cod",      15, 1, 4)
                            .addNonBreakable("minecraft:cooked_salmon",   15, 1, 4)
                            .addNonBreakable("minecraft:glass_bottle",    20, 1, 3)
                            .addNonBreakable("minecraft:torch",            16, 1, 4)
                            .addNonBreakable("minecraft:lantern",          10, 1, 2))
            .commonGroup("submarine_misc", 10,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:compass",          3, 1)
                            .addNonBreakable("minecraft:clock",             2, 1)
                            .addNonBreakable("minecraft:map",               3, 1)
                            .addNonBreakable("minecraft:nautilus_shell",    3, 1, 1)
                            .addNonBreakable("minecraft:prismarine_shard",  3, 1, 4)
                            .addNonBreakable("minecraft:prismarine_crystals", 2, 1, 3)
                            .addNonBreakable("minecraft:sea_lantern",       2, 1, 2)
                            .addNonBreakable("minecraft:glass",              3, 1, 4))
            .bonusGroup("submarine_bonus", new ZPLootTable.RollRules(
                    0.0079f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addBreakable("minecraft:trident",       4, 0.157f, 0.4f)
                    .addNonBreakable("zpm3:_deagle",         6, 11, 23)
                    .addNonBreakable("zpm3:_shotgun",        6, 6, 12)
                    .addNonBreakable("zpm3:_mosin",          5, 6, 12)
                    .addNonBreakable("minecraft:nautilus_shell", 2, 1, 3)
                    .addNonBreakable("zpm3:radiation_protection_pill", 1, 1))
            .bonusGroup("souvenir_submarine", 0.029f, (g) -> g
                    .addNonBreakable("minecraft:nautilus_shell", 3, 1)
                    .addNonBreakable("minecraft:prismarine_crystals", 5, 1)
                    .addNonBreakable("minecraft:spyglass", 2, 1)
            )
            .build(new ZPLootTable.RollRules(0.95f, 1, 2, ZPRandomization.power(2.9f)));

    // ====================================================

    public static final ZPLootTable loot_ammunition_tier3 = ZPLootTable.builder("loot_ammunition_tier3")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("pistol_ammunition", 16,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.82f)), (g) -> g
                            .addNonBreakable("zpm3:_makarov",          3, 10, 23, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_handmade_pistol", 2, 7, 23, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_colt",            4, 10, 23, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_m1911",           4, 10, 23, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_usp",             4, 10, 23, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_deagle",          2, 7, 23, ZPRandomization.power(1.5f))
            )
            .commonGroup("smg_ammunition", 11,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.82f)), (g) -> g
                            .addNonBreakable("zpm3:_uzi",       5, 10, 23, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_mp5",       4, 10, 23, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_machinegun", 2, 10, 23, ZPRandomization.power(1.5f))
            )
            .commonGroup("rifle_ammunition", 13,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.82f)), (g) -> g
                            .addNonBreakable("zpm3:_akm", 3, 10, 23, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_m16", 3, 10, 23, ZPRandomization.power(1.5f))
            )
            .commonGroup("special_ammunition", 7,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:_shotgun", 4, 4, 12, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_mosin",   3, 4, 12, ZPRandomization.power(1.25f))
            )
            .commonGroup("arrows", 7,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:arrow", 6, 11, 24, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:tipped_arrow", 4, 5, 12, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:poison"))
                            .addNonBreakable("minecraft:tipped_arrow", 3, 5, 12, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:slowness"))
                            .addNonBreakable("minecraft:tipped_arrow", 3, 5, 12, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:weakness"))
                            .addNonBreakable("minecraft:tipped_arrow", 2, 5, 12, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:harming"))
            )
            .bonusGroup("ammunition_bonus", new ZPLootTable.RollRules(
                    0.00426f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("zpm3:_m1911",    3, 14, 22)
                    .addNonBreakable("zpm3:_usp",      3, 14, 22)
                    .addNonBreakable("zpm3:_uzi",      3, 14, 22)
                    .addNonBreakable("zpm3:_mp5",      2, 14, 22)
                    .addNonBreakable("zpm3:_akm",      2, 14, 22)
                    .addNonBreakable("zpm3:_m16",      2, 14, 22)
                    .addNonBreakable("zpm3:_machinegun", 1, 14, 22)
                    .addNonBreakable("zpm3:_shotgun",  2, 7, 11)
                    .addNonBreakable("zpm3:_mosin",    1, 7, 11)
            )
            .bonusGroup("souvenir_ammunition_tier3", 0.024f, (g) -> g
                    .addNonBreakable("minecraft:spectral_arrow", 4, 1)
                    .addNonBreakable("minecraft:experience_bottle", 1, 1)
            )
            .build(new ZPLootTable.RollRules(0.96f, 2, 4, ZPRandomization.power(3f)));

    // ====================================================

    public static final ZPLootTable loot_ammunition_tier2 = ZPLootTable.builder("loot_ammunition_tier2")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("pistol_ammunition", 18,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.82f)), (g) -> g
                            .addNonBreakable("zpm3:_makarov",          4, 8, 26, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_handmade_pistol", 2, 4, 13, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_colt",            5, 8, 26, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_m1911",           5, 8, 26, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_usp",             5, 8, 26, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_deagle",          2, 4, 13, ZPRandomization.power(1.5f))
            )
            .commonGroup("smg_ammunition", 13,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.82f)), (g) -> g
                            .addNonBreakable("zpm3:_uzi", 5, 8, 26, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_mp5", 4, 8, 26, ZPRandomization.power(1.5f))
            )
            .commonGroup("rifle_ammunition", 11,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:_akm",   4, 6, 20, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_m16",   3, 6, 20, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_mosin", 3, 4, 13, ZPRandomization.power(1.5f))
            )
            .commonGroup("shotgun_ammunition", 5,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.25f)), (g) -> g
                            .addNonBreakable("zpm3:_shotgun", 5, 3, 13, ZPRandomization.power(1.25f))
            )
            .commonGroup("arrows", 7,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:arrow", 7, 8, 25, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:tipped_arrow", 4, 3, 9, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:poison"))
                            .addNonBreakable("minecraft:tipped_arrow", 3, 3, 9, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:slowness"))
                            .addNonBreakable("minecraft:tipped_arrow", 3, 3, 9, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:weakness"))
                            .addNonBreakable("minecraft:tipped_arrow", 2, 3, 6, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:harming"))
            )
            .commonGroup("special_ammunition", 4,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:_deagle", 3, 6, 13, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_shotgun", 4, 4, 13, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_mosin",   2, 4, 13, ZPRandomization.power(1.25f))
            )
            .bonusGroup("ammunition_bonus", new ZPLootTable.RollRules(
                    0.00328f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("zpm3:_akm",     3, 11, 19)
                    .addNonBreakable("zpm3:_m16",     3, 11, 19)
                    .addNonBreakable("zpm3:_mp5",     3, 11, 25)
                    .addNonBreakable("zpm3:_shotgun", 2, 6, 12)
                    .addNonBreakable("zpm3:_mosin",   2, 6, 12)
                    .addNonBreakable("minecraft:tipped_arrow", 2, 6, 12,
                            nbt -> nbt.add("Potion", "minecraft:poison")))
            .bonusGroup("souvenir_ammunition_tier2", 0.017f, (g) -> g
                    .addNonBreakable("minecraft:spectral_arrow", 2, 1)
                    .addNonBreakable("minecraft:target", 3, 1)
            )
            .build(new ZPLootTable.RollRules(0.96f, 1, 3, ZPRandomization.power(2.08f)));

    // ====================================================

    public static final ZPLootTable loot_ammunition_tier1 = ZPLootTable.builder("loot_ammunition_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("pistol_ammunition", 25,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.82f)), (g) -> g
                            .addNonBreakable("zpm3:_makarov",          5, 5, 24, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_handmade_pistol", 4, 3, 13, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_colt",            5, 4, 20, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_m1911",           5, 5, 24, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_usp",             4, 4, 20, ZPRandomization.power(1.5f))
            )
            .commonGroup("smg_ammunition", 13,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:_uzi", 6, 4, 20, ZPRandomization.power(1.5f))
            )
            .commonGroup("special_ammunition", 7,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:_deagle", 3, 1, 7, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_shotgun", 4, 1, 3, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_mosin",   2, 1, 3, ZPRandomization.power(1.25f))
            )
            .commonGroup("arrows", 9,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:arrow", 8, 6, 23, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:tipped_arrow", 3, 1, 7, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:poison"))
                            .addNonBreakable("minecraft:tipped_arrow", 2, 3, 13, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:slowness"))
                            .addNonBreakable("minecraft:tipped_arrow", 1, 6, 13, ZPRandomization.power(1.5f),
                                    nbt -> nbt.add("Potion", "minecraft:weakness"))
            )
            .bonusGroup("ammunition_bonus", new ZPLootTable.RollRules(
                    0.00492f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("zpm3:_m1911", 3, 11, 23)
                    .addNonBreakable("zpm3:_usp", 3, 8, 19)
                    .addNonBreakable("zpm3:_uzi", 3, 8, 19)
                    .addNonBreakable("zpm3:_shotgun", 2, 1, 3)
                    .addNonBreakable("zpm3:_mosin", 1, 1, 3))
            .bonusGroup("souvenir_ammunition_tier1", 0.009f, (g) -> g
                    .addNonBreakable("minecraft:target", 1, 1)
            )
            .build(new ZPLootTable.RollRules(0.96f, 1, 3, ZPRandomization.power(2.15f)));

    // ====================================================

    public static final ZPLootTable loot_hospital_tier2 = ZPLootTable.builder("loot_hospital_tier2")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    new ZPLootTable.TableExtension("zpm3:loot_pharmacy_tier2",
                            new ZPLootTable.RollRules(0.0864f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_hospital_tier1",
                            new ZPLootTable.RollRules(0.432f, 1, 1, ZPRandomization.uniform()))
            )
            .commonGroup("medical", 50,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(3.25f)), (g) -> g
                            .addNonBreakable("zpm3:morphine_syringe",    40, 1)
                            .addNonBreakable("zpm3:anti_hunger_pill",    50, 1)
                            .addNonBreakable("zpm3:anti_headache_pill",    70, 1)
                            .addNonBreakable("zpm3:zplague_syringe",     30, 1)
                            .addNonBreakable("zpm3:antibiotics_syringe", 30, 1)
                            .addNonBreakable("zpm3:adrenaline_syringe",   20, 1)
                            .addBreakable("zpm3:aid_kit",                 20, 0.202f, 0.897f, ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:bandage",               180, 1, 2)
                            .addNonBreakable("zpm3:splint",                65, 1)
                            .addNonBreakable("zpm3:vitamin_pill", 11, 1)
            )
            .commonGroup("hospital_supplies", 15,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.75f)), (g) -> g
                            .addNonBreakable("minecraft:glass_bottle",  7, 1, 3)
                            .addNonBreakable("minecraft:paper",          5, 2, 7)
                            .addNonBreakable("minecraft:string",         4, 2, 5)
                            .addNonBreakable("minecraft:glass",          4, 2, 7)
                            .addNonBreakable("minecraft:water_bucket",   2, 1)
                            .addNonBreakable("minecraft:bucket",         3, 1)
            )
            .commonGroup("hospital_utility", 10,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:torch",        22, 2, 5)
                            .addNonBreakable("minecraft:lantern",      10, 1, 2)
                            .addNonBreakable("minecraft:white_bed",          10, 1)
                            .addNonBreakable("minecraft:chest",        5, 1)
                            .addNonBreakable("minecraft:barrel",       10, 1)
            )
            .commonGroup("materials", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:chisel_material", 3, 1)
                            .addNonBreakable("zpm3:scrap_material",  4, 1, 3, ZPRandomization.power(2.0f))
                            .addNonBreakable("minecraft:iron_nugget", 3, 1, 3, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:iron_ingot",  1, 1, 1, ZPRandomization.power(1.5f))
            )
            .commonGroup("hospital_food", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("minecraft:mushroom_stew",  4, 1)
                            .addNonBreakable("minecraft:beetroot_soup",  4, 1)
                            .addNonBreakable("minecraft:rabbit_stew",    2, 1)
                            .addNonBreakable("zpm3:water",                6, 1, 2)
            )
            .commonGroup("radiation_protection", 1,
                    new ZPLootTable.RollRules(1.0f, 1, 1, ZPRandomization.power(4.0f)), (g) -> g
                            .addNonBreakable("zpm3:radiation_protection_pill", 2, 1)
            )
            .bonusGroup("hospital_tier2_bonus", new ZPLootTable.RollRules(0.00498f, 1, 2, ZPRandomization.power(4.0f)), (g) -> g
                    .addNonBreakable("zpm3:vitamin_pill", 2, 1)
                    .addNonBreakable("zpm3:morphine_syringe",      1, 1)
                    .addNonBreakable("zpm3:antibiotics_syringe",   2, 1)
                    .addNonBreakable("zpm3:adrenaline_syringe",    1, 1)
                    .addNonBreakable("zpm3:zplague_syringe",       1, 1)
                    .addNonBreakable("zpm3:aid_kit",               1, 1)
                    .addNonBreakable("zpm3:radiation_protection_pill", 1, 1)
            )
            .bonusGroup("souvenir_hospital_tier2", 0.024f, (g) -> g
                    .addNonBreakable("minecraft:experience_bottle", 1, 1)
                    .addNonBreakable("minecraft:writable_book", 3, 1)
                    .addNonBreakable("minecraft:honey_bottle", 4, 1)
            )
            .bonusGroup("trauma_hospital_tier2", 0.057f, (g) -> g
                    .addBreakable("zpm3:bandage", 12, 0.28f, 0.68f)
                    .addNonBreakable("zpm3:splint", 10, 1)
            )
            .build(new ZPLootTable.RollRules(0.84f, 1, 2, ZPRandomization.power(2.65f)));

    // ====================================================

    public static final ZPLootTable loot_hospital_tier1 = ZPLootTable.builder("loot_hospital_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    new ZPLootTable.TableExtension("zpm3:loot_pharmacy_tier1",
                            new ZPLootTable.RollRules(0.226f, 1, 1, ZPRandomization.uniform()))
            )
            .commonGroup("medical", 43, (g) -> g
                    .addBreakable("zpm3:bandage", 18, 0.127f, 0.46f)
                    .addNonBreakable("zpm3:splint", 11, 1)
                    .addNonBreakable("zpm3:antibiotics_syringe", 2, 1)
                    .addNonBreakable("zpm3:anti_headache_pill",    7, 1)
                    .addNonBreakable("zpm3:vodka_medicine", 4, 1)
                    .addNonBreakable("zpm3:better_vision_pill", 3, 1)
                    .addNonBreakable("zpm3:morphine_syringe", 5, 1)
                    .addBreakable("zpm3:aid_kit", 1, 0f, 0.929f, ZPRandomization.power(1.5f))
            )
            .commonGroup("hospital_food", 15,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("minecraft:mushroom_stew", 4, 1)
                            .addNonBreakable("minecraft:beetroot_soup", 4, 1)
                            .addNonBreakable("minecraft:rabbit_stew", 2, 1)
                            .addNonBreakable("minecraft:pufferfish", 1, 1)
            )
            .commonGroup("hospital_tools", 10, (g) -> g
                    .addBreakable("zpm3:cleaver", 4, 0.26f, 0.644f)
                    .addBreakable("minecraft:stone_axe", 4, 0.302f, 0.694f)
                    .addBreakable("minecraft:iron_axe", 2, 0.129f, 0.439f)
                    .addBreakable("minecraft:shears", 2, 0.169f, 0.51f)
            )
            .commonGroup("clothing", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addBreakable("minecraft:leather_helmet",    3, 0.169f, 0.46f)
                            .addBreakable("minecraft:leather_chestplate", 3, 0.169f, 0.46f)
                            .addBreakable("minecraft:leather_leggings",   3, 0.169f, 0.46f)
                            .addBreakable("minecraft:leather_boots",      3, 0.169f, 0.46f)
            )
            .commonGroup("materials", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:chisel_material", 3, 1)
                            .addNonBreakable("zpm3:scrap_material",  4, 1, 4, ZPRandomization.power(2.0f))
                            .addNonBreakable("minecraft:glass_bottle", 6, 1, 4)
                            .addNonBreakable("minecraft:glass",         3, 2, 5)
                            .addNonBreakable("minecraft:paper",         4, 2, 7)
            )
            .commonGroup("hospital_utility", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:water_bucket", 22, 1)
                            .addNonBreakable("minecraft:bucket",       33, 1)
                            .addNonBreakable("minecraft:torch",       48, 1, 4)
                            .addNonBreakable("minecraft:lantern",     22, 1)
                            .addNonBreakable("minecraft:white_bed",         22, 1)
            )
            .bonusGroup("hospital_bonus", 0.00528f, (g) -> g
                    .addNonBreakable("zpm3:morphine_syringe",      1, 1)
                    .addNonBreakable("zpm3:antibiotics_syringe",   2, 1)
                    .addNonBreakable("zpm3:aid_kit",               1, 1)
                    .addNonBreakable("zpm3:better_vision_pill",    2, 1)
                    .addNonBreakable("zpm3:chisel_material",       2, 1)
            )
            .bonusGroup("souvenir_hospital_tier1", 0.012f, (g) -> g
                    .addNonBreakable("minecraft:writable_book", 1, 1)
                    .addNonBreakable("minecraft:paper", 3, 1)
            )
            .bonusGroup("trauma_hospital_tier1", 0.045f, (g) -> g
                    .addBreakable("zpm3:bandage", 12, 0.28f, 0.68f)
                    .addNonBreakable("zpm3:splint", 10, 1)
            )
            .build(new ZPLootTable.RollRules(0.74f, 1, 1, ZPRandomization.power(2.5f)));

    // ====================================================

    public static final ZPLootTable loot_pharmacy_tier2 = ZPLootTable.builder("loot_pharmacy_tier2")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    new ZPLootTable.TableExtension("zpm3:loot_city_tier1",
                            new ZPLootTable.RollRules(0.6104f, 1, 1, ZPRandomization.uniform()))
            )
            .commonGroup("medicine", 38,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:anti_headache_pill", 24, 1)
                            .addNonBreakable("zpm3:anti_hunger_pill", 21, 1)
                            .addNonBreakable("zpm3:anti_poison_pill", 21, 1)
                            .addBreakable("zpm3:bandage", 14, 0.16f, 0.629f)
                            .addNonBreakable("zpm3:splint", 12, 1)
                            .addNonBreakable("zpm3:vodka_medicine", 12, 1)
                            .addNonBreakable("zpm3:antibiotics_syringe", 9, 1)
            )
            .commonGroup("advanced_medicine", 7,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(4.0f)), (g) -> g
                            .addNonBreakable("zpm3:better_vision_pill", 16, 1)
                            .addNonBreakable("zpm3:vitamin_pill", 9, 1)
                            .addNonBreakable("zpm3:drugs", 8, 1)
            )
            .commonGroup("pharmacy_utility", 15,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:glass_bottle", 40, 1, 3)
                            .addNonBreakable("minecraft:paper", 30, 2, 8)
                            .addNonBreakable("minecraft:string", 25, 2, 7)
                            .addNonBreakable("minecraft:glass", 20, 2, 7)
                            .addNonBreakable("minecraft:sugar", 20, 1, 3)
                            .addNonBreakable("minecraft:leather", 15, 1, 3)
                            .addNonBreakable("minecraft:water_bucket", 10, 1)
                            .addNonBreakable("minecraft:torch", 16, 1, 3)
            )
            .commonGroup("materials", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:iron_nugget", 16, 1, 4, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:iron_ingot", 4, 1, 1, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:coal", 13, 1, 3, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:scrap_material", 16, 1, 3, ZPRandomization.power(2.0f))
            )
            .commonGroup("containers", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:bucket", 3, 1)
                            .addNonBreakable("minecraft:cauldron", 1, 1)
                            .addNonBreakable("minecraft:chest", 1, 1)
            )
            .bonusGroup("pharmacy_bonus", 0.00672f, (g) -> g
                    .addNonBreakable("zpm3:antibiotics_syringe", 15, 1)
                    .addNonBreakable("zpm3:better_vision_pill", 10, 1)
                    .addNonBreakable("zpm3:vitamin_pill", 10, 1)
                    .addNonBreakable("zpm3:aid_kit", 5, 1)
                    .addNonBreakable("zpm3:bandage", 14, 1, 3)
            )
            .bonusGroup("souvenir_pharmacy_tier2", 0.018f, (g) -> g
                    .addNonBreakable("minecraft:honey_bottle", 3, 1)
                    .addNonBreakable("minecraft:experience_bottle", 1, 1)
            )
            .build(new ZPLootTable.RollRules(
                    0.74f, 1, 3, ZPRandomization.power(2.75f)));

    // ====================================================

    public static final ZPLootTable loot_pharmacy_tier1 = ZPLootTable.builder("loot_pharmacy_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    new ZPLootTable.TableExtension("zpm3:loot_city_tier1", new ZPLootTable.RollRules(0.276f, 1, 1, ZPRandomization.uniform()))
            )
            .commonGroup("medical_supplies", 52, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(4.0f)), (g) -> g
                    .addBreakable("zpm3:bandage", 16, 0.092f, 0.66f)
                    .addNonBreakable("zpm3:splint", 10, 1)
                    .addNonBreakable("zpm3:anti_headache_pill", 10, 1)
                    .addNonBreakable("zpm3:anti_poison_pill", 7, 1)
                    .addNonBreakable("zpm3:vodka_medicine", 1, 1)
            )
            .commonGroup("medicine_rare", 7, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.5f)), (g) -> g
                    .addNonBreakable("zpm3:anti_hunger_pill", 4, 1)
                    .addNonBreakable("zpm3:antibiotics_syringe", 1, 1)
            )
            .commonGroup("pharmacy_utility", 12, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:glass_bottle", 6, 1, 3)
                    .addNonBreakable("minecraft:paper", 5, 2, 7)
                    .addNonBreakable("minecraft:string", 4, 2, 5)
                    .addNonBreakable("minecraft:glass", 3, 2, 5)
                    .addNonBreakable("minecraft:leather", 3, 1, 3)
                    .addNonBreakable("minecraft:sugar", 4, 1, 4)
                    .addNonBreakable("minecraft:spider_eye", 2, 1, 2)
            )
            .commonGroup("basic_supplies", 10, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("zpm3:water", 35, 1, 2)
                    .addNonBreakable("minecraft:coal", 24, 1, 3)
                    .addNonBreakable("minecraft:charcoal", 24, 1, 3)
            )
            .bonusGroup("pharmacy_bonus", 0.0072f, (g) -> g
                    .addNonBreakable("zpm3:antibiotics_syringe", 5, 1)
                    .addNonBreakable("zpm3:anti_hunger_pill", 15, 1)
                    .addNonBreakable("zpm3:anti_poison_pill", 25, 1)
                    .addNonBreakable("zpm3:anti_headache_pill", 25, 1)
                    .addBreakable("zpm3:bandage", 18, 0.352f, 0.66f))
            .bonusGroup("souvenir_pharmacy_tier1", 0.009f, (g) -> g
                    .addNonBreakable("minecraft:glass_bottle", 2, 1)
                    .addNonBreakable("minecraft:honeycomb", 1, 1)
            )
            .build(new ZPLootTable.RollRules(0.65f, 1, 2, ZPRandomization.power(4f)));

    // ====================================================

    public static final ZPLootTable loot_fishing_tier2 = ZPLootTable.builder("loot_fishing_tier2")
            .extendBy(new ZPLootTable.TableExtension("zpm3:loot_fishing_tier1", new ZPLootTable.RollRules(0.0888f, 1, 1, ZPRandomization.uniform())),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_village_tier3"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("aqualung", 17, new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(6f)), (g) -> g
                    .addBreakable("zpm3:aqualung_costume_helmet", 2, 0.26f, 0.64f, ZPRandomization.power(1.55f))
                    .addBreakable("zpm3:aqualung_costume_chestplate", 2, 0.26f, 0.64f, ZPRandomization.power(1.55f))
                    .addBreakable("zpm3:aqualung_costume_leggings", 2, 0.26f, 0.64f, ZPRandomization.power(1.55f))
                    .addBreakable("zpm3:aqualung_costume_boots", 2, 0.26f, 0.64f, ZPRandomization.power(1.55f))
                    .addBreakable("zpm3:oxygen", 4, 0.252f, 0.637f, ZPRandomization.power(2.0f))
            )
            .commonGroup("fishing", 38, new ZPLootTable.RollRules(1.0f, 2, 4, ZPRandomization.power(1.75f)), (g) -> g
                    .addBreakable("minecraft:fishing_rod", 8, 0.294f, 0.729f)
                    .addNonBreakable("zpm3:fried_tropical_fish", 4, 1, 2)
                    .addNonBreakable("minecraft:cod", 8, 1, 3)
                    .addNonBreakable("minecraft:salmon", 8, 1, 3)
                    .addNonBreakable("minecraft:tropical_fish", 4, 1, 3)
                    .addNonBreakable("minecraft:pufferfish", 3, 1, 2)
                    .addNonBreakable("minecraft:kelp", 7, 3, 10)
                    .addNonBreakable("minecraft:dried_kelp", 5, 2, 7)
                    .addNonBreakable("minecraft:water_bucket", 4, 1)
                    .addNonBreakable("minecraft:bucket", 5, 1)
                    .addNonBreakable("minecraft:glass", 5, 3, 10)
                    .addNonBreakable("minecraft:string", 6, 3, 10)
            )
            .commonGroup("marine_materials", 18, new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:prismarine_shard", 5, 2, 7)
                    .addNonBreakable("minecraft:prismarine_crystals", 3, 1, 4)
                    .addNonBreakable("minecraft:sea_pickle", 5, 1, 3)
                    .addNonBreakable("minecraft:dead_tube_coral", 3, 1, 3)
                    .addNonBreakable("minecraft:dead_brain_coral", 3, 1, 3)
                    .addNonBreakable("minecraft:dead_bubble_coral", 3, 1, 3)
                    .addNonBreakable("minecraft:dead_fire_coral", 3, 1, 3)
                    .addNonBreakable("minecraft:dead_horn_coral", 3, 1, 3)
                    .addNonBreakable("minecraft:nautilus_shell", 2, 1)
            )
            .commonGroup("survival", 22, new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                    .addNonBreakable("zpm3:water", 161, 1, 3)
                    .addNonBreakable("minecraft:lantern", 92, 1, 2)
                    .addNonBreakable("zpm3:lantern2", 138, 1, 4)
                    .addNonBreakable("minecraft:torch", 146, 2, 7)
                    .addNonBreakable("zpm3:torch2", 73, 1, 3)
                    .addNonBreakable("minecraft:scaffolding", 69, 2, 7)
                    .addNonBreakable("minecraft:lead", 92, 1)
                    .addNonBreakable("minecraft:campfire", 32, 1)
            )
            .commonGroup("utility", 14, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:compass", 3, 1)
                    .addNonBreakable("minecraft:map", 3, 1)
                    .addNonBreakable("minecraft:clock", 2, 1)
                    .addNonBreakable("minecraft:oak_boat", 3, 1)
                    .addNonBreakable("minecraft:chest", 2, 1)
                    .addNonBreakable("minecraft:barrel", 2, 1)
                    .addNonBreakable("minecraft:lead", 3, 1)
            )
            .commonGroup("materials", 12, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:string", 54, 2, 9)
                    .addNonBreakable("minecraft:iron_nugget", 36, 1, 5, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:iron_ingot", 9, 1, 2,ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:copper_ingot", 27, 1, 3, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:coal", 29, 1, 4, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:scrap_material", 36, 1, 4, ZPRandomization.power(2.0f))
            )
            .bonusGroup("fishing_tier2_bonus", new ZPLootTable.RollRules(
                    0.00516f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:nautilus_shell", 3, 1, 2)
                    .addNonBreakable("minecraft:prismarine_shard", 5, 3, 10)
                    .addNonBreakable("minecraft:prismarine_crystals", 3, 2, 7)
                    .addNonBreakable("minecraft:gold_nugget", 4, 2, 5)
                    .addNonBreakable("minecraft:emerald", 1, 1)
                    .addNonBreakable("minecraft:sea_lantern", 2, 1, 2)
            )
            .bonusGroup("souvenir_fishing_tier2", 0.03f, (g) -> g
                    .addNonBreakable("minecraft:nautilus_shell", 2, 1)
                    .addNonBreakable("minecraft:name_tag", 2, 1)
                    .addNonBreakable("minecraft:tropical_fish", 4, 1)
            )
            .build(new ZPLootTable.RollRules(0.83f, 1, 2, ZPRandomization.power(2.7f)));

    // ====================================================

    public static final ZPLootTable loot_fishing_tier1 = ZPLootTable.builder("loot_fishing_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_village_tier2")
            )
            .commonGroup("aqualung", 9, (g) -> g
                    .addBreakable("zpm3:aqualung_costume_helmet",      1, 0.09f, 0.32f)
                    .addBreakable("zpm3:aqualung_costume_chestplate",  1, 0.09f, 0.32f)
                    .addBreakable("zpm3:aqualung_costume_leggings",    1, 0.09f, 0.32f)
                    .addBreakable("zpm3:aqualung_costume_boots",       1, 0.09f, 0.32f)
                    .addBreakable("zpm3:oxygen",                       3, 0.05f, 0.296f)
            )
            .commonGroup("fishing", 35,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.75f)), (g) -> g
                            .addBreakable("minecraft:fishing_rod", 8, 0.177f, 0.672f)
                            .addNonBreakable("zpm3:fried_tropical_fish", 2, 1)
                            .addNonBreakable("minecraft:cod",       8, 1, 3)
                            .addNonBreakable("minecraft:salmon",    7, 1, 3)
                            .addNonBreakable("minecraft:tropical_fish", 3, 1, 2)
                            .addNonBreakable("minecraft:pufferfish",   2, 1)
                            .addNonBreakable("minecraft:kelp",          5, 2, 7)
                            .addNonBreakable("minecraft:dried_kelp",    4, 1, 5)
                            .addNonBreakable("minecraft:water_bucket",   3, 1)
                            .addNonBreakable("minecraft:bucket",        4, 1)
            )
            .commonGroup("survival", 25,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:water",             28, 1, 3)
                            .addNonBreakable("minecraft:lantern",      20, 1, 2)
                            .addNonBreakable("zpm3:lantern2",           20, 1, 4)
                            .addNonBreakable("minecraft:torch",        26, 2, 5)
                            .addNonBreakable("zpm3:torch2",             13, 1, 2)
                            .addNonBreakable("minecraft:glass",         16, 2, 5)
                            .addNonBreakable("minecraft:scaffolding",   12, 2, 7)
                            .addNonBreakable("minecraft:lead",          12, 1)
            )
            .commonGroup("utility", 15,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:compass",       3, 1)
                            .addNonBreakable("minecraft:map",           3, 1)
                            .addNonBreakable("minecraft:clock",         1, 1)
                            .addNonBreakable("minecraft:glass",         5, 2, 5)
                            .addNonBreakable("minecraft:oak_boat",      2, 1)
                            .addNonBreakable("minecraft:string",        5, 2, 7)
            )
            .commonGroup("materials", 10,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:string",       54, 2, 7)
                            .addNonBreakable("minecraft:iron_nugget",  36, 1, 5, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:iron_ingot",   9, 1, 1, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:coal",         29, 1, 4, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:scrap_material",    36, 1, 4, ZPRandomization.power(2.0f))
            )
            .bonusGroup("fishing_bonus", new ZPLootTable.RollRules(
                    0.00728f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:nautilus_shell",  2, 1)
                    .addNonBreakable("minecraft:prismarine_shard", 3, 1, 4)
                    .addNonBreakable("minecraft:gold_nugget",    3, 1, 5)
                    .addNonBreakable("minecraft:emerald",         1, 1)
            )
            .bonusGroup("souvenir_fishing_tier1", 0.015f, (g) -> g
                    .addNonBreakable("minecraft:lily_pad", 4, 1)
                    .addNonBreakable("minecraft:string", 2, 1)
                    .addNonBreakable("minecraft:nautilus_shell", 1, 1)
            )
            .build(new ZPLootTable.RollRules(0.81f, 1, 1, ZPRandomization.power(3.0f)));

    // ====================================================

    public static final ZPLootTable loot_police_tier3 = ZPLootTable.builder("loot_police_tier3")
            .extendBy(
                    new ZPLootTable.TableExtension("zpm3:loot_police_tier2_for_tier3", new ZPLootTable.RollRules(0.34f, 1, 1, ZPRandomization.uniform())),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_city_tier3"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("firearms_pistols", 13, (g) -> g
                    .addBreakable("zpm3:makarov",  4, 0.561f, 0.825f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 2, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:usp",      5, 0.521f, 0.868f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 3, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:m1911",     4, 0.521f, 0.782f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 2, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:colt",      4, 0.521f, 0.782f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:handmade_pistol", 1, 0.399f, 0.696f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(2.0f))))
            .commonGroup("firearms_automatic", 6, (g) -> g
                    .addBreakable("zpm3:uzi", 4, 0.399f, 0.868f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 9, ZPRandomization.power(2.0f)))
                    .addBreakable("zpm3:mp5", 1, 0.399f, 0.868f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 6, ZPRandomization.power(1.5f))))
            .commonGroup("firearms_special", 5, (g) -> g
                    .addBreakable("zpm3:shotgun", 3, 0.399f, 0.868f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(1.5f)))
                    .addBreakable("zpm3:mosin", 1, 0.24f, 0.52f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(1.5f))))
            .commonGroup("ammunition", 27,
                    new ZPLootTable.RollRules(
                            1f, 1, 3, ZPRandomization.power(2f)), (g) -> g
                            .addNonBreakable("zpm3:_makarov",         5, 14, 32,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_usp",             6, 14, 32,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_m1911",           5, 14, 32,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_colt",            5, 5, 17,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_uzi",             6, 14, 32,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:_shotgun",         4, 3, 14,
                                    ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_mp5",             3, 11, 24,
                                    ZPRandomization.power(1.25f))
                            .addNonBreakable("zpm3:_mosin",           2, 3, 5,
                                    ZPRandomization.power(1.5f)))
            .commonGroup("equipment", 10, (g) -> g
                    .addBreakable("minecraft:iron_helmet",      2, 0.32f, 0.633f)
                    .addBreakable("minecraft:iron_chestplate",  2, 0.32f, 0.633f)
                    .addBreakable("minecraft:iron_leggings",    2, 0.32f, 0.633f)
                    .addBreakable("minecraft:iron_boots",       2, 0.32f, 0.633f)
                    .addBreakable("minecraft:chainmail_helmet",     2, 0.387f, 0.67f)
                    .addBreakable("minecraft:chainmail_chestplate", 2, 0.387f, 0.67f)
                    .addBreakable("minecraft:chainmail_leggings",   2, 0.387f, 0.67f)
                    .addBreakable("minecraft:chainmail_boots",      2, 0.387f, 0.67f)
                    .addBreakable("minecraft:shield", 3, 0.32f, 0.67f))
            .commonGroup("tools", 7, (g) -> g
                    .addBreakable("minecraft:iron_axe",      3, 0.32f, 0.67f)
                    .addBreakable("minecraft:iron_pickaxe", 2, 0.284f, 0.633f)
                    .addBreakable("minecraft:iron_shovel",  2, 0.32f, 0.67f)
                    .addBreakable("minecraft:iron_sword",   1, 0.32f, 0.67f)
                    .addBreakable("zpm3:iron_club",          2, 0.32f, 0.67f))
            .commonGroup("survival", 8,
                    new ZPLootTable.RollRules(
                            1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:drugs",           2, 1)
                            .addNonBreakable("zpm3:water",           5, 1, 2)
                            .addNonBreakable("zpm3:soda",            3, 1, 2)
                            .addNonBreakable("zpm3:mysterious_can",  3, 1, 2)
                            .addNonBreakable("zpm3:peaches",         3, 1, 2)
                            .addNonBreakable("zpm3:bean",             3, 1, 2)
                            .addBreakable("zpm3:bandage",             3, 0.19f, 0.614f)
                            .addNonBreakable("zpm3:splint",           2, 1))
            .commonGroup("materials", 7,
                    new ZPLootTable.RollRules(
                            1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:iron_ingot",  3, 1, 2,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:iron_nugget", 5, 1, 6,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:gold_ingot",  1, 1)
                            .addNonBreakable("minecraft:gold_nugget", 3, 1, 4,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:scrap_material",   4, 1, 4,
                                    ZPRandomization.power(2.0f)))
            .commonGroup("utility", 8,
                    new ZPLootTable.RollRules(
                            1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:compass",        2, 1)
                            .addNonBreakable("minecraft:clock",          2, 1)
                            .addNonBreakable("minecraft:map",            2, 1)
                            .addNonBreakable("minecraft:name_tag",       2, 1)
                            .addNonBreakable("minecraft:writable_book",  1, 1))
            .bonusGroup("police_tier3_bonus", new ZPLootTable.RollRules(
                    0.00216f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:gold_ingot",  1, 1, 1)
                    .addNonBreakable("minecraft:emerald",     2, 1, 1)
                    .addNonBreakable("minecraft:iron_ingot",  3, 1, 2)
                    .addNonBreakable("zpm3:_mp5",             3, 2, 6,
                            ZPRandomization.power(1.25f))
                    .addNonBreakable("zpm3:_shotgun",         3, 2, 5,
                            ZPRandomization.power(1.25f)))
            .bonusGroup("night_vision_police_tier3", 0.002f, (g) -> g
                    .addBreakable("zpm3:night_vision_goggles", 1, 0.15f, 0.40f)
            )
            .bonusGroup("gasmask_police_tier3", 0.014f, (g) -> g
                    .addBreakable("zpm3:gasmask", 1, 0.28f, 0.65f)
            )
            .bonusGroup("souvenir_police_tier3", 0.023f, (g) -> g
                    .addNonBreakable("minecraft:spyglass", 2, 1)
                    .addNonBreakable("minecraft:name_tag", 3, 1)
                    .addNonBreakable("minecraft:clock", 3, 1)
            )
            .bonusGroup("spare_ammo_police_tier3", 0.425f, (g) -> g
                    .addNonBreakable("zpm3:_usp", 1, 10, 18)
                    .addNonBreakable("zpm3:_mp5", 1, 10, 18)
                    .addNonBreakable("zpm3:_shotgun", 1, 6, 11)
                    .addNonBreakable("zpm3:_uzi", 1, 10, 18)
            )
            .build(new ZPLootTable.RollRules(
                    0.77f, 1, 3, ZPRandomization.power(2.25f)));

    // ====================================================

    public static final ZPLootTable loot_police_tier2 = buildPoliceTier2("loot_police_tier2", 0.07f, 0.19f);
    // Tier 3 also rolls this pool. Keep inherited goggles within its durability range.
    private static final ZPLootTable loot_police_tier2_for_tier3 = buildPoliceTier2("loot_police_tier2_for_tier3", 0.15f, 0.40f);

    private static ZPLootTable buildPoliceTier2(String id, float minVision, float maxVision) {
        return ZPLootTable.builder(id)
                .extendBy(
                        ZPLootTable.TableExtension.defaultInst("zpm3:loot_city_tier2"),
                        ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                        new ZPLootTable.TableExtension(
                                "zpm3:loot_police_tier1",
                                new ZPLootTable.RollRules(
                                        0.3f, 1, 1, ZPRandomization.uniform()))
                )
                .commonGroup("firearms_pistols", 11, (g) -> g
                        .addBreakable("zpm3:colt", 3, 0.412f, 0.708f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 2, ZPRandomization.power(2.0f)))
                        .addBreakable("zpm3:usp", 5, 0.371f, 0.662f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 2, ZPRandomization.power(2.0f)))
                        .addBreakable("zpm3:uzi", 5, 0.204f, 0.441f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 3, ZPRandomization.power(2.0f))))
                .commonGroup("firearms_special", 4, (g) -> g
                        .addBreakable("zpm3:shotgun", 2, 0.12f, 0.441f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 1, ZPRandomization.power(1.5f)))
                        .addBreakable("zpm3:mp5", 1, 0.12f, 0.441f,
                                nbt -> nbt.addRandom(
                                        "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                        0, 2, ZPRandomization.power(1.5f))))
                .commonGroup("ammunition", 27,
                        new ZPLootTable.RollRules(
                                1f, 1, 3, ZPRandomization.power(2f)), (g) -> g
                                .addNonBreakable("zpm3:_usp",             5, 9, 17,
                                        ZPRandomization.power(1.5f))
                                .addNonBreakable("zpm3:_colt",            4, 9, 15,
                                        ZPRandomization.power(1.5f))
                                .addNonBreakable("zpm3:_uzi",             5, 9, 18,
                                        ZPRandomization.power(1.5f))
                                .addNonBreakable("zpm3:_shotgun",         3, 3, 5,
                                        ZPRandomization.power(1.25f))
                                .addNonBreakable("zpm3:_mp5",             2, 9, 17,
                                        ZPRandomization.power(1.25f)))
                .commonGroup("equipment", 10, (g) -> g
                        .addBreakable("minecraft:iron_helmet",      2, 0.126f, 0.389f)
                        .addBreakable("minecraft:iron_chestplate",  2, 0.126f, 0.389f)
                        .addBreakable("minecraft:iron_leggings",    2, 0.126f, 0.389f)
                        .addBreakable("minecraft:iron_boots",       2, 0.126f, 0.389f)
                        .addBreakable("minecraft:chainmail_helmet",     2, 0.217f, 0.545f)
                        .addBreakable("minecraft:chainmail_chestplate", 2, 0.217f, 0.545f)
                        .addBreakable("minecraft:chainmail_leggings",   2, 0.217f, 0.545f)
                        .addBreakable("minecraft:chainmail_boots",      2, 0.217f, 0.545f)
                        .addBreakable("minecraft:shield", 3, 0.189f, 0.545f))
                .commonGroup("police_tools", 8, (g) -> g
                        .addBreakable("zpm3:iron_club",    3, 0.252f, 0.623f))
                .commonGroup("utility", 10,
                        new ZPLootTable.RollRules(
                                1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                                .addNonBreakable("minecraft:compass",   21, 1)
                                .addNonBreakable("minecraft:clock",     14, 1)
                                .addNonBreakable("minecraft:map",       14, 1)
                                .addNonBreakable("minecraft:name_tag",  14, 1)
                                .addNonBreakable("minecraft:writable_book", 14, 1)
                                .addNonBreakable("minecraft:torch",     38, 1, 5)
                                .addNonBreakable("minecraft:lantern",   14, 1, 2))
                .commonGroup("materials", 8,
                        new ZPLootTable.RollRules(
                                1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                                .addNonBreakable("minecraft:iron_ingot",  18, 1, 1,
                                        ZPRandomization.power(1.5f))
                                .addNonBreakable("minecraft:iron_nugget", 45, 1, 5,
                                        ZPRandomization.power(1.5f))
                                .addNonBreakable("minecraft:gold_ingot",  9, 1)
                                .addNonBreakable("minecraft:coal",        29, 1, 3,
                                        ZPRandomization.power(1.5f))
                                .addNonBreakable("zpm3:scrap_material",   36, 1, 3,
                                        ZPRandomization.power(2.0f)))
                .commonGroup("survival", 8,
                        new ZPLootTable.RollRules(
                                1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                                .addNonBreakable("zpm3:drugs",           2, 1)
                                .addNonBreakable("zpm3:water",           5, 1, 2)
                                .addNonBreakable("zpm3:soda",            3, 1, 2)
                                .addNonBreakable("zpm3:mysterious_can",  3, 1, 2)
                                .addNonBreakable("zpm3:chocolate",       3, 1, 3)
                                .addBreakable("zpm3:bandage",             3, 0.113f, 0.533f)
                                .addNonBreakable("zpm3:splint",           2, 1)
                                .addBreakable("zpm3:matches",             3, 0.05f, 0.25f))
                .bonusGroup("police_bonus", new ZPLootTable.RollRules(
                        0.0048f, 1, 2, ZPRandomization.uniform()), (g) -> g
                        .addNonBreakable("minecraft:iron_ingot",  2, 1, 1)
                        .addNonBreakable("minecraft:gold_ingot",  1, 1)
                        .addNonBreakable("minecraft:emerald",    1, 1)
                        .addNonBreakable("zpm3:_usp",            2, 2, 6,
                                ZPRandomization.power(1.5f))
                        .addNonBreakable("zpm3:_uzi",            2, 2, 10,
                                ZPRandomization.power(1.5f))
                        .addNonBreakable("minecraft:shield",     1, 1))
                .bonusGroup("night_vision_police_tier2", 0.001f, (g) -> g
                        .addBreakable("zpm3:night_vision_goggles", 1, minVision, maxVision)
                )
                .bonusGroup("gasmask_police_tier2", 0.009f, (g) -> g
                        .addBreakable("zpm3:gasmask", 1, 0.22f, 0.55f)
                )
                .bonusGroup("souvenir_police_tier2", 0.015f, (g) -> g
                        .addNonBreakable("minecraft:writable_book", 3, 1)
                        .addNonBreakable("minecraft:compass", 2, 1)
                )
                .bonusGroup("spare_ammo_police_tier2", 0.395f, (g) -> g
                        .addNonBreakable("zpm3:_usp", 1, 8, 14)
                        .addNonBreakable("zpm3:_colt", 1, 8, 14)
                        .addNonBreakable("zpm3:_uzi", 1, 8, 14)
                        .addNonBreakable("zpm3:_shotgun", 1, 5, 9)
                )
                .build(new ZPLootTable.RollRules(
                        0.84f, 1, 2, ZPRandomization.power(2.16f)));
    }

    // ====================================================

    public static final ZPLootTable loot_police_tier1 = ZPLootTable.builder("loot_police_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_city_tier1"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("firearms", 12, (g) -> g
                    .addBreakable("zpm3:makarov", 3, 0.282f, 0.568f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 2, ZPRandomization.power(1.5f)))
                    .addBreakable("zpm3:colt", 2, 0.247f, 0.49f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(1.5f)))
                    .addBreakable("zpm3:m1911", 3, 0.247f, 0.525f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 2, ZPRandomization.power(1.5f)))
                    .addBreakable("zpm3:usp", 2, 0.155f, 0.376f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 2, ZPRandomization.power(1.5f)))
                    .addBreakable("zpm3:uzi", 2, 0.064f, 0.227f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 3, ZPRandomization.power(1.5f)))
                    .addBreakable("zpm3:shotgun", 1, 0.06f, 0.14f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 1, ZPRandomization.power(1.5f)))
                    .addBreakable("zpm3:mp5", 1, 0.06f, 0.14f,
                            nbt -> nbt.addRandom(
                                    "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                    0, 5, ZPRandomization.power(1.5f)))
            )
            .commonGroup("ammunition", 29,
                    new ZPLootTable.RollRules(
                            1f, 1, 3, ZPRandomization.power(2f)), (g) -> g
                            .addNonBreakable("zpm3:_makarov", 6, 4, 23,
                                    ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:_m1911", 5, 4, 23,
                                    ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:_colt", 4, 4, 16,
                                    ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:_usp", 5, 4, 20,
                                    ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:_uzi", 4, 4, 23,
                                    ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:_shotgun",         2, 3, 5,
                                    ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:_mp5",             2, 4, 10,
                                    ZPRandomization.power(2.0f))
            )
            .commonGroup("melee", 15, (g) -> g
                    .addBreakable("zpm3:iron_club", 4, 0.187f, 0.546f)
                    .addBreakable("zpm3:bat", 5, 0.319f, 0.719f)
                    .addBreakable("zpm3:pipe", 4, 0.319f, 0.677f)
            )
            .commonGroup("equipment", 12,
                    new ZPLootTable.RollRules(
                            1.0f, 1, 2, ZPRandomization.power(1.75f)), (g) -> g
                            .addBreakable("minecraft:shield", 3, 0.187f, 0.504f)
                            .addBreakable("minecraft:iron_helmet", 2, 0.127f, 0.395f)
                            .addBreakable("minecraft:chainmail_chestplate", 1, 0.127f, 0.345f)
                            .addBreakable("minecraft:chainmail_leggings", 1, 0.127f, 0.345f)
                            .addBreakable("minecraft:leather_boots", 3, 0.403f, 0.761f)
                            .addBreakable("minecraft:stone_shovel", 2, 0.319f, 0.677f)
            )
            .commonGroup("police_survival", 15,
                    new ZPLootTable.RollRules(
                            1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:water",          7, 1, 2)
                            .addNonBreakable("zpm3:soda",           5, 1, 2)
                            .addNonBreakable("zpm3:chocolate",       5, 1, 3)
                            .addNonBreakable("zpm3:plate",           3, 1, 3)
                            .addNonBreakable("zpm3:iron_nugget",     4, 1, 3)
                            .addNonBreakable("minecraft:iron_nugget", 5, 1, 4)
                            .addBreakable("zpm3:matches",            3, 0.05f, 0.20f)
            )
            .commonGroup("police_utility", 12,
                    new ZPLootTable.RollRules(
                            1.0f, 1, 2, ZPRandomization.power(1.75f)), (g) -> g
                            .addNonBreakable("minecraft:compass",        3, 1)
                            .addNonBreakable("minecraft:clock",          2, 1)
                            .addNonBreakable("minecraft:writable_book", 2, 1)
                            .addNonBreakable("minecraft:name_tag",       1, 1)
                            .addNonBreakable("minecraft:chain",          3, 1, 3)
                            .addNonBreakable("minecraft:iron_bars",      3, 1, 3)
                            .addNonBreakable("zpm3:chain_link",           3, 2, 7)
                            .addNonBreakable("zpm3:scrap_bars",           2, 1, 3)
            )
            .commonGroup("police_materials", 8,
                    new ZPLootTable.RollRules(
                            1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:iron_ingot",   2, 1, 1,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:iron_nugget",  6, 1, 5,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:leather",      3, 1, 3)
                            .addNonBreakable("zpm3:scrap_material",    4, 1, 3,
                                    ZPRandomization.power(2.0f))
            )
            .commonGroup("police_barriers", 5,
                    new ZPLootTable.RollRules(
                            1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:scrap_trapdoor", 2, 1)
                            .addNonBreakable("zpm3:scrap_door",     2, 1)
                            .addNonBreakable("zpm3:scrap_bars",      3, 1, 3)
                            .addNonBreakable("zpm3:barbared_wire",   2, 1)
                            .addNonBreakable("zpm3:chain_link",      3, 3, 13)
            )
            .bonusGroup("police_bonus", new ZPLootTable.RollRules(
                    0.00504f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("zpm3:_makarov",       4, 5, 18,
                            ZPRandomization.power(2.0f))
                    .addNonBreakable("zpm3:_m1911",         3, 5, 18,
                            ZPRandomization.power(2.0f))
                    .addNonBreakable("zpm3:_usp",           3, 5, 16,
                            ZPRandomization.power(2.0f))
                    .addNonBreakable("minecraft:iron_ingot", 2, 1, 2)
                    .addNonBreakable("minecraft:chain",      3, 2, 5)
                    .addNonBreakable("zpm3:chain_link",      3, 3, 13)
            )
            .bonusGroup("gasmask_police_tier1", 0.006f, (g) -> g
                    .addBreakable("zpm3:gasmask", 1, 0.18f, 0.45f)
            )
            .bonusGroup("souvenir_police_tier1", 0.008f, (g) -> g
                    .addNonBreakable("minecraft:paper", 4, 1)
                    .addNonBreakable("minecraft:ink_sac", 2, 1)
            )
            .bonusGroup("spare_ammo_police_tier1", 0.365f, (g) -> g
                    .addNonBreakable("zpm3:_makarov", 1, 6, 12)
                    .addNonBreakable("zpm3:_usp", 1, 6, 12)
                    .addNonBreakable("zpm3:_m1911", 1, 6, 12)
                    .addNonBreakable("zpm3:_colt", 1, 6, 12)
            )
            .build(new ZPLootTable.RollRules(0.75f, 1, 1, ZPRandomization.power(2f)));

    // ====================================================

    public static final ZPLootTable loot_firefighter_tier2 = ZPLootTable.builder("loot_firefighter_tier2")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_city_tier1"),
                    new ZPLootTable.TableExtension("zpm3:loot_firefighter_tier1", new ZPLootTable.RollRules(0.55f, 1, 1, ZPRandomization.uniform())),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("professional_tools", 14, (g) -> g
                    .addBreakable("zpm3:hatchet",             6, 0.376f, 0.775f)
                    .addBreakable("zpm3:sledgehammer",        3, 0.206f, 0.571f)
                    .addBreakable("zpm3:crowbar",             5, 0.272f, 0.644f)
                    .addBreakable("zpm3:pipe",                5, 0.412f, 0.819f)
                    .addBreakable("minecraft:iron_axe",       5, 0.272f, 0.644f)
                    .addBreakable("minecraft:iron_shovel",    4, 0.272f, 0.644f)
                    .addBreakable("minecraft:iron_pickaxe",   3, 0.235f, 0.609f)
            )
            .commonGroup("firefighter_equipment", 10, (g) -> g
                    .addBreakable("zpm3:oxygen", 1, 0.05f, 0.10f, ZPRandomization.uniform())
                    .addBreakable("minecraft:iron_helmet",      1, 0.14f, 0.406f)
                    .addBreakable("minecraft:iron_chestplate",  1, 0.14f, 0.406f)
                    .addBreakable("minecraft:iron_leggings",    1, 0.14f, 0.406f)
                    .addBreakable("minecraft:iron_boots",       1, 0.14f, 0.406f)
            )
            .commonGroup("survival", 25,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("minecraft:water_bucket",  70, 1)
                            .addNonBreakable("minecraft:bucket",        70, 1)
                            .addNonBreakable("zpm3:water",              112, 1, 3)
                            .addNonBreakable("minecraft:torch",         102, 2, 7)
                            .addNonBreakable("minecraft:lantern",       56, 1, 2)
                            .addNonBreakable("minecraft:campfire",      29, 1)
                            .addNonBreakable("minecraft:ladder",        56, 2, 7)
                            .addNonBreakable("minecraft:chain",         42, 1, 3)
            )
            .commonGroup("medical", 12,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addBreakable("zpm3:bandage",        7, 0.167f, 0.639f)
                            .addNonBreakable("zpm3:splint",       4, 1)
                            .addNonBreakable("zpm3:water",        5, 1, 2)
                            .addNonBreakable("zpm3:vodka_medicine", 1, 1)
            )
            .commonGroup("utility", 12, (g) -> g
                    .addNonBreakable("minecraft:compass",          3, 1)
                    .addNonBreakable("minecraft:clock",            3, 1)
                    .addNonBreakable("minecraft:writable_book",   2, 1)
                    .addNonBreakable("minecraft:map",              2, 1)
                    .addNonBreakable("minecraft:flint_and_steel", 2, 1)
                    .addBreakable("zpm3:matches",                  4, 0.087f, 0.273f)
            )
            .commonGroup("technical", 12,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:iron_bars",      56, 2, 5)
                            .addNonBreakable("minecraft:chain",          56, 1, 4)
                            .addNonBreakable("minecraft:ladder",         56, 2, 7)
                            .addNonBreakable("minecraft:cauldron",       28, 1)
                            .addNonBreakable("minecraft:smoker",         28, 1)
                            .addNonBreakable("minecraft:campfire",       19, 1)
                            .addNonBreakable("minecraft:barrel",         28, 1)
            )
            .commonGroup("materials", 12,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:iron_ingot",   33, 1, 1,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:iron_nugget",  66, 1, 5,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:copper_ingot", 55, 1, 3,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:coal",         60, 1, 4,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:charcoal",     48, 1, 4,
                                    ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:scrap_material",    44, 1, 3,
                                    ZPRandomization.power(2.0f))
            )
            .commonGroup("lighting", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("minecraft:lantern",      175, 1, 2)
                            .addNonBreakable("zpm3:torch2",            154, 1, 2)
                            .addNonBreakable("zpm3:torch3",            77, 1)
                            .addNonBreakable("zpm3:lantern3",          105, 1)
                            .addNonBreakable("zpm3:lantern4",          35, 1)
                            .addNonBreakable("zpm3:wall_lamp",         45, 1)
                            .addNonBreakable("zpm3:block_lamp",        25, 1)
            )
            .commonGroup("firefighter_blocks", 8,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:stone",          4, 2, 7)
                            .addNonBreakable("minecraft:cobblestone",   4, 2, 7)
                            .addNonBreakable("minecraft:stone_bricks",  3, 2, 5)
                            .addNonBreakable("minecraft:iron_bars",     3, 1, 4)
                            .addNonBreakable("minecraft:chain",         3, 1, 3)
            )
            .bonusGroup("firefighter_bonus", new ZPLootTable.RollRules(
                    0.00664f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:iron_ingot",      14, 1, 1)
                    .addNonBreakable("minecraft:water_bucket",   21, 1)
                    .addNonBreakable("minecraft:lantern",        21, 1, 2)
                    .addNonBreakable("zpm3:lantern3",             14, 1)
                    .addNonBreakable("zpm3:torch3",               15, 1)
                    .addNonBreakable("minecraft:cauldron",       14, 1)
                    .addNonBreakable("minecraft:iron_bars",     21, 2, 5)
            )
            .bonusGroup("gasmask_firefighter_tier2", 0.04f, (g) -> g
                    .addBreakable("zpm3:gasmask", 1, 0.32f, 0.72f)
            )
            .bonusGroup("rescue_diving_firefighter_tier2", 0.002f, (g) -> g
                    .addBreakable("zpm3:aqualung_costume_helmet", 1, 0.06f, 0.295f)
                    .addBreakable("zpm3:aqualung_costume_chestplate", 1, 0.06f, 0.295f)
                    .addBreakable("zpm3:aqualung_costume_leggings", 1, 0.06f, 0.295f)
                    .addBreakable("zpm3:aqualung_costume_boots", 1, 0.06f, 0.295f)
            )
            .bonusGroup("souvenir_firefighter_tier2", 0.024f, (g) -> g
                    .addNonBreakable("minecraft:bell", 1, 1)
                    .addNonBreakable("minecraft:chain", 5, 1)
                    .addNonBreakable("minecraft:lantern", 4, 1)
            )
            .build(new ZPLootTable.RollRules(
                    0.78f, 1, 2, ZPRandomization.power(2.24f)));

    public static final ZPLootTable loot_firefighter_tier1 = ZPLootTable.builder("loot_firefighter_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_city_tier1"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("firefighter_tools", 25, (g) -> g
                    .addBreakable("zpm3:hatchet",        6, 0.21f, 0.552f)
                    .addBreakable("zpm3:sledgehammer",   3, 0.094f, 0.355f)
                    .addBreakable("zpm3:crowbar",        4, 0.129f, 0.481f)
                    .addBreakable("zpm3:pipe",           4, 0.252f, 0.644f)
                    .addBreakable("minecraft:iron_axe",  4, 0.129f, 0.439f)
                    .addBreakable("minecraft:iron_shovel", 3, 0.129f, 0.439f)
                    .addBreakable("minecraft:stone_axe",  4, 0.337f, 0.737f)
                    .addBreakable("minecraft:stone_pickaxe", 3, 0.337f, 0.737f)
                    .addBreakable("minecraft:stone_shovel",  3, 0.337f, 0.737f))
            .commonGroup("firefighter_equipment", 8, (g) -> g
                    .addBreakable("zpm3:oxygen", 1, 0.05f, 0.10f, ZPRandomization.uniform())
                    .addBreakable("minecraft:iron_helmet",      1, 0.05f, 0.15f)
                    .addBreakable("minecraft:iron_chestplate",  1, 0.05f, 0.15f)
                    .addBreakable("minecraft:iron_leggings",    1, 0.05f, 0.15f)
                    .addBreakable("minecraft:iron_boots",       1, 0.05f, 0.15f))
            .commonGroup("survival", 25, new ZPLootTable.RollRules(
                    1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                    .addNonBreakable("minecraft:water_bucket",  75, 1)
                    .addNonBreakable("minecraft:bucket",        125, 1)
                    .addNonBreakable("zpm3:water",              200, 1, 3)
                    .addNonBreakable("minecraft:torch",         212, 2, 7)
                    .addNonBreakable("minecraft:lantern",       75, 1, 2)
                    .addNonBreakable("zpm3:torch2",             53, 1)
                    .addNonBreakable("zpm3:lantern3",           50, 1)
                    .addNonBreakable("minecraft:campfire",      35, 1)
                    .addNonBreakable("minecraft:ladder",        100, 2, 7)
                    .addNonBreakable("minecraft:chain",         75, 1, 3))
            .commonGroup("medical", 10, (g) -> g
                    .addBreakable("zpm3:bandage",  7, 0.05f, 0.46f)
                    .addNonBreakable("zpm3:splint", 4, 1)
                    .addNonBreakable("zpm3:water",  5, 1, 2))
            .commonGroup("utility", 15, (g) -> g
                    .addNonBreakable("minecraft:compass",      3, 1)
                    .addNonBreakable("minecraft:clock",        2, 1)
                    .addNonBreakable("minecraft:writable_book", 2, 1)
                    .addNonBreakable("minecraft:map",          2, 1)
                    .addNonBreakable("minecraft:flint_and_steel", 2, 1)
                    .addBreakable("zpm3:matches",               4, 0.05f, 0.20f))
            .commonGroup("materials", 10, new ZPLootTable.RollRules(
                    1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:iron_nugget", 10, 1, 4,
                            ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:iron_ingot",  2, 1, 1,
                            ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:coal",         9, 1, 3,
                            ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:charcoal",     9, 1, 3,
                            ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:leather",      6, 1, 3))
            .commonGroup("firefighter_blocks", 8, new ZPLootTable.RollRules(
                    1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:ladder",       4, 2, 7)
                    .addNonBreakable("minecraft:chain",        3, 1, 3)
                    .addNonBreakable("minecraft:iron_bars",   3, 1, 3)
                    .addNonBreakable("minecraft:stone",        3, 2, 7)
                    .addNonBreakable("minecraft:cobblestone",  3, 2, 7))
            .bonusGroup("firefighter_bonus", new ZPLootTable.RollRules(
                    0.00522f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                    .addNonBreakable("minecraft:iron_ingot",  38, 1, 2)
                    .addNonBreakable("minecraft:water_bucket", 38, 1)
                    .addNonBreakable("minecraft:lantern",     57, 1, 2)
                    .addNonBreakable("minecraft:campfire",    25, 1)
                    .addNonBreakable("minecraft:iron_bars",   57, 2, 5))
            .bonusGroup("gasmask_firefighter_tier1", 0.023f, (g) -> g
                    .addBreakable("zpm3:gasmask", 1, 0.25f, 0.58f)
            )
            .bonusGroup("rescue_diving_firefighter_tier1", 0.001f, (g) -> g
                    .addBreakable("zpm3:aqualung_costume_helmet", 1, 0.06f, 0.295f)
                    .addBreakable("zpm3:aqualung_costume_chestplate", 1, 0.06f, 0.295f)
                    .addBreakable("zpm3:aqualung_costume_leggings", 1, 0.06f, 0.295f)
                    .addBreakable("zpm3:aqualung_costume_boots", 1, 0.06f, 0.295f)
            )
            .bonusGroup("souvenir_firefighter_tier1", 0.013f, (g) -> g
                    .addNonBreakable("minecraft:chain", 3, 1)
                    .addNonBreakable("minecraft:lantern", 2, 1)
            )
            .build(new ZPLootTable.RollRules(
                    0.77f, 1, 3, ZPRandomization.power(2.32f)));

    // ====================================================

    public static final ZPLootTable loot_construction_site = ZPLootTable.builder("loot_construction_site")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("tools", 30, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                    .addBreakable("minecraft:wooden_axe",      6, 0.252f, 0.737f)
                    .addBreakable("minecraft:wooden_pickaxe",  5, 0.252f, 0.737f)
                    .addBreakable("minecraft:stone_pickaxe",   6, 0.21f, 0.644f)
                    .addBreakable("minecraft:stone_axe",       5, 0.21f, 0.644f)
                    .addBreakable("minecraft:iron_shovel",     3, 0.094f, 0.397f)
                    .addBreakable("minecraft:golden_shovel",   1, 0.069f, 0.237f)
                    .addBreakable("minecraft:iron_pickaxe",    2, 0.069f, 0.355f)
                    .addBreakable("minecraft:iron_axe",        2, 0.069f, 0.355f)
                    .addBreakable("zpm3:crowbar",              5, 0.129f, 0.481f)
                    .addBreakable("zpm3:pipe",                 5, 0.252f, 0.644f)
                    .addBreakable("zpm3:sledgehammer",         3, 0.094f, 0.355f)
                    .addBreakable("zpm3:broom",                5, 0.21f, 0.594f)
            )
            .commonGroup("building_materials", 40,
                    new ZPLootTable.RollRules(1.0f, 2, 5, ZPRandomization.power(1.25f)), (g) -> g
                            .addNonBreakable("minecraft:oak_planks",       6, 3, 10)
                            .addNonBreakable("minecraft:spruce_planks",    4, 3, 10)
                            .addNonBreakable("minecraft:cobblestone",      7, 3, 14)
                            .addNonBreakable("minecraft:stone",             6, 3, 14)
                            .addNonBreakable("minecraft:gravel",            7, 3, 14)
                            .addNonBreakable("minecraft:sand",              5, 3, 10)
                            .addNonBreakable("minecraft:glass",             3, 2, 7)
                            .addNonBreakable("minecraft:glass_pane",        3, 3, 10)
                            .addNonBreakable("minecraft:stone_bricks",      4, 3, 10)
                            .addNonBreakable("minecraft:bricks",            3, 3, 10)
                            .addNonBreakable("minecraft:stone_slab",        3, 3, 10)
                            .addNonBreakable("minecraft:oak_slab",          3, 3, 10)
                            .addNonBreakable("minecraft:ladder",             4, 3, 10)
                            .addNonBreakable("minecraft:scaffolding",        5, 3, 14)
                            .addNonBreakable("minecraft:iron_bars",          2, 2, 5)
                            .addNonBreakable("minecraft:chain",              2, 2, 5)
                            .addNonBreakable("zpm3:chain_link",              2, 1, 3)
            )
            .commonGroup("mod_building_materials", 25,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.35f)), (g) -> g
                            .addNonBreakable("zpm3:ancient_bricks",     3, 3, 14)
                            .addNonBreakable("zpm3:black_bricks",        3, 3, 14)
                            .addNonBreakable("zpm3:green_bricks",        3, 3, 14)
                            .addNonBreakable("zpm3:gray_bricks",         3, 3, 14)
                            .addNonBreakable("zpm3:asphalt",             3, 3, 14)
                            .addNonBreakable("zpm3:asphalt_marking",     2, 3, 10)
            )
            .commonGroup("materials", 22,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:scrap_material",       40, 2, 7, ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:chisel_material",       20, 1)
                            .addNonBreakable("zpm3:shelves_material",      20, 1)
                            .addNonBreakable("minecraft:iron_nugget",      20, 1, 4, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:copper_ingot",     20, 1, 3, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:coal",             16, 1, 3, ZPRandomization.power(1.5f))
            )
            .commonGroup("colored_stone", 6,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.uniform()), (g) -> g
                            .addNonBreakable("zpm3:stone_white",      3, 7, 21)
                            .addNonBreakable("zpm3:stone_black",      3, 7, 21)
                            .addNonBreakable("zpm3:stone_blue",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_brown",      3, 7, 21)
                            .addNonBreakable("zpm3:stone_cyan",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_gray",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_green",      3, 7, 21)
                            .addNonBreakable("zpm3:stone_light_blue", 3, 7, 21)
                            .addNonBreakable("zpm3:stone_light_gray", 3, 7, 21)
                            .addNonBreakable("zpm3:stone_lime",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_magenta",    3, 7, 21)
                            .addNonBreakable("zpm3:stone_orange",     3, 7, 21)
                            .addNonBreakable("zpm3:stone_pink",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_purple",     3, 7, 21)
                            .addNonBreakable("zpm3:stone_red",        3, 7, 21)
                            .addNonBreakable("zpm3:stone_yellow",     3, 7, 21)
            )
            .commonGroup("survival", 16, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.5f)), (g) -> g
                    .addBreakable("zpm3:bandage",           4, 0f, 0.46f)
                    .addNonBreakable("zpm3:splint",          2, 1)
                    .addNonBreakable("zpm3:vodka_medicine",  1, 1)
                    .addNonBreakable("zpm3:drugs",           1, 1)
                    .addNonBreakable("zpm3:chocolate",       3, 1)
                    .addNonBreakable("zpm3:mysterious_can",  4, 1, 2)
                    .addNonBreakable("zpm3:water",           6, 1, 2)
                    .addNonBreakable("zpm3:rotten_apple",     4, 1, 3)
            )
            .commonGroup("lighting", 8, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.0f)), (g) -> g
                    .addNonBreakable("minecraft:torch",   63, 2, 5)
                    .addNonBreakable("minecraft:lantern", 21, 1, 2)
                    .addNonBreakable("zpm3:torch2",       18, 1)
            )
            .commonGroup("utility", 8, (g) -> g
                    .addNonBreakable("minecraft:bucket",            3, 1)
                    .addNonBreakable("minecraft:oak_door",          2, 1)
                    .addNonBreakable("minecraft:oak_trapdoor",      2, 1)
                    .addNonBreakable("minecraft:oak_fence",          3, 1, 3)
                    .addNonBreakable("minecraft:oak_fence_gate",     2, 1, 2)
                    .addNonBreakable("minecraft:oak_button",         3, 1, 3)
                    .addNonBreakable("minecraft:lever",              2, 1, 2)
                    .addNonBreakable("zpm3:cement_material",       1, 1)
            )
            .bonusGroup("construction_bonus", 0.0087f, (g) -> g
                    .addNonBreakable("zpm3:cement_material",       3, 1)
                    .addNonBreakable("zpm3:scrap_stack_material",  2, 1, 3)
                    .addNonBreakable("minecraft:iron_ingot",        1, 1, 1)
                    .addNonBreakable("minecraft:lantern",          2, 1)
                    .addNonBreakable("minecraft:scaffolding",       3, 7, 14)
                    .addNonBreakable("minecraft:stonecutter",       1, 1)
            )
            .bonusGroup("souvenir_construction_site", 0.018f, (g) -> g
                    .addNonBreakable("minecraft:scaffolding", 5, 1)
                    .addNonBreakable("minecraft:flower_pot", 2, 1)
                    .addNonBreakable("minecraft:brick", 3, 1)
            )
            .bonusGroup("lamps_construction_site", 0.032f, (g) -> g
                    .addNonBreakable("zpm3:wall_lamp", 9, 1)
                    .addNonBreakable("zpm3:block_lamp", 5, 1)
            )
            .build(new ZPLootTable.RollRules(0.82f, 1, 3, ZPRandomization.power(2.75f)));

    // ====================================================

    public static final ZPLootTable loot_home_stash = ZPLootTable.builder("loot_home_stash")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_city_tier1"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("firearms", 10, (g) -> g
                    .addBreakable("zpm3:makarov", 5, 0.487f, 0.741f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 1,
                                    ZPRandomization.power(2.0f))))
            .commonGroup("firearms_m1911", 3, (g) -> g
                    .addBreakable("zpm3:m1911", 3, 0.457f, 0.741f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 2,
                                    ZPRandomization.power(2.0f))))
            .commonGroup("firearms_colt", 2, (g) -> g
                    .addBreakable("zpm3:colt", 3, 0.427f, 0.741f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 1,
                                    ZPRandomization.power(2.0f))))
            .commonGroup("firearms_handmade", 3, (g) -> g
                    .addBreakable("zpm3:handmade_pistol", 3, 0.427f, 0.741f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 1,
                                    ZPRandomization.power(2.0f))))
            .commonGroup("firearms_mosin", 1, (g) -> g
                    .addBreakable("zpm3:mosin", 1, 0.05f, 0.25f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 1,
                                    ZPRandomization.power(2.5f))))
            .commonGroup("ammunition", 14,
                    new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(2f)), (g) -> g
                            .addNonBreakable("zpm3:_makarov",         5, 1, 23, ZPRandomization.power(2.5f))
                            .addNonBreakable("zpm3:_handmade_pistol", 3, 1, 23, ZPRandomization.power(2.5f))
                            .addNonBreakable("zpm3:_colt",            3, 1, 23, ZPRandomization.power(2.5f))
                            .addNonBreakable("zpm3:_m1911",           3, 1, 23, ZPRandomization.power(2.5f))
                            .addNonBreakable("zpm3:_mosin",           1, 1, 6,  ZPRandomization.power(2.5f)))
            .commonGroup("medical", 20,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:aid_kit",          1, 1)
                            .addBreakable("zpm3:bandage",              5, 0.188f, 0.875f)
                            .addNonBreakable("zpm3:splint",            3, 1)
                            .addNonBreakable("zpm3:vodka_medicine",    2, 1)
                            .addNonBreakable("zpm3:whiskey_medicine",  2, 1)
                            .addNonBreakable("zpm3:drugs",             1, 1))
            .commonGroup("food", 15,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.0f)), (g) -> g
                            .addNonBreakable("zpm3:mysterious_can", 5, 1, 3)
                            .addNonBreakable("zpm3:bean",           5, 1, 3)
                            .addNonBreakable("zpm3:peaches",         4, 1, 3)
                            .addNonBreakable("zpm3:chocolate",       3, 1, 2)
                            .addNonBreakable("zpm3:jam",             3, 1, 2)
                            .addNonBreakable("zpm3:soda",            3, 1, 2)
                            .addNonBreakable("zpm3:water",            4, 1, 2))
            .commonGroup("lighting", 6, (g) -> g
                    .addNonBreakable("zpm3:block_lamp", 10, 1)
                    .addNonBreakable("zpm3:wall_lamp",  18, 1)
                    .addNonBreakable("zpm3:lantern3",    14, 1)
                    .addNonBreakable("zpm3:lantern4",    7, 1))
            .commonGroup("valuables", 4, (g) -> g
                    .addNonBreakable("minecraft:gold_nugget", 4, 1, 4)
                    .addNonBreakable("minecraft:gold_ingot",  1, 1)
                    .addNonBreakable("minecraft:emerald",     2, 1)
                    .addNonBreakable("minecraft:iron_ingot",  2, 1, 1))
            .commonGroup("utility", 12, (g) -> g
                    .addNonBreakable("minecraft:map",      2, 1)
                    .addNonBreakable("minecraft:compass",  2, 1)
                    .addNonBreakable("minecraft:clock",    2, 1)
                    .addNonBreakable("minecraft:name_tag", 1, 1)
                    .addNonBreakable("minecraft:leather",  3, 1, 3))
            .bonusGroup("home_stash_bonus",
                    new ZPLootTable.RollRules(0.01155f, 1, 2, ZPRandomization.uniform()), (g) -> g
                            .addNonBreakable("minecraft:gold_ingot", 1, 1, 1)
                            .addNonBreakable("minecraft:emerald",    2, 1)
            )
            .bonusGroup("souvenir_home_stash", 0.033f, (g) -> g
                    .addNonBreakable("minecraft:painting", 4, 1)
                    .addNonBreakable("minecraft:music_disc_cat", 1, 1)
                    .addNonBreakable("minecraft:name_tag", 2, 1)
            )
            .build(new ZPLootTable.RollRules(0.88f, 1, 2, ZPRandomization.power(2.48f)));

    // ====================================================

    public static final ZPLootTable loot_building_store_tier2 = ZPLootTable.builder("loot_building_store_tier2")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_building_store_tier1"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("advanced_building_materials", 45,
                    new ZPLootTable.RollRules(1.0f, 2, 4, ZPRandomization.power(1.25f)), (g) -> g
                            .addNonBreakable("minecraft:polished_andesite",       5, 3, 13)
                            .addNonBreakable("minecraft:polished_diorite",        5, 3, 13)
                            .addNonBreakable("minecraft:polished_granite",       5, 3, 13)
                            .addNonBreakable("minecraft:deepslate",              5, 3, 13)
                            .addNonBreakable("minecraft:cobbled_deepslate",      5, 3, 13)
                            .addNonBreakable("minecraft:deepslate_bricks",       4, 3, 13)
                            .addNonBreakable("minecraft:deepslate_tiles",        4, 3, 13)
                            .addNonBreakable("minecraft:calcite",                 3, 3, 10)
                            .addNonBreakable("minecraft:tuff",                    4, 3, 13)
                            .addNonBreakable("minecraft:quartz_block",            2, 2, 7)
                            .addNonBreakable("minecraft:quartz_bricks",           2, 2, 7)
                            .addNonBreakable("minecraft:prismarine",              2, 2, 7)
                            .addNonBreakable("minecraft:dark_oak_planks",         4, 3, 10)
                            .addNonBreakable("minecraft:acacia_planks",            4, 3, 10)
                            .addNonBreakable("minecraft:mangrove_planks",          3, 3, 10)
                            .addNonBreakable("minecraft:spruce_log",               4, 2, 7)
                            .addNonBreakable("minecraft:dark_oak_log",             3, 2, 7)
                            .addNonBreakable("minecraft:polished_blackstone",     3, 3, 10)
                            .addNonBreakable("minecraft:polished_blackstone_bricks", 2, 3, 10)
            )
            .commonGroup("colored_stone", 25,
                    new ZPLootTable.RollRules(1.0f, 2, 5, ZPRandomization.uniform()), (g) -> g
                            .addNonBreakable("zpm3:stone_white",      3, 6, 20)
                            .addNonBreakable("zpm3:stone_black",      3, 6, 20)
                            .addNonBreakable("zpm3:stone_blue",       3, 6, 20)
                            .addNonBreakable("zpm3:stone_brown",      3, 6, 20)
                            .addNonBreakable("zpm3:stone_cyan",       3, 6, 20)
                            .addNonBreakable("zpm3:stone_gray",       3, 6, 20)
                            .addNonBreakable("zpm3:stone_green",      3, 6, 20)
                            .addNonBreakable("zpm3:stone_light_blue", 3, 6, 20)
                            .addNonBreakable("zpm3:stone_light_gray", 3, 6, 20)
                            .addNonBreakable("zpm3:stone_lime",       3, 6, 20)
                            .addNonBreakable("zpm3:stone_magenta",    3, 6, 20)
                            .addNonBreakable("zpm3:stone_orange",     3, 6, 20)
                            .addNonBreakable("zpm3:stone_pink",       3, 6, 20)
                            .addNonBreakable("zpm3:stone_purple",     3, 6, 20)
                            .addNonBreakable("zpm3:stone_red",        3, 6, 20)
                            .addNonBreakable("zpm3:stone_yellow",     3, 6, 20)
            )
            .commonGroup("advanced_mod_building", 40,
                    new ZPLootTable.RollRules(1.0f, 2, 4, ZPRandomization.power(1.3f)), (g) -> g
                            .addNonBreakable("zpm3:ancient_bricks",       6, 5, 13)
                            .addNonBreakable("zpm3:black_bricks",          6, 5, 13)
                            .addNonBreakable("zpm3:green_bricks",          5, 5, 13)
                            .addNonBreakable("zpm3:gray_bricks",           6, 5, 13)
                            .addNonBreakable("zpm3:asphalt",               6, 5, 13)
                            .addNonBreakable("zpm3:asphalt_marking",       4, 5, 13)
                            .addNonBreakable("zpm3:scrap_block",            3, 2, 5)
                            .addNonBreakable("zpm3:scrap_slab",              3, 2, 5)
                            .addNonBreakable("zpm3:scrap_stairs",            3, 2, 5)
                            .addNonBreakable("zpm3:scrap_bars",              3, 2, 7)
            )
            .commonGroup("iron_tools", 20,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addBreakable("minecraft:iron_pickaxe",  8, 0.263f, 0.642f)
                            .addBreakable("minecraft:iron_axe",      7, 0.263f, 0.642f)
                            .addBreakable("minecraft:iron_shovel",   6, 0.263f, 0.642f)
                            .addBreakable("minecraft:iron_hoe",      4, 0.263f, 0.642f)
                            .addBreakable("minecraft:iron_sword",    2, 0.199f, 0.563f)
            )
            .commonGroup("construction_tools", 18, (g) -> g
                    .addBreakable("zpm3:wrench",        5, 0.199f, 0.806f)
                    .addBreakable("zpm3:metal_cutters", 4, 0.199f, 0.806f)
                    .addBreakable("zpm3:crowbar",       4, 0.199f, 0.806f)
                    .addBreakable("zpm3:sledgehammer",  3, 0.164f, 0.806f)
                    .addBreakable("zpm3:pipe",          4, 0.328f, 0.914f)
            )
            .commonGroup("functional_blocks", 15,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:crafting_table",  4, 1)
                            .addNonBreakable("minecraft:furnace",         4, 1)
                            .addNonBreakable("minecraft:blast_furnace",   2, 1)
                            .addNonBreakable("minecraft:smoker",          2, 1)
                            .addNonBreakable("minecraft:stonecutter",     2, 1)
                            .addNonBreakable("minecraft:barrel",          3, 1)
                            .addNonBreakable("minecraft:chest",           2, 1)
                            .addNonBreakable("minecraft:hopper",          1, 1)
                            .addNonBreakable("minecraft:dispenser",       2, 1)
                            .addNonBreakable("minecraft:dropper",         2, 1)
            )
            .commonGroup("lighting", 18,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:torch",       560, 2, 7)
                            .addNonBreakable("minecraft:lantern",     315, 1, 3)
                            .addNonBreakable("minecraft:redstone_torch", 252, 2, 4)
                            .addNonBreakable("zpm3:torch2",           280, 1, 2)
                            .addNonBreakable("zpm3:torch3",           210, 1)
                            .addNonBreakable("zpm3:lantern3",         252, 1, 2)
                            .addNonBreakable("zpm3:lantern4",         189, 1)
                            .addNonBreakable("zpm3:wall_lamp",        162, 1)
                            .addNonBreakable("zpm3:block_lamp",       90, 1)
            )
            .commonGroup("cement", 12, (g) -> g
                    .addNonBreakable("zpm3:cement_material",  5, 1)
                    .addNonBreakable("zpm3:scrap_stack_material", 4, 1, 3)
            )
            .commonGroup("technical", 12,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:redstone",             5, 1, 5, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:redstone_torch",       4, 1, 3)
                            .addNonBreakable("minecraft:repeater",             3, 1, 2)
                            .addNonBreakable("minecraft:comparator",           2, 1)
                            .addNonBreakable("minecraft:piston",               3, 1)
                            .addNonBreakable("minecraft:sticky_piston",        2, 1)
                            .addNonBreakable("minecraft:observer",              2, 1)
                            .addNonBreakable("minecraft:lever",                3, 1, 2)
                            .addNonBreakable("minecraft:stone_button",         3, 1, 3)
                            .addNonBreakable("minecraft:stone_pressure_plate", 2, 1, 2)
            )
            .commonGroup("construction_misc", 15,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.3f)), (g) -> g
                            .addNonBreakable("minecraft:scaffolding",       5, 6, 13)
                            .addNonBreakable("minecraft:iron_bars",          4, 2, 7)
                            .addNonBreakable("minecraft:chain",              4, 2, 7)
                            .addNonBreakable("zpm3:chain_link",              3, 2, 7)
                            .addNonBreakable("minecraft:ladder",              4, 3, 10)
                            .addNonBreakable("minecraft:oak_fence",           3, 3, 10)
                            .addNonBreakable("minecraft:oak_fence_gate",      2, 2, 7)
                            .addNonBreakable("minecraft:cobblestone_wall",           3, 3, 10)
            )
            .commonGroup("materials", 15,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("minecraft:iron_ingot",   21, 1, 2, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:copper_ingot", 35, 1, 3, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:iron_nugget", 35, 1, 5, ZPRandomization.power(1.5f))
                            .addNonBreakable("minecraft:coal",         30, 1, 4, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:scrap_material",    42, 2, 5, ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:chisel_material",    28, 1)
                            .addNonBreakable("zpm3:shelves_material",   28, 1)
            )
            .bonusGroup("building_store_tier2_bonus", 0.01008f, (g) -> g
                    .addNonBreakable("zpm3:cement_material",       21, 1)
                    .addNonBreakable("zpm3:wall_lamp",              18, 1)
                    .addNonBreakable("zpm3:block_lamp",             10, 1)
                    .addNonBreakable("minecraft:stonecutter",       14, 1)
                    .addNonBreakable("minecraft:blast_furnace",     7, 1)
                    .addNonBreakable("minecraft:smoker",            7, 1)
                    .addNonBreakable("minecraft:iron_block",        7, 1)
            )
            .bonusGroup("souvenir_building_store_tier2", 0.027f, (g) -> g
                    .addNonBreakable("minecraft:armor_stand", 2, 1)
                    .addNonBreakable("minecraft:item_frame", 5, 1)
                    .addNonBreakable("minecraft:painting", 3, 1)
            )
            .bonusGroup("lamps_building_store_tier2", 0.009f, (g) -> g
                    .addNonBreakable("zpm3:wall_lamp", 9, 1)
                    .addNonBreakable("zpm3:block_lamp", 5, 1)
            )
            .build(new ZPLootTable.RollRules(0.91f, 1, 3, ZPRandomization.power(2.27f)));

    // ====================================================

    public static final ZPLootTable loot_building_store_tier1 = ZPLootTable.builder("loot_building_store_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("building_materials", 55,
                    new ZPLootTable.RollRules(1.0f, 1, 5, ZPRandomization.power(1.25f)), (g) -> g
                            .addNonBreakable("minecraft:oak_planks",          8, 3, 11)
                            .addNonBreakable("minecraft:spruce_planks",       6, 3, 11)
                            .addNonBreakable("minecraft:birch_planks",       5, 3, 11)
                            .addNonBreakable("minecraft:cobblestone",        8, 3, 14)
                            .addNonBreakable("minecraft:stone",               7, 3, 14)
                            .addNonBreakable("minecraft:stone_bricks",       6, 3, 11)
                            .addNonBreakable("minecraft:bricks",              5, 3, 11)
                            .addNonBreakable("minecraft:gravel",              6, 3, 11)
                            .addNonBreakable("minecraft:sand",                5, 3, 11)
                            .addNonBreakable("minecraft:glass",               5, 2, 7)
                            .addNonBreakable("minecraft:glass_pane",           4, 3, 11)
                            .addNonBreakable("minecraft:terracotta",          4, 3, 11)
                            .addNonBreakable("minecraft:oak_log",              5, 2, 7)
                            .addNonBreakable("minecraft:stone_slab",           4, 3, 11)
                            .addNonBreakable("minecraft:oak_slab",             4, 3, 11)
                            .addNonBreakable("minecraft:stone_stairs",         4, 3, 11)
                            .addNonBreakable("minecraft:oak_stairs",           4, 3, 11)
                            .addNonBreakable("minecraft:oak_fence",            4, 3, 11)
                            .addNonBreakable("minecraft:oak_fence_gate",       3, 2, 7)
                            .addNonBreakable("minecraft:ladder",               4, 3, 11)
                            .addNonBreakable("minecraft:iron_bars",            3, 2, 7)
                            .addNonBreakable("minecraft:chain",                3, 2, 5)
                            .addNonBreakable("minecraft:scaffolding",                3, 7, 28)
            )
            .commonGroup("mod_building_materials", 35,
                    new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(1.35f)), (g) -> g
                            .addNonBreakable("zpm3:ancient_bricks",       5, 3, 14)
                            .addNonBreakable("zpm3:black_bricks",          5, 3, 14)
                            .addNonBreakable("zpm3:green_bricks",          4, 3, 14)
                            .addNonBreakable("zpm3:gray_bricks",           5, 3, 14)
                            .addNonBreakable("zpm3:asphalt",               6, 3, 14)
                            .addNonBreakable("zpm3:asphalt_marking",       4, 3, 14)
                            .addNonBreakable("zpm3:cement_material",       3, 1)
                            .addNonBreakable("zpm3:cracked_crafting_table", 2, 1)
            )
            .commonGroup("colored_stone", 25,
                    new ZPLootTable.RollRules(1.0f, 1, 4, ZPRandomization.uniform()), (g) -> g
                            .addNonBreakable("zpm3:stone_white",      3, 7, 21)
                            .addNonBreakable("zpm3:stone_black",      3, 7, 21)
                            .addNonBreakable("zpm3:stone_blue",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_brown",      3, 7, 21)
                            .addNonBreakable("zpm3:stone_cyan",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_gray",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_green",      3, 7, 21)
                            .addNonBreakable("zpm3:stone_light_blue", 3, 7, 21)
                            .addNonBreakable("zpm3:stone_light_gray", 3, 7, 21)
                            .addNonBreakable("zpm3:stone_lime",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_magenta",    3, 7, 21)
                            .addNonBreakable("zpm3:stone_orange",     3, 7, 21)
                            .addNonBreakable("zpm3:stone_pink",       3, 7, 21)
                            .addNonBreakable("zpm3:stone_purple",     3, 7, 21)
                            .addNonBreakable("zpm3:stone_red",        3, 7, 21)
                            .addNonBreakable("zpm3:stone_yellow",     3, 7, 21)
            )
            .commonGroup("tools", 25, (g) -> g
                    .addBreakable("minecraft:stone_pickaxe",  8, 0.344f, 0.837f)
                    .addBreakable("minecraft:stone_axe",      7, 0.344f, 0.837f)
                    .addBreakable("minecraft:stone_shovel",   5, 0.344f, 0.837f)
                    .addBreakable("minecraft:iron_shovel",    3, 0.129f, 0.481f)
                    .addBreakable("minecraft:iron_axe",        3, 0.129f, 0.481f)
                    .addBreakable("zpm3:wrench",              4, 0.129f, 0.397f)
                    .addBreakable("zpm3:metal_cutters",       3, 0.129f, 0.397f)
                    .addBreakable("zpm3:crowbar",             3, 0.129f, 0.481f)
                    .addBreakable("zpm3:sledgehammer",        2, 0.094f, 0.363f)
                    .addBreakable("zpm3:pipe",                4, 0.26f, 0.644f)
            )
            .commonGroup("lighting", 15, (g) -> g
                    .addNonBreakable("minecraft:torch",        840, 2, 5)
                    .addNonBreakable("minecraft:lantern",      364, 1, 2)
                    .addNonBreakable("zpm3:torch2",            315, 1)
                    .addNonBreakable("zpm3:lantern3",          182, 1)
                    .addNonBreakable("zpm3:wall_lamp",         117, 1)
                    .addNonBreakable("zpm3:block_lamp",        65, 1)
            )
            .commonGroup("materials", 18,
                    new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                            .addNonBreakable("zpm3:scrap_material",       8, 2, 7, ZPRandomization.power(2.0f))
                            .addNonBreakable("zpm3:scrap_stack_material",  4, 1, 3, ZPRandomization.power(1.5f))
                            .addNonBreakable("zpm3:chisel_material",       4, 1)
                            .addNonBreakable("zpm3:shelves_material",      4, 1)
            )
            .commonGroup("utility", 10, (g) -> g
                    .addNonBreakable("minecraft:oak_door",       3, 1)
                    .addNonBreakable("minecraft:oak_trapdoor",   3, 1)
                    .addNonBreakable("minecraft:oak_button",      4, 1, 3)
                    .addNonBreakable("minecraft:lever",           3, 1, 2)
                    .addNonBreakable("minecraft:stone_button",    3, 1, 3)
                    .addNonBreakable("minecraft:stone_pressure_plate", 2, 1, 2)
            )
            .commonGroup("workshop", 6, (g) -> g
                    .addNonBreakable("minecraft:crafting_table",  2, 1)
                    .addNonBreakable("minecraft:furnace",         2, 1)
                    .addNonBreakable("minecraft:barrel",          2, 1)
                    .addNonBreakable("minecraft:chest",           1, 1)
            )
            .bonusGroup("building_store_bonus", new ZPLootTable.RollRules(0.00528f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("zpm3:cement_material",      2, 1)
                    .addNonBreakable("zpm3:ancient_bricks",        3, 7, 14)
                    .addNonBreakable("zpm3:black_bricks",           3, 7, 14)
                    .addNonBreakable("zpm3:gray_bricks",            3, 7, 14)
                    .addNonBreakable("zpm3:asphalt",                3, 7, 14)
                    .addNonBreakable("zpm3:scrap_stack_material",  2, 1, 3)
                    .addNonBreakable("minecraft:stonecutter",      1, 1)
            )
            .bonusGroup("souvenir_building_store_tier1", 0.012f, (g) -> g
                    .addNonBreakable("minecraft:flower_pot", 3, 1)
                    .addNonBreakable("minecraft:item_frame", 2, 1)
            )
            .bonusGroup("lamps_building_store_tier1", 0.014f, (g) -> g
                    .addNonBreakable("zpm3:wall_lamp", 9, 1)
                    .addNonBreakable("zpm3:block_lamp", 5, 1)
            )
            .build(new ZPLootTable.RollRules(0.86f, 1, 3, ZPRandomization.power(2.34f)));

    // ====================================================

    public static final ZPLootTable loot_bar_tier1 = ZPLootTable.builder("loot_bar_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_village_tier1")
            )
            .commonGroup("food", 35, new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.5f)), (g) -> g
                    .addNonBreakable("minecraft:cooked_porkchop",  6, 1)
                    .addNonBreakable("minecraft:mutton",           5, 1)
                    .addNonBreakable("minecraft:porkchop",         5, 1)
                    .addNonBreakable("minecraft:beef",             6, 1)
                    .addNonBreakable("minecraft:cooked_beef",      6, 1)
                    .addNonBreakable("minecraft:cooked_mutton",    6, 1)
                    .addNonBreakable("minecraft:spider_eye",       2, 1)
                    .addNonBreakable("minecraft:suspicious_stew",  2, 1)
                    .addNonBreakable("zpm3:soda",                  8, 1, 2)
                    .addNonBreakable("zpm3:water",                 5, 1)
                    .addNonBreakable("zpm3:vodka_medicine",    3, 1, 2, ZPRandomization.power(3.0f))
                    .addNonBreakable("zpm3:whiskey_medicine",    1, 1, 2, ZPRandomization.power(3.0f))
                    .addNonBreakable("zpm3:rotten_apple",          3, 1, 2))
            .commonGroup("bar_tools", 20, (g) -> g
                    .addBreakable("zpm3:broom",       8, 0.3f, 0.7f)
                    .addBreakable("zpm3:cleaver",     5, 0.26f, 0.66f)
                    .addBreakable("zpm3:iron_club",   2, 0.129f, 0.481f)
                    .addBreakable("zpm3:bat",         6, 0.26f, 0.644f)
                    .addNonBreakable("zpm3:plate",    8, 1, 3))
            .commonGroup("medical", 20, (g) -> g
                    .addNonBreakable("zpm3:vodka_medicine",    4, 1, 2, ZPRandomization.power(3.0f))
                    .addNonBreakable("zpm3:anti_headache_pill", 3, 1)
                    .addNonBreakable("zpm3:whiskey_medicine",    3, 1, 2, ZPRandomization.power(3.0f))
                    .addNonBreakable("zpm3:drugs",              2, 1, 2, ZPRandomization.power(3.0f)))
            .commonGroup("fire", 10, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(2.5f)), (g) -> g
                    .addBreakable("zpm3:matches",            126, 0.05f, 0.20f)
                    .addBreakable("minecraft:flint_and_steel", 63, 0.169f, 0.46f)
                    .addNonBreakable("minecraft:charcoal",     113, 1, 2)
                    .addNonBreakable("minecraft:coal",         113, 1, 2)
                    .addNonBreakable("minecraft:campfire",     30, 1)
                    .addNonBreakable("zpm3:campfire2",          47, 1)
                    .addNonBreakable("zpm3:lantern3",           63, 1))
            .commonGroup("ammunition", 6, new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(2f)), (g) -> g
                    .addNonBreakable("zpm3:_shotgun",          3, 1, 4,  ZPRandomization.power(2.5f))
                    .addNonBreakable("zpm3:_colt",             4, 1, 5,  ZPRandomization.power(2.5f))
                    .addNonBreakable("zpm3:_handmade_pistol",  3, 1, 3,  ZPRandomization.power(2.5f))
                    .addNonBreakable("zpm3:_uzi",              1, 1, 8, ZPRandomization.power(3.0f))
                    .addNonBreakable("zpm3:_makarov",          3, 1, 5,  ZPRandomization.power(2.5f)))
            .commonGroup("utility", 8, (g) -> g
                    .addNonBreakable("minecraft:clock", 2, 1)
                    .addNonBreakable("zpm3:plate",      6, 1, 3))
            .bonusGroup("bar_bonus", 0.0088f, (g) -> g
                    .addNonBreakable("zpm3:whiskey_medicine",    2, 1, 2, ZPRandomization.power(2.0f))
                    .addNonBreakable("zpm3:vodka_medicine",     4, 1, 2, ZPRandomization.power(2.0f))
                    .addNonBreakable("zpm3:drugs",              2, 1, 2, ZPRandomization.power(2.0f))
                    .addNonBreakable("minecraft:gold_nugget",   2, 1, 3)
                    .addNonBreakable("minecraft:clock",         1, 1)
                    .addNonBreakable("zpm3:lantern3",           1, 1))
            .bonusGroup("souvenir_bar_tier1", 0.022f, (g) -> g
                    .addNonBreakable("minecraft:music_disc_13", 1, 1)
                    .addNonBreakable("minecraft:note_block", 3, 1)
                    .addNonBreakable("minecraft:glass_bottle", 5, 1)
            )
            .build(new ZPLootTable.RollRules(0.82f, 1, 3, ZPRandomization.power(2.3f)));

    // =============================================

    public static final ZPLootTable loot_restaurant_tier1 = ZPLootTable.builder("loot_restaurant_tier1")
            .extendBy(ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"))
            .commonGroup("food", 69, new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.6f)), (g) -> g
                    .addNonBreakable("zpm3:fried_tropical_fish", 5, 1, 2)
                    .addNonBreakable("minecraft:cooked_salmon",    3, 1, 2)
                    .addNonBreakable("zpm3:water",                 7, 1, 2)
                    .addNonBreakable("zpm3:minecake",              2, 1)
                    .addNonBreakable("zpm3:jam",                   4, 1, 2)
                    .addNonBreakable("minecraft:cooked_beef",      2, 1)
                    .addNonBreakable("minecraft:cooked_cod",       6, 1, 2)
                    .addNonBreakable("minecraft:cooked_porkchop",  2, 1)
                    .addNonBreakable("minecraft:cooked_mutton",    3, 1)
                    .addNonBreakable("minecraft:cooked_chicken",   4, 1, 2)
                    .addNonBreakable("minecraft:cooked_rabbit",    4, 1, 2)
                    .addNonBreakable("minecraft:baked_potato",     8, 1, 2)
                    .addNonBreakable("zpm3:whiskey_medicine", 1, 1)
                    .addNonBreakable("minecraft:egg",              5, 1, 2))
            .commonGroup("meals", 21, (g) -> g
                    .addNonBreakable("minecraft:honey_bottle",   3, 1)
                    .addNonBreakable("minecraft:rabbit_stew",    3, 1)
                    .addNonBreakable("minecraft:beetroot_soup",  7, 1)
                    .addNonBreakable("minecraft:cake",            1, 1))
            .commonGroup("restaurant_food", 32, new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:bread",          60, 1, 3)
                    .addNonBreakable("minecraft:cookie",          60, 1, 2)
                    .addNonBreakable("minecraft:sugar",           60, 1, 2)
                    .addNonBreakable("minecraft:wheat",           48, 1, 2)
                    .addNonBreakable("minecraft:coal",            52, 1, 2)
                    .addNonBreakable("minecraft:charcoal",        39, 1, 2))
            .commonGroup("restaurant_tools", 15, (g) -> g
                    .addBreakable("zpm3:cleaver",          5, 0.38f, 0.85f)
                    .addBreakable("zpm3:broom", 2, 0.39f, 0.82f)
                    .addBreakable("minecraft:shears",      4, 0.2f, 0.69f)
                    .addBreakable("zpm3:matches",          3, 0.09f, 0.38f))
            .commonGroup("tableware", 26, new ZPLootTable.RollRules(1.0f, 1, 3, ZPRandomization.power(2.5f)), (g) -> g
                    .addNonBreakable("zpm3:plate",            10, 1, 2)
                    .addNonBreakable("minecraft:bowl",         7, 1, 2)
                    .addNonBreakable("minecraft:glass_bottle", 6, 1, 2)
                    .addNonBreakable("minecraft:glass",         5, 1, 2))
            .commonGroup("kitchen", 8, (g) -> g
                    .addNonBreakable("minecraft:campfire",  11, 1)
                    .addNonBreakable("minecraft:barrel",    18, 1)
                    .addNonBreakable("minecraft:smoker",    12, 1)
                    .addNonBreakable("minecraft:cauldron",  6, 1))
            .commonGroup("survival", 4, (g) -> g
                    .addNonBreakable("zpm3:whiskey_medicine", 1, 1))
            .bonusGroup("restaurant_bonus", 0.004f, (g) -> g
                    .addNonBreakable("minecraft:golden_carrot", 1, 1)
                    .addNonBreakable("minecraft:honey_bottle",  2, 1)
                    .addNonBreakable("minecraft:cake",          1, 1))
            .bonusGroup("souvenir_restaurant_tier1", 0.024f, (g) -> g
                    .addNonBreakable("minecraft:candle", 4, 1)
                    .addNonBreakable("minecraft:honey_bottle", 2, 1)
                    .addNonBreakable("minecraft:cake", 1, 1)
            )
            .build(new ZPLootTable.RollRules(0.81f, 1, 2, ZPRandomization.power(1.84f)));

    // =============================================

    public static final ZPLootTable loot_kitchen_tier1 = ZPLootTable.builder("loot_kitchen_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    new ZPLootTable.TableExtension("zpm3:loot_city_tier1", new ZPLootTable.RollRules(0.092f, 1, 1, ZPRandomization.uniform()))
            )
            .commonGroup("food", 70, new ZPLootTable.RollRules(1.0f, 2, 6, ZPRandomization.power(2.0f)), (g) -> g
                    .addNonBreakable("zpm3:fried_tropical_fish", 3, 1, 2)
                    .addNonBreakable("zpm3:water",                 30, 1)
                    .addNonBreakable("minecraft:bread",             24, 1, 2)
                    .addNonBreakable("minecraft:carrot",            24, 1, 3)
                    .addNonBreakable("minecraft:potato",            24, 1, 3)
                    .addNonBreakable("minecraft:apple",             21, 1, 2)
                    .addNonBreakable("minecraft:beetroot",          18, 1, 3)
                    .addNonBreakable("minecraft:egg",               13, 1, 3)
                    .addNonBreakable("minecraft:chicken",            18, 1)
                    .addNonBreakable("minecraft:rabbit",             15, 1)
                    .addNonBreakable("minecraft:mutton",             21, 1)
                    .addNonBreakable("minecraft:beef",               18, 1)
                    .addNonBreakable("minecraft:porkchop",           18, 1)
                    .addNonBreakable("minecraft:tropical_fish",      12, 1)
                    .addNonBreakable("minecraft:pufferfish",         6, 1)
                    .addNonBreakable("minecraft:kelp",               18, 1, 5)
                    .addNonBreakable("minecraft:dried_kelp",         18, 1, 5)
                    .addNonBreakable("minecraft:sweet_berries",      15, 1, 3)
                    .addNonBreakable("minecraft:glow_berries",       12, 1, 3)
                    .addNonBreakable("minecraft:poisonous_potato",   6, 1)
                    .addNonBreakable("minecraft:cookie",             15, 1, 2)
                    .addNonBreakable("zpm3:chocolate",                15, 1)
                    .addNonBreakable("zpm3:peaches",                  15, 1)
                    .addNonBreakable("zpm3:sprats",                   15, 1)
                    .addNonBreakable("zpm3:bean",                     15, 1)
                    .addNonBreakable("zpm3:jam",                      12, 1)
                    .addNonBreakable("zpm3:soda",                     12, 1)
                    .addNonBreakable("zpm3:mysterious_can",           15, 1)
                    .addNonBreakable("zpm3:minecake",                 6, 1)
                    .addNonBreakable("minecraft:egg",  7, 2, 4)
                    .addNonBreakable("zpm3:rotten_apple",             6, 1))
            .commonGroup("stew", 20, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:rabbit_stew",    4, 1)
                    .addNonBreakable("minecraft:beetroot_soup",  5, 1)
                    .addNonBreakable("minecraft:mushroom_stew",  5, 1)
                    .addNonBreakable("minecraft:suspicious_stew", 3, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 19);
                                        tag.putInt("EffectDuration", 100);
                                    })
                            ))
                    )
                    .addNonBreakable("minecraft:suspicious_stew", 2, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 17);
                                        tag.putInt("EffectDuration", 300);
                                    })
                            ))
                    )
                    .addNonBreakable("minecraft:suspicious_stew", 2, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 18);
                                        tag.putInt("EffectDuration", 600);
                                    })
                            ))
                    )
                    .addNonBreakable("minecraft:suspicious_stew", 1, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 8);
                                        tag.putInt("EffectDuration", 100);
                                    })
                            ))
                    ))
            .commonGroup("kitchen_tools", 38, (g) -> g
                    .addBreakable("minecraft:wooden_axe", 8, 0.269f, 0.66f)
                    .addBreakable("minecraft:stone_axe", 7, 0.177f, 0.469f)
                    .addBreakable("minecraft:golden_axe", 4, 0.137f, 0.489f)
                    .addBreakable("minecraft:iron_axe", 3, 0.273f, 0.65f)
                    .addBreakable("zpm3:cleaver", 7, 0.34f, 0.77f)
                    .addBreakable("zpm3:broom", 4, 0.36f, 0.78f)
                    .addBreakable("minecraft:shears", 5, 0.177f, 0.56f)
                    .addBreakable("minecraft:flint_and_steel", 3, 0.177f, 0.469f)
                    .addBreakable("zpm3:matches", 4, 0.05f, 0.20f))
            .commonGroup("kitchen_supplies", 30, new ZPLootTable.RollRules(1.0f, 2, 5, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:bowl",          140, 1, 4)
                    .addNonBreakable("minecraft:glass_bottle",   98, 1, 3)
                    .addNonBreakable("minecraft:glass",          70, 1, 4)
                    .addNonBreakable("minecraft:wheat",          70, 1, 4)
                    .addNonBreakable("minecraft:sugar",          70, 1, 3)
                    .addNonBreakable("minecraft:flint",           56, 1, 2)
                    .addNonBreakable("minecraft:coal",            75, 1, 3)
                    .addNonBreakable("minecraft:charcoal",        60, 1, 3)
                    .addNonBreakable("zpm3:plate",                 112, 1, 3))
            .commonGroup("kitchen_blocks", 12, (g) -> g
                    .addNonBreakable("minecraft:campfire",  11, 1)
                    .addNonBreakable("minecraft:barrel",    12, 1)
                    .addNonBreakable("minecraft:chest",     6, 1)
                    .addNonBreakable("minecraft:furnace",   12, 1)
                    .addNonBreakable("minecraft:smoker",    6, 1))
            .bonusGroup("kitchen_bonus", 0.0045f, (g) -> g
                    .addNonBreakable("minecraft:golden_carrot",  1, 1)
                    .addNonBreakable("minecraft:gold_ingot",     1, 1)
                    .addNonBreakable("minecraft:emerald",        1, 1)
                    .addNonBreakable("minecraft:iron_ingot",     1, 1)
                    .addNonBreakable("minecraft:cake",            2, 1)
                    .addNonBreakable("minecraft:honey_bottle",   2, 1))
            .bonusGroup("souvenir_kitchen_tier1", 0.013f, (g) -> g
                    .addNonBreakable("minecraft:flower_pot", 3, 1)
                    .addNonBreakable("minecraft:candle", 2, 1)
            )
            .build(new ZPLootTable.RollRules(0.73f, 1, 3, ZPRandomization.power(2.53f)));

    // =============================================

    public static final ZPLootTable loot_garage_tier1 = ZPLootTable.builder("loot_garage_tier1")
            .extendBy(
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_city_tier1"),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"),
                    new ZPLootTable.TableExtension("zpm3:loot_village_tier1",
                            new ZPLootTable.RollRules(0.0432f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_village_tier2",
                            new ZPLootTable.RollRules(0.0432f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_village_tier3",
                            new ZPLootTable.RollRules(0.0432f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_city_tier2",
                            new ZPLootTable.RollRules(0.02592f, 1, 1, ZPRandomization.uniform()))
            )
            .commonGroup("garage_tools", 40, (g) -> g
                    .addBreakable("zpm3:sledgehammer",      4, 0.08f, 0.36f)
                    .addBreakable("zpm3:iron_club",          4, 0.16f, 0.51f)
                    .addBreakable("zpm3:pipe",               7, 0.3f, 0.69f)
                    .addBreakable("zpm3:crowbar",            5, 0.11f, 0.43f)
                    .addBreakable("zpm3:broom",              5, 0.22f, 0.61f)
                    .addBreakable("minecraft:shears",        4, 0.22f, 0.61f)
                    .addBreakable("minecraft:fishing_rod",   3, 0.15f, 0.52f))
            .commonGroup("survival", 16, new ZPLootTable.RollRules(1.0f, 1, 2, ZPRandomization.power(3.25f)), (g) -> g
                    .addBreakable("zpm3:bandage",             33, 0f, 0.444f)
                    .addNonBreakable("zpm3:vodka_medicine",   11, 1)
                    .addNonBreakable("minecraft:bucket",      55, 1)
                    .addNonBreakable("minecraft:campfire",   15, 1)
                    .addNonBreakable("minecraft:lead",        44, 1)
                    .addNonBreakable("minecraft:firework_rocket", 33, 1,
                            nbt -> nbt.add("Fireworks", IZPLootNbtContainer.compound(tag -> {
                                tag.putByte("Flight", (byte) 3);
                                tag.put("Explosions", IZPLootNbtContainer.list(
                                        IZPLootNbtContainer.compound(explosion -> {
                                            explosion.putByte("Type", (byte) 0);
                                            explosion.putByte("Flicker", (byte) 0);
                                            explosion.putByte("Trail", (byte) 0);
                                            explosion.putIntArray("Colors", new int[]{0xff0000});
                                        })
                                ));
                            }))
                    )
                    .addBreakable("zpm3:matches",             44, 0.05f, 0.20f))
            .commonGroup("garage_utility", 20, new ZPLootTable.RollRules(1.0f, 2, 4, ZPRandomization.power(1.25f)), (g) -> g
                    .addNonBreakable("minecraft:leather_horse_armor", 3, 1)
                    .addNonBreakable("minecraft:iron_horse_armor",     1, 1)
                    .addNonBreakable("minecraft:writable_book",  3, 1)
                    .addNonBreakable("minecraft:map",             3, 1)
                    .addNonBreakable("minecraft:clock",           2, 1)
                    .addNonBreakable("minecraft:compass",         2, 1)
                    .addNonBreakable("minecraft:name_tag",        2, 1)
                    .addNonBreakable("minecraft:brush",            2, 1))
            .commonGroup("technical", 12, new ZPLootTable.RollRules(1.0f, 3, 6, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:redstone",             5, 1, 4, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:redstone_torch",       4, 1, 2)
                    .addNonBreakable("minecraft:repeater",             2, 1)
                    .addNonBreakable("minecraft:tripwire_hook",        3, 1, 2)
                    .addNonBreakable("minecraft:lever",                3, 1, 2)
                    .addNonBreakable("minecraft:stone_button",         3, 1, 2)
                    .addNonBreakable("minecraft:stone_pressure_plate", 2, 1, 2)
                    .addNonBreakable("minecraft:piston",               2, 1)
                    .addNonBreakable("minecraft:dropper",              2, 1)
                    .addNonBreakable("minecraft:dispenser",            2, 1)
                    .addNonBreakable("minecraft:hopper",               1, 1))
            .commonGroup("blocks", 18, new ZPLootTable.RollRules(1.0f, 3, 6, ZPRandomization.power(1.5f)), (g) -> g
                    .addNonBreakable("minecraft:bricks",              40, 1, 2)
                    .addNonBreakable("minecraft:stone_bricks",       40, 1, 2)
                    .addNonBreakable("minecraft:cobblestone",         50, 1, 3)
                    .addNonBreakable("minecraft:stone",               50, 1, 3)
                    .addNonBreakable("minecraft:oak_planks",          40, 1, 3)
                    .addNonBreakable("minecraft:oak_log",             30, 1, 2)
                    .addNonBreakable("minecraft:glass",               30, 1, 3)
                    .addNonBreakable("minecraft:iron_bars",           30, 1, 4, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:chain",               40, 1, 3)
                    .addNonBreakable("zpm3:chain_link",               30, 1, 5)
                    .addNonBreakable("zpm3:scrap_block",              20, 1)
                    .addNonBreakable("zpm3:scrap_slab",               30, 1, 2)
                    .addNonBreakable("zpm3:scrap_stairs",             20, 1, 2)
                    .addNonBreakable("zpm3:scrap_bars",               30, 1, 3)
                    .addNonBreakable("minecraft:torch",               85, 1, 5)
                    .addNonBreakable("minecraft:redstone_torch",      40, 1, 2)
                    .addNonBreakable("minecraft:lantern",             20, 1, 2)
                    .addNonBreakable("minecraft:barrel",              10, 1)
                    .addNonBreakable("minecraft:campfire",            7, 1))
            .commonGroup("materials", 15, (g) -> g
                    .addNonBreakable("minecraft:iron_ingot",       14, 1, 1, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:iron_nugget",      35, 1, 4, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:copper_ingot",     35, 1, 2, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:coal",              30, 1, 3, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:string",            21, 1, 3)
                    .addNonBreakable("zpm3:scrap_material",         35, 1, 2, ZPRandomization.power(2.0f)))
            .commonGroup("transport", 4, (g) -> g
                    .addNonBreakable("minecraft:rail",      5, 2, 7)
                    .addNonBreakable("minecraft:minecart",  2, 1))
            .commonGroup("rare_technical", 2, (g) -> g
                    .addNonBreakable("minecraft:chest",          1, 1)
                    .addNonBreakable("minecraft:barrel",         2, 1)
                    .addNonBreakable("minecraft:anvil",          1, 1)
                    .addNonBreakable("minecraft:damaged_anvil",  2, 1)
                    .addNonBreakable("minecraft:stonecutter",    1, 1))
            .commonGroup("ammunition", 5, (g) -> g
                    .addNonBreakable("zpm3:_shotgun",          2, 1, 5, ZPRandomization.power(2.0f))
                    .addNonBreakable("zpm3:_handmade_pistol",  3, 1, 5, ZPRandomization.power(2.0f)))
            .bonusGroup("garage_bonus", 0.0083f, (g) -> g
                    .addNonBreakable("minecraft:iron_ingot",       2, 1, 1)
                    .addNonBreakable("minecraft:gold_ingot",       1, 1)
                    .addNonBreakable("minecraft:emerald",          1, 1)
                    .addNonBreakable("minecraft:hopper",            1, 1)
                    .addNonBreakable("minecraft:minecart",          1, 1)
                    .addNonBreakable("zpm3:scrap_block",             2, 1)
                    .addNonBreakable("zpm3:scrap_slab",              2, 1, 2)
                    .addNonBreakable("zpm3:scrap_stairs",            2, 1, 2)
                    .addNonBreakable("zpm3:scrap_bars",              3, 1, 3))
            .bonusGroup("garage_aqualung", 0.0055f, (g) -> g
                    .addBreakable("zpm3:aqualung_costume_helmet",     1, 0.05f, 0.295f)
                    .addBreakable("zpm3:aqualung_costume_chestplate", 1, 0.05f, 0.295f)
                    .addBreakable("zpm3:aqualung_costume_leggings",   1, 0.05f, 0.295f)
                    .addBreakable("zpm3:aqualung_costume_boots",      1, 0.05f, 0.295f))
            .bonusGroup("garage_oxygen", 0.005f, (g) -> g
                    .addBreakable("zpm3:oxygen", 1, 0.10f, 0.30f))
            .bonusGroup("garage_gasmask", 0.0015f, (g) -> g
                    .addBreakable("zpm3:gasmask", 1, 0.12f, 0.38f)
            )
            .bonusGroup("souvenir_garage_tier1", 0.019f, (g) -> g
                    .addNonBreakable("minecraft:tripwire_hook", 3, 1)
                    .addNonBreakable("minecraft:redstone_torch", 3, 1)
                    .addNonBreakable("minecraft:minecart", 1, 1)
            )
            .bonusGroup("lamps_garage_tier1", 0.003f, (g) -> g
                    .addNonBreakable("zpm3:wall_lamp", 9, 1)
                    .addNonBreakable("zpm3:block_lamp", 5, 1)
            )
            .build(new ZPLootTable.RollRules(0.94f, 1, 3, ZPRandomization.power(2.43f)));

    // =============================================

    public static final ZPLootTable loot_city_tier3 = ZPLootTable.builder("loot_city_tier3")
            .extendBy(
                    new ZPLootTable.TableExtension("zpm3:loot_village_tier3",
                            new ZPLootTable.RollRules(0.17f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_city_tier1",
                            new ZPLootTable.RollRules(0.23f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_city_tier2",
                            new ZPLootTable.RollRules(0.52f, 1, 1, ZPRandomization.uniform())),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("melee", 30, (g) -> g
                    .addBreakable("minecraft:iron_sword", 6, 0.191f, 0.692f)
                    .addBreakable("minecraft:iron_axe",   7, 0.191f, 0.692f)
                    .addBreakable("zpm3:iron_club",        5, 0.246f, 0.628f)
                    .addBreakable("zpm3:crowbar",          4, 0.191f, 0.546f)
                    .addBreakable("zpm3:sledgehammer",     2, 0.17f, 0.482f)
                    .addBreakable("zpm3:pipe",              5, 0.382f, 0.8f)
                    .addBreakable("zpm3:golf_club",         4, 0.382f, 0.8f))
            .commonGroup("iron_tools", 20, (g) -> g
                    .addBreakable("minecraft:iron_axe",        8, 0.191f, 0.692f)
                    .addBreakable("minecraft:iron_pickaxe",    8, 0.191f, 0.692f)
                    .addBreakable("minecraft:iron_shovel",     5, 0.191f, 0.692f)
                    .addBreakable("minecraft:iron_hoe",        4, 0.191f, 0.692f))
            .commonGroup("iron_armor", 16, (g) -> g
                    .addBreakable("minecraft:iron_helmet",     1, 0.191f, 0.692f)
                    .addBreakable("minecraft:iron_chestplate", 1, 0.191f, 0.692f)
                    .addBreakable("minecraft:iron_leggings",   1, 0.191f, 0.692f)
                    .addBreakable("minecraft:iron_boots",      1, 0.191f, 0.692f))
            .commonGroup("food", 35, (g) -> g
                    .addNonBreakable("minecraft:golden_carrot",     1, 1)
                    .addNonBreakable("minecraft:cooked_chicken",    8, 1, 2)
                    .addNonBreakable("minecraft:cooked_rabbit",     7, 1, 2)
                    .addNonBreakable("minecraft:cooked_mutton",     6, 1, 2)
                    .addNonBreakable("minecraft:carrot",            8, 1, 2)
                    .addNonBreakable("minecraft:cookie",            7, 1, 2)
                    .addNonBreakable("zpm3:fried_egg",              7, 1, 2)
                    .addNonBreakable("zpm3:peaches",                5, 1, 2)
                    .addNonBreakable("zpm3:sprats",                 5, 1, 2)
                    .addNonBreakable("zpm3:mysterious_can",         5, 1, 2)
                    .addNonBreakable("zpm3:bean",                   6, 1, 2)
                    .addNonBreakable("zpm3:jam",                    4, 1, 2)
                    .addNonBreakable("zpm3:soda",                   4, 1, 2)
                    .addNonBreakable("zpm3:chocolate",              5, 1, 2)
                    .addNonBreakable("zpm3:minecake",               2, 1)
                    .addNonBreakable("zpm3:rotten_apple",           2, 1, 3))
            .commonGroup("medical", 20, (g) -> g
                    .addBreakable("zpm3:bandage",              7, 0.187f, 0.865f)
                    .addNonBreakable("zpm3:anti_poison_pill",  3, 1)
                    .addNonBreakable("zpm3:anti_hunger_pill",  1, 1)
                    .addNonBreakable("zpm3:anti_headache_pill", 6, 1)
                    .addNonBreakable("zpm3:splint",            4, 1)
                    .addNonBreakable("zpm3:aid_kit",           1, 1)
                    .addNonBreakable("zpm3:vodka_medicine",    2, 1)
                    .addNonBreakable("zpm3:whiskey_medicine",  2, 1))
            .commonGroup("materials", 23, (g) -> g
                    .addNonBreakable("minecraft:iron_ingot",    44, 1, 1, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:gold_ingot",    11, 1, 1, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:iron_nugget",  77, 1, 5, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:gold_nugget",  44, 1, 3, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:copper_ingot",  66, 1, 3, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:coal",          59, 1, 3, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:string",        44, 1, 3)
                    .addNonBreakable("zpm3:scrap_material",    55, 1, 3, ZPRandomization.power(2.0f)))
            .commonGroup("firearms_ammo", 20, new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(1.55f)), (g) -> g
                    .addNonBreakable("zpm3:_usp",             4, 7, 17, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_m1911",           4, 8, 19, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_colt",            2, 6,  13,  ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_handmade_pistol", 2, 6,  13,  ZPRandomization.power(1.25f))
                    .addNonBreakable("zpm3:_makarov",         5, 8, 22, ZPRandomization.power(1.5f)))
            .commonGroup("tools", 15, (g) -> g
                    .addBreakable("zpm3:wrench",        5, 0.191f, 0.482f)
                    .addBreakable("zpm3:metal_cutters", 4, 0.191f, 0.482f)
                    .addBreakable("minecraft:flint_and_steel", 2, 0.23f, 0.63f)
                    .addBreakable("minecraft:fishing_rod", 2, 0.23f, 0.63f))
            .commonGroup("survival", 22, (g) -> g
                    .addNonBreakable("zpm3:cement",              14, 1)
                    .addNonBreakable("zpm3:plate",              35, 1, 3)
                    .addNonBreakable("zpm3:water",              56, 1)
                    .addNonBreakable("minecraft:chain",         35, 1, 3)
                    .addNonBreakable("minecraft:lead",          21, 1)
                    .addNonBreakable("minecraft:torch",         45, 1, 5)
                    .addNonBreakable("minecraft:redstone_torch", 21, 1, 3))
            .commonGroup("blocks", 15, new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(2f)), (g) -> g
                    .addNonBreakable("minecraft:iron_bars",      3, 1, 3)
                    .addNonBreakable("minecraft:lantern",        2, 1, 2)
                    .addNonBreakable("minecraft:barrel",         1, 1)
                    .addNonBreakable("minecraft:chest",          1, 1)
                    .addNonBreakable("minecraft:crafting_table", 1, 1)
                    .addNonBreakable("minecraft:furnace",        1, 1)
                    .addNonBreakable("minecraft:stonecutter",    1, 1)
                    .addNonBreakable("minecraft:bookshelf",       2, 1, 2))
            .commonGroup("lighting", 4, (g) -> g
                    .addNonBreakable("zpm3:torch2",      308, 1)
                    .addNonBreakable("minecraft:torch",   385, 1, 5)
                    .addNonBreakable("minecraft:redstone_torch", 126, 1, 2)
                    .addNonBreakable("zpm3:block_lamp",  45, 1)
                    .addNonBreakable("zpm3:wall_lamp",   81, 1))
            .bonusGroup("city_tier3_bonus", new ZPLootTable.RollRules(0.025f, 1, 1, ZPRandomization.power(2.0f)), (g) -> g
                    .addNonBreakable("minecraft:emerald",       3, 1)
                    .addNonBreakable("minecraft:gold_ingot",    1, 1)
                    .addNonBreakable("minecraft:diamond",       1, 1)
                    .addNonBreakable("minecraft:lapis_lazuli",  3, 1, 3)
                    .addNonBreakable("minecraft:map",           3, 1)
                    .addNonBreakable("minecraft:compass",       2, 1)
                    .addNonBreakable("minecraft:clock",         1, 1)
                    .addNonBreakable("minecraft:moss_block",    3, 1, 2)
                    .addNonBreakable("minecraft:mossy_cobblestone", 3, 1, 2)
                    .addNonBreakable("minecraft:flower_pot",    2, 1)
                    .addNonBreakable("minecraft:azalea",        2, 1)
                    .addNonBreakable("minecraft:flowering_azalea", 2, 1))
            .bonusGroup("city_sidearm", 0.029f, (g) -> g
                    .addBreakable("zpm3:usp", 1, 0.21f, 0.48f, nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 3, ZPRandomization.power(2.0f)))
            )
            .bonusGroup("supplies_city_tier3", 0.24f, (g) -> g
                    .addBreakable("minecraft:iron_pickaxe", 3, 0.3f, 0.62f)
                    .addBreakable("zpm3:metal_cutters", 2, 0.25f, 0.52f)
                    .addBreakable("zpm3:aid_kit", 3, 0.24f, 0.56f)
                    .addNonBreakable("minecraft:iron_ingot", 3, 1, 2)
                    .addNonBreakable("zpm3:_makarov", 3, 4, 8)
                    .addNonBreakable("zpm3:_usp", 2, 3, 7)
            )
            .bonusGroup("souvenir_city_tier3", 0.044f, (g) -> g
                    .addNonBreakable("minecraft:experience_bottle", 3, 1)
                    .addNonBreakable("minecraft:spyglass", 2, 1)
                    .addNonBreakable("minecraft:music_disc_blocks", 1, 1)
                    .addNonBreakable("minecraft:amethyst_shard", 4, 1)
            )
            .build(new ZPLootTable.RollRules(0.9f, 1, 3, ZPRandomization.power(2.9f)));

    // =====================================================

    public static final ZPLootTable loot_city_tier2 = ZPLootTable.builder("loot_city_tier2")
            .extendBy(
                    new ZPLootTable.TableExtension("zpm3:loot_city_tier1",
                            new ZPLootTable.RollRules(0.44f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_village_tier3",
                            new ZPLootTable.RollRules(0.25f, 1, 1, ZPRandomization.uniform())),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("armor_iron", 7, (g) -> g
                    .addBreakable("minecraft:iron_helmet",        1, 0.14f, 0.36f)
                    .addBreakable("minecraft:iron_chestplate",    1, 0.14f, 0.36f)
                    .addBreakable("minecraft:iron_leggings",      1, 0.14f, 0.36f)
                    .addBreakable("minecraft:iron_boots",         1, 0.14f, 0.36f))
            .commonGroup("armor_chainmail", 12, (g) -> g
                    .addBreakable("minecraft:chainmail_helmet",     1, 0.2f, 0.48f)
                    .addBreakable("minecraft:chainmail_chestplate", 1, 0.2f, 0.48f)
                    .addBreakable("minecraft:chainmail_leggings",   1, 0.2f, 0.48f)
                    .addBreakable("minecraft:chainmail_boots",      1, 0.2f, 0.48f))
            .commonGroup("armor_leather", 20, (g) -> g
                    .addBreakable("minecraft:leather_helmet",        1, 0.556f, 0.892f)
                    .addBreakable("minecraft:leather_chestplate",    1, 0.556f, 0.892f)
                    .addBreakable("minecraft:leather_leggings",      1, 0.556f, 0.892f)
                    .addBreakable("minecraft:leather_boots",         1, 0.556f, 0.892f))
            .commonGroup("armor_golden", 8, (g) -> g
                    .addBreakable("minecraft:golden_helmet",        1, 0.206f, 0.592f)
                    .addBreakable("minecraft:golden_chestplate",    1, 0.206f, 0.592f)
                    .addBreakable("minecraft:golden_leggings",      1, 0.206f, 0.592f)
                    .addBreakable("minecraft:golden_boots",         1, 0.206f, 0.592f))
            .commonGroup("melee", 24, (g) -> g
                    .addBreakable("minecraft:stone_sword", 10, 0.269f, 0.691f)
                    .addBreakable("minecraft:iron_sword",   2, 0.14f, 0.44f)
                    .addBreakable("zpm3:bat",              10, 0.35f, 0.782f)
                    .addBreakable("zpm3:pipe",              8, 0.35f, 0.782f)
                    .addBreakable("zpm3:golf_club",         6, 0.35f, 0.782f)
                    .addBreakable("zpm3:iron_club",         3, 0.206f, 0.592f)
                    .addBreakable("zpm3:crowbar",           4, 0.206f, 0.592f)
                    .addBreakable("zpm3:cleaver",           4, 0.269f, 0.691f))
            .commonGroup("firearms_makarov", 3, (g) -> g
                    .addBreakable("zpm3:makarov", 1, 0.339f, 0.676f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 2,
                                    ZPRandomization.power(2.0f))))
            .commonGroup("firearms_usp", 3, (g) -> g
                    .addBreakable("zpm3:usp", 1, 0.12f, 0.32f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 3,
                                    ZPRandomization.power(2.0f))))
            .commonGroup("firearms_m1911", 3, (g) -> g
                    .addBreakable("zpm3:m1911", 1, 0.236f, 0.514f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 2,
                                    ZPRandomization.power(2.0f))))
            .commonGroup("firearms_colt", 1, (g) -> g
                    .addBreakable("zpm3:colt", 1, 0.1f, 0.31f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 1,
                                    ZPRandomization.power(2.0f))))
            .commonGroup("firearms_handmade", 2, (g) -> g
                    .addBreakable("zpm3:handmade_pistol", 1, 0.085f, 0.27f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 1,
                                    ZPRandomization.power(2.0f))))
            .commonGroup("firearms_ammo", 20, new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(1.65f)), (g) -> g
                    .addNonBreakable("zpm3:_usp",             4, 5, 11, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_m1911",           4, 5, 11, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_colt",            2, 4, 8,  ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_handmade_pistol", 2, 3, 6,  ZPRandomization.power(1.25f))
                    .addNonBreakable("zpm3:_makarov",         5, 5, 18, ZPRandomization.power(1.5f)))
            .commonGroup("medical", 13, (g) -> g
                    .addBreakable("zpm3:bandage", 8, 0.196f, 0.892f)
                    .addNonBreakable("zpm3:splint", 4, 1)
                    .addNonBreakable("zpm3:anti_headache_pill", 2, 1))
            .commonGroup("food", 36, (g) -> g
                    .addNonBreakable("zpm3:fried_tropical_fish", 2, 1)
                    .addNonBreakable("minecraft:cooked_chicken", 8, 1)
                    .addNonBreakable("minecraft:cooked_rabbit",  6, 1)
                    .addNonBreakable("minecraft:bread",          8, 1, 3)
                    .addNonBreakable("minecraft:tropical_fish",  5, 1, 2)
                    .addNonBreakable("minecraft:salmon",         6, 1, 2)
                    .addNonBreakable("minecraft:cod",            6, 1, 2)
                    .addNonBreakable("minecraft:melon_slice",    6, 1, 3)
                    .addNonBreakable("minecraft:carrot",         6, 1, 3)
                    .addNonBreakable("minecraft:apple",          6, 1, 2)
                    .addNonBreakable("minecraft:sweet_berries",  6, 1, 3)
                    .addNonBreakable("minecraft:glow_berries",   5, 1, 3)
                    .addNonBreakable("minecraft:dried_kelp",     5, 1, 3)
                    .addNonBreakable("zpm3:peaches",             5, 1, 2)
                    .addNonBreakable("zpm3:mysterious_can",      5, 1, 2)
                    .addNonBreakable("zpm3:sprats",              4, 1, 2)
                    .addNonBreakable("zpm3:chocolate",           5, 1, 2)
                    .addNonBreakable("zpm3:minecake",            2, 1)
                    .addNonBreakable("zpm3:jam",                 4, 1, 2)
                    .addNonBreakable("zpm3:bean",                5, 1, 3)
                    .addNonBreakable("zpm3:soda",                4, 1, 2)
                    .addNonBreakable("zpm3:rotten_apple",        2, 1, 3))
            .commonGroup("blocks", 24, new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(2f)), (g) -> g
                    .addNonBreakable("minecraft:bricks",             115, 1, 3)
                    .addNonBreakable("minecraft:stone_bricks",      115, 1, 3)
                    .addNonBreakable("minecraft:glass",             115, 1, 3)
                    .addNonBreakable("minecraft:oak_planks",        115, 1, 3)
                    .addNonBreakable("minecraft:oak_log",           92, 1, 3)
                    .addNonBreakable("minecraft:cobblestone",       115, 1, 3)
                    .addNonBreakable("minecraft:stone",             115, 1, 3)
                    .addNonBreakable("minecraft:mossy_cobblestone", 69, 1, 3)
                    .addNonBreakable("minecraft:terracotta",        69, 1, 3)
                    .addNonBreakable("zpm3:chain_link",             46, 1, 3)
                    .addNonBreakable("minecraft:crafting_table",     23, 1)
                    .addNonBreakable("minecraft:furnace",            23, 1)
                    .addNonBreakable("minecraft:barrel",             23, 1)
                    .addNonBreakable("minecraft:chest",              23, 1)
                    .addNonBreakable("minecraft:bookshelf",          23, 1)
                    .addNonBreakable("minecraft:campfire",           16, 1))
            .commonGroup("materials", 25, (g) -> g
                    .addNonBreakable("minecraft:iron_ingot",       3, 1, 1, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:gold_ingot",        1, 1)
                    .addNonBreakable("minecraft:iron_nugget",      6, 1, 4, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:gold_nugget",      4, 1, 3, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:leather",          5, 1, 3)
                    .addNonBreakable("minecraft:rabbit_hide",      4, 1, 3)
                    .addNonBreakable("minecraft:copper_ingot",     6, 1, 3)
                    .addNonBreakable("zpm3:scrap_material",        5, 1, 3, ZPRandomization.power(2.0f))
                    .addNonBreakable("zpm3:chisel_material",       4, 1)
                    .addNonBreakable("zpm3:shelves_material",      4, 1))
            .commonGroup("tools", 14, (g) -> g
                    .addBreakable("zpm3:wrench",        5, 0.15f, 0.446f)
                    .addBreakable("zpm3:metal_cutters", 4, 0.15f, 0.446f)
                    .addBreakable("zpm3:matches",       3, 0.085f, 0.27f))
            .commonGroup("survival", 26, (g) -> g
                    .addNonBreakable("minecraft:coal",         24, 1, 3)
                    .addNonBreakable("zpm3:plate", 25, 1, 3)
                    .addNonBreakable("minecraft:torch", 48, 1, 5)
                    .addNonBreakable("zpm3:torch2", 30, 1)
                    .addNonBreakable("zpm3:torch3", 24, 1, 5)
                    .addNonBreakable("zpm3:torch4", 18, 1, 5)
                    .addNonBreakable("zpm3:lantern3", 20, 1, 2)
                    .addNonBreakable("zpm3:lantern4", 15, 1, 2))
            .commonGroup("lighting", 5, (g) -> g
                    .addNonBreakable("zpm3:wall_lamp", 63, 1)
                    .addNonBreakable("zpm3:block_lamp", 35, 1)
                    .addNonBreakable("zpm3:lantern3", 392, 1, 2)
                    .addNonBreakable("zpm3:lantern4", 294, 1, 2)
                    .addNonBreakable("zpm3:torch2", 448, 1, 5)
                    .addNonBreakable("zpm3:torch3", 336, 1, 5)
                    .addNonBreakable("zpm3:torch4", 224, 1, 5))
            .bonusGroup("city_bonus", 0.012f, (g) -> g
                    .addNonBreakable("minecraft:iron_nugget",    3, 1, 5)
                    .addNonBreakable("minecraft:iron_ingot",     1, 1, 1)
                    .addNonBreakable("minecraft:map",             3, 1)
                    .addNonBreakable("minecraft:compass",         2, 1)
                    .addNonBreakable("minecraft:clock",           1, 1)
                    .addNonBreakable("minecraft:gold_nugget",   3, 1, 3)
                    .addNonBreakable("minecraft:explorer_pottery_sherd", 4, 1))
            .bonusGroup("city_bonus2", 0.00178f, (g) -> g
                    .addNonBreakable("zpm3:cement",              1, 1)
                    .addNonBreakable("minecraft:gold_ingot",    1, 1)
                    .addNonBreakable("minecraft:emerald",       2, 1)
                    .addNonBreakable("minecraft:diamond",       1, 1))
            .bonusGroup("supplies_city_tier2", 0.048f, (g) -> g
                    .addBreakable("minecraft:iron_pickaxe", 3, 0.3f, 0.62f)
                    .addBreakable("zpm3:metal_cutters", 2, 0.25f, 0.52f)
                    .addBreakable("zpm3:aid_kit", 3, 0.24f, 0.56f)
                    .addNonBreakable("minecraft:iron_ingot", 3, 1, 2)
                    .addNonBreakable("zpm3:_makarov", 3, 4, 8)
                    .addNonBreakable("zpm3:_usp", 2, 3, 7)
            )
            .bonusGroup("souvenir_city_tier2", 0.024f, (g) -> g
                    .addNonBreakable("minecraft:writable_book", 3, 1)
                    .addNonBreakable("minecraft:painting", 3, 1)
                    .addNonBreakable("minecraft:name_tag", 2, 1)
            )
            .build(new ZPLootTable.RollRules(0.74f, 1, 2, ZPRandomization.power(3f)));

    // =======================================================

    public static final ZPLootTable loot_city_tier1 = ZPLootTable.builder("loot_city_tier1")
            .extendBy(
                    new ZPLootTable.TableExtension("zpm3:loot_village_tier2",
                            new ZPLootTable.RollRules(0.07f, 1, 1, ZPRandomization.uniform())),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("armor_leather", 30, (g) -> g
                    .addBreakable("minecraft:leather_helmet",     1, 0.141f, 0.317f)
                    .addBreakable("minecraft:leather_chestplate", 1, 0.141f, 0.317f)
                    .addBreakable("minecraft:leather_leggings",   1, 0.141f, 0.317f)
                    .addBreakable("minecraft:leather_boots",      1, 0.141f, 0.317f))
            .commonGroup("armor_chainmail", 6, (g) -> g
                    .addBreakable("minecraft:chainmail_helmet",     1, 0.06f, 0.137f)
                    .addBreakable("minecraft:chainmail_chestplate", 1, 0.06f, 0.137f)
                    .addBreakable("minecraft:chainmail_leggings",   1, 0.06f, 0.137f)
                    .addBreakable("minecraft:chainmail_boots",      1, 0.06f, 0.137f))
            .commonGroup("firearms_makarov",2,
                    (g) -> g
                            .addBreakable("zpm3:makarov", 1, 0.153f, 0.363f,
                                    nbt -> nbt.addRandom(
                                            "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                            0, 1,
                                            ZPRandomization.power(2.5f))))
            .commonGroup("firearms_handmade_pistol", 2,
                    (g) -> g
                            .addBreakable("zpm3:handmade_pistol", 1, 0.097f, 0.298f,
                                    nbt -> nbt.addRandom(
                                            "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                            0, 1,
                                            ZPRandomization.power(2.5f))))
            .commonGroup("firearms_m1911", 1,
                    (g) -> g
                            .addBreakable("zpm3:m1911", 1, 0.12f, 0.363f,
                                    nbt -> nbt.addRandom(
                                            "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                            0, 1,
                                            ZPRandomization.power(2.5f))))
            .commonGroup("firearms_colt", 1,
                    (g) -> g
                            .addBreakable("zpm3:colt", 1, 0.06f, 0.175f,
                                    nbt -> nbt.addRandom(
                                            "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                            0, 1,
                                            ZPRandomization.power(2.5f))))
            .commonGroup("firearms_usp", 1,
                    (g) -> g
                            .addBreakable("zpm3:usp", 1, 0.02f, 0.075f,
                                    nbt -> nbt.addRandom(
                                            "zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(),
                                            0, 1,
                                            ZPRandomization.power(2.5f))))
            .commonGroup("firearms_ammo", 8, new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(2f)), (g) -> g
                    .addNonBreakable("zpm3:_makarov",        5, 2, 5, ZPRandomization.power(2.5f))
                    .addNonBreakable("zpm3:_handmade_pistol", 3, 2, 4, ZPRandomization.power(2.5f))
                    .addNonBreakable("zpm3:_colt",           2, 2, 3, ZPRandomization.power(2.5f))
                    .addNonBreakable("zpm3:_m1911",          2, 2, 5, ZPRandomization.power(2.5f))
                    .addNonBreakable("zpm3:_usp",            1, 2, 4, ZPRandomization.power(2.5f)))
            .commonGroup("blocks", 28, new ZPLootTable.RollRules(1f, 1, 3, ZPRandomization.power(2f)), (g) -> g
                    .addNonBreakable("minecraft:oak_log",             5, 1, 3)
                    .addNonBreakable("minecraft:oak_planks",          6, 1, 4)
                    .addNonBreakable("minecraft:oak_stairs",          4, 1, 3)
                    .addNonBreakable("minecraft:oak_slab",            4, 1, 3)
                    .addNonBreakable("minecraft:oak_fence",            4, 1, 3)
                    .addNonBreakable("minecraft:oak_fence_gate",      3, 1, 2)
                    .addNonBreakable("minecraft:oak_door",            3, 1)
                    .addNonBreakable("minecraft:oak_trapdoor",        3, 1, 2)
                    .addNonBreakable("minecraft:oak_pressure_plate",   3, 1, 2)
                    .addNonBreakable("minecraft:cobblestone",          5, 1, 4)
                    .addNonBreakable("minecraft:stone",                5, 1, 4)
                    .addNonBreakable("minecraft:stone_slab",           3, 1, 3)
                    .addNonBreakable("minecraft:stone_stairs",         3, 1, 3)
                    .addNonBreakable("minecraft:cobblestone_wall",     3, 1, 3)
                    .addNonBreakable("minecraft:glass",                4, 1, 4)
                    .addNonBreakable("minecraft:glass_pane",           4, 1, 6)
                    .addNonBreakable("minecraft:bricks",               3, 1, 3)
                    .addNonBreakable("minecraft:brick_slab",           2, 1, 3)
                    .addNonBreakable("minecraft:brick_stairs",         2, 1, 3)
                    .addNonBreakable("minecraft:brick_wall",           2, 1, 3))
            .commonGroup("melee", 35, (g) -> g
                    .addBreakable("zpm3:bat",                10, 0.141f, 0.467f)
                    .addBreakable("zpm3:broom",               8, 0.587f, 0.817f)
                    .addBreakable("zpm3:golf_club",           5, 0.191f, 0.507f)
                    .addBreakable("minecraft:shears",      5, 0.282f, 0.507f)
                    .addBreakable("minecraft:wooden_sword",   8, 0.364f, 0.867f)
                    .addBreakable("minecraft:wooden_axe",     8, 0.364f, 0.867f)
                    .addBreakable("minecraft:wooden_pickaxe", 8, 0.364f, 0.867f)
                    .addBreakable("minecraft:wooden_shovel",  8, 0.364f, 0.867f)
                    .addBreakable("minecraft:wooden_hoe",     8, 0.364f, 0.867f)
                    .addBreakable("minecraft:stone_sword",    5, 0.1f, 0.317f)
                    .addBreakable("minecraft:stone_axe",      5, 0.1f, 0.317f)
                    .addBreakable("minecraft:stone_pickaxe",  5, 0.1f, 0.317f)
                    .addBreakable("minecraft:stone_shovel",   5, 0.1f, 0.317f)
                    .addBreakable("minecraft:stone_hoe",      5, 0.1f, 0.317f))
            .commonGroup("ranged", 6, (g) -> g
                    .addBreakable("minecraft:bow", 1, 0.06f, 0.137f)
                    .addNonBreakable("minecraft:arrow", 4, 1, 4))
            .commonGroup("food", 24, (g) -> g
                    .addNonBreakable("zpm3:mysterious_can",  8, 1)
                    .addNonBreakable("zpm3:sprats",          6, 1)
                    .addNonBreakable("zpm3:chocolate",       6, 1)
                    .addNonBreakable("zpm3:rotten_apple",    3, 1)
                    .addNonBreakable("zpm3:jam",             4, 1)
                    .addNonBreakable("zpm3:soda",            5, 1)
                    .addNonBreakable("minecraft:sweet_berries", 6, 1, 2)
                    .addNonBreakable("minecraft:dried_kelp",    6, 1)
                    .addNonBreakable("minecraft:potato",        8, 1)
                    .addNonBreakable("minecraft:apple",         7, 1)
                    .addNonBreakable("minecraft:melon_slice",   7, 1)
                    .addNonBreakable("minecraft:glow_berries",  5, 1, 2)
                    .addNonBreakable("minecraft:suspicious_stew", 2, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 19);
                                        tag.putInt("EffectDuration", 100);
                                    })
                            )))
                    .addNonBreakable("minecraft:suspicious_stew", 1, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 17);
                                        tag.putInt("EffectDuration", 300);
                                    })
                            ))))
            .commonGroup("survival", 40, (g) -> g
                    .addNonBreakable("zpm3:plate",             6, 1, 3)
                    .addNonBreakable("zpm3:shelves_material", 5, 1)
                    .addNonBreakable("zpm3:chisel_material",  5, 1)
                    .addNonBreakable("minecraft:copper_ingot", 4, 1, 2)
                    .addNonBreakable("minecraft:iron_nugget",  5, 1, 3)
                    .addNonBreakable("minecraft:brick",        4, 1, 3)
                    .addNonBreakable("minecraft:leather",        4, 1, 3)
                    .addNonBreakable("minecraft:glass_bottle", 5, 1, 2))
            .commonGroup("medical", 9, (g) -> g
                    .addBreakable("zpm3:bandage", 8, 0.223f, 0.714f)
                    .addNonBreakable("zpm3:anti_headache_pill", 2, 1))
            .bonusGroup("city_bonus", 0.0093f, (g) -> g
                    .addNonBreakable("minecraft:iron_nugget",  6, 1, 4)
                    .addNonBreakable("minecraft:glass_bottle", 5, 1, 2)
                    .addNonBreakable("minecraft:paper",         5, 1, 3)
                    .addNonBreakable("minecraft:book",          3, 1)
                    .addNonBreakable("minecraft:gold_nugget",   2, 1, 2))
            .bonusGroup("city_bonus2", 0.00279f, (g) -> g
                    .addNonBreakable("minecraft:emerald",      10, 1)
                    .addNonBreakable("minecraft:iron_ingot",   5, 1)
                    .addNonBreakable("minecraft:coal",         23, 1, 3))
            .bonusGroup("city_bonus_blocks", new ZPLootTable.RollRules(0.093f, 1, 4, ZPRandomization.power(3.0f)), (g) -> g
                    .addNonBreakable("minecraft:moss_block",             3, 1, 2)
                    .addNonBreakable("minecraft:mossy_cobblestone",     3, 1, 3)
                    .addNonBreakable("minecraft:azalea",                 2, 1)
                    .addNonBreakable("minecraft:spore_blossom",                 2, 1)
                    .addNonBreakable("minecraft:flowering_azalea",      2, 1)
                    .addNonBreakable("minecraft:fern",                   4, 1, 2)
                    .addNonBreakable("minecraft:large_fern",             3, 1)
                    .addNonBreakable("minecraft:grass",                  4, 1, 2)
                    .addNonBreakable("minecraft:grass",             5, 1, 3)
                    .addNonBreakable("minecraft:dandelion",              4, 1, 2)
                    .addNonBreakable("minecraft:poppy",                  4, 1, 2)
                    .addNonBreakable("minecraft:blue_orchid",             3, 1, 2)
                    .addNonBreakable("minecraft:allium",                  3, 1, 2)
                    .addNonBreakable("minecraft:azure_bluet",             3, 1, 2)
                    .addNonBreakable("minecraft:red_tulip",               3, 1, 2)
                    .addNonBreakable("minecraft:orange_tulip",             3, 1, 2)
                    .addNonBreakable("minecraft:white_tulip",              3, 1, 2)
                    .addNonBreakable("minecraft:pink_tulip",               3, 1, 2)
                    .addNonBreakable("minecraft:oxeye_daisy",              3, 1, 2)
                    .addNonBreakable("minecraft:cornflower",               3, 1, 2)
                    .addNonBreakable("minecraft:lily_of_the_valley",      2, 1)
                    .addNonBreakable("minecraft:flower_pot",               3, 1)
                    .addNonBreakable("minecraft:hanging_roots",             2, 1, 2)
                    .addNonBreakable("minecraft:vine",                    3, 1, 3))
            .bonusGroup("souvenir_city_tier1", 0.009f, (g) -> g
                    .addNonBreakable("minecraft:flower_pot", 3, 1)
                    .addNonBreakable("minecraft:item_frame", 2, 1)
            )
            .build(new ZPLootTable.RollRules(0.56f, 1, 1, ZPRandomization.uniform()));

    // ===========================================================

    public static final ZPLootTable loot_village_tier3 = ZPLootTable.builder("loot_village_tier3")
            .extendBy(
                    new ZPLootTable.TableExtension("zpm3:loot_village_tier1",
                            new ZPLootTable.RollRules(0.14f, 1, 1, ZPRandomization.uniform())),
                    new ZPLootTable.TableExtension("zpm3:loot_village_tier2",
                            new ZPLootTable.RollRules(0.36f, 1, 1, ZPRandomization.uniform())),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("iron_tools", 24, (g) -> g
                    .addBreakable("minecraft:iron_axe",        10, 0.265f, 0.647f)
                    .addBreakable("minecraft:iron_shovel",     10, 0.265f, 0.647f)
                    .addBreakable("minecraft:iron_pickaxe",    10, 0.265f, 0.647f)
                    .addBreakable("minecraft:iron_hoe",        10, 0.265f, 0.647f))
            .commonGroup("firearms_m1911", 2, (g) -> g
                    .addBreakable("zpm3:m1911", 1, 0.223f, 0.552f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 2, ZPRandomization.power(1.5f))))
            .commonGroup("firearms_makarov", 2, (g) -> g
                    .addBreakable("zpm3:makarov", 1, 0.223f, 0.681f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 2, ZPRandomization.power(1.5f))))
            .commonGroup("firearms_colt", 1, (g) -> g
                    .addBreakable("zpm3:colt", 1, 0.07f, 0.13f,
                            nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 1, ZPRandomization.power(1.5f))))
            .commonGroup("firearms_ammo", 11, new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(2f)), (g) -> g
                    .addNonBreakable("zpm3:_m1911",      4, 1, 9, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_makarov",    6, 1, 9, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_colt",       2, 1, 4, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_handmade_pistol", 2, 1, 4, ZPRandomization.power(1.2f)))
            .commonGroup("food", 40, (g) -> g
                    .addNonBreakable("minecraft:beetroot",          10, 1)
                    .addNonBreakable("minecraft:carrot",            10, 1)
                    .addNonBreakable("minecraft:apple",             10, 1)
                    .addNonBreakable("zpm3:rotten_apple",            3, 1)
                    .addNonBreakable("minecraft:beetroot_soup",      4, 1)
                    .addNonBreakable("minecraft:rabbit_stew",        3, 1)
                    .addNonBreakable("minecraft:glow_berries",      6, 1, 2)
                    .addNonBreakable("minecraft:sweet_berries",     6, 1, 2)
                    .addNonBreakable("minecraft:dried_kelp",         6, 1)
                    .addNonBreakable("zpm3:soda",                    5, 1)
                    .addNonBreakable("zpm3:chocolate",               5, 1)
                    .addNonBreakable("zpm3:minecake",                2, 1)
                    .addNonBreakable("zpm3:jam",                     4, 1)
                    .addNonBreakable("zpm3:water",                   8, 1)
                    .addNonBreakable("minecraft:milk_bucket",        3, 1))
            .commonGroup("melee", 25, (g) -> g
                    .addBreakable("zpm3:bat",             10, 0.264f, 0.664f)
                    .addBreakable("zpm3:broom",            8, 0.674f, 0.846f)
                    .addBreakable("zpm3:pipe",             10, 0.346f, 0.755f)
                    .addBreakable("zpm3:golf_club",         6, 0.264f, 0.664f))
            .commonGroup("medical", 8, (g) -> g
                    .addBreakable("zpm3:bandage", 8, 0.02f, 0.705f))
            .commonGroup("tools", 18, (g) -> g
                    .addBreakable("zpm3:wrench",           6, 0.082f, 0.255f)
                    .addNonBreakable("zpm3:chisel_material", 4, 1)
                    .addNonBreakable("zpm3:shelves_material", 4, 1))
            .commonGroup("materials", 15, (g) -> g
                    .addNonBreakable("zpm3:scrap_material", 5, 1, 3, ZPRandomization.power(2.0f))
                    .addNonBreakable("minecraft:iron_nugget", 5, 1, 3, ZPRandomization.power(1.5f))
                    .addNonBreakable("minecraft:oak_button", 4, 1, 3))
            .commonGroup("fishing", 8, (g) -> g
                    .addBreakable("minecraft:fishing_rod", 5, 0.182f, 0.482f))
            .bonusGroup("village_bonus", 0.00696f, (g) -> g
                    .addNonBreakable("minecraft:leather",        4, 1, 2)
                    .addNonBreakable("minecraft:emerald",             3, 1)
                    .addNonBreakable("minecraft:iron_ingot",           1, 1)
                    .addNonBreakable("minecraft:angler_pottery_sherd", 3, 1)
                    .addNonBreakable("minecraft:archer_pottery_sherd", 3, 1)
                    .addNonBreakable("minecraft:prize_pottery_sherd",  2, 1)
                    .addNonBreakable("minecraft:heart_pottery_sherd",  2, 1)
                    .addNonBreakable("minecraft:blade_pottery_sherd",  2, 1))
            .bonusGroup("village_bonus2", 0.00261f, (g) -> g
                    .addNonBreakable("minecraft:map",             3, 1)
                    .addNonBreakable("minecraft:compass",         2, 1)
                    .addNonBreakable("minecraft:clock",           1, 1)
                    .addNonBreakable("minecraft:gold_nugget", 3, 1, 3)
                    .addNonBreakable("minecraft:emerald",     2, 1)
                    .addNonBreakable("minecraft:iron_ingot",  1, 1, 1))
            .bonusGroup("souvenir_village_tier3", 0.019f, (g) -> g
                    .addNonBreakable("minecraft:saddle", 1, 1)
                    .addNonBreakable("minecraft:rabbit_foot", 2, 1)
                    .addNonBreakable("minecraft:lead", 4, 1)
            )
            .build(new ZPLootTable.RollRules(0.68f, 1, 2, ZPRandomization.power(3.35f)));

    // =============================================================

    public static final ZPLootTable loot_village_tier2 = ZPLootTable.builder("loot_village_tier2")
            .extendBy(
                    new ZPLootTable.TableExtension("zpm3:loot_village_tier1", new ZPLootTable.RollRules(0.3712f, 1, 1, ZPRandomization.uniform())),
                    ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk")
            )
            .commonGroup("armor_leather", 50, (g) -> g
                    .addBreakable("minecraft:leather_helmet",        1, 0.264f, 0.655f)
                    .addBreakable("minecraft:leather_chestplate",    1, 0.264f, 0.655f)
                    .addBreakable("minecraft:leather_leggings",      1, 0.264f, 0.655f)
                    .addBreakable("minecraft:leather_boots",         1, 0.264f, 0.655f))
            .commonGroup("armor_chainmail", 12, (g) -> g
                    .addBreakable("minecraft:chainmail_helmet",     1, 0.064f, 0.319f)
                    .addBreakable("minecraft:chainmail_chestplate", 1, 0.064f, 0.319f)
                    .addBreakable("minecraft:chainmail_leggings",   1, 0.064f, 0.319f)
                    .addBreakable("minecraft:chainmail_boots",      1, 0.064f, 0.319f))
            .commonGroup("armor_golden", 8, (g) -> g
                    .addBreakable("minecraft:golden_helmet",        1, 0.064f, 0.319f)
                    .addBreakable("minecraft:golden_chestplate",    1, 0.064f, 0.319f)
                    .addBreakable("minecraft:golden_leggings",      1, 0.064f, 0.319f)
                    .addBreakable("minecraft:golden_boots",         1, 0.064f, 0.319f))
            .commonGroup("stone_tools", 70, (g) -> g
                    .addBreakable("minecraft:fishing_rod",      5, 0.264f, 0.464f)
                    .addBreakable("minecraft:shears",      5, 0.091f, 0.282f)
                    .addBreakable("minecraft:stone_sword",              10, 0.355f, 0.655f)
                    .addBreakable("minecraft:stone_axe",                10, 0.355f, 0.655f)
                    .addBreakable("minecraft:stone_pickaxe",            10, 0.355f, 0.655f)
                    .addBreakable("minecraft:stone_shovel",             10, 0.355f, 0.655f)
                    .addBreakable("zpm3:matches",                       4, 0.05f, 0.25f))
            .commonGroup("golden_tools", 20, (g) -> g
                    .addBreakable("minecraft:golden_sword",             10, 0.192f, 0.793f)
                    .addBreakable("minecraft:golden_hoe",               10, 0.192f, 0.793f)
                    .addBreakable("minecraft:golden_axe",               10, 0.192f, 0.793f)
                    .addBreakable("minecraft:golden_pickaxe",           10, 0.192f, 0.793f)
                    .addBreakable("minecraft:golden_shovel",            10, 0.192f, 0.793f))
            .commonGroup("firearms_makarov", 2, (g) -> g
                    .addBreakable("zpm3:makarov",                     1, 0.167f, 0.47f,nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 2, ZPRandomization.power(1.5f))))
            .commonGroup("firearms_colt", 1, (g) -> g
                    .addBreakable("zpm3:colt",                        1, 0.0f, 0.02f,nbt -> nbt.addRandom("zpgun_s:" + ZPTagID.GUN_AMMO_INSIDE_TAG.id(), 0, 1, ZPRandomization.power(1.5f))))
            .commonGroup("firearms_ammo", 6, new ZPLootTable.RollRules(1f, 1, 2, ZPRandomization.power(2f)), (g) -> g
                    .addNonBreakable("zpm3:_m1911",      4, 1, 7, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_makarov",    6, 1, 7, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_colt",       2, 1, 3, ZPRandomization.power(1.5f))
                    .addNonBreakable("zpm3:_handmade_pistol", 2, 1, 3, ZPRandomization.power(1.2f)))
            .commonGroup("food", 24, (g) -> g
                    .addNonBreakable("minecraft:carrot",               10, 1)
                    .addNonBreakable("minecraft:potato",               10, 1)
                    .addNonBreakable("minecraft:sweet_berries",        10, 1, 2)
                    .addNonBreakable("minecraft:beef",                 10, 1)
                    .addNonBreakable("minecraft:rabbit",               10, 1)
                    .addNonBreakable("minecraft:chicken",              10, 1)
                    .addNonBreakable("minecraft:bread",                10, 1)
                    .addNonBreakable("minecraft:egg",                  6, 1)
                    .addNonBreakable("minecraft:wheat",                10, 1)
                    .addNonBreakable("minecraft:suspicious_stew", 3, 1, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 19);
                                        tag.putInt("EffectDuration", 100);
                                    })
                            ))
                    )
                    .addNonBreakable("minecraft:suspicious_stew", 2, 1, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 17);
                                        tag.putInt("EffectDuration", 300);
                                    })
                            ))
                    )
                    .addNonBreakable("minecraft:suspicious_stew", 2, 1, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 18);
                                        tag.putInt("EffectDuration", 600);
                                    })
                            ))
                    )
                    .addNonBreakable("minecraft:suspicious_stew", 1, 1, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 8);
                                        tag.putInt("EffectDuration", 100);
                                    })
                            ))
                    )
                    .addNonBreakable("minecraft:suspicious_stew", 1, 1, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 9);
                                        tag.putInt("EffectDuration", 100);
                                    })
                            ))
                    ))
            .commonGroup("survival", 36, (g) -> g
                    .addNonBreakable("zpm3:campfire2",                      103, 1)
                    .addNonBreakable("zpm3:water",                      150, 1)
                    .addNonBreakable("zpm3:chocolate",                  120, 1)
                    .addNonBreakable("zpm3:mysterious_can",             75, 1)
                    .addNonBreakable("zpm3:plate",                      75, 1, 2)
                    .addNonBreakable("minecraft:arrow",                 120, 1, 3)
                    .addNonBreakable("minecraft:bone",                  69, 1, 2)
                    .addNonBreakable("minecraft:bone_meal",             75, 1, 2)
                    .addNonBreakable("minecraft:torch", 132, 3)
                    .addNonBreakable("zpm3:lantern3", 120, 1)
                    .addNonBreakable("zpm3:lantern4", 90, 1)
                    .addNonBreakable("zpm3:torch2", 132, 1, 4)
                    .addNonBreakable("zpm3:torch3", 99, 1, 4)
                    .addNonBreakable("zpm3:torch4", 66, 1, 4))
            .commonGroup("melee", 25, (g) -> g
                    .addBreakable("zpm3:bat",                            10, 0.173f, 0.564f)
                    .addBreakable("zpm3:broom",                         10, 0.173f, 0.746f)
                    .addBreakable("zpm3:pipe",                          10, 0.264f, 0.655f))
            .commonGroup("materials", 11, (g) -> g
                    .addNonBreakable("zpm3:scrap_material",              3, 1, 2, ZPRandomization.power(2.0f))
                    .addNonBreakable("minecraft:leather",        3, 1))
            .bonusGroup("village_bonus", 0.0091f, (g) -> g
                    .addNonBreakable("minecraft:angler_pottery_sherd",   4, 1)
                    .addNonBreakable("minecraft:archer_pottery_sherd",   4, 1)
                    .addNonBreakable("minecraft:arms_up_pottery_sherd",  4, 1)
                    .addNonBreakable("minecraft:blade_pottery_sherd",    4, 1)
                    .addNonBreakable("minecraft:brewer_pottery_sherd",   4, 1)
                    .addNonBreakable("minecraft:burn_pottery_sherd",     4, 1)
                    .addNonBreakable("minecraft:danger_pottery_sherd",   4, 1)
                    .addNonBreakable("minecraft:explorer_pottery_sherd", 4, 1)
                    .addNonBreakable("minecraft:friend_pottery_sherd",   4, 1)
                    .addNonBreakable("minecraft:heart_pottery_sherd",    4, 1)
                    .addNonBreakable("minecraft:heartbreak_pottery_sherd", 3, 1)
                    .addNonBreakable("minecraft:howl_pottery_sherd",     4, 1)
                    .addNonBreakable("minecraft:miner_pottery_sherd",    4, 1)
                    .addNonBreakable("minecraft:mourner_pottery_sherd",  3, 1)
                    .addNonBreakable("minecraft:plenty_pottery_sherd",   4, 1)
                    .addNonBreakable("minecraft:prize_pottery_sherd",    3, 1)
                    .addNonBreakable("minecraft:sheaf_pottery_sherd",    4, 1)
                    .addNonBreakable("minecraft:shelter_pottery_sherd",  4, 1)
                    .addNonBreakable("minecraft:skull_pottery_sherd",    3, 1)
                    .addNonBreakable("minecraft:snort_pottery_sherd",    3, 1))
            .bonusGroup("village_bonus2", 0.0091f, (g) -> g
                    .addNonBreakable("minecraft:explorer_pottery_sherd", 16, 1)
                    .addNonBreakable("minecraft:brick",               12, 1, 3)
                    .addNonBreakable("minecraft:bone",                9, 1, 3)
                    .addNonBreakable("minecraft:emerald",             4, 1)
                    .addNonBreakable("minecraft:iron_nugget",         8, 1, 4))
            .bonusGroup("souvenir_village_tier2", 0.012f, (g) -> g
                    .addNonBreakable("minecraft:flower_pot", 4, 1)
                    .addNonBreakable("minecraft:lead", 2, 1)
            )
            .build(new ZPLootTable.RollRules(0.79f, 1, 2, ZPRandomization.power(4.35f)));

    // ==================================================

    public static final ZPLootTable loot_village_tier1 = ZPLootTable.builder("loot_village_tier1")
            .extendBy(ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"))
            .commonGroup("building", 16, (g) -> g
                    .addNonBreakable("minecraft:oak_log",              15, 1)
                    .addNonBreakable("minecraft:oak_planks",           25, 1, 4)
                    .addNonBreakable("minecraft:oak_stairs",           15, 1, 2)
                    .addNonBreakable("minecraft:oak_slab",             20, 1, 3)
                    .addNonBreakable("minecraft:oak_fence",            15, 1, 2)
                    .addNonBreakable("minecraft:oak_fence_gate",       10, 1)
                    .addNonBreakable("minecraft:oak_door",             10, 1)
                    .addNonBreakable("minecraft:oak_trapdoor",         10, 1)
                    .addNonBreakable("minecraft:oak_pressure_plate",   10, 1, 2)
                    .addNonBreakable("minecraft:coarse_dirt",           15, 1, 2)
                    .addNonBreakable("minecraft:moss_block",            10, 1, 2)
                    .addNonBreakable("minecraft:cobblestone",           20, 1, 3)
                    .addNonBreakable("minecraft:stone",                 15, 1, 3)
                    .addNonBreakable("minecraft:oak_sapling",           10, 1)
                    .addNonBreakable("zpm3:torch3",                     16, 1, 3)
                    .addNonBreakable("minecraft:flower_pot",             5, 1)
                    .addNonBreakable("minecraft:hay_block",              5, 1)
            )
            .commonGroup("food", 5, (g) -> g
                    .addNonBreakable("minecraft:bread",          8, 1)
                    .addNonBreakable("minecraft:cookie",         16, 1, 2)
                    .addNonBreakable("minecraft:beetroot",       10, 1)
                    .addNonBreakable("minecraft:egg",             6, 1)
                    .addNonBreakable("minecraft:sweet_berries",  10, 1)
                    .addNonBreakable("minecraft:glow_berries",   8, 1)
                    .addNonBreakable("minecraft:dried_kelp",     8, 1)
                    .addNonBreakable("minecraft:chicken",        6, 1)
                    .addNonBreakable("minecraft:rabbit",         4, 1)
                    .addNonBreakable("minecraft:honeycomb",      4, 1)
                    .addNonBreakable("zpm3:rotten_apple",         6, 1)
                    .addNonBreakable("minecraft:suspicious_stew", 2, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId", (byte) 19);
                                        tag.putInt("EffectDuration", 100);
                                    })
                            ))
                    )
                    .addNonBreakable("minecraft:suspicious_stew", 2, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId",  (byte) 17);
                                        tag.putInt("EffectDuration", 300);
                                    })
                            ))
                    )
                    .addNonBreakable("minecraft:suspicious_stew", 2, 1,
                            nbt -> nbt.add("Effects", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putByte("EffectId",  (byte) 18);
                                        tag.putInt("EffectDuration", 600);
                                    })
                            ))
                    )
            )
            .commonGroup("household", 6, (g) -> g
                    .addNonBreakable("minecraft:bone",         8, 1)
                    .addNonBreakable("minecraft:rabbit_hide",  6, 1)
                    .addNonBreakable("minecraft:leather",      6, 1)
            )
            .commonGroup("materials", 4, (g) -> g
                    .addNonBreakable("zpm3:plate",             5, 1, 2)
                    .addNonBreakable("zpm3:scrap_material",    3, 1)
                    .addNonBreakable("zpm3:shelves_material",  1, 1)
                    .addNonBreakable("zpm3:chisel_material",   1, 1)
            )
            .commonGroup("tools_armor", 5, (g) -> g
                    .addBreakable("minecraft:stone_shovel",    4, 0f, 0.303f)
                    .addBreakable("minecraft:stone_pickaxe",   4, 0f, 0.303f)
                    .addBreakable("minecraft:stone_axe",       4, 0f, 0.303f)
                    .addBreakable("minecraft:stone_hoe",       3, 0f, 0.303f)
                    .addBreakable("minecraft:leather_helmet",       2, 0f, 0.303f)
                    .addBreakable("minecraft:leather_chestplate",   2, 0f, 0.303f)
                    .addBreakable("minecraft:leather_leggings",     2, 0f, 0.303f)
                    .addBreakable("minecraft:leather_boots",        2, 0f, 0.303f)
            )
            .commonGroup("weapons", 3, (g) -> g
                    .addBreakable("minecraft:bow", 8, 0.0f, 0.212f)
                    .addNonBreakable("minecraft:arrow", 10, 1, 3)
                    .addBreakable("zpm3:makarov", 1, 0.0f, 0.08f)
                    .addNonBreakable("zpm3:_makarov", 2, 1, 2)
                    .addNonBreakable("zpm3:_handmade_pistol", 2, 1, 2)
            )
            .commonGroup("survival", 20, (g) -> g
                    .addNonBreakable("minecraft:campfire",                      95, 1)
                    .addNonBreakable("zpm3:lantern3", 184, 1)
                    .addNonBreakable("zpm3:lantern4", 138, 1)
                    .addNonBreakable("minecraft:torch", 192, 1, 4)
                    .addNonBreakable("zpm3:torch2", 192, 1, 4)
                    .addNonBreakable("zpm3:torch3", 144, 1, 4)
                    .addNonBreakable("zpm3:torch4", 96, 1, 4))
            .bonusGroup("useful_scrap", 0.01425f, (g) -> g
                    .addNonBreakable("minecraft:coal",          13, 1, 2)
                    .addNonBreakable("minecraft:iron_nugget",   9, 1, 2)
                    .addNonBreakable("minecraft:flint",         9, 1, 2)
                    .addNonBreakable("minecraft:lead",          6, 1)
                    .addNonBreakable("minecraft:gold_nugget",   3, 1)
                    .addNonBreakable("minecraft:compass",       3, 1)
                    .addNonBreakable("minecraft:clock",         3, 1)
                    .addNonBreakable("minecraft:name_tag",      3, 1)
            )

            .bonusGroup("souvenir_village_tier1", 0.006f, (g) -> g
                    .addNonBreakable("minecraft:wheat_seeds", 3, 1)
                    .addNonBreakable("minecraft:feather", 2, 1)
            )
            .build(new ZPLootTable.RollRules(0.51f, 1, 1, ZPRandomization.power(3f)));

    // ================================================================

    public static final ZPLootTable loot_junk = ZPLootTable.builder("loot_junk")
            .commonGroup("garbage", 100, (g) -> g
                    .addNonBreakable("minecraft:rotten_flesh", 120, 1)
                    .addNonBreakable("minecraft:dead_bush", 270, 1)
                    .addNonBreakable("minecraft:stick", 90, 1)
                    .addNonBreakable("zpm3:torch4", 131, 1)
                    .addNonBreakable("zpm3:torch5", 164, 1)
                    .addNonBreakable("minecraft:clay_ball", 12, 1)
                    .addNonBreakable("minecraft:glass_bottle", 48, 1)
                    .addNonBreakable("minecraft:wheat_seeds", 12, 1)
            )
            .commonGroup("small_trash", 15, (g) -> g
                    .addNonBreakable("minecraft:feather", 20, 1)
                    .addNonBreakable("minecraft:bone", 18, 1)
                    .addNonBreakable("minecraft:string", 20, 1)
                    .addNonBreakable("minecraft:leather", 12, 1)
                    .addNonBreakable("minecraft:rabbit_hide", 12, 1)
                    .addNonBreakable("minecraft:paper", 16, 1)
                    .addNonBreakable("minecraft:book", 10, 1)
                    .addNonBreakable("minecraft:egg", 6, 1)
                    .addNonBreakable("minecraft:flint", 8, 1)
                    .addNonBreakable("minecraft:ink_sac", 6, 1)
                    .addNonBreakable("minecraft:brick", 4, 1)
                    .addNonBreakable("minecraft:nether_brick", 4, 1)
                    .addNonBreakable("minecraft:clay_ball", 8, 1, 2)
                    .addNonBreakable("minecraft:feather", 6, 1)
                    .addNonBreakable("zpm3:plate", 4, 1, 2)
            )
            .commonGroup("tools_armor", 5, (g) -> g
                    .addBreakable("minecraft:wooden_sword", 5, 0.0f, 0.31f)
                    .addBreakable("minecraft:wooden_pickaxe", 5, 0.0f, 0.31f)
                    .addBreakable("minecraft:wooden_axe", 5, 0.0f, 0.31f)
                    .addBreakable("minecraft:wooden_shovel", 5, 0.0f, 0.31f)
                    .addBreakable("minecraft:wooden_hoe", 5, 0.0f, 0.31f)
                    .addBreakable("minecraft:stone_sword", 3, 0.0f, 0.04f)
                    .addBreakable("minecraft:stone_pickaxe", 3, 0.0f, 0.04f)
                    .addBreakable("minecraft:stone_axe", 3, 0.0f, 0.04f)
                    .addBreakable("minecraft:stone_shovel", 3, 0.0f, 0.04f)
                    .addBreakable("minecraft:stone_hoe", 3, 0.0f, 0.04f)
                    .addBreakable("minecraft:bow", 2, 0.0f, 0.04f)
                    .addBreakable("minecraft:fishing_rod", 2, 0.0f, 0.04f)
                    .addBreakable("minecraft:leather_helmet",      1, 0.0f, 0.02f)
                    .addBreakable("minecraft:leather_chestplate",   1, 0.0f, 0.02f)
                    .addBreakable("minecraft:leather_leggings",     1, 0.0f, 0.02f)
                    .addBreakable("minecraft:leather_boots",        1, 0.0f, 0.02f)
                    .addBreakable("zpm3:broom", 2, 0.0f, 0.11f)
            )
            .bonusGroup("dyes", 0.015f, (g) -> g
                    .addNonBreakable("minecraft:white_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:orange_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:magenta_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:light_blue_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:yellow_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:lime_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:pink_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:gray_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:light_gray_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:cyan_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:purple_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:blue_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:brown_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:green_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:red_dye", 1, 1, 2)
                    .addNonBreakable("minecraft:black_dye", 1, 1, 2)
            )
            .bonusGroup("rare_scrap", 0.0075f, (g) -> g
                    .addNonBreakable("minecraft:iron_nugget",            1, 1)
                    .addNonBreakable("minecraft:gold_nugget",             1, 1)
                    .addNonBreakable("minecraft:slime_ball",              1, 1)
                    .addNonBreakable("minecraft:glow_ink_sac",            2, 1)
                    .addNonBreakable("minecraft:spider_eye",              2, 1)
                    .addNonBreakable("minecraft:fermented_spider_eye",    2, 1)
                    .addNonBreakable("minecraft:kelp",                    2, 1)
                    .addNonBreakable("minecraft:honeycomb",               2, 1)
                    .addNonBreakable("minecraft:nautilus_shell",          1, 1)
                    .addNonBreakable("minecraft:scute",                   1, 1)
                    .addNonBreakable("minecraft:prismarine_shard",        1, 1)
                    .addNonBreakable("minecraft:phantom_membrane",        1, 1)
                    .addNonBreakable("minecraft:goat_horn",               1, 1)
                    .addNonBreakable("minecraft:glow_berries",             2, 1)
                    .addNonBreakable("minecraft:sea_pickle",               2, 1)
                    .addNonBreakable("minecraft:amethyst_shard",           1, 1)
                    .addNonBreakable("minecraft:prismarine_crystals", 1, 1)
                    .addNonBreakable("minecraft:prismarine_crystals", 1, 1)
                    .addNonBreakable("minecraft:quartz", 2, 1)
            )
            .bonusGroup("rare_scrap2", 0.005f, (g) -> g
                    .addNonBreakable("zpm3:cracked_crafting_table", 1, 1)
                    .addNonBreakable("zpm3:empty_bookshelf1", 2, 1)
                    .addNonBreakable("zpm3:empty_bookshelf2", 2, 1)
                    .addNonBreakable("zpm3:empty_bookshelf3", 2, 1)
                    .addNonBreakable("zpm3:wall_lamp_off", 2, 1)
                    .addNonBreakable("zpm3:block_lamp_off", 2, 1)
            )
            .bonusGroup("rare_scrap3", new ZPLootTable.RollRules(0.0025f, 1, 3, ZPRandomization.power(3.0f)), (g) -> g
                    .addNonBreakable("minecraft:moss_block",             3, 1, 2)
                    .addNonBreakable("minecraft:mossy_cobblestone",     3, 1, 3)
                    .addNonBreakable("minecraft:azalea",                 2, 1)
                    .addNonBreakable("minecraft:spore_blossom",                 2, 1)
                    .addNonBreakable("minecraft:flowering_azalea",      2, 1)
                    .addNonBreakable("minecraft:fern",                   4, 1, 2)
                    .addNonBreakable("minecraft:large_fern",             3, 1)
                    .addNonBreakable("minecraft:grass",                  4, 1, 2)
                    .addNonBreakable("minecraft:grass",             5, 1, 3)
                    .addNonBreakable("minecraft:dandelion",              4, 1, 2)
                    .addNonBreakable("minecraft:poppy",                  4, 1, 2)
                    .addNonBreakable("minecraft:blue_orchid",             3, 1, 2)
                    .addNonBreakable("minecraft:allium",                  3, 1, 2)
                    .addNonBreakable("minecraft:azure_bluet",             3, 1, 2)
                    .addNonBreakable("minecraft:red_tulip",               3, 1, 2)
                    .addNonBreakable("minecraft:orange_tulip",             3, 1, 2)
                    .addNonBreakable("minecraft:white_tulip",              3, 1, 2)
                    .addNonBreakable("minecraft:pink_tulip",               3, 1, 2)
                    .addNonBreakable("minecraft:oxeye_daisy",              3, 1, 2)
                    .addNonBreakable("minecraft:cornflower",               3, 1, 2)
                    .addNonBreakable("minecraft:lily_of_the_valley",      2, 1)
                    .addNonBreakable("minecraft:flower_pot",               3, 1)
                    .addNonBreakable("minecraft:hanging_roots",             2, 1, 2)
                    .addNonBreakable("minecraft:vine",                    3, 1, 3))
            .build(new ZPLootTable.RollRules(1f, 4, 10, ZPRandomization.power(0.75f)));







    public static final ZPSyntheticLootCaseDescription Case__sample = new ZPSyntheticLootCaseDescription(
            ("zpm3:sample"),
            "sample",
            "tier",
            -1.0f,
            1200
    );
    public static final ZPLootTable sample = ZPLootTable.builder("sample")
            .extendBy(ZPLootTable.TableExtension.defaultInst("zpm3:loot_junk"))
            .commonGroup("sample1", 20, (g) -> g
                    .addNonBreakable("minecraft:dead_bush",           1,  1, 32)
                    .addBreakable("minecraft:wooden_sword",           1, 0.0f, 1.0f)
            )
            .commonGroup("sample2", 4, new ZPLootTable.RollRules(0.5f, 2, 4, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:diamond",           1,  1, 32)
                    .addBreakable("minecraft:diamond_sword",           1, 0.0f, 1.0f, nbt -> nbt
                            .add("foo", 10)
                            .add("bar", true)
                            .add("longValue", 100L)
                            .add("floatValue", 0.5f)
                            .add("doubleValue", 0.75d)
                            .add("stringValue", "text")
                            .addRandom("randomInt", 10, 100, new ZPRandomization(ZPRandomization.Type.UNIFORM, 1.0f))
                            .addRandom("randBool", 0.5f)
                            .addRandom("randFloat", 10.0f, 100.0f, new ZPRandomization(ZPRandomization.Type.EXPONENTIAL, 1.4f))
                            .addRandom("randDouble", 10.0f, 100.0f, new ZPRandomization(ZPRandomization.Type.POWER, 0.4f))
                            .addRandom("randLong", 10, 100, new ZPRandomization(ZPRandomization.Type.POWER, 0.5f))
                            .add("TagList", List.of(
                                    IZPLootNbtContainer.compound(tag -> {
                                        tag.putString("EffectId", "minecraft:poison");
                                        tag.putInt("EffectDuration", 100);
                                    })
                            ))
                            .add("CompoundTag", IZPLootNbtContainer.compound(tag -> {
                                tag.putString("test", "test_str");
                            })))
            )
            .bonusGroup("bonus", new ZPLootTable.RollRules(1.0f, 2, 4, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:bone",                    1, 1, 12, nbt -> nbt.add("TestFloat", 0.1f))
            )
            .build(new ZPLootTable.RollRules(0.9f, 1, 12, ZPRandomization.power(2.0f)));

    public static final ZPLootTable sampleExtension = ZPLootTable.builder("sampleExtension")
            .bonusGroup("bonus", new ZPLootTable.RollRules(1.0f, 2, 4, ZPRandomization.uniform()), (g) -> g
                    .addNonBreakable("minecraft:emerald", 1, 1, 64, nbt -> nbt.add("TestFloat", 0.1f))
            )
            .build(new ZPLootTable.RollRules(1.0f, 1, 4, ZPRandomization.power(2.0f)));
}
