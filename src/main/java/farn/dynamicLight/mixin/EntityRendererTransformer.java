package farn.dynamicLight.mixin;

import farn.dynamicLight.config.DynamicLightConfig;
import farn.dynamicLight.util.DynamicLightRenderer;
import net.lenni0451.classtransform.InjectionCallback;
import net.lenni0451.classtransform.annotations.CShadow;
import net.lenni0451.classtransform.annotations.CTarget;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.CInject;
import net.minecraft.client.Minecraft;
import net.minecraft.src.EntityRenderer;

@CTransformer(EntityRenderer.class)
public class EntityRendererTransformer {
	@CShadow
	Minecraft mc;

	@CInject(method = "updateCameraAndRender", target = @CTarget("TAIL"))
	public void onRenderDynamicLight(float f, InjectionCallback ci) {
		if(!DynamicLightConfig.init) {
			DynamicLightConfig.initializeSettingsFile(false);
		}
		if(mc.theWorld != null && !DynamicLightConfig.resetLight) {
			DynamicLightRenderer.instance.OnTickInGame(mc);
		}
	}
}
