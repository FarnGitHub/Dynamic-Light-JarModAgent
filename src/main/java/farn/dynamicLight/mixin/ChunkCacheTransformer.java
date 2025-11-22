package farn.dynamicLight.mixin;

import farn.dynamicLight.util.DynamicLightCache;
import farn.dynamicLight.util.DynamicLightDispatcher;
import net.lenni0451.classtransform.annotations.CShadow;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.COverride;
import net.minecraft.src.ChunkCache;
import net.minecraft.src.World;

@CTransformer(value = ChunkCache.class)
public class ChunkCacheTransformer {

    @CShadow
    World worldObj;

    public ChunkCache chunkCacheDynamicLight = (ChunkCache)(Object)this;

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

        int lightValue = chunkCacheDynamicLight.getLightValue(i, j, k);
        float torchLight = DynamicLightDispatcher.getLightBrightness(worldObj, i, j, k);
        if(lightValue < torchLight)
        {
            int floorValue = (int)java.lang.Math.floor(torchLight);
            if(floorValue==15)
            {
                return worldObj.worldProvider.lightBrightnessTable[15];
            }
            else
            {
                int ceilValue = (int)java.lang.Math.ceil(torchLight);
                float lerpValue = torchLight-floorValue;
                return (1.0f-lerpValue)*worldObj.worldProvider.lightBrightnessTable[floorValue]+lerpValue*worldObj.worldProvider.lightBrightnessTable[ceilValue];
            }
        }

        lc = worldObj.worldProvider.lightBrightnessTable[lightValue];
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

        int lightValue = chunkCacheDynamicLight.getLightValue(i, j, k);
        float torchLight = DynamicLightDispatcher.getLightBrightness(worldObj, i, j, k);
        if(lightValue < torchLight)
        {
            int floorValue = (int)java.lang.Math.floor(torchLight);
            if(floorValue==15)
            {
                return worldObj.worldProvider.lightBrightnessTable[15];
            }
            else
            {
                int ceilValue = (int)java.lang.Math.ceil(torchLight);
                float lerpValue = torchLight-floorValue;
                return (1.0f-lerpValue)*worldObj.worldProvider.lightBrightnessTable[floorValue]+lerpValue*worldObj.worldProvider.lightBrightnessTable[ceilValue];
            }
        }

        lc = worldObj.worldProvider.lightBrightnessTable[lightValue];
        DynamicLightCache.cache.setLightValue(i, j, k, lc);
        return lc;
    }

}
