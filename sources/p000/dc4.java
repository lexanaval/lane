package p000;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dc4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5843i;

    public /* synthetic */ dc4(byte b) {
        this.f5843i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f5843i) {
            case 0:
                return EnumC0629qy.f29549j;
            case 1:
                return Long.valueOf(re2.m9258d(yy8.m12773a(kc4.f17595b)));
            case 2:
                return EnumC0218ft.Standard;
            case 3:
                return new h00(hl8.f12990a, (byte) 0);
            case 4:
                return new h00(h39.f12127a, (byte) 0);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new h00(hl8.f12990a, (byte) 0);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ov6.m8182j(c04.f3512a);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new q24((byte) 20);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return null;
            case 9:
                return new te4(3);
            case 10:
                return new mg4(0, 0);
            case 11:
                return ml1.m7224l("#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\n", ul8.m10759W(ul8.m10759W(ul8.m10759W(ul8.m10759W(ul8.m10759W(ul8.m10759W(ul8.m10759W("\nuniform float2 resolution;\nuniform float2 timing; // elapsed scene seconds, Home dissolve\nuniform float3 baseInk;\nuniform float3 bodyInk;\nuniform float3 keyInk;\nuniform float3 counterInk;\nuniform float4 optics; // opacity, flow amplitude, scattering width, grain\nuniform shader lattice;\n\nfloat2 gradientAt(float2 cell) {\n    // The hash is baked into an A8 lattice so ES 2.0 can use the same noise as AGSL.\n    float x = 4.0 * lattice.eval(cell + float2(0.5)).a - 2.0;\n    return normalize(float2(abs(x) - 1.0, abs(abs(x + 1.0) - 2.0) - 1.0));\n}\n\nfloat silk(float2 p) {\n  // Two-dimensional simplex gradient noise. Each sample visits three corners.\n  const float2 skew = float2(.3660254038, .2113248654);\n  float2 cell = floor(p + dot(p, skew.xx));\n  float2 a = p - cell + dot(cell, skew.yy);\n  float2 stepCell = a.x > a.y ? float2(1, 0) : float2(0, 1);\n  float2 b = a - stepCell + skew.y;\n  float2 c = a - 1.0 + 2.0 * skew.y;\n  float3 w = max(.5 - float3(dot(a, a), dot(b, b), dot(c, c)), 0.0);\n  w *= w;\n  return 65.0 * dot(w * w, float3(dot(a, gradientAt(cell)),\n                                dot(b, gradientAt(cell + stepCell)),\n                                dot(c, gradientAt(cell + 1.0))));\n}\n\nfloat screenGrain(float2 pixel) {\n  return fract(52.9829189 * fract(dot(pixel, float2(.06711056, .00583715)))) - .5;\n}\n\nfloat3 encodeSrgb(float3 c) {\n  return mix(12.92 * c, 1.055 * pow(max(c, float3(0)), float3(1.0 / 2.4)) - .055,\n             step(float3(.0031308), c));\n}\n\n\n// Rotate the gradient of a stream function by 90 degrees. Its divergence-free\n// velocity field turns neighbouring parcels in different directions.\nfloat2 current(float2 p, float time) {\n  const float2 k = float2(1.44, -.71), m = float2(.63, 1.88), n = float2(1.61, 1.06);\n  float a = dot(p, k) + .049 * time + .51;\n  float b = dot(p, m) - .037 * time + 1.68;\n  float c = dot(p, n) + .023 * time - 1.35;\n  float2 gradient = .30 * (k * cos(a) * sin(b) + m * sin(a) * cos(b)) + .16 * n * cos(c);\n  return float2(gradient.y, -gradient.x);\n}\n\n// Light enters a folded volume from one face. A gentle toe on the unlit\n// side and a longer scattering tail on the lit side give it thickness.\nfloat scatter(float distance, float darkWidth, float lightWidth) {\n  float falloff = distance / (optics.z * mix(darkWidth, lightWidth, smoothstep(-.16, .19, distance)));\n  return exp(-falloff * falloff);\n}\n\nhalf4 main(float2 pixel) {\n  float2 uv = pixel / resolution;\n  float aspect = resolution.x / resolution.y;\n  float shape = clamp(sqrt(aspect), .78, 1.65);\n  float2 p = (2.0 * uv - 1.0) * float2(shape, 1.0 / shape);\n  float t = 16.0 + timing.x;\n  float2 nearFlow = current(p + float2(.16, -.09), t);\n  float2 farFlow = current(.80 * p.yx + float2(-1.13, 1.91), -.68 * t).yx;\n  float2 q = p + optics.y * (.63 * nearFlow + .22 * farFlow);\n  float2 r = p + optics.y * (.68 * farFlow - .17 * current(q + float2(1.86, -.62), .73 * t));\n\n  // The large-scale density and its rotated second octave share an advected\n  // coordinate. The shallow layer samples another depth and another clock.\n  float2 deep = .86 * q + float2(4.6 + .013 * t, 1.2 - .009 * t);\n  float mass = silk(deep);\n  float softDetail = silk(float2(1.43*deep.x - 1.14*deep.y, 1.14*deep.x + 1.43*deep.y) + float2(3.4, -.012 * t));\n  float density = .78 * mass + .22 * softDetail;\n  float shallow = silk(.98 * r + float2(-1.7 - .011 * t, 7.4 + .016 * t));\n\n  // Look across a stratified layer, sampling incoming light a short distance\n  // upstream. Only the lit material carries this internal relief.\n  float2 strata = float2(1.12 * q.x - .48 * r.y + .32 * shallow,\n                     2.28 * r.y + .87 * q.x + .61 * density - .39 * farFlow.x);\n  strata += float2(2.04 + .022 * t, -4.87 - .031 * t);\n  float nearMass = silk(strata);\n  float upstream = silk(strata + float2(.19 + .11 * nearFlow.y, -.38));\n  float facing = smoothstep(-.50, .47, nearMass - .81 * upstream);\n  float depthShade = .48 + .55 * facing;\n\n  // Back to front: a long, shallower counterlight behind a more opaque fold.\n  // Their creases shear in different directions; neither is a point source.\n  float farSide = r.y + .25 - .48 * r.x + .29 * sin(1.58 * r.x + shallow)\n                  + .28 * shallow + .10 * density + .14 * nearMass;\n  float farLight = scatter(farSide, .58, .27)\n     * smoothstep(-.91, .78, r.x + .23 * shallow)\n     * (.70 + .17 * shallow + .10 * density) * depthShade;\n  float lip = q.x + .60 + .45 * q.y + .28 * sin(2.45 * q.y - .40 + .56 * mass)\n              + .23 * density - .12 * upstream;\n  float key = scatter(lip, .34 + .08 * shallow, .67 + .13 * mass)\n     * (.75 + .16 * density - .14 * shallow) * (.57 + .48 * (1.0 - facing))\n     * (1.0 - .28 * smoothstep(-.06, 1.08, p.y + .30 * density));\n\n  // A nearer translucent body hides and reveals broad parts of both lights.\n  float face = .82 * q.y - .39 * q.x + .28 * sin(2.22 * q.x - .20 * q.y)\n               + .38 * density - .13;\n  float occlusion = smoothstep(-.35, .55, face);\n  float deepLight = smoothstep(-.85, .70, -.30 * r.y + .40 * shallow + .42 * density);\n  float3 color = mix(baseInk, bodyInk, .16 + .56 * deepLight * deepLight);\n  // Diffuse light catches opposite sides of the material even between the narrow bright folds.\n  float across = r.x + .24 * shallow - .12 * density;\n  float counterFill = .31 * smoothstep(-.32, .78, across);\n  float keyFill = .21 * (1.0 - smoothstep(-.78, .14, across));\n  color = mix(color, counterInk, clamp(counterFill + farLight * (1.02 - .27 * occlusion), 0.0, .92));\n  color = mix(color, keyInk, clamp(keyFill + key * (1.09 - .44 * occlusion), 0.0, .93));\n\n  // Light transmitted through the crossing fold is picked up by suspended\n  // material on the near side. It varies along the fold as well as across it.\n  float crossing = r.y - .20 * q.x + .02 + .36 * sin(2.04 * q.x - .43 * r.y)\n                   + .27 * density - .18 * shallow + .16 * nearMass;\n  float transmitted = scatter(crossing, .21 + .06 * mass, .43 + .09 * shallow)\n                      * (1.0 - smoothstep(-.63, .90, q.x + .23 * mass))\n                      * (.28 + .16 * smoothstep(-.49, .50, density - shallow));\n  float3 transmittedInk = mix(keyInk, counterInk, .16 + .31 * smoothstep(-.40, .46, shallow));\n  color = mix(color, transmittedInk, transmitted);\n\n  float2 outside = max(max(float2(.36, .69) - uv, uv - float2(.64, .88)), 0.0);\n  float2 shortest = resolution / min(resolution.x, resolution.y);\n  float shelter = smoothstep(0.0, 1.0, length(outside * shortest / float2(.27, .19)));\n  float lower = 1.0 - .22 * smoothstep(.60, 1.04, uv.y);\n  float2 edge = uv * 2.0 - 1.0;\n  float vignette = 1.0 - .61 * smoothstep(.50, 1.93, dot(edge, edge));\n  color = mix(baseInk, color, mix(.14, 1.0, shelter) * lower * vignette);\n  // Keep the upper field intact. Only the Home tail dissolves into the host theme.\n  float dissolveY = uv.y + .035 * density * uv.y * (1.0 - uv.y);\n  float f = clamp((dissolveY - mix(.54, .24, timing.y)) / (mix(.99, .89, timing.y) - mix(.54, .24, timing.y)), 0.0, 1.0);\n  float mask = 1.0 - f*f*f*(f*(f*6.0-15.0)+10.0);\n  float alpha = clamp(mask * optics.x, 0.0, 1.0);\n  float grit = screenGrain(float2(pixel.x, resolution.y - pixel.y)) * optics.w / 255.0;\n  return half4(clamp(encodeSrgb(max(color * max(1.0, optics.x),float3(0))) + grit, 0.0, 1.0) * alpha, alpha);\n}\n", "half4", "vec4"), "float4", "vec4"), "float3", "vec3"), "float2", "vec2"), "uniform shader lattice;", "uniform sampler2D lattice;"), "lattice.eval(cell + vec2(0.5))", "texture2D(lattice, (cell + vec2(0.5)) / 128.0)"), "vec4 main(vec2 pixel)", "vec4 atmosphere(vec2 pixel)"), "\nvoid main(){ gl_FragColor = atmosphere(vec2(gl_FragCoord.x, resolution.y-gl_FragCoord.y)); }");
            case 12:
                return new h00(hl8.f12990a, (byte) 0);
            case 13:
                return new h00(h39.f12127a, (byte) 0);
            case 14:
                return new h00(hl8.f12990a, (byte) 0);
            case 15:
                return lk4.Companion.serializer();
            case 16:
                lk4[] lk4VarArrValues = lk4.values();
                lk4VarArrValues.getClass();
                return new dq2("com.skiy.lane.data.model.LibraryCollectionKind", lk4VarArrValues);
            case 17:
                return fm4.Companion.serializer();
            case 18:
                return new h00(sl4.f32513a, (byte) 0);
            case 19:
                return fm4.Companion.serializer();
            case 20:
                return l14.m6466n("com.skiy.lane.data.model.LibraryPinKind", fm4.values(), new String[]{"album", "artist", "playlist"}, new Annotation[][]{null, null, null});
            case 21:
                return i15.m4847q(Boolean.FALSE);
            case 22:
                return i15.m4847q("");
            case 23:
                return new hy5(tk4.All.ordinal());
            case 24:
                return i15.m4847q(Boolean.FALSE);
            case 25:
                return new h00(cq4.f4948a, (byte) 0);
            case 26:
                return new dq2("com.skiy.lane.ui.navigation.ListeningHistoryRoute", oq4.INSTANCE, new Annotation[0]);
            case 27:
                return i15.m4847q(wn2.f38991i);
            case 28:
                return null;
            default:
                return b80.f2236a;
        }
    }
}
