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

package ru.gltexture.zpm3.modules.armor.init.helper;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import ru.gltexture.zpm3.engine.helpers.gen.ZPDataGenHelper;
import ru.gltexture.zpm3.engine.helpers.gen.data.ZPGenTextureData;
import ru.gltexture.zpm3.engine.instances.armor.ZPArmorItem;
import ru.gltexture.zpm3.engine.registry.ZPCommonRegistry;
import ru.gltexture.zpm3.engine.service.ZPUtility;
import ru.gltexture.zpm3.modules.armor.init.ZPArmorItems;
import ru.gltexture.zpm3.modules.armor.instances.armor.ZPArmorMaterialsList;
import ru.gltexture.zpm3.modules.common.init.ZPTabs;
import ru.gltexture.zpm3.modules.common.init.ZPTags;

public abstract class ZPRegArmorItemsHelper {
    public static void init(@NotNull ZPCommonRegistry.ZPRegSupplier<Item> regSupplier) {
        //ZPMiscItems.wrench = regSupplier.register("wrench",
        //        () -> new ZPWrenchTool(ZPCommonToolMeleeTiers.ZP_WRENCH, 1, 0.0f, new Item.Properties())
        //).afterCreated((e, utils) -> {
        //    ZPUtility.sides().onlyClient(() -> {
        //        utils.items().addTagToItem(e, ZPTags.I_MINEABLE_WITH_WRENCH);
        //        utils.items().addItemInTab(e, ZPTabs.zp_items_tab);
        //        utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.TOOLS_ITEMS_DIRECTORY);
        //    });
        //}).end();

        ZPArmorItems.night_vision_goggles = regSupplier.register("night_vision_goggles",
                () -> new ZPArmorItem(ZPArmorMaterialsList.NIGHT_VIS, ArmorItem.Type.HELMET, new Item.Properties())
        ).afterCreated((e, utils) -> {
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.forest_helmet = regSupplier.register("forest_helmet",
                () -> new ZPArmorItem(ZPArmorMaterialsList.FOREST_CAM, ArmorItem.Type.HELMET, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_FOREST);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.forest_chestplate = regSupplier.register("forest_chestplate",
                () -> new ZPArmorItem(ZPArmorMaterialsList.FOREST_CAM, ArmorItem.Type.CHESTPLATE, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_FOREST);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.forest_leggings = regSupplier.register("forest_leggings",
                () -> new ZPArmorItem(ZPArmorMaterialsList.FOREST_CAM, ArmorItem.Type.LEGGINGS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_FOREST);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.forest_boots = regSupplier.register("forest_boots",
                () -> new ZPArmorItem(ZPArmorMaterialsList.FOREST_CAM, ArmorItem.Type.BOOTS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_FOREST);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.sand_helmet = regSupplier.register("sand_helmet",
                () -> new ZPArmorItem(ZPArmorMaterialsList.SAND_CAM, ArmorItem.Type.HELMET, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_SAND);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.sand_chestplate = regSupplier.register("sand_chestplate",
                () -> new ZPArmorItem(ZPArmorMaterialsList.SAND_CAM, ArmorItem.Type.CHESTPLATE, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_SAND);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.sand_leggings = regSupplier.register("sand_leggings",
                () -> new ZPArmorItem(ZPArmorMaterialsList.SAND_CAM, ArmorItem.Type.LEGGINGS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_SAND);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.sand_boots = regSupplier.register("sand_boots",
                () -> new ZPArmorItem(ZPArmorMaterialsList.SAND_CAM, ArmorItem.Type.BOOTS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_SAND);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.winter_helmet = regSupplier.register("winter_helmet",
                () -> new ZPArmorItem(ZPArmorMaterialsList.WINTER_CAM, ArmorItem.Type.HELMET, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_WINTER);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.winter_chestplate = regSupplier.register("winter_chestplate",
                () -> new ZPArmorItem(ZPArmorMaterialsList.WINTER_CAM, ArmorItem.Type.CHESTPLATE, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_WINTER);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.winter_leggings = regSupplier.register("winter_leggings",
                () -> new ZPArmorItem(ZPArmorMaterialsList.WINTER_CAM, ArmorItem.Type.LEGGINGS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_WINTER);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.winter_boots = regSupplier.register("winter_boots",
                () -> new ZPArmorItem(ZPArmorMaterialsList.WINTER_CAM, ArmorItem.Type.BOOTS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_CAMO_WINTER);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.gasmask = regSupplier.register("gasmask",
                () -> new ZPArmorItem(ZPArmorMaterialsList.GASMASK, ArmorItem.Type.HELMET, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_TOXIC_GASMASK_PROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_VIGNETTE);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.acid_costume_helmet = regSupplier.register("acid_costume_helmet",
                () -> new ZPArmorItem(ZPArmorMaterialsList.ACID_COSTUME, ArmorItem.Type.HELMET, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_AQUALUNG);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_ACID_PROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_TOXIC_PROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_VIGNETTE);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.acid_costume_chestplate = regSupplier.register("acid_costume_chestplate",
                () -> new ZPArmorItem(ZPArmorMaterialsList.ACID_COSTUME, ArmorItem.Type.CHESTPLATE, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_AQUALUNG);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_ACID_PROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_TOXIC_PROTECTION);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.acid_costume_leggings = regSupplier.register("acid_costume_leggings",
                () -> new ZPArmorItem(ZPArmorMaterialsList.ACID_COSTUME, ArmorItem.Type.LEGGINGS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_AQUALUNG);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_ACID_PROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_TOXIC_PROTECTION);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.acid_costume_boots = regSupplier.register("acid_costume_boots",
                () -> new ZPArmorItem(ZPArmorMaterialsList.ACID_COSTUME, ArmorItem.Type.BOOTS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_AQUALUNG);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_ACID_PROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_TOXIC_PROTECTION);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.radiation_costume_helmet = regSupplier.register("radiation_costume_helmet",
                () -> new ZPArmorItem(ZPArmorMaterialsList.RADIATION_COSTUME, ArmorItem.Type.HELMET, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_RADIOPROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_TOXIC_PROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_VIGNETTE);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.radiation_costume_chestplate = regSupplier.register("radiation_costume_chestplate",
                () -> new ZPArmorItem(ZPArmorMaterialsList.RADIATION_COSTUME, ArmorItem.Type.CHESTPLATE, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_RADIOPROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_TOXIC_PROTECTION);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.radiation_costume_leggings = regSupplier.register("radiation_costume_leggings",
                () -> new ZPArmorItem(ZPArmorMaterialsList.RADIATION_COSTUME, ArmorItem.Type.LEGGINGS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_RADIOPROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_TOXIC_PROTECTION);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.radiation_costume_boots = regSupplier.register("radiation_costume_boots",
                () -> new ZPArmorItem(ZPArmorMaterialsList.RADIATION_COSTUME, ArmorItem.Type.BOOTS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_RADIOPROTECTION);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_TOXIC_PROTECTION);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.aqualung_costume_helmet = regSupplier.register("aqualung_costume_helmet",
                () -> new ZPArmorItem(ZPArmorMaterialsList.AQUALUNG_COSTUME, ArmorItem.Type.HELMET, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_AQUALUNG);
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_VIGNETTE);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.aqualung_costume_chestplate = regSupplier.register("aqualung_costume_chestplate",
                () -> new ZPArmorItem(ZPArmorMaterialsList.AQUALUNG_COSTUME, ArmorItem.Type.CHESTPLATE, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_AQUALUNG);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.aqualung_costume_leggings = regSupplier.register("aqualung_costume_leggings",
                () -> new ZPArmorItem(ZPArmorMaterialsList.AQUALUNG_COSTUME, ArmorItem.Type.LEGGINGS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_AQUALUNG);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();

        ZPArmorItems.aqualung_costume_boots = regSupplier.register("aqualung_costume_boots",
                () -> new ZPArmorItem(ZPArmorMaterialsList.AQUALUNG_COSTUME, ArmorItem.Type.BOOTS, new Item.Properties())
        ).afterCreated((e, utils) -> {
            utils.items().addTagToItem(e, ZPTags.I_ARMOR_AQUALUNG);
            ZPUtility.sides().onlyClient(() -> {
                utils.items().addItemInTab(e, ZPTabs.zp_armor_tab);
                utils.items().addItemModel(e, ZPDataGenHelper.DEFAULT_ITEM, ZPGenTextureData.LAYER0_KEY, ZPDataGenHelper.ARMOR_ITEMS_DIRECTORY);
            });
        }).end();
    }
}
