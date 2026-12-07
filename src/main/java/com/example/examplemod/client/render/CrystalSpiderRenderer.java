package com.example.examplemod.client.render;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import com.example.examplemod.ExampleMod;
import com.example.examplemod.client.model.CrystalSpiderModel;
import com.example.examplemod.entity.CrystalSpider;

public class CrystalSpiderRenderer
        extends MobRenderer<CrystalSpider, CrystalSpiderModel> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(
                        ExampleMod.MODID,
                        "textures/entity/crystal_spider.png"
            );

    public CrystalSpiderRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new CrystalSpiderModel(
                        context.bakeLayer(
                                CrystalSpiderModel.LAYER_LOCATION
                        )
                ),
                0.8F
        );
    }

    @Override
    public ResourceLocation getTextureLocation(CrystalSpider entity) {
        return TEXTURE;
    }
}
