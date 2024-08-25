#version 150

uniform sampler2D DiffuseSampler;
in vec2 texCoord;
out vec4 fragColor;

uniform float Time;

float random(float extra)
{
    return fract(sin(dot(texCoord,vec2((12.9898/extra)*mod(Time,10),(78.233*extra)*mod(Time,100))))*43758.5453123-(extra*mod(Time,100)) + mod(Time,1000)*(texCoord.x/(texCoord.y+1)));
}

void main()
{
    vec3 color = texture(DiffuseSampler, texCoord).rgb;
    float r = floor(color.r*255);
    float g = floor(color.g*255);
    float b = floor(color.b*255);
    if(r==237&&g==224&&b==228){
        float grain = random(1);
        color = vec3(grain,grain,grain);
    }
	
	if(r==209&&g==224&&b==205){
        color = vec3(random(2),random(3),random(4));
    }
	
	if(r==210&&g==224&&b==205){
        color = vec3(random(3),0,0);
    }
	
	if(r==209&&g==225&&b==209){
        color = vec3(1,1,1);
    }
	
    fragColor = vec4(color,texture(DiffuseSampler, texCoord).a);
}