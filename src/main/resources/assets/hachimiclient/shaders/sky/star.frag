#version 330 core

in vec3 skyDirection;
uniform float u_Time;
uniform int u_Style;
out vec4 fragColor;

float hash13(vec3 p) {
    p = fract(p * 0.1031);
    p += dot(p, p.zyx + 31.32);
    return fract((p.x + p.y) * p.z);
}

vec3 hash33(vec3 p) {
    p = fract(p * vec3(0.1031, 0.1030, 0.0973));
    p += dot(p, p.yxz + 33.33);
    return fract((p.xxy + p.yxx) * p.zyx) * 2.0 - 1.0;
}

float noise3D(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    vec3 u = f * f * (3.0 - 2.0 * f);

    return mix(mix(mix(dot(hash33(i + vec3(0,0,0)), f - vec3(0,0,0)),
                       dot(hash33(i + vec3(1,0,0)), f - vec3(1,0,0)), u.x),
                   mix(dot(hash33(i + vec3(0,1,0)), f - vec3(0,1,0)),
                       dot(hash33(i + vec3(1,1,0)), f - vec3(1,1,0)), u.x), u.y),
               mix(mix(dot(hash33(i + vec3(0,0,1)), f - vec3(0,0,1)),
                       dot(hash33(i + vec3(1,0,1)), f - vec3(1,0,1)), u.x),
                   mix(dot(hash33(i + vec3(0,1,1)), f - vec3(0,1,1)),
                       dot(hash33(i + vec3(1,1,1)), f - vec3(1,1,1)), u.x), u.y), u.z);
}

vec4 gradientDot4(vec4 x, vec4 y, float z, vec4 dx, vec4 dy, float dz) {
    vec4 h = vec4(dot(vec3(x.x, y.x, z), vec3(y.x, x.x, z) + 33.33),
                  dot(vec3(x.y, y.y, z), vec3(y.y, x.y, z) + 33.33),
                  dot(vec3(x.z, y.z, z), vec3(y.z, x.z, z) + 33.33),
                  dot(vec3(x.w, y.w, z), vec3(y.w, x.w, z) + 33.33));
    x += h;
    y += h;
    vec4 zz = z + h;
    vec4 gx = fract((x + y) * zz) * 2.0 - 1.0;
    vec4 gy = fract((x + x) * y) * 2.0 - 1.0;
    vec4 gz = fract((y + x) * x) * 2.0 - 1.0;
    return vec4(dot(vec3(gx.x, gy.x, gz.x), vec3(dx.x, dy.x, dz)),
                dot(vec3(gx.y, gy.y, gz.y), vec3(dx.y, dy.y, dz)),
                dot(vec3(gx.z, gy.z, gz.z), vec3(dx.z, dy.z, dz)),
                dot(vec3(gx.w, gy.w, gz.w), vec3(dx.w, dy.w, dz)));
}

float noise3DFast(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    vec3 u = f * f * (3.0 - 2.0 * f);
    vec3 lo = fract(i * vec3(0.1031, 0.1030, 0.0973));
    vec3 hi = fract((i + 1.0) * vec3(0.1031, 0.1030, 0.0973));
    vec4 x = vec4(lo.x, hi.x, lo.x, hi.x);
    vec4 y = vec4(lo.y, lo.y, hi.y, hi.y);
    vec4 dx = vec4(f.x, f.x - 1.0, f.x, f.x - 1.0);
    vec4 dy = vec4(f.y, f.y, f.y - 1.0, f.y - 1.0);
    vec4 low = gradientDot4(x, y, lo.z, dx, dy, f.z);
    vec4 high = gradientDot4(x, y, hi.z, dx, dy, f.z - 1.0);
    return mix(mix(mix(low.x, low.y, u.x), mix(low.z, low.w, u.x), u.y),
               mix(mix(high.x, high.y, u.x), mix(high.z, high.w, u.x), u.y), u.z);
}

float fbm3D(vec3 p) {
    float v = 0.0;
    float a = 0.55;
    mat3 rot = mat3(
        0.80,  0.60,  0.00,
       -0.60,  0.70,  0.30,
        0.18, -0.36,  0.92
    );
    for (int i = 0; i < 4; i++) {
        v += a * noise3DFast(p);
        p = rot * p * 2.05;
        a *= 0.48;
    }
    return v;
}

vec3 rotateAxis(vec3 p, vec3 axis, float angle) {
    return mix(dot(axis, p) * axis, p, cos(angle)) + cross(axis, p) * sin(angle);
}

float starField(vec3 dir, float scale, float size, float brightness, float seedOffset, float t) {
    vec3 p = dir * scale;
    vec3 cellId = floor(p) + seedOffset;
    vec3 f = fract(p) - 0.5;

    float seed = hash13(cellId);
    if (seed <= 0.65) return 0.0;
    vec3 jitter = hash33(cellId) * 0.45;
    float dist = length(f - jitter);

    float core = (1.0 - smoothstep(size * 0.12, size, dist));
    float halo = exp(-dist * (7.0 / size)) * 0.25;

    float present = smoothstep(0.65, 0.98, seed);
    float twinkle = 0.75 + 0.25 * sin(t * 2.4 + seed * 628.0);

    return (core + halo) * present * brightness * twinkle;
}

float shootingStar(vec3 dir, float periodSec, float seed, float t) {
    float cycle = floor(t / periodSec + seed * 19.3);
    float localSec = mod(t + seed * 73.1, periodSec);

    float spawnChance = hash13(vec3(cycle, seed, 87.12));
    if (spawnChance < 0.55) return 0.0;

    float lifeSec = 0.75;
    if (localSec > lifeSec) return 0.0;

    float progress = localSec / lifeSec;

    vec3 startPos = normalize(hash33(vec3(cycle * 13.5, seed, 23.4)) * vec3(1.0, 0.5, 1.0) + vec3(0.0, 0.6, 0.0));
    vec3 shootDir = normalize(hash33(vec3(cycle * 7.1, seed * 3.3, 59.8)) - vec3(0.0, 0.4, 0.0));

    float speed = 0.7;
    vec3 head = normalize(startPos + shootDir * (progress * speed));
    vec3 tail = normalize(startPos + shootDir * (max(0.0, progress - 0.28) * speed));

    vec3 v = head - tail;
    float vLen = length(v);
    vec3 u = v / max(vLen, 0.001);
    float proj = clamp(dot(dir - tail, u), 0.0, vLen);
    vec3 closest = tail + u * proj;
    float dist = length(dir - closest);

    float trailFade = pow(proj / max(vLen, 0.001), 3.0);
    float glow = (1.0 - smoothstep(0.0003, 0.007, dist)) * trailFade;
    float lifeFade = smoothstep(0.0, 0.15, progress) * (1.0 - smoothstep(0.7, 1.0, progress));

    return glow * lifeFade * 8.0;
}

vec3 renderMoon(vec3 dir, vec3 moonDir) {
    float dist = length(dir - moonDir);
    float moonRadius = 0.038;

    float moonMask = (1.0 - smoothstep(moonRadius - 0.002, moonRadius, dist));
    vec3 sunOffset = normalize(moonDir + vec3(0.035, 0.015, 0.0));
    float phase = smoothstep(0.0, 0.035, length(dir - sunOffset) - moonRadius * 0.95);
    vec3 moonBody = vec3(1.0, 0.98, 0.95) * moonMask * phase * 2.5;

    float halo = exp(-dist * 22.0) * 0.8 + exp(-dist * 4.5) * 0.25;
    vec3 moonHalo = vec3(0.45, 0.65, 0.95) * halo;

    return moonBody + moonHalo;
}

vec3 renderGalaxyMode(vec3 dir, float t) {
    float timeSlow = t * 0.008;
    float flowTime = t * 0.08;

    vec3 zenithColor = vec3(0.006, 0.015, 0.045);
    vec3 horizonBlue = vec3(0.02, 0.06, 0.18);
    vec3 baseSky = mix(horizonBlue, zenithColor, smoothstep(0.0, 0.7, max(dir.y, 0.0)));

    vec3 warmDuskDir = normalize(vec3(0.75, 0.05, 0.4));
    float warmHorizonFactor = exp(-max(dir.y + 0.08, 0.0) * 7.0) * pow(max(0.0, dot(dir, warmDuskDir)), 2.0);
    vec3 warmHorizon = vec3(1.0, 0.42, 0.15) * warmHorizonFactor * 1.5;
    vec3 magentaHaze = vec3(0.5, 0.15, 0.35) * exp(-max(dir.y + 0.05, 0.0) * 6.0) * 0.4;

    vec3 galaxyPlaneNormal = normalize(vec3(-0.45, 0.78, 0.42));
    vec3 gDir = rotateAxis(dir, normalize(vec3(0.1, 1.0, 0.2)), timeSlow);
    float distToBand = abs(dot(gDir, galaxyPlaneNormal));

    float bandCore = exp(-pow(distToBand / 0.09, 2.0));
    float bandWide = exp(-pow(distToBand / 0.24, 2.0));

    vec3 flowCoord = gDir * 4.5 + vec3(flowTime * 0.25, flowTime * 0.12, -flowTime * 0.18);
    float structure1 = fbm3D(flowCoord);
    float structure2 = fbm3D(flowCoord * 2.2 + 8.1);
    float milkyWayStructure = structure1 * 0.65 + structure2 * 0.35;

    float darkDust = smoothstep(0.05, 0.55, fbm3D(gDir * 3.8 + vec3(12.0, 4.0, 1.0)));

    float milkyDensity = (bandCore * 1.2 + bandWide * 0.6) * (0.6 + 0.8 * milkyWayStructure);
    milkyDensity = max(0.0, milkyDensity - darkDust * bandCore * 0.75);

    vec3 colCore    = vec3(1.0, 0.92, 0.95);
    vec3 colMagenta = vec3(0.85, 0.32, 0.68);
    vec3 colDeepBlue= vec3(0.15, 0.45, 0.95);

    vec3 galaxyColor = mix(colDeepBlue, colMagenta, smoothstep(0.2, 0.8, bandCore));
    galaxyColor = mix(galaxyColor, colCore, smoothstep(0.6, 1.2, bandCore * milkyDensity));
    galaxyColor *= milkyDensity * 2.2;

    float microStars1 = starField(dir, 380.0, 0.12, 1.1, 19.0, t) * bandWide;
    float microStars2 = starField(dir, 620.0, 0.10, 0.8, 93.0, t) * bandCore;
    vec3 starDust = vec3(0.9, 0.85, 1.0) * (microStars1 + microStars2 * 1.5) * 1.8;

    float brightStars = starField(dir, 65.0, 0.26, 2.2, 0.0, t);
    float midStars    = starField(dir, 140.0, 0.18, 1.4, 71.0, t);
    float faintStars  = starField(dir, 260.0, 0.13, 0.9, 213.0, t);

    vec3 starColor = mix(vec3(0.75, 0.88, 1.0), vec3(1.0, 0.78, 0.5), hash13(dir * 18.0));
    starColor *= (brightStars + midStars + faintStars);

    vec3 moonDir = normalize(vec3(-0.45, 0.65, -0.6));
    vec3 moon = renderMoon(dir, moonDir);

    float starStreaks = shootingStar(dir, 7.5, 12.34, t) +
                    shootingStar(dir, 11.0, 87.65, t);
    vec3 starStreakColor = vec3(0.9, 0.95, 1.0) * starStreaks;

    return baseSky + warmHorizon + magentaHaze + galaxyColor + starDust + starColor + moon + starStreakColor;
}

vec3 renderNebulaMode(vec3 dir, float t) {
    float rotTime = t * 0.015;
    float flow = t * 0.05;
    vec3 deepCosmos = mix(vec3(0.002, 0.004, 0.012), vec3(0.015, 0.008, 0.035), smoothstep(-0.2, 0.8, dir.y));
    vec3 nDir = rotateAxis(dir, normalize(vec3(0.2, 0.9, -0.3)), rotTime);
    vec3 p = nDir * 2.2;
    vec3 q = vec3(fbm3D(p + vec3(flow * 0.2, flow * 0.1, 0.0)),
                  fbm3D(p + vec3(4.3, flow * 0.15, -flow * 0.1)),
                  fbm3D(p + vec3(-2.1, 3.7, flow * 0.2)));

    vec3 r = vec3(fbm3D(p + 2.5 * q + vec3(1.7, -9.2, flow * 0.1)),
                  fbm3D(p + 2.5 * q + vec3(8.3, 2.8, -flow * 0.15)),
                  fbm3D(p + 2.5 * q + vec3(-3.2, 1.5, flow * 0.08)));

    float nebulaDensity = fbm3D(p + 3.0 * r);
    nebulaDensity = smoothstep(0.15, 0.85, nebulaDensity);
    vec3 colCyan    = vec3(0.05, 0.85, 1.25);
    vec3 colMagenta = vec3(1.15, 0.18, 0.85);
    vec3 colViolet  = vec3(0.35, 0.08, 0.65);
    vec3 colCore    = vec3(1.30, 1.15, 0.95);

    vec3 nebulaColor = mix(colViolet, colMagenta, smoothstep(0.2, 0.6, nebulaDensity));
    nebulaColor = mix(nebulaColor, colCyan, smoothstep(0.4, 0.9, q.x + r.y * 0.5));
    nebulaColor = mix(nebulaColor, colCore, pow(nebulaDensity, 3.0));
    nebulaColor *= nebulaDensity * 2.4;
    vec3 corePos = normalize(vec3(0.3, 0.65, -0.65));
    float distCore = length(dir - corePos);
    vec3 dCore = abs(dir - corePos);
    float spikes = max(exp(-abs(dCore.x) * 350.0) * exp(-abs(dCore.y) * 25.0),
                       exp(-abs(dCore.y) * 350.0) * exp(-abs(dCore.x) * 25.0));
    float pulsar = exp(-distCore * 6.0) * 1.8 + exp(-distCore * 18.0) * 3.0 + spikes * 2.5;
    vec3 coreLight = vec3(1.1, 0.95, 0.8) * pulsar;
    float stars = starField(dir, 70.0, 0.24, 2.2, 33.0, t) +
                  starField(dir, 150.0, 0.18, 1.4, 91.0, t) +
                  starField(dir, 300.0, 0.12, 0.8, 182.0, t);
    vec3 starTint = mix(vec3(0.6, 0.9, 1.2), vec3(1.2, 0.85, 0.5), hash13(dir * 14.0));
    vec3 starLayer = starTint * stars * (0.8 + 0.8 * nebulaDensity);
    float starStreaks = shootingStar(dir, 6.0, 44.1, t);

    return deepCosmos + nebulaColor + coreLight + starLayer + vec3(0.8, 1.0, 1.2) * starStreaks;
}

