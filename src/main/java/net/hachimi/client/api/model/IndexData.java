package net.hachimi.client.api.model;

import net.minecraft.block.Block;
import net.minecraft.item.Item;

public record IndexData(int index, float offset, Block block, Item item, String translationKey) {
}
