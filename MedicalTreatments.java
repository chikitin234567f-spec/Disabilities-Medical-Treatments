package com.medicaltreatments;

import com.handicap.Handicap;
import com.handicap.HandicapManager;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

public final class MedicalTreatments implements ModInitializer {
    public static final String MOD_ID = "medicaltreatments";
    private static final String[] IDS = {
        "blind", "mute", "cancer", "amputated_offhand", "short", "asthma", "narcolepsy", "pollen_allergy", "insomnia", "arthritis", "brittle_bones", "dementia", "tourettes", "amputated_leg", "kleptomania", "lactose_intolerance", "diabetes", "seizures", "ocd", "cerebral_palsy", "parkinsons", "adhd", "vertigo", "schizophrenia", "anosognosia", "deaf", "scoliosis", "color_blind", "dyslexia", "paraplegia", "reduced_mobility", "celiac", "tinnitus", "muscle_weakness", "respiratory_failure", "hypotension", "poor_circulation", "clumsiness", "fish_allergy", "claustrophobia", "slow_reflexes", "monster_phobia", "partial_deafness", "inverted_vision", "hiccups", "sneezing", "jump_curse", "magnet_feet", "sleepwalking", "sticky_hand", "myopia", "hyperopia", "tunnel_vision", "phantom_light", "spatial_disorientation", "armor_intolerance", "drunk", "sleep_apnea", "hand_tremors", "visual_agnosia", "migraine", "broken_arm", "prosopagnosia", "derealization", "flatulence", "stiff_neck", "double_vision"
    };

    @Override
    public void onInitialize() {
        for (String handicapId : IDS) {
            Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, "treatment_" + handicapId);
            ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
            Item item = new TreatmentItem(new Item.Properties().setId(key).stacksTo(16), handicapId);
            Registry.register(BuiltInRegistries.ITEM, key, item);
        }
    }

    private static final class TreatmentItem extends Item {
        private final String handicapId;
        private TreatmentItem(Properties properties, String handicapId) {
            super(properties);
            this.handicapId = handicapId;
        }
        @Override
        public InteractionResult useOn(UseOnContext context) {
            if (!(context.getPlayer() instanceof ServerPlayer player)) {
                return InteractionResult.SUCCESS;
            }
            Handicap handicap = Handicap.byId(handicapId);
            if (handicap == null || !HandicapManager.remove(player, handicap, true)) {
                return InteractionResult.FAIL;
            }
            context.getItemInHand().consume(1, player);
            return InteractionResult.SUCCESS;
        }
    }
}
