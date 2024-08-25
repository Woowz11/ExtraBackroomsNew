#version 150

#moj_import <fog.glsl>

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV2;

uniform float GameTime;
uniform sampler2D Sampler2;

uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform mat3 IViewRotMat;
uniform int FogShape;

out float vertexDistance;
out vec4 vertexColor;
out vec2 texCoord0;

float random(float extra)
{
    return fract(sin(dot(UV0,vec2((12.9898/extra)*mod(GameTime*1000,10),(78.233*extra)*mod(GameTime*1000,100))))*43758.5453123-(extra*mod(GameTime*1000,100)) + mod(GameTime*1000,1000)*(UV0.x/(UV0.y+1)));
}

void main() {
	vec3 Position_ = Position;
	if((Color.r<0.1&&Color.g<0.1&&Color.b>0.1&&Color.b<0.2)||(Color.r<0.1&&Color.g<0.1&&Color.b>0.6&&Color.b<0.9)){
		Position_ = vec3(Position_.x+(random(1)-0.5),Position_.y+(random(2)-0.5),Position_.z);
	}

    gl_Position = ProjMat * ModelViewMat * vec4(Position_, 1.0);

    vertexDistance = fog_distance(ModelViewMat, IViewRotMat * Position_, FogShape);
    vertexColor = Color * texelFetch(Sampler2, UV2 / 16, 0);
    texCoord0 = UV0;
}
