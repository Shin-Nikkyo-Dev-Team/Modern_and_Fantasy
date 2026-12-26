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

            addBlock(MFBlocks.BAUXITE_ORE, "Bauxite Ore");
            addBlock(MFBlocks.HALITE_ORE, "Halite Ore");
            addBlock(MFBlocks.NICKEL_ORE, "Nickel Ore");
            addBlock(MFBlocks.SULFUR_ORE, "Sulfur Ore");
            addBlock(MFBlocks.URANIUM_ORE, "Uranium Ore");
            addBlock(MFBlocks.THERMAL_BOILER, "Thermal Boiler");
            addBlock(MFBlocks.THERMAL_BURNER, "Thermal Burner");
            addBlock(MFBlocks.STEAM_TURBINE, "Steam Turbine");

            add("creativetab.modern_object_tab", "Modern Object");
            add("creativetab.fantasy_object_tab", "Fantasy Objects");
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

            addBlock(MFBlocks.BAUXITE_ORE, "ボーキサイト鉱石");
            addBlock(MFBlocks.HALITE_ORE, "岩塩鉱石");
            addBlock(MFBlocks.NICKEL_ORE, "ニッケル鉱石");
            addBlock(MFBlocks.SULFUR_ORE, "硫黄鉱石");
            addBlock(MFBlocks.URANIUM_ORE, "ウラン鉱石");
            addBlock(MFBlocks.THERMAL_BOILER, "火力燃焼器");
            addBlock(MFBlocks.THERMAL_BURNER, "火力蒸気ボイラー");
            addBlock(MFBlocks.STEAM_TURBINE, "蒸気タービン");

            add("creativetab.modern_object_tab", "現代オブジェクト");
            add("creativetab.fantasy_object_tab", "魔法のオブジェクト");
        }
    }
}
