package com.exiledradio.trailsandtalesbackport.common;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.CriterionProgress;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.PlayerAdvancements;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;

import java.util.Collection;

/**
 * Online players' progress after criteria were added to a loaded vanilla advancement.
 *
 * <p>Not {@code PlayerList.reloadResources}: from a server tick that reloads every player's advancements, fake
 * players included, and each reload walks the whole advancement list while registering every trigger's listeners.
 * In a large pack a trigger that changes that list while it registers crashed the server with a
 * ConcurrentModificationException. Here only the new criteria get listeners, on the players online; players who
 * join later read the changed advancement as they load.
 */
public final class AddedCriteria {

    private AddedCriteria() {
    }

    public static void listen(MinecraftServer server, Advancement advancement, Collection<String> added) {
        if (added.isEmpty()) {
            return;
        }
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            PlayerAdvancements advancements = player.getAdvancements();
            AdvancementProgress progress = advancements.getProgress(advancement);
            progress.update(advancement.getCriteria(), advancement.getRequirements());
            if (progress.isDone()) {
                continue;
            }
            for (String name : added) {
                Criterion criterion = advancement.getCriteria().get(name);
                CriterionProgress met = progress.getCriterionProgress(name);
                if (criterion == null || met == null || met.isObtained()) {
                    continue;
                }
                listen(advancements, advancement, name, criterion.getCriterionInstance());
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends ICriterionInstance> void listen(PlayerAdvancements advancements, Advancement advancement, String name, T instance) {
        ICriterionTrigger<T> trigger = (ICriterionTrigger<T>) CriteriaTriggers.get(instance.getId());
        if (trigger != null) {
            trigger.addListener(advancements, new ICriterionTrigger.Listener<T>(instance, advancement, name));
        }
    }
}
