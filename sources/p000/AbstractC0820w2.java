package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.graphics.text.LineBreakConfig;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.StaticLayout;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.window.OnBackInvokedDispatcher;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: w2 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0820w2 {
    /* JADX INFO: renamed from: a */
    public static final void m11241a(ob5 ob5Var, final v80 v80Var, y80 y80Var, final long j, k93 k93Var, int i) {
        int i2;
        y80 y80Var2;
        k93Var.m6067d0(363341012);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(v80Var) : k93Var.m6074h(v80Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            y80Var2 = y80Var;
            i2 |= k93Var.m6070f(y80Var2) ? 256 : 128;
        } else {
            y80Var2 = y80Var;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6068e(j) ? 2048 : 1024;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            Object obj2 = objM6051Q;
            if (objM6051Q == obj) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(128, 128, Bitmap.Config.ALPHA_8);
                bitmapCreateBitmap.getClass();
                bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap((byte[]) ea8.f7392a.getValue()));
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmapCreateBitmap, tileMode, tileMode);
                bitmapShader.setFilterMode(1);
                RuntimeShader runtimeShader = new RuntimeShader("\nuniform float2 resolution;\nuniform float2 timing; // elapsed scene seconds, Home dissolve\nuniform float3 baseInk;\nuniform float3 bodyInk;\nuniform float3 keyInk;\nuniform float3 counterInk;\nuniform float4 optics; // opacity, flow amplitude, scattering width, grain\nuniform shader lattice;\n\nfloat2 gradientAt(float2 cell) {\n    // The hash is baked into an A8 lattice so ES 2.0 can use the same noise as AGSL.\n    float x = 4.0 * lattice.eval(cell + float2(0.5)).a - 2.0;\n    return normalize(float2(abs(x) - 1.0, abs(abs(x + 1.0) - 2.0) - 1.0));\n}\n\nfloat silk(float2 p) {\n  // Two-dimensional simplex gradient noise. Each sample visits three corners.\n  const float2 skew = float2(.3660254038, .2113248654);\n  float2 cell = floor(p + dot(p, skew.xx));\n  float2 a = p - cell + dot(cell, skew.yy);\n  float2 stepCell = a.x > a.y ? float2(1, 0) : float2(0, 1);\n  float2 b = a - stepCell + skew.y;\n  float2 c = a - 1.0 + 2.0 * skew.y;\n  float3 w = max(.5 - float3(dot(a, a), dot(b, b), dot(c, c)), 0.0);\n  w *= w;\n  return 65.0 * dot(w * w, float3(dot(a, gradientAt(cell)),\n                                dot(b, gradientAt(cell + stepCell)),\n                                dot(c, gradientAt(cell + 1.0))));\n}\n\nfloat screenGrain(float2 pixel) {\n  return fract(52.9829189 * fract(dot(pixel, float2(.06711056, .00583715)))) - .5;\n}\n\nfloat3 encodeSrgb(float3 c) {\n  return mix(12.92 * c, 1.055 * pow(max(c, float3(0)), float3(1.0 / 2.4)) - .055,\n             step(float3(.0031308), c));\n}\n\n\n// Rotate the gradient of a stream function by 90 degrees. Its divergence-free\n// velocity field turns neighbouring parcels in different directions.\nfloat2 current(float2 p, float time) {\n  const float2 k = float2(1.44, -.71), m = float2(.63, 1.88), n = float2(1.61, 1.06);\n  float a = dot(p, k) + .049 * time + .51;\n  float b = dot(p, m) - .037 * time + 1.68;\n  float c = dot(p, n) + .023 * time - 1.35;\n  float2 gradient = .30 * (k * cos(a) * sin(b) + m * sin(a) * cos(b)) + .16 * n * cos(c);\n  return float2(gradient.y, -gradient.x);\n}\n\n// Light enters a folded volume from one face. A gentle toe on the unlit\n// side and a longer scattering tail on the lit side give it thickness.\nfloat scatter(float distance, float darkWidth, float lightWidth) {\n  float falloff = distance / (optics.z * mix(darkWidth, lightWidth, smoothstep(-.16, .19, distance)));\n  return exp(-falloff * falloff);\n}\n\nhalf4 main(float2 pixel) {\n  float2 uv = pixel / resolution;\n  float aspect = resolution.x / resolution.y;\n  float shape = clamp(sqrt(aspect), .78, 1.65);\n  float2 p = (2.0 * uv - 1.0) * float2(shape, 1.0 / shape);\n  float t = 16.0 + timing.x;\n  float2 nearFlow = current(p + float2(.16, -.09), t);\n  float2 farFlow = current(.80 * p.yx + float2(-1.13, 1.91), -.68 * t).yx;\n  float2 q = p + optics.y * (.63 * nearFlow + .22 * farFlow);\n  float2 r = p + optics.y * (.68 * farFlow - .17 * current(q + float2(1.86, -.62), .73 * t));\n\n  // The large-scale density and its rotated second octave share an advected\n  // coordinate. The shallow layer samples another depth and another clock.\n  float2 deep = .86 * q + float2(4.6 + .013 * t, 1.2 - .009 * t);\n  float mass = silk(deep);\n  float softDetail = silk(float2(1.43*deep.x - 1.14*deep.y, 1.14*deep.x + 1.43*deep.y) + float2(3.4, -.012 * t));\n  float density = .78 * mass + .22 * softDetail;\n  float shallow = silk(.98 * r + float2(-1.7 - .011 * t, 7.4 + .016 * t));\n\n  // Look across a stratified layer, sampling incoming light a short distance\n  // upstream. Only the lit material carries this internal relief.\n  float2 strata = float2(1.12 * q.x - .48 * r.y + .32 * shallow,\n                     2.28 * r.y + .87 * q.x + .61 * density - .39 * farFlow.x);\n  strata += float2(2.04 + .022 * t, -4.87 - .031 * t);\n  float nearMass = silk(strata);\n  float upstream = silk(strata + float2(.19 + .11 * nearFlow.y, -.38));\n  float facing = smoothstep(-.50, .47, nearMass - .81 * upstream);\n  float depthShade = .48 + .55 * facing;\n\n  // Back to front: a long, shallower counterlight behind a more opaque fold.\n  // Their creases shear in different directions; neither is a point source.\n  float farSide = r.y + .25 - .48 * r.x + .29 * sin(1.58 * r.x + shallow)\n                  + .28 * shallow + .10 * density + .14 * nearMass;\n  float farLight = scatter(farSide, .58, .27)\n     * smoothstep(-.91, .78, r.x + .23 * shallow)\n     * (.70 + .17 * shallow + .10 * density) * depthShade;\n  float lip = q.x + .60 + .45 * q.y + .28 * sin(2.45 * q.y - .40 + .56 * mass)\n              + .23 * density - .12 * upstream;\n  float key = scatter(lip, .34 + .08 * shallow, .67 + .13 * mass)\n     * (.75 + .16 * density - .14 * shallow) * (.57 + .48 * (1.0 - facing))\n     * (1.0 - .28 * smoothstep(-.06, 1.08, p.y + .30 * density));\n\n  // A nearer translucent body hides and reveals broad parts of both lights.\n  float face = .82 * q.y - .39 * q.x + .28 * sin(2.22 * q.x - .20 * q.y)\n               + .38 * density - .13;\n  float occlusion = smoothstep(-.35, .55, face);\n  float deepLight = smoothstep(-.85, .70, -.30 * r.y + .40 * shallow + .42 * density);\n  float3 color = mix(baseInk, bodyInk, .16 + .56 * deepLight * deepLight);\n  // Diffuse light catches opposite sides of the material even between the narrow bright folds.\n  float across = r.x + .24 * shallow - .12 * density;\n  float counterFill = .31 * smoothstep(-.32, .78, across);\n  float keyFill = .21 * (1.0 - smoothstep(-.78, .14, across));\n  color = mix(color, counterInk, clamp(counterFill + farLight * (1.02 - .27 * occlusion), 0.0, .92));\n  color = mix(color, keyInk, clamp(keyFill + key * (1.09 - .44 * occlusion), 0.0, .93));\n\n  // Light transmitted through the crossing fold is picked up by suspended\n  // material on the near side. It varies along the fold as well as across it.\n  float crossing = r.y - .20 * q.x + .02 + .36 * sin(2.04 * q.x - .43 * r.y)\n                   + .27 * density - .18 * shallow + .16 * nearMass;\n  float transmitted = scatter(crossing, .21 + .06 * mass, .43 + .09 * shallow)\n                      * (1.0 - smoothstep(-.63, .90, q.x + .23 * mass))\n                      * (.28 + .16 * smoothstep(-.49, .50, density - shallow));\n  float3 transmittedInk = mix(keyInk, counterInk, .16 + .31 * smoothstep(-.40, .46, shallow));\n  color = mix(color, transmittedInk, transmitted);\n\n  float2 outside = max(max(float2(.36, .69) - uv, uv - float2(.64, .88)), 0.0);\n  float2 shortest = resolution / min(resolution.x, resolution.y);\n  float shelter = smoothstep(0.0, 1.0, length(outside * shortest / float2(.27, .19)));\n  float lower = 1.0 - .22 * smoothstep(.60, 1.04, uv.y);\n  float2 edge = uv * 2.0 - 1.0;\n  float vignette = 1.0 - .61 * smoothstep(.50, 1.93, dot(edge, edge));\n  color = mix(baseInk, color, mix(.14, 1.0, shelter) * lower * vignette);\n  // Keep the upper field intact. Only the Home tail dissolves into the host theme.\n  float dissolveY = uv.y + .035 * density * uv.y * (1.0 - uv.y);\n  float f = clamp((dissolveY - mix(.54, .24, timing.y)) / (mix(.99, .89, timing.y) - mix(.54, .24, timing.y)), 0.0, 1.0);\n  float mask = 1.0 - f*f*f*(f*(f*6.0-15.0)+10.0);\n  float alpha = clamp(mask * optics.x, 0.0, 1.0);\n  float grit = screenGrain(float2(pixel.x, resolution.y - pixel.y)) * optics.w / 255.0;\n  return half4(clamp(encodeSrgb(max(color * max(1.0, optics.x),float3(0))) + grit, 0.0, 1.0) * alpha, alpha);\n}\n");
                runtimeShader.setInputBuffer("lattice", bitmapShader);
                k93Var.m6083l0(runtimeShader);
                obj2 = runtimeShader;
            }
            final RuntimeShader runtimeShader2 = (RuntimeShader) obj2;
            boolean zM6070f = k93Var.m6070f(runtimeShader2);
            Object objM6051Q2 = k93Var.m6051Q();
            Object obj3 = objM6051Q2;
            if (zM6070f || objM6051Q2 == obj) {
                Paint paint = new Paint();
                paint.setShader(runtimeShader2);
                k93Var.m6083l0(paint);
                obj3 = paint;
            }
            final Paint paint2 = (Paint) obj3;
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = new j33();
                k93Var.m6083l0(objM6051Q3);
            }
            final j33 j33Var = (j33) objM6051Q3;
            boolean zM6074h = ((i3 & 112) == 32 || ((i3 & 64) != 0 && k93Var.m6074h(v80Var))) | k93Var.m6074h(j33Var) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | k93Var.m6074h(runtimeShader2) | k93Var.m6074h(paint2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj) {
                final y80 y80Var3 = y80Var2;
                Object obj4 = new y73() { // from class: c90
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj5) {
                        RuntimeShader runtimeShader3 = runtimeShader2;
                        md2 md2Var = (md2) obj5;
                        md2Var.getClass();
                        v80 v80Var2 = v80Var;
                        v80Var2.f36736a.m4727h();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                        j33 j33Var2 = j33Var;
                        j33Var2.m5500a(fIntBitsToFloat, fIntBitsToFloat2, v80Var2, y80Var3, j);
                        float[] fArr = j33Var2.f15639a;
                        int i4 = 0;
                        int i5 = 0;
                        while (i5 < 7) {
                            int i6 = r00.f29658s[i5];
                            int i7 = i4 + i6;
                            boolean z = false;
                            for (int i8 = i4; i8 < i7; i8++) {
                                float[] fArr2 = j33Var2.f15640b;
                                float f = fArr2[i8];
                                float f2 = fArr[i8];
                                if (f != f2) {
                                    fArr2[i8] = f2;
                                    z = true;
                                }
                            }
                            if (z) {
                                String str = r00.f29657r[i5];
                                if (i6 == 2) {
                                    runtimeShader3.setFloatUniform(str, fArr[i4], fArr[i4 + 1]);
                                } else if (i6 == 3) {
                                    runtimeShader3.setFloatUniform(str, fArr[i4], fArr[i4 + 1], fArr[i4 + 2]);
                                } else if (i6 == 4) {
                                    runtimeShader3.setFloatUniform(str, fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3]);
                                }
                            }
                            i5++;
                            i4 = i7;
                        }
                        AbstractC0762ui.m10714b(md2Var.mo194y0().m7923v()).drawRect(0.0f, 0.0f, Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)), Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)), paint2);
                        return dc9.f5870a;
                    }
                };
                k93Var.m6083l0(obj4);
                objM6051Q4 = obj4;
            }
            z14.m12803a(ob5Var, (y73) objM6051Q4, k93Var, i3 & 14);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new b90(ob5Var, v80Var, y80Var, j, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11242b(ob5 ob5Var, v80 v80Var, y80 y80Var, long j, k93 k93Var, int i) {
        int i2;
        ob5Var.getClass();
        v80Var.getClass();
        k93Var.m6067d0(755950766);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(v80Var) : k93Var.m6074h(v80Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(y80Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6068e(j) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            ob5 ob5VarM6477y = l14.m6477y(ob5Var, new C0044b3((byte) 4));
            if (Build.VERSION.SDK_INT >= 33) {
                k93Var.m6065c0(619219671);
                m11241a(ob5VarM6477y, v80Var, y80Var, j, k93Var, 64 | (i2 & 112) | (i2 & 896) | (i2 & 7168));
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(619221305);
                rj4.m9297a(ob5VarM6477y, v80Var, y80Var, j, k93Var, 64 | (i2 & 112) | (i2 & 896) | (i2 & 7168));
                k93Var.m6090p(false);
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new b90(ob5Var, v80Var, y80Var, j, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static PackageInfo m11243c(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }

    /* JADX INFO: renamed from: d */
    public static Object m11244d(Bundle bundle, String str, Class cls) {
        return bundle.getParcelable(str, cls);
    }

    /* JADX INFO: renamed from: e */
    public static ArrayList m11245e(Bundle bundle, String str, Class cls) {
        return bundle.getParcelableArrayList(str, cls);
    }

    /* JADX INFO: renamed from: f */
    public static String m11246f(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m11247g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    /* JADX INFO: renamed from: h */
    public static final void m11248h(nu6 nu6Var, C0256gu c0256gu) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (c0256gu == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = nu6Var.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, c0256gu);
    }

    /* JADX INFO: renamed from: i */
    public static final void m11249i(nu6 nu6Var, C0256gu c0256gu) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (c0256gu == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = nu6Var.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(c0256gu);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00af  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc  */
    /* JADX INFO: renamed from: j */
    public static final int[] m11250j(C0765ul c0765ul) throws Throwable {
        Bitmap bitmapCopy;
        Bitmap bitmapCreateScaledBitmap;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        ColorSpace colorSpace;
        Bitmap bitmapM12813l = z14.m12813l(c0765ul);
        if (bitmapM12813l.getWidth() == 96 && bitmapM12813l.getHeight() == 96 && bitmapM12813l.getConfig() == Bitmap.Config.ARGB_8888 && (colorSpace = bitmapM12813l.getColorSpace()) != null && colorSpace.isSrgb()) {
            int[] iArr = new int[9216];
            bitmapM12813l.getPixels(iArr, 0, 96, 0, 0, 96, 96);
            return iArr;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, config);
        bitmapCreateBitmap.getClass();
        try {
            if (bitmapM12813l.getConfig() == Bitmap.Config.HARDWARE) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapM12813l, 96, 96, true);
                try {
                    bitmapCopy = bitmapCreateScaledBitmap.copy(config, false);
                    if (bitmapCopy == null) {
                        try {
                            throw new IllegalStateException("Required value was null.");
                        } catch (Throwable th) {
                            th = th;
                            if (bitmapCopy != null) {
                                if (bitmapCopy != bitmapM12813l || bitmapCopy == bitmapCreateScaledBitmap) {
                                    bitmapCopy = null;
                                }
                                if (bitmapCopy != null) {
                                    bitmapCopy.recycle();
                                }
                            }
                            if (bitmapCreateScaledBitmap != null) {
                                bitmap = bitmapCreateScaledBitmap != bitmapM12813l ? bitmapCreateScaledBitmap : null;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                            }
                            bitmapCreateBitmap.recycle();
                            throw th;
                        }
                    }
                    bitmap3 = bitmapCreateScaledBitmap;
                    bitmap2 = bitmapCopy;
                } catch (Throwable th2) {
                    th = th2;
                    bitmapCopy = null;
                }
            } else {
                bitmap2 = bitmapM12813l;
                bitmapCopy = null;
                bitmap3 = null;
            }
            try {
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmap2, (Rect) null, new Rect(0, 0, 96, 96), new Paint(2));
                int[] iArr2 = new int[9216];
                bitmapCreateBitmap.getPixels(iArr2, 0, 96, 0, 0, 96, 96);
                if (bitmapCopy != null) {
                    if (bitmapCopy == bitmapM12813l || bitmapCopy == bitmap3) {
                        bitmapCopy = null;
                    }
                    if (bitmapCopy != null) {
                        bitmapCopy.recycle();
                    }
                }
                if (bitmap3 != null) {
                    bitmap = bitmap3 != bitmapM12813l ? bitmap3 : null;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
                bitmapCreateBitmap.recycle();
                return iArr2;
            } catch (Throwable th3) {
                th = th3;
                bitmapCreateScaledBitmap = bitmap3;
                if (bitmapCopy != null) {
                    if (bitmapCopy != bitmapM12813l) {
                        bitmapCopy = null;
                    } else {
                        bitmapCopy = null;
                    }
                    if (bitmapCopy != null) {
                        bitmapCopy.recycle();
                    }
                }
                if (bitmapCreateScaledBitmap != null) {
                    if (bitmapCreateScaledBitmap != bitmapM12813l) {
                    }
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                }
                bitmapCreateBitmap.recycle();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            bitmapCopy = null;
            bitmapCreateScaledBitmap = null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m11251k(CursorAnchorInfo.Builder builder, uj7 uj7Var) {
        builder.setEditorBoundsInfo(AbstractC0672s2.m9536e().setEditorBounds(v15.m10879K(uj7Var)).setHandwritingBounds(v15.m10879K(uj7Var)).build());
    }

    /* JADX INFO: renamed from: l */
    public static final void m11252l(CursorAnchorInfo.Builder builder, uj7 uj7Var) {
        builder.setEditorBoundsInfo(AbstractC0672s2.m9536e().setEditorBounds(v15.m10879K(uj7Var)).setHandwritingBounds(v15.m10879K(uj7Var)).build());
    }

    /* JADX INFO: renamed from: m */
    public static final void m11253m(StaticLayout.Builder builder, int i, int i2) {
        builder.setLineBreakConfig(new LineBreakConfig.Builder().setLineBreakStyle(i).setLineBreakWordStyle(i2).build());
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m11254n(ContentResolver contentResolver) {
        return Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) == 0.0f;
    }
}
