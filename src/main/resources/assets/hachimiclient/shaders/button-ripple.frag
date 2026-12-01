#version 330 core

in vec4 v_Color;
in vec2 v_Position;

uniform vec2 u_Center;
uniform vec2 u_HalfSize;
uniform float u_Radius;

out vec4 color;

void main() {
    color = v_Color;
    vec2 corner = max(abs(v_Position - u_Center) - (u_HalfSize - u_Radius), 0.0);
    float distance = length(corner) - u_Radius;
    float feather = max(fwidth(distance), 0.0001);
    if (u_Radius > 0.0 && corner.x > 0.0 && corner.y > 0.0) {
        color.a *= 1.0 - smoothstep(-feather, 0.0, distance);
    }
}
