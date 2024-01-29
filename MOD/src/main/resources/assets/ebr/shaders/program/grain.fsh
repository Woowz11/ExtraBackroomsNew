#version 150

uniform sampler2D DiffuseSampler;

in vec2 texCoord;
in vec2 oneTexel;

uniform vec2 InSize;
uniform float Time;
uniform float Power;

out vec4 fragColor;

void main() {
    vec4 outColor = texture(DiffuseSampler, texCoord);
    
    //float x = (oneTexel.x + 4.0 ) * (oneTexel.y + 4.0 ) * (Time * 10.0);
	//vec4 grain = vec4(mod((mod(x, 13.0) + 1.0) * (mod(x, 123.0) + 1.0), 0.01)-0.005) * Power;
	
    fragColor = vec4(outColor.r,0,0, 1 );//+ grain.rgb, 1.0);
}
