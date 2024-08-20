#version 150

#moj_import <light.glsl>
#moj_import <fog.glsl>

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV2;
in vec3 Normal;

uniform sampler2D Sampler0;
uniform sampler2D Sampler2;
uniform float GameTime;

uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform vec3 ChunkOffset;
uniform int FogShape;

out float vertexDistance;
out vec4 vertexColor;
out vec2 texCoord0;
out vec4 normal;

float PI = 3.1415926535898;

float perlinFunc(vec3 pos, float time){
	float bigwave = ((sin((pos.x+time)*PI/8)*cos((pos.z+time)*PI/8))-1)/2/4;
	float smallwave = sin((pos.x+time)*PI/4)*cos((pos.z+time)*PI/4);
	return bigwave + smallwave/10;
}

void main() {
	float perlin = 0;
	float alpha = round(texture(Sampler0, UV0).a*255);
	if(alpha==213){
		perlin = perlinFunc(Position,GameTime*1000);
	}
    vec3 pos = vec3(Position.x,Position.y+perlin,Position.z) + ChunkOffset;

    gl_Position = ProjMat * ModelViewMat * vec4(pos, 1.0);

    vertexDistance = fog_distance(ModelViewMat, pos, FogShape);
    vertexColor = Color * minecraft_sample_lightmap(Sampler2, UV2);
    texCoord0 = UV0;
	
    normal = ProjMat * ModelViewMat * vec4(Normal, 0.0);
}
