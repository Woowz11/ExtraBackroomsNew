#version 150

#moj_import <fog.glsl>

uniform sampler2D Sampler0;

uniform vec4 ColorModulator;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;

in float vertexDistance;
in vec4 vertexColor;
in vec2 texCoord0;
in vec4 normal;

out vec4 fragColor;

void main() {
    vec4 start_color = texture(Sampler0, texCoord0);
    vec4 color = start_color * vertexColor * ColorModulator;
    vec4 color_with_fog = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);
    vec3 result = color_with_fog.rgb;
    float r = floor(start_color.r*255);
    float g = floor(start_color.g*255);
    float b = floor(start_color.b*255);
    if((r==237&&g==224&&b==228)||(r==209&&g==224&&b==205)||(r==210&&g==224&&b==205)||(r==237&&g==225&&b==229)){
        result = vec3(start_color.r,start_color.g,start_color.b);
    }
    fragColor = vec4(result,color_with_fog.a);
}
