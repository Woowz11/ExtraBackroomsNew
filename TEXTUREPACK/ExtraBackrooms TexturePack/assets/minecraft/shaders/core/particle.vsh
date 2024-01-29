#version 150

#moj_import <fog.glsl>

in vec3 Position;
in vec2 UV0;
in vec4 Color;
in ivec2 UV2;

uniform sampler2D Sampler2;

uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform int FogShape;

out float vertexDistance;
out vec2 texCoord0;
out vec4 vertexColor;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);

    vertexDistance = fog_distance(ModelViewMat, Position, FogShape);
    texCoord0 = UV0;
	float light = clamp((float(UV2.x)/256-0.1)+(float(UV2.y)/256-0.1),0,1); vec4 oldlight = texelFetch(Sampler2, UV2 / 16, 0); if(oldlight.x > 0.8 && vertexDistance<100){ light = light + 0.02; light = light * 2; }
    vertexColor = Color * vec4(light,light,light,1);
}
