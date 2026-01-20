package com.owenxm.pausemenupranking.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

import java.io.*;
import java.util.Random;

public class Config {

    public static int variations = 2;
    public static int chance = 100;
    public static boolean nolink = false;

    public static Screen init(Screen parent) {
        Random r1 = new Random();
        Random r2 = new Random();
        int doRoll = r2.nextInt(8);
        int D8 = (doRoll == 0 ? r1.nextInt(8) : 8);

        String randomTitle = ("title.pause-menu-pranking.config" + D8);
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Text.translatable(randomTitle));

        ConfigCategory general = builder.getOrCreateCategory(Text.translatable("category.pause-menu-pranking.general"));

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        general.addEntry(entryBuilder.startIntField(Text.translatable("option.pause-menu-pranking.variations"), variations)
                .setDefaultValue(2)
                .setTooltip(Text.translatable("option.pause-menu-pranking.variations.tooltip"))
                .setSaveConsumer(newValue -> variations = newValue)
                .build());

        general.addEntry(entryBuilder.startIntSlider(Text.translatable("option.pause-menu-pranking.chance"), chance, 0, 100)
                .setDefaultValue(100)
                .setTooltip(Text.translatable("option.pause-menu-pranking.chance.tooltip"))
                .setSaveConsumer(newValue -> chance = newValue)
                .build());

        general.addEntry(entryBuilder.startBooleanToggle(Text.translatable("option.pause-menu-pranking.nolink"), nolink)
                .setDefaultValue(false)
                .setTooltip(Text.translatable("option.pause-menu-pranking.nolink.tooltip"))
                .setSaveConsumer(newValue -> nolink = newValue)
                .build());

        builder.setSavingRunnable(() -> {
            FileWriter fileWriter;
            try {
                fileWriter = new FileWriter("config/pause-menu-pranking.conf");
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
            PrintWriter printWriter = new PrintWriter(fileWriter);
            // I wanted to vriska the variations key so bad...
            printWriter.write("variations " + variations + "\n");
            printWriter.write("chance " + chance + "\n");
            printWriter.write("nolink " + nolink + "\n");
            printWriter.close();
        });

        return builder.build();

    }

    public static void load() throws IOException {
        FileReader configFile;

        try {
            configFile = new FileReader("config/pause-menu-pranking.conf");
        } catch (FileNotFoundException ignored) {
            return;
        }

        BufferedReader reader = new BufferedReader(configFile);
        String line;
        while((line = reader.readLine())!=null) {
            if (line.startsWith("variations ")) {
                variations = Integer.parseInt(line.split("variations ")[1]);
            }
            else if (line.startsWith("chance ")) {
                chance = Integer.parseInt(line.split("chance ")[1]);
            }
            else if (line.startsWith("nolink ")) {
                nolink = Boolean.parseBoolean(line.split("nolink ")[1]);
            }
            }
    }
}