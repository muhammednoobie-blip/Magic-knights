package net.mhodboss.magicknights.item;

import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedGeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

/**
 * Builds the GeckoLib renderer shared by every pyroknight piece.
 *
 * <p>The pieces share one geo file ({@code geo/armor/pyroknight_armor.geo.json}) and one texture
 * ({@code textures/models/armor/pyroknight.png}), so the renderer differs only in the animatable type
 * it is parameterised over. Keeping it here avoids two copies of the same path overrides drifting
 * apart.
 */
final class PyroknightRenderers {
    /** Shared geo model file. */
    static final ResourceLocation MODEL_PATH =
            ResourceLocation.fromNamespaceAndPath("magic_knights", "geo/armor/pyroknight_armor.geo.json");

    /**
     * The supplied texture ships under {@code textures/models/armor/pyroknight.png}, which is not
     * where {@link DefaultedGeoModel} looks by default ({@code textures/armor/pyroknight_armor.png}).
     * All three paths are therefore pinned explicitly.
     */
    static final ResourceLocation TEXTURE_PATH =
            ResourceLocation.fromNamespaceAndPath("magic_knights", "textures/models/armor/pyroknight.png");

    static final ResourceLocation ANIMATION_PATH =
            ResourceLocation.fromNamespaceAndPath("magic_knights", "animations/armor/pyroknight_armor.animation.json");

    /** Asset subpath passed to {@link DefaultedGeoModel}; overridden below anyway. */
    private static final ResourceLocation ASSET_SUBPATH =
            ResourceLocation.fromNamespaceAndPath("magic_knights", "armor/pyroknight_armor");

    private PyroknightRenderers() {
    }

    /**
     * Creates a renderer for the given animatable type.
     *
     * @param animatable the item class being rendered, used only as the generic parameter
     */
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