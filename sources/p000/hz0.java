package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hz0 implements qw7, eo2, zi1 {

    /* JADX INFO: renamed from: D */
    public static pr3 f13514D;

    /* JADX INFO: renamed from: E */
    public static pr3 f13515E;

    /* JADX INFO: renamed from: i */
    public static final C0856x1 f13516i = new C0856x1((byte) 20);

    /* JADX INFO: renamed from: j */
    public static final kz1 f13517j = new kz1(new fv7((byte) 29));

    /* JADX INFO: renamed from: k */
    public static final bh1 f13518k = new bh1(-1131826196, false, new hm0((byte) 14));

    /* JADX INFO: renamed from: l */
    public static final bh1 f13519l = new bh1(1292767797, false, new kh1((byte) 3));

    /* JADX INFO: renamed from: m */
    public static final bh1 f13520m = new bh1(-1888616496, false, new kh1((byte) 4));

    /* JADX INFO: renamed from: n */
    public static final bh1 f13521n = new bh1(-1250853112, false, new kh1((byte) 5));

    /* JADX INFO: renamed from: o */
    public static final bh1 f13522o = new bh1(-1824978260, false, new kh1((byte) 6));

    /* JADX INFO: renamed from: p */
    public static final bh1 f13523p = new bh1(1499853880, false, new ch1((byte) 5));

    /* JADX INFO: renamed from: q */
    public static final bh1 f13524q = new bh1(-1624201362, false, new ph1((byte) 10));

    /* JADX INFO: renamed from: r */
    public static final float[] f13525r = {302.0f, 192.0f, 88.0f};

    /* JADX INFO: renamed from: s */
    public static final float[] f13526s = {484.0f, 380.0f, 430.0f};

    /* JADX INFO: renamed from: t */
    public static final float[] f13527t = {186.0f, 146.0f, 110.0f};

    /* JADX INFO: renamed from: u */
    public static final float[] f13528u = {87.0f, 278.0f, 121.0f, 304.0f, 190.0f};

    /* JADX INFO: renamed from: v */
    public static final float[] f13529v = {255.0f, 302.0f, 442.0f, 520.0f, 640.0f};

    /* JADX INFO: renamed from: w */
    public static final float[] f13530w = {108.0f, 160.0f, 148.0f, 105.0f, 132.0f};

    /* JADX INFO: renamed from: x */
    public static final b0a f13531x = new b0a(new C0958zt((byte) 19));

    /* JADX INFO: renamed from: y */
    public static final oc1 f13532y = oc1.f25180k;

    /* JADX INFO: renamed from: z */
    public static final m78 f13533z = m78.f20989k;

    /* JADX INFO: renamed from: A */
    public static final oc1 f13511A = oc1.f25179j;

    /* JADX INFO: renamed from: B */
    public static final ga9 f13512B = ga9.f10775j;

    /* JADX INFO: renamed from: C */
    public static final kj7 f13513C = new kj7((byte) 8);

    /* JADX INFO: renamed from: A0 */
    public static List m4740A0(gv7 gv7Var, dz3 dz3Var) {
        List listM13005E;
        qx8 qx8Var = (qx8) ((ky5) dz3Var.f6938k).getValue();
        if (qx8Var != null) {
            Integer numValueOf = Integer.valueOf(qx8Var.f29538a);
            String str = qx8Var.f29539b;
            String str2 = qx8Var.f29540c;
            long j = qx8Var.f29541d;
            int i = dx8.f6869c;
            Integer numValueOf2 = Integer.valueOf((int) (j >> 32));
            Integer numValueOf3 = Integer.valueOf((int) (j & 4294967295L));
            long j2 = qx8Var.f29542e;
            listM13005E = zl5.m13005E(numValueOf, str, str2, numValueOf2, numValueOf3, Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)), Long.valueOf(qx8Var.f29543f));
        } else {
            listM13005E = null;
        }
        return zl5.m13005E(listM13005E, f13513C.mo2266v(gv7Var, (xb9) dz3Var.f6937j));
    }

    /* JADX INFO: renamed from: B0 */
    public static final ob5 m4741B0(ob5 ob5Var, boolean z, ee5 ee5Var, sr7 sr7Var, boolean z2, tr7 tr7Var, w73 w73Var) {
        ob5 ob5VarMo6714D;
        if (sr7Var != null) {
            ob5VarMo6714D = new g28(z, ee5Var, sr7Var, false, z2, tr7Var, w73Var);
        } else if (sr7Var == null) {
            ob5VarMo6714D = new g28(z, ee5Var, null, false, z2, tr7Var, w73Var);
        } else {
            lb5 lb5Var = lb5.f19503i;
            ob5VarMo6714D = ee5Var != null ? kx3.m6415a(lb5Var, ee5Var, sr7Var).mo6714D(new g28(z, ee5Var, null, false, z2, tr7Var, w73Var)) : C0863x8.m11976w(lb5Var, new h28(sr7Var, z, z2, tr7Var, w73Var, (byte) 0));
        }
        return ob5Var.mo6714D(ob5VarMo6714D);
    }

    /* JADX INFO: renamed from: C0 */
    public static ob5 m4742C0(ob5 ob5Var, boolean z, boolean z2, tr7 tr7Var, w73 w73Var, int i) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        return ob5Var.mo6714D(new g28(z, null, null, true, z2, tr7Var, w73Var));
    }

    /* JADX INFO: renamed from: D0 */
    public static final ep2 m4743D0(b89 b89Var, y73 y73Var, Object obj, k93 k93Var) {
        k93Var.m6061a0(-422486566, b89Var);
        boolean zM963h = b89Var.m963h();
        iv0 iv0Var = b89Var.f2274a;
        ep2 ep2Var = ep2.f8161k;
        ep2 ep2Var2 = ep2.f8160j;
        ep2 ep2Var3 = ep2.f8159i;
        if (zM963h) {
            k93Var.m6065c0(-212166497);
            k93Var.m6090p(false);
            if (((Boolean) y73Var.mo37c(obj)).booleanValue()) {
                ep2Var = ep2Var2;
            } else if (!((Boolean) y73Var.mo37c(iv0Var.mo5295h1())).booleanValue()) {
                ep2Var = ep2Var3;
            }
        } else {
            k93Var.m6065c0(-211886815);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            Object value = b89Var.f2278e.getValue();
            if (((Boolean) y73Var.mo37c(iv0Var.mo5295h1())).booleanValue() || (value != null && ((Boolean) y73Var.mo37c(value)).booleanValue())) {
                ef5Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) y73Var.mo37c(obj)).booleanValue()) {
                ep2Var = ep2Var2;
            } else if ((value != null && ((Boolean) y73Var.mo37c(value)).booleanValue()) || !((Boolean) ef5Var.getValue()).booleanValue()) {
                ep2Var = ep2Var3;
            }
            k93Var.m6090p(false);
        }
        k93Var.m6090p(false);
        return ep2Var;
    }

    /* JADX INFO: renamed from: E0 */
    public static int m4744E0(w82 w82Var, dx7 dx7Var) {
        if (w82Var instanceof u82) {
            return ((u82) w82Var).f35270a;
        }
        int iOrdinal = dx7Var.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return Integer.MAX_VALUE;
        }
        fr2.m3615n();
        return 0;
    }

    /* JADX INFO: renamed from: F0 */
    public static String m4745F0(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return Float.intBitsToFloat(i) == Float.intBitsToFloat(i2) ? ml1.m7224l("CornerRadius.circular(", ni0.m7563n0(Float.intBitsToFloat(i)), ")") : tc5.m10170m("CornerRadius.elliptical(", ni0.m7563n0(Float.intBitsToFloat(i)), ", ", ni0.m7563n0(Float.intBitsToFloat(i2)), ")");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: G0 */
    public static final oo2 m4746G0(oo2 oo2Var, br3 br3Var, yu5 yu5Var, hf3 hf3Var, pn1 pn1Var) {
        uo2 uo2Var;
        List list;
        int i;
        boolean z;
        Bitmap bitmapM11862p;
        int size;
        Bitmap bitmap;
        hf3 hf3Var2;
        oo2 oo2Var2 = oo2Var;
        br3 br3Var2 = br3Var;
        yu5 yu5Var2 = yu5Var;
        if (pn1Var instanceof uo2) {
            uo2Var = (uo2) pn1Var;
            int i2 = uo2Var.f35950t;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uo2Var.f35950t = i2 - Integer.MIN_VALUE;
            } else {
                uo2Var = new uo2(pn1Var);
            }
        } else {
            uo2Var = new uo2(pn1Var);
        }
        Object obj = uo2Var.f35949s;
        int i3 = uo2Var.f35950t;
        if (i3 == 0) {
            yy4.m12769w(obj);
            list = (List) C0863x8.m11932G(br3Var2, dr3.f6558a);
            if (list.isEmpty()) {
                return oo2Var2;
            }
            oq3 oq3Var = oo2Var2.f25987a;
            boolean z2 = oq3Var instanceof sx0;
            if (!z2 && !((Boolean) C0863x8.m11932G(br3Var2, dr3.f6561d)).booleanValue()) {
                return oo2Var2;
            }
            i = 0;
            if (z2) {
                Bitmap bitmap2 = ((sx0) oq3Var).f32993a;
                Bitmap.Config config = bitmap2.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (r00.m9097l(qh9.f28839a, config)) {
                    bitmapM11862p = bitmap2;
                } else {
                    Drawable drawableM6757j = ld0.m6757j(oq3Var, yu5Var2.f42367a.getResources());
                    Bitmap.Config config2 = (Bitmap.Config) C0863x8.m11933H(yu5Var2, er3.f8259b);
                    hb8 hb8Var = yu5Var2.f42368b;
                    dx7 dx7Var = yu5Var2.f42369c;
                    hb8 hb8Var2 = (hb8) C0863x8.m11933H(yu5Var2, dr3.f6559b);
                    if (yu5Var2.f42370d == tu6.f34696j) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bitmapM11862p = C0860x5.m11862p(drawableM6757j, config2, hb8Var, dx7Var, hb8Var2, z);
                }
            } else {
                Drawable drawableM6757j2 = ld0.m6757j(oq3Var, yu5Var2.f42367a.getResources());
                Bitmap.Config config3 = (Bitmap.Config) C0863x8.m11933H(yu5Var2, er3.f8259b);
                hb8 hb8Var3 = yu5Var2.f42368b;
                dx7 dx7Var2 = yu5Var2.f42369c;
                hb8 hb8Var4 = (hb8) C0863x8.m11933H(yu5Var2, dr3.f6559b);
                if (yu5Var2.f42370d == tu6.f34696j) {
                    z = true;
                } else {
                    z = false;
                }
                bitmapM11862p = C0860x5.m11862p(drawableM6757j2, config3, hb8Var3, dx7Var2, hb8Var4, z);
            }
            hf3Var.getClass();
            size = list.size();
            bitmap = bitmapM11862p;
            hf3Var2 = hf3Var;
        } else {
            if (i3 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = uo2Var.f35948r;
            int i5 = uo2Var.f35947q;
            List list2 = uo2Var.f35946p;
            hf3Var2 = uo2Var.f35945o;
            yu5 yu5Var3 = uo2Var.f35944n;
            br3 br3Var3 = uo2Var.f35943m;
            oo2 oo2Var3 = uo2Var.f35942l;
            yy4.m12769w(obj);
            qo1 qo1Var = uo2Var.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            size = i4;
            oo2Var2 = oo2Var3;
            bitmap = (Bitmap) obj;
            list = list2;
            yu5Var2 = yu5Var3;
            i = i5 + 1;
            br3Var2 = br3Var3;
        }
        if (i >= size) {
            hf3Var2.getClass();
            return new oo2(new sx0(bitmap), oo2Var2.f25988b, oo2Var2.f25989c, oo2Var2.f25990d);
        }
        if (list.get(i) != null) {
            px7.m8567c();
            return null;
        }
        hb8 hb8Var5 = yu5Var2.f42368b;
        uo2Var.f35942l = oo2Var2;
        uo2Var.f35943m = br3Var2;
        uo2Var.f35944n = yu5Var2;
        uo2Var.f35945o = hf3Var2;
        uo2Var.f35946p = list;
        uo2Var.f35947q = i;
        uo2Var.f35948r = size;
        uo2Var.f35950t = 1;
        throw null;
    }

    /* JADX INFO: renamed from: H */
    public static final void m4747H(b89 b89Var, y73 y73Var, ob5 ob5Var, tp2 tp2Var, ks2 ks2Var, m83 m83Var, bh1 bh1Var, k93 k93Var, int i) {
        bh1 bh1Var2;
        boolean z;
        ep2 ep2VarM4743D0;
        k93Var.m6067d0(-1310802509);
        int i2 = (i & 6) == 0 ? (k93Var.m6070f(b89Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(tp2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(ks2Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(m83Var) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i3 |= k93Var.m6074h(null) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= k93Var.m6074h(bh1Var) ? 67108864 : 33554432;
        }
        int i4 = i3;
        if (k93Var.m6053T(i4 & 1, (i4 & 38347923) != 38347922)) {
            ky5 ky5Var = b89Var.f2278e;
            ky5 ky5Var2 = b89Var.f2277d;
            iv0 iv0Var = b89Var.f2274a;
            Object value = ky5Var.getValue();
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = new C0661rs(ef5Var, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            }
            int i5 = i4 & 14;
            int i6 = i5 | 48;
            op2.m8096a(b89Var, (w73) objM6051Q2, k93Var, i6);
            if (value != null && ((Boolean) y73Var.mo37c(value)).booleanValue()) {
                ef5Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) y73Var.mo37c(ky5Var2.getValue())).booleanValue() || ((Boolean) y73Var.mo37c(iv0Var.mo5295h1())).booleanValue() || ((value != null && ((Boolean) y73Var.mo37c(value)).booleanValue()) || ((((Boolean) ef5Var.getValue()).booleanValue() && !z14.m12812k(iv0Var.mo5295h1(), ky5Var2.getValue())) || b89Var.m963h() || b89Var.m959d()))) {
                k93Var.m6065c0(-273709037);
                int i7 = i6 & 14;
                boolean z2 = ((i7 ^ 6) > 4 && k93Var.m6070f(b89Var)) || (i6 & 6) == 4;
                Object objM6051Q3 = k93Var.m6051Q();
                if (z2 || objM6051Q3 == obj) {
                    objM6051Q3 = iv0Var.mo5295h1();
                    k93Var.m6083l0(objM6051Q3);
                }
                if (b89Var.m963h()) {
                    objM6051Q3 = iv0Var.mo5295h1();
                }
                k93Var.m6065c0(2016262395);
                ep2 ep2VarM4743D1 = m4743D0(b89Var, y73Var, objM6051Q3, k93Var);
                k93Var.m6090p(false);
                Object value2 = ky5Var2.getValue();
                k93Var.m6065c0(2016262395);
                ep2 ep2VarM4743D2 = m4743D0(b89Var, y73Var, value2, k93Var);
                k93Var.m6090p(false);
                int i8 = i7 | 3072;
                int i9 = (i8 & 14) ^ 6;
                boolean z3 = (i9 > 4 && k93Var.m6070f(b89Var)) || (i8 & 6) == 4;
                Object objM6051Q4 = k93Var.m6051Q();
                if (z3 || objM6051Q4 == obj) {
                    objM6051Q4 = new b89(new jf5(ep2VarM4743D1), b89Var, b89Var.f2276c + " > EnterExitTransition");
                    k93Var.m6083l0(objM6051Q4);
                }
                b89 b89Var2 = (b89) objM6051Q4;
                boolean zM6070f = ((i9 > 4 && k93Var.m6070f(b89Var)) || (i8 & 6) == 4) | k93Var.m6070f(b89Var2);
                Object objM6051Q5 = k93Var.m6051Q();
                if (zM6070f || objM6051Q5 == obj) {
                    objM6051Q5 = new xw7(b89Var, b89Var2, (byte) 19);
                    k93Var.m6083l0(objM6051Q5);
                }
                ni0.m7542b(b89Var2, (y73) objM6051Q5, k93Var);
                if (b89Var.m963h()) {
                    b89Var2.m967l(ep2VarM4743D1, ep2VarM4743D2);
                } else {
                    b89Var2.m973r(ep2VarM4743D2);
                    b89Var2.f2285l.setValue(Boolean.FALSE);
                }
                if (b89Var.m963h()) {
                    k93Var.m6065c0(782538635);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(782386797);
                    Object value3 = b89Var.f2278e.getValue();
                    if (value3 == null) {
                        k93Var.m6065c0(782437481);
                        k93Var.m6090p(false);
                        ep2VarM4743D0 = null;
                    } else {
                        k93Var.m6065c0(782437482);
                        k93Var.m6065c0(2016262395);
                        ep2VarM4743D0 = m4743D0(b89Var, y73Var, value3, k93Var);
                        k93Var.m6090p(false);
                        k93Var.m6090p(false);
                    }
                    iv0 iv0Var2 = b89Var2.f2274a;
                    ky5 ky5Var3 = b89Var2.f2277d;
                    ky5 ky5Var4 = b89Var2.f2278e;
                    Object value4 = ky5Var4.getValue();
                    boolean z4 = value4 != null && ep2VarM4743D0 == null && z14.m12812k(ky5Var3.getValue(), iv0Var2.mo5295h1());
                    ky5Var4.setValue(ep2VarM4743D0);
                    if (z4) {
                        b89Var2.f2279f.setValue(new x79(value4, ky5Var3.getValue()));
                        iv0Var2.mo5314z1(value4);
                        if (!b89Var2.m962g()) {
                            b89Var2.m971p(true);
                        }
                        de8 de8Var = b89Var2.f2283j;
                        int size = de8Var.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ((y79) de8Var.get(i10)).f41488p.m4325i(-2.0f);
                        }
                    }
                    k93Var.m6090p(false);
                }
                tp2 tp2VarM8106k = op2.m8106k(b89Var2, tp2Var, k93Var, (i4 >> 6) & 112);
                ky5 ky5Var5 = b89Var2.f2277d;
                iv0 iv0Var3 = b89Var2.f2274a;
                ks2 ks2VarM8107l = op2.m8107l(b89Var2, ks2Var, k93Var, (i4 >> 9) & 112);
                Object objM4851u = i15.m4851u(m83Var, k93Var);
                Object objMo5o = m83Var.mo5o(iv0Var3.mo5295h1(), ky5Var5.getValue());
                boolean zM6070f2 = k93Var.m6070f(b89Var2) | k93Var.m6070f(objM4851u);
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6070f2 || objM6051Q6 == obj) {
                    objM6051Q6 = new C0594q(b89Var2, objM4851u, null, (byte) 10);
                    k93Var.m6083l0(objM6051Q6);
                }
                ef5 ef5VarM11208v = vz4.m11208v((m83) objM6051Q6, k93Var, objMo5o);
                Object objMo5295h1 = iv0Var3.mo5295h1();
                ep2 ep2Var = ep2.f8161k;
                if (objMo5295h1 == ep2Var && ky5Var5.getValue() == ep2Var && ((Boolean) ef5VarM11208v.getValue()).booleanValue()) {
                    k93Var.m6065c0(-270520625);
                    k93Var.m6090p(false);
                    bh1Var2 = bh1Var;
                    z = false;
                } else {
                    k93Var.m6065c0(-272022668);
                    boolean z5 = i5 == 4;
                    Object objM6051Q7 = k93Var.m6051Q();
                    if (z5 || objM6051Q7 == obj) {
                        objM6051Q7 = new C0920ys(b89Var2);
                        k93Var.m6083l0(objM6051Q7);
                    }
                    C0920ys c0920ys = (C0920ys) objM6051Q7;
                    z = false;
                    ob5 ob5VarM8097b = op2.m8097b(b89Var2, tp2VarM8106k, ks2VarM8107l, c0920ys.f42287c, "Built-in", k93Var, 1575936, 8);
                    k93Var.m6065c0(-1255657861);
                    k93Var.m6090p(false);
                    ob5 ob5VarMo6714D = ob5Var.mo6714D(ob5VarM8097b.mo6714D(lb5.f19503i));
                    Object objM6051Q8 = k93Var.m6051Q();
                    if (objM6051Q8 == obj) {
                        objM6051Q8 = new C0438ls(c0920ys);
                        k93Var.m6083l0(objM6051Q8);
                    }
                    C0438ls c0438ls = (C0438ls) objM6051Q8;
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, c0438ls);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10366A(k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    bh1Var2 = bh1Var;
                    bh1Var2.mo25g(c0920ys, k93Var, Integer.valueOf((i4 >> 21) & 112));
                    k93Var.m6090p(true);
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(z);
            } else {
                k93Var.m6065c0(-270514673);
                k93Var.m6090p(false);
                bh1Var2 = bh1Var;
            }
        } else {
            bh1Var2 = bh1Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0771ur(b89Var, y73Var, ob5Var, tp2Var, ks2Var, m83Var, bh1Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0088  */
    /* JADX WARN: Code duplicated, block: B:27:0x009b A[LOOP:0: B:24:0x0086->B:27:0x009b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x00a3 A[EDGE_INSN: B:68:0x00a3->B:29:0x00a3 BREAK  A[LOOP:0: B:24:0x0086->B:27:0x009b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0078 -> B:23:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: H0 */
    public static final java.lang.Object m4748H0(p000.ep8 r17, long r18, p000.y73 r20, p000.ev0 r21) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hz0.m4748H0(ep8, long, y73, ev0):java.lang.Object");
    }

    /* JADX INFO: renamed from: I */
    public static final void m4749I(jf5 jf5Var, ob5 ob5Var, tp2 tp2Var, ks2 ks2Var, String str, bh1 bh1Var, k93 k93Var, int i, int i2) {
        int i3;
        ob5 ob5Var2;
        String str2;
        k93Var.m6067d0(657024243);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(jf5Var) : k93Var.m6074h(jf5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(tp2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6070f(ks2Var) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= k93Var.m6070f(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= k93Var.m6074h(bh1Var) ? 131072 : 65536;
        }
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            if (i4 != 0) {
                ob5Var = lb5.f19503i;
            }
            String str3 = i5 != 0 ? "AnimatedVisibility" : str;
            b89 b89VarM6448C = l14.m6448C(jf5Var, str3, k93Var, (i3 & 14) | ((i3 >> 9) & 112));
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = C0660rr.f31033p;
                k93Var.m6083l0(objM6051Q);
            }
            int i6 = i3 << 3;
            ob5Var2 = ob5Var;
            m4754L(b89VarM6448C, (y73) objM6051Q, ob5Var2, tp2Var, ks2Var, bh1Var, k93Var, (i6 & 896) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 3670016));
            str2 = str3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            str2 = str;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0734tr(jf5Var, ob5Var2, tp2Var, ks2Var, str2, bh1Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: I0 */
    public static final int m4750I0(float f, int i, float[] fArr) {
        float f2 = f >= 0.0f ? f : 0.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (Math.abs(f2 - f) > 1.05E-6f) {
            f2 = Float.NaN;
        }
        fArr[i] = f2;
        return !Float.isNaN(f2) ? 1 : 0;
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
    /* JADX INFO: renamed from: J */
    public static final void m4751J(boolean z, ob5 ob5Var, tp2 tp2Var, ks2 ks2Var, String str, bh1 bh1Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        tp2 tp2Var2;
        ks2 ks2Var2;
        String str2;
        mx0 mx0Var;
        mx0 mx0Var2 = fv7.f10109n;
        mx0 mx0Var3 = fv7.f10112q;
        mx0 mx0Var4 = fv7.f10106k;
        lx0 lx0Var = fv7.f10116u;
        k93Var.m6067d0(1799879339);
        int i2 = i | (k93Var.m6072g(z) ? 32 : 16) | 224640;
        if (k93Var.m6053T(i2 & 1, (599185 & i2) != 599184)) {
            tp2 tp2VarM8099d = op2.m8099d(null, 3);
            Map map = uk9.f35825a;
            tf8 tf8VarM11775L = x11.m11775L(0.0f, 400.0f, new x04(4294967297L), 1);
            Object obj = fv7.f10114s;
            if (lx0Var.equals(obj)) {
                mx0Var = mx0Var4;
            } else {
                mx0Var = lx0Var.equals(lx0Var) ? mx0Var3 : mx0Var2;
            }
            tp2 tp2VarM10355a = tp2VarM8099d.m10355a(op2.m8098c(mx0Var, tf8VarM11775L, new C0660rr(1, (byte) 17)));
            ks2 ks2VarM8100e = op2.m8100e(null, 3);
            tf8 tf8VarM11775L2 = x11.m11775L(0.0f, 400.0f, new x04(4294967297L), 1);
            if (lx0Var.equals(obj)) {
                mx0Var2 = mx0Var4;
            } else if (lx0Var.equals(lx0Var)) {
                mx0Var2 = mx0Var3;
            }
            ks2 ks2VarM6384a = ks2VarM8100e.m6384a(op2.m8101f(mx0Var2, tf8VarM11775L2, new C0660rr(1, (byte) 19)));
            b89 b89VarM6453H = l14.m6453H(Boolean.valueOf(z), "AnimatedVisibility", k93Var, ((i2 >> 3) & 14) | 48, 0);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = C0660rr.f31032o;
                k93Var.m6083l0(objM6051Q);
            }
            y73 y73Var = (y73) objM6051Q;
            lb5 lb5Var = lb5.f19503i;
            m4754L(b89VarM6453H, y73Var, lb5Var, tp2VarM10355a, ks2VarM6384a, bh1Var, k93Var, 1600944);
            ob5Var2 = lb5Var;
            tp2Var2 = tp2VarM10355a;
            str2 = "AnimatedVisibility";
            ks2Var2 = ks2VarM6384a;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            tp2Var2 = tp2Var;
            ks2Var2 = ks2Var;
            str2 = str;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0735ts(z, ob5Var2, tp2Var2, ks2Var2, str2, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: J0 */
    public static final Bundle m4752J0() {
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_SERVER_CLIENT_ID", "367346473273-ubfsttuiugsdr69ph1k8lic38inemchq.apps.googleusercontent.com");
        bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_NONCE", null);
        bundle.putString("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_HOSTED_DOMAIN_FILTER", null);
        bundle.putBoolean("com.google.android.libraries.identity.googleid.siwg.BUNDLE_KEY_AUTO_SELECT_ENABLED", true);
        bundle.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GOOGLE_ID_TOKEN_SUBTYPE", "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL");
        return bundle;
    }

    /* JADX INFO: renamed from: K */
    public static final void m4753K(boolean z, ob5 ob5Var, tp2 tp2Var, ks2 ks2Var, String str, bh1 bh1Var, k93 k93Var, int i, int i2) {
        int i3;
        bh1 bh1Var2;
        ob5 ob5Var2;
        String str2;
        k93Var.m6067d0(-1448730565);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6072g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(tp2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6070f(ks2Var) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= k93Var.m6070f(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            bh1Var2 = bh1Var;
            i3 |= k93Var.m6074h(bh1Var2) ? 131072 : 65536;
        } else {
            bh1Var2 = bh1Var;
        }
        if (k93Var.m6053T(i3 & 1, (74899 & i3) != 74898)) {
            if (i4 != 0) {
                ob5Var = lb5.f19503i;
            }
            String str3 = i5 != 0 ? "AnimatedVisibility" : str;
            b89 b89VarM6453H = l14.m6453H(Boolean.valueOf(z), str3, k93Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = C0660rr.f31031n;
                k93Var.m6083l0(objM6051Q);
            }
            int i6 = i3 << 3;
            ob5Var2 = ob5Var;
            m4754L(b89VarM6453H, (y73) objM6051Q, ob5Var2, tp2Var, ks2Var, bh1Var2, k93Var, (i6 & 896) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 3670016));
            str2 = str3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            str2 = str;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0698ss(z, ob5Var2, tp2Var, ks2Var, str2, bh1Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: L */
    public static final void m4754L(b89 b89Var, y73 y73Var, ob5 ob5Var, tp2 tp2Var, ks2 ks2Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        tp2 tp2Var2;
        ks2 ks2Var2;
        bh1 bh1Var2;
        k93Var.m6067d0(-497872534);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(b89Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            tp2Var2 = tp2Var;
            i2 |= k93Var.m6070f(tp2Var2) ? 2048 : 1024;
        } else {
            tp2Var2 = tp2Var;
        }
        if ((i & 24576) == 0) {
            ks2Var2 = ks2Var;
            i2 |= k93Var.m6070f(ks2Var2) ? 16384 : 8192;
        } else {
            ks2Var2 = ks2Var;
        }
        int i3 = i2 | 196608;
        if ((1572864 & i) == 0) {
            bh1Var2 = bh1Var;
            i3 |= k93Var.m6074h(bh1Var2) ? 1048576 : 524288;
        } else {
            bh1Var2 = bh1Var;
        }
        if (k93Var.m6053T(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z || objM6051Q == c0769up) {
                objM6051Q = new C0809vs(y73Var, b89Var);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM6477y = l14.m6477y(ob5Var, (n83) objM6051Q);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = C0032as.f1580l;
                k93Var.m6083l0(objM6051Q2);
            }
            int i6 = i5 | 196608 | i4 | (i3 & 7168) | (57344 & i3);
            int i7 = i3 << 6;
            m4747H(b89Var, y73Var, ob5VarM6477y, tp2Var2, ks2Var2, (m83) objM6051Q2, bh1Var2, k93Var, i6 | (29360128 & i7) | (i7 & 234881024));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0846ws(b89Var, y73Var, ob5Var, tp2Var, ks2Var, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: M */
    public static final void m4755M(String str, String str2, ob5 ob5Var, k93 k93Var, int i) {
        String upperCase;
        k93 k93Var2 = k93Var;
        str.getClass();
        str2.getClass();
        k93Var2.m6067d0(181976712);
        int i2 = (k93Var2.m6070f(str) ? 4 : 2) | i | (k93Var2.m6070f(str2) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.f26218a), jo7.m5801h(4280624421L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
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
            Character chM7648j0 = nl8.m7648j0(str);
            if (chM7648j0 != null) {
                String strValueOf = String.valueOf(chM7648j0.charValue());
                strValueOf.getClass();
                upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            } else {
                upperCase = "?";
            }
            int i3 = i2;
            pw8.m8565b(upperCase, null, bc1.f2451e, qu4.m8959o(18), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93Var2 = k93Var;
            if (nl8.m7654p0(str2)) {
                k93Var2.m6065c0(50645332);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(50507599);
                l14.m6457d(str2, null, ob8.m7960d(lb5.f19503i, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, ((i3 >> 3) & 14) | 12583344, 0, 8056);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ze1(str, str2, ob5Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX INFO: renamed from: N */
    public static final void m4756N(c43 c43Var, v27 v27Var, boolean z, w73 w73Var, k93 k93Var, int i) {
        String string;
        ef5 ef5Var;
        ef5 ef5Var2;
        int i2;
        lb5 lb5Var;
        k93 k93Var2;
        k93 k93Var3 = k93Var;
        String str = c43Var.f3688c;
        String str2 = c43Var.f3687b;
        w73Var.getClass();
        k93Var3.m6067d0(1517897358);
        int i3 = i | (k93Var3.m6070f(c43Var) ? 4 : 2) | (k93Var3.m6070f(v27Var) ? 32 : 16) | (k93Var3.m6072g(z) ? 256 : 128) | (k93Var3.m6074h(w73Var) ? 2048 : 1024);
        if (k93Var3.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            ue9 ue9Var = v27Var.f36460a;
            String str3 = ue9Var.f35577i;
            if (str3 == null || (string = nl8.m7639L0(str3).toString()) == null || nl8.m7654p0(string)) {
                string = null;
            }
            Context context = (Context) k93Var3.m6078j(AbstractC0097ck.f4513b);
            boolean zM6070f = k93Var3.m6070f(context) | k93Var3.m6070f(string);
            Object objM6051Q = k93Var3.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                if (string != null) {
                    yq3 yq3VarM1310a = br3.m1310a(C0863x8.m11977x(context, string));
                    C0826w8 c0826w8 = dr3.f6558a;
                    er3.m3149a(yq3VarM1310a, 0);
                    objM6051Q = yq3VarM1310a.m12708a();
                } else {
                    objM6051Q = null;
                }
                k93Var3.m6083l0(objM6051Q);
            }
            br3 br3Var = (br3) objM6051Q;
            boolean zM6070f2 = k93Var3.m6070f(string);
            Object objM6051Q2 = k93Var3.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up) {
                objM6051Q2 = i15.m4847q(null);
                k93Var3.m6083l0(objM6051Q2);
            }
            ef5 ef5Var3 = (ef5) objM6051Q2;
            boolean zM6070f3 = k93Var3.m6070f(string);
            Object objM6051Q3 = k93Var3.m6051Q();
            if (zM6070f3 || objM6051Q3 == c0769up) {
                objM6051Q3 = i15.m4847q(null);
                k93Var3.m6083l0(objM6051Q3);
            }
            ef5 ef5Var4 = (ef5) objM6051Q3;
            e42 e42Var = (e42) k93Var3.m6078j(oj1.f25525h);
            ce4 ce4Var = (ce4) k93Var3.m6078j(oj1.f25531n);
            Object[] objArr = {string, ef5Var3.getValue(), e42Var, ce4Var};
            boolean zM6070f4 = k93Var3.m6070f(ef5Var4) | k93Var3.m6070f(ef5Var3) | k93Var3.m6070f(e42Var) | k93Var3.m6066d(ce4Var.ordinal());
            Object objM6051Q4 = k93Var3.m6051Q();
            if (zM6070f4 || objM6051Q4 == c0769up) {
                ef5Var = ef5Var4;
                ef5Var2 = ef5Var3;
                objM6051Q4 = new af1(ef5Var2, e42Var, ce4Var, ef5Var, null, (byte) 0);
                k93Var3.m6083l0(objM6051Q4);
            } else {
                ef5Var = ef5Var4;
                ef5Var2 = ef5Var3;
            }
            ni0.m7562n(objArr, (m83) objM6051Q4, k93Var3);
            bc1 bc1Var = (bc1) ef5Var.getValue();
            long jM5801h = bc1Var != null ? bc1Var.f2457a : jo7.m5801h(4286941573L);
            ef5 ef5Var5 = ef5Var2;
            jg8 jg8VarM12565a = ya8.m12565a(jM5801h, x11.m11780Q(240, 0, null, 6), "community-cover-accent", k93Var3, 432, 8);
            String str4 = !nl8.m7654p0(str2) ? str2 : null;
            String strConcat = str4 != null ? "@".concat(nl8.m7661w0(str4, "@")) : str;
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ds7.m2498q(ob8.m7974r(lb5Var2, 104.0f), false, ec4.m2880a((dl8) kk8.f18134E.getValue(), new Object[]{strConcat}, k93Var3), new tr7(0), w73Var, 9), 0.0f, 2.0f, 0.0f, 4.0f, 5);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var3, 48);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            boolean z2 = k93Var3.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var3, numValueOf);
            tt4.m10369D(k93Var3);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 64.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7970n);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
            int i4 = i3 >> 3;
            m4757O(v27Var, z, ((bc1) jg8VarM12565a.getValue()).f2457a, ob8.m7960d(lb5Var2, 1.0f), k93Var3, 3072 | (i4 & 14) | (i4 & 112));
            String str5 = nl8.m7654p0(str) ? str2 : str;
            String str6 = c43Var.f3689d;
            ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var2, 54.0f);
            mx0 mx0Var = fv7.f10109n;
            uz0 uz0Var = uz0.f36301a;
            m4755M(str5, str6, uz0Var.m10834b(ob5VarM7970n2, mx0Var), k93Var3, 0);
            ob5 ob5VarM10834b = uz0Var.m10834b(ob8.m7970n(lb5Var2, 23.0f), fv7.f10113r);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM10834b, mt7Var), jo7.m5801h(4279637266L), e65.f7205r), 1.0f, jo7.m5801h(4279702802L), mt7Var);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode3 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l3 = k93Var3.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM6292o);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var3, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var3, qh1Var3, k93Var3);
            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P3);
            if (br3Var != null) {
                k93Var3.m6065c0(-1580259683);
                ob5 ob5VarM7960d = ob8.m7960d(lb5Var2, 1.0f);
                boolean zM6070f5 = k93Var3.m6070f(ef5Var5);
                Object objM6051Q5 = k93Var3.m6051Q();
                if (zM6070f5 || objM6051Q5 == c0769up) {
                    objM6051Q5 = new C0864x9(ef5Var5, (byte) 23);
                    k93Var3.m6083l0(objM6051Q5);
                }
                y73 y73Var = (y73) objM6051Q5;
                boolean zM6070f6 = k93Var3.m6070f(ef5Var5);
                Object objM6051Q6 = k93Var3.m6051Q();
                if (zM6070f6 || objM6051Q6 == c0769up) {
                    objM6051Q6 = new C0864x9(ef5Var5, (byte) 24);
                    k93Var3.m6083l0(objM6051Q6);
                }
                lb5Var = lb5Var2;
                i2 = 0;
                l14.m6457d(br3Var, null, ob5VarM7960d, y73Var, (y73) objM6051Q6, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8008);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                i2 = 0;
                lb5Var = lb5Var2;
                k93Var3.m6065c0(-1579871005);
                pw8.m8565b("♪", null, ((bc1) jg8VarM12565a.getValue()).f2457a, qu4.m8959o(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24582, 0, 262122);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            xo4.m12268c(k93Var2, ov6.m8179g(k93Var2, true, true, lb5Var, 23.0f));
            pw8.m8565b(strConcat, null, jo7.m5801h(4287203721L), qu4.m8959o(11), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(17), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239466);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 12.0f));
            String strM2880a = ue9Var.f35575g;
            if (strM2880a == null || nl8.m7654p0(strM2880a)) {
                strM2880a = null;
            }
            if (strM2880a == null) {
                k93Var.m6065c0(-2118713476);
                strM2880a = ec4.m2880a((dl8) tk8.f34229D0.getValue(), new Object[i2], k93Var);
            } else {
                k93Var.m6065c0(-2118715057);
            }
            k93Var.m6090p(i2);
            pw8.m8565b(strM2880a, null, ((bc1) jg8VarM12565a.getValue()).f2457a, qu4.m8959o(11), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(17), 2, false, 1, 0, null, null, k93Var, 24576, 25008, 239466);
            k93Var3 = k93Var;
            k93Var3.m6090p(true);
        } else {
            k93Var3.m6056W();
        }
        hj7 hj7VarM6095u = k93Var3.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new x30(c43Var, v27Var, z, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: O */
    public static final void m4757O(v27 v27Var, boolean z, long j, ob5 ob5Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        Object bf1Var;
        iy5 iy5Var;
        Object obj;
        v27 v27Var2 = v27Var;
        k93Var.m6067d0(-53115854);
        int i2 = i | (k93Var.m6070f(v27Var2) ? 4 : 2) | (k93Var.m6072g(z) ? 32 : 16) | (k93Var.m6068e(j) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            Long l = v27Var2.f36460a.f35578j;
            Object obj2 = null;
            if (l != null && l.longValue() > 0) {
                obj2 = l;
            }
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z2 || objM6051Q == c0769up) {
                u07 u07Var = u07.f34945a;
                objM6051Q = new iy5(re2.m9258d(yy8.m12773a(u07.f34946b)));
                k93Var.m6083l0(objM6051Q);
            }
            iy5 iy5Var2 = (iy5) objM6051Q;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zM6070f = ((i2 & 112) == 32) | k93Var.m6070f(obj2) | (i3 == 4) | k93Var.m6070f(iy5Var2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                iy5Var = iy5Var2;
                obj = obj2;
                bf1Var = new bf1(z, obj, v27Var2, iy5Var, null, (byte) 0);
                v27Var2 = v27Var2;
                k93Var.m6083l0(bf1Var);
            } else {
                obj = obj2;
                bf1Var = objM6051Q2;
                iy5Var = iy5Var2;
            }
            ni0.m7558l(v27Var2, boolValueOf, (m83) bf1Var, k93Var);
            boolean zM6070f2 = ((i2 & 896) == 256) | k93Var.m6070f(obj) | (i3 == 4) | k93Var.m6070f(iy5Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == c0769up) {
                Object ty0Var = new ty0(j, obj, v27Var2, iy5Var, (byte) 1);
                k93Var.m6083l0(ty0Var);
                objM6051Q3 = ty0Var;
            }
            ob5Var2 = ob5Var;
            z14.m12803a(ob5Var2, (y73) objM6051Q3, k93Var, 6);
        } else {
            ob5Var2 = ob5Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0546op(v27Var, z, j, ob5Var2, i);
        }
    }

    /* JADX INFO: renamed from: P */
    public static final i02 m4758P(y73 y73Var) {
        yc2 yc2Var = new yc2();
        y73Var.mo37c(yc2Var);
        float[] fArr = yc2Var.f41670b;
        ArrayList arrayList = yc2Var.f41669a;
        int size = arrayList.size();
        fArr.getClass();
        r00.m9049A(size, fArr.length);
        float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, 0, size);
        fArrCopyOfRange.getClass();
        return new i02(arrayList, fArrCopyOfRange);
    }

    /* JADX INFO: renamed from: Q */
    public static final void m4759Q(ob5 ob5Var, final InterfaceC0927yz interfaceC0927yz, b00 b00Var, lx0 lx0Var, int i, int i2, final bh1 bh1Var, k93 k93Var, final int i3, final int i4) {
        int i5;
        final ob5 ob5Var2;
        final b00 b00Var2;
        final lx0 lx0Var2;
        final int i6;
        final int i7;
        k93Var.m6067d0(-1303174015);
        int i8 = i4 & 1;
        if (i8 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= k93Var.m6070f(interfaceC0927yz) ? 32 : 16;
        }
        int i9 = i4 & 4;
        if (i9 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= k93Var.m6070f(b00Var) ? 256 : 128;
        }
        int i10 = i4 & 8;
        if (i10 != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= k93Var.m6070f(lx0Var) ? 2048 : 1024;
        }
        int i11 = i5 | 221184;
        if (k93Var.m6053T(i11 & 1, (599187 & i11) != 599186)) {
            if (i8 != 0) {
                ob5Var = lb5.f19503i;
            }
            ob5 ob5Var3 = ob5Var;
            if (i9 != 0) {
                b00Var = r00.f29642c;
            }
            b00 b00Var3 = b00Var;
            if (i10 != 0) {
                lx0Var = fv7.f10114s;
            }
            lx0 lx0Var3 = lx0Var;
            m4760R(ob5Var3, interfaceC0927yz, b00Var3, lx0Var3, fv7.f10083N, bh1Var, k93Var, (i11 & 14) | 1572864 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | 12804096);
            i6 = Integer.MAX_VALUE;
            i7 = Integer.MAX_VALUE;
            ob5Var2 = ob5Var3;
            lx0Var2 = lx0Var3;
            b00Var2 = b00Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            b00Var2 = b00Var;
            lx0Var2 = lx0Var;
            i6 = i;
            i7 = i2;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: qy2
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hz0.m4759Q(ob5Var2, interfaceC0927yz, b00Var2, lx0Var2, i6, i7, bh1Var, (k93) obj, i15.m4828F(i3 | 1), i4);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: R */
    public static final void m4760R(ob5 ob5Var, InterfaceC0927yz interfaceC0927yz, b00 b00Var, lx0 lx0Var, fv7 fv7Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        Object obj;
        byte b;
        boolean z;
        Object obj2;
        k93Var.m6067d0(-1956591841);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(interfaceC0927yz) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(b00Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(lx0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6066d(Integer.MAX_VALUE) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6066d(Integer.MAX_VALUE) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            obj = fv7Var;
            i2 |= k93Var.m6070f(obj) ? 1048576 : 524288;
        } else {
            obj = fv7Var;
        }
        if ((i & 12582912) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 4793491) != 4793490)) {
            int i4 = i3 & 3670016;
            boolean z2 = i4 == 1048576;
            Object objM6051Q = k93Var.m6051Q();
            Object obj3 = ti1.f33974a;
            if (z2 || objM6051Q == obj3) {
                obj.getClass();
                objM6051Q = new ty2();
                k93Var.m6083l0(objM6051Q);
            }
            ty2 ty2Var = (ty2) objM6051Q;
            int i5 = i3 >> 3;
            boolean zM6070f = ((((i5 & 14) ^ 6) > 4 && k93Var.m6070f(interfaceC0927yz)) || (i5 & 6) == 4) | ((((i5 & 112) ^ 48) > 32 && k93Var.m6070f(b00Var)) || (i5 & 48) == 32) | ((((i5 & 896) ^ 384) > 256 && k93Var.m6070f(lx0Var)) || (i5 & 384) == 256) | ((((i5 & 7168) ^ 3072) > 2048 && k93Var.m6066d(Integer.MAX_VALUE)) || (i5 & 3072) == 2048) | ((((57344 & i5) ^ 24576) > 16384 && k93Var.m6066d(Integer.MAX_VALUE)) || (i5 & 24576) == 16384) | k93Var.m6070f(ty2Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj3) {
                Object vy2Var = new vy2(interfaceC0927yz, b00Var, interfaceC0927yz.mo734a(), new ct1(lx0Var), b00Var.mo734a(), ty2Var);
                k93Var.m6083l0(vy2Var);
                objM6051Q2 = vy2Var;
            }
            vy2 vy2Var2 = (vy2) objM6051Q2;
            boolean z3 = (i4 == 1048576) | ((i3 & 29360128) == 8388608) | ((i3 & 458752) == 131072);
            Object objM6051Q3 = k93Var.m6051Q();
            if (z3 || objM6051Q3 == obj3) {
                ArrayList arrayList = new ArrayList();
                b = 2;
                z = true;
                arrayList.add(new bh1(-1192950673, true, new C0388kf(bh1Var, (byte) 2)));
                fv7Var.getClass();
                k93Var.m6083l0(arrayList);
                obj2 = arrayList;
            } else {
                b = 2;
                z = true;
                obj2 = objM6051Q3;
            }
            bh1 bh1Var2 = new bh1(1271844412, z, new i63((List) obj2, b));
            boolean zM6070f2 = k93Var.m6070f(vy2Var2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q4 == obj3) {
                objM6051Q4 = new cd5(vy2Var2);
                k93Var.m6083l0(objM6051Q4);
            }
            s15 s15Var = (s15) objM6051Q4;
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15Var);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            ml1.m7230r(0, bh1Var2, k93Var, true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new zg1(ob5Var, interfaceC0927yz, b00Var, lx0Var, fv7Var, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: S */
    public static final void m4761S(jv3 jv3Var, String str, w73 w73Var, w73 w73Var2, k93 k93Var, int i) {
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(806360556);
        int i2 = i | (k93Var.m6066d(jv3Var.ordinal()) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(w73Var2) ? 2048 : 1024);
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            boolean zM6070f = k93Var.m6070f(bz0VarM5341K) | ((i2 & 896) == 256);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new r20(bz0VarM5341K, w73Var, (byte) 2);
                k93Var.m6083l0(objM6051Q);
            }
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, Float.NaN, false, ot7.m8137c(34.0f, 34.0f, 12), iv3.f15262a, bc1.f2451e, bc1.m1005c(0.72f, bc1.f2448b), null, new qh1((byte) 29), new gb5(false, !bz0VarM5341K.m1382b()), e72.m2831y(826588248, new C0150dz((w73) objM6051Q, jv3Var, str, bz0VarM5341K, w73Var, w73Var2, (byte) 1), k93Var), k93Var, ((i2 >> 6) & 14) | 805502976, 197040, 1112);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) jv3Var, str, (i83) w73Var, (Object) w73Var2, i, (byte) 12);
        }
    }

    /* JADX INFO: renamed from: T */
    public static final t04 m4762T(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new t04(i, i2, ((int) (j2 >> 32)) + i, ((int) (j2 & 4294967295L)) + i2);
    }

    /* JADX INFO: renamed from: U */
    public static final void m4763U(y64 y64Var, ob5 ob5Var, xh4 xh4Var, mh4 mh4Var, k93 k93Var, int i) {
        k93Var.m6067d0(1055276397);
        int i2 = (k93Var.m6074h(y64Var) ? 4 : 2) | i | (k93Var.m6070f(ob5Var) ? 32 : 16) | (k93Var.m6070f(xh4Var) ? 256 : 128) | (k93Var.m6070f(mh4Var) ? 2048 : 1024);
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            kf2.m6226f(e72.m2831y(-933153643, new kh4(xh4Var, ob5Var, mh4Var, i15.m4851u(y64Var, k93Var), (byte) 0), k93Var), k93Var, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20(y64Var, ob5Var, xh4Var, mh4Var, i, (byte) 18);
        }
    }

    /* JADX INFO: renamed from: V */
    public static void m4764V(float f, int i, float[] fArr) {
        float f2;
        float f3;
        float f4;
        int iM7752k = nv4.m7752k(i, 0, 2);
        oa1 oa1Var = cp2.f4899a;
        float f5 = (2 - iM7752k) * 190.0f;
        float fM7913i = cp2.f4899a.m7913i(f, 120.0f + f5, f5 + 2420.0f);
        float fM1992a = cp2.m1992a(f, 2050.0f, 5500.0f);
        if (iM7752k == 0) {
            f3 = 200.0f;
            f4 = 312.31528f;
            f2 = 356.65027f;
        } else {
            float f6 = iM7752k;
            float f7 = (25.0f * f6) + 130.0f;
            f2 = 100.0f - (f6 * 15.0f);
            f3 = (-250.0f) - (f6 * 100.0f);
            f4 = f7;
        }
        float f8 = f13525r[iM7752k];
        fArr[0] = ov6.m8174b(f3, f8, fM1992a, ov6.m8174b(f8, 680.0f, fM7913i, 680.0f));
        float f9 = f13526s[iM7752k];
        fArr[1] = ov6.m8174b(f4, f9, fM1992a, ov6.m8174b(f9, 800.0f, fM7913i, 800.0f)) - (((float) Math.pow((float) Math.sin(3.1415927f * fM1992a), 2.0d)) * 80.0f);
        float f10 = f13527t[iM7752k];
        fArr[2] = ov6.m8174b(f2, f10, fM1992a, ov6.m8198z(fM7913i, 0.3f, 0.7f, f10));
        fArr[3] = (fM7913i - fM1992a) * (iM7752k == 0 ? 5.0f : -7.0f);
        float f11 = (1.0f - fM7913i) * (-14.0f);
        if (iM7752k == 0) {
            fM1992a = 0.0f;
        }
        fArr[4] = (fM1992a * 9.0f) + f11;
    }

    /* JADX INFO: renamed from: W */
    public static ob5 m4765W(ob5 ob5Var, C0723tg c0723tg, boolean z, qw2 qw2Var) {
        return ob5Var.mo6714D(new C0242gg(c0723tg, z, qw2Var));
    }

    /* JADX INFO: renamed from: X */
    public static final Object m4766X(C0723tg c0723tg, float f, C0686sg c0686sg, i02 i02Var, Object obj, InterfaceC0181et interfaceC0181et, zo8 zo8Var) {
        Object objM2030m;
        float fM4813f = i02Var.m4813f(obj);
        zj7 zj7Var = new zj7();
        zj7Var.f43474i = Float.isNaN(c0723tg.f33908f.m4324h()) ? 0.0f : c0723tg.f33908f.m4324h();
        if (!Float.isNaN(fM4813f)) {
            float f2 = zj7Var.f43474i;
            if (f2 != fM4813f && (objM2030m = cp4.m2030m(f2, fM4813f, f, interfaceC0181et, new C0090cd(c0686sg, zj7Var, (byte) 1), zo8Var)) == ap1.f1423i) {
                return objM2030m;
            }
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078 A[LOOP:0: B:22:0x0065->B:25:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x007c A[EDGE_INSN: B:50:0x007c->B:27:0x007c BREAK  A[LOOP:0: B:22:0x0065->B:25:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0058 -> B:21:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: Y */
    public static final java.lang.Object m4767Y(p000.ep8 r12, long r13, p000.pn1 r15) {
        /*
            boolean r0 = r15 instanceof p000.dc2
            if (r0 == 0) goto L13
            r0 = r15
            dc2 r0 = (p000.dc2) r0
            int r1 = r0.f5831o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5831o = r1
            goto L18
        L13:
            dc2 r0 = new dc2
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f5830n
            int r1 = r0.f5831o
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2d
            bk7 r12 = r0.f5829m
            ep8 r13 = r0.f5828l
            p000.yy4.m12769w(r15)
            r11 = r13
            r13 = r12
            r12 = r11
            goto L5b
        L2d:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r12)
            return r3
        L33:
            p000.yy4.m12769w(r15)
            fp8 r15 = r12.f8176m
            ft6 r15 = r15.f9778B
            boolean r15 = m4783q0(r15, r13)
            if (r15 != 0) goto Lbd
            bk7 r15 = new bk7
            r15.<init>()
            r15.f2804i = r13
        L47:
            r0.f5828l = r12
            r0.f5829m = r15
            r0.f5831o = r2
            gt6 r13 = p000.gt6.f11791j
            java.lang.Object r13 = r12.m3135c(r13, r0)
            ap1 r14 = p000.ap1.f1423i
            if (r13 != r14) goto L58
            return r14
        L58:
            r11 = r15
            r15 = r13
            r13 = r11
        L5b:
            ft6 r15 = (p000.ft6) r15
            java.util.List r14 = r15.f9983a
            int r1 = r14.size()
            r4 = 0
            r5 = r4
        L65:
            if (r5 >= r1) goto L7b
            java.lang.Object r6 = r14.get(r5)
            r7 = r6
            nt6 r7 = (p000.nt6) r7
            long r7 = r7.f24343a
            long r9 = r13.f2804i
            boolean r7 = p000.mt6.m7329a(r7, r9)
            if (r7 != 0) goto L7c
            int r5 = r5 + 1
            goto L65
        L7b:
            r6 = r3
        L7c:
            nt6 r6 = (p000.nt6) r6
            if (r6 != 0) goto L82
            r6 = r3
            goto Lb4
        L82:
            boolean r14 = p000.cp4.m2039v(r6)
            if (r14 == 0) goto La8
            java.util.List r14 = r15.f9983a
            int r15 = r14.size()
        L8e:
            if (r4 >= r15) goto L9e
            java.lang.Object r1 = r14.get(r4)
            r5 = r1
            nt6 r5 = (p000.nt6) r5
            boolean r5 = r5.f24346d
            if (r5 != 0) goto L9f
            int r4 = r4 + 1
            goto L8e
        L9e:
            r1 = r3
        L9f:
            nt6 r1 = (p000.nt6) r1
            if (r1 == 0) goto Lb4
            long r14 = r1.f24343a
            r13.f2804i = r14
            goto Lbe
        La8:
            long r14 = p000.cp4.m2003J(r6, r2)
            r4 = 0
            boolean r14 = p000.nq5.m7691c(r14, r4)
            if (r14 != 0) goto Lbe
        Lb4:
            if (r6 == 0) goto Lbd
            boolean r12 = r6.m7709c()
            if (r12 != 0) goto Lbd
            return r6
        Lbd:
            return r3
        Lbe:
            r15 = r13
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hz0.m4767Y(ep8, long, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ca A[LOOP:0: B:25:0x00b6->B:28:0x00ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf A[EDGE_INSN: B:63:0x00cf->B:30:0x00cf BREAK  A[LOOP:0: B:25:0x00b6->B:28:0x00ca], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0156 -> B:57:0x015c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: Z */
    public static final java.lang.Object m4768Z(p000.ep8 r18, long r19, int r21, p000.kc2 r22, p000.ev0 r23) {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hz0.m4768Z(ep8, long, int, kc2, ev0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a0 */
    public static final Object m4769a0(ep8 ep8Var, long j, ev0 ev0Var) {
        fc2 fc2Var;
        Object obj;
        nt6 nt6Var;
        ck7 ck7Var;
        xj7 xj7Var;
        nt6 nt6Var2;
        if (ev0Var instanceof fc2) {
            fc2Var = (fc2) ev0Var;
            int i = fc2Var.f9187p;
            if ((i & Integer.MIN_VALUE) != 0) {
                fc2Var.f9187p = i - Integer.MIN_VALUE;
            } else {
                fc2Var = new fc2(ev0Var);
            }
        } else {
            fc2Var = new fc2(ev0Var);
        }
        Object obj2 = fc2Var.f9186o;
        int i2 = fc2Var.f9187p;
        if (i2 == 0) {
            yy4.m12769w(obj2);
            if (!m4783q0(ep8Var.f8176m.f9778B, j)) {
                List list = ep8Var.f8176m.f9778B.f9983a;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i3);
                    if (mt6.m7329a(((nt6) obj).f24343a, j)) {
                        break;
                    }
                    i3++;
                }
                nt6Var = (nt6) obj;
                if (nt6Var != null) {
                    ck7 ck7Var2 = new ck7();
                    ck7 ck7Var3 = new ck7();
                    ck7Var3.f4584i = nt6Var;
                    long jMo7994b = ep8Var.m3137e().mo7994b();
                    try {
                        xj7 xj7Var2 = new xj7();
                        m83 gc2Var = new gc2(xj7Var2, ck7Var3, ck7Var2, null, (byte) 0);
                        fc2Var.f9183l = nt6Var;
                        fc2Var.f9184m = ck7Var2;
                        fc2Var.f9185n = xj7Var2;
                        fc2Var.f9187p = 1;
                        Object objM3138f = ep8Var.m3138f(jMo7994b, gc2Var, fc2Var);
                        Object obj3 = ap1.f1423i;
                        if (objM3138f == obj3) {
                            return obj3;
                        }
                        xj7Var = xj7Var2;
                        ck7Var = ck7Var2;
                    } catch (ht6 unused) {
                        ck7Var = ck7Var2;
                        nt6Var2 = (nt6) ck7Var.f4584i;
                        if (nt6Var2 != null) {
                            return nt6Var2;
                        }
                        return nt6Var;
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        xj7Var = fc2Var.f9185n;
        ck7Var = fc2Var.f9184m;
        nt6Var = fc2Var.f9183l;
        try {
            yy4.m12769w(obj2);
        } catch (ht6 unused2) {
            nt6Var2 = (nt6) ck7Var.f4584i;
            if (nt6Var2 != null) {
                return nt6Var2;
            }
            return nt6Var;
        }
        if (xj7Var.f40405i) {
            nt6 nt6Var3 = (nt6) ck7Var.f4584i;
            return nt6Var3 == null ? nt6Var : nt6Var3;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c6 A[LOOP:0: B:25:0x00b2->B:28:0x00c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb A[EDGE_INSN: B:63:0x00cb->B:30:0x00cb BREAK  A[LOOP:0: B:25:0x00b2->B:28:0x00c6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x014a -> B:57:0x0150). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b0 */
    public static final java.lang.Object m4770b0(p000.ep8 r18, long r19, p000.m83 r21, p000.ev0 r22) {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hz0.m4770b0(ep8, long, m83, ev0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ca A[LOOP:0: B:25:0x00b6->B:28:0x00ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf A[EDGE_INSN: B:63:0x00cf->B:30:0x00cf BREAK  A[LOOP:0: B:25:0x00b6->B:28:0x00ca], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0159 -> B:57:0x015f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c0 */
    public static final java.lang.Object m4771c0(p000.ep8 r18, long r19, int r21, p000.m83 r22, p000.ev0 r23) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hz0.m4771c0(ep8, long, int, m83, ev0):java.lang.Object");
    }

    /* JADX INFO: renamed from: d0 */
    public static C0958zt m4772d0(List list, y73 y73Var, m83 m83Var) {
        Object next;
        list.getClass();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Comparable comparable = (Comparable) y73Var.mo37c(next);
                do {
                    Object next2 = it.next();
                    Comparable comparable2 = (Comparable) y73Var.mo37c(next2);
                    if (comparable.compareTo(comparable2) < 0) {
                        next = next2;
                        comparable = comparable2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        if (next == null) {
            px7.m8571h("Unable to build char tree from an empty list");
            return null;
        }
        ((Number) y73Var.mo37c(next)).intValue();
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Number) y73Var.mo37c(it2.next())).intValue() == 0) {
                    fr2.m3618q("There should be no empty entries");
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        m4773e0(arrayList, list, 0, y73Var, m83Var);
        arrayList.trimToSize();
        new m70((char) 0, wn2.f38991i, arrayList);
        return new C0958zt((byte) 2);
    }

    /* JADX INFO: renamed from: e0 */
    public static void m4773e0(ArrayList arrayList, List list, int i, y73 y73Var, m83 m83Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Character ch = (Character) m83Var.mo5o(obj, Integer.valueOf(i));
            ch.getClass();
            Object arrayList2 = linkedHashMap.get(ch);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(ch, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            char cCharValue = ((Character) entry.getKey()).charValue();
            List list2 = (List) entry.getValue();
            int i2 = i + 1;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list2) {
                if (((Number) y73Var.mo37c(obj2)).intValue() > i2) {
                    arrayList4.add(obj2);
                }
            }
            m4773e0(arrayList3, arrayList4, i2, y73Var, m83Var);
            arrayList3.trimToSize();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list2) {
                if (((Number) y73Var.mo37c(obj3)).intValue() == i2) {
                    arrayList5.add(obj3);
                }
            }
            arrayList.add(new m70(cCharValue, arrayList5, arrayList3));
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static Object m4774f0(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(hz0.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* JADX INFO: renamed from: g0 */
    public static final long m4775g0(int i, int i2, hb8 hb8Var, dx7 dx7Var, hb8 hb8Var2) {
        int i3;
        int i4;
        if (!z14.m12812k(hb8Var, hb8.f12501c)) {
            i = m4744E0(hb8Var.f12502a, dx7Var);
            i2 = m4744E0(hb8Var.f12503b, dx7Var);
        }
        w82 w82Var = hb8Var2.f12502a;
        w82 w82Var2 = hb8Var2.f12503b;
        if ((w82Var instanceof u82) && i != Integer.MIN_VALUE && i != Integer.MAX_VALUE && i > (i4 = ((u82) w82Var).f35270a)) {
            i = i4;
        }
        if ((w82Var2 instanceof u82) && i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && i2 > (i3 = ((u82) w82Var2).f35270a)) {
            i2 = i3;
        }
        return (((long) i) << 32) | (((long) i2) & 4294967295L);
    }

    /* JADX INFO: renamed from: h0 */
    public static final double m4776h0(int i, int i2, int i3, int i4, dx7 dx7Var, hb8 hb8Var) {
        double dMax;
        double d = i;
        double d2 = ((double) i3) / d;
        double d3 = i2;
        double d4 = ((double) i4) / d3;
        int iOrdinal = dx7Var.ordinal();
        if (iOrdinal == 0) {
            dMax = Math.max(d2, d4);
        } else {
            if (iOrdinal != 1) {
                fr2.m3615n();
                return 0.0d;
            }
            dMax = Math.min(d2, d4);
        }
        w82 w82Var = hb8Var.f12502a;
        if (w82Var instanceof u82) {
            double d5 = ((double) ((u82) w82Var).f35270a) / d;
            if (dMax > d5) {
                dMax = d5;
            }
        }
        w82 w82Var2 = hb8Var.f12503b;
        if (w82Var2 instanceof u82) {
            double d6 = ((double) ((u82) w82Var2).f35270a) / d3;
            if (dMax > d6) {
                return d6;
            }
        }
        return dMax;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Object m4777i0(rt6 rt6Var, y73 y73Var, w73 w73Var, w73 w73Var2, m83 m83Var, nn1 nn1Var) {
        Object objM12816o = z14.m12816o(rt6Var, new jc2(new u42((byte) 10), new im0(y73Var, (byte) 3), m83Var, w73Var2, new C0790v9(w73Var, (byte) 4), (nn1) null), nn1Var);
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (objM12816o != ap1Var) {
            objM12816o = dc9Var;
        }
        return objM12816o == ap1Var ? objM12816o : dc9Var;
    }

    /* JADX INFO: renamed from: j0 */
    public static Object m4778j0(rt6 rt6Var, y73 y73Var, w73 w73Var, m83 m83Var, nn1 nn1Var, int i) {
        if ((i & 2) != 0) {
            w73Var = new u42((byte) 8);
        }
        Object objM12816o = z14.m12816o(rt6Var, new jc2(y73Var, m83Var, w73Var, new u42((byte) 9), (nn1) null, (byte) 1), nn1Var);
        return objM12816o == ap1.f1423i ? objM12816o : dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: k0 */
    public static final java.lang.Object m4779k0(p000.ep8 r4, long r5, p000.y73 r7, p000.ev0 r8) {
        /*
            boolean r0 = r8 instanceof p000.lc2
            if (r0 == 0) goto L13
            r0 = r8
            lc2 r0 = (p000.lc2) r0
            int r1 = r0.f19529o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19529o = r1
            goto L18
        L13:
            lc2 r0 = new lc2
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f19528n
            int r1 = r0.f19529o
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            y73 r4 = r0.f19527m
            ep8 r5 = r0.f19526l
            p000.yy4.m12769w(r8)
            r7 = r4
            r4 = r5
            goto L44
        L2b:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r4)
            r4 = 0
            return r4
        L32:
            p000.yy4.m12769w(r8)
        L35:
            r0.f19526l = r4
            r0.f19527m = r7
            r0.f19529o = r2
            java.lang.Object r8 = m4767Y(r4, r5, r0)
            ap1 r5 = p000.ap1.f1423i
            if (r8 != r5) goto L44
            return r5
        L44:
            nt6 r8 = (p000.nt6) r8
            if (r8 != 0) goto L4b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4b:
            boolean r5 = p000.cp4.m2039v(r8)
            if (r5 == 0) goto L54
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L54:
            r7.mo37c(r8)
            long r5 = r8.f24343a
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hz0.m4779k0(ep8, long, y73, ev0):java.lang.Object");
    }

    /* JADX INFO: renamed from: n0 */
    public static final boolean m4780n0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: o0 */
    public static final pr3 m4781o0() {
        pr3 pr3Var = f13514D;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new oz5(9.0f, 16.17f));
        arrayList.add(new nz5(4.83f, 12.0f));
        arrayList.add(new vz5(-1.42f, 1.41f));
        arrayList.add(new nz5(9.0f, 19.0f));
        arrayList.add(new nz5(21.0f, 7.0f));
        arrayList.add(new vz5(-1.41f, -1.41f));
        arrayList.add(kz5.f18863c);
        or3.m8122d(or3Var, arrayList, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f13514D = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096 A[LOOP:0: B:23:0x0083->B:26:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x009a A[EDGE_INSN: B:67:0x009a->B:28:0x009a BREAK  A[LOOP:0: B:23:0x0083->B:26:0x0096], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0075 -> B:22:0x007a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: p0 */
    public static final java.lang.Object m4782p0(p000.ep8 r17, long r18, p000.y73 r20, p000.ev0 r21) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hz0.m4782p0(ep8, long, y73, ev0):java.lang.Object");
    }

    /* JADX INFO: renamed from: q0 */
    public static final boolean m4783q0(ft6 ft6Var, long j) {
        Object obj;
        List list = ft6Var.f9983a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (mt6.m7329a(((nt6) obj).f24343a, j)) {
                break;
            }
            i++;
        }
        nt6 nt6Var = (nt6) obj;
        if (nt6Var != null && nt6Var.f24346d) {
            z = true;
        }
        return !z;
    }

    /* JADX INFO: renamed from: r0 */
    public static final void m4784r0(o15 o15Var, vy2 vy2Var, long j, y73 y73Var) {
        if (xo4.m12283r(xo4.m12281p(o15Var)) != 0.0f) {
            vy2Var.getClass();
            o15Var.mo26S(o15Var.mo28l(Integer.MAX_VALUE));
            return;
        }
        xo4.m12281p(o15Var);
        l36 l36VarMo30s = o15Var.mo30s(j);
        y73Var.mo37c(l36VarMo30s);
        vy2Var.getClass();
        l36VarMo30s.mo3181Z();
        l36VarMo30s.mo3180X();
    }

    /* JADX INFO: renamed from: s0 */
    public static final float m4785s0(zj9 zj9Var, int i) {
        return i == 2 ? zj9Var.mo7996f() * 0.0069444445f : zj9Var.mo7996f();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x0488 -> B:151:0x05ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x05d5 -> B:148:0x05de). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:154:0x0602 -> B:79:0x03d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:164:0x0668 -> B:165:0x0671). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x024a -> B:31:0x024e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0316 -> B:31:0x024e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0343 -> B:72:0x03ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x039b -> B:69:0x03a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x044a -> B:85:0x03fa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18581. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: t0 */
    public static final java.lang.Object m4786t0(p000.ep8 r28, p000.nt6 r29, p000.u42 r30, p000.im0 r31, p000.m83 r32, p000.w73 r33, p000.C0790v9 r34, p000.ev0 r35) {
        /*
            Method dump skipped, instruction units count: 1858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hz0.m4786t0(ep8, nt6, u42, im0, m83, w73, v9, ev0):java.lang.Object");
    }

    /* JADX INFO: renamed from: u0 */
    public static final void m4787u0(af8 af8Var, z31 z31Var) {
        af8Var.getClass();
        z31Var.getClass();
        t01 t01VarMo285b = af8Var.mo285b();
        if (t01VarMo285b.mo287r()) {
            fr2.m3618q("Buffer is empty");
            return;
        }
        w18 w18Var = t01VarMo285b.f33166i;
        w18Var.getClass();
        byte[] bArr = w18Var.f37964a;
        int i = w18Var.f37965b;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, w18Var.f37966c - i);
        byteBufferWrap.getClass();
        z31Var.mo37c(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i;
        if (iPosition != 0) {
            if (iPosition < 0) {
                fr2.m3619r("Returned negative read bytes count");
            } else if (iPosition <= w18Var.m11235b()) {
                t01VarMo285b.m9979p(iPosition);
            } else {
                fr2.m3619r("Returned too many bytes");
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public static final C0059bi m4788v0(k93 k93Var) {
        Context applicationContext = ((Context) k93Var.m6078j(AbstractC0097ck.f4513b)).getApplicationContext();
        qn4 qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
        boolean zM6070f = k93Var.m6070f(applicationContext) | k93Var.m6070f(qn4VarMo1185g);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            applicationContext.getClass();
            objM6051Q = new C0059bi(applicationContext, qn4VarMo1185g);
            k93Var.m6083l0(objM6051Q);
        }
        return (C0059bi) objM6051Q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w0 */
    public static final Object m4789w0(w73 w73Var, m83 m83Var, pn1 pn1Var) {
        C0315ig c0315ig;
        if (pn1Var instanceof C0315ig) {
            c0315ig = (C0315ig) pn1Var;
            int i = c0315ig.f14508m;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0315ig.f14508m = i - Integer.MIN_VALUE;
            } else {
                c0315ig = new C0315ig(pn1Var);
            }
        } else {
            c0315ig = new C0315ig(pn1Var);
        }
        Object obj = c0315ig.f14507l;
        int i2 = c0315ig.f14508m;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                C0594q c0594q = new C0594q(w73Var, m83Var, null, (byte) 6);
                c0315ig.f14508m = 1;
                Object objM5370t = iz1.m5370t(c0594q, c0315ig);
                ap1 ap1Var = ap1.f1423i;
                if (objM5370t == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
        } catch (C0168eg unused) {
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: x0 */
    public static dz3 m4790x0(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        Object obj3 = list.get(1);
        qx8 qx8Var = obj2 != null ? (qx8) qx8.f29537i.mo2259o(obj2) : null;
        obj3.getClass();
        return new dz3(qx8Var, (xb9) f13513C.mo2259o(obj3));
    }

    /* JADX INFO: renamed from: y0 */
    public static final Long m4791y0(v02 v02Var) {
        String string;
        String strMo5733e = v02Var.mo671a().mo5733e("Retry-After");
        if (strMo5733e != null && (string = nl8.m7639L0(strMo5733e).toString()) != null) {
            Long lM10763a0 = ul8.m10763a0(10, string);
            if (lM10763a0 != null) {
                if (lM10763a0.longValue() < 0) {
                    lM10763a0 = null;
                }
                if (lM10763a0 != null) {
                    long jLongValue = lM10763a0.longValue();
                    if (jLongValue > 9223372036854775L) {
                        jLongValue = 9223372036854775L;
                    }
                    return Long.valueOf(jLongValue * 1000);
                }
            }
            try {
                long j = az1.m708a(string).f5706q;
                String strMo5733e2 = v02Var.mo671a().mo5733e("Date");
                long j2 = j - (strMo5733e2 != null ? az1.m708a(strMo5733e2) : ay1.m703a(null)).f5706q;
                return Long.valueOf(j2 >= 0 ? j2 : 0L);
            } catch (IllegalArgumentException | IllegalStateException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public static final t04 m4792z0(uj7 uj7Var) {
        return new t04(Math.round(uj7Var.f35799a), Math.round(uj7Var.f35800b), Math.round(uj7Var.f35801c), Math.round(uj7Var.f35802d));
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: A */
    public void mo133A(int i) {
        mo4794m0(Integer.valueOf(i));
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: B */
    public void mo134B(g48 g48Var, int i, a74 a74Var, Object obj) {
        g48Var.getClass();
        a74Var.getClass();
        mo4793l0(g48Var, i);
        if (a74Var.mo24e().mo3925c()) {
            mo152g(a74Var, obj);
        } else if (obj == null) {
            mo150e();
        } else {
            mo152g(a74Var, obj);
        }
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: C */
    public void mo135C(long j) {
        mo4794m0(Long.valueOf(j));
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: E */
    public final eo2 mo137E(n37 n37Var, int i) {
        mo4793l0(n37Var, i);
        return mo158m(n37Var.mo537j(i));
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: F */
    public void mo138F(String str) {
        str.getClass();
        mo4794m0(str);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: G */
    public final void mo139G(g48 g48Var, int i, float f) {
        g48Var.getClass();
        mo4793l0(g48Var, i);
        mo162q(f);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: a */
    public void mo146a(g48 g48Var) {
        g48Var.getClass();
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: c */
    public zi1 mo148c(g48 g48Var) {
        g48Var.getClass();
        return this;
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: e */
    public void mo150e() {
        throw new m48("'null' is not supported by default");
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: h */
    public void mo153h(double d) {
        mo4794m0(Double.valueOf(d));
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: i */
    public void mo154i(short s) {
        mo4794m0(Short.valueOf(s));
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: j */
    public final void mo155j(g48 g48Var, int i, long j) {
        g48Var.getClass();
        mo4793l0(g48Var, i);
        mo135C(j);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: k */
    public void mo156k(byte b) {
        mo4794m0(Byte.valueOf(b));
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: l */
    public void mo157l(boolean z) {
        mo4794m0(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: l0 */
    public void mo4793l0(g48 g48Var, int i) {
        g48Var.getClass();
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: m */
    public eo2 mo158m(g48 g48Var) {
        g48Var.getClass();
        return this;
    }

    /* JADX INFO: renamed from: m0 */
    public void mo4794m0(Object obj) {
        throw new m48("Non-serializable " + fk7.m3566a(obj.getClass()) + " is not supported by " + fk7.m3566a(getClass()) + " encoder");
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: n */
    public final void mo159n(g48 g48Var, int i, boolean z) {
        g48Var.getClass();
        mo4793l0(g48Var, i);
        mo157l(z);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: p */
    public final void mo161p(g48 g48Var, int i, a74 a74Var, Object obj) {
        g48Var.getClass();
        a74Var.getClass();
        mo4793l0(g48Var, i);
        mo152g(a74Var, obj);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: q */
    public void mo162q(float f) {
        mo4794m0(Float.valueOf(f));
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: r */
    public final void mo163r(g48 g48Var, int i, double d) {
        g48Var.getClass();
        mo4793l0(g48Var, i);
        mo153h(d);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: s */
    public final void mo164s(n37 n37Var, int i, byte b) {
        mo4793l0(n37Var, i);
        mo156k(b);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: t */
    public void mo165t(char c) {
        mo4794m0(Character.valueOf(c));
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: u */
    public void mo166u(g48 g48Var, int i) {
        g48Var.getClass();
        mo4794m0(Integer.valueOf(i));
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: w */
    public final void mo168w(n37 n37Var, int i, short s) {
        mo4793l0(n37Var, i);
        mo154i(s);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: x */
    public final void mo169x(int i, int i2, g48 g48Var) {
        g48Var.getClass();
        mo4793l0(g48Var, i);
        mo133A(i2);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: y */
    public final void mo170y(g48 g48Var, int i, String str) {
        g48Var.getClass();
        str.getClass();
        mo4793l0(g48Var, i);
        mo138F(str);
    }

    @Override // p000.zi1
    /* JADX INFO: renamed from: z */
    public final void mo171z(n37 n37Var, int i, char c) {
        mo4793l0(n37Var, i);
        mo165t(c);
    }
}
