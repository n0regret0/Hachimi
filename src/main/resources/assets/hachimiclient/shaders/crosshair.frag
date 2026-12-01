#version 330 core

uniform vec2 u_Center;
uniform float u_Length;
uniform float u_Thickness;
uniform float u_Gap;
uniform float u_DotRadius;
uniform vec4 u_Color;
uniform float u_HitLength;
uniform float u_HitGap;
uniform float u_HitThickness;
uniform vec4 u_HitColor;

out vec4 color;

float boxDistance(vec2 point, vec2 halfSize) {
    vec2 d = abs(point) - halfSize;
    return length(max(d, 0.0)) + min(max(d.x, d.y), 0.0);
}

void main() {
    vec2 p = abs(gl_FragCoord.xy - u_Center);
    float distance = 1e6;
    if (u_Length > 0.0 && u_Thickness > 0.0) {
        if (u_Gap <= 0.0) {
            distance = min(boxDistance(p, vec2(u_Thickness * 0.5, u_Length)),
                boxDistance(p, vec2(u_Length, u_Thickness * 0.5)));
        } else {
            vec2 offset = vec2(0.0, u_Gap + u_Length * 0.5);
            vec2 halfSize = vec2(u_Thickness, u_Length) * 0.5;
            distance = min(boxDistance(p - offset, halfSize), boxDistance(p.yx - offset, halfSize));
        }
    }
    if (u_DotRadius > 0.0) distance = min(distance, length(p) - u_DotRadius);
    float alpha = clamp(0.5 - distance, 0.0, 1.0) * u_Color.a;

    float hitAlpha = 0.0;
    if (u_HitLength > 0.0 && u_HitColor.a > 0.0) {
        vec2 diagonal = vec2(p.x + p.y, p.x - p.y) * 0.7071067811865476;
        diagonal.x -= (u_HitGap + u_HitLength * 0.5) * 1.4142135623730951;
        float hitDistance = boxDistance(diagonal, vec2(u_HitLength * 0.7071067811865476, u_HitThickness * 0.5));
        hitAlpha = clamp(0.5 - hitDistance, 0.0, 1.0) * u_HitColor.a;
    }

    float resultAlpha = hitAlpha + alpha * (1.0 - hitAlpha);
    vec3 resultRgb = u_HitColor.rgb * hitAlpha + u_Color.rgb * alpha * (1.0 - hitAlpha);
    color = vec4(resultAlpha > 0.0 ? resultRgb / resultAlpha : vec3(0.0), resultAlpha);
}
