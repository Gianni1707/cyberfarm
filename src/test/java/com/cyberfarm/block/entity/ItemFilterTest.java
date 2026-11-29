package com.cyberfarm.block.entity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.testframework.junit.EphemeralTestServerProvider;

// ItemStack needs bound registry components, which only a running server provides
@ExtendWith(EphemeralTestServerProvider.class)
class ItemFilterTest {
    @BeforeAll
    static void startServer(MinecraftServer server) {
        // asking for the server is what makes the provider start it
    }

    /** An empty whitelist must not make the Quarry throw away every drop. */
    @Test
    void emptyFilterPassesEverythingInBothModes() {
        ItemFilter filter = new ItemFilter(() -> {});
        assertTrue(filter.test(new ItemStack(Items.DIAMOND)));
        filter.toggleWhitelist();
        assertTrue(filter.test(new ItemStack(Items.DIAMOND)));
    }

    @Test
    void whitelistWithASampleKeepsOnlyThatItem() {
        ItemFilter filter = new ItemFilter(() -> {});
        filter.toggleWhitelist();
        filter.items().setItem(0, new ItemStack(Items.DIAMOND));
        assertTrue(filter.test(new ItemStack(Items.DIAMOND)));
        assertFalse(filter.test(new ItemStack(Items.COBBLESTONE)));
    }
}
