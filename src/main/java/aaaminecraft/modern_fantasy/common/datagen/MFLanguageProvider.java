package aaaminecraft.modern_fantasy.common.datagen;

import aaaminecraft.modern_fantasy.MainEntrance;
import aaaminecraft.modern_fantasy.common.register.MFBlocks;
import aaaminecraft.modern_fantasy.common.register.MFItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class MFLanguageProvider extends LanguageProvider {

    private final String locale;

    public MFLanguageProvider(PackOutput output, String locale) {
        super(output, MainEntrance.MODID, locale);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {

        if ("en_us".equals(locale)) {
            addItem(MFItems.ALUMINUM, "Aluminum");
            addItem(MFItems.BAUXITE, "Bauxite");
            addItem(MFItems.CRUSHED_STONE, "Crusher Stone");
            addItem(MFItems.CRUSHER_HUMMER, "Crusher Hammer");
            addItem(MFItems.HALITE, "Halite");
            addItem(MFItems.LEAD, "Lead");
            addItem(MFItems.MAGICANIUM, "Magicanium");
            addItem(MFItems.NICKEL, "Nickel");
            addItem(MFItems.SILVER, "Silver");
            addItem(MFItems.SULFUR_CRYSTAL, "Sulfur Crystal");
            addItem(MFItems.TIN, "Tin");
            addItem(MFItems.URANIUM, "Uranium");
            addItem(MFItems.ZINC, "Zinc");

            addBlock(MFBlocks.COMPACTED_SOIL, "Compacted Soil");
            addBlock(MFBlocks.BAUXITE_ORE, "Bauxite Ore");
            addBlock(MFBlocks.HALITE_ORE, "Halite Ore");
            addBlock(MFBlocks.NICKEL_ORE, "Nickel Ore");
            addBlock(MFBlocks.SULFUR_ORE, "Sulfur Ore");
            addBlock(MFBlocks.URANIUM_ORE, "Uranium Ore");
            addBlock(MFBlocks.THERMAL_BOILER, "Thermal Boiler");
            addBlock(MFBlocks.THERMAL_BURNER, "Thermal Burner");
            addBlock(MFBlocks.STEAM_TURBINE, "Steam Turbine");
            addBlock(MFBlocks.ELECTRIC_GENERATOR, "Electric Generator");
            addBlock(MFBlocks.ENERGY_EXTRACT_BLOCK, "Energy extraction block");
            addBlock(MFBlocks.MONITORING_SUPPLIER, "Monitoring Supplier");

            add("creativetab.modern_object_tab", "Modern Object");
            add("creativetab.fantasy_object_tab", "Fantasy Objects");
            add("gui.modern_fantasy.member.select", "Select Component");
            add("gui.modern_fantasy.member.no_members", "No Components Available");
            add("gui.modern_fantasy.page.select", "Select Page");
            add("gui.modern_fantasy.page.no_pages", "No Pages Available");
            add("gui.modern_fantasy.no_tabs", "No Such Tab.");
            add("gui.modern_fantasy.energy_storage.title", "Electric Energy Storage");
            add("gui.modern_fantasy.energy_storage.input", "Input: %s FE/t");
            add("gui.modern_fantasy.energy_storage.output", "Output: %s FE/t");
            add("gui.modern_fantasy.energy_storage.unavailable", "Electric Energy data unavailable");
            add("gui.modern_fantasy.tank_storage.title", "Fluid storage");
            add("gui.modern_fantasy.tank_storage.input", "Input available");
            add("gui.modern_fantasy.tank_storage.output", "Output available");
            add("gui.modern_fantasy.tank_storage.input_output", "Input and Output available");
            add("gui.modern_fantasy.tank_storage.inactive", "Cannot be operated from the outside");
            add("gui.modern_fantasy.tank_storage.unavailable", "Tank data unavailable");
            add("gui.modern_fantasy.io.disabled", "Disabled");
            add("gui.modern_fantasy.io.input", "Input Available");
            add("gui.modern_fantasy.io.output", "Output Available");
            add("gui.modern_fantasy.io.input_output", "Input and Output Available");
        }

        if ("ja_jp".equals(locale)) {
            addItem(MFItems.ALUMINUM, "アルミニウム");
            addItem(MFItems.BAUXITE, "ボーキサイト");
            addItem(MFItems.CRUSHED_STONE, "砕いた岩石");
            addItem(MFItems.CRUSHER_HUMMER, "粉砕ハンマー");
            addItem(MFItems.HALITE, "岩塩");
            addItem(MFItems.LEAD, "鉛");
            addItem(MFItems.MAGICANIUM, "マジカニウム");
            addItem(MFItems.NICKEL, "ニッケル");
            addItem(MFItems.SILVER, "銀");
            addItem(MFItems.SULFUR_CRYSTAL, "硫黄結晶");
            addItem(MFItems.TIN, "錫");
            addItem(MFItems.URANIUM, "ウラン");
            addItem(MFItems.ZINC, "亜鉛");

            addBlock(MFBlocks.COMPACTED_SOIL, "固めた土");
            addBlock(MFBlocks.BAUXITE_ORE, "ボーキサイト鉱石");
            addBlock(MFBlocks.HALITE_ORE, "岩塩鉱石");
            addBlock(MFBlocks.NICKEL_ORE, "ニッケル鉱石");
            addBlock(MFBlocks.SULFUR_ORE, "硫黄鉱石");
            addBlock(MFBlocks.URANIUM_ORE, "ウラン鉱石");
            addBlock(MFBlocks.THERMAL_BOILER, "火力燃焼器");
            addBlock(MFBlocks.THERMAL_BURNER, "火力蒸気ボイラー");
            addBlock(MFBlocks.STEAM_TURBINE, "蒸気タービン");
            addBlock(MFBlocks.ELECTRIC_GENERATOR, "電磁誘導発電機");
            addBlock(MFBlocks.ENERGY_EXTRACT_BLOCK, "電力搬出装置");
            addBlock(MFBlocks.MONITORING_SUPPLIER, "モニタリング装置");

            add("creativetab.modern_object_tab", "現代オブジェクト");
            add("creativetab.fantasy_object_tab", "魔法のオブジェクト");
            add("gui.modern_fantasy.member.select", "構成ブロック選択");
            add("gui.modern_fantasy.member.no_members", "構成ブロックがありません");
            add("gui.modern_fantasy.page.select", "ページ選択");
            add("gui.modern_fantasy.page.no_pages", "表示可能なページがありません");
            add("gui.modern_fantasy.no_tabs", "Tabはありません。");
            add("gui.modern_fantasy.energy_storage.title", "電力エネルギー貯蔵");
            add("gui.modern_fantasy.energy_storage.input", "入力: %s FE/t");
            add("gui.modern_fantasy.energy_storage.output", "出力: %s FE/t");
            add("gui.modern_fantasy.energy_storage.unavailable", "電力エネルギーデータを取得できません。");
            add("gui.modern_fantasy.tank_storage.title", "流体タンク");
            add("gui.modern_fantasy.tank_storage.input", "搬入可能");
            add("gui.modern_fantasy.tank_storage.output", "搬出可能");
            add("gui.modern_fantasy.tank_storage.input_output", "搬入出可能");
            add("gui.modern_fantasy.tank_storage.inactive", "外部操作不可");
            add("gui.modern_fantasy.tank_storage.unavailable", "タンクデータを取得できません。");
            add("gui.modern_fantasy.io.disabled", "入出力不可");
            add("gui.modern_fantasy.io.input", "入力可能");
            add("gui.modern_fantasy.io.output", "出力可能");
            add("gui.modern_fantasy.io.input_output", "入出力可能");
        }
    }
}