vec3 renderEclipseMode(vec3 dir, float t) {
    float coronaTime = t * 0.12;
    vec3 deepVoid = mix(vec3(0.001, 0.002, 0.008), vec3(0.012, 0.015, 0.035), smoothstep(-0.2, 0.8, dir.y));
    vec3 sunCenter = normalize(vec3(0.0, 0.45, -0.89));
    float distToSun = length(dir - sunCenter);
    float moonRadius = 0.065;
    float eclipseMask = smoothstep(moonRadius - 0.0015, moonRadius + 0.002, distToSun);
    vec3 diff = dir - sunCenter;
    float angle = atan(diff.y, diff.x);
    float rayNoise = noise3D(vec3(cos(angle * 6.0) * 1.5, sin(angle * 6.0) * 1.5, coronaTime * 0.3));
    float rayFine  = noise3D(vec3(cos(angle * 18.0) * 3.0, sin(angle * 18.0) * 3.0, coronaTime * 0.6));
    float coronaRays = 0.6 + 0.25 * rayNoise + 0.15 * rayFine;
    float innerGlow = exp(-max(0.0, distToSun - moonRadius) * 22.0) * 2.8;
    float outerStreams = exp(-max(0.0, distToSun - moonRadius) * 4.5) * 1.2 * coronaRays;
    float wideHaze = exp(-distToSun * 1.8) * 0.4;
    float prominenceNoise = noise3D(vec3(cos(angle * 12.0) * 4.0, sin(angle * 12.0) * 4.0, coronaTime * 0.8));
    float prominence = exp(-abs(distToSun - moonRadius * 1.02) * 280.0) * prominenceNoise * 4.0;
    vec3 colProminence = vec3(1.5, 0.15, 0.08) * prominence;
    vec3 colCoronaInner = vec3(1.3, 1.2, 1.0);
    vec3 colCoronaOuter = vec3(1.1, 0.75, 0.35);
    vec3 coronaColor = (colCoronaInner * innerGlow + colCoronaOuter * outerStreams + vec3(0.2, 0.4, 0.8) * wideHaze);
    vec3 blackSun = (coronaColor + colProminence) * eclipseMask;
    float stars = starField(dir, 75.0, 0.22, 2.0, 19.0, t) +
                  starField(dir, 180.0, 0.15, 1.2, 97.0, t);
    vec3 starLayer = vec3(0.85, 0.95, 1.1) * stars * (0.3 + 0.7 * smoothstep(0.1, 0.5, distToSun));
    float starStreaks = shootingStar(dir, 5.0, 21.5, t) +
                    shootingStar(dir, 8.5, 63.8, t);
    vec3 starStreakColor = vec3(1.2, 0.95, 0.6) * starStreaks;

    return deepVoid + blackSun + starLayer + starStreakColor;
}

vec3 ACESFilm(vec3 x) {
    float a = 2.51;
    float b = 0.03;
    float c = 2.43;
    float d = 0.59;
    float e = 0.14;
    return clamp((x * (a * x + b)) / (x * (c * x + d) + e), 0.0, 1.0);
}

void main() {
    vec3 dir = normalize(skyDirection);
    int mode = u_Style;
    float t = u_Time;

    vec3 col;
    if (mode == 1) {
        col = renderNebulaMode(dir, t);
    } else if (mode == 2) {
        col = renderEclipseMode(dir, t);
    } else {
        col = renderGalaxyMode(dir, t);
    }

    col = ACESFilm(col * 1.22);
    fragColor = vec4(col, 1.0);
}
