package fuzs.illagerinvasion.common.init;

import fuzs.illagerinvasion.common.IllagerInvasion;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static final TagKey<Block> MAGIC_FIRE_REPLACEABLE_BLOCK_TAG = TagKey.create(Registries.BLOCK,
            IllagerInvasion.id("magic_fire_replaceable"));
    public static final TagKey<Biome> HAS_LABYRINTH_BIOME_TAG = TagKey.create(Registries.BIOME,
            IllagerInvasion.id("has_structure/labyrinth"));
    public static final TagKey<Biome> HAS_SORCERER_HUT_BIOME_TAG = TagKey.create(Registries.BIOME,
            IllagerInvasion.id("has_structure/sorcerer_hut"));
    public static final TagKey<Biome> HAS_ILLUSIONER_TOWER_BIOME_TAG = TagKey.create(Registries.BIOME,
            IllagerInvasion.id("has_structure/illusioner_tower"));
    public static final TagKey<Biome> HAS_ILLAGER_FORT_BIOME_TAG = TagKey.create(Registries.BIOME,
            IllagerInvasion.id("has_structure/illager_fort"));
    public static final TagKey<Biome> HAS_FIRECALLER_HUT_BIOME_TAG = TagKey.create(Registries.BIOME,
            IllagerInvasion.id("has_structure/firecaller_hut"));
    public static final TagKey<Block> ORES_BLOCK_TAG = TagKey.create(Registries.BLOCK, Identifier.parse("c:ores"));

    public static void bootstrap() {
        // NO-OP
    }
}
