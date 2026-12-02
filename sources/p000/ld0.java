package p000;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.view.inputmethod.ExtractedText;
import com.skiy.lane.R;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ld0 {

    /* JADX INFO: renamed from: A */
    public static final oc1 f19547A;

    /* JADX INFO: renamed from: B */
    public static final oc1 f19548B;

    /* JADX INFO: renamed from: C */
    public static final oc1 f19549C;

    /* JADX INFO: renamed from: D */
    public static final oc1 f19550D;

    /* JADX INFO: renamed from: E */
    public static final oc1 f19551E;

    /* JADX INFO: renamed from: F */
    public static final oc1 f19552F;

    /* JADX INFO: renamed from: G */
    public static final oc1 f19553G;

    /* JADX INFO: renamed from: H */
    public static final oc1 f19554H;

    /* JADX INFO: renamed from: I */
    public static final oc1 f19555I;

    /* JADX INFO: renamed from: J */
    public static final oc1 f19556J;

    /* JADX INFO: renamed from: K */
    public static final oc1 f19557K;

    /* JADX INFO: renamed from: L */
    public static final oc1 f19558L;

    /* JADX INFO: renamed from: M */
    public static final oc1 f19559M;

    /* JADX INFO: renamed from: N */
    public static final oc1 f19560N;

    /* JADX INFO: renamed from: O */
    public static final oc1 f19561O;

    /* JADX INFO: renamed from: P */
    public static final oc1 f19562P;

    /* JADX INFO: renamed from: Q */
    public static pr3 f19563Q;

    /* JADX INFO: renamed from: R */
    public static pr3 f19564R;

    /* JADX INFO: renamed from: S */
    public static pr3 f19565S;

    /* JADX INFO: renamed from: a */
    public static final jx0 f19566a = new jx0(-1.0f);

    /* JADX INFO: renamed from: b */
    public static final jx0 f19567b = new jx0(1.0f);

    /* JADX INFO: renamed from: c */
    public static final ix0 f19568c = new ix0(-1.0f);

    /* JADX INFO: renamed from: d */
    public static final ix0 f19569d = new ix0(1.0f);

    /* JADX INFO: renamed from: e */
    public static final bh1 f19570e = new bh1(-2046439348, false, new hm0((byte) 8));

    /* JADX INFO: renamed from: f */
    public static final bh1 f19571f = new bh1(-141533110, false, new C0044b3((byte) 5));

    /* JADX INFO: renamed from: g */
    public static final bh1 f19572g = new bh1(-770781533, false, new dh1((byte) 27));

    /* JADX INFO: renamed from: h */
    public static final bh1 f19573h = new bh1(18165818, false, new dh1((byte) 28));

    /* JADX INFO: renamed from: i */
    public static final bh1 f19574i = new bh1(-355197462, false, new ch1((byte) 4));

    /* JADX INFO: renamed from: j */
    public static final bh1 f19575j = new bh1(429149451, false, new ph1((byte) 9));

    /* JADX INFO: renamed from: k */
    public static final bh1 f19576k = new bh1(279784653, false, new lh1((byte) 26));

    /* JADX INFO: renamed from: l */
    public static final C0431ll f19577l = new C0431ll((byte) 12);

    /* JADX INFO: renamed from: m */
    public static final oc1 f19578m;

    /* JADX INFO: renamed from: n */
    public static final m78 f19579n;

    /* JADX INFO: renamed from: o */
    public static final oc1 f19580o;

    /* JADX INFO: renamed from: p */
    public static final oc1 f19581p;

    /* JADX INFO: renamed from: q */
    public static final oc1 f19582q;

    /* JADX INFO: renamed from: r */
    public static final oc1 f19583r;

    /* JADX INFO: renamed from: s */
    public static final oc1 f19584s;

    /* JADX INFO: renamed from: t */
    public static final oc1 f19585t;

    /* JADX INFO: renamed from: u */
    public static final oc1 f19586u;

    /* JADX INFO: renamed from: v */
    public static final oc1 f19587v;

    /* JADX INFO: renamed from: w */
    public static final oc1 f19588w;

    /* JADX INFO: renamed from: x */
    public static final oc1 f19589x;

    /* JADX INFO: renamed from: y */
    public static final oc1 f19590y;

    /* JADX INFO: renamed from: z */
    public static final oc1 f19591z;

    static {
        oc1 oc1Var = oc1.f25187r;
        f19578m = oc1Var;
        f19579n = m78.f20989k;
        oc1 oc1Var2 = oc1.f25183n;
        f19580o = oc1Var2;
        f19581p = oc1Var2;
        f19582q = oc1Var2;
        f19583r = oc1Var2;
        f19584s = oc1Var2;
        f19585t = oc1Var2;
        oc1 oc1Var3 = oc1.f25178i;
        f19586u = oc1Var3;
        f19587v = oc1Var2;
        f19588w = oc1Var3;
        oc1 oc1Var4 = oc1.f25184o;
        f19589x = oc1Var4;
        f19590y = oc1Var3;
        f19591z = oc1Var3;
        f19547A = oc1Var3;
        f19548B = oc1Var2;
        f19549C = oc1Var;
        f19550D = oc1Var4;
        f19551E = oc1Var;
        f19552F = oc1Var4;
        f19553G = oc1Var4;
        f19554H = oc1Var2;
        f19555I = oc1Var4;
        f19556J = oc1Var4;
        f19557K = oc1Var4;
        f19558L = oc1Var4;
        f19559M = oc1Var4;
        f19560N = oc1.f25185p;
        f19561O = oc1Var4;
        f19562P = oc1Var4;
    }

    /* JADX INFO: renamed from: B */
    public static final int m6735B(g48 g48Var, e44 e44Var, String str) {
        g48Var.getClass();
        str.getClass();
        m6739G(e44Var, g48Var);
        int iMo3926d = g48Var.mo3926d(str);
        if (iMo3926d != -3 || !e44Var.f7101a.f20840i) {
            return iMo3926d;
        }
        jl9 jl9Var = e44Var.f7103c;
        nt3 nt3Var = new nt3(g48Var, e44Var, (byte) 5);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) jl9Var.f16407j;
        Map map = (Map) concurrentHashMap.get(g48Var);
        C0431ll c0431ll = f19577l;
        Object obj = map != null ? map.get(c0431ll) : null;
        Object objMo240b = obj != null ? obj : null;
        if (objMo240b == null) {
            objMo240b = nt3Var.mo240b();
            Object concurrentHashMap2 = concurrentHashMap.get(g48Var);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(g48Var, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(c0431ll, objMo240b);
        }
        Integer num = (Integer) ((Map) objMo240b).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX INFO: renamed from: C */
    public static final int m6736C(g48 g48Var, e44 e44Var, String str, String str2) {
        g48Var.getClass();
        str.getClass();
        int iM6735B = m6735B(g48Var, e44Var, str);
        if (iM6735B != -3) {
            return iM6735B;
        }
        throw new m48(g48Var.mo3220a() + " does not contain element with name '" + str + '\'' + str2);
    }

    /* JADX INFO: renamed from: E */
    public static final pr3 m6737E() {
        pr3 pr3Var = f19565S;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Filled.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new oz5(7.41f, 8.59f));
        arrayList.add(new nz5(12.0f, 13.17f));
        arrayList.add(new vz5(4.59f, -4.58f));
        arrayList.add(new nz5(18.0f, 10.0f));
        arrayList.add(new vz5(-6.0f, 6.0f));
        arrayList.add(new vz5(-6.0f, -6.0f));
        arrayList.add(new vz5(1.41f, -1.41f));
        arrayList.add(kz5.f18863c);
        or3.m8122d(or3Var, arrayList, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f19565S = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m6738F(e44 e44Var, g48 g48Var) {
        g48Var.getClass();
        if (e44Var.f7101a.f20833b) {
            return true;
        }
        List annotations = g48Var.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof k54) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public static final void m6739G(e44 e44Var, g48 g48Var) {
        g48Var.getClass();
        e44Var.getClass();
        z14.m12812k(g48Var.mo536e(), wl8.f38939d);
    }

    /* JADX INFO: renamed from: H */
    public static final jy7 m6740H(k93 k93Var) {
        Object[] objArr = new Object[0];
        boolean zM6066d = k93Var.m6066d(0);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6066d || objM6051Q == ti1.f33974a) {
            objM6051Q = new ls7((byte) 5);
            k93Var.m6083l0(objM6051Q);
        }
        return (jy7) cp4.m2008O(objArr, jy7.f17009k, (w73) objM6051Q, k93Var, 0);
    }

    /* JADX INFO: renamed from: I */
    public static final ob5 m6741I(ob5 ob5Var, jy7 jy7Var, boolean z, boolean z2, boolean z3) {
        jy7 jy7Var2;
        ob5 ob5VarM7549g0;
        bv5 bv5Var = bv5.f3294i;
        bv5 bv5Var2 = z2 ? bv5Var : bv5.f3295j;
        if (z3) {
            ee5 ee5Var = jy7Var.f17014e;
            lb5 lb5Var = lb5.f19503i;
            jy7Var2 = jy7Var;
            ob5VarM7549g0 = ob5Var.mo6714D(bv5Var2 == bv5Var ? e72.m2814h(lb5Var, nk3.f23985c) : e72.m2814h(lb5Var, nk3.f23984b)).mo6714D(new ky7(null, null, null, ee5Var, bv5Var2, jy7Var, z, true));
        } else {
            jy7Var2 = jy7Var;
            ob5VarM7549g0 = ni0.m7549g0(ob5Var, jy7Var2, bv5Var2, null, z, null, jy7Var2.f17014e, null);
        }
        return ob5VarM7549g0.mo6714D(new vy7(jy7Var2, z2));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX INFO: renamed from: J */
    public static final int m6742J(c28 c28Var, int i) {
        int i2;
        int[] iArr = c28Var.f3578n;
        int i3 = i + 1;
        int length = c28Var.f3577m.length - 1;
        int i4 = 0;
        while (i4 <= length) {
            i2 = (i4 + length) >>> 1;
            int i5 = iArr[i2];
            if (i5 < i3) {
                i4 = i2 + 1;
            } else {
                if (i5 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                length = i2 - 1;
            }
        }
        i2 = (-i4) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    /* JADX INFO: renamed from: L */
    public static final void m6743L(TextPaint textPaint, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        textPaint.setAlpha(Math.round(f * 255.0f));
    }

    /* JADX INFO: renamed from: N */
    public static final void m6744N(int i) {
        throw new m48(ov6.m8185m(i, "An unknown field for index "));
    }

    /* JADX INFO: renamed from: O */
    public static final ExtractedText m6745O(bw8 bw8Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = bw8Var.f3361a.f32825j;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = bw8Var.f3362b;
        extractedText.selectionStart = dx8.m2614g(j);
        extractedText.selectionEnd = dx8.m2613f(j);
        extractedText.flags = !nl8.m7642d0(bw8Var.f3361a.f32825j, '\n') ? 1 : 0;
        return extractedText;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: P */
    public static final fa3 m6746P(CharSequence charSequence, String str) {
        switch (str.hashCode()) {
            case -781118336:
                if (str.equals("android.credentials.GetCredentialException.TYPE_UNKNOWN")) {
                    return new ea3(charSequence, (byte) 3);
                }
                break;
            case -408155724:
                if (str.equals("androidx.credentials.TYPE_GET_CREDENTIAL_UNSUPPORTED_EXCEPTION")) {
                    return new ia3(charSequence);
                }
                break;
            case -45448328:
                if (str.equals("android.credentials.GetCredentialException.TYPE_INTERRUPTED")) {
                    return new ea3(charSequence, (byte) 1);
                }
                break;
            case 580557411:
                if (str.equals("android.credentials.GetCredentialException.TYPE_USER_CANCELED")) {
                    return new ba3(charSequence);
                }
                break;
            case 627896683:
                if (str.equals("android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL")) {
                    return new ea3(charSequence, (byte) 4);
                }
                break;
            case 1594095913:
                if (str.equals("androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION")) {
                    return new ea3(charSequence, (byte) 2);
                }
                break;
        }
        if (!ul8.m10761Y(str, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false)) {
            return new ea3(charSequence, str);
        }
        int i = ka3.f17529j;
        String string = charSequence != null ? charSequence.toString() : null;
        try {
            if (!ul8.m10761Y(str, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false)) {
                throw new k33();
            }
            int i2 = ka3.f17529j;
            return dz0.m2636P(str, string);
        } catch (k33 unused) {
            return new ea3(string, str);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static ob5 m6747Q(ob5 ob5Var, jy7 jy7Var, boolean z, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        return m6741I(ob5Var, jy7Var, z, true, true);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011a  */
    /* JADX WARN: Code duplicated, block: B:102:0x011e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x0128  */
    /* JADX WARN: Code duplicated, block: B:109:0x0130  */
    /* JADX WARN: Code duplicated, block: B:110:0x0133  */
    /* JADX WARN: Code duplicated, block: B:112:0x013b  */
    /* JADX WARN: Code duplicated, block: B:116:0x014c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0154  */
    /* JADX WARN: Code duplicated, block: B:122:0x015d  */
    /* JADX WARN: Code duplicated, block: B:124:0x016a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x0198  */
    /* JADX WARN: Code duplicated, block: B:140:0x019e  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:155:0x01da  */
    /* JADX WARN: Code duplicated, block: B:157:0x01de  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:161:0x021f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0235  */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0104  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0117  */
    /* JADX INFO: renamed from: a */
    public static final void m6748a(final w73 w73Var, final bh1 bh1Var, ob5 ob5Var, bh1 bh1Var2, bh1 bh1Var3, final bh1 bh1Var4, k78 k78Var, final long j, long j2, long j3, long j4, o82 o82Var, k93 k93Var, final int i, final int i2, final int i3) {
        int i4;
        bh1 bh1Var5;
        ob5 ob5Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        bh1 bh1Var6;
        int i9;
        k78 k78Var2;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z;
        final bh1 bh1Var7;
        final long j5;
        final o82 o82Var2;
        final bh1 bh1Var8;
        final k78 k78Var3;
        final ob5 ob5Var3;
        final long j6;
        final long j7;
        hj7 hj7VarM6095u;
        bh1 bh1Var9;
        bh1 bh1Var10;
        k78 k78VarM8320a;
        long jM8382c;
        int i14;
        long jM8382c2;
        long jM8382c3;
        o82 o82Var3;
        long j8;
        int i15;
        int i16;
        int i17;
        int i18;
        k93Var.m6067d0(94478519);
        if ((i & 6) == 0) {
            i4 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            bh1Var5 = bh1Var;
            i4 |= k93Var.m6074h(bh1Var5) ? 32 : 16;
        } else {
            bh1Var5 = bh1Var;
        }
        int i19 = i3 & 4;
        if (i19 == 0) {
            if ((i & 384) == 0) {
                ob5Var2 = ob5Var;
                i4 |= k93Var.m6070f(ob5Var2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                if (k93Var.m6074h(bh1Var2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i4 | 24576;
            i8 = i3 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    bh1Var6 = bh1Var3;
                    if (k93Var.m6074h(bh1Var6)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i7 |= i9;
                }
                if ((i & 1572864) == 0) {
                    if (k93Var.m6074h(bh1Var4)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i7 |= i18;
                }
                if ((i & 12582912) == 0) {
                    if ((i3 & 128) == 0) {
                        k78Var2 = k78Var;
                        int i20 = k93Var.m6070f(k78Var2) ? 8388608 : 4194304;
                        i7 |= i20;
                    } else {
                        k78Var2 = k78Var;
                    }
                    i7 |= i20;
                } else {
                    k78Var2 = k78Var;
                }
                if ((i & 100663296) == 0) {
                    if (k93Var.m6068e(j)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i7 |= i17;
                }
                if ((i & 805306368) == 0) {
                    i7 |= 268435456;
                }
                if ((i2 & 6) == 0) {
                    if ((i3 & 1024) == 0 || !k93Var.m6068e(j3)) {
                        i16 = 2;
                    } else {
                        i16 = 4;
                    }
                    i10 = i2 | i16;
                } else {
                    i10 = i2;
                }
                if ((i2 & 48) == 0) {
                    int i21 = i10;
                    if ((i3 & 2048) == 0 || !k93Var.m6068e(j4)) {
                        i15 = 16;
                    } else {
                        i15 = 32;
                    }
                    i10 = i21 | i15;
                }
                if ((i3 & 4096) != 0) {
                    i10 |= 384;
                } else if ((i2 & 384) == 0) {
                    if (k93Var.m6064c(0.0f)) {
                        i11 = 256;
                    } else {
                        i11 = 128;
                    }
                    i10 |= i11;
                }
                i12 = i3 & 8192;
                if (i12 != 0) {
                    i13 = i10 | 3072;
                } else {
                    i13 = i10 | (k93Var.m6070f(o82Var) ? 2048 : 1024);
                }
                if ((i7 & 306783379) == 306783378 || (i13 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var.m6053T(i7 & 1, z)) {
                    k93Var.m6058Y();
                    if ((i & 1) != 0 || k93Var.m6036B()) {
                        if (i19 != 0) {
                            ob5Var2 = lb5.f19503i;
                        }
                        if (i5 != 0) {
                            bh1Var9 = null;
                        } else {
                            bh1Var9 = bh1Var2;
                        }
                        bh1Var10 = i8 == 0 ? bh1Var6 : null;
                        if ((i3 & 128) != 0) {
                            int i22 = AbstractC0167ef.f7599a;
                            k78VarM8320a = p78.m8320a(vv6.f37669q, k93Var);
                            i7 &= -29360129;
                        } else {
                            k78VarM8320a = k78Var2;
                        }
                        int i23 = AbstractC0167ef.f7599a;
                        jM8382c = pc1.m8382c(vv6.f37674v, k93Var);
                        i14 = i7 & (-1879048193);
                        if ((i3 & 1024) != 0) {
                            jM8382c2 = pc1.m8382c(vv6.f37670r, k93Var);
                            i13 &= -15;
                        } else {
                            jM8382c2 = j3;
                        }
                        if ((i3 & 2048) != 0) {
                            jM8382c3 = pc1.m8382c(vv6.f37672t, k93Var);
                            i13 &= -113;
                        } else {
                            jM8382c3 = j4;
                        }
                        if (i12 != 0) {
                            o82Var3 = new o82(7, false, false);
                        } else {
                            o82Var3 = o82Var;
                        }
                        j8 = jM8382c3;
                    } else {
                        k93Var.m6056W();
                        if ((i3 & 128) != 0) {
                            i7 &= -29360129;
                        }
                        int i24 = i7 & (-1879048193);
                        if ((i3 & 1024) != 0) {
                            i13 &= -15;
                        }
                        if ((i3 & 2048) != 0) {
                            i13 &= -113;
                        }
                        bh1Var9 = bh1Var2;
                        jM8382c2 = j3;
                        o82Var3 = o82Var;
                        i14 = i24;
                        bh1Var10 = bh1Var6;
                        k78VarM8320a = k78Var2;
                        ob5Var2 = ob5Var2;
                        jM8382c = j2;
                        j8 = j4;
                    }
                    k93Var.m6091q();
                    AbstractC0573pf.m8413c(w73Var, bh1Var5, ob5Var2, bh1Var9, bh1Var10, bh1Var4, k78VarM8320a, j, jM8382c, jM8382c2, j8, o82Var3, k93Var, i14 & 2147483646, i13 & 8190);
                    bh1Var8 = bh1Var10;
                    k78Var3 = k78VarM8320a;
                    o82Var2 = o82Var3;
                    bh1Var7 = bh1Var9;
                    j7 = j8;
                    ob5Var3 = ob5Var2;
                    j5 = jM8382c2;
                    j6 = jM8382c;
                } else {
                    k93Var.m6056W();
                    bh1Var7 = bh1Var2;
                    j5 = j3;
                    o82Var2 = o82Var;
                    bh1Var8 = bh1Var6;
                    k78Var3 = k78Var2;
                    ob5Var3 = ob5Var2;
                    j6 = j2;
                    j7 = j4;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: ah
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i | 1);
                            int iM4828F2 = i15.m4828F(i2);
                            ld0.m6748a(w73Var, bh1Var, ob5Var3, bh1Var7, bh1Var8, bh1Var4, k78Var3, j, j6, j5, j7, o82Var2, (k93) obj, iM4828F, iM4828F2, i3);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i7 = 221184 | i4;
            bh1Var6 = bh1Var3;
            if ((i & 1572864) == 0) {
                if (k93Var.m6074h(bh1Var4)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i & 12582912) == 0) {
                if ((i3 & 128) == 0) {
                    k78Var2 = k78Var;
                    if (k93Var.m6070f(k78Var2)) {
                    }
                    i7 |= i20;
                } else {
                    k78Var2 = k78Var;
                }
                i7 |= i20;
            } else {
                k78Var2 = k78Var;
            }
            if ((i & 100663296) == 0) {
                if (k93Var.m6068e(j)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i7 |= i17;
            }
            if ((i & 805306368) == 0) {
                i7 |= 268435456;
            }
            if ((i2 & 6) == 0) {
                if ((i3 & 1024) == 0) {
                    i16 = 2;
                } else {
                    i16 = 2;
                }
                i10 = i2 | i16;
            } else {
                i10 = i2;
            }
            if ((i2 & 48) == 0) {
                int i25 = i10;
                if ((i3 & 2048) == 0) {
                    i15 = 16;
                } else {
                    i15 = 16;
                }
                i10 = i25 | i15;
            }
            if ((i3 & 4096) != 0) {
                i10 |= 384;
            } else if ((i2 & 384) == 0) {
                if (k93Var.m6064c(0.0f)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i10 |= i11;
            }
            i12 = i3 & 8192;
            if (i12 != 0) {
                i13 = i10 | 3072;
            } else {
                i13 = i10 | (k93Var.m6070f(o82Var) ? 2048 : 1024);
            }
            if ((i7 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (k93Var.m6053T(i7 & 1, z)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if (i19 != 0) {
                        ob5Var2 = lb5.f19503i;
                    }
                    if (i5 != 0) {
                        bh1Var9 = null;
                    } else {
                        bh1Var9 = bh1Var2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        int i26 = AbstractC0167ef.f7599a;
                        k78VarM8320a = p78.m8320a(vv6.f37669q, k93Var);
                        i7 &= -29360129;
                    } else {
                        k78VarM8320a = k78Var2;
                    }
                    int i27 = AbstractC0167ef.f7599a;
                    jM8382c = pc1.m8382c(vv6.f37674v, k93Var);
                    i14 = i7 & (-1879048193);
                    if ((i3 & 1024) != 0) {
                        jM8382c2 = pc1.m8382c(vv6.f37670r, k93Var);
                        i13 &= -15;
                    } else {
                        jM8382c2 = j3;
                    }
                    if ((i3 & 2048) != 0) {
                        jM8382c3 = pc1.m8382c(vv6.f37672t, k93Var);
                        i13 &= -113;
                    } else {
                        jM8382c3 = j4;
                    }
                    if (i12 != 0) {
                        o82Var3 = new o82(7, false, false);
                    } else {
                        o82Var3 = o82Var;
                    }
                    j8 = jM8382c3;
                } else {
                    if (i19 != 0) {
                        ob5Var2 = lb5.f19503i;
                    }
                    if (i5 != 0) {
                        bh1Var9 = null;
                    } else {
                        bh1Var9 = bh1Var2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        int i28 = AbstractC0167ef.f7599a;
                        k78VarM8320a = p78.m8320a(vv6.f37669q, k93Var);
                        i7 &= -29360129;
                    } else {
                        k78VarM8320a = k78Var2;
                    }
                    int i29 = AbstractC0167ef.f7599a;
                    jM8382c = pc1.m8382c(vv6.f37674v, k93Var);
                    i14 = i7 & (-1879048193);
                    if ((i3 & 1024) != 0) {
                        jM8382c2 = pc1.m8382c(vv6.f37670r, k93Var);
                        i13 &= -15;
                    } else {
                        jM8382c2 = j3;
                    }
                    if ((i3 & 2048) != 0) {
                        jM8382c3 = pc1.m8382c(vv6.f37672t, k93Var);
                        i13 &= -113;
                    } else {
                        jM8382c3 = j4;
                    }
                    if (i12 != 0) {
                        o82Var3 = new o82(7, false, false);
                    } else {
                        o82Var3 = o82Var;
                    }
                    j8 = jM8382c3;
                }
                k93Var.m6091q();
                AbstractC0573pf.m8413c(w73Var, bh1Var5, ob5Var2, bh1Var9, bh1Var10, bh1Var4, k78VarM8320a, j, jM8382c, jM8382c2, j8, o82Var3, k93Var, i14 & 2147483646, i13 & 8190);
                bh1Var8 = bh1Var10;
                k78Var3 = k78VarM8320a;
                o82Var2 = o82Var3;
                bh1Var7 = bh1Var9;
                j7 = j8;
                ob5Var3 = ob5Var2;
                j5 = jM8382c2;
                j6 = jM8382c;
            } else {
                k93Var.m6056W();
                bh1Var7 = bh1Var2;
                j5 = j3;
                o82Var2 = o82Var;
                bh1Var8 = bh1Var6;
                k78Var3 = k78Var2;
                ob5Var3 = ob5Var2;
                j6 = j2;
                j7 = j4;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: ah
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i | 1);
                        int iM4828F2 = i15.m4828F(i2);
                        ld0.m6748a(w73Var, bh1Var, ob5Var3, bh1Var7, bh1Var8, bh1Var4, k78Var3, j, j6, j5, j7, o82Var2, (k93) obj, iM4828F, iM4828F2, i3);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i4 |= 384;
        ob5Var2 = ob5Var;
        i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            if (k93Var.m6074h(bh1Var2)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        i7 = i4 | 24576;
        i8 = i3 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                bh1Var6 = bh1Var3;
                if (k93Var.m6074h(bh1Var6)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i7 |= i9;
            }
            if ((i & 1572864) == 0) {
                if (k93Var.m6074h(bh1Var4)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i7 |= i18;
            }
            if ((i & 12582912) == 0) {
                if ((i3 & 128) == 0) {
                    k78Var2 = k78Var;
                    if (k93Var.m6070f(k78Var2)) {
                    }
                    i7 |= i20;
                } else {
                    k78Var2 = k78Var;
                }
                i7 |= i20;
            } else {
                k78Var2 = k78Var;
            }
            if ((i & 100663296) == 0) {
                if (k93Var.m6068e(j)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i7 |= i17;
            }
            if ((i & 805306368) == 0) {
                i7 |= 268435456;
            }
            if ((i2 & 6) == 0) {
                if ((i3 & 1024) == 0) {
                    i16 = 2;
                } else {
                    i16 = 2;
                }
                i10 = i2 | i16;
            } else {
                i10 = i2;
            }
            if ((i2 & 48) == 0) {
                int i210 = i10;
                if ((i3 & 2048) == 0) {
                    i15 = 16;
                } else {
                    i15 = 16;
                }
                i10 = i210 | i15;
            }
            if ((i3 & 4096) != 0) {
                i10 |= 384;
            } else if ((i2 & 384) == 0) {
                if (k93Var.m6064c(0.0f)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i10 |= i11;
            }
            i12 = i3 & 8192;
            if (i12 != 0) {
                i13 = i10 | 3072;
            } else {
                i13 = i10 | (k93Var.m6070f(o82Var) ? 2048 : 1024);
            }
            if ((i7 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (k93Var.m6053T(i7 & 1, z)) {
                k93Var.m6058Y();
                if ((i & 1) != 0) {
                    if (i19 != 0) {
                        ob5Var2 = lb5.f19503i;
                    }
                    if (i5 != 0) {
                        bh1Var9 = null;
                    } else {
                        bh1Var9 = bh1Var2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        int i211 = AbstractC0167ef.f7599a;
                        k78VarM8320a = p78.m8320a(vv6.f37669q, k93Var);
                        i7 &= -29360129;
                    } else {
                        k78VarM8320a = k78Var2;
                    }
                    int i212 = AbstractC0167ef.f7599a;
                    jM8382c = pc1.m8382c(vv6.f37674v, k93Var);
                    i14 = i7 & (-1879048193);
                    if ((i3 & 1024) != 0) {
                        jM8382c2 = pc1.m8382c(vv6.f37670r, k93Var);
                        i13 &= -15;
                    } else {
                        jM8382c2 = j3;
                    }
                    if ((i3 & 2048) != 0) {
                        jM8382c3 = pc1.m8382c(vv6.f37672t, k93Var);
                        i13 &= -113;
                    } else {
                        jM8382c3 = j4;
                    }
                    if (i12 != 0) {
                        o82Var3 = new o82(7, false, false);
                    } else {
                        o82Var3 = o82Var;
                    }
                    j8 = jM8382c3;
                } else {
                    if (i19 != 0) {
                        ob5Var2 = lb5.f19503i;
                    }
                    if (i5 != 0) {
                        bh1Var9 = null;
                    } else {
                        bh1Var9 = bh1Var2;
                    }
                    if (i8 == 0) {
                    }
                    if ((i3 & 128) != 0) {
                        int i213 = AbstractC0167ef.f7599a;
                        k78VarM8320a = p78.m8320a(vv6.f37669q, k93Var);
                        i7 &= -29360129;
                    } else {
                        k78VarM8320a = k78Var2;
                    }
                    int i214 = AbstractC0167ef.f7599a;
                    jM8382c = pc1.m8382c(vv6.f37674v, k93Var);
                    i14 = i7 & (-1879048193);
                    if ((i3 & 1024) != 0) {
                        jM8382c2 = pc1.m8382c(vv6.f37670r, k93Var);
                        i13 &= -15;
                    } else {
                        jM8382c2 = j3;
                    }
                    if ((i3 & 2048) != 0) {
                        jM8382c3 = pc1.m8382c(vv6.f37672t, k93Var);
                        i13 &= -113;
                    } else {
                        jM8382c3 = j4;
                    }
                    if (i12 != 0) {
                        o82Var3 = new o82(7, false, false);
                    } else {
                        o82Var3 = o82Var;
                    }
                    j8 = jM8382c3;
                }
                k93Var.m6091q();
                AbstractC0573pf.m8413c(w73Var, bh1Var5, ob5Var2, bh1Var9, bh1Var10, bh1Var4, k78VarM8320a, j, jM8382c, jM8382c2, j8, o82Var3, k93Var, i14 & 2147483646, i13 & 8190);
                bh1Var8 = bh1Var10;
                k78Var3 = k78VarM8320a;
                o82Var2 = o82Var3;
                bh1Var7 = bh1Var9;
                j7 = j8;
                ob5Var3 = ob5Var2;
                j5 = jM8382c2;
                j6 = jM8382c;
            } else {
                k93Var.m6056W();
                bh1Var7 = bh1Var2;
                j5 = j3;
                o82Var2 = o82Var;
                bh1Var8 = bh1Var6;
                k78Var3 = k78Var2;
                ob5Var3 = ob5Var2;
                j6 = j2;
                j7 = j4;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: ah
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM4828F = i15.m4828F(i | 1);
                        int iM4828F2 = i15.m4828F(i2);
                        ld0.m6748a(w73Var, bh1Var, ob5Var3, bh1Var7, bh1Var8, bh1Var4, k78Var3, j, j6, j5, j7, o82Var2, (k93) obj, iM4828F, iM4828F2, i3);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i7 = 221184 | i4;
        bh1Var6 = bh1Var3;
        if ((i & 1572864) == 0) {
            if (k93Var.m6074h(bh1Var4)) {
                i18 = 1048576;
            } else {
                i18 = 524288;
            }
            i7 |= i18;
        }
        if ((i & 12582912) == 0) {
            if ((i3 & 128) == 0) {
                k78Var2 = k78Var;
                if (k93Var.m6070f(k78Var2)) {
                }
                i7 |= i20;
            } else {
                k78Var2 = k78Var;
            }
            i7 |= i20;
        } else {
            k78Var2 = k78Var;
        }
        if ((i & 100663296) == 0) {
            if (k93Var.m6068e(j)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i7 |= i17;
        }
        if ((i & 805306368) == 0) {
            i7 |= 268435456;
        }
        if ((i2 & 6) == 0) {
            if ((i3 & 1024) == 0) {
                i16 = 2;
            } else {
                i16 = 2;
            }
            i10 = i2 | i16;
        } else {
            i10 = i2;
        }
        if ((i2 & 48) == 0) {
            int i215 = i10;
            if ((i3 & 2048) == 0) {
                i15 = 16;
            } else {
                i15 = 16;
            }
            i10 = i215 | i15;
        }
        if ((i3 & 4096) != 0) {
            i10 |= 384;
        } else if ((i2 & 384) == 0) {
            if (k93Var.m6064c(0.0f)) {
                i11 = 256;
            } else {
                i11 = 128;
            }
            i10 |= i11;
        }
        i12 = i3 & 8192;
        if (i12 != 0) {
            i13 = i10 | 3072;
        } else {
            i13 = i10 | (k93Var.m6070f(o82Var) ? 2048 : 1024);
        }
        if ((i7 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (k93Var.m6053T(i7 & 1, z)) {
            k93Var.m6058Y();
            if ((i & 1) != 0) {
                if (i19 != 0) {
                    ob5Var2 = lb5.f19503i;
                }
                if (i5 != 0) {
                    bh1Var9 = null;
                } else {
                    bh1Var9 = bh1Var2;
                }
                if (i8 == 0) {
                }
                if ((i3 & 128) != 0) {
                    int i216 = AbstractC0167ef.f7599a;
                    k78VarM8320a = p78.m8320a(vv6.f37669q, k93Var);
                    i7 &= -29360129;
                } else {
                    k78VarM8320a = k78Var2;
                }
                int i217 = AbstractC0167ef.f7599a;
                jM8382c = pc1.m8382c(vv6.f37674v, k93Var);
                i14 = i7 & (-1879048193);
                if ((i3 & 1024) != 0) {
                    jM8382c2 = pc1.m8382c(vv6.f37670r, k93Var);
                    i13 &= -15;
                } else {
                    jM8382c2 = j3;
                }
                if ((i3 & 2048) != 0) {
                    jM8382c3 = pc1.m8382c(vv6.f37672t, k93Var);
                    i13 &= -113;
                } else {
                    jM8382c3 = j4;
                }
                if (i12 != 0) {
                    o82Var3 = new o82(7, false, false);
                } else {
                    o82Var3 = o82Var;
                }
                j8 = jM8382c3;
            } else {
                if (i19 != 0) {
                    ob5Var2 = lb5.f19503i;
                }
                if (i5 != 0) {
                    bh1Var9 = null;
                } else {
                    bh1Var9 = bh1Var2;
                }
                if (i8 == 0) {
                }
                if ((i3 & 128) != 0) {
                    int i218 = AbstractC0167ef.f7599a;
                    k78VarM8320a = p78.m8320a(vv6.f37669q, k93Var);
                    i7 &= -29360129;
                } else {
                    k78VarM8320a = k78Var2;
                }
                int i219 = AbstractC0167ef.f7599a;
                jM8382c = pc1.m8382c(vv6.f37674v, k93Var);
                i14 = i7 & (-1879048193);
                if ((i3 & 1024) != 0) {
                    jM8382c2 = pc1.m8382c(vv6.f37670r, k93Var);
                    i13 &= -15;
                } else {
                    jM8382c2 = j3;
                }
                if ((i3 & 2048) != 0) {
                    jM8382c3 = pc1.m8382c(vv6.f37672t, k93Var);
                    i13 &= -113;
                } else {
                    jM8382c3 = j4;
                }
                if (i12 != 0) {
                    o82Var3 = new o82(7, false, false);
                } else {
                    o82Var3 = o82Var;
                }
                j8 = jM8382c3;
            }
            k93Var.m6091q();
            AbstractC0573pf.m8413c(w73Var, bh1Var5, ob5Var2, bh1Var9, bh1Var10, bh1Var4, k78VarM8320a, j, jM8382c, jM8382c2, j8, o82Var3, k93Var, i14 & 2147483646, i13 & 8190);
            bh1Var8 = bh1Var10;
            k78Var3 = k78VarM8320a;
            o82Var2 = o82Var3;
            bh1Var7 = bh1Var9;
            j7 = j8;
            ob5Var3 = ob5Var2;
            j5 = jM8382c2;
            j6 = jM8382c;
        } else {
            k93Var.m6056W();
            bh1Var7 = bh1Var2;
            j5 = j3;
            o82Var2 = o82Var;
            bh1Var8 = bh1Var6;
            k78Var3 = k78Var2;
            ob5Var3 = ob5Var2;
            j6 = j2;
            j7 = j4;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ah
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    ld0.m6748a(w73Var, bh1Var, ob5Var3, bh1Var7, bh1Var8, bh1Var4, k78Var3, j, j6, j5, j7, o82Var2, (k93) obj, iM4828F, iM4828F2, i3);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6749b(m09 m09Var, bh1 bh1Var, o09 o09Var, ob5 ob5Var, bh1 bh1Var2, k93 k93Var, int i) {
        m09 m09Var2;
        int i2;
        ef5 ef5Var;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1221877520);
        if ((i & 6) == 0) {
            m09Var2 = m09Var;
            i2 = (k93Var2.m6070f(m09Var2) ? 4 : 2) | i;
        } else {
            m09Var2 = m09Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(bh1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var2.m6070f(o09Var) : k93Var2.m6074h(o09Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(null) ? 16384 : 8192;
        }
        boolean z = false;
        if ((i & 196608) == 0) {
            i2 |= k93Var2.m6072g(false) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var2.m6072g(true) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var2.m6072g(false) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= k93Var2.m6074h(bh1Var2) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if (k93Var2.m6053T(i3 & 1, (38347923 & i3) != 38347922)) {
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = ni0.m7578z(k93Var2);
                k93Var2.m6083l0(objM6051Q);
            }
            zo1 zo1Var = (zo1) objM6051Q;
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var2.m6083l0(objM6051Q2);
            }
            ef5 ef5Var2 = (ef5) objM6051Q2;
            k93Var2.m6065c0(-1104742522);
            k93Var2.m6090p(false);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, lb5.f19503i);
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
            if (o09Var.m7790b()) {
                k93Var2.m6065c0(-1891243071);
                m6752e(m09Var2, o09Var, zo1Var, false, ef5Var2, bh1Var, k93Var2, ((i3 << 15) & 3670016) | (i3 & 14) | 196608 | ((i3 >> 3) & 112) | ((i3 >> 6) & 896));
                ef5Var = ef5Var2;
                k93Var2 = k93Var2;
                k93Var2.m6090p(false);
            } else {
                ef5Var = ef5Var2;
                k93Var2.m6065c0(-1890863476);
                k93Var2.m6090p(false);
            }
            m6753f(o09Var, ef5Var, ob5Var, bh1Var2, k93Var2, ((i3 >> 18) & 14) | 384 | ((i3 >> 3) & 112) | ((i3 >> 12) & 7168) | ((i3 << 3) & 57344) | ((i3 >> 9) & 458752));
            k93Var2.m6090p(true);
            if ((i3 & 896) == 256 || ((i3 & 512) != 0 && k93Var2.m6074h(o09Var))) {
                z = true;
            }
            Object objM6051Q3 = k93Var2.m6051Q();
            if (z || objM6051Q3 == c0769up) {
                objM6051Q3 = new m41(o09Var, (byte) 27);
                k93Var2.m6083l0(objM6051Q3);
            }
            ni0.m7542b(o09Var, (y73) objM6051Q3, k93Var2);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(m09Var, bh1Var, o09Var, ob5Var, bh1Var2, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6750c(yu8 yu8Var, bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(1533506138);
        int i2 = (k93Var.m6074h(yu8Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            k93Var.m6065c0(-885604480);
            cp4.m2025h(!yu8Var.m12729i() ? lb5.f19503i : ni0.m7555j0(mr9.m7291B(new su8(yu8Var, null, (byte) 0)), yu8Var.f42404x, new C0434lo(yu8Var, null, (byte) 6), new tu8(yu8Var, null, (byte) 0), new do1(yu8Var, (byte) 2)), bh1Var, k93Var, 48);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new re1(yu8Var, bh1Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m6751d(pv8 pv8Var, boolean z, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        ob5 ob5VarM7291B;
        k93Var.m6067d0(-1442752422);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(pv8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var.m6065c0(-1299459355);
            if (z) {
                k93Var.m6065c0(-1299415211);
                boolean zM6074h = k93Var.m6074h(pv8Var);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6074h || objM6051Q == ti1.f33974a) {
                    objM6051Q = new uc0(pv8Var, null, (byte) 1);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5VarM7291B = mr9.m7291B((m83) objM6051Q);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1298836224);
                k93Var.m6090p(false);
                ob5VarM7291B = lb5.f19503i;
            }
            cp4.m2025h(ob5VarM7291B, bh1Var, k93Var, (i2 >> 3) & 112);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qe1(pv8Var, z, bh1Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m6752e(m09 m09Var, o09 o09Var, zo1 zo1Var, boolean z, ef5 ef5Var, bh1 bh1Var, k93 k93Var, int i) {
        m09 m09Var2;
        int i2;
        k93Var.m6067d0(-1413720282);
        if ((i & 6) == 0) {
            m09Var2 = m09Var;
            i2 = (k93Var.m6070f(m09Var2) ? 4 : 2) | i;
        } else {
            m09Var2 = m09Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(o09Var) : k93Var.m6074h(o09Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(null) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(zo1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6072g(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6070f(ef5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 1048576 : 524288;
        }
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            String string = ((Resources) k93Var.m6078j(AbstractC0097ck.f4514c)).getString(R.string.tooltip_description);
            boolean zM6074h = ((i2 & 896) == 256) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && k93Var.m6074h(o09Var))) | k93Var.m6074h(zo1Var) | ((458752 & i2) == 131072);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0053bc(o09Var, zo1Var, ef5Var, (byte) 16);
                k93Var.m6083l0(objM6051Q);
            }
            int i3 = (i2 & 14) | 3072;
            AbstractC0841wn.m11589a(m09Var2, (w73) objM6051Q, new ru6(22, z, false), e72.m2831y(-1287705660, new qa0(string, bh1Var), k93Var), k93Var, i3, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qw0(m09Var, o09Var, zo1Var, z, ef5Var, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m6753f(o09 o09Var, ef5 ef5Var, ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(1873232064);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6072g(true) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(o09Var) : k93Var.m6074h(o09Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ef5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6072g(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 131072 : 65536;
        }
        if (k93Var.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q);
            }
            zo1 zo1Var = (zo1) objM6051Q;
            String string = ((Resources) k93Var.m6078j(AbstractC0097ck.f4514c)).getString(R.string.tooltip_label);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var2 = (ef5) objM6051Q2;
            ob5 ob5VarM2646a0 = dz0.m2646a0(e72.m2827u(bp8.m1243a(bp8.m1243a(ob5Var, o09Var, new vw0(o09Var, (byte) 0)), o09Var, new vw0(o09Var, (byte) 1)).mo6714D(new oy5(new C0643ra(string, zo1Var, o09Var, (byte) 9))), new C0643ra(zo1Var, ef5Var2, o09Var, (byte) 8)), new xw0(o09Var, ef5Var, ef5Var2, (byte) 0));
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2646a0);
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
            ml1.m7230r((i2 >> 15) & 14, bh1Var, k93Var, true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf(o09Var, ef5Var, ob5Var, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final ob5 m6754g(ob5 ob5Var, m83 m83Var) {
        return ob5Var.mo6714D(new C0642r9(m83Var));
    }

    /* JADX INFO: renamed from: h */
    public static b70 m6755h(b70 b70Var, b70 b70Var2) {
        int i;
        b70Var.getClass();
        float[] fArr = b70Var.f2192a;
        b70Var2.getClass();
        float[] fArr2 = b70Var2.f2193b;
        float[] fArr3 = b70Var2.f2192a;
        int i2 = 6;
        double[][] dArr = new double[6][];
        int i3 = 0;
        while (true) {
            int i4 = 2;
            if (i3 >= i2) {
                break;
            }
            double[] dArr2 = new double[i2];
            int i5 = 0;
            while (i5 < i2) {
                double dPow = 0.0d;
                int i6 = i3;
                int i7 = 0;
                while (true) {
                    i = 3;
                    if (i7 >= 3) {
                        break;
                    }
                    float[] fArr4 = fArr;
                    float[] fArr5 = fArr2;
                    dPow += Math.pow(fArr[(i6 << 2) + i7] - fArr3[(i5 << 2) + i7], 2.0d) * ((double) (i7 == 0 ? 1 : i4));
                    i7++;
                    fArr = fArr4;
                    fArr2 = fArr5;
                }
                float[] fArr6 = fArr;
                float[] fArr7 = fArr2;
                int i8 = 0;
                while (i8 < i4) {
                    dPow += Math.pow(b70Var.f2193b[(i6 << 2) + i8] - fArr7[(i5 << 2) + i8], 2.0d) * 0.1d;
                    i8++;
                    i = i;
                    i4 = i4;
                }
                int i9 = i;
                dArr2[i5] = (((double) Math.abs(fArr6[(i6 << 2) + i9] - fArr3[(i5 << 2) + i9])) * 0.04d) + dPow;
                i5++;
                i3 = i6;
                fArr = fArr6;
                fArr2 = fArr7;
                i2 = 6;
            }
            int i10 = i3;
            dArr[i10] = dArr2;
            i3 = i10 + 1;
            i2 = 6;
        }
        float[] fArr8 = fArr2;
        int i11 = i2;
        int[] iArr = new int[i11];
        ck7 ck7Var = new ck7();
        int[] iArr2 = new int[i11];
        int i12 = 0;
        while (i12 < i11) {
            iArr2[i12] = i12;
            i12++;
            i11 = 6;
        }
        ck7Var.f4584i = iArr2;
        yj7 yj7Var = new yj7();
        yj7Var.f41972i = Double.POSITIVE_INFINITY;
        m6756i(yj7Var, ck7Var, iArr, dArr, 0, 0, 0.0d);
        float[] fArr9 = new float[24];
        float[] fArr10 = new float[24];
        for (int i13 = 0; i13 < 6; i13++) {
            for (int i14 = 0; i14 < 4; i14++) {
                int i15 = (i13 << 2) + i14;
                int i16 = ((int[]) ck7Var.f4584i)[i13];
                fArr9[i15] = fArr3[(i16 << 2) + i14];
                fArr10[i15] = fArr8[(i16 << 2) + i14];
            }
        }
        return new b70(fArr9, fArr10, b70Var2.f2194c, b70Var2.f2195d, b70Var2.f2196e, b70Var2.f2197f, b70Var2.f2198g);
    }

    /* JADX INFO: renamed from: i */
    public static final void m6756i(yj7 yj7Var, ck7 ck7Var, int[] iArr, double[][] dArr, int i, int i2, double d) {
        if (d < yj7Var.f41972i) {
            if (i == 6) {
                yj7Var.f41972i = d;
                ck7Var.f4584i = Arrays.copyOf(iArr, iArr.length);
                return;
            }
            for (int i3 = 0; i3 < 6; i3++) {
                int i4 = 1 << i3;
                if ((i2 & i4) == 0) {
                    iArr[i] = i3;
                    m6756i(yj7Var, ck7Var, iArr, dArr, i + 1, i2 | i4, dArr[i][i3] + d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static final Drawable m6757j(oq3 oq3Var, Resources resources) {
        if (oq3Var instanceof vd2) {
            return ((vd2) oq3Var).f36875a;
        }
        return oq3Var instanceof sx0 ? new BitmapDrawable(resources, ((sx0) oq3Var).f32993a) : new C0156e4(oq3Var, (byte) 1);
    }

    /* JADX INFO: renamed from: k */
    public static final e93 m6758k(e93 e93Var) {
        if (e93Var == null) {
            e93Var = null;
        }
        if (e93Var != null) {
            return e93Var;
        }
        xi1.m12178b("Inconsistent composition");
        fr2.m3617p();
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final oq3 m6759l(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? new sx0(((BitmapDrawable) drawable).getBitmap()) : new vd2(drawable);
    }

    /* JADX INFO: renamed from: m */
    public static final String m6760m(id0 id0Var, String str) throws kd0 {
        id0Var.getClass();
        str.getClass();
        String strM5003l = (String) id0Var.f14320n.f32186i.getValue();
        if (strM5003l == null) {
            strM5003l = id0Var.m5003l();
        }
        if (!z14.m12812k(id0Var.m5004m(), str) || strM5003l == null || nl8.m7654p0(strM5003l)) {
            throw new kd0(sk5.f32500i);
        }
        return "Bearer ".concat(strM5003l);
    }

    /* JADX INFO: renamed from: n */
    public static void m6761n(float[] fArr, float[] fArr2, float f, float[] fArr3) {
        fArr.getClass();
        fArr2.getClass();
        float fM7751j = nv4.m7751j(f, 0.0f, 1.0f);
        int length = fArr3.length;
        for (int i = 0; i < length; i++) {
            float f2 = fArr[i];
            fArr3[i] = ov6.m8174b(fArr2[i], f2, fM7751j, f2);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m6762o(n31 n31Var) {
        n31Var.getClass();
        n31Var.mo1156a(new IOException("Channel was cancelled"));
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m6763p(rb2 rb2Var, long j) {
        if (!rb2Var.f23501i.f23514v) {
            return false;
        }
        yy3 yy3Var = (yy3) C0823w5.m11355R(rb2Var).f33828N.f13141d;
        if (!yy3Var.f42525k0.f23514v) {
            return false;
        }
        long jMo636P = yy3Var.mo636P(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo636P >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo636P & 4294967295L));
        long j2 = rb2Var.f30266z;
        float f = ((int) (j2 >> 32)) + fIntBitsToFloat;
        float f2 = ((int) (j2 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f2;
    }

    /* JADX INFO: renamed from: q */
    public static final ob5 m6764q(ob5 ob5Var, y73 y73Var) {
        return ob5Var.mo6714D(new hd2(y73Var));
    }

    /* JADX INFO: renamed from: r */
    public static final ob5 m6765r(ob5 ob5Var, y73 y73Var) {
        return ob5Var.mo6714D(new pd2(y73Var));
    }

    /* JADX INFO: renamed from: s */
    public static final ob5 m6766s(ob5 ob5Var, y73 y73Var) {
        return ob5Var.mo6714D(new qd2(y73Var));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: t */
    public static final Object m6767t(ex2 ex2Var, nn1 nn1Var) {
        gy2 gy2Var;
        ck7 ck7VarM7217e;
        C0225g e;
        dy2 dy2Var;
        jl9 jl9Var = vv6.f37618A;
        if (nn1Var instanceof gy2) {
            gy2Var = (gy2) nn1Var;
            int i = gy2Var.f11927o;
            if ((i & Integer.MIN_VALUE) != 0) {
                gy2Var.f11927o = i - Integer.MIN_VALUE;
            } else {
                gy2Var = new gy2(nn1Var);
            }
        } else {
            gy2Var = new gy2(nn1Var);
        }
        Object obj = gy2Var.f11926n;
        int i2 = gy2Var.f11927o;
        if (i2 == 0) {
            ck7VarM7217e = ml1.m7217e(obj);
            ck7VarM7217e.f4584i = jl9Var;
            dy2 dy2Var2 = new dy2(ck7VarM7217e, (byte) 0);
            try {
                gy2Var.f11924l = ck7VarM7217e;
                gy2Var.f11925m = dy2Var2;
                gy2Var.f11927o = 1;
                Object objMo418a = ex2Var.mo418a(dy2Var2, gy2Var);
                Object obj2 = ap1.f1423i;
                if (objMo418a == obj2) {
                    return obj2;
                }
            } catch (C0225g e2) {
                e = e2;
                dy2Var = dy2Var2;
                if (e.f10285i == dy2Var) {
                    throw e;
                }
                qo1 qo1Var = gy2Var.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dy2Var = gy2Var.f11925m;
            ck7VarM7217e = gy2Var.f11924l;
            try {
                yy4.m12769w(obj);
            } catch (C0225g e3) {
                e = e3;
                if (e.f10285i == dy2Var) {
                    throw e;
                }
                qo1 qo1Var2 = gy2Var.f27540j;
                qo1Var2.getClass();
                b04.m782t(qo1Var2);
            }
        }
        Object obj3 = ck7VarM7217e.f4584i;
        if (obj3 != jl9Var) {
            return obj3;
        }
        px7.m8571h("Expected at least one element");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: u */
    public static final Object m6768u(ex2 ex2Var, m83 m83Var, nn1 nn1Var) {
        hy2 hy2Var;
        ck7 ck7Var;
        C0225g e;
        fy2 fy2Var;
        jl9 jl9Var = vv6.f37618A;
        if (nn1Var instanceof hy2) {
            hy2Var = (hy2) nn1Var;
            int i = hy2Var.f13473o;
            if ((i & Integer.MIN_VALUE) != 0) {
                hy2Var.f13473o = i - Integer.MIN_VALUE;
            } else {
                hy2Var = new hy2(nn1Var);
            }
        } else {
            hy2Var = new hy2(nn1Var);
        }
        Object obj = hy2Var.f13472n;
        int i2 = hy2Var.f13473o;
        if (i2 == 0) {
            ck7 ck7VarM7217e = ml1.m7217e(obj);
            ck7VarM7217e.f4584i = jl9Var;
            fy2 fy2Var2 = new fy2(m83Var, ck7VarM7217e, (byte) 0);
            try {
                hy2Var.f13470l = ck7VarM7217e;
                hy2Var.f13471m = fy2Var2;
                hy2Var.f13473o = 1;
                Object objMo418a = ex2Var.mo418a(fy2Var2, hy2Var);
                Object obj2 = ap1.f1423i;
                if (objMo418a == obj2) {
                    return obj2;
                }
                ck7Var = ck7VarM7217e;
            } catch (C0225g e2) {
                ck7Var = ck7VarM7217e;
                e = e2;
                fy2Var = fy2Var2;
                if (e.f10285i == fy2Var) {
                    throw e;
                }
                qo1 qo1Var = hy2Var.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy2Var = hy2Var.f13471m;
            ck7Var = hy2Var.f13470l;
            try {
                yy4.m12769w(obj);
            } catch (C0225g e3) {
                e = e3;
                if (e.f10285i == fy2Var) {
                    throw e;
                }
                qo1 qo1Var2 = hy2Var.f27540j;
                qo1Var2.getClass();
                b04.m782t(qo1Var2);
            }
        }
        Object obj3 = ck7Var.f4584i;
        if (obj3 != jl9Var) {
            return obj3;
        }
        px7.m8571h("Expected at least one element matching the predicate");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public static final Object m6769v(ex2 ex2Var, pn1 pn1Var) {
        jy2 jy2Var;
        ck7 ck7VarM7217e;
        C0225g e;
        dy2 dy2Var;
        if (pn1Var instanceof jy2) {
            jy2Var = (jy2) pn1Var;
            int i = jy2Var.f16999o;
            if ((i & Integer.MIN_VALUE) != 0) {
                jy2Var.f16999o = i - Integer.MIN_VALUE;
            } else {
                jy2Var = new jy2(pn1Var);
            }
        } else {
            jy2Var = new jy2(pn1Var);
        }
        Object obj = jy2Var.f16998n;
        int i2 = jy2Var.f16999o;
        if (i2 == 0) {
            ck7VarM7217e = ml1.m7217e(obj);
            dy2 dy2Var2 = new dy2(ck7VarM7217e, (byte) 1);
            try {
                jy2Var.f16996l = ck7VarM7217e;
                jy2Var.f16997m = dy2Var2;
                jy2Var.f16999o = 1;
                Object objMo418a = ex2Var.mo418a(dy2Var2, jy2Var);
                Object obj2 = ap1.f1423i;
                if (objMo418a == obj2) {
                    return obj2;
                }
            } catch (C0225g e2) {
                e = e2;
                dy2Var = dy2Var2;
                if (e.f10285i == dy2Var) {
                    throw e;
                }
                qo1 qo1Var = jy2Var.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dy2Var = jy2Var.f16997m;
            ck7VarM7217e = jy2Var.f16996l;
            try {
                yy4.m12769w(obj);
            } catch (C0225g e3) {
                e = e3;
                if (e.f10285i == dy2Var) {
                    throw e;
                }
                qo1 qo1Var2 = jy2Var.f27540j;
                qo1Var2.getClass();
                b04.m782t(qo1Var2);
            }
        }
        return ck7VarM7217e.f4584i;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public static final Object m6770w(ex2 ex2Var, m83 m83Var, pn1 pn1Var) {
        ky2 ky2Var;
        ck7 ck7Var;
        C0225g e;
        fy2 fy2Var;
        if (pn1Var instanceof ky2) {
            ky2Var = (ky2) pn1Var;
            int i = ky2Var.f18820o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ky2Var.f18820o = i - Integer.MIN_VALUE;
            } else {
                ky2Var = new ky2(pn1Var);
            }
        } else {
            ky2Var = new ky2(pn1Var);
        }
        Object obj = ky2Var.f18819n;
        int i2 = ky2Var.f18820o;
        if (i2 == 0) {
            ck7 ck7VarM7217e = ml1.m7217e(obj);
            fy2 fy2Var2 = new fy2(m83Var, ck7VarM7217e, (byte) 1);
            try {
                ky2Var.f18817l = ck7VarM7217e;
                ky2Var.f18818m = fy2Var2;
                ky2Var.f18820o = 1;
                Object objMo418a = ex2Var.mo418a(fy2Var2, ky2Var);
                Object obj2 = ap1.f1423i;
                if (objMo418a == obj2) {
                    return obj2;
                }
                ck7Var = ck7VarM7217e;
            } catch (C0225g e2) {
                ck7Var = ck7VarM7217e;
                e = e2;
                fy2Var = fy2Var2;
                if (e.f10285i == fy2Var) {
                    throw e;
                }
                qo1 qo1Var = ky2Var.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy2Var = ky2Var.f18818m;
            ck7Var = ky2Var.f18817l;
            try {
                yy4.m12769w(obj);
            } catch (C0225g e3) {
                e = e3;
                if (e.f10285i == fy2Var) {
                    throw e;
                }
                qo1 qo1Var2 = ky2Var.f27540j;
                qo1Var2.getClass();
                b04.m782t(qo1Var2);
            }
        }
        return ck7Var.f4584i;
    }

    /* JADX INFO: renamed from: x */
    public static final pr3 m6771x() {
        pr3 pr3Var = f19563Q;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(12.0f, 2.0f);
        vk1VarM7216d.m11065x(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        vk1VarM7216d.m11056J(4.48f, 10.0f, 10.0f, 10.0f);
        vk1VarM7216d.m11056J(10.0f, -4.48f, 10.0f, -10.0f);
        vk1VarM7216d.m11055I(17.52f, 2.0f, 12.0f, 2.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(12.0f, 20.0f);
        vk1VarM7216d.m11066y(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        vk1VarM7216d.m11056J(3.59f, -8.0f, 8.0f, -8.0f);
        vk1VarM7216d.m11056J(8.0f, 3.59f, 8.0f, 8.0f);
        vk1VarM7216d.m11056J(-3.59f, 8.0f, -8.0f, 8.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(16.59f, 7.58f);
        vk1VarM7216d.m11049C(10.0f, 14.17f);
        vk1VarM7216d.m11050D(-2.59f, -2.58f);
        vk1VarM7216d.m11049C(6.0f, 13.0f);
        vk1VarM7216d.m11050D(4.0f, 4.0f);
        vk1VarM7216d.m11050D(8.0f, -8.0f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f19563Q = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: A */
    public abstract C0950zl mo6772A();

    /* JADX INFO: renamed from: D */
    public final Object m6773D(int i) {
        Object objMo37c;
        s14 s14VarM12994e = mo6772A().m12994e(i);
        int i2 = i - s14VarM12994e.f31423a;
        y73 key = s14VarM12994e.f31425c.getKey();
        return (key == null || (objMo37c = key.mo37c(Integer.valueOf(i2))) == null) ? new d12(i) : objMo37c;
    }

    /* JADX INFO: renamed from: K */
    public abstract void mo6345K(boolean z);

    /* JADX INFO: renamed from: M */
    public abstract void mo6346M(boolean z);

    /* JADX INFO: renamed from: y */
    public final Object m6774y(int i) {
        s14 s14VarM12994e = mo6772A().m12994e(i);
        return s14VarM12994e.f31425c.getType().mo37c(Integer.valueOf(i - s14VarM12994e.f31423a));
    }

    /* JADX INFO: renamed from: z */
    public abstract InputFilter[] mo6348z(InputFilter[] inputFilterArr);
}
