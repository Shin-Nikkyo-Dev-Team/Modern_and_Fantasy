package aaaminecraft.modern_fantasy.common.datagen;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class MFDataGenerators {

    private MFDataGenerators(){}

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event){
        DataGenerator generator = event.getGenerator();

        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();

        generator.addProvider(event.includeClient(), new MFBlockStateProvider(output, helper));
        generator.addProvider(event.includeClient(), new MFItemModelProvider(output, helper));
        generator.addProvider(event.includeClient(), new MFLanguageProvider(output, "en_us"));
        generator.addProvider(event.includeClient(), new MFLanguageProvider(output, "ja_jp"));
    }
}
