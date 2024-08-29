#version 150

vec3[] new_lightmap             = vec3[](vec3(0,0,0),vec3(0.25,0.25,0.25),vec3(0.75,0.75,0.75),vec3(1.25,1.25,1.25),vec3(1.75,1.75,1.75),vec3(1.5,1.5,1.5));
vec3[] new_lightmap_nightvision = vec3[](vec3(0.075,0.075,0.075),vec3(3,3,3));

float MINECRAFT_LIGHT_POWER = 0.6;
float MINECRAFT_AMBIENT_LIGHT = 0.6;

vec4 minecraft_mix_light(vec3 lightDir0, vec3 lightDir1, vec3 normal, vec4 color) {
    lightDir0 = normalize(lightDir0);
    lightDir1 = normalize(lightDir1);
    float light0 = max(0.0, dot(lightDir0, normal));
    float light1 = max(0.0, dot(lightDir1, normal));
    float lightAccum = min(1.0, (light0 + light1) * MINECRAFT_LIGHT_POWER + MINECRAFT_AMBIENT_LIGHT);
    return vec4(color.rgb*lightAccum, color.a);
}

vec4 minecraft_sample_lightmap_entity(sampler2D lightMap, ivec2 uv) {
	if(uv.x>230){return vec4(1,1,1,1);}
	vec4 oldlight = texture(lightMap, vec2(0.5 / 16.0));
	
	float light = float(uv.x)/256;
	float skylight = float(uv.y)/256;
	float resultlight = clamp(min(light+skylight,1)-0.1,0.0001,1);
	if(oldlight.x > 0.8){
		float leng = 1/float(new_lightmap_nightvision.length()-1);
		int index = int(ceil(resultlight/leng));
		vec3 col = mix(new_lightmap_nightvision[index-1],new_lightmap_nightvision[index],mod(resultlight*float(new_lightmap_nightvision.length()-1),1.0001));
		return vec4(col,1);
	}
	float leng = 1/float(new_lightmap.length()-1);
	int index = int(ceil(resultlight/leng));
	vec3 col = mix(new_lightmap[index-1],new_lightmap[index],mod(resultlight*float(new_lightmap.length()-1),1.0001));
    return vec4(col,1);
}


vec4 minecraft_sample_lightmap(sampler2D lightMap, ivec2 uv) {
	vec4 oldlight = texture(lightMap, vec2(0.5 / 16.0));
	
	float light = float(uv.x)/256;
	float skylight = float(uv.y)/256;
	float resultlight = clamp(min(light+skylight,1)-0.1,0.0001,1);
	if(oldlight.x > 0.8){
		float leng = 1/float(new_lightmap_nightvision.length()-1);
		int index = int(ceil(resultlight/leng));
		vec3 col = mix(new_lightmap_nightvision[index-1],new_lightmap_nightvision[index],mod(resultlight*float(new_lightmap_nightvision.length()-1),1.0001));
		return vec4(col,1);
	}
	float leng = 1/float(new_lightmap.length()-1);
	int index = int(ceil(resultlight/leng));
	vec3 col = mix(new_lightmap[index-1],new_lightmap[index],mod(resultlight*float(new_lightmap.length()-1),1.0001));
    return vec4(col,1);
}
