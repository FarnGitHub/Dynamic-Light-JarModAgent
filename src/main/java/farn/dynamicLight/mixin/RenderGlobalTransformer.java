package farn.dynamicLight.mixin;

import farn.dynamicLight.util.DynamicLightDispatcher;
import net.lenni0451.classtransform.InjectionCallback;
import net.lenni0451.classtransform.annotations.CTarget;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.CInject;
import net.minecraft.src.RenderGlobal;

@CTransformer(value = RenderGlobal.class)
public class RenderGlobalTransformer {
    @CInject(method = "updateRenderers", target = @CTarget(value="INVOKE", target = "Lnet/minecraft/src/WorldRenderer;updateRenderer()V", shift = CTarget.Shift.BEFORE))
    private void afterUpdateRenderer(InjectionCallback ci) {
        DynamicLightDispatcher.clearCacheAndResetPool();
    }

}
