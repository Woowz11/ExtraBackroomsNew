#version 150

#moj_import <fog.glsl>

uniform sampler2D Sampler0;

uniform float GameTime;
uniform vec4 ColorModulator;
uniform float FogStart;
uniform float FogEnd;
uniform vec4 FogColor;

in float vertexDistance;
in vec4 vertexColor;
in vec2 texCoord0;

out vec4 fragColor;

float random(float extra)
{
    return fract(sin(dot(texCoord0,vec2((12.9898/extra)*mod(GameTime*1000,10),(78.233*extra)*mod(GameTime*1000,100))))*43758.5453123-(extra*mod(GameTime*1000,100)) + mod(GameTime*1000,1000)*(texCoord0.x/(texCoord0.y+1)));
}

void main() {
    vec4 color = texture(Sampler0, texCoord0) * vertexColor * ColorModulator;
    if (color.a < 0.1) {
        discard;
    }
	if(color.r<0.1&&color.g<0.1&&color.b>0.1&&color.b<0.2){
		float grain = max(random(1)-0.25,0);
		color = vec4(grain,grain,grain,color.a);
	}
	if(color.r<0.1&&color.g<0.1&&color.b>0.6&&color.b<0.9){
		float grain = random(1);
		color = vec4(grain,grain,grain,color.a);
	}
    fragColor = linear_fog(color, vertexDistance, FogStart, FogEnd, FogColor);
}
