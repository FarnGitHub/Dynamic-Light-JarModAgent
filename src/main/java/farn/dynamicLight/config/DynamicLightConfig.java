package farn.dynamicLight.config;

import farn.dynamicLight.util.DynamicLightDispatcher;
import net.minecraft.client.Minecraft;
import net.minecraft.src.Block;
import net.minecraft.src.Item;

import java.io.*;

public class DynamicLightConfig {

    public static File settingsFile;
    public static boolean resetLight = false;

    public static boolean init = false;

    public static void initializeSettingsFile(boolean doResetLight)
    {
        if(!init) {
            settingsFile = new File(Minecraft.getMinecraftDir(), "dynamicLight_items.properties");
            init = true;
        }

        if(!settingsFile.exists()) {
            writeDefaultSettingFile();
        }

        readSettingFile(doResetLight);
    }
    private static void readSettingFile(boolean doResetLight) {
        try {
            if(doResetLight) {
                DynamicLightDispatcher.clearCacheAndResetPool();
                DynamicLightDispatcher.itemArray.clear();
                DynamicLightDispatcher.entityArray.clear();
                resetLight = true;
            }

            BufferedReader in = new BufferedReader(new FileReader(settingsFile));
            String sCurrentLine;
            int[][] newLightData = new int[64][5];
            int i = 0;

            while ((sCurrentLine = in.readLine()) != null && i < 64) {
                if (sCurrentLine.startsWith("#")) continue;

                String[] curLine = sCurrentLine.split(":");

                if (curLine.length > 2) {
                    newLightData[i][0] = Integer.parseInt(curLine[0]); // Item ID
                    newLightData[i][1] = Integer.parseInt(curLine[1]); // Max Brightness
                    newLightData[i][2] = Integer.parseInt(curLine[2]); // Range
                }

                if (curLine.length > 3)
                    newLightData[i][3] = Integer.parseInt(curLine[3]); // Death Age

                if (curLine.length > 4)
                    newLightData[i][4] = Integer.parseInt(curLine[4]); // Work UnderWater


                ++i;
            }
            in.close();
            DynamicLightDispatcher.lightdata = newLightData;
            resetLight = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void writeDefaultSettingFile() {
        try {
            PrintWriter configWriter = new PrintWriter(new FileWriter(settingsFile));
            configWriter.println("#Format (note: ItemLightTimeLimit and WorksUnderwater are optional)");
            configWriter.println("#ItemID:MaximumBrightness:LightRange:ItemLightTimeLimit:WorksUnderwater(0 is false)");
            configWriter.println("#");
            configWriter.println("#Torch");
            configWriter.println(Block.torchWood.blockID + ":15:31:-1:0");
            configWriter.println("#Glowstone dust");
            configWriter.println(Item.lightStoneDust.shiftedIndex + ":10:21");
            configWriter.println("#Glowstone");
            configWriter.println(Block.glowStone.blockID + ":12:25");
            configWriter.println("#Jack o Lantern");
            configWriter.println(Block.pumpkinLantern.blockID + ":15:31");
            configWriter.println("#Bucket of Lava");
            configWriter.println(Item.bucketLava.shiftedIndex + ":15:31");
            configWriter.println("#Redstone Torch");
            configWriter.println(Block.torchRedstoneActive.blockID + ":10:21");
            configWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
