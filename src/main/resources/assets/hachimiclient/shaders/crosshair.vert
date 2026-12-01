#version 330 core

layout (location = 0) in vec2 pos;

uniform vec2 u_Framebuffer;
uniform vec2 u_Center;
uniform float u_Extent;

void main() {
    vec2 pixel = u_Center + pos * u_Extent;
    gl_Position = vec4(pixel / u_Framebuffer * 2.0 - 1.0, 0.0, 1.0);
}
