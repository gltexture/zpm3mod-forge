#version 150

out vec4 frag_color;
in vec2 uv_coordinates;

uniform sampler2D texture_map;

float smoothMin(float a, float b, float k)
{
    float h = max(k - abs(a - b), 0.0) / k;
    return min(a, b) - h * h * k * 0.25;
}

float lens(vec2 p, vec2 center, vec2 radius)
{
    return length((p - center) / radius);
}

void main()
{
    vec2 uv = uv_coordinates;
    vec2 p = uv - 0.5;
    vec2 radius = vec2(0.355, 0.465);
    float leftLens = lens(p, vec2(-0.205, 0.025), radius);
    float rightLens = lens(p, vec2(0.205, 0.025), radius);
    float d = smoothMin(leftLens, rightLens, 0.32);

    float mask = 1.0 - smoothstep(0.91, 1.04, d);
    float vignette = 1.0 - 0.45 * smoothstep(0.42, 1.0, d);
    float edge = smoothstep(0.55, 1.0, d);
    vec2 distortedUV = uv + p * edge * edge * 0.018;
    vec3 screen = texture(texture_map, clamp(distortedUV, 0.001, 0.999)).rgb;
    screen *= vec3(0.94, 0.985, 0.95);
    float reflection = smoothstep(0.72, 0.96, d);
    screen += vec3(0.045, 0.055, 0.05) * reflection * reflection;
    vec3 rubber = vec3(0.009, 0.011, 0.010);
    vec3 result = mix(rubber, screen * vignette, mask);
    frag_color = vec4(result, 1.0);
}