#version 330 core

in vec2 uv;
uniform sampler2D uTexture;
uniform float uAlpha;
out vec4 color;

void main() {
    color = vec4(texture(uTexture, uv).rgb, uAlpha);
}
