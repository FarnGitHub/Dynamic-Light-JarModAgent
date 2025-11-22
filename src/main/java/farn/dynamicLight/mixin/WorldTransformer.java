package farn.dynamicLight.mixin;

import farn.dynamicLight.util.*;
import net.lenni0451.classtransform.InjectionCallback;
import net.lenni0451.classtransform.annotations.CTarget;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.CInject;
import net.lenni0451.classtransform.annotations.injection.COverride;
import net.minecraft.src.World;

@CTransformer(value = World.class)
public class WorldTransformer {

    public World worldDynamicLight = (World)(Object)this;

    /**
     * @author AtomicStryker
     * @reason farnfarn02
     */
    @COverride
    public float getBrightness(int i, int j, int k, int l)
    {
        float lc = DynamicLightCache.cache.getLightValue(i, j, k);
        if(lc > l)
        {
            return lc;
        }

        int lightValue = worldDynamicLight.getBlockLightValue(i, j, k);
        float torchLight = DynamicLightDispatcher.getLightBrightness(worldDynamicLight, i, j, k);
        if(lightValue < torchLight)
        {
            int floorValue = (int)java.lang.Math.floor(torchLight);
            if(floorValue==15)
            {
                return worldDynamicLight.worldProvider.lightBrightnessTable[15];
            }
            else
            {
                int ceilValue = (int)java.lang.Math.ceil(torchLight);
                float lerpValue = torchLight-floorValue;
                return (1.0f-lerpValue)* worldDynamicLight.worldProvider.lightBrightnessTable[floorValue]+lerpValue* worldDynamicLight.worldProvider.lightBrightnessTable[ceilValue];
            }
        }

        lc = worldDynamicLight.worldProvider.lightBrightnessTable[lightValue];
        DynamicLightCache.cache.setLightValue(i, j, k, lc);
        return lc;
    }

    /**
     * @author AtomicStryker
     * @reason farnfarn02
     */
    @COverride
    public float getLightBrightness(int i, int j, int k)
    {
        float lc = DynamicLightCache.cache.getLightValue(i, j, k);
        if(lc >= 0)
        {
            return lc;
        }

        int lightValue = worldDynamicLight.getBlockLightValue(i, j, k);
        float torchLight = DynamicLightDispatcher.getLightBrightness(worldDynamicLight, i, j, k);
        if(lightValue < torchLight)
        {
            int floorValue = (int)java.lang.Math.floor(torchLight);
            if(floorValue==15)
            {
                return worldDynamicLight.worldProvider.lightBrightnessTable[15];
            }
            else
            {
                int ceilValue = (int)java.lang.Math.ceil(torchLight);
                float lerpValue = torchLight-floorValue;
                return (1.0f-lerpValue)* worldDynamicLight.worldProvider.lightBrightnessTable[floorValue]+lerpValue* worldDynamicLight.worldProvider.lightBrightnessTable[ceilValue];
            }
        }

        lc = worldDynamicLight.worldProvider.lightBrightnessTable[lightValue];
        DynamicLightCache.cache.setLightValue(i, j, k, lc);
        return lc;
    }

}
