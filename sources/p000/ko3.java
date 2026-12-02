package p000;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.webkit.WebView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ko3 implements ja1, bt8, lz0, po1, qg1, xq7, wl9, vd4, zd8, fz0, p95 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18371i;

    /* JADX INFO: renamed from: j */
    public static final ko3 f18354j = new ko3((byte) 1);

    /* JADX INFO: renamed from: k */
    public static final ko3 f18355k = new ko3((byte) 2);

    /* JADX INFO: renamed from: l */
    public static final ko3 f18356l = new ko3((byte) 3);

    /* JADX INFO: renamed from: m */
    public static final C0319ik f18357m = new C0319ik(0);

    /* JADX INFO: renamed from: n */
    public static final C0319ik f18358n = new C0319ik(1);

    /* JADX INFO: renamed from: o */
    public static final C0319ik f18359o = new C0319ik(2);

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ ko3 f18360p = new ko3((byte) 6);

    /* JADX INFO: renamed from: q */
    public static final ko3 f18361q = new ko3((byte) 7);

    /* JADX INFO: renamed from: r */
    public static final ko3 f18362r = new ko3((byte) 8);

    /* JADX INFO: renamed from: s */
    public static final ko3 f18363s = new ko3((byte) 9);

    /* JADX INFO: renamed from: t */
    public static final ko3 f18364t = new ko3((byte) 10);

    /* JADX INFO: renamed from: u */
    public static final ko3 f18365u = new ko3((byte) 11);

    /* JADX INFO: renamed from: v */
    public static final String[] f18366v = new String[0];

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ ko3 f18367w = new ko3((byte) 13);

    /* JADX INFO: renamed from: x */
    public static final ko3 f18368x = new ko3((byte) 14);

    /* JADX INFO: renamed from: y */
    public static final ko3 f18369y = new ko3((byte) 15);

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ ko3 f18370z = new ko3((byte) 16);

    /* JADX INFO: renamed from: A */
    public static final ko3 f18341A = new ko3((byte) 17);

    /* JADX INFO: renamed from: B */
    public static final ko3 f18342B = new ko3((byte) 18);

    /* JADX INFO: renamed from: C */
    public static final /* synthetic */ ko3 f18343C = new ko3((byte) 19);

    /* JADX INFO: renamed from: D */
    public static final ko3 f18344D = new ko3((byte) 20);

    /* JADX INFO: renamed from: E */
    public static final ko3 f18345E = new ko3((byte) 21);

    /* JADX INFO: renamed from: F */
    public static final ko3 f18346F = new ko3((byte) 22);

    /* JADX INFO: renamed from: G */
    public static final ko3 f18347G = new ko3((byte) 23);

    /* JADX INFO: renamed from: H */
    public static final ko3 f18348H = new ko3((byte) 24);

    /* JADX INFO: renamed from: I */
    public static final ko3 f18349I = new ko3((byte) 25);

    /* JADX INFO: renamed from: J */
    public static final px7 f18350J = new px7((byte) 13);

    /* JADX INFO: renamed from: K */
    public static final px7 f18351K = new px7((byte) 14);

    /* JADX INFO: renamed from: L */
    public static final ko3 f18352L = new ko3((byte) 27);

    /* JADX INFO: renamed from: M */
    public static final px7 f18353M = new px7((byte) 21);

    public /* synthetic */ ko3(byte b) {
        this.f18371i = b;
    }

    /* JADX INFO: renamed from: l */
    public static b91 m6358l(k93 k93Var) {
        nc1 nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
        b91 b91Var = nc1Var.f23584Z;
        if (b91Var != null) {
            return b91Var;
        }
        long jM8381b = pc1.m8381b(nc1Var, e91.f7342e);
        long j = bc1.f2454h;
        long jM8381b2 = pc1.m8381b(nc1Var, e91.f7341d);
        oc1 oc1Var = e91.f7338a;
        long jM8381b3 = pc1.m8381b(nc1Var, oc1Var);
        oc1 oc1Var2 = e91.f7339b;
        long jM8381b4 = pc1.m8381b(nc1Var, oc1Var2);
        float f = e91.f7340c;
        b91 b91Var2 = new b91(jM8381b, j, jM8381b3, j, bc1.m1005c(f, jM8381b4), j, bc1.m1005c(f, pc1.m8381b(nc1Var, oc1Var2)), pc1.m8381b(nc1Var, oc1Var), pc1.m8381b(nc1Var, e91.f7346i), bc1.m1005c(f, pc1.m8381b(nc1Var, oc1Var2)), bc1.m1005c(e91.f7344g, pc1.m8381b(nc1Var, e91.f7345h)), bc1.m1005c(f, pc1.m8381b(nc1Var, oc1Var2)), jM8381b2);
        nc1Var.f23584Z = b91Var2;
        return b91Var2;
    }

    @Override // p000.lz0
    /* JADX INFO: renamed from: a */
    public final Rect mo3689a(Activity activity) throws Exception {
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            objInvoke.getClass();
            return new Rect((Rect) objInvoke);
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            lz0.f20588b.getClass();
            Log.w(kz0.f18857b, e);
            return hf3.f12686l.mo3689a(activity);
        }
    }

    @Override // p000.wl9
    /* JADX INFO: renamed from: b */
    public final String[] mo796b() {
        return f18366v;
    }

    @Override // p000.wl9
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:105:0x0155  */
    /* JADX WARN: Code duplicated, block: B:108:0x015d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0160  */
    /* JADX WARN: Code duplicated, block: B:128:0x019e  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:133:0x01af  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:81:0x0102  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d  */
    /* JADX INFO: renamed from: d */
    public final void m6360d(final boolean z, final ee5 ee5Var, ob5 ob5Var, final ws8 ws8Var, final k78 k78Var, float f, float f2, k93 k93Var, final int i, final int i2) {
        ob5 ob5Var2;
        int i3;
        int i4;
        int i5;
        float f3;
        float f4;
        boolean z2;
        boolean z3;
        final float f5;
        final ob5 ob5Var3;
        final float f6;
        hj7 hj7VarM6095u;
        boolean z4;
        Object objM6051Q;
        if5 if5Var;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objM6051Q2;
        zl8 zl8Var;
        ob5 ob5VarMo6714D;
        int i6;
        k93Var.m6067d0(1035477640);
        int i7 = (k93Var.m6072g(z) ? 4 : 2) | i | (k93Var.m6072g(false) ? 32 : 16) | (k93Var.m6070f(ee5Var) ? 256 : 128);
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                ob5Var2 = ob5Var;
                i7 |= k93Var.m6070f(ob5Var2) ? 2048 : 1024;
            }
            if (k93Var.m6070f(ws8Var)) {
                i3 = 16384;
            } else {
                i3 = 8192;
            }
            int i9 = i7 | i3;
            if (k93Var.m6070f(k78Var)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i5 = i9 | i4;
            if ((i & 1572864) == 0) {
                f3 = f;
                if ((i2 & 64) == 0 || !k93Var.m6064c(f3)) {
                    i6 = 524288;
                } else {
                    i6 = 1048576;
                }
                i5 |= i6;
            } else {
                f3 = f;
            }
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    f4 = f2;
                    int i10 = k93Var.m6064c(f4) ? 8388608 : 4194304;
                    i5 |= i10;
                } else {
                    f4 = f2;
                }
                i5 |= i10;
            } else {
                f4 = f2;
            }
            z2 = true;
            if ((i5 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i5 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0 || k93Var.m6036B()) {
                    if (i8 != 0) {
                        ob5Var2 = lb5.f19503i;
                    }
                    if ((i2 & 64) != 0) {
                        i5 &= -3670017;
                        f3 = 2.0f;
                    }
                    if ((i2 & 128) != 0) {
                        i5 &= -29360129;
                        f4 = 1.0f;
                    }
                } else {
                    k93Var.m6056W();
                    if ((i2 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        i5 &= -29360129;
                    }
                }
                k93Var.m6091q();
                if ((i5 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objM6051Q = k93Var.m6051Q();
                C0769up c0769up = ti1.f33974a;
                if (z4 || objM6051Q == c0769up) {
                    objM6051Q = new if5(ee5Var);
                    k93Var.m6083l0(objM6051Q);
                }
                if5Var = (if5) objM6051Q;
                tf8 tf8VarM8970z = qu4.m8970z(pc5.f27112l, k93Var);
                boolean z8 = ((((458752 & i5) ^ 196608) <= 131072 && k93Var.m6070f(k78Var)) || (i5 & 196608) == 131072) | ((((57344 & i5) ^ 24576) <= 16384 && k93Var.m6070f(ws8Var)) || (i5 & 24576) == 16384);
                if ((i5 & 14) == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z9 = z8 | z5;
                if ((i5 & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zM6074h = z9 | z6 | ((((29360128 & i5) ^ 12582912) <= 8388608 && k93Var.m6064c(f4)) || (i5 & 12582912) == 8388608) | k93Var.m6074h(tf8VarM8970z);
                if ((((3670016 & i5) ^ 1572864) > 1048576 || !k93Var.m6064c(f3)) && (i5 & 1572864) != 1048576) {
                }
                z7 = zM6074h | z2;
                objM6051Q2 = k93Var.m6051Q();
                if (z7 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new kv5();
                    k93Var.m6083l0(objM6051Q2);
                }
                zl8Var = (zl8) objM6051Q2;
                if (zl8Var == yl8.f42034a) {
                    ob5VarMo6714D = ob5Var2;
                } else {
                    ob5VarMo6714D = ob5Var2.mo6714D(new cm8(if5Var, zl8Var)).mo6714D(dm8.f6387i);
                }
                qz0.m9034a(ob5VarMo6714D, k93Var, 0);
            } else {
                k93Var.m6056W();
            }
            f5 = f4;
            ob5Var3 = ob5Var2;
            f6 = f3;
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: lv5
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.f20440i.m6360d(z, ee5Var, ob5Var3, ws8Var, k78Var, f6, f5, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i7 |= 3072;
        ob5Var2 = ob5Var;
        if (k93Var.m6070f(ws8Var)) {
            i3 = 16384;
        } else {
            i3 = 8192;
        }
        int i11 = i7 | i3;
        if (k93Var.m6070f(k78Var)) {
            i4 = 131072;
        } else {
            i4 = 65536;
        }
        i5 = i11 | i4;
        if ((i & 1572864) == 0) {
            f3 = f;
            if ((i2 & 64) == 0) {
                i6 = 524288;
            } else {
                i6 = 524288;
            }
            i5 |= i6;
        } else {
            f3 = f;
        }
        if ((i & 12582912) == 0) {
            if ((i2 & 128) == 0) {
                f4 = f2;
                if (k93Var.m6064c(f4)) {
                }
                i5 |= i10;
            } else {
                f4 = f2;
            }
            i5 |= i10;
        } else {
            f4 = f2;
        }
        z2 = true;
        if ((i5 & 38347923) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i5 & 1, z3)) {
            k93Var.m6058Y();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    ob5Var2 = lb5.f19503i;
                }
                if ((i2 & 64) != 0) {
                    i5 &= -3670017;
                    f3 = 2.0f;
                }
                if ((i2 & 128) != 0) {
                    i5 &= -29360129;
                    f4 = 1.0f;
                }
            } else {
                if (i8 != 0) {
                    ob5Var2 = lb5.f19503i;
                }
                if ((i2 & 64) != 0) {
                    i5 &= -3670017;
                    f3 = 2.0f;
                }
                if ((i2 & 128) != 0) {
                    i5 &= -29360129;
                    f4 = 1.0f;
                }
            }
            k93Var.m6091q();
            if ((i5 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            objM6051Q = k93Var.m6051Q();
            C0769up c0769up2 = ti1.f33974a;
            if (z4) {
                objM6051Q = new if5(ee5Var);
                k93Var.m6083l0(objM6051Q);
            } else {
                objM6051Q = new if5(ee5Var);
                k93Var.m6083l0(objM6051Q);
            }
            if5Var = (if5) objM6051Q;
            tf8 tf8VarM8970z2 = qu4.m8970z(pc5.f27112l, k93Var);
            boolean z10 = ((((458752 & i5) ^ 196608) <= 131072 && k93Var.m6070f(k78Var)) || (i5 & 196608) == 131072) | ((((57344 & i5) ^ 24576) <= 16384 && k93Var.m6070f(ws8Var)) || (i5 & 24576) == 16384);
            if ((i5 & 14) == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z11 = z10 | z5;
            if ((i5 & 112) == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zM6074h2 = z11 | z6 | ((((29360128 & i5) ^ 12582912) <= 8388608 && k93Var.m6064c(f4)) || (i5 & 12582912) == 8388608) | k93Var.m6074h(tf8VarM8970z2);
            z2 = ((3670016 & i5) ^ 1572864) > 1048576 ? false : false;
            z7 = zM6074h2 | z2;
            objM6051Q2 = k93Var.m6051Q();
            if (z7) {
                objM6051Q2 = new kv5();
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new kv5();
                k93Var.m6083l0(objM6051Q2);
            }
            zl8Var = (zl8) objM6051Q2;
            if (zl8Var == yl8.f42034a) {
                ob5VarMo6714D = ob5Var2;
            } else {
                ob5VarMo6714D = ob5Var2.mo6714D(new cm8(if5Var, zl8Var)).mo6714D(dm8.f6387i);
            }
            qz0.m9034a(ob5VarMo6714D, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        f5 = f4;
        ob5Var3 = ob5Var2;
        f6 = f3;
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: lv5
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.f20440i.m6360d(z, ee5Var, ob5Var3, ws8Var, k78Var, f6, f5, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6361e(final String str, final m83 m83Var, final boolean z, final boolean z2, px7 px7Var, final ee5 ee5Var, final bh1 bh1Var, final bh1 bh1Var2, final bh1 bh1Var3, final ws8 ws8Var, iw5 iw5Var, final bh1 bh1Var4, k93 k93Var, final int i) {
        int i2;
        boolean z3;
        boolean z4;
        px7 px7Var2;
        final iw5 iw5Var2;
        iw5 iw5Var3;
        int i3;
        bh1 bh1VarM2831y;
        k93Var.m6067d0(-1732281618);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(m83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z3 = z;
            i2 |= k93Var.m6072g(z3) ? 256 : 128;
        } else {
            z3 = z;
        }
        if ((i & 3072) == 0) {
            z4 = z2;
            i2 |= k93Var.m6072g(z4) ? 2048 : 1024;
        } else {
            z4 = z2;
        }
        if ((i & 24576) == 0) {
            px7Var2 = px7Var;
            i2 |= k93Var.m6070f(px7Var2) ? 16384 : 8192;
        } else {
            px7Var2 = px7Var;
        }
        if ((i & 196608) == 0) {
            i2 |= k93Var.m6070f(ee5Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= k93Var.m6072g(false) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= k93Var.m6074h(bh1Var2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= k93Var.m6074h(null) ? 536870912 : 268435456;
        }
        int i4 = 14155776 | (k93Var.m6074h(null) ? 4 : 2) | (k93Var.m6074h(null) ? 32 : 16) | (k93Var.m6074h(null) ? 256 : 128) | (k93Var.m6074h(bh1Var3) ? 2048 : 1024) | (k93Var.m6070f(ws8Var) ? 16384 : 8192) | 65536;
        if (k93Var.m6053T(i2 & 1, ((i2 & 306783379) == 306783378 && (i4 & 4793491) == 4793490) ? false : true)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                iw5Var3 = new iw5(16.0f, 16.0f, 16.0f, 16.0f);
                i3 = i4 & (-458753);
            } else {
                k93Var.m6056W();
                i3 = i4 & (-458753);
                iw5Var3 = iw5Var;
            }
            k93Var.m6091q();
            boolean z5 = ((i2 & 14) == 4) | ((i2 & 57344) == 16384);
            Object objM6051Q = k93Var.m6051Q();
            if (z5 || objM6051Q == ti1.f33974a) {
                C0699st c0699st = new C0699st(str);
                px7Var2.getClass();
                m79 m79Var = new m79(c0699st, vq5.f37454a);
                k93Var.m6083l0(m79Var);
                objM6051Q = m79Var;
            }
            String str2 = ((m79) objM6051Q).f20992a.f32825j;
            cu8 cu8Var = new cu8();
            if (bh1Var == null) {
                k93Var.m6065c0(1927042940);
                k93Var.m6090p(false);
                bh1VarM2831y = null;
            } else {
                k93Var.m6065c0(1927042941);
                bh1VarM2831y = e72.m2831y(-1459717586, new C0867xc(bh1Var, (byte) 19), k93Var);
                k93Var.m6090p(false);
            }
            int i5 = i2 >> 9;
            int i6 = i3 << 21;
            iw5 iw5Var4 = iw5Var3;
            vz4.m11187a(str2, m83Var, cu8Var, bh1VarM2831y, bh1Var2, bh1Var3, z4, z3, ee5Var, iw5Var4, ws8Var, bh1Var4, k93Var, ((i2 << 3) & 896) | 6 | (i5 & 458752) | (i5 & 3670016) | (i6 & 29360128) | (i6 & 234881024) | (i6 & 1879048192), ((i3 >> 9) & 14) | ((i2 >> 6) & 112) | (i2 & 896) | (i5 & 7168) | ((i2 >> 3) & 57344) | ((i3 << 6) & 3670016) | 12582912);
            iw5Var2 = iw5Var4;
        } else {
            k93Var.m6056W();
            iw5Var2 = iw5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final px7 px7Var3 = px7Var2;
            hj7VarM6095u.f12920d = new m83() { // from class: mv5
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    this.f22823i.m6361e(str, m83Var, z, z2, px7Var3, ee5Var, bh1Var, bh1Var2, bh1Var3, ws8Var, iw5Var2, bh1Var4, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    @Override // p000.qg1
    /* JADX INFO: renamed from: f */
    public final Object mo1149f(dc1 dc1Var) {
        switch (this.f18371i) {
            case 9:
                Object objMo2309f = dc1Var.mo2309f(new qd7(ji0.class, Executor.class));
                objMo2309f.getClass();
                return kg3.m6300w((Executor) objMo2309f);
            default:
                Object objMo2309f2 = dc1Var.mo2309f(new qd7(pb9.class, Executor.class));
                objMo2309f2.getClass();
                return kg3.m6300w((Executor) objMo2309f2);
        }
    }

    @Override // p000.fz0
    /* JADX INFO: renamed from: g */
    public final long mo3859g(ob1 ob1Var, int i) {
        return ((sw8) ob1Var.f25134e).m9959l(i);
    }

    @Override // p000.wl9
    public final ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p000.wl9
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p000.wl9
    public final WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p000.zd8
    /* JADX INFO: renamed from: h */
    public final boolean mo2373h(Object obj, Object obj2) {
        return false;
    }

    @Override // p000.bt8
    /* JADX INFO: renamed from: i */
    public final void mo803i(bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(-2101003086);
        int i2 = (k93Var.m6070f(this) ? 32 : 16) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            bh1Var.mo5o(k93Var, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(this, bh1Var, i, (byte) 8);
        }
    }

    @Override // p000.vd4
    /* JADX INFO: renamed from: j */
    public final Object mo3693j(dd3 dd3Var, nn1 nn1Var) {
        return Bitmap.createBitmap(new yd4(dd3Var));
    }

    /* JADX INFO: renamed from: k */
    public final void m6362k(Drawable drawable, k93 k93Var, int i) {
        k93Var.m6067d0(257732500);
        int i2 = (k93Var.m6074h(drawable) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, kn1.f18305e);
            boolean zM6074h = k93Var.m6074h(drawable);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new j17(drawable, (byte) 28);
                k93Var.m6083l0(objM6051Q);
            }
            qz0.m9034a(ld0.m6764q(ob5VarM7970n, (y73) objM6051Q), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(this, drawable, i, (byte) 27);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ja1
    /* JADX INFO: renamed from: n */
    public final void mo3697n(km3 km3Var, zo8 zo8Var) throws C0373k0 {
        hn2 hn2Var;
        switch (this.f18371i) {
            case 1:
                n83 n83Var = (n83) zo8Var;
                hn2 hn2Var2 = new hn2("ObservableContent", (byte) 1);
                bo3 bo3Var = km3Var.f18267l;
                hn2 hn2Var3 = bo3.f3011l;
                ArrayList arrayList = bo3Var.f113a;
                hn2Var3.getClass();
                if (!bo3Var.m97e(hn2Var2)) {
                    int iM95c = bo3Var.m95c(hn2Var3);
                    if (iM95c == -1) {
                        throw new C0373k0("Phase " + hn2Var3 + " was not registered for this pipeline", (byte) 3);
                    }
                    int i = iM95c + 1;
                    int size = arrayList.size() - 1;
                    if (i <= size) {
                        while (true) {
                            Object obj = arrayList.get(i);
                            t26 t26Var = obj instanceof t26 ? (t26) obj : null;
                            if (t26Var != null) {
                                xo4 xo4Var = t26Var.f33279b;
                                d36 d36Var = xo4Var instanceof d36 ? (d36) xo4Var : null;
                                if (d36Var != null && (hn2Var = d36Var.f5434c) != null && hn2Var == hn2Var3) {
                                    iM95c = i;
                                }
                                if (i != size) {
                                    i++;
                                }
                            }
                        }
                    }
                    arrayList.add(iM95c + 1, new t26(hn2Var2, new d36(hn2Var3)));
                }
                bo3Var.m99g(hn2Var2, new C0420la(n83Var, null, (byte) 0));
                return;
            case 20:
                hn2 hn2Var4 = new hn2("BeforeReceive", (byte) 1);
                bo3 bo3Var2 = km3Var.f18268m;
                bo3Var2.m98f(bo3.f3013n, hn2Var4);
                bo3Var2.m99g(hn2Var4, new sf7((byte) 0, null, (n83) zo8Var));
                return;
            case 21:
                km3Var.f18267l.m99g(bo3.f3008i, new sf7((byte) 1, null, (n83) zo8Var));
                return;
            default:
                km3Var.f18267l.m99g(bo3.f3008i, new yw1((m83) zo8Var, (nn1) null, (byte) 6));
                return;
        }
    }

    @Override // p000.p95
    /* JADX INFO: renamed from: q */
    public final boolean mo6363q(b95 b95Var) {
        return false;
    }

    public final String toString() {
        switch (this.f18371i) {
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return "{}";
            case 17:
                return "NeverEqualPolicy";
            case 24:
                return "Start";
            default:
                return super.toString();
        }
    }

    @Override // p000.p95
    /* JADX INFO: renamed from: c */
    public final void mo6359c(b95 b95Var, boolean z) {
    }
}
