package fuzs.skeletonaifix.common.init;

import fuzs.skeletonaifix.common.SkeletonAIFix;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;

public class ModTags {
    public static class EntityTypes {
        public static final TagKey<EntityType<?>> WELL_BEHAVED_SKELETONS_ENTITY_TYPE_TAG = register(
                "well_behaved_skeletons");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, SkeletonAIFix.id(name));
        }
    }
}
