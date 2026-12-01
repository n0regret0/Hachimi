package net.hachimi.client.api.model;

import net.minecraft.item.Item;

public record IndexData2(int index, float offset, Item item, String translationKey) {
}
