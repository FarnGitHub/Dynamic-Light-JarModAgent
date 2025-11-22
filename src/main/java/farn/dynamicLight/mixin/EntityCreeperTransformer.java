package farn.dynamicLight.mixin;

import net.lenni0451.classtransform.annotations.CShadow;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.minecraft.src.EntityCreeper;

@CTransformer(EntityCreeper.class)
public class EntityCreeperTransformer implements EntityCreeperAccessor{

    @CShadow
    int timeSinceIgnited;

    @Override
    public int ignitedTime() {
        return timeSinceIgnited;
    }
}
