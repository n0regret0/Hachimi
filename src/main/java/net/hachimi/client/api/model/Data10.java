package net.hachimi.client.api.model;

import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Vec3d;

public record Data10(BlockHitResult blockHitResult, Vec3d vec3d, boolean flag, double doubleVal) {
}
