package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.os.Build;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o99 {

    /* JADX INFO: renamed from: A */
    public static final float f25034A = 24.0f;

    /* JADX INFO: renamed from: B */
    public static final float f25035B = 24.0f;

    /* JADX INFO: renamed from: C */
    public static pr3 f25036C;

    /* JADX INFO: renamed from: D */
    public static pr3 f25037D;

    /* JADX INFO: renamed from: E */
    public static pr3 f25038E;

    /* JADX INFO: renamed from: y */
    public static final kt2 f25063y;

    /* JADX INFO: renamed from: z */
    public static final kt2[] f25064z;

    /* JADX INFO: renamed from: a */
    public static final C0431ll f25039a = new C0431ll((byte) 14);

    /* JADX INFO: renamed from: b */
    public static final C0431ll f25040b = new C0431ll((byte) 14);

    /* JADX INFO: renamed from: c */
    public static final C0431ll f25041c = new C0431ll((byte) 14);

    /* JADX INFO: renamed from: d */
    public static final C0431ll f25042d = new C0431ll((byte) 14);

    /* JADX INFO: renamed from: e */
    public static final C0431ll f25043e = new C0431ll((byte) 14);

    /* JADX INFO: renamed from: f */
    public static final bh1 f25044f = new bh1(434659016, false, new hm0((byte) 28));

    /* JADX INFO: renamed from: g */
    public static final bh1 f25045g = new bh1(-91331245, false, new lh1((byte) 10));

    /* JADX INFO: renamed from: h */
    public static final bh1 f25046h = new bh1(-1391105282, false, new ph1((byte) 4));

    /* JADX INFO: renamed from: i */
    public static final bh1 f25047i = new bh1(-462543883, false, new ph1((byte) 5));

    /* JADX INFO: renamed from: j */
    public static final float f25048j = 1.0f;

    /* JADX INFO: renamed from: k */
    public static final za9 f25049k = new za9((byte) 5, true);

    /* JADX INFO: renamed from: l */
    public static final za9 f25050l = new za9((byte) 1, true);

    /* JADX INFO: renamed from: m */
    public static final za9 f25051m = new za9((byte) 3, false);

    /* JADX INFO: renamed from: n */
    public static final za9 f25052n = new za9((byte) 2, true);

    /* JADX INFO: renamed from: o */
    public static final za9 f25053o = new za9((byte) 4, true);

    /* JADX INFO: renamed from: p */
    public static final za9 f25054p = new za9((byte) 6, true);

    /* JADX INFO: renamed from: q */
    public static final za9 f25055q = new za9((byte) 7, false);

    /* JADX INFO: renamed from: r */
    public static final o14 f25056r = new o14((byte) 2, true);

    /* JADX INFO: renamed from: s */
    public static final o14 f25057s = new o14((byte) 3, true);

    /* JADX INFO: renamed from: t */
    public static final o14 f25058t = new o14((byte) 0, true);

    /* JADX INFO: renamed from: u */
    public static final o14 f25059u = new o14((byte) 1, true);

    /* JADX INFO: renamed from: v */
    public static final d65 f25060v = new d65(new ff6((byte) 26), new bt7((byte) 2), (byte) 25);

    /* JADX INFO: renamed from: w */
    public static final oc1 f25061w = oc1.f25184o;

    /* JADX INFO: renamed from: x */
    public static final float f25062x = 0.38f;

    static {
        kt2 kt2Var = new kt2(-1, 1L, "register", true);
        f25063y = kt2Var;
        f25064z = new kt2[]{kt2Var, new kt2(-1, 1L, "unregister", true)};
    }

    /* JADX INFO: renamed from: A */
    public static final el1 m7830A(qc1 qc1Var, qc1 qc1Var2) {
        if (qc1Var == qc1Var2) {
            return new cl1(qc1Var, qc1Var, 1);
        }
        return (ds7.m2506y(qc1Var.f28593b, 12884901888L) && ds7.m2506y(qc1Var2.f28593b, 12884901888L)) ? new dl1((ir7) qc1Var, (ir7) qc1Var2) : new el1(qc1Var, qc1Var2, 0);
    }

    /* JADX INFO: renamed from: B */
    public static final ev6 m7831B(w73 w73Var) {
        C0346jb c0346jb = new C0346jb(w73Var, (byte) 8);
        f22 f22Var = p92.f26968a;
        b12 b12Var = b12.f1947k;
        co8 co8VarM6133c = ka5.m6133c();
        b12Var.getClass();
        q41 q41VarM5358e = iz1.m5358e(x11.m11770E(b12Var, co8VarM6133c));
        return new ev6(new ev6(new sw1(new fu2(new C0346jb(new zj5(c0346jb, (byte) 19), (byte) 29)), zl5.m13004D(new eo1(wn2.f38991i, (nn1) null, (byte) 4)), new C0958zt((byte) 23), q41VarM5358e)));
    }

    /* JADX INFO: renamed from: C */
    public static final g53 m7832C(sa6 sa6Var) {
        boolean z;
        sa6Var.getClass();
        boolean z2 = sa6Var.f32011e;
        xa6 xa6Var = sa6Var.f32009c;
        xa6 xa6Var2 = xa6.f40017j;
        xa6 xa6Var3 = xa6.f40018k;
        boolean z3 = true;
        boolean z4 = xa6Var == xa6Var2 || xa6Var == xa6Var3;
        boolean z5 = xa6Var == xa6Var3;
        boolean z6 = sa6Var.m9709c() != null;
        if (sa6Var.m9709c() != null) {
            z = false;
        } else {
            z3 = false;
            z = false;
        }
        boolean z7 = sa6Var.f32016j;
        boolean z8 = true;
        t96 t96Var = sa6Var.f32017k;
        boolean z9 = z;
        String str = sa6Var.f32014h;
        if (sa6Var.f32024r == null) {
            z8 = z9;
        }
        return new g53(z2, z4, z5, z6, z3, z7, t96Var, str, z8);
    }

    /* JADX INFO: renamed from: D */
    public static final p91 m7833D(g48 g48Var) {
        g48Var.getClass();
        if (g48Var instanceof hn1) {
            return ((hn1) g48Var).f13051b;
        }
        if (g48Var instanceof h48) {
            return m7833D(((h48) g48Var).f12175a);
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public static final pr3 m7834E() {
        pr3 pr3Var = f25038E;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Link", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(17.0f, 7.0f);
        vk1Var.m11048B(-4.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11066y(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        vk1Var.m11056J(-1.35f, 3.0f, -3.0f, 3.0f);
        vk1Var.m11048B(-4.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11066y(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        vk1Var.m11056J(-2.24f, -5.0f, -5.0f, -5.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(11.0f, 15.0f);
        vk1Var.m11049C(7.0f, 15.0f);
        vk1Var.m11066y(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
        vk1Var.m11056J(1.35f, -3.0f, 3.0f, -3.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11049C(11.0f, 7.0f);
        vk1Var.m11049C(7.0f, 7.0f);
        vk1Var.m11066y(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        vk1Var.m11056J(2.24f, 5.0f, 5.0f, 5.0f);
        vk1Var.m11048B(4.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(8.0f, 11.0f);
        vk1Var.m11048B(8.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11049C(8.0f, 13.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f25038E = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: F */
    public static final int m7835F(KeyEvent keyEvent) {
        return (keyEvent.isAltPressed() ? 1 : 0) | (keyEvent.isCtrlPressed() ? 2 : 0) | (keyEvent.isMetaPressed() ? 4 : 0) | (keyEvent.isShiftPressed() ? 8 : 0);
    }

    /* JADX INFO: renamed from: G */
    public static final float[] m7836G(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float f7 = fArr[2];
        float f8 = fArr[5];
        float f9 = fArr[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr2[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr2[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr2[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr2[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr2[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: H */
    public static final Object m7837H(iy8 iy8Var, n83 n83Var, Throwable th, pn1 pn1Var) {
        nx2 nx2Var;
        if (pn1Var instanceof nx2) {
            nx2Var = (nx2) pn1Var;
            int i = nx2Var.f24514n;
            if ((i & Integer.MIN_VALUE) != 0) {
                nx2Var.f24514n = i - Integer.MIN_VALUE;
            } else {
                nx2Var = new nx2(pn1Var);
            }
        } else {
            nx2Var = new nx2(pn1Var);
        }
        Object obj = nx2Var.f24513m;
        int i2 = nx2Var.f24514n;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                nx2Var.f24512l = th;
                nx2Var.f24514n = 1;
                Object objMo25g = n83Var.mo25g(iy8Var, th, nx2Var);
                Object obj2 = ap1.f1423i;
                if (objMo25g == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = nx2Var.f24512l;
                yy4.m12769w(obj);
            }
            return dc9.f5870a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                kf2.m6228h(th2, th);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: I */
    public static boolean m7838I(int i, Object obj) {
        int iMo7280d;
        if (obj instanceof i83) {
            if (obj instanceof w83) {
                iMo7280d = ((w83) obj).mo7280d();
            } else if (obj instanceof w73) {
                iMo7280d = 0;
            } else if (obj instanceof y73) {
                iMo7280d = 1;
            } else if (obj instanceof m83) {
                iMo7280d = 2;
            } else if (obj instanceof n83) {
                iMo7280d = 3;
            } else if (obj instanceof o83) {
                iMo7280d = 4;
            } else if (obj instanceof p83) {
                iMo7280d = 5;
            } else if (obj instanceof q83) {
                iMo7280d = 6;
            } else if (obj instanceof r83) {
                iMo7280d = 7;
            } else if (obj instanceof s83) {
                iMo7280d = 8;
            } else if (obj instanceof t83) {
                iMo7280d = 9;
            } else if (obj instanceof x73) {
                iMo7280d = 10;
            } else if (obj instanceof z73) {
                iMo7280d = 11;
            } else if (obj instanceof b83) {
                iMo7280d = 13;
            } else if (obj instanceof c83) {
                iMo7280d = 14;
            } else if (obj instanceof d83) {
                iMo7280d = 15;
            } else if (obj instanceof e83) {
                iMo7280d = 16;
            } else if (obj instanceof f83) {
                iMo7280d = 17;
            } else if (obj instanceof g83) {
                iMo7280d = 18;
            } else if (obj instanceof h83) {
                iMo7280d = 19;
            } else if (obj instanceof j83) {
                iMo7280d = 20;
            } else {
                iMo7280d = obj instanceof k83 ? 21 : -1;
            }
            if (iMo7280d == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m7839J(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof s64) || (obj instanceof v64);
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public static kf4 m7840K(hj4 hj4Var, w73 w73Var) {
        fv7 fv7Var = fv7.f10103h0;
        int iOrdinal = hj4Var.ordinal();
        if (iOrdinal == 0) {
            return new rp8(w73Var);
        }
        if (iOrdinal == 1) {
            ev7 ev7Var = new ev7();
            ev7Var.f8470i = w73Var;
            ev7Var.f8471j = fv7Var;
            return ev7Var;
        }
        if (iOrdinal != 2) {
            fr2.m3615n();
            return null;
        }
        sc9 sc9Var = new sc9();
        sc9Var.f32117i = w73Var;
        sc9Var.f32118j = fv7Var;
        return sc9Var;
    }

    /* JADX INFO: renamed from: L */
    public static rp8 m7841L(w73 w73Var) {
        w73Var.getClass();
        return new rp8(w73Var);
    }

    /* JADX INFO: renamed from: M */
    public static final int[] m7842M(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = jo7.m5793P(((bc1) list.get(i)).f2457a);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: N */
    public static final float[] m7843N(List list, List list2) {
        if (list != null) {
            return xb1.m12038R0(list);
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    public static final float[] m7844O(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f = fArr[0] * fArr2[0];
        float f2 = fArr[3];
        float f3 = fArr2[1];
        float f4 = fArr[6];
        float f5 = fArr2[2];
        fArr3[0] = (f4 * f5) + (f2 * f3) + f;
        float f6 = fArr[1];
        float f7 = fArr2[0];
        float f8 = fArr[4];
        float f9 = fArr[7];
        float f10 = f9 * f5;
        fArr3[1] = f10 + (f3 * f8) + (f6 * f7);
        float f11 = fArr[2] * f7;
        float f12 = fArr[5];
        float f13 = (fArr2[1] * f12) + f11;
        float f14 = fArr[8];
        fArr3[2] = (f5 * f14) + f13;
        float f15 = fArr[0];
        float f16 = fArr2[3] * f15;
        float f17 = fArr2[4];
        float f18 = (f2 * f17) + f16;
        float f19 = fArr2[5];
        fArr3[3] = (f4 * f19) + f18;
        float f20 = fArr[1];
        float f21 = fArr2[3];
        float f22 = f8 * f17;
        fArr3[4] = (f9 * f19) + f22 + (f20 * f21);
        float f23 = fArr[2];
        float f24 = f19 * f14;
        fArr3[5] = f24 + (f12 * fArr2[4]) + (f21 * f23);
        float f25 = f15 * fArr2[6];
        float f26 = fArr[3];
        float f27 = fArr2[7];
        float f28 = (f26 * f27) + f25;
        float f29 = fArr2[8];
        fArr3[6] = (f4 * f29) + f28;
        float f30 = fArr2[6];
        float f31 = f9 * f29;
        fArr3[7] = f31 + (fArr[4] * f27) + (f20 * f30);
        float f32 = f14 * f29;
        fArr3[8] = f32 + (fArr[5] * fArr2[7]) + (f23 * f30);
        return fArr3;
    }

    /* JADX INFO: renamed from: P */
    public static final float[] m7845P(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        return fArr2;
    }

    /* JADX INFO: renamed from: Q */
    public static final ob5 m7846Q(ob5 ob5Var, y73 y73Var) {
        return ob5Var.mo6714D(new cs5(y73Var));
    }

    /* JADX INFO: renamed from: R */
    public static final String m7847R(long j) {
        if (j < 0) {
            j = 0;
        }
        if (j < 1000) {
            return String.valueOf(j);
        }
        long j2 = j < 1000000 ? 1000L : 1000000L;
        long j3 = (((j % j2) * 10) / j2) + ((j / j2) * 10);
        long j4 = j3 / 10;
        long j5 = j3 % 10;
        return j4 + (j5 != 0 ? ml1.m7221i(j5, ".") : "") + (j2 == 1000 ? "k" : "m");
    }

    /* JADX INFO: renamed from: S */
    public static final ob5 m7848S(ob5 ob5Var, boolean z) {
        ob5Var.getClass();
        return z ? ob5Var : bp8.m1243a(e38.m2743a(ob5Var, new iq2((byte) 25)), dc9.f5870a, vs1.f37504d);
    }

    /* JADX INFO: renamed from: T */
    public static final ox5 m7849T(j39 j39Var) {
        String lowerCase = j39Var.f15652b.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new ox5(lowerCase, j39Var.f15651a);
    }

    /* JADX INFO: renamed from: U */
    public static void m7850U(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(ml1.m7224l(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        z14.m12798L(classCastException, o99.class.getName());
        throw classCastException;
    }

    /* JADX INFO: renamed from: V */
    public static final C0765ul m7851V(byte[] bArr, int i, int i2) {
        bArr.getClass();
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (i > i2) {
            options.inDensity = i;
            options.inTargetDensity = i2;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        bitmapDecodeByteArray.getClass();
        return new C0765ul(bitmapDecodeByteArray);
    }

    /* JADX INFO: renamed from: W */
    public static final long[] m7852W(List list) {
        int size = list.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = iz1.m5347Q(((bc1) list.get(i)).f2457a);
        }
        return jArr;
    }

    /* JADX INFO: renamed from: X */
    public static final void m7853X(List list, List list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                fr2.m3618q("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            fr2.m3618q("colors and colorStops arguments must have equal length.");
        }
    }

    /* JADX INFO: renamed from: Y */
    public static final void m7854Y(int i, int i2) {
        if (!(i > 0 && i2 > 0)) {
            vy3.m11157a("both minLines " + i + " and maxLines " + i2 + " must be greater than zero");
        }
        if (i <= i2) {
            return;
        }
        vy3.m11157a("minLines " + i + " must be less than or equal to maxLines " + i2);
    }

    /* JADX INFO: renamed from: a */
    public static final LinearGradient m7855a(long j, long j2, List list, List list2, int i) {
        m7853X(list, list2);
        if (Build.VERSION.SDK_INT >= 29) {
            return xc3.f40099a.m12085a(j, j2, m7852W(list), list2 != null ? xb1.m12038R0(list2) : null, i);
        }
        return new LinearGradient(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), m7842M(list), m7843N(list2, list), ni0.m7557k0(i));
    }

    /* JADX INFO: renamed from: b */
    public static final void m7856b(List list, y73 y73Var, ob5 ob5Var, k93 k93Var, int i) {
        Object obj;
        k93 k93Var2 = k93Var;
        list.getClass();
        y73Var.getClass();
        k93Var2.m6067d0(892089207);
        int i2 = i | (k93Var2.m6070f(list) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16) | 384;
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 32.0f, 0.0f, 0.0f, 13);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            String strM2880a = ec4.m2880a((dl8) xj8.f40466j0.getValue(), new Object[0], k93Var2);
            ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 26.0f, 0.0f, 2);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new C0099cm((byte) 23);
                k93Var2.m6083l0(objM6051Q);
            }
            boolean z = false;
            pw8.m8565b(strM2880a, e38.m2744b(ob5VarM7531R, false, (y73) objM6051Q), bc1.f2451e, qu4.m8959o(20), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
            k93Var2 = k93Var;
            ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 20.0f, k93Var2, lb5Var, 1.0f);
            iw5 iw5VarM7564o = ni0.m7564o(2, 26.0f);
            C0964zz c0964zz = new C0964zz(24.0f, true, new fr2((byte) 3));
            boolean z2 = (i2 & 14) == 4;
            if ((i2 & 112) == 32) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objM6051Q2 = k93Var2.m6051Q();
            if (z3 || objM6051Q2 == c0769up) {
                objM6051Q2 = new C0054bd(list, y73Var, (byte) 1);
                k93Var2.m6083l0(objM6051Q2);
            }
            zl5.m13027f(ob5VarM8180h, null, iw5VarM7564o, c0964zz, null, null, false, null, (y73) objM6051Q2, k93Var2, 24966, 490);
            k93Var2.m6090p(true);
            obj = lb5Var;
        } else {
            k93Var2.m6056W();
            obj = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0618qn((byte) 5, i, list, y73Var, obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0113  */
    /* JADX WARN: Code duplicated, block: B:102:0x0116  */
    /* JADX WARN: Code duplicated, block: B:105:0x011f  */
    /* JADX WARN: Code duplicated, block: B:107:0x012c  */
    /* JADX WARN: Code duplicated, block: B:119:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x014c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0152  */
    /* JADX WARN: Code duplicated, block: B:126:0x0161  */
    /* JADX WARN: Code duplicated, block: B:129:0x0178  */
    /* JADX WARN: Code duplicated, block: B:131:0x0184  */
    /* JADX WARN: Code duplicated, block: B:133:0x0187  */
    /* JADX WARN: Code duplicated, block: B:136:0x019c  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x0204  */
    /* JADX WARN: Code duplicated, block: B:157:0x021e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0229  */
    /* JADX WARN: Code duplicated, block: B:165:0x0231  */
    /* JADX WARN: Code duplicated, block: B:166:0x0248  */
    /* JADX WARN: Code duplicated, block: B:169:0x0263  */
    /* JADX WARN: Code duplicated, block: B:171:0x0269  */
    /* JADX WARN: Code duplicated, block: B:177:0x0279  */
    /* JADX WARN: Code duplicated, block: B:179:0x027f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0292 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x0299  */
    /* JADX WARN: Code duplicated, block: B:190:0x02be  */
    /* JADX WARN: Code duplicated, block: B:191:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:197:0x0305  */
    /* JADX WARN: Code duplicated, block: B:199:0x0311  */
    /* JADX WARN: Code duplicated, block: B:201:0x0322  */
    /* JADX WARN: Code duplicated, block: B:204:0x0374  */
    /* JADX WARN: Code duplicated, block: B:207:0x0383  */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:96:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0100  */
    /* JADX INFO: renamed from: c */
    public static final void m7857c(final w73 w73Var, ob5 ob5Var, boolean z, k78 k78Var, g21 g21Var, j21 j21Var, wy0 wy0Var, iw5 iw5Var, n83 n83Var, k93 k93Var, int i, int i2) {
        int i3;
        boolean z2;
        k78 k78VarM8320a;
        g21 g21VarM4359b;
        j21 j21Var2;
        int i4;
        wy0 wy0Var2;
        int i5;
        int i6;
        iw5 iw5Var2;
        int i7;
        int i8;
        boolean z3;
        boolean z4;
        k78 k78Var2;
        wy0 wy0Var3;
        iw5 iw5Var3;
        j21 j21Var3;
        g21 g21Var2;
        hj7 hj7VarM6095u;
        Object objM6051Q;
        Object obj;
        ee5 ee5Var;
        long j;
        long j2;
        Object objM6051Q2;
        de8 de8Var;
        boolean zM6070f;
        float f;
        Object objM6051Q3;
        a14 a14Var;
        float f2;
        Object objM6051Q4;
        C0585pr c0585pr;
        boolean zM6074h;
        Object objM6051Q5;
        j21 j21Var4;
        final boolean z5;
        C0255gt c0255gt;
        final float f3;
        Object objM6051Q6;
        final ee5 ee5Var2;
        Object objM6051Q7;
        int i9;
        ob5 ob5Var2 = ob5Var;
        k93Var.m6067d0(-1310015664);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var2) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= k93Var.m6072g(z2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    k78VarM8320a = k78Var;
                    int i11 = k93Var.m6070f(k78VarM8320a) ? 2048 : 1024;
                    i3 |= i11;
                } else {
                    k78VarM8320a = k78Var;
                }
                i3 |= i11;
            } else {
                k78VarM8320a = k78Var;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    g21VarM4359b = g21Var;
                    int i12 = k93Var.m6070f(g21VarM4359b) ? 16384 : 8192;
                    i3 |= i12;
                } else {
                    g21VarM4359b = g21Var;
                }
                i3 |= i12;
            } else {
                g21VarM4359b = g21Var;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    j21Var2 = j21Var;
                    int i13 = k93Var.m6070f(j21Var2) ? 131072 : 65536;
                    i3 |= i13;
                } else {
                    j21Var2 = j21Var;
                }
                i3 |= i13;
            } else {
                j21Var2 = j21Var;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    wy0Var2 = wy0Var;
                    if (k93Var.m6070f(wy0Var2)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 128;
                if (i6 != 0) {
                    i3 |= 12582912;
                    iw5Var2 = iw5Var;
                } else {
                    iw5Var2 = iw5Var;
                    if ((i & 12582912) == 0) {
                        if (k93Var.m6070f(iw5Var2)) {
                            i7 = 8388608;
                        } else {
                            i7 = 4194304;
                        }
                        i3 |= i7;
                    }
                }
                if ((i2 & 256) != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (k93Var.m6070f(null)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i3 |= i8;
                }
                if ((805306368 & i) == 0) {
                    if (k93Var.m6074h(n83Var)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i3 |= i9;
                }
                if ((i3 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i3 & 1, z3)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0 || k93Var.m6036B()) {
                        if (i10 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 8) != 0) {
                            iw5 iw5Var4 = h21.f12063a;
                            i3 &= -7169;
                            k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                        }
                        if ((i2 & 16) != 0) {
                            iw5 iw5Var5 = h21.f12063a;
                            i3 &= -57345;
                            g21VarM4359b = h21.m4359b(((e15) k93Var.m6078j(h15.f12043a)).f7018a);
                        }
                        if ((i2 & 32) != 0) {
                            iw5 iw5Var6 = h21.f12063a;
                            j21Var2 = new j21(l14.f18928x);
                            i3 &= -458753;
                        }
                        if (i4 != 0) {
                            wy0Var2 = null;
                        }
                        if (i6 != 0) {
                            iw5Var2 = h21.f12063a;
                        }
                    } else {
                        k93Var.m6056W();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                    }
                    final wy0 wy0Var4 = wy0Var2;
                    final k78 k78Var3 = k78VarM8320a;
                    k93Var.m6091q();
                    k93Var.m6065c0(1691726283);
                    objM6051Q = k93Var.m6051Q();
                    obj = ti1.f33974a;
                    if (objM6051Q == obj) {
                        objM6051Q = new ee5();
                        k93Var.m6083l0(objM6051Q);
                    }
                    ee5Var = (ee5) objM6051Q;
                    k93Var.m6090p(false);
                    if (z2) {
                        j = g21VarM4359b.f10371a;
                    } else {
                        j = g21VarM4359b.f10373c;
                    }
                    iw5 iw5Var7 = iw5Var2;
                    if (z2) {
                        j2 = g21VarM4359b.f10372b;
                    } else {
                        j2 = g21VarM4359b.f10374d;
                    }
                    if (j21Var2 == null) {
                        k93Var.m6065c0(1691909926);
                        k93Var.m6090p(false);
                        j = j;
                        ee5Var = ee5Var;
                        j2 = j2;
                        z5 = z2;
                        j21Var4 = j21Var2;
                        c0255gt = null;
                        f = 0.0f;
                    } else {
                        k93Var.m6065c0(-499611589);
                        int i14 = ((i3 >> 6) & 14) | ((i3 >> 9) & 896);
                        objM6051Q2 = k93Var.m6051Q();
                        if (objM6051Q2 == obj) {
                            objM6051Q2 = new de8();
                            k93Var.m6083l0(objM6051Q2);
                        }
                        de8Var = (de8) objM6051Q2;
                        zM6070f = k93Var.m6070f(ee5Var);
                        f = 0.0f;
                        objM6051Q3 = k93Var.m6051Q();
                        if (zM6070f || objM6051Q3 == obj) {
                            objM6051Q3 = new C0520o(ee5Var, de8Var, null, (byte) 22);
                            k93Var.m6083l0(objM6051Q3);
                        }
                        ni0.m7556k((m83) objM6051Q3, k93Var, ee5Var);
                        a14Var = (a14) xb1.m12068s0(de8Var);
                        if (z2 || (a14Var instanceof d37) || !(a14Var instanceof sk3)) {
                            f2 = 0.0f;
                        } else {
                            f2 = j21Var2.f15558a;
                        }
                        objM6051Q4 = k93Var.m6051Q();
                        if (objM6051Q4 == obj) {
                            objM6051Q4 = new C0585pr(new gb2(f2), kg3.f17823D, null, 12);
                            k93Var.m6083l0(objM6051Q4);
                        }
                        c0585pr = (C0585pr) objM6051Q4;
                        gb2 gb2Var = new gb2(f2);
                        zM6074h = k93Var.m6074h(c0585pr) | k93Var.m6064c(f2) | ((((i14 & 14) ^ 6) <= 4 && k93Var.m6072g(z2)) || (i14 & 6) == 4) | ((((i14 & 896) ^ 384) <= 256 && k93Var.m6070f(j21Var2)) || (i14 & 384) == 256) | k93Var.m6074h(a14Var);
                        objM6051Q5 = k93Var.m6051Q();
                        if (!zM6074h || objM6051Q5 == obj) {
                            boolean z6 = z2;
                            j21Var4 = j21Var2;
                            objM6051Q5 = new i21(c0585pr, f2, z6, j21Var4, a14Var, null);
                            z5 = z6;
                            k93Var.m6083l0(objM6051Q5);
                        } else {
                            z5 = z2;
                            j21Var4 = j21Var2;
                        }
                        ni0.m7556k((m83) objM6051Q5, k93Var, gb2Var);
                        c0255gt = c0585pr.f27702c;
                        k93Var.m6090p(false);
                    }
                    if (c0255gt != null) {
                        f3 = ((gb2) c0255gt.f11763j.getValue()).f10801i;
                    } else {
                        f3 = f;
                    }
                    objM6051Q6 = k93Var.m6051Q();
                    if (objM6051Q6 == obj) {
                        objM6051Q6 = new op0((byte) 24);
                        k93Var.m6083l0(objM6051Q6);
                    }
                    ob5Var2 = ob5Var;
                    final ob5 ob5VarM2744b = e38.m2744b(ob5Var2, false, (y73) objM6051Q6);
                    long j3 = j2;
                    final bh1 bh1VarM2831y = e72.m2831y(-535639973, new C0052bb(j3, iw5Var7, n83Var, (byte) 2), k93Var);
                    we2 we2Var = to8.f34462a;
                    if (ee5Var == null) {
                        k93Var.m6065c0(-1701074900);
                        objM6051Q7 = k93Var.m6051Q();
                        if (objM6051Q7 == obj) {
                            objM6051Q7 = new ee5();
                            k93Var.m6083l0(objM6051Q7);
                        }
                        k93Var.m6090p(false);
                        ee5Var2 = (ee5) objM6051Q7;
                    } else {
                        k93Var.m6065c0(2023335947);
                        k93Var.m6090p(false);
                        ee5Var2 = ee5Var;
                    }
                    cb7 cb7Var = to8.f34462a;
                    final float f4 = ((gb2) k93Var.m6078j(cb7Var)).f10801i + f;
                    final long j4 = j;
                    yb4.m12573c(new fb7[]{xl1.f40532a.mo1659a(new bc1(j3)), cb7Var.mo1659a(new gb2(f4))}, e72.m2831y(849208527, new m83() { // from class: so8
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj2, Object obj3) {
                            k93 k93Var2 = (k93) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                                ik3 ik3Var = e14.f7015a;
                                ob5 ob5VarMo6714D = ds7.m2497p(to8.m10352b(ob5VarM2744b.mo6714D(va5.f36806i), k78Var3, to8.m10353c(j4, f4, k93Var2), wy0Var4, ((e42) k93Var2.m6078j(oj1.f25525h)).mo859r0(f3)), ee5Var2, qr7.m8924a(7, 0.0f), z5, null, w73Var, 24).mo6714D(new l91(new op0((byte) 26)));
                                s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                                int iHashCode = Long.hashCode(k93Var2.f17470T);
                                n16 n16VarM6082l = k93Var2.m6082l();
                                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
                                ni1.f23866d.getClass();
                                k93Var2.m6071f0();
                                if (k93Var2.f17469S) {
                                    k93Var2.m6080k(te4.f33812a0);
                                } else {
                                    k93Var2.m6089o0();
                                }
                                tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                                tt4.m10369D(k93Var2);
                                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                                ml1.m7230r(0, bh1VarM2831y, k93Var2, true);
                            } else {
                                k93Var2.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var), k93Var, 56);
                    iw5Var3 = iw5Var7;
                    k78Var2 = k78Var3;
                    wy0Var3 = wy0Var4;
                    z4 = z5;
                    j21Var3 = j21Var4;
                } else {
                    k93Var.m6056W();
                    z4 = z2;
                    k78Var2 = k78VarM8320a;
                    wy0Var3 = wy0Var2;
                    iw5Var3 = iw5Var2;
                    j21Var3 = j21Var2;
                }
                g21Var2 = g21VarM4359b;
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m21(w73Var, ob5Var2, z4, k78Var2, g21Var2, j21Var3, wy0Var3, iw5Var3, n83Var, i, i2);
                }
            }
            i3 |= 1572864;
            wy0Var2 = wy0Var;
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
                iw5Var2 = iw5Var;
            } else {
                iw5Var2 = iw5Var;
                if ((i & 12582912) == 0) {
                    if (k93Var.m6070f(iw5Var2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            if ((i2 & 256) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (k93Var.m6070f(null)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i3 |= i8;
            }
            if ((805306368 & i) == 0) {
                if (k93Var.m6074h(n83Var)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((i3 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i3 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        iw5 iw5Var8 = h21.f12063a;
                        i3 &= -7169;
                        k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                    }
                    if ((i2 & 16) != 0) {
                        iw5 iw5Var9 = h21.f12063a;
                        i3 &= -57345;
                        g21VarM4359b = h21.m4359b(((e15) k93Var.m6078j(h15.f12043a)).f7018a);
                    }
                    if ((i2 & 32) != 0) {
                        iw5 iw5Var10 = h21.f12063a;
                        j21Var2 = new j21(l14.f18928x);
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        wy0Var2 = null;
                    }
                    if (i6 != 0) {
                        iw5Var2 = h21.f12063a;
                    }
                } else {
                    if (i10 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        iw5 iw5Var11 = h21.f12063a;
                        i3 &= -7169;
                        k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                    }
                    if ((i2 & 16) != 0) {
                        iw5 iw5Var12 = h21.f12063a;
                        i3 &= -57345;
                        g21VarM4359b = h21.m4359b(((e15) k93Var.m6078j(h15.f12043a)).f7018a);
                    }
                    if ((i2 & 32) != 0) {
                        iw5 iw5Var13 = h21.f12063a;
                        j21Var2 = new j21(l14.f18928x);
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        wy0Var2 = null;
                    }
                    if (i6 != 0) {
                        iw5Var2 = h21.f12063a;
                    }
                }
                final wy0 wy0Var5 = wy0Var2;
                final k78 k78Var4 = k78VarM8320a;
                k93Var.m6091q();
                k93Var.m6065c0(1691726283);
                objM6051Q = k93Var.m6051Q();
                obj = ti1.f33974a;
                if (objM6051Q == obj) {
                    objM6051Q = new ee5();
                    k93Var.m6083l0(objM6051Q);
                }
                ee5Var = (ee5) objM6051Q;
                k93Var.m6090p(false);
                if (z2) {
                    j = g21VarM4359b.f10371a;
                } else {
                    j = g21VarM4359b.f10373c;
                }
                iw5 iw5Var14 = iw5Var2;
                if (z2) {
                    j2 = g21VarM4359b.f10372b;
                } else {
                    j2 = g21VarM4359b.f10374d;
                }
                if (j21Var2 == null) {
                    k93Var.m6065c0(1691909926);
                    k93Var.m6090p(false);
                    j = j;
                    ee5Var = ee5Var;
                    j2 = j2;
                    z5 = z2;
                    j21Var4 = j21Var2;
                    c0255gt = null;
                    f = 0.0f;
                } else {
                    k93Var.m6065c0(-499611589);
                    int i15 = ((i3 >> 6) & 14) | ((i3 >> 9) & 896);
                    objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == obj) {
                        objM6051Q2 = new de8();
                        k93Var.m6083l0(objM6051Q2);
                    }
                    de8Var = (de8) objM6051Q2;
                    zM6070f = k93Var.m6070f(ee5Var);
                    f = 0.0f;
                    objM6051Q3 = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q3 = new C0520o(ee5Var, de8Var, null, (byte) 22);
                        k93Var.m6083l0(objM6051Q3);
                    } else {
                        objM6051Q3 = new C0520o(ee5Var, de8Var, null, (byte) 22);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    ni0.m7556k((m83) objM6051Q3, k93Var, ee5Var);
                    a14Var = (a14) xb1.m12068s0(de8Var);
                    if (z2) {
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objM6051Q4 = k93Var.m6051Q();
                    if (objM6051Q4 == obj) {
                        objM6051Q4 = new C0585pr(new gb2(f2), kg3.f17823D, null, 12);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    c0585pr = (C0585pr) objM6051Q4;
                    gb2 gb2Var2 = new gb2(f2);
                    zM6074h = k93Var.m6074h(c0585pr) | k93Var.m6064c(f2) | ((((i15 & 14) ^ 6) <= 4 && k93Var.m6072g(z2)) || (i15 & 6) == 4) | ((((i15 & 896) ^ 384) <= 256 && k93Var.m6070f(j21Var2)) || (i15 & 384) == 256) | k93Var.m6074h(a14Var);
                    objM6051Q5 = k93Var.m6051Q();
                    if (zM6074h) {
                        boolean z7 = z2;
                        j21Var4 = j21Var2;
                        objM6051Q5 = new i21(c0585pr, f2, z7, j21Var4, a14Var, null);
                        z5 = z7;
                        k93Var.m6083l0(objM6051Q5);
                    } else {
                        boolean z8 = z2;
                        j21Var4 = j21Var2;
                        objM6051Q5 = new i21(c0585pr, f2, z8, j21Var4, a14Var, null);
                        z5 = z8;
                        k93Var.m6083l0(objM6051Q5);
                    }
                    ni0.m7556k((m83) objM6051Q5, k93Var, gb2Var2);
                    c0255gt = c0585pr.f27702c;
                    k93Var.m6090p(false);
                }
                if (c0255gt != null) {
                    f3 = ((gb2) c0255gt.f11763j.getValue()).f10801i;
                } else {
                    f3 = f;
                }
                objM6051Q6 = k93Var.m6051Q();
                if (objM6051Q6 == obj) {
                    objM6051Q6 = new op0((byte) 24);
                    k93Var.m6083l0(objM6051Q6);
                }
                ob5Var2 = ob5Var;
                final ob5 ob5VarM2744b2 = e38.m2744b(ob5Var2, false, (y73) objM6051Q6);
                long j5 = j2;
                final bh1 bh1VarM2831y2 = e72.m2831y(-535639973, new C0052bb(j5, iw5Var14, n83Var, (byte) 2), k93Var);
                we2 we2Var2 = to8.f34462a;
                if (ee5Var == null) {
                    k93Var.m6065c0(-1701074900);
                    objM6051Q7 = k93Var.m6051Q();
                    if (objM6051Q7 == obj) {
                        objM6051Q7 = new ee5();
                        k93Var.m6083l0(objM6051Q7);
                    }
                    k93Var.m6090p(false);
                    ee5Var2 = (ee5) objM6051Q7;
                } else {
                    k93Var.m6065c0(2023335947);
                    k93Var.m6090p(false);
                    ee5Var2 = ee5Var;
                }
                cb7 cb7Var2 = to8.f34462a;
                final float f5 = ((gb2) k93Var.m6078j(cb7Var2)).f10801i + f;
                final long j6 = j;
                yb4.m12573c(new fb7[]{xl1.f40532a.mo1659a(new bc1(j5)), cb7Var2.mo1659a(new gb2(f5))}, e72.m2831y(849208527, new m83() { // from class: so8
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        k93 k93Var2 = (k93) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                            ik3 ik3Var = e14.f7015a;
                            ob5 ob5VarMo6714D = ds7.m2497p(to8.m10352b(ob5VarM2744b2.mo6714D(va5.f36806i), k78Var4, to8.m10353c(j6, f5, k93Var2), wy0Var5, ((e42) k93Var2.m6078j(oj1.f25525h)).mo859r0(f3)), ee5Var2, qr7.m8924a(7, 0.0f), z5, null, w73Var, 24).mo6714D(new l91(new op0((byte) 26)));
                            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                            int iHashCode = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l = k93Var2.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
                            ni1.f23866d.getClass();
                            k93Var2.m6071f0();
                            if (k93Var2.f17469S) {
                                k93Var2.m6080k(te4.f33812a0);
                            } else {
                                k93Var2.m6089o0();
                            }
                            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                            tt4.m10369D(k93Var2);
                            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                            ml1.m7230r(0, bh1VarM2831y2, k93Var2, true);
                        } else {
                            k93Var2.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var), k93Var, 56);
                iw5Var3 = iw5Var14;
                k78Var2 = k78Var4;
                wy0Var3 = wy0Var5;
                z4 = z5;
                j21Var3 = j21Var4;
            } else {
                k93Var.m6056W();
                z4 = z2;
                k78Var2 = k78VarM8320a;
                wy0Var3 = wy0Var2;
                iw5Var3 = iw5Var2;
                j21Var3 = j21Var2;
            }
            g21Var2 = g21VarM4359b;
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m21(w73Var, ob5Var2, z4, k78Var2, g21Var2, j21Var3, wy0Var3, iw5Var3, n83Var, i, i2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                k78VarM8320a = k78Var;
                if (k93Var.m6070f(k78VarM8320a)) {
                }
                i3 |= i11;
            } else {
                k78VarM8320a = k78Var;
            }
            i3 |= i11;
        } else {
            k78VarM8320a = k78Var;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                g21VarM4359b = g21Var;
                if (k93Var.m6070f(g21VarM4359b)) {
                }
                i3 |= i12;
            } else {
                g21VarM4359b = g21Var;
            }
            i3 |= i12;
        } else {
            g21VarM4359b = g21Var;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                j21Var2 = j21Var;
                if (k93Var.m6070f(j21Var2)) {
                }
                i3 |= i13;
            } else {
                j21Var2 = j21Var;
            }
            i3 |= i13;
        } else {
            j21Var2 = j21Var;
        }
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                wy0Var2 = wy0Var;
                if (k93Var.m6070f(wy0Var2)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
                iw5Var2 = iw5Var;
            } else {
                iw5Var2 = iw5Var;
                if ((i & 12582912) == 0) {
                    if (k93Var.m6070f(iw5Var2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            if ((i2 & 256) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (k93Var.m6070f(null)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i3 |= i8;
            }
            if ((805306368 & i) == 0) {
                if (k93Var.m6074h(n83Var)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((i3 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i3 & 1, z3)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        iw5 iw5Var15 = h21.f12063a;
                        i3 &= -7169;
                        k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                    }
                    if ((i2 & 16) != 0) {
                        iw5 iw5Var16 = h21.f12063a;
                        i3 &= -57345;
                        g21VarM4359b = h21.m4359b(((e15) k93Var.m6078j(h15.f12043a)).f7018a);
                    }
                    if ((i2 & 32) != 0) {
                        iw5 iw5Var17 = h21.f12063a;
                        j21Var2 = new j21(l14.f18928x);
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        wy0Var2 = null;
                    }
                    if (i6 != 0) {
                        iw5Var2 = h21.f12063a;
                    }
                } else {
                    if (i10 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 8) != 0) {
                        iw5 iw5Var18 = h21.f12063a;
                        i3 &= -7169;
                        k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                    }
                    if ((i2 & 16) != 0) {
                        iw5 iw5Var19 = h21.f12063a;
                        i3 &= -57345;
                        g21VarM4359b = h21.m4359b(((e15) k93Var.m6078j(h15.f12043a)).f7018a);
                    }
                    if ((i2 & 32) != 0) {
                        iw5 iw5Var110 = h21.f12063a;
                        j21Var2 = new j21(l14.f18928x);
                        i3 &= -458753;
                    }
                    if (i4 != 0) {
                        wy0Var2 = null;
                    }
                    if (i6 != 0) {
                        iw5Var2 = h21.f12063a;
                    }
                }
                final wy0 wy0Var6 = wy0Var2;
                final k78 k78Var5 = k78VarM8320a;
                k93Var.m6091q();
                k93Var.m6065c0(1691726283);
                objM6051Q = k93Var.m6051Q();
                obj = ti1.f33974a;
                if (objM6051Q == obj) {
                    objM6051Q = new ee5();
                    k93Var.m6083l0(objM6051Q);
                }
                ee5Var = (ee5) objM6051Q;
                k93Var.m6090p(false);
                if (z2) {
                    j = g21VarM4359b.f10371a;
                } else {
                    j = g21VarM4359b.f10373c;
                }
                iw5 iw5Var111 = iw5Var2;
                if (z2) {
                    j2 = g21VarM4359b.f10372b;
                } else {
                    j2 = g21VarM4359b.f10374d;
                }
                if (j21Var2 == null) {
                    k93Var.m6065c0(1691909926);
                    k93Var.m6090p(false);
                    j = j;
                    ee5Var = ee5Var;
                    j2 = j2;
                    z5 = z2;
                    j21Var4 = j21Var2;
                    c0255gt = null;
                    f = 0.0f;
                } else {
                    k93Var.m6065c0(-499611589);
                    int i16 = ((i3 >> 6) & 14) | ((i3 >> 9) & 896);
                    objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == obj) {
                        objM6051Q2 = new de8();
                        k93Var.m6083l0(objM6051Q2);
                    }
                    de8Var = (de8) objM6051Q2;
                    zM6070f = k93Var.m6070f(ee5Var);
                    f = 0.0f;
                    objM6051Q3 = k93Var.m6051Q();
                    if (zM6070f) {
                        objM6051Q3 = new C0520o(ee5Var, de8Var, null, (byte) 22);
                        k93Var.m6083l0(objM6051Q3);
                    } else {
                        objM6051Q3 = new C0520o(ee5Var, de8Var, null, (byte) 22);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    ni0.m7556k((m83) objM6051Q3, k93Var, ee5Var);
                    a14Var = (a14) xb1.m12068s0(de8Var);
                    if (z2) {
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objM6051Q4 = k93Var.m6051Q();
                    if (objM6051Q4 == obj) {
                        objM6051Q4 = new C0585pr(new gb2(f2), kg3.f17823D, null, 12);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    c0585pr = (C0585pr) objM6051Q4;
                    gb2 gb2Var3 = new gb2(f2);
                    zM6074h = k93Var.m6074h(c0585pr) | k93Var.m6064c(f2) | ((((i16 & 14) ^ 6) <= 4 && k93Var.m6072g(z2)) || (i16 & 6) == 4) | ((((i16 & 896) ^ 384) <= 256 && k93Var.m6070f(j21Var2)) || (i16 & 384) == 256) | k93Var.m6074h(a14Var);
                    objM6051Q5 = k93Var.m6051Q();
                    if (zM6074h) {
                        boolean z9 = z2;
                        j21Var4 = j21Var2;
                        objM6051Q5 = new i21(c0585pr, f2, z9, j21Var4, a14Var, null);
                        z5 = z9;
                        k93Var.m6083l0(objM6051Q5);
                    } else {
                        boolean z10 = z2;
                        j21Var4 = j21Var2;
                        objM6051Q5 = new i21(c0585pr, f2, z10, j21Var4, a14Var, null);
                        z5 = z10;
                        k93Var.m6083l0(objM6051Q5);
                    }
                    ni0.m7556k((m83) objM6051Q5, k93Var, gb2Var3);
                    c0255gt = c0585pr.f27702c;
                    k93Var.m6090p(false);
                }
                if (c0255gt != null) {
                    f3 = ((gb2) c0255gt.f11763j.getValue()).f10801i;
                } else {
                    f3 = f;
                }
                objM6051Q6 = k93Var.m6051Q();
                if (objM6051Q6 == obj) {
                    objM6051Q6 = new op0((byte) 24);
                    k93Var.m6083l0(objM6051Q6);
                }
                ob5Var2 = ob5Var;
                final ob5 ob5VarM2744b3 = e38.m2744b(ob5Var2, false, (y73) objM6051Q6);
                long j7 = j2;
                final bh1 bh1VarM2831y3 = e72.m2831y(-535639973, new C0052bb(j7, iw5Var111, n83Var, (byte) 2), k93Var);
                we2 we2Var3 = to8.f34462a;
                if (ee5Var == null) {
                    k93Var.m6065c0(-1701074900);
                    objM6051Q7 = k93Var.m6051Q();
                    if (objM6051Q7 == obj) {
                        objM6051Q7 = new ee5();
                        k93Var.m6083l0(objM6051Q7);
                    }
                    k93Var.m6090p(false);
                    ee5Var2 = (ee5) objM6051Q7;
                } else {
                    k93Var.m6065c0(2023335947);
                    k93Var.m6090p(false);
                    ee5Var2 = ee5Var;
                }
                cb7 cb7Var3 = to8.f34462a;
                final float f6 = ((gb2) k93Var.m6078j(cb7Var3)).f10801i + f;
                final long j8 = j;
                yb4.m12573c(new fb7[]{xl1.f40532a.mo1659a(new bc1(j7)), cb7Var3.mo1659a(new gb2(f6))}, e72.m2831y(849208527, new m83() { // from class: so8
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        k93 k93Var2 = (k93) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                            ik3 ik3Var = e14.f7015a;
                            ob5 ob5VarMo6714D = ds7.m2497p(to8.m10352b(ob5VarM2744b3.mo6714D(va5.f36806i), k78Var5, to8.m10353c(j8, f6, k93Var2), wy0Var6, ((e42) k93Var2.m6078j(oj1.f25525h)).mo859r0(f3)), ee5Var2, qr7.m8924a(7, 0.0f), z5, null, w73Var, 24).mo6714D(new l91(new op0((byte) 26)));
                            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                            int iHashCode = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l = k93Var2.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
                            ni1.f23866d.getClass();
                            k93Var2.m6071f0();
                            if (k93Var2.f17469S) {
                                k93Var2.m6080k(te4.f33812a0);
                            } else {
                                k93Var2.m6089o0();
                            }
                            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                            tt4.m10369D(k93Var2);
                            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                            ml1.m7230r(0, bh1VarM2831y3, k93Var2, true);
                        } else {
                            k93Var2.m6056W();
                        }
                        return dc9.f5870a;
                    }
                }, k93Var), k93Var, 56);
                iw5Var3 = iw5Var111;
                k78Var2 = k78Var5;
                wy0Var3 = wy0Var6;
                z4 = z5;
                j21Var3 = j21Var4;
            } else {
                k93Var.m6056W();
                z4 = z2;
                k78Var2 = k78VarM8320a;
                wy0Var3 = wy0Var2;
                iw5Var3 = iw5Var2;
                j21Var3 = j21Var2;
            }
            g21Var2 = g21VarM4359b;
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m21(w73Var, ob5Var2, z4, k78Var2, g21Var2, j21Var3, wy0Var3, iw5Var3, n83Var, i, i2);
            }
        }
        i3 |= 1572864;
        wy0Var2 = wy0Var;
        i6 = i2 & 128;
        if (i6 != 0) {
            i3 |= 12582912;
            iw5Var2 = iw5Var;
        } else {
            iw5Var2 = iw5Var;
            if ((i & 12582912) == 0) {
                if (k93Var.m6070f(iw5Var2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
        }
        if ((i2 & 256) != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (k93Var.m6070f(null)) {
                i8 = 67108864;
            } else {
                i8 = 33554432;
            }
            i3 |= i8;
        }
        if ((805306368 & i) == 0) {
            if (k93Var.m6074h(n83Var)) {
                i9 = 536870912;
            } else {
                i9 = 268435456;
            }
            i3 |= i9;
        }
        if ((i3 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i3 & 1, z3)) {
            k93Var.m6058Y();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    z2 = true;
                }
                if ((i2 & 8) != 0) {
                    iw5 iw5Var112 = h21.f12063a;
                    i3 &= -7169;
                    k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                }
                if ((i2 & 16) != 0) {
                    iw5 iw5Var113 = h21.f12063a;
                    i3 &= -57345;
                    g21VarM4359b = h21.m4359b(((e15) k93Var.m6078j(h15.f12043a)).f7018a);
                }
                if ((i2 & 32) != 0) {
                    iw5 iw5Var114 = h21.f12063a;
                    j21Var2 = new j21(l14.f18928x);
                    i3 &= -458753;
                }
                if (i4 != 0) {
                    wy0Var2 = null;
                }
                if (i6 != 0) {
                    iw5Var2 = h21.f12063a;
                }
            } else {
                if (i10 != 0) {
                    z2 = true;
                }
                if ((i2 & 8) != 0) {
                    iw5 iw5Var115 = h21.f12063a;
                    i3 &= -7169;
                    k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                }
                if ((i2 & 16) != 0) {
                    iw5 iw5Var116 = h21.f12063a;
                    i3 &= -57345;
                    g21VarM4359b = h21.m4359b(((e15) k93Var.m6078j(h15.f12043a)).f7018a);
                }
                if ((i2 & 32) != 0) {
                    iw5 iw5Var117 = h21.f12063a;
                    j21Var2 = new j21(l14.f18928x);
                    i3 &= -458753;
                }
                if (i4 != 0) {
                    wy0Var2 = null;
                }
                if (i6 != 0) {
                    iw5Var2 = h21.f12063a;
                }
            }
            final wy0 wy0Var7 = wy0Var2;
            final k78 k78Var6 = k78VarM8320a;
            k93Var.m6091q();
            k93Var.m6065c0(1691726283);
            objM6051Q = k93Var.m6051Q();
            obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new ee5();
                k93Var.m6083l0(objM6051Q);
            }
            ee5Var = (ee5) objM6051Q;
            k93Var.m6090p(false);
            if (z2) {
                j = g21VarM4359b.f10371a;
            } else {
                j = g21VarM4359b.f10373c;
            }
            iw5 iw5Var118 = iw5Var2;
            if (z2) {
                j2 = g21VarM4359b.f10372b;
            } else {
                j2 = g21VarM4359b.f10374d;
            }
            if (j21Var2 == null) {
                k93Var.m6065c0(1691909926);
                k93Var.m6090p(false);
                j = j;
                ee5Var = ee5Var;
                j2 = j2;
                z5 = z2;
                j21Var4 = j21Var2;
                c0255gt = null;
                f = 0.0f;
            } else {
                k93Var.m6065c0(-499611589);
                int i17 = ((i3 >> 6) & 14) | ((i3 >> 9) & 896);
                objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == obj) {
                    objM6051Q2 = new de8();
                    k93Var.m6083l0(objM6051Q2);
                }
                de8Var = (de8) objM6051Q2;
                zM6070f = k93Var.m6070f(ee5Var);
                f = 0.0f;
                objM6051Q3 = k93Var.m6051Q();
                if (zM6070f) {
                    objM6051Q3 = new C0520o(ee5Var, de8Var, null, (byte) 22);
                    k93Var.m6083l0(objM6051Q3);
                } else {
                    objM6051Q3 = new C0520o(ee5Var, de8Var, null, (byte) 22);
                    k93Var.m6083l0(objM6051Q3);
                }
                ni0.m7556k((m83) objM6051Q3, k93Var, ee5Var);
                a14Var = (a14) xb1.m12068s0(de8Var);
                if (z2) {
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                }
                objM6051Q4 = k93Var.m6051Q();
                if (objM6051Q4 == obj) {
                    objM6051Q4 = new C0585pr(new gb2(f2), kg3.f17823D, null, 12);
                    k93Var.m6083l0(objM6051Q4);
                }
                c0585pr = (C0585pr) objM6051Q4;
                gb2 gb2Var4 = new gb2(f2);
                zM6074h = k93Var.m6074h(c0585pr) | k93Var.m6064c(f2) | ((((i17 & 14) ^ 6) <= 4 && k93Var.m6072g(z2)) || (i17 & 6) == 4) | ((((i17 & 896) ^ 384) <= 256 && k93Var.m6070f(j21Var2)) || (i17 & 384) == 256) | k93Var.m6074h(a14Var);
                objM6051Q5 = k93Var.m6051Q();
                if (zM6074h) {
                    boolean z11 = z2;
                    j21Var4 = j21Var2;
                    objM6051Q5 = new i21(c0585pr, f2, z11, j21Var4, a14Var, null);
                    z5 = z11;
                    k93Var.m6083l0(objM6051Q5);
                } else {
                    boolean z12 = z2;
                    j21Var4 = j21Var2;
                    objM6051Q5 = new i21(c0585pr, f2, z12, j21Var4, a14Var, null);
                    z5 = z12;
                    k93Var.m6083l0(objM6051Q5);
                }
                ni0.m7556k((m83) objM6051Q5, k93Var, gb2Var4);
                c0255gt = c0585pr.f27702c;
                k93Var.m6090p(false);
            }
            if (c0255gt != null) {
                f3 = ((gb2) c0255gt.f11763j.getValue()).f10801i;
            } else {
                f3 = f;
            }
            objM6051Q6 = k93Var.m6051Q();
            if (objM6051Q6 == obj) {
                objM6051Q6 = new op0((byte) 24);
                k93Var.m6083l0(objM6051Q6);
            }
            ob5Var2 = ob5Var;
            final ob5 ob5VarM2744b4 = e38.m2744b(ob5Var2, false, (y73) objM6051Q6);
            long j9 = j2;
            final bh1 bh1VarM2831y4 = e72.m2831y(-535639973, new C0052bb(j9, iw5Var118, n83Var, (byte) 2), k93Var);
            we2 we2Var4 = to8.f34462a;
            if (ee5Var == null) {
                k93Var.m6065c0(-1701074900);
                objM6051Q7 = k93Var.m6051Q();
                if (objM6051Q7 == obj) {
                    objM6051Q7 = new ee5();
                    k93Var.m6083l0(objM6051Q7);
                }
                k93Var.m6090p(false);
                ee5Var2 = (ee5) objM6051Q7;
            } else {
                k93Var.m6065c0(2023335947);
                k93Var.m6090p(false);
                ee5Var2 = ee5Var;
            }
            cb7 cb7Var4 = to8.f34462a;
            final float f7 = ((gb2) k93Var.m6078j(cb7Var4)).f10801i + f;
            final long j10 = j;
            yb4.m12573c(new fb7[]{xl1.f40532a.mo1659a(new bc1(j9)), cb7Var4.mo1659a(new gb2(f7))}, e72.m2831y(849208527, new m83() { // from class: so8
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    k93 k93Var2 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                        ik3 ik3Var = e14.f7015a;
                        ob5 ob5VarMo6714D = ds7.m2497p(to8.m10352b(ob5VarM2744b4.mo6714D(va5.f36806i), k78Var6, to8.m10353c(j10, f7, k93Var2), wy0Var7, ((e42) k93Var2.m6078j(oj1.f25525h)).mo859r0(f3)), ee5Var2, qr7.m8924a(7, 0.0f), z5, null, w73Var, 24).mo6714D(new l91(new op0((byte) 26)));
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(te4.f33812a0);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                        tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var2);
                        tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                        ml1.m7230r(0, bh1VarM2831y4, k93Var2, true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 56);
            iw5Var3 = iw5Var118;
            k78Var2 = k78Var6;
            wy0Var3 = wy0Var7;
            z4 = z5;
            j21Var3 = j21Var4;
        } else {
            k93Var.m6056W();
            z4 = z2;
            k78Var2 = k78VarM8320a;
            wy0Var3 = wy0Var2;
            iw5Var3 = iw5Var2;
            j21Var3 = j21Var2;
        }
        g21Var2 = g21VarM4359b;
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m21(w73Var, ob5Var2, z4, k78Var2, g21Var2, j21Var3, wy0Var3, iw5Var3, n83Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m7858d(w73 w73Var, ya2 ya2Var, k93 k93Var, int i) {
        ya2 ya2Var2;
        int i2;
        w73Var.getClass();
        k93Var.m6067d0(1920998708);
        int i3 = (k93Var.m6074h(w73Var) ? 4 : 2) | i | 16;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            k93Var.m6058Y();
            int i4 = i & 1;
            Object obj = ti1.f33974a;
            if (i4 == 0 || k93Var.m6036B()) {
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj) {
                    objM6051Q = ov6.m8183k(ya2.class, qx7VarM1626a, null, null, k93Var);
                }
                i2 = i3 & (-113);
                ya2Var2 = (ya2) objM6051Q;
            } else {
                k93Var.m6056W();
                i2 = i3 & (-113);
                ya2Var2 = ya2Var;
            }
            k93Var.m6091q();
            za2 za2Var = (za2) fy5.m3832u(ya2Var2.f41595f, k93Var, 0).getValue();
            if (za2Var == null) {
                k93Var.m6065c0(-1966517994);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1966517993);
                boolean zM6074h = k93Var.m6074h(ya2Var2);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6074h || objM6051Q2 == obj) {
                    objM6051Q2 = new e60(0, ya2Var2, ya2.class, "retryPricing", "retryPricing()V", 0, (byte) 23);
                    k93Var.m6083l0(objM6051Q2);
                }
                w73 w73Var2 = (w73) ((x83) objM6051Q2);
                boolean zM6074h2 = k93Var.m6074h(ya2Var2);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q3 == obj) {
                    Object e60Var = new e60(0, ya2Var2, ya2.class, "dismiss", "dismiss()V", 0, (byte) 24);
                    k93Var.m6083l0(e60Var);
                    objM6051Q3 = e60Var;
                }
                wa2.m11446e(za2Var, w73Var, w73Var2, (w73) ((x83) objM6051Q3), k93Var, (i2 << 3) & 112);
                k93Var.m6090p(false);
            }
        } else {
            k93Var.m6056W();
            ya2Var2 = ya2Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(w73Var, ya2Var2, i, (byte) 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0221  */
    /* JADX WARN: Code duplicated, block: B:143:0x022f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x0236  */
    /* JADX WARN: Code duplicated, block: B:159:0x0296  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:163:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:166:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:172:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:175:0x0307  */
    /* JADX WARN: Code duplicated, block: B:176:0x030a  */
    /* JADX WARN: Code duplicated, block: B:179:0x0311  */
    /* JADX INFO: renamed from: e */
    public static final void m7859e(final i73 i73Var, final g53 g53Var, final se7 se7Var, final x53 x53Var, final bh1 bh1Var, ob5 ob5Var, final int i, final xf6 xf6Var, final boolean z, k93 k93Var, final int i2) {
        int i3;
        int i4;
        boolean z2;
        final ob5 ob5Var2;
        hj7 hj7VarM6095u;
        m83 m83Var;
        final ob5 ob5Var3;
        final boolean z3;
        bf6 bf6Var;
        boolean z4;
        boolean zM6070f;
        Object objM6051Q;
        Long lM7064y;
        ef5 ef5Var;
        qn4 qn4VarMo1185g;
        boolean z5;
        boolean zM6072g;
        Object objM6051Q2;
        C0769up c0769up;
        ef5 ef5Var2;
        boolean z6;
        k93 k93Var2;
        float f;
        k93 k93Var3;
        final jg8 jg8VarM8873b;
        Object objM6051Q3;
        final boolean z7;
        boolean z8;
        bf6 bf6Var2 = xf6Var.f40242a;
        pe6 pe6Var = xf6Var.f40248g;
        l69 l69Var = i73Var.f13938b;
        g53Var.getClass();
        x53Var.getClass();
        k93Var.m6067d0(-1830557206);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? k93Var.m6070f(i73Var) : k93Var.m6074h(i73Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var.m6070f(g53Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? k93Var.m6070f(se7Var) : k93Var.m6074h(se7Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? k93Var.m6070f(x53Var) : k93Var.m6074h(x53Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= k93Var.m6074h(bh1Var) ? 16384 : 8192;
        }
        int i5 = i3 | 196608;
        if ((1572864 & i2) == 0) {
            i4 = i;
            i5 |= k93Var.m6066d(i4) ? 1048576 : 524288;
        } else {
            i4 = i;
        }
        if ((12582912 & i2) == 0) {
            i5 |= (16777216 & i2) == 0 ? k93Var.m6070f(xf6Var) : k93Var.m6074h(xf6Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            z2 = z;
            i5 |= k93Var.m6072g(z2) ? 67108864 : 33554432;
        } else {
            z2 = z;
        }
        int i6 = i5;
        if (k93Var.m6053T(i6 & 1, (i5 & 38347923) != 38347922)) {
            k93Var.m6058Y();
            int i7 = i2 & 1;
            ob5 ob5VarM2477S = lb5.f19503i;
            if (i7 == 0 || k93Var.m6036B()) {
                ob5Var3 = ob5VarM2477S;
            } else {
                k93Var.m6056W();
                ob5Var3 = ob5Var;
            }
            k93Var.m6091q();
            final j39 j39Var = i73Var.f13937a;
            if (j39Var == null) {
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u == null) {
                    return;
                }
                final byte b = 0;
                final int i8 = i4;
                final boolean z9 = z2;
                m83Var = new m83() { // from class: a63
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        byte b2 = b;
                        dc9 dc9Var = dc9.f5870a;
                        int i9 = i2;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iM4828F = i15.m4828F(i9 | 1);
                                o99.m7859e(i73Var, g53Var, se7Var, x53Var, bh1Var, ob5Var3, i8, xf6Var, z9, (k93) obj, iM4828F);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iM4828F2 = i15.m4828F(i9 | 1);
                                o99.m7859e(i73Var, g53Var, se7Var, x53Var, bh1Var, ob5Var3, i8, xf6Var, z9, (k93) obj, iM4828F2);
                                break;
                        }
                        return dc9Var;
                    }
                };
            } else {
                ob5 ob5Var4 = ob5Var3;
                String str = i73Var.f13947k;
                if (str == null) {
                    str = i73Var.f13940d;
                }
                final String str2 = str;
                if (l69Var != null) {
                    String str3 = l69Var.f19232e;
                    if (!ul8.m10755S(nl8.m7639L0(str3).toString(), "available", true)) {
                        if (!ul8.m10755S(nl8.m7639L0(str3).toString(), "not_found", true) && xf6Var.f40245d && pe6Var != null && z14.m12812k(xf6Var.f40243b, j39Var.f15651a)) {
                            String str4 = xf6Var.f40244c;
                            String lowerCase = nl8.m7639L0(j39Var.f15652b).toString().toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            if (z14.m12812k(str4, lowerCase)) {
                            }
                        }
                        z3 = false;
                    }
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i9 = i6 >> 6;
                int i10 = i9 & 14;
                final eh6 eh6VarM754R = b04.m754R(se7Var, k93Var, i10);
                boolean zM6070f2 = k93Var.m6070f(j39Var) | k93Var.m6070f(l69Var);
                Object objM6051Q4 = k93Var.m6051Q();
                C0769up c0769up2 = ti1.f33974a;
                if (zM6070f2 || objM6051Q4 == c0769up2) {
                    objM6051Q4 = f95.m3356x(j39Var, l69Var);
                    k93Var.m6083l0(objM6051Q4);
                }
                final ih6 ih6Var = (ih6) objM6051Q4;
                j39 j39Var2 = ih6Var.f14586a;
                final xc6 xc6VarM8964t = qu4.m8964t(new ox5(j39Var2.f15652b, j39Var2.f15651a), ih6Var, i, k93Var, ((i6 >> 12) & 896) | 27648, 0);
                boolean z10 = bf6Var2 == bf6.f2587k;
                String str5 = !z10 ? g53Var.f10519h : null;
                String str6 = xf6Var.f40243b;
                String str7 = xf6Var.f40244c;
                bf6 bf6Var3 = bf6.f2585i;
                boolean z11 = (bf6Var2 == bf6Var3 || pe6Var == 0 || !pe6Var.f27197b) ? false : true;
                int i11 = i10 ^ 6;
                if (i11 <= 4 || !k93Var.m6070f(se7Var)) {
                    bf6Var = bf6Var3;
                    if ((i9 & 6) != 4) {
                        z4 = false;
                    }
                    zM6070f = z4 | k93Var.m6070f(str6) | k93Var.m6070f(str7) | k93Var.m6072g(z11);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up2) {
                        sa6 sa6VarM5959p = k15.m5959p((sa6) se7Var.f32186i.getValue(), str6, str7);
                        if (z11 || sa6VarM5959p == null) {
                            lM7064y = null;
                        } else {
                            lM7064y = m15.m7064y(sa6VarM5959p);
                        }
                        objM6051Q = i15.m4847q(lM7064y);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ef5Var = (ef5) objM6051Q;
                    qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                    Object[] objArr = {se7Var, str6, str7, Boolean.valueOf(z11), qn4VarMo1185g};
                    z5 = z11;
                    zM6072g = k93Var.m6072g(z11) | k93Var.m6074h(qn4VarMo1185g) | ((i11 <= 4 && k93Var.m6074h(se7Var)) || (i9 & 6) == 4) | k93Var.m6070f(str6) | k93Var.m6070f(str7) | k93Var.m6070f(ef5Var);
                    objM6051Q2 = k93Var.m6051Q();
                    if (!zM6072g || objM6051Q2 == c0769up2) {
                        c0769up = c0769up2;
                        ef5Var2 = ef5Var;
                        z6 = true;
                        k93Var2 = k93Var;
                        pi3 pi3Var = new pi3(z5, qn4VarMo1185g, se7Var, str6, str7, ef5Var2, (nn1) null);
                        k93Var2.m6083l0(pi3Var);
                        objM6051Q2 = pi3Var;
                    } else {
                        c0769up = c0769up2;
                        ef5Var2 = ef5Var;
                        z6 = true;
                        k93Var2 = k93Var;
                    }
                    ni0.m7562n(objArr, (m83) objM6051Q2, k93Var2);
                    if (z10) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    k93Var3 = k93Var2;
                    jg8VarM8873b = AbstractC0622qr.m8873b(f, x11.m11780Q(400, 0, cf2.f4164a, 2), "playerLyricsFullscreen", k93Var3, 3072, 20);
                    objM6051Q3 = k93Var3.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = ae8.m271b(new h50(jg8VarM8873b, (byte) 8));
                        k93Var3.m6083l0(objM6051Q3);
                    }
                    jg8 jg8Var = (jg8) objM6051Q3;
                    if (z10 || ((Boolean) jg8Var.getValue()).booleanValue()) {
                        z7 = z6;
                    } else {
                        z7 = false;
                    }
                    ob5 ob5VarM5470z = j15.m5470z(j15.m5440H(ob8.m7960d(ob5Var4, 1.0f)));
                    if (bf6Var2 != bf6Var) {
                        z8 = z6;
                    } else {
                        z8 = false;
                    }
                    ob5 ob5VarM11134t = vv6.m11134t(ob5VarM5470z, z8, k93Var3);
                    if (z10) {
                        ob5VarM2477S = ds7.m2477S(ob5VarM2477S, "player_lyrics_fullscreen");
                    }
                    ob5 ob5VarMo6714D = ob5VarM11134t.mo6714D(ob5VarM2477S);
                    final ef5 ef5Var3 = ef5Var2;
                    final boolean z12 = z10;
                    final String str8 = str5;
                    C0863x8.m11953b(ob5VarMo6714D, null, e72.m2831y(-2126103340, new n83() { // from class: j63
                        /* JADX WARN: Code duplicated, block: B:161:0x087d  */
                        /* JADX WARN: Code duplicated, block: B:163:0x0895  */
                        /* JADX WARN: Code duplicated, block: B:166:0x08b0 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:167:0x08b2  */
                        /* JADX WARN: Code duplicated, block: B:168:0x08b9  */
                        /* JADX WARN: Code duplicated, block: B:173:0x08c9  */
                        /* JADX WARN: Code duplicated, block: B:178:0x08db  */
                        /* JADX WARN: Code duplicated, block: B:181:0x08ed  */
                        /* JADX WARN: Code duplicated, block: B:186:0x092e  */
                        /* JADX WARN: Code duplicated, block: B:190:0x0949  */
                        /* JADX WARN: Code duplicated, block: B:193:0x097d  */
                        /* JADX WARN: Code duplicated, block: B:196:0x0986  */
                        /* JADX WARN: Code duplicated, block: B:198:0x098a  */
                        /* JADX WARN: Code duplicated, block: B:201:0x0997  */
                        /* JADX WARN: Code duplicated, block: B:203:0x09db  */
                        /* JADX WARN: Code duplicated, block: B:204:0x09df  */
                        /* JADX WARN: Code duplicated, block: B:207:0x09fc  */
                        /* JADX WARN: Code duplicated, block: B:209:0x0a14  */
                        /* JADX WARN: Code duplicated, block: B:212:0x0a30  */
                        /* JADX WARN: Code duplicated, block: B:215:0x0a35  */
                        /* JADX WARN: Code duplicated, block: B:219:0x0a47  */
                        /* JADX WARN: Code duplicated, block: B:221:0x0a64  */
                        /* JADX WARN: Code duplicated, block: B:225:0x0a80  */
                        /* JADX WARN: Code duplicated, block: B:228:0x0a8e  */
                        /* JADX WARN: Code duplicated, block: B:229:0x0a91  */
                        /* JADX WARN: Code duplicated, block: B:232:0x0ad9  */
                        /* JADX WARN: Code duplicated, block: B:233:0x0adc  */
                        /* JADX WARN: Code duplicated, block: B:236:0x0b1d  */
                        /* JADX WARN: Code duplicated, block: B:237:0x0b21  */
                        /* JADX WARN: Code duplicated, block: B:240:0x0b5f  */
                        /* JADX WARN: Code duplicated, block: B:241:0x0b63  */
                        /* JADX WARN: Code duplicated, block: B:244:0x0b8f  */
                        /* JADX WARN: Code duplicated, block: B:246:0x0b93  */
                        /* JADX WARN: Code duplicated, block: B:247:0x0b96  */
                        /* JADX WARN: Code duplicated, block: B:251:0x0bcd  */
                        /* JADX WARN: Code duplicated, block: B:252:0x0bd4  */
                        /* JADX WARN: Code duplicated, block: B:255:0x0c4c A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:256:0x0c4e  */
                        /* JADX WARN: Code duplicated, block: B:259:0x0c5e  */
                        /* JADX WARN: Code duplicated, block: B:262:0x0c83 A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:263:0x0c85  */
                        /* JADX WARN: Code duplicated, block: B:266:0x0cd6  */
                        /* JADX WARN: Code duplicated, block: B:267:0x0cda  */
                        /* JADX WARN: Code duplicated, block: B:271:0x0cf3  */
                        /* JADX WARN: Code duplicated, block: B:274:0x0d70  */
                        /* JADX WARN: Code duplicated, block: B:277:0x0d75  */
                        /* JADX WARN: Code duplicated, block: B:281:0x0d87  */
                        /* JADX WARN: Code duplicated, block: B:284:0x0da6  */
                        /* JADX WARN: Code duplicated, block: B:285:0x0dab  */
                        /* JADX WARN: Code duplicated, block: B:288:0x0dbd  */
                        /* JADX WARN: Code duplicated, block: B:290:0x0dc0  */
                        /* JADX WARN: Code duplicated, block: B:292:0x0dc3  */
                        /* JADX WARN: Code duplicated, block: B:294:0x0dcf  */
                        /* JADX WARN: Code duplicated, block: B:296:0x0dd3  */
                        /* JADX WARN: Code duplicated, block: B:297:0x0ddc  */
                        /* JADX WARN: Code duplicated, block: B:300:0x0dfd A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:301:0x0dff  */
                        /* JADX WARN: Code duplicated, block: B:304:0x0e12  */
                        /* JADX WARN: Code duplicated, block: B:305:0x0e15  */
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj, Object obj2, Object obj3) {
                            float f2;
                            float f3;
                            Object objM6051Q5;
                            e03 e03Var;
                            x53 x53Var2;
                            C0769up c0769up3;
                            lb5 lb5Var;
                            ob5 ob5VarM8834C;
                            x53 x53Var3;
                            qh1 qh1Var;
                            boolean z13;
                            x53 x53Var4;
                            lb5 lb5Var2;
                            ob5 ob5VarM8834C2;
                            qh1 qh1Var2;
                            i73 i73Var2;
                            lb5 lb5Var3;
                            x53 x53Var5;
                            qh1 qh1Var3;
                            C0769up c0769up4;
                            j39 j39Var3;
                            j63 j63Var;
                            k93 k93Var4;
                            qh1 qh1Var4;
                            lx0 lx0Var;
                            C0769up c0769up5;
                            x53 x53Var6;
                            boolean z14;
                            Boolean bool;
                            l69 l69Var2;
                            String strM2880a;
                            Long lValueOf;
                            String strM7847R;
                            boolean zM6074h;
                            Object objM6051Q6;
                            w83 w83Var;
                            String strM7847R2;
                            boolean zM6074h2;
                            Object objM6051Q7;
                            C0769up c0769up6;
                            float f4;
                            x53 x53Var7;
                            C0769up c0769up7;
                            boolean zM6074h3;
                            Object objM6051Q8;
                            float f5;
                            C0769up c0769up8;
                            x53 x53Var8;
                            float f6;
                            boolean zM6074h4;
                            Object objM6051Q9;
                            C0769up c0769up9;
                            g53 g53Var2;
                            t96 t96Var;
                            pr3 pr3VarM8125e;
                            float f7;
                            boolean zM6074h5;
                            Object objM6051Q10;
                            w83 w83Var2;
                            float f8;
                            boolean zM6074h6;
                            Object objM6051Q11;
                            C0769up c0769up10;
                            pr3 pr3VarM8125e2;
                            boolean zM6074h7;
                            Object objM6051Q12;
                            x83 x83Var;
                            pr3 pr3VarM8918u;
                            int iOrdinal;
                            dl8 dl8Var;
                            boolean zM6074h8;
                            Object objM6051Q13;
                            boolean z15;
                            Boolean bool2;
                            String strM2880a2;
                            boolean zM6074h9;
                            Object objM6051Q14;
                            x83 x83Var2;
                            final xf6 xf6Var2 = xf6Var;
                            bf6 bf6Var4 = xf6Var2.f40242a;
                            wz0 wz0Var = (wz0) obj;
                            k93 k93Var5 = (k93) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            wz0Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= k93Var5.m6070f(wz0Var) ? 4 : 2;
                            }
                            if (k93Var5.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                                Comparable comparableM11839H = C0860x5.m11839H(new gb2(wz0Var.m11729d() - 76.0f), new gb2((wz0Var.m11728c() * 0.48f) - 8.0f));
                                gb2 gb2Var = new gb2(0.0f);
                                if (comparableM11839H.compareTo(gb2Var) < 0) {
                                    comparableM11839H = gb2Var;
                                }
                                final float f9 = ((gb2) comparableM11839H).f10801i;
                                boolean z16 = gb2.m3990b(wz0Var.m11728c(), 680.0f) < 0;
                                if (z16) {
                                    f2 = 26.0f;
                                    f3 = 10.0f;
                                } else {
                                    f2 = 46.0f;
                                    f3 = 18.0f;
                                }
                                float f10 = (f3 * 2.0f) + 48.0f;
                                float f11 = ((gb2) nv4.m7756o(new gb2((wz0Var.m11729d() - 296.0f) / 2.0f), new gb2(12.0f), new gb2(16.0f))).f10801i;
                                float f12 = ((gb2) nv4.m7756o(new gb2(((wz0Var.m11729d() - 296.0f) / 2.0f) - f11), new gb2(0.0f), new gb2(16.0f))).f10801i;
                                final boolean z17 = z12;
                                mc4 mc4Var = z17 ? mc4.f21534W0 : mc4.f21815o8;
                                lb5 lb5Var4 = lb5.f19503i;
                                ob5 ob5VarM7960d = ob8.m7960d(lb5Var4, 1.0f);
                                final jg8 jg8Var2 = jg8VarM8873b;
                                ob5 ob5VarM6477y = l14.m6477y(ob5VarM7960d, new g63(0.0f, f10, 26.0f, jg8Var2));
                                kx0 kx0Var = fv7.f10118w;
                                C0890xz c0890xz = r00.f29642c;
                                xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var5, 48);
                                int iHashCode = Long.hashCode(k93Var5.f17470T);
                                n16 n16VarM6082l = k93Var5.m6082l();
                                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarM6477y);
                                ni1.f23866d.getClass();
                                k93Var5.m6071f0();
                                boolean z18 = k93Var5.f17469S;
                                dc4 dc4Var = te4.f33812a0;
                                if (z18) {
                                    k93Var5.m6080k(dc4Var);
                                } else {
                                    k93Var5.m6089o0();
                                }
                                qh1 qh1Var5 = fv7.f10075F;
                                tt4.m10372G(qh1Var5, k93Var5, xc1VarM11457a);
                                qh1 qh1Var6 = fv7.f10074E;
                                tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                qh1 qh1Var7 = fv7.f10076G;
                                tt4.m10372G(qh1Var7, k93Var5, numValueOf);
                                tt4.m10369D(k93Var5);
                                qh1 qh1Var8 = fv7.f10073D;
                                tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P);
                                final float f13 = f2;
                                ob5 ob5VarM7962f = ob8.m7962f(lb5Var4, 1.0f);
                                final float f14 = z16 ? 38.0f : 50.0f;
                                float f15 = f3;
                                final gb2 gb2Var2 = new gb2(50.0f);
                                ob5 ob5VarM6477y2 = l14.m6477y(ob5VarM7962f, new n83() { // from class: h63
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj4, Object obj5, Object obj6) {
                                        u15 u15Var = (u15) obj4;
                                        o15 o15Var = (o15) obj5;
                                        nl1 nl1Var = (nl1) obj6;
                                        u15Var.getClass();
                                        o15Var.getClass();
                                        long j = nl1Var.f24018a;
                                        int iM8076f = ol1.m8076f(u15Var.mo849H0(f14), j);
                                        gb2 gb2Var3 = gb2Var2;
                                        int iM4844n = i15.m4844n(((Number) jg8Var2.getValue()).floatValue(), iM8076f, gb2Var3 != null ? ol1.m8076f(u15Var.mo849H0(gb2Var3.f10801i), j) : nl1.m7602g(j));
                                        l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(nl1Var.f24018a, 0, 0, iM4844n, iM4844n, 3));
                                        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 9));
                                    }
                                });
                                String strM5641b = jd4.m5641b(mc4Var, new Object[0]);
                                final x53 x53Var9 = x53Var;
                                C0769up c0769up11 = ti1.f33974a;
                                if (z17) {
                                    k93Var5.m6065c0(1797652805);
                                    boolean zM6074h10 = k93Var5.m6074h(x53Var9);
                                    objM6051Q5 = k93Var5.m6051Q();
                                    if (zM6074h10 || objM6051Q5 == c0769up11) {
                                        e03Var = new e03(0, x53Var9, x53.class, "toggleLyricsFullscreen", "toggleLyricsFullscreen()V", 0, (byte) 5);
                                        objM6051Q5 = e03Var;
                                        k93Var5.m6083l0(objM6051Q5);
                                    }
                                } else {
                                    k93Var5.m6065c0(1797688982);
                                    boolean zM6074h11 = k93Var5.m6074h(x53Var9);
                                    objM6051Q5 = k93Var5.m6051Q();
                                    if (zM6074h11 || objM6051Q5 == c0769up11) {
                                        e03Var = new e03(0, x53Var9, x53.class, "close", "close()V", 0, (byte) 6);
                                        objM6051Q5 = e03Var;
                                        k93Var5.m6083l0(objM6051Q5);
                                    }
                                }
                                k93Var5.m6090p(false);
                                ob5 ob5VarM8834C3 = qp4.m8834C(ob5VarM6477y2, 0.98f, false, strM5641b, new tr7(0), (w73) ((x83) objM6051Q5), 2);
                                mx0 mx0Var = fv7.f10109n;
                                s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                                int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                                n16 n16VarM6082l2 = k93Var5.m6082l();
                                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM8834C3);
                                k93Var5.m6071f0();
                                if (k93Var5.f17469S) {
                                    k93Var5.m6080k(dc4Var);
                                } else {
                                    k93Var5.m6089o0();
                                }
                                tt4.m10372G(qh1Var5, k93Var5, s15VarM9036c);
                                tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l2);
                                ml1.m7232t(iHashCode2, k93Var5, qh1Var7, k93Var5);
                                tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P2);
                                ob5 ob5VarM7971o = ob8.m7971o(lb5Var4, 40.0f, 3.0f);
                                long j = bc1.f2451e;
                                qz0.m9034a(C0863x8.m11969p(ob5VarM7971o, bc1.m1005c(0.5f, j), ot7.m8136b(2.0f)), k93Var5, 0);
                                k93Var5.m6090p(true);
                                final float f16 = z16 ? 8.0f : 12.0f;
                                final gb2 gb2Var3 = new gb2(0.0f);
                                xo4.m12268c(k93Var5, l14.m6477y(lb5Var4, new n83() { // from class: h63
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj4, Object obj5, Object obj6) {
                                        u15 u15Var = (u15) obj4;
                                        o15 o15Var = (o15) obj5;
                                        nl1 nl1Var = (nl1) obj6;
                                        u15Var.getClass();
                                        o15Var.getClass();
                                        long j2 = nl1Var.f24018a;
                                        int iM8076f = ol1.m8076f(u15Var.mo849H0(f16), j2);
                                        gb2 gb2Var4 = gb2Var3;
                                        int iM4844n = i15.m4844n(((Number) jg8Var2.getValue()).floatValue(), iM8076f, gb2Var4 != null ? ol1.m8076f(u15Var.mo849H0(gb2Var4.f10801i), j2) : nl1.m7602g(j2));
                                        l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(nl1Var.f24018a, 0, 0, iM4844n, iM4844n, 3));
                                        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 9));
                                    }
                                }));
                                bf6 bf6Var5 = bf6.f2585i;
                                boolean z19 = bf6Var4 != bf6Var5;
                                ob5 ob5VarMo6714D2 = ob8.m7962f(lb5Var4, 1.0f).mo6714D(new if4(1.0f, false));
                                final boolean z20 = z;
                                final float f17 = z20 ? f9 + f13 : f9;
                                final gb2 gb2Var4 = null;
                                ob5 ob5VarM6477y3 = l14.m6477y(ob5VarMo6714D2, new n83() { // from class: h63
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj4, Object obj5, Object obj6) {
                                        u15 u15Var = (u15) obj4;
                                        o15 o15Var = (o15) obj5;
                                        nl1 nl1Var = (nl1) obj6;
                                        u15Var.getClass();
                                        o15Var.getClass();
                                        long j2 = nl1Var.f24018a;
                                        int iM8076f = ol1.m8076f(u15Var.mo849H0(f17), j2);
                                        gb2 gb2Var5 = gb2Var4;
                                        int iM4844n = i15.m4844n(((Number) jg8Var2.getValue()).floatValue(), iM8076f, gb2Var5 != null ? ol1.m8076f(u15Var.mo849H0(gb2Var5.f10801i), j2) : nl1.m7602g(j2));
                                        l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(nl1Var.f24018a, 0, 0, iM4844n, iM4844n, 3));
                                        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 9));
                                    }
                                });
                                Boolean boolValueOf = Boolean.valueOf(z19);
                                Object objM6051Q15 = k93Var5.m6051Q();
                                if (objM6051Q15 == c0769up11) {
                                    objM6051Q15 = new iq2((byte) 29);
                                    k93Var5.m6083l0(objM6051Q15);
                                }
                                final se7 se7Var2 = se7Var;
                                final ef5 ef5Var4 = ef5Var3;
                                final bh1 bh1Var2 = bh1Var;
                                iz1.m5355b(boolValueOf, ob5VarM6477y3, (y73) objM6051Q15, null, "playerLyricsInline", null, e72.m2831y(1118147451, new o83() { // from class: m63
                                    @Override // p000.o83
                                    /* JADX INFO: renamed from: m */
                                    public final Object mo272m(Object obj4, Object obj5, Object obj6, Object obj7) {
                                        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                        k93 k93Var6 = (k93) obj6;
                                        int iIntValue2 = ((Integer) obj7).intValue();
                                        ((C0143ds) obj4).getClass();
                                        if ((iIntValue2 & 48) == 0) {
                                            iIntValue2 |= k93Var6.m6072g(zBooleanValue) ? 32 : 16;
                                        }
                                        if (k93Var6.m6053T(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                            ob5 ob5VarM6477y4 = lb5.f19503i;
                                            boolean z21 = z20;
                                            if (zBooleanValue) {
                                                k93Var6.m6065c0(-1035567515);
                                                x53 x53Var10 = x53Var9;
                                                boolean zM6074h12 = k93Var6.m6074h(x53Var10);
                                                Object objM6051Q16 = k93Var6.m6051Q();
                                                C0769up c0769up12 = ti1.f33974a;
                                                if (zM6074h12 || objM6051Q16 == c0769up12) {
                                                    w52 w52Var = new w52(1, x53Var10, x53.class, "seek", "seek(J)V", 0, (byte) 9);
                                                    k93Var6.m6083l0(w52Var);
                                                    objM6051Q16 = w52Var;
                                                }
                                                y73 y73Var = (y73) ((x83) objM6051Q16);
                                                boolean zM6074h13 = k93Var6.m6074h(x53Var10);
                                                Object objM6051Q17 = k93Var6.m6051Q();
                                                if (zM6074h13 || objM6051Q17 == c0769up12) {
                                                    e03 e03Var2 = new e03(0, x53Var10, x53.class, "toggleLyricsFullscreen", "toggleLyricsFullscreen()V", 0, (byte) 7);
                                                    k93Var6.m6083l0(e03Var2);
                                                    objM6051Q17 = e03Var2;
                                                }
                                                w73 w73Var = (w73) ((x83) objM6051Q17);
                                                boolean zM6074h14 = k93Var6.m6074h(x53Var10);
                                                Object objM6051Q18 = k93Var6.m6051Q();
                                                if (zM6074h14 || objM6051Q18 == c0769up12) {
                                                    e03 e03Var3 = new e03(0, x53Var10, x53.class, "retryLyrics", "retryLyrics()V", 0, (byte) 8);
                                                    k93Var6.m6083l0(e03Var3);
                                                    objM6051Q18 = e03Var3;
                                                }
                                                w73 w73Var2 = (w73) ((x83) objM6051Q18);
                                                ob5 ob5VarM7960d2 = ob8.m7960d(ob5VarM6477y4, 1.0f);
                                                if (z21) {
                                                    ob5VarM6477y4 = l14.m6477y(ob5VarM6477y4, new g63(f9, f13, 0.0f, jg8Var2));
                                                }
                                                i15.m4833c(xf6Var2, se7Var2, ef5Var4, y73Var, w73Var, w73Var2, ob5VarM7960d2.mo6714D(ob5VarM6477y4), k93Var6, 8);
                                                k93Var6.m6090p(false);
                                            } else {
                                                k93Var6.m6065c0(-1034936324);
                                                C0863x8.m11953b(ob8.m7960d(ob5VarM6477y4, 1.0f), fv7.f10106k, e72.m2831y(206837109, new f43(bh1Var2, z21, (byte) 1), k93Var6), k93Var6, 3126, 4);
                                                k93Var6.m6090p(false);
                                            }
                                        } else {
                                            k93Var6.m6056W();
                                        }
                                        return dc9.f5870a;
                                    }
                                }, k93Var5), k93Var5, 1597824, 40);
                                final float f18 = z20 ? 0.0f : f13;
                                final gb2 gb2Var5 = new gb2(12.0f);
                                xo4.m12268c(k93Var5, l14.m6477y(lb5Var4, new n83() { // from class: h63
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj4, Object obj5, Object obj6) {
                                        u15 u15Var = (u15) obj4;
                                        o15 o15Var = (o15) obj5;
                                        nl1 nl1Var = (nl1) obj6;
                                        u15Var.getClass();
                                        o15Var.getClass();
                                        long j2 = nl1Var.f24018a;
                                        int iM8076f = ol1.m8076f(u15Var.mo849H0(f18), j2);
                                        gb2 gb2Var6 = gb2Var5;
                                        int iM4844n = i15.m4844n(((Number) jg8Var2.getValue()).floatValue(), iM8076f, gb2Var6 != null ? ol1.m8076f(u15Var.mo849H0(gb2Var6.f10801i), j2) : nl1.m7602g(j2));
                                        l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(nl1Var.f24018a, 0, 0, iM4844n, iM4844n, 3));
                                        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 9));
                                    }
                                }));
                                ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var4, 1.0f), 24.0f, 0.0f, 2);
                                kx0 kx0Var2 = fv7.f10117v;
                                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var2, k93Var5, 0);
                                int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                                n16 n16VarM6082l3 = k93Var5.m6082l();
                                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM7531R);
                                k93Var5.m6071f0();
                                if (k93Var5.f17469S) {
                                    k93Var5.m6080k(dc4Var);
                                } else {
                                    k93Var5.m6089o0();
                                }
                                tt4.m10372G(qh1Var5, k93Var5, xc1VarM11457a2);
                                tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l3);
                                ml1.m7232t(iHashCode3, k93Var5, qh1Var7, k93Var5);
                                tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P3);
                                ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var4, 1.0f);
                                lx0 lx0Var2 = fv7.f10115t;
                                C0853wz c0853wz = r00.f29640a;
                                cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var2, k93Var5, 48);
                                int iHashCode4 = Long.hashCode(k93Var5.f17470T);
                                n16 n16VarM6082l4 = k93Var5.m6082l();
                                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var5, ob5VarM7962f2);
                                k93Var5.m6071f0();
                                if (k93Var5.f17469S) {
                                    k93Var5.m6080k(dc4Var);
                                } else {
                                    k93Var5.m6089o0();
                                }
                                tt4.m10372G(qh1Var5, k93Var5, cu7VarM628a);
                                tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l4);
                                ml1.m7232t(iHashCode4, k93Var5, qh1Var7, k93Var5);
                                tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P4);
                                if (1.0f <= 0.0d) {
                                    qy3.m9032a("invalid weight; must be greater than zero");
                                }
                                ob5 ob5VarM7533T = ni0.m7533T(new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                                j39 j39Var4 = j39Var;
                                if (z17 || nl8.m7654p0(j39Var4.f15658h.f28717b)) {
                                    x53Var2 = x53Var9;
                                    c0769up3 = c0769up11;
                                    lb5Var = lb5Var4;
                                    k93Var5.m6065c0(-1456191092);
                                    k93Var5.m6090p(false);
                                    ob5VarM8834C = lb5Var;
                                } else {
                                    k93Var5.m6065c0(2102534343);
                                    String strM5641b2 = jd4.m5641b(mc4.f21722i9, new Object[0]);
                                    boolean zM6074h12 = k93Var5.m6074h(x53Var9);
                                    Object objM6051Q16 = k93Var5.m6051Q();
                                    c0769up3 = c0769up11;
                                    if (zM6074h12 || objM6051Q16 == c0769up3) {
                                        x53Var2 = x53Var9;
                                        objM6051Q16 = new e03(0, x53Var2, x53.class, "openAlbum", "openAlbum()V", 0, (byte) 9);
                                        k93Var5.m6083l0(objM6051Q16);
                                    } else {
                                        x53Var2 = x53Var9;
                                    }
                                    lb5Var = lb5Var4;
                                    ob5VarM8834C = qp4.m8834C(lb5Var, 0.98f, false, strM5641b2, new tr7(0), (w73) ((x83) objM6051Q16), 2);
                                    k93Var5.m6090p(false);
                                }
                                ob5 ob5VarMo6714D3 = ob5VarM7533T.mo6714D(ob5VarM8834C);
                                final ih6 ih6Var2 = ih6Var;
                                bh1 bh1VarM2831y = e72.m2831y(1989898094, new o83() { // from class: n63
                                    @Override // p000.o83
                                    /* JADX INFO: renamed from: m */
                                    public final Object mo272m(Object obj4, Object obj5, Object obj6, Object obj7) {
                                        int i12;
                                        ih6 ih6Var3 = (ih6) obj4;
                                        ob5 ob5Var5 = (ob5) obj5;
                                        k93 k93Var6 = (k93) obj6;
                                        int iIntValue2 = ((Integer) obj7).intValue();
                                        ih6Var3.getClass();
                                        j39 j39Var5 = ih6Var3.f14586a;
                                        ob5Var5.getClass();
                                        if ((iIntValue2 & 6) == 0) {
                                            i12 = (k93Var6.m6070f(ih6Var3) ? 4 : 2) | iIntValue2;
                                        } else {
                                            i12 = iIntValue2;
                                        }
                                        if ((iIntValue2 & 48) == 0) {
                                            i12 |= k93Var6.m6070f(ob5Var5) ? 32 : 16;
                                        }
                                        if (k93Var6.m6053T(i12 & 1, (i12 & 147) != 146)) {
                                            boolean z21 = false;
                                            String str9 = j39Var5.f15653c;
                                            long jM8959o = qu4.m8959o(21);
                                            if (!z17) {
                                                ox5 ox5Var = new ox5(j39Var5.f15652b, j39Var5.f15651a);
                                                j39 j39Var6 = ih6Var2.f14586a;
                                                if (ox5Var.equals(new ox5(j39Var6.f15652b, j39Var6.f15651a))) {
                                                    z21 = true;
                                                }
                                            }
                                            rq4.m9386d(str9, ob5Var5, jM8959o, z21, k93Var6, (i12 & 112) | 384, 0);
                                        } else {
                                            k93Var6.m6056W();
                                        }
                                        return dc9.f5870a;
                                    }
                                }, k93Var5);
                                xc6 xc6Var = xc6VarM8964t;
                                lb5 lb5Var5 = lb5Var;
                                x53 x53Var10 = x53Var2;
                                o99.m7868n(xc6Var, ih6Var2, ob5VarMo6714D3, bh1VarM2831y, k93Var5, 3072);
                                boolean z21 = z7;
                                if (z21) {
                                    k93Var5.m6065c0(2103147213);
                                    ob5 ob5VarM7848S = o99.m7848S(l14.m6477y(e72.m2815i(lb5Var5), new C0423ld((Object) jg8Var2, true, (byte) 5)), !z17);
                                    cu7 cu7VarM628a2 = au7.m628a(c0853wz, fv7.f10114s, k93Var5, 0);
                                    int iHashCode5 = Long.hashCode(k93Var5.f17470T);
                                    n16 n16VarM6082l5 = k93Var5.m6082l();
                                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var5, ob5VarM7848S);
                                    k93Var5.m6071f0();
                                    if (k93Var5.f17469S) {
                                        k93Var5.m6080k(dc4Var);
                                    } else {
                                        k93Var5.m6089o0();
                                    }
                                    tt4.m10372G(qh1Var5, k93Var5, cu7VarM628a2);
                                    tt4.m10372G(qh1Var6, k93Var5, n16VarM6082l5);
                                    ml1.m7232t(iHashCode5, k93Var5, qh1Var7, k93Var5);
                                    tt4.m10372G(qh1Var8, k93Var5, ob5VarM11941P5);
                                    lx5 lx5VarM4698b = hr3.m4698b((ae2) ud2.f35446E.getValue(), k93Var5, 0);
                                    String strM2880a3 = ec4.m2880a((dl8) xj8.f40497z.getValue(), new Object[0], k93Var5);
                                    boolean zM6074h13 = k93Var5.m6074h(x53Var10);
                                    Object objM6051Q17 = k93Var5.m6051Q();
                                    if (zM6074h13 || objM6051Q17 == c0769up3) {
                                        objM6051Q17 = new e03(0, x53Var10, x53.class, "effects", "effects()V", 0, (byte) 10);
                                        x53Var3 = x53Var10;
                                        k93Var5.m6083l0(objM6051Q17);
                                    } else {
                                        x53Var3 = x53Var10;
                                    }
                                    w73 w73Var = (w73) ((x83) objM6051Q17);
                                    qh1Var = qh1Var8;
                                    o99.m7866l(lx5VarM4698b, strM2880a3, w73Var, null, 36, 24, false, k93Var5, 221192, 72);
                                    pr3 pr3VarM5862j = jt4.m5862j();
                                    String strM2880a4 = ec4.m2880a((dl8) tk8.f34231E0.getValue(), new Object[0], k93Var5);
                                    boolean zM6074h14 = k93Var5.m6074h(x53Var3);
                                    Object objM6051Q18 = k93Var5.m6051Q();
                                    if (zM6074h14 || objM6051Q18 == c0769up3) {
                                        objM6051Q18 = new e03(0, x53Var3, x53.class, "more", "more()V", 0, (byte) 11);
                                        k93Var5.m6083l0(objM6051Q18);
                                    }
                                    o99.m7865k(pr3VarM5862j, strM2880a4, (w73) ((x83) objM6051Q18), false, 32, 24, k93Var5, 221184, 8);
                                    z13 = true;
                                    k93Var5.m6090p(true);
                                    k93Var5.m6090p(false);
                                } else {
                                    x53Var3 = x53Var10;
                                    qh1Var = qh1Var8;
                                    z13 = true;
                                    k93Var5.m6065c0(2103655582);
                                    k93Var5.m6090p(false);
                                }
                                k93Var5.m6090p(z13);
                                final gb2 gb2Var6 = new gb2(12.0f);
                                final float f19 = 4.0f;
                                xo4.m12268c(k93Var5, l14.m6477y(lb5Var5, new n83() { // from class: h63
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj4, Object obj5, Object obj6) {
                                        u15 u15Var = (u15) obj4;
                                        o15 o15Var = (o15) obj5;
                                        nl1 nl1Var = (nl1) obj6;
                                        u15Var.getClass();
                                        o15Var.getClass();
                                        long j2 = nl1Var.f24018a;
                                        int iM8076f = ol1.m8076f(u15Var.mo849H0(f19), j2);
                                        gb2 gb2Var7 = gb2Var6;
                                        int iM4844n = i15.m4844n(((Number) jg8Var2.getValue()).floatValue(), iM8076f, gb2Var7 != null ? ol1.m8076f(u15Var.mo849H0(gb2Var7.f10801i), j2) : nl1.m7602g(j2));
                                        l36 l36VarMo30s = o15Var.mo30s(nl1.m7596a(nl1Var.f24018a, 0, 0, iM4844n, iM4844n, 3));
                                        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 9));
                                    }
                                }));
                                ob5 ob5VarM7962f3 = ob8.m7962f(lb5Var5, 1.0f);
                                if (z17 || ih6Var2.f14589d.isEmpty()) {
                                    x53Var4 = x53Var3;
                                    lb5Var2 = lb5Var5;
                                    k93Var5.m6065c0(-208361232);
                                    k93Var5.m6090p(false);
                                    ob5VarM8834C2 = lb5Var2;
                                } else {
                                    k93Var5.m6065c0(2130558183);
                                    String strM5641b3 = jd4.m5641b(mc4.f21737j9, new Object[0]);
                                    boolean zM6074h15 = k93Var5.m6074h(x53Var3);
                                    Object objM6051Q19 = k93Var5.m6051Q();
                                    if (zM6074h15 || objM6051Q19 == c0769up3) {
                                        x53 x53Var11 = x53Var3;
                                        objM6051Q19 = new e03(0, x53Var11, x53.class, "openArtists", "openArtists()V", 0, (byte) 12);
                                        x53Var4 = x53Var11;
                                        k93Var5.m6083l0(objM6051Q19);
                                    } else {
                                        x53Var4 = x53Var3;
                                    }
                                    ob5VarM8834C2 = qp4.m8834C(lb5Var5, 0.98f, false, strM5641b3, new tr7(0), (w73) ((x83) objM6051Q19), 2);
                                    lb5Var2 = lb5Var5;
                                    k93Var5.m6090p(false);
                                }
                                kx0 kx0Var3 = kx0Var;
                                qh1 qh1Var9 = qh1Var;
                                C0769up c0769up12 = c0769up3;
                                o99.m7868n(xc6Var, ih6Var2, ob5VarM7962f3.mo6714D(ob5VarM8834C2), e72.m2831y(-405314094, new C0803vm(str8, (byte) 3), k93Var5), k93Var5, 3072);
                                i73 i73Var3 = i73Var;
                                if (z21 != 0) {
                                    k93Var5.m6065c0(2131617174);
                                    ob5 ob5VarM7848S2 = o99.m7848S(l14.m6477y(e72.m2815i(lb5Var2), new C0423ld((Object) jg8Var2, false, (byte) 5)), !z17);
                                    xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, kx0Var2, k93Var5, 0);
                                    int iHashCode6 = Long.hashCode(k93Var5.f17470T);
                                    n16 n16VarM6082l6 = k93Var5.m6082l();
                                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var5, ob5VarM7848S2);
                                    k93Var5.m6071f0();
                                    if (k93Var5.f17469S) {
                                        k93Var5.m6080k(dc4Var);
                                    } else {
                                        k93Var5.m6089o0();
                                    }
                                    tt4.m10372G(
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x069e: INVOKE (r13v4 ?? I:??[OBJECT, ARRAY]), (r13v1 'k93Var5' k93), (r6v30 'xc1VarM11457a3' xc1) STATIC call: tt4.G(m83, k93, java.lang.Object):void A[MD:(m83, k93, java.lang.Object):void (m)] (LINE:1695) in method: j63.g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v4 ??
                                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 4015
                                        To view this dump change 'Code comments level' option to 'DEBUG'
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: p000.j63.mo25g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                                }
                            }, k93Var), k93Var, 3072, 6);
                            ob5Var2 = ob5Var4;
                        } else {
                            bf6Var = bf6Var3;
                        }
                        z4 = true;
                        zM6070f = z4 | k93Var.m6070f(str6) | k93Var.m6070f(str7) | k93Var.m6072g(z11);
                        objM6051Q = k93Var.m6051Q();
                        if (zM6070f) {
                            sa6 sa6VarM5959p2 = k15.m5959p((sa6) se7Var.f32186i.getValue(), str6, str7);
                            if (z11) {
                                lM7064y = null;
                            } else {
                                lM7064y = null;
                            }
                            objM6051Q = i15.m4847q(lM7064y);
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            sa6 sa6VarM5959p3 = k15.m5959p((sa6) se7Var.f32186i.getValue(), str6, str7);
                            if (z11) {
                                lM7064y = null;
                            } else {
                                lM7064y = null;
                            }
                            objM6051Q = i15.m4847q(lM7064y);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ef5Var = (ef5) objM6051Q;
                        qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                        Object[] objArr2 = {se7Var, str6, str7, Boolean.valueOf(z11), qn4VarMo1185g};
                        z5 = z11;
                        zM6072g = k93Var.m6072g(z11) | k93Var.m6074h(qn4VarMo1185g) | ((i11 <= 4 && k93Var.m6074h(se7Var)) || (i9 & 6) == 4) | k93Var.m6070f(str6) | k93Var.m6070f(str7) | k93Var.m6070f(ef5Var);
                        objM6051Q2 = k93Var.m6051Q();
                        if (zM6072g) {
                            c0769up = c0769up2;
                            ef5Var2 = ef5Var;
                            z6 = true;
                            k93Var2 = k93Var;
                            pi3 pi3Var2 = new pi3(z5, qn4VarMo1185g, se7Var, str6, str7, ef5Var2, (nn1) null);
                            k93Var2.m6083l0(pi3Var2);
                            objM6051Q2 = pi3Var2;
                        } else {
                            c0769up = c0769up2;
                            ef5Var2 = ef5Var;
                            z6 = true;
                            k93Var2 = k93Var;
                            pi3 pi3Var3 = new pi3(z5, qn4VarMo1185g, se7Var, str6, str7, ef5Var2, (nn1) null);
                            k93Var2.m6083l0(pi3Var3);
                            objM6051Q2 = pi3Var3;
                        }
                        ni0.m7562n(objArr2, (m83) objM6051Q2, k93Var2);
                        if (z10) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        k93Var3 = k93Var2;
                        jg8VarM8873b = AbstractC0622qr.m8873b(f, x11.m11780Q(400, 0, cf2.f4164a, 2), "playerLyricsFullscreen", k93Var3, 3072, 20);
                        objM6051Q3 = k93Var3.m6051Q();
                        if (objM6051Q3 == c0769up) {
                            objM6051Q3 = ae8.m271b(new h50(jg8VarM8873b, (byte) 8));
                            k93Var3.m6083l0(objM6051Q3);
                        }
                        jg8 jg8Var2 = (jg8) objM6051Q3;
                        if (z10) {
                            z7 = z6;
                        } else {
                            z7 = z6;
                        }
                        ob5 ob5VarM5470z2 = j15.m5470z(j15.m5440H(ob8.m7960d(ob5Var4, 1.0f)));
                        if (bf6Var2 != bf6Var) {
                            z8 = z6;
                        } else {
                            z8 = false;
                        }
                        ob5 ob5VarM11134t2 = vv6.m11134t(ob5VarM5470z2, z8, k93Var3);
                        if (z10) {
                            ob5VarM2477S = ds7.m2477S(ob5VarM2477S, "player_lyrics_fullscreen");
                        }
                        ob5 ob5VarMo6714D2 = ob5VarM11134t2.mo6714D(ob5VarM2477S);
                        final ef5 ef5Var4 = ef5Var2;
                        final boolean z13 = z10;
                        final String str9 = str5;
                        C0863x8.m11953b(ob5VarMo6714D2, null, e72.m2831y(-2126103340, new n83() { // from class: j63
                            /* JADX WARN: Code duplicated, block: B:161:0x087d  */
                            /* JADX WARN: Code duplicated, block: B:163:0x0895  */
                            /* JADX WARN: Code duplicated, block: B:166:0x08b0 A[DONT_INVERT] */
                            /* JADX WARN: Code duplicated, block: B:167:0x08b2  */
                            /* JADX WARN: Code duplicated, block: B:168:0x08b9  */
                            /* JADX WARN: Code duplicated, block: B:173:0x08c9  */
                            /* JADX WARN: Code duplicated, block: B:178:0x08db  */
                            /* JADX WARN: Code duplicated, block: B:181:0x08ed  */
                            /* JADX WARN: Code duplicated, block: B:186:0x092e  */
                            /* JADX WARN: Code duplicated, block: B:190:0x0949  */
                            /* JADX WARN: Code duplicated, block: B:193:0x097d  */
                            /* JADX WARN: Code duplicated, block: B:196:0x0986  */
                            /* JADX WARN: Code duplicated, block: B:198:0x098a  */
                            /* JADX WARN: Code duplicated, block: B:201:0x0997  */
                            /* JADX WARN: Code duplicated, block: B:203:0x09db  */
                            /* JADX WARN: Code duplicated, block: B:204:0x09df  */
                            /* JADX WARN: Code duplicated, block: B:207:0x09fc  */
                            /* JADX WARN: Code duplicated, block: B:209:0x0a14  */
                            /* JADX WARN: Code duplicated, block: B:212:0x0a30  */
                            /* JADX WARN: Code duplicated, block: B:215:0x0a35  */
                            /* JADX WARN: Code duplicated, block: B:219:0x0a47  */
                            /* JADX WARN: Code duplicated, block: B:221:0x0a64  */
                            /* JADX WARN: Code duplicated, block: B:225:0x0a80  */
                            /* JADX WARN: Code duplicated, block: B:228:0x0a8e  */
                            /* JADX WARN: Code duplicated, block: B:229:0x0a91  */
                            /* JADX WARN: Code duplicated, block: B:232:0x0ad9  */
                            /* JADX WARN: Code duplicated, block: B:233:0x0adc  */
                            /* JADX WARN: Code duplicated, block: B:236:0x0b1d  */
                            /* JADX WARN: Code duplicated, block: B:237:0x0b21  */
                            /* JADX WARN: Code duplicated, block: B:240:0x0b5f  */
                            /* JADX WARN: Code duplicated, block: B:241:0x0b63  */
                            /* JADX WARN: Code duplicated, block: B:244:0x0b8f  */
                            /* JADX WARN: Code duplicated, block: B:246:0x0b93  */
                            /* JADX WARN: Code duplicated, block: B:247:0x0b96  */
                            /* JADX WARN: Code duplicated, block: B:251:0x0bcd  */
                            /* JADX WARN: Code duplicated, block: B:252:0x0bd4  */
                            /* JADX WARN: Code duplicated, block: B:255:0x0c4c A[ADDED_TO_REGION] */
                            /* JADX WARN: Code duplicated, block: B:256:0x0c4e  */
                            /* JADX WARN: Code duplicated, block: B:259:0x0c5e  */
                            /* JADX WARN: Code duplicated, block: B:262:0x0c83 A[ADDED_TO_REGION] */
                            /* JADX WARN: Code duplicated, block: B:263:0x0c85  */
                            /* JADX WARN: Code duplicated, block: B:266:0x0cd6  */
                            /* JADX WARN: Code duplicated, block: B:267:0x0cda  */
                            /* JADX WARN: Code duplicated, block: B:271:0x0cf3  */
                            /* JADX WARN: Code duplicated, block: B:274:0x0d70  */
                            /* JADX WARN: Code duplicated, block: B:277:0x0d75  */
                            /* JADX WARN: Code duplicated, block: B:281:0x0d87  */
                            /* JADX WARN: Code duplicated, block: B:284:0x0da6  */
                            /* JADX WARN: Code duplicated, block: B:285:0x0dab  */
                            /* JADX WARN: Code duplicated, block: B:288:0x0dbd  */
                            /* JADX WARN: Code duplicated, block: B:290:0x0dc0  */
                            /* JADX WARN: Code duplicated, block: B:292:0x0dc3  */
                            /* JADX WARN: Code duplicated, block: B:294:0x0dcf  */
                            /* JADX WARN: Code duplicated, block: B:296:0x0dd3  */
                            /* JADX WARN: Code duplicated, block: B:297:0x0ddc  */
                            /* JADX WARN: Code duplicated, block: B:300:0x0dfd A[ADDED_TO_REGION] */
                            /* JADX WARN: Code duplicated, block: B:301:0x0dff  */
                            /* JADX WARN: Code duplicated, block: B:304:0x0e12  */
                            /* JADX WARN: Code duplicated, block: B:305:0x0e15  */
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x069e: INVOKE (r13v4 ?? I:??[OBJECT, ARRAY]), (r13v1 'k93Var5' k93), (r6v30 'xc1VarM11457a3' xc1) STATIC call: tt4.G(m83, k93, java.lang.Object):void A[MD:(m83, k93, java.lang.Object):void (m)] (LINE:1695) in method: j63.g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v4 ??
                                */
                            @Override // p000.n83
                            /* JADX INFO: renamed from: g */
                            public final java.lang.Object mo25g(java.lang.Object r91, java.lang.Object r92, java.lang.Object r93) {
                                /*
                                    Method dump skipped, instruction units count: 4015
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: p000.j63.mo25g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                            }
                        }, k93Var), k93Var, 3072, 6);
                        ob5Var2 = ob5Var4;
                    }
                    hj7VarM6095u.f12920d = m83Var;
                }
                k93Var.m6056W();
                ob5Var2 = ob5Var;
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    final byte b2 = 1;
                    m83Var = new m83() { // from class: a63
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            byte b3 = b2;
                            dc9 dc9Var = dc9.f5870a;
                            int i12 = i2;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iM4828F = i15.m4828F(i12 | 1);
                                    o99.m7859e(i73Var, g53Var, se7Var, x53Var, bh1Var, ob5Var2, i, xf6Var, z, (k93) obj, iM4828F);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iM4828F2 = i15.m4828F(i12 | 1);
                                    o99.m7859e(i73Var, g53Var, se7Var, x53Var, bh1Var, ob5Var2, i, xf6Var, z, (k93) obj, iM4828F2);
                                    break;
                            }
                            return dc9Var;
                        }
                    };
                    hj7VarM6095u.f12920d = m83Var;
                }
            }

            /* JADX INFO: renamed from: f */
            public static final void m7860f(w73 w73Var, float f, C0249gn c0249gn, w73 w73Var2, k93 k93Var, int i) {
                C0249gn c0249gn2;
                int i2;
                C0249gn c0249gn3;
                String strValueOf;
                w73Var.getClass();
                k93Var.m6067d0(1780918841);
                int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 128 | (k93Var.m6074h(w73Var2) ? 2048 : 1024);
                if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
                    k93Var.m6058Y();
                    int i4 = i & 1;
                    Object obj = ti1.f33974a;
                    if (i4 == 0 || k93Var.m6036B()) {
                        qx7 qx7VarM1626a = c84.m1626a(k93Var);
                        boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                        Object objM6051Q = k93Var.m6051Q();
                        if (zM6070f || objM6051Q == obj) {
                            objM6051Q = ov6.m8183k(C0249gn.class, qx7VarM1626a, null, null, k93Var);
                        }
                        i2 = i3 & (-897);
                        c0249gn3 = (C0249gn) objM6051Q;
                    } else {
                        k93Var.m6056W();
                        i2 = i3 & (-897);
                        c0249gn3 = c0249gn;
                    }
                    k93Var.m6091q();
                    Object obj2 = (sd9) k93Var.m6078j(oj1.f25536s);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == obj) {
                        objM6051Q2 = i15.m4847q(null);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    ef5 ef5Var = (ef5) objM6051Q2;
                    c0249gn3.getClass();
                    String str = "android";
                    String lowerCase = "android".toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (lowerCase.equals("android")) {
                        str = "Android";
                    } else if (lowerCase.equals("ios")) {
                        str = "iOS";
                    }
                    int i5 = i2;
                    String strM4163a = c0249gn3.m4163a();
                    Context context = c0249gn3.f11499a;
                    try {
                        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                        strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
                    } catch (PackageManager.NameNotFoundException unused) {
                        strValueOf = "—";
                    }
                    String str2 = (String) ef5Var.getValue();
                    boolean zM6074h = k93Var.m6074h(obj2);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q3 == obj) {
                        objM6051Q3 = new sa3(obj2, ef5Var, (byte) 16);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    String str3 = strValueOf;
                    ky3.m6424c(strM4163a, str3, str, w73Var, (y73) objM6051Q3, f, null, null, str2, w73Var2, k93Var, ((i5 << 9) & 7168) | ((i5 << 12) & 458752) | ((i5 << 18) & 1879048192));
                    c0249gn2 = c0249gn3;
                } else {
                    k93Var.m6056W();
                    c0249gn2 = c0249gn;
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new ia0(w73Var, f, c0249gn2, w73Var2, i, (byte) 1);
                }
            }

            /* JADX INFO: renamed from: g */
            public static final void m7861g(w73 w73Var, ob5 ob5Var, boolean z, k78 k78Var, g21 g21Var, wy0 wy0Var, iw5 iw5Var, bh1 bh1Var, k93 k93Var, int i) {
                int i2;
                iw5 iw5Var2;
                k93Var.m6067d0(399974542);
                if ((i & 6) == 0) {
                    i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= k93Var.m6070f(ob5Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= k93Var.m6072g(z) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i2 |= k93Var.m6070f(k78Var) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    i2 |= k93Var.m6070f(g21Var) ? 16384 : 8192;
                }
                int i3 = i2 | 196608;
                if ((1572864 & i) == 0) {
                    i3 |= k93Var.m6070f(wy0Var) ? 1048576 : 524288;
                }
                int i4 = i3 | 113246208;
                if ((805306368 & i) == 0) {
                    i4 |= k93Var.m6074h(bh1Var) ? 536870912 : 268435456;
                }
                if (k93Var.m6053T(i4 & 1, (306783379 & i4) != 306783378)) {
                    k93Var.m6058Y();
                    if ((i & 1) == 0 || k93Var.m6036B()) {
                        iw5Var2 = h21.f12063a;
                    } else {
                        k93Var.m6056W();
                        iw5Var2 = iw5Var;
                    }
                    k93Var.m6091q();
                    m7857c(w73Var, ob5Var, z, k78Var, g21Var, null, wy0Var, iw5Var2, bh1Var, k93Var, i4 & 2147483646, 0);
                } else {
                    k93Var.m6056W();
                    iw5Var2 = iw5Var;
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new k21(w73Var, ob5Var, z, k78Var, g21Var, wy0Var, iw5Var2, bh1Var, i);
                }
            }

            /* JADX INFO: renamed from: h */
            public static final void m7862h(List list, k93 k93Var, int i) {
                byte b;
                k93Var.m6067d0(-515344443);
                int i2 = 2;
                int i3 = (k93Var.m6070f(list) ? 4 : 2) | i;
                boolean z = false;
                if (k93Var.m6053T(i3 & 1, (i3 & 3) != 2)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (!nl8.m7654p0((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    List listM12033M0 = xb1.m12033M0(arrayList, 3);
                    if (listM12033M0.isEmpty()) {
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new i63(list, i, (byte) 0);
                            return;
                        }
                        return;
                    }
                    float size = ((listM12033M0.size() - 1) * 12) + 17;
                    lb5 lb5Var = lb5.f19503i;
                    float f = 17.0f;
                    ob5 ob5VarM7964h = ob8.m7964h(ob8.m7974r(lb5Var, size), 17.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7964h);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    Iterator itM8190r = ov6.m8190r(k93Var, ob5VarM11941P, fv7.f10073D, 2065403337, listM12033M0);
                    int i4 = 0;
                    while (itM8190r.hasNext()) {
                        Object next = itM8190r.next();
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        String str = (String) next;
                        ob5 ob5VarM7970n = ob8.m7970n(jo7.m5784G(lb5Var, i4 * 12, 0.0f, i2), f);
                        Object objM6051Q = k93Var.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new iq2((byte) 26);
                            k93Var.m6083l0(objM6051Q);
                        }
                        l14.m6457d(str, null, z14.m12788B(ob5VarM7970n, (y73) objM6051Q), null, null, null, null, 0.0f, null, 0, false, null, k93Var, 48, 0, 8184);
                        z = z;
                        i4 = i5;
                        i2 = i2;
                        lb5Var = lb5Var;
                        f = f;
                    }
                    k93Var.m6090p(z);
                    b = 1;
                    k93Var.m6090p(true);
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 7.0f));
                } else {
                    b = 1;
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u2 = k93Var.m6095u();
                if (hj7VarM6095u2 != null) {
                    hj7VarM6095u2.f12920d = new i63(list, i, b);
                }
            }

            /* JADX INFO: renamed from: i */
            public static final void m7863i(String str, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
                hj7 hj7VarM6095u;
                C0165ed c0165ed;
                k93Var.m6067d0(707243190);
                int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 256 : 128);
                if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    if (str == null) {
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u == null) {
                            return;
                        } else {
                            c0165ed = new C0165ed(str, w73Var, ob5Var, i, (byte) 1);
                        }
                    } else {
                        pw8.m8565b(str, qp4.m8834C(ni0.m7533T(ob5Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), 0.0f, false, null, new tr7(0), w73Var, 7), jo7.m5801h(4294948277L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 0, 260968);
                    }
                    hj7VarM6095u.f12920d = c0165ed;
                }
                k93Var.m6056W();
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    c0165ed = new C0165ed(str, w73Var, ob5Var, i, (byte) 2);
                    hj7VarM6095u.f12920d = c0165ed;
                }
            }

            /* JADX INFO: renamed from: j */
            public static final void m7864j(final boolean z, final boolean z2, final boolean z3, final w73 w73Var, k93 k93Var, final int i) {
                String strM2880a;
                final long jM1005c;
                k93Var.m6067d0(636209012);
                int i2 = i | (k93Var.m6072g(z) ? 4 : 2) | (k93Var.m6072g(z2) ? 32 : 16) | (k93Var.m6072g(z3) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024);
                if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                    if (z2) {
                        if (z) {
                            k93Var.m6065c0(1511509774);
                            strM2880a = ec4.m2880a((dl8) ok8.f25805t.getValue(), new Object[0], k93Var);
                            k93Var.m6090p(false);
                        } else {
                            k93Var.m6065c0(1511512267);
                            strM2880a = ec4.m2880a((dl8) tj8.f34166v0.getValue(), new Object[0], k93Var);
                            k93Var.m6090p(false);
                        }
                    } else if (z) {
                        k93Var.m6065c0(1511514757);
                        strM2880a = ec4.m2880a((dl8) ok8.f25775e.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1511516865);
                        strM2880a = ec4.m2880a((dl8) tj8.f34144k0.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    }
                    if (z) {
                        jM1005c = bc1.m1005c(z3 ? 1.0f : 0.4f, jo7.m5801h(4294927723L));
                    } else {
                        jM1005c = bc1.m1005c(z3 ? 0.6f : 0.3f, bc1.f2451e);
                    }
                    boolean z4 = z3 && !z2;
                    ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 48.0f);
                    boolean zM6070f = k93Var.m6070f(strM2880a);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0712t5(strM2880a, (byte) 18);
                        k93Var.m6083l0(objM6051Q);
                    }
                    qp4.m8843b(w73Var, e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q), z4, strM2880a, null, e72.m2831y(1963993118, new n83() { // from class: k63
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj, Object obj2, Object obj3) {
                            k93 k93Var2 = (k93) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((tz0) obj).getClass();
                            if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                                lb5 lb5Var = lb5.f19503i;
                                boolean z5 = z2;
                                long j = jM1005c;
                                if (z5) {
                                    k93Var2.m6065c0(-1020467540);
                                    ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, 22.0f);
                                    Object objM6051Q2 = k93Var2.m6051Q();
                                    if (objM6051Q2 == ti1.f33974a) {
                                        objM6051Q2 = new iq2((byte) 28);
                                        k93Var2.m6083l0(objM6051Q2);
                                    }
                                    la7.m6675a(e38.m2743a(ob5VarM7970n2, (y73) objM6051Q2), j, 2.0f, 0L, 0, 0.0f, k93Var2, 384, 56);
                                    k93Var2.m6090p(false);
                                } else if (z) {
                                    k93Var2.m6065c0(-1020295769);
                                    lq3.m6935a(e72.m2820n(), null, ob8.m7970n(lb5Var, 32.0f), j, k93Var2, 432, 0);
                                    k93Var2.m6090p(false);
                                } else {
                                    k93Var2.m6065c0(-1020165600);
                                    lq3.m6936b(hr3.m4698b((ae2) ud2.f35463e.getValue(), k93Var2, 0), null, ob8.m7970n(lb5Var, 22.0f), j, k93Var2, 440, 0);
                                    k93Var2.m6090p(false);
                                }
                            } else {
                                k93Var2.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var), k93Var, ((i2 >> 9) & 14) | 196608, 16);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83(z, z2, z3, w73Var, i) { // from class: l63

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ boolean f19203i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ boolean f19204j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ boolean f19205k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ w73 f19206l;

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(1);
                            o99.m7864j(this.f19203i, this.f19204j, this.f19205k, this.f19206l, (k93) obj, iM4828F);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX WARN: Code duplicated, block: B:35:0x0070  */
            /* JADX WARN: Code duplicated, block: B:36:0x0072  */
            /* JADX WARN: Code duplicated, block: B:39:0x007b A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:40:0x007d  */
            /* JADX WARN: Code duplicated, block: B:41:0x007f  */
            /* JADX WARN: Code duplicated, block: B:43:0x0082  */
            /* JADX WARN: Code duplicated, block: B:45:0x0087  */
            /* JADX WARN: Code duplicated, block: B:48:0x0092  */
            /* JADX WARN: Code duplicated, block: B:49:0x0094  */
            /* JADX WARN: Code duplicated, block: B:52:0x009e  */
            /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
            /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
            /* JADX WARN: Code duplicated, block: B:61:0x00e4  */
            /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
            /* JADX WARN: Code duplicated, block: B:65:0x0111 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:66:0x0113  */
            /* JADX WARN: Code duplicated, block: B:67:0x0117  */
            /* JADX WARN: Code duplicated, block: B:70:0x0133  */
            /* JADX WARN: Code duplicated, block: B:73:0x013e  */
            /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
            /* JADX INFO: renamed from: k */
            public static final void m7865k(final pr3 pr3Var, final String str, final w73 w73Var, boolean z, final int i, int i2, k93 k93Var, final int i3, final int i4) {
                boolean z2;
                int i5;
                int i6;
                boolean z3;
                final boolean z4;
                final int i7;
                hj7 hj7VarM6095u;
                boolean z5;
                int i8;
                boolean z6;
                boolean z7;
                Object objM6051Q;
                long jM1005c;
                float f;
                k93Var.m6067d0(1056407792);
                int i9 = i3 | (k93Var.m6070f(pr3Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128);
                int i10 = i4 & 8;
                if (i10 != 0) {
                    i5 = i9 | 3072;
                    z2 = z;
                } else {
                    z2 = z;
                    i5 = i9 | (k93Var.m6072g(z2) ? 2048 : 1024);
                }
                int i11 = i4 & 32;
                if (i11 == 0) {
                    if ((i3 & 196608) == 0) {
                        i6 = i2;
                        i5 |= k93Var.m6066d(i6) ? 131072 : 65536;
                    }
                    if ((74899 & i5) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i5 & 1, z3)) {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if (i11 != 0) {
                            i8 = 22;
                        } else {
                            i8 = i6;
                        }
                        lb5 lb5Var = lb5.f19503i;
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var, i);
                        if (w73Var != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        tr7 tr7Var = new tr7(0);
                        if ((i5 & 896) == 256) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objM6051Q = k93Var.m6051Q();
                        if (z7 || objM6051Q == ti1.f33974a) {
                            objM6051Q = new C0346jb(w73Var, (byte) 11);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7970n, 0.0f, z6, str, tr7Var, (w73) objM6051Q, 1);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                        int iHashCode = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l = k93Var.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM8834C);
                        ni1.f23866d.getClass();
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(te4.f33812a0);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                        tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var);
                        tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                        ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, i8);
                        jM1005c = bc1.f2451e;
                        if (!z5) {
                            if (w73Var != null) {
                                f = 0.7f;
                            } else {
                                f = 0.36f;
                            }
                            jM1005c = bc1.m1005c(f, jM1005c);
                        }
                        lq3.m6935a(pr3Var, str, ob5VarM7970n2, jM1005c, k93Var, i5 & 126, 0);
                        k93Var.m6090p(true);
                        i7 = i8;
                        z4 = z5;
                    } else {
                        k93Var.m6056W();
                        z4 = z2;
                        i7 = i6;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: f63
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                o99.m7865k(pr3Var, str, w73Var, z4, i, i7, (k93) obj, i15.m4828F(i3 | 1), i4);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i5 |= 196608;
                i6 = i2;
                if ((74899 & i5) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i5 & 1, z3)) {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i11 != 0) {
                        i8 = 22;
                    } else {
                        i8 = i6;
                    }
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7970n3 = ob8.m7970n(lb5Var2, i);
                    if (w73Var != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    tr7 tr7Var2 = new tr7(0);
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objM6051Q = k93Var.m6051Q();
                    if (z7) {
                        objM6051Q = new C0346jb(w73Var, (byte) 11);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        objM6051Q = new C0346jb(w73Var, (byte) 11);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM8834C2 = qp4.m8834C(ob5VarM7970n3, 0.0f, z6, str, tr7Var2, (w73) objM6051Q, 1);
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l2 = k93Var.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM8834C2);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c2);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P2);
                    ob5 ob5VarM7970n4 = ob8.m7970n(lb5Var2, i8);
                    jM1005c = bc1.f2451e;
                    if (!z5) {
                        if (w73Var != null) {
                            f = 0.7f;
                        } else {
                            f = 0.36f;
                        }
                        jM1005c = bc1.m1005c(f, jM1005c);
                    }
                    lq3.m6935a(pr3Var, str, ob5VarM7970n4, jM1005c, k93Var, i5 & 126, 0);
                    k93Var.m6090p(true);
                    i7 = i8;
                    z4 = z5;
                } else {
                    k93Var.m6056W();
                    z4 = z2;
                    i7 = i6;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: f63
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            o99.m7865k(pr3Var, str, w73Var, z4, i, i7, (k93) obj, i15.m4828F(i3 | 1), i4);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX INFO: renamed from: l */
            public static final void m7866l(final lx5 lx5Var, final String str, final w73 w73Var, ob5 ob5Var, final int i, int i2, boolean z, k93 k93Var, final int i3, final int i4) {
                boolean z2;
                int i5;
                int i6;
                final ob5 ob5Var2;
                k93Var.m6067d0(1758001322);
                int i7 = i3 | (k93Var.m6074h(lx5Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128);
                int i8 = i7 | 3072;
                int i9 = i4 & 64;
                if (i9 != 0) {
                    i5 = i7 | 1575936;
                    z2 = z;
                } else {
                    z2 = z;
                    i5 = i8 | (k93Var.m6072g(z2) ? 1048576 : 524288);
                }
                if (k93Var.m6053T(i5 & 1, (599187 & i5) != 599186)) {
                    if (i9 != 0) {
                        z2 = false;
                    }
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, i);
                    boolean z3 = w73Var != null;
                    tr7 tr7Var = new tr7(0);
                    boolean z4 = (i5 & 896) == 256;
                    Object objM6051Q = k93Var.m6051Q();
                    if (z4 || objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0346jb(w73Var, (byte) 10);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7970n, 0.0f, z3, str, tr7Var, (w73) objM6051Q, 1);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM8834C);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    i6 = i2;
                    lq3.m6936b(lx5Var, str, ob8.m7970n(lb5Var, i6), bc1.m1005c(z2 ? 1.0f : 0.6f, bc1.f2451e), k93Var, 8 | (i5 & 14) | (i5 & 112), 0);
                    k93Var.m6090p(true);
                    ob5Var2 = lb5Var;
                } else {
                    i6 = i2;
                    k93Var.m6056W();
                    ob5Var2 = ob5Var;
                }
                final boolean z5 = z2;
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    final int i10 = i6;
                    hj7VarM6095u.f12920d = new m83(str, w73Var, ob5Var2, i, i10, z5, i3, i4) { // from class: e63

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ String f7188j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ w73 f7189k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ ob5 f7190l;

                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ byte f7191m;

                        /* JADX INFO: renamed from: n */
                        public final /* synthetic */ byte f7192n;

                        /* JADX INFO: renamed from: o */
                        public final /* synthetic */ boolean f7193o;

                        /* JADX INFO: renamed from: p */
                        public final /* synthetic */ byte f7194p;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.f7194p = i4;
                        }

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(221193);
                            o99.m7866l(this.f7187i, this.f7188j, this.f7189k, this.f7190l, this.f7191m, this.f7192n, this.f7193o, (k93) obj, iM4828F, this.f7194p);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /* JADX INFO: renamed from: m */
            public static final void m7867m(int i, w73 w73Var, k93 k93Var, boolean z, boolean z2) {
                boolean z3;
                mx0 mx0Var;
                mx0 mx0Var2 = fv7.f10109n;
                mx0 mx0Var3 = fv7.f10110o;
                mx0 mx0Var4 = fv7.f10108m;
                k93Var.m6067d0(-1874500540);
                int i2 = i | (k93Var.m6072g(z) ? 4 : 2) | (k93Var.m6072g(z2) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128);
                if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    Object objM6051Q = k93Var.m6051Q();
                    Object obj = ti1.f33974a;
                    if (objM6051Q == obj) {
                        objM6051Q = new jf5(Boolean.FALSE);
                        k93Var.m6083l0(objM6051Q);
                    }
                    jf5 jf5Var = (jf5) objM6051Q;
                    Boolean boolValueOf = Boolean.valueOf(z);
                    boolean zM6074h = k93Var.m6074h(jf5Var) | ((i2 & 14) == 4);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q2 == obj) {
                        z3 = z;
                        objM6051Q2 = new o63(jf5Var, z3, null, (byte) 0);
                        k93Var.m6083l0(objM6051Q2);
                    } else {
                        z3 = z;
                    }
                    ni0.m7556k((m83) objM6051Q2, k93Var, boolValueOf);
                    tp2 tp2VarM8099d = op2.m8099d(x11.m11780Q(250, 0, null, 6), 2);
                    k99 k99VarM11780Q = x11.m11780Q(250, 0, null, 6);
                    kx0 kx0Var = fv7.f10119x;
                    Object obj2 = fv7.f10117v;
                    if (kx0Var.equals(obj2)) {
                        mx0Var = mx0Var4;
                    } else {
                        mx0Var = kx0Var.equals(kx0Var) ? mx0Var3 : mx0Var2;
                    }
                    tp2 tp2VarM10355a = tp2VarM8099d.m10355a(op2.m8098c(mx0Var, k99VarM11780Q, new C0660rr(1, (byte) 16)));
                    ks2 ks2VarM8100e = op2.m8100e(x11.m11780Q(150, 0, null, 6), 2);
                    k99 k99VarM11780Q2 = x11.m11780Q(150, 0, null, 6);
                    if (kx0Var.equals(obj2)) {
                        mx0Var3 = mx0Var4;
                    } else if (!kx0Var.equals(kx0Var)) {
                        mx0Var3 = mx0Var2;
                    }
                    hz0.m4749I(jf5Var, null, tp2VarM10355a, ks2VarM8100e.m6384a(op2.m8101f(mx0Var3, k99VarM11780Q2, new C0660rr(1, (byte) 18))), "playerLyricsVisibility", e72.m2831y(657336940, new C0658rp((byte) 2, w73Var, z2), k93Var), k93Var, 224640, 2);
                } else {
                    z3 = z;
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new c63(z3, z2, w73Var, i, (byte) 0);
                }
            }

            /* JADX INFO: renamed from: n */
            public static final void m7868n(xc6 xc6Var, ih6 ih6Var, ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
                k93Var.m6067d0(-887335465);
                int i2 = 4;
                int i3 = i | (k93Var.m6070f(xc6Var) ? 4 : 2) | (k93Var.m6070f(ih6Var) ? 32 : 16) | (k93Var.m6070f(ob5Var) ? 256 : 128);
                if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
                    ob5 ob5VarM2815i = e72.m2815i(ob5Var);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2815i);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    k93Var.m6065c0(1120481796);
                    for (vc6 vc6Var : xc6Var.m12090c()) {
                        k93Var.m6061a0(-1658966829, Long.valueOf(vc6Var.f36854a));
                        Object obj = vc6Var.f36855b;
                        j39 j39Var = ih6Var.f14586a;
                        boolean zM12812k = z14.m12812k(obj, new ox5(j39Var.f15652b, j39Var.f15651a));
                        ih6 ih6Var2 = zM12812k ? ih6Var : (ih6) vc6Var.f36856c;
                        ob5 ob5VarM2743a = lb5.f19503i;
                        ob5 ob5VarM7962f = ob8.m7962f(ob5VarM2743a, 1.0f);
                        boolean zM6074h = ((i3 & 14) == i2) | k93Var.m6074h(vc6Var);
                        Object objM6051Q = k93Var.m6051Q();
                        Object obj2 = ti1.f33974a;
                        if (zM6074h || objM6051Q == obj2) {
                            objM6051Q = new h53(xc6Var, vc6Var, (byte) 3);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5 ob5VarM12788B = z14.m12788B(ob5VarM7962f, (y73) objM6051Q);
                        if (zM12812k) {
                            k93Var.m6065c0(-1658954979);
                        } else {
                            k93Var.m6065c0(-1658954228);
                            Object objM6051Q2 = k93Var.m6051Q();
                            if (objM6051Q2 == obj2) {
                                objM6051Q2 = new iq2((byte) 27);
                                k93Var.m6083l0(objM6051Q2);
                            }
                            ob5VarM2743a = e38.m2743a(ob5VarM2743a, (y73) objM6051Q2);
                        }
                        k93Var.m6090p(false);
                        bh1Var.mo272m(ih6Var2, ob5VarM12788B.mo6714D(ob5VarM2743a), k93Var, 384);
                        k93Var.m6090p(false);
                        i2 = 4;
                    }
                    k93Var.m6090p(false);
                    k93Var.m6090p(true);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new d20(xc6Var, ih6Var, ob5Var, bh1Var, i, (byte) 10);
                }
            }

            /* JADX WARN: Code duplicated, block: B:46:0x0135  */
            /* JADX WARN: Code duplicated, block: B:48:0x013e  */
            /* JADX WARN: Code duplicated, block: B:50:0x015c  */
            /* JADX INFO: renamed from: o */
            public static final void m7869o(g53 g53Var, se7 se7Var, eh6 eh6Var, w73 w73Var, k93 k93Var, int i) {
                String strM2880a;
                pr3 pr3VarM8857p;
                String strM2880a2;
                dh6 dh6VarM2900d;
                sa6 sa6Var;
                k93Var.m6067d0(354401750);
                int i2 = i | (k93Var.m6070f(g53Var) ? 4 : 2) | (k93Var.m6070f(se7Var) ? 32 : 16) | (k93Var.m6074h(eh6Var) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024);
                if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 56.0f);
                    boolean z = g53Var.f10512a;
                    if (z) {
                        k93Var.m6065c0(1277674138);
                        strM2880a = ec4.m2880a((dl8) kk8.f18148L.getValue(), new Object[0], k93Var);
                    } else {
                        k93Var.m6065c0(1277675481);
                        strM2880a = ec4.m2880a((dl8) kk8.f18171X.getValue(), new Object[0], k93Var);
                    }
                    k93Var.m6090p(false);
                    ob5 ob5VarM11969p = C0863x8.m11969p(qp4.m8834C(ob5VarM7970n, 0.0f, false, strM2880a, new tr7(0), w73Var, 3), bc1.f2451e, ot7.m8136b(19.0f));
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    if (g53Var.f10513b) {
                        if (g53Var.f10514c) {
                            sa6 sa6Var2 = (sa6) se7Var.f32186i.getValue();
                            eh6Var.getClass();
                            sa6Var2.getClass();
                            if (sa6Var2.f32009c == xa6.f40018k && (dh6VarM2900d = eh6Var.m2900d()) != null && (sa6Var = dh6VarM2900d.f6166b) != null && s85.m9674u(sa6Var, sa6Var2)) {
                                k93Var.m6065c0(1138231925);
                                if (z) {
                                    pr3VarM8857p = k15.m5954k();
                                    k93Var.m6065c0(1138235220);
                                    strM2880a2 = ec4.m2880a((dl8) kk8.f18148L.getValue(), new Object[0], k93Var);
                                } else {
                                    pr3VarM8857p = qp4.m8857p();
                                    k93Var.m6065c0(1138236563);
                                    strM2880a2 = ec4.m2880a((dl8) kk8.f18171X.getValue(), new Object[0], k93Var);
                                }
                                k93Var.m6090p(false);
                                lq3.m6935a(pr3VarM8857p, strM2880a2, ob8.m7970n(lb5Var, 33.0f), bc1.f2448b, k93Var, 3456, 0);
                                k93Var.m6090p(false);
                            }
                        }
                        k93Var.m6065c0(925330626);
                        la7.m6675a(ob8.m7970n(lb5Var, 24.0f), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1138231925);
                        if (z) {
                            pr3VarM8857p = k15.m5954k();
                            k93Var.m6065c0(1138235220);
                            strM2880a2 = ec4.m2880a((dl8) kk8.f18148L.getValue(), new Object[0], k93Var);
                        } else {
                            pr3VarM8857p = qp4.m8857p();
                            k93Var.m6065c0(1138236563);
                            strM2880a2 = ec4.m2880a((dl8) kk8.f18171X.getValue(), new Object[0], k93Var);
                        }
                        k93Var.m6090p(false);
                        lq3.m6935a(pr3VarM8857p, strM2880a2, ob8.m7970n(lb5Var, 33.0f), bc1.f2448b, k93Var, 3456, 0);
                        k93Var.m6090p(false);
                    }
                    k93Var.m6090p(true);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new d20((Object) g53Var, (Object) se7Var, (Object) eh6Var, w73Var, i, (byte) 9);
                }
            }

            /* JADX INFO: renamed from: p */
            public static final void m7870p(int i, w73 w73Var, k93 k93Var, pr3 pr3Var, String str, String str2) {
                k93Var.m6067d0(-1833038552);
                int i2 = (k93Var.m6070f(pr3Var) ? 4 : 2) | i | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6070f(str2) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024);
                if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                    int i3 = i2 >> 3;
                    m7871q(str, str2, w73Var, null, false, e72.m2831y(-1471004447, new C0090cd(pr3Var, str2, (byte) 25), k93Var), k93Var, (i3 & 14) | 196608 | (i3 & 112) | (i3 & 896), 24);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new b63(pr3Var, str, str2, w73Var, i);
                }
            }

            /* JADX INFO: renamed from: q */
            public static final void m7871q(final String str, final String str2, final w73 w73Var, ob5 ob5Var, boolean z, final bh1 bh1Var, k93 k93Var, final int i, final int i2) {
                boolean z2;
                int i3;
                k93 k93Var2;
                ob5 ob5Var2;
                k93Var.m6067d0(-909067026);
                int i4 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(str2) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128);
                int i5 = i4 | 3072;
                int i6 = i2 & 16;
                if (i6 != 0) {
                    i3 = i4 | 27648;
                    z2 = z;
                } else {
                    z2 = z;
                    i3 = i5 | (k93Var.m6072g(z2) ? 16384 : 8192);
                }
                if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
                    if (i6 != 0) {
                        z2 = false;
                    }
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7964h = ob8.m7964h(lb5Var, 38.0f);
                    boolean z3 = w73Var != null;
                    tr7 tr7Var = new tr7(0);
                    boolean z4 = (i3 & 896) == 256;
                    Object objM6051Q = k93Var.m6051Q();
                    if (z4 || objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0346jb(w73Var, (byte) 9);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7964h, 0.0f, z3, str2, tr7Var, (w73) objM6051Q, 1);
                    long j = bc1.f2451e;
                    ob5 ob5VarM7531R = ni0.m7531R(C0863x8.m11969p(ob5VarM8834C, bc1.m1005c(z2 ? 0.18f : 0.1f, j), ot7.m8136b(22.0f)), 13.0f, 0.0f, 2);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(7.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    bh1Var.mo5o(k93Var, 6);
                    ob5Var2 = lb5Var;
                    pw8.m8565b(str, null, j, qu4.m8959o(13), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i3 & 14) | 1597824, 0, 261930);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(true);
                } else {
                    k93Var2 = k93Var;
                    k93Var2.m6056W();
                    ob5Var2 = ob5Var;
                }
                final boolean z5 = z2;
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    final ob5 ob5Var3 = ob5Var2;
                    hj7VarM6095u.f12920d = new m83(str, str2, w73Var, ob5Var3, z5, bh1Var, i, i2) { // from class: d63

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ String f5571i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ String f5572j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ w73 f5573k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ ob5 f5574l;

                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ boolean f5575m;

                        /* JADX INFO: renamed from: n */
                        public final /* synthetic */ bh1 f5576n;

                        /* JADX INFO: renamed from: o */
                        public final /* synthetic */ byte f5577o;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.f5577o = i2;
                        }

                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(196609);
                            o99.m7871q(this.f5571i, this.f5572j, this.f5573k, this.f5574l, this.f5575m, this.f5576n, (k93) obj, iM4828F, this.f5577o);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX INFO: renamed from: r */
            public static final void m7872r(rl7 rl7Var, y73 y73Var, k93 k93Var, int i) {
                rl7 rl7Var2;
                lb5 lb5Var;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(205220714);
                int i2 = i | (k93Var2.m6070f(rl7Var) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16);
                if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
                    Context context = (Context) k93Var2.m6078j(AbstractC0097ck.f4513b);
                    String str = rl7Var.f30709c;
                    boolean zM6070f = k93Var2.m6070f(context) | k93Var2.m6070f(str);
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6070f || objM6051Q == c0769up) {
                        yq3 yq3Var = new yq3(context);
                        yq3Var.f42225c = str;
                        er3.m3149a(yq3Var, 300);
                        objM6051Q = yq3Var.m12708a();
                        k93Var2.m6083l0(objM6051Q);
                    }
                    br3 br3Var = (br3) objM6051Q;
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7974r = ob8.m7974r(lb5Var2, 112.0f);
                    boolean z = !nl8.m7654p0(rl7Var.f30707a);
                    String strM2880a = ec4.m2880a((dl8) kk8.f18214u.getValue(), new Object[0], k93Var2);
                    tr7 tr7Var = new tr7(0);
                    boolean z2 = ((i2 & 112) == 32) | ((i2 & 14) == 4);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (z2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0058bh(y73Var, rl7Var, (byte) 11);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM2498q = ds7.m2498q(ob5VarM7974r, z, strM2880a, tr7Var, (w73) objM6051Q2, 8);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2498q);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    boolean z3 = k93Var2.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z3) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 112.0f), ot7.f26218a), jo7.m5801h(4280886825L), e65.f7205r);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                    lq3.m6935a(s85.m9670q(), null, ob8.m7970n(lb5Var2, 36.0f), jo7.m5801h(4287466893L), k93Var2, 3504, 0);
                    if (nl8.m7654p0(str)) {
                        lb5Var = lb5Var2;
                        k93Var2.m6065c0(-239202692);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-239434727);
                        lb5Var = lb5Var2;
                        l14.m6457d(br3Var, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                        k93Var2.m6090p(false);
                    }
                    ov6.m8170A(k93Var2, true, lb5Var, 14.0f, k93Var2);
                    rl7Var2 = rl7Var;
                    pw8.m8565b(rl7Var2.f30708b, ob8.m7962f(lb5Var, 1.0f), bc1.f2451e, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, new ir8(3), 0L, 2, false, 1, 0, null, null, k93Var, 1597872, 24960, 240424);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(true);
                } else {
                    rl7Var2 = rl7Var;
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0090cd(rl7Var2, y73Var, i, (byte) 4);
                }
            }

            /* JADX WARN: Code duplicated, block: B:23:0x003d  */
            /* JADX WARN: Code duplicated, block: B:25:0x0042  */
            /* JADX WARN: Code duplicated, block: B:27:0x0046  */
            /* JADX WARN: Code duplicated, block: B:29:0x004e  */
            /* JADX WARN: Code duplicated, block: B:30:0x0051  */
            /* JADX WARN: Code duplicated, block: B:34:0x0058  */
            /* JADX WARN: Code duplicated, block: B:37:0x005e  */
            /* JADX WARN: Code duplicated, block: B:40:0x0068  */
            /* JADX WARN: Code duplicated, block: B:42:0x0070  */
            /* JADX WARN: Code duplicated, block: B:43:0x0073  */
            /* JADX WARN: Code duplicated, block: B:47:0x0080  */
            /* JADX WARN: Code duplicated, block: B:48:0x0082  */
            /* JADX WARN: Code duplicated, block: B:51:0x008b  */
            /* JADX WARN: Code duplicated, block: B:53:0x0095  */
            /* JADX WARN: Code duplicated, block: B:56:0x00a9 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
            /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
            /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:67:0x0105  */
            /* JADX WARN: Code duplicated, block: B:70:0x0116  */
            /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
            /* JADX INFO: renamed from: s */
            public static final void m7873s(final w73 w73Var, ob5 ob5Var, boolean z, k78 k78Var, g21 g21Var, iw5 iw5Var, final n83 n83Var, k93 k93Var, final int i, final int i2) {
                w73 w73Var2;
                int i3;
                ob5 ob5Var2;
                int i4;
                boolean z2;
                int i5;
                int i6;
                boolean z3;
                final k78 k78Var2;
                final iw5 iw5Var2;
                final ob5 ob5Var3;
                final boolean z4;
                final g21 g21Var2;
                hj7 hj7VarM6095u;
                ob5 ob5Var4;
                k78 k78VarM8320a;
                nc1 nc1Var;
                g21 g21Var3;
                g21 g21Var4;
                int i7;
                ob5 ob5Var5;
                iw5 iw5Var3;
                boolean z5;
                g21 g21Var5;
                int i8;
                k93Var.m6067d0(-1061374109);
                if ((i & 6) == 0) {
                    w73Var2 = w73Var;
                    i3 = (k93Var.m6074h(w73Var2) ? 4 : 2) | i;
                } else {
                    w73Var2 = w73Var;
                    i3 = i;
                }
                int i9 = i2 & 2;
                if (i9 == 0) {
                    if ((i & 48) == 0) {
                        ob5Var2 = ob5Var;
                        i3 |= k93Var.m6070f(ob5Var2) ? 32 : 16;
                    }
                    i4 = i2 & 4;
                    if (i4 != 0) {
                        if ((i & 384) == 0) {
                            z2 = z;
                            if (k93Var.m6072g(z2)) {
                                i5 = 256;
                            } else {
                                i5 = 128;
                            }
                            i3 |= i5;
                        }
                        if ((i & 3072) == 0) {
                            i3 |= 1024;
                        }
                        if ((i & 24576) == 0) {
                            i3 |= 8192;
                        }
                        i6 = i3 | 115015680;
                        if ((805306368 & i) == 0) {
                            if (k93Var.m6074h(n83Var)) {
                                i8 = 536870912;
                            } else {
                                i8 = 268435456;
                            }
                            i6 |= i8;
                        }
                        if ((306783379 & i6) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (k93Var.m6053T(i6 & 1, z3)) {
                            k93Var.m6058Y();
                            if ((i & 1) != 0 || k93Var.m6036B()) {
                                if (i9 != 0) {
                                    ob5Var4 = lb5.f19503i;
                                } else {
                                    ob5Var4 = ob5Var2;
                                }
                                boolean z6 = i4 == 0 ? z2 : true;
                                iw5 iw5Var4 = h21.f12063a;
                                k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                                nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                                g21Var3 = nc1Var.f23583Y;
                                if (g21Var3 == null) {
                                    long j = bc1.f2454h;
                                    g21Var4 = new g21(j, pc1.m8381b(nc1Var, oc1.f25187r), j, bc1.m1005c(f25062x, pc1.m8381b(nc1Var, f25061w)));
                                    nc1Var.f23583Y = g21Var4;
                                } else {
                                    g21Var4 = g21Var3;
                                }
                                i7 = i6 & (-64513);
                                ob5Var5 = ob5Var4;
                                iw5Var3 = h21.f12064b;
                                z5 = z6;
                                g21Var5 = g21Var4;
                            } else {
                                k93Var.m6056W();
                                g21Var5 = g21Var;
                                iw5Var3 = iw5Var;
                                z5 = z2;
                                i7 = i6 & (-64513);
                                ob5Var5 = ob5Var2;
                                k78VarM8320a = k78Var;
                            }
                            k93Var.m6091q();
                            m7857c(w73Var2, ob5Var5, z5, k78VarM8320a, g21Var5, null, null, iw5Var3, n83Var, k93Var, i7 & 2147483646, 0);
                            g21Var2 = g21Var5;
                            iw5Var2 = iw5Var3;
                            k78Var2 = k78VarM8320a;
                            z4 = z5;
                            ob5Var3 = ob5Var5;
                        } else {
                            k93Var.m6056W();
                            k78Var2 = k78Var;
                            iw5Var2 = iw5Var;
                            ob5Var3 = ob5Var2;
                            z4 = z2;
                            g21Var2 = g21Var;
                        }
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: l21
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    o99.m7873s(w73Var, ob5Var3, z4, k78Var2, g21Var2, iw5Var2, n83Var, (k93) obj, i15.m4828F(i | 1), i2);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }
                    i3 |= 384;
                    z2 = z;
                    if ((i & 3072) == 0) {
                        i3 |= 1024;
                    }
                    if ((i & 24576) == 0) {
                        i3 |= 8192;
                    }
                    i6 = i3 | 115015680;
                    if ((805306368 & i) == 0) {
                        if (k93Var.m6074h(n83Var)) {
                            i8 = 536870912;
                        } else {
                            i8 = 268435456;
                        }
                        i6 |= i8;
                    }
                    if ((306783379 & i6) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i6 & 1, z3)) {
                        k93Var.m6058Y();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if (i4 == 0) {
                            }
                            iw5 iw5Var5 = h21.f12063a;
                            k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                            nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                            g21Var3 = nc1Var.f23583Y;
                            if (g21Var3 == null) {
                                long j2 = bc1.f2454h;
                                g21Var4 = new g21(j2, pc1.m8381b(nc1Var, oc1.f25187r), j2, bc1.m1005c(f25062x, pc1.m8381b(nc1Var, f25061w)));
                                nc1Var.f23583Y = g21Var4;
                            } else {
                                g21Var4 = g21Var3;
                            }
                            i7 = i6 & (-64513);
                            ob5Var5 = ob5Var4;
                            iw5Var3 = h21.f12064b;
                            z5 = z6;
                            g21Var5 = g21Var4;
                        } else {
                            if (i9 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if (i4 == 0) {
                            }
                            iw5 iw5Var6 = h21.f12063a;
                            k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                            nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                            g21Var3 = nc1Var.f23583Y;
                            if (g21Var3 == null) {
                                long j3 = bc1.f2454h;
                                g21Var4 = new g21(j3, pc1.m8381b(nc1Var, oc1.f25187r), j3, bc1.m1005c(f25062x, pc1.m8381b(nc1Var, f25061w)));
                                nc1Var.f23583Y = g21Var4;
                            } else {
                                g21Var4 = g21Var3;
                            }
                            i7 = i6 & (-64513);
                            ob5Var5 = ob5Var4;
                            iw5Var3 = h21.f12064b;
                            z5 = z6;
                            g21Var5 = g21Var4;
                        }
                        k93Var.m6091q();
                        m7857c(w73Var2, ob5Var5, z5, k78VarM8320a, g21Var5, null, null, iw5Var3, n83Var, k93Var, i7 & 2147483646, 0);
                        g21Var2 = g21Var5;
                        iw5Var2 = iw5Var3;
                        k78Var2 = k78VarM8320a;
                        z4 = z5;
                        ob5Var3 = ob5Var5;
                    } else {
                        k93Var.m6056W();
                        k78Var2 = k78Var;
                        iw5Var2 = iw5Var;
                        ob5Var3 = ob5Var2;
                        z4 = z2;
                        g21Var2 = g21Var;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: l21
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                o99.m7873s(w73Var, ob5Var3, z4, k78Var2, g21Var2, iw5Var2, n83Var, (k93) obj, i15.m4828F(i | 1), i2);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i3 |= 48;
                ob5Var2 = ob5Var;
                i4 = i2 & 4;
                if (i4 != 0) {
                    if ((i & 384) == 0) {
                        z2 = z;
                        if (k93Var.m6072g(z2)) {
                            i5 = 256;
                        } else {
                            i5 = 128;
                        }
                        i3 |= i5;
                    }
                    if ((i & 3072) == 0) {
                        i3 |= 1024;
                    }
                    if ((i & 24576) == 0) {
                        i3 |= 8192;
                    }
                    i6 = i3 | 115015680;
                    if ((805306368 & i) == 0) {
                        if (k93Var.m6074h(n83Var)) {
                            i8 = 536870912;
                        } else {
                            i8 = 268435456;
                        }
                        i6 |= i8;
                    }
                    if ((306783379 & i6) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (k93Var.m6053T(i6 & 1, z3)) {
                        k93Var.m6058Y();
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if (i4 == 0) {
                            }
                            iw5 iw5Var7 = h21.f12063a;
                            k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                            nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                            g21Var3 = nc1Var.f23583Y;
                            if (g21Var3 == null) {
                                long j4 = bc1.f2454h;
                                g21Var4 = new g21(j4, pc1.m8381b(nc1Var, oc1.f25187r), j4, bc1.m1005c(f25062x, pc1.m8381b(nc1Var, f25061w)));
                                nc1Var.f23583Y = g21Var4;
                            } else {
                                g21Var4 = g21Var3;
                            }
                            i7 = i6 & (-64513);
                            ob5Var5 = ob5Var4;
                            iw5Var3 = h21.f12064b;
                            z5 = z6;
                            g21Var5 = g21Var4;
                        } else {
                            if (i9 != 0) {
                                ob5Var4 = lb5.f19503i;
                            } else {
                                ob5Var4 = ob5Var2;
                            }
                            if (i4 == 0) {
                            }
                            iw5 iw5Var8 = h21.f12063a;
                            k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                            nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                            g21Var3 = nc1Var.f23583Y;
                            if (g21Var3 == null) {
                                long j5 = bc1.f2454h;
                                g21Var4 = new g21(j5, pc1.m8381b(nc1Var, oc1.f25187r), j5, bc1.m1005c(f25062x, pc1.m8381b(nc1Var, f25061w)));
                                nc1Var.f23583Y = g21Var4;
                            } else {
                                g21Var4 = g21Var3;
                            }
                            i7 = i6 & (-64513);
                            ob5Var5 = ob5Var4;
                            iw5Var3 = h21.f12064b;
                            z5 = z6;
                            g21Var5 = g21Var4;
                        }
                        k93Var.m6091q();
                        m7857c(w73Var2, ob5Var5, z5, k78VarM8320a, g21Var5, null, null, iw5Var3, n83Var, k93Var, i7 & 2147483646, 0);
                        g21Var2 = g21Var5;
                        iw5Var2 = iw5Var3;
                        k78Var2 = k78VarM8320a;
                        z4 = z5;
                        ob5Var3 = ob5Var5;
                    } else {
                        k93Var.m6056W();
                        k78Var2 = k78Var;
                        iw5Var2 = iw5Var;
                        ob5Var3 = ob5Var2;
                        z4 = z2;
                        g21Var2 = g21Var;
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: l21
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                o99.m7873s(w73Var, ob5Var3, z4, k78Var2, g21Var2, iw5Var2, n83Var, (k93) obj, i15.m4828F(i | 1), i2);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i3 |= 384;
                z2 = z;
                if ((i & 3072) == 0) {
                    i3 |= 1024;
                }
                if ((i & 24576) == 0) {
                    i3 |= 8192;
                }
                i6 = i3 | 115015680;
                if ((805306368 & i) == 0) {
                    if (k93Var.m6074h(n83Var)) {
                        i8 = 536870912;
                    } else {
                        i8 = 268435456;
                    }
                    i6 |= i8;
                }
                if ((306783379 & i6) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (k93Var.m6053T(i6 & 1, z3)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if (i4 == 0) {
                        }
                        iw5 iw5Var9 = h21.f12063a;
                        k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                        nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                        g21Var3 = nc1Var.f23583Y;
                        if (g21Var3 == null) {
                            long j6 = bc1.f2454h;
                            g21Var4 = new g21(j6, pc1.m8381b(nc1Var, oc1.f25187r), j6, bc1.m1005c(f25062x, pc1.m8381b(nc1Var, f25061w)));
                            nc1Var.f23583Y = g21Var4;
                        } else {
                            g21Var4 = g21Var3;
                        }
                        i7 = i6 & (-64513);
                        ob5Var5 = ob5Var4;
                        iw5Var3 = h21.f12064b;
                        z5 = z6;
                        g21Var5 = g21Var4;
                    } else {
                        if (i9 != 0) {
                            ob5Var4 = lb5.f19503i;
                        } else {
                            ob5Var4 = ob5Var2;
                        }
                        if (i4 == 0) {
                        }
                        iw5 iw5Var10 = h21.f12063a;
                        k78VarM8320a = p78.m8320a(e65.f7196i, k93Var);
                        nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                        g21Var3 = nc1Var.f23583Y;
                        if (g21Var3 == null) {
                            long j7 = bc1.f2454h;
                            g21Var4 = new g21(j7, pc1.m8381b(nc1Var, oc1.f25187r), j7, bc1.m1005c(f25062x, pc1.m8381b(nc1Var, f25061w)));
                            nc1Var.f23583Y = g21Var4;
                        } else {
                            g21Var4 = g21Var3;
                        }
                        i7 = i6 & (-64513);
                        ob5Var5 = ob5Var4;
                        iw5Var3 = h21.f12064b;
                        z5 = z6;
                        g21Var5 = g21Var4;
                    }
                    k93Var.m6091q();
                    m7857c(w73Var2, ob5Var5, z5, k78VarM8320a, g21Var5, null, null, iw5Var3, n83Var, k93Var, i7 & 2147483646, 0);
                    g21Var2 = g21Var5;
                    iw5Var2 = iw5Var3;
                    k78Var2 = k78VarM8320a;
                    z4 = z5;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var.m6056W();
                    k78Var2 = k78Var;
                    iw5Var2 = iw5Var;
                    ob5Var3 = ob5Var2;
                    z4 = z2;
                    g21Var2 = g21Var;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: l21
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            o99.m7873s(w73Var, ob5Var3, z4, k78Var2, g21Var2, iw5Var2, n83Var, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX INFO: renamed from: t */
            public static qc1 m7874t(qc1 qc1Var) {
                zl9 zl9Var = zl5.f43557r;
                ct7 ct7Var = ct7.f5081m;
                if (ds7.m2506y(qc1Var.f28593b, 12884901888L)) {
                    ir7 ir7Var = (ir7) qc1Var;
                    zl9 zl9Var2 = ir7Var.f15064d;
                    if (!m7879y(zl9Var2, zl9Var)) {
                        return new ir7(ir7Var.f28592a, ir7Var.f15068h, zl9Var, m7844O(m7878x((float[]) ct7Var.f5083j, zl9Var2.m13048a(), zl9Var.m13048a()), ir7Var.f15069i), ir7Var.f15071k, ir7Var.f15074n, ir7Var.f15065e, ir7Var.f15066f, ir7Var.f15067g, -1);
                    }
                }
                return qc1Var;
            }

            /* JADX INFO: renamed from: u */
            public static Collection m7875u(Object obj) {
                if ((obj instanceof s64) && !(obj instanceof t64)) {
                    m7850U(obj, "kotlin.collections.MutableCollection");
                    throw null;
                }
                try {
                    return (Collection) obj;
                } catch (ClassCastException e) {
                    z14.m12798L(e, o99.class.getName());
                    throw e;
                }
            }

            /* JADX INFO: renamed from: v */
            public static Map m7876v(Object obj) {
                if ((obj instanceof s64) && !(obj instanceof w64)) {
                    m7850U(obj, "kotlin.collections.MutableMap");
                    throw null;
                }
                try {
                    return (Map) obj;
                } catch (ClassCastException e) {
                    z14.m12798L(e, o99.class.getName());
                    throw e;
                }
            }

            /* JADX INFO: renamed from: w */
            public static void m7877w(int i, Object obj) {
                if (obj == null || m7838I(i, obj)) {
                    return;
                }
                m7850U(obj, "kotlin.jvm.functions.Function" + i);
                throw null;
            }

            /* JADX INFO: renamed from: x */
            public static final float[] m7878x(float[] fArr, float[] fArr2, float[] fArr3) {
                m7845P(fArr, fArr2);
                m7845P(fArr, fArr3);
                float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
                float[] fArrM7836G = m7836G(fArr);
                float f = fArr4[0];
                float f2 = fArr[0] * f;
                float f3 = fArr4[1];
                float f4 = fArr[1] * f3;
                float f5 = fArr4[2];
                return m7844O(fArrM7836G, new float[]{f2, f4, fArr[2] * f5, fArr[3] * f, fArr[4] * f3, fArr[5] * f5, f * fArr[6], f3 * fArr[7], f5 * fArr[8]});
            }

            /* JADX INFO: renamed from: y */
            public static final boolean m7879y(zl9 zl9Var, zl9 zl9Var2) {
                if (zl9Var == zl9Var2) {
                    return true;
                }
                return Math.abs(zl9Var.f43574a - zl9Var2.f43574a) < 0.001f && Math.abs(zl9Var.f43575b - zl9Var2.f43575b) < 0.001f;
            }

            /* JADX INFO: renamed from: z */
            public static final int m7880z(float f, float f2, float f3, int i, int i2) {
                if (i == i2) {
                    return -1;
                }
                int i3 = i - 2;
                if (i3 < 0) {
                    i3 = 0;
                }
                int i4 = i - 1;
                return j15.m5435C((f3 * (i4 <= 1 ? i4 : 1)) + (f2 * i3) + f);
            }
        }
