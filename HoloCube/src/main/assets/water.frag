#version 300 es
precision highp float;
in vec2 uv;
out vec4 frag;
uniform sampler2D room;
uniform vec4 shape;    // centre and radii in screen pixels
uniform vec4 optics;   // time, refraction, light, motion
uniform vec4 wave;     // touch x,y, age and propagation scale
uniform vec2 screen;
uniform int detail;
uniform int count;
uniform vec3 bubbles[11];

void main() {
  vec2 pixel = uv * screen;
  vec2 q = (pixel-shape.xy)/shape.zw;
  float t = optics.x;
  // Sum surface slopes instead of differentiating a colour texture.
  vec2 slope = q * (.19 + .15*sin(dot(q,q)*8.0-1.8*t));
  slope += .095*cos(vec2(8.,6.)*q.yx+3.*q+vec2(t,-t));
  if(detail>=2) {
    slope += .044*sin(14.*q + 4.*sin(3.*q.yx-t) + t);
    slope += .024*cos(vec2(25.,19.)*q.yx+vec2(-t*1.9,t));
  }
  if(detail>=3) {
    slope += .018*sin(32.*q+7.*sin(4.*q.yx+t));
  }
  vec2 d = (pixel-wave.xy)/wave.w;
  float dist = length(d);
  float w = dist - 3.8*wave.z;
  float impulse = (1.-smoothstep(.0,.86,wave.z))*optics.w;
  slope += d/max(.01,dist)*cos(15.*w)*exp(-16.*w*w)*.51*impulse;

  float contact=0.;
  for (int i=0;i<11;i++) {
    if(i>=count) break;
    vec2 delta = (pixel-bubbles[i].xy)/max(1.,bubbles[i].z);
    float r2 = dot(delta,delta);
    if (r2<1.66) {
      float pressure = (1.-smoothstep(.0,.50,abs(r2-1.))) * smoothstep(1.,9.,bubbles[i].z);
      slope += .21*pressure*delta;
      contact = max(contact,pressure);
    }
  }

  vec3 n = normalize(vec3(slope,1.));
  vec3 incident = vec3(0.,0.,-1.);
  vec3 transmitted = refract(incident,n,1./1.333);
  vec2 offset = transmitted.xy*shape.zw/screen*optics.y;
  vec3 behind = texture(room,uv+offset).rgb;
  if(detail>=3) {
    behind.r = texture(room,uv+1.022*offset).r;
    behind.b = texture(room,uv+.978*offset).b;
  }
  vec3 ray = reflect(incident,n);
  vec3 reflected = texture(room,clamp(vec2(.5,.4) + .49*ray.xy,.002,.998)).rgb;
  float fresnel=.045+.65*pow(1.-n.z,2.);
  float rim= smoothstep(.30,1.05,length(q));
  float strip=exp(-360.*pow(abs(ray.y+.62+.14*ray.x),2.));
  float shine=pow(max(0.,dot(ray,normalize(vec3(-.43,-.51,.75)))),68.);
  vec3 light = vec3(.48,.81,1.)*(.19*strip + .14*contact)
               + vec3(.92,.86,.72)*shine*.62;
  vec3 water=mix(behind,reflected,(fresnel+.17*rim)*optics.z);
  frag=vec4(water+light*optics.z,1.);
}
