package net.mhodboss.magicknights.item.armor.wintersolstice;

import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedGeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

/**
 * Builds the GeckoLib renderer shared by every Winter Solstice piece.
 */
final class WinterSolsticeRenderers {
    static final ResourceLocation MODEL_PATH =
            ResourceLocation.fromNamespaceAndPath("magic_knights", "geo/armor/thewintersolstice_armor.geo.json");
    static final ResourceLocation TEXTURE_PATH =
            ResourceLocation.fromNamespaceAndPath("magic_knights", "textures/models/armor/wintersolstice.png");
    static final ResourceLocation ANIMATION_PATH =
            ResourceLocation.fromNamespaceAndPath("magic_knights", "animations/armor/wintersolstice_armor.animation.json");

    private static final ResourceLocation ASSET_SUBPATH =
            ResourceLocation.fromNamespaceAndPath("magic_knights", "armor/wintersolstice_armor");

    private WinterSolsticeRenderers() {
    }

    static <T extends net.minecraft.world.item.Item & software.bernie.geckolib.animatable.GeoItem>
    GeoArmorRenderer<T> create(Class<T> animatable) {
        DefaultedGeoModel<T> model = new DefaultedGeoModel<>(ASSET_SUBPATH) {
            @Override
            protected String subtype() {
                return "armor";
            }

            @Override
            public ResourceLocation getModelResource(T animatableItem) {
                return MODEL_PATH;
            }

            @Override
            public ResourceLocation getTextureResource(T animatableItem) {
                return TEXTURE_PATH;
            }

            @Override
            public ResourceLocation getAnimationResource(T animatableItem) {
                return ANIMATION_PATH;
            }
        };
        return new GeoArmorRenderer<>(model);
    }
}