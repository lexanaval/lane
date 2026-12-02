package p000;

import android.graphics.Bitmap;
import android.os.Build;
import android.widget.EdgeEffect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z14 {

    /* JADX INFO: renamed from: g */
    public static ar7 f42697g;

    /* JADX INFO: renamed from: l */
    public static pr3 f42702l;

    /* JADX INFO: renamed from: m */
    public static pr3 f42703m;

    /* JADX INFO: renamed from: n */
    public static pr3 f42704n;

    /* JADX INFO: renamed from: o */
    public static pr3 f42705o;

    /* JADX INFO: renamed from: a */
    public static final x50 f42691a = new x50((byte) 11);

    /* JADX INFO: renamed from: b */
    public static final bh1 f42692b = new bh1(1147533649, false, new ch1((byte) 2));

    /* JADX INFO: renamed from: c */
    public static final bh1 f42693c = new bh1(-1117031086, false, new lh1((byte) 5));

    /* JADX INFO: renamed from: d */
    public static final bh1 f42694d = new bh1(-335980404, false, new kh1((byte) 20));

    /* JADX INFO: renamed from: e */
    public static final bh1 f42695e = new bh1(841437628, false, new lh1((byte) 17));

    /* JADX INFO: renamed from: f */
    public static final Object f42696f = new Object();

    /* JADX INFO: renamed from: h */
    public static final Object f42698h = new Object();

    /* JADX INFO: renamed from: i */
    public static final oc1 f42699i = oc1.f25187r;

    /* JADX INFO: renamed from: j */
    public static final Object f42700j = new Object();

    /* JADX INFO: renamed from: k */
    public static final ew2 f42701k = new ew2();

    /* JADX INFO: renamed from: A */
    public static final pr3 m12787A() {
        pr3 pr3Var = f42705o;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.LibraryAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(4.0f, 6.0f);
        vk1Var.m11049C(2.0f, 6.0f);
        vk1Var.m11061O(14.0f);
        vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        vk1Var.m11048B(14.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11049C(4.0f, 20.0f);
        vk1Var.m11049C(4.0f, 6.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(20.0f, 2.0f);
        vk1Var.m11049C(8.0f, 2.0f);
        vk1Var.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        vk1Var.m11061O(12.0f);
        vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        vk1Var.m11048B(12.0f);
        vk1Var.m11066y(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        vk1Var.m11049C(22.0f, 4.0f);
        vk1Var.m11066y(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(20.0f, 16.0f);
        vk1Var.m11049C(8.0f, 16.0f);
        vk1Var.m11049C(8.0f, 4.0f);
        vk1Var.m11048B(12.0f);
        vk1Var.m11061O(12.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(13.0f, 14.0f);
        vk1Var.m11048B(2.0f);
        vk1Var.m11061O(-3.0f);
        vk1Var.m11048B(3.0f);
        vk1Var.m11049C(18.0f, 9.0f);
        vk1Var.m11048B(-3.0f);
        vk1Var.m11049C(15.0f, 6.0f);
        vk1Var.m11048B(-2.0f);
        vk1Var.m11061O(3.0f);
        vk1Var.m11048B(-3.0f);
        vk1Var.m11061O(2.0f);
        vk1Var.m11048B(3.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f42705o = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: B */
    public static final ob5 m12788B(ob5 ob5Var, y73 y73Var) {
        return ob5Var.mo6714D(new ay0(y73Var));
    }

    /* JADX INFO: renamed from: C */
    public static ob5 m12789C(ob5 ob5Var, float f, float f2, float f3, float f4, k78 k78Var, int i) {
        float f5 = (i & 1) != 0 ? 1.0f : f;
        float f6 = (i & 2) != 0 ? 1.0f : f2;
        float f7 = (i & 4) != 0 ? 1.0f : f3;
        float f8 = (i & 256) != 0 ? 0.0f : f4;
        long j = j79.f15875b;
        k78 k78Var2 = (i & 2048) != 0 ? e65.f7205r : k78Var;
        boolean z = (i & 4096) == 0;
        long j2 = hd3.f12566a;
        return ob5Var.mo6714D(new ed3(f5, f6, f7, 0.0f, f8, j, k78Var2, z, j2, j2, td4.f33749a));
    }

    /* JADX INFO: renamed from: D */
    public static ob5 m12790D(float f, k78 k78Var) {
        long j = j79.f15875b;
        long j2 = hd3.f12566a;
        return new ed3(1.0f, 1.0f, 1.0f, f, 0.0f, j, k78Var, false, j2, j2, td4.f33749a);
    }

    /* JADX INFO: renamed from: E */
    public static final List m12791E(jv3 jv3Var) {
        jv3Var.getClass();
        int iOrdinal = jv3Var.ordinal();
        if (iOrdinal == 0) {
            return zl5.m13004D("spotify.com");
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return zl5.m13005E("yandex.ru", "yandex.com");
            }
            if (iOrdinal != 3) {
                fr2.m3615n();
                return null;
            }
        }
        return wn2.f38991i;
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m12792F(jv3 jv3Var, String str) {
        jv3Var.getClass();
        str.getClass();
        vd9 vd9VarM12793G = m12793G(str);
        if (vd9VarM12793G != null) {
            String lowerCase = vd9VarM12793G.f36919i.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            List<String> listM12791E = m12791E(jv3Var);
            if (!listM12791E.isEmpty()) {
                for (String str2 : listM12791E) {
                    if (lowerCase.equals(str2)) {
                        return true;
                    }
                    if (ul8.m10754R(lowerCase, "." + str2, false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public static final vd9 m12793G(String str) {
        Object oq7Var;
        if (str.length() > 8192 || !ul8.m10761Y(str, "https://", true)) {
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= ' ' || cCharAt == '\\' || cCharAt == 127) {
                return null;
            }
        }
        try {
            oq7Var = qp4.m8844c(str);
        } catch (Throwable th) {
            oq7Var = new oq7(th);
        }
        if (oq7Var instanceof oq7) {
            oq7Var = null;
        }
        vd9 vd9Var = (vd9) oq7Var;
        if (vd9Var == null || !vd9Var.f36928r.f7443i.equals("https") || vd9Var.m11002b() != 443 || nl8.m7654p0(vd9Var.f36919i)) {
            return null;
        }
        String str2 = vd9Var.f36923m;
        if (str2 != null && str2.length() != 0) {
            return null;
        }
        String str3 = vd9Var.f36924n;
        if (str3 == null || str3.length() == 0) {
            return vd9Var;
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public static final void m12794H(AbstractC0855x0 abstractC0855x0, String str) {
        abstractC0855x0.m11745r(abstractC0855x0.f39487j - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    /* JADX INFO: renamed from: I */
    public static final CharSequence m12795I(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                String str2 = i3 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length = charSequence.length();
                if (i3 > length) {
                    i3 = length;
                }
                sb.append(charSequence.subSequence(i2, i3).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: J */
    public static final String m12796J(Number number, String str) {
        StringBuilder sb = new StringBuilder("Unexpected special floating-point value ");
        sb.append(number);
        return ov6.m8187o(sb, str != null ? ml1.m7224l(" with key ", str, ". ") : ". ", "By default, non-finite floating point values are prohibited because they do not conform JSON specification.");
    }

    /* JADX INFO: renamed from: K */
    public static float m12797K(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return gl2.m4144c(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    /* JADX INFO: renamed from: L */
    public static void m12798L(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x003e A[RETURN] */
    /* JADX INFO: renamed from: M */
    public static final yi0 m12799M(List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            double dDoubleValue = ((Number) it.next()).doubleValue();
            if (Math.abs(dDoubleValue) <= Double.MAX_VALUE && dDoubleValue > 0.0d) {
                if (i >= 0) {
                    return new yi0(i, ((Number) list.get(i)).doubleValue());
                }
                return null;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return new yi0(i, ((Number) list.get(i)).doubleValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public static void m12800N(String str) {
        sf1 sf1Var = new sf1(ml1.m7224l("lateinit property ", str, " has not been initialized"));
        m12798L(sf1Var, z14.class.getName());
        throw sf1Var;
    }

    /* JADX INFO: renamed from: O */
    public static final Bitmap.Config m12801O(int i) {
        if (i == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    /* JADX INFO: renamed from: P */
    public static final void m12802P() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: a */
    public static final void m12803a(ob5 ob5Var, y73 y73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-932836462);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            xo4.m12268c(k93Var, ld0.m6764q(ob5Var, y73Var));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(ob5Var, y73Var, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12804b(int i, w73 w73Var, k93 k93Var) {
        int i2;
        w73Var.getClass();
        k93Var.m6067d0(9471402);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            b04.m763a((i2 << 3) & 112, 1, w73Var, k93Var, false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rb1((byte) 0, i, w73Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m12805c(w73 w73Var, float f, x52 x52Var, k93 k93Var, int i) {
        x52 x52Var2;
        x52 x52Var3;
        int i2;
        x52 x52Var4;
        w73Var.getClass();
        k93Var.m6067d0(1448746611);
        int i3 = i | (k93Var.m6074h(w73Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | 128;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    x52Var3 = (x52) x11.m11772I(fk7.m3566a(x52.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                    i2 = i3 & (-897);
                }
            } else {
                k93Var.m6056W();
                i2 = i3 & (-897);
                x52Var3 = x52Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(x52Var3.f39751c, k93Var, 0);
            boolean zM6074h = k93Var.m6074h(x52Var3);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6074h || objM6051Q == c0769up) {
                objM6051Q = new s11(x52Var3, (byte) 13);
                k93Var.m6083l0(objM6051Q);
            }
            fy5.m3817f(x52Var3, null, (y73) objM6051Q, k93Var, 8);
            v52 v52Var = (v52) ef5VarM3832u.getValue();
            boolean zM6074h2 = k93Var.m6074h(x52Var3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                e60 e60Var = new e60(0, x52Var3, x52.class, "retry", "retry()V", 0, (byte) 18);
                k93Var.m6083l0(e60Var);
                objM6051Q2 = e60Var;
            }
            w73 w73Var2 = (w73) ((x83) objM6051Q2);
            boolean zM6074h3 = k93Var.m6074h(x52Var3);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q3 == c0769up) {
                C0557p c0557p = new C0557p(1, x52Var3, x52.class, "requestRevoke", "requestRevoke(Ljava/lang/String;)V", 0, (byte) 29);
                k93Var.m6083l0(c0557p);
                objM6051Q3 = c0557p;
            }
            y73 y73Var = (y73) ((x83) objM6051Q3);
            boolean zM6074h4 = k93Var.m6074h(x52Var3);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h4 || objM6051Q4 == c0769up) {
                e60 e60Var2 = new e60(0, x52Var3, x52.class, "requestRevokeOthers", "requestRevokeOthers()V", 0, (byte) 19);
                k93Var.m6083l0(e60Var2);
                objM6051Q4 = e60Var2;
            }
            w73 w73Var3 = (w73) ((x83) objM6051Q4);
            boolean zM6074h5 = k93Var.m6074h(x52Var3);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h5 || objM6051Q5 == c0769up) {
                e60 e60Var3 = new e60(0, x52Var3, x52.class, "dismissConfirmation", "dismissConfirmation()V", 0, (byte) 20);
                k93Var.m6083l0(e60Var3);
                objM6051Q5 = e60Var3;
            }
            w73 w73Var4 = (w73) ((x83) objM6051Q5);
            boolean zM6074h6 = k93Var.m6074h(x52Var3);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6074h6 || objM6051Q6 == c0769up) {
                x52Var4 = x52Var3;
                e60 e60Var4 = new e60(0, x52Var4, x52.class, "confirmRevoke", "confirmRevoke()V", 0, (byte) 21);
                k93Var.m6083l0(e60Var4);
                objM6051Q6 = e60Var4;
            } else {
                x52Var4 = x52Var3;
            }
            w73 w73Var5 = (w73) ((x83) objM6051Q6);
            Object objM6051Q7 = k93Var.m6051Q();
            if (objM6051Q7 == c0769up) {
                objM6051Q7 = p52.f26826p;
                k93Var.m6083l0(objM6051Q7);
            }
            s52.m9588c(v52Var, w73Var, w73Var2, y73Var, w73Var3, w73Var4, w73Var5, (y73) ((x83) objM6051Q7), f, null, null, 0L, k93Var, v52.f36604j | 12582912 | ((i2 << 3) & 112) | ((i2 << 21) & 234881024));
            x52Var2 = x52Var4;
        } else {
            k93Var.m6056W();
            x52Var2 = x52Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0425lf(w73Var, f, x52Var2, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00de  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:75:0x010e  */
    /* JADX WARN: Code duplicated, block: B:79:0x014b  */
    /* JADX WARN: Code duplicated, block: B:82:0x015a  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m12806d(w73 w73Var, ob5 ob5Var, boolean z, jq3 jq3Var, k78 k78Var, m83 m83Var, k93 k93Var, int i, int i2) {
        int i3;
        ob5 ob5Var2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        jq3 jq3Var2;
        ob5 ob5Var3;
        boolean z4;
        k78 k78Var2;
        hj7 hj7VarM6095u;
        ob5 ob5Var4;
        long j;
        nc1 nc1Var;
        jq3 jq3Var3;
        float f;
        long j2;
        long j3;
        long jM1005c;
        long j4;
        int i7;
        k78 k78VarM8320a;
        ob5 ob5Var5;
        boolean z5;
        int i8;
        k93Var.m6067d0(1413012038);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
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
                i6 = i3 | 24576;
                if ((196608 & i) == 0) {
                    i6 = 90112 | i3;
                }
                if ((1572864 & i) == 0) {
                    if (k93Var.m6074h(m83Var)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i6 |= i8;
                }
                if ((599187 & i6) != 599186) {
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
                        j = ((bc1) k93Var.m6078j(xl1.f40532a)).f2457a;
                        nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                        jq3Var3 = nc1Var.f23586a0;
                        f = lq4.f20234b;
                        if (jq3Var3 == null) {
                            long j5 = bc1.f2454h;
                            jq3Var3 = new jq3(j5, j, j5, bc1.m1005c(f, j));
                            j2 = j;
                            nc1Var.f23586a0 = jq3Var3;
                        } else {
                            j2 = j;
                        }
                        j3 = jq3Var3.f16681b;
                        if (!ua9.m10669a(j3, j2)) {
                            jM1005c = bc1.m1005c(f, j2);
                            long j6 = jq3Var3.f16680a;
                            long j7 = jq3Var3.f16682c;
                            if (j2 != 16) {
                                j4 = j2;
                            } else {
                                j4 = j3;
                            }
                            if (jM1005c == 16) {
                                jM1005c = jq3Var3.f16683d;
                            }
                            jq3Var3 = new jq3(j6, j4, j7, jM1005c);
                        }
                        i7 = i6 & (-465921);
                        k78VarM8320a = p78.m8320a(b04.f1923u, k93Var);
                        ob5Var5 = ob5Var4;
                        jq3Var2 = jq3Var3;
                        z5 = z6;
                    } else {
                        k93Var.m6056W();
                        i7 = i6 & (-465921);
                        jq3Var2 = jq3Var;
                        ob5Var5 = ob5Var2;
                        z5 = z2;
                        k78VarM8320a = k78Var;
                    }
                    k93Var.m6091q();
                    int i10 = i7 << 3;
                    m12807e(ob5Var5, w73Var, z5, k78VarM8320a, jq3Var2, m83Var, k93Var, (i7 & 3670016) | ((i7 >> 3) & 14) | (i10 & 112) | (i7 & 896) | (i10 & 458752));
                    k78Var2 = k78VarM8320a;
                    z4 = z5;
                    ob5Var3 = ob5Var5;
                } else {
                    k93Var.m6056W();
                    jq3Var2 = jq3Var;
                    ob5Var3 = ob5Var2;
                    z4 = z2;
                    k78Var2 = k78Var;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, jq3Var2, k78Var2, m83Var, i, i2);
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                i6 = 90112 | i3;
            }
            if ((1572864 & i) == 0) {
                if (k93Var.m6074h(m83Var)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i6 |= i8;
            }
            if ((599187 & i6) != 599186) {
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
                    j = ((bc1) k93Var.m6078j(xl1.f40532a)).f2457a;
                    nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                    jq3Var3 = nc1Var.f23586a0;
                    f = lq4.f20234b;
                    if (jq3Var3 == null) {
                        long j8 = bc1.f2454h;
                        jq3Var3 = new jq3(j8, j, j8, bc1.m1005c(f, j));
                        j2 = j;
                        nc1Var.f23586a0 = jq3Var3;
                    } else {
                        j2 = j;
                    }
                    j3 = jq3Var3.f16681b;
                    if (!ua9.m10669a(j3, j2)) {
                        jM1005c = bc1.m1005c(f, j2);
                        long j9 = jq3Var3.f16680a;
                        long j10 = jq3Var3.f16682c;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jM1005c == 16) {
                            jM1005c = jq3Var3.f16683d;
                        }
                        jq3Var3 = new jq3(j9, j4, j10, jM1005c);
                    }
                    i7 = i6 & (-465921);
                    k78VarM8320a = p78.m8320a(b04.f1923u, k93Var);
                    ob5Var5 = ob5Var4;
                    jq3Var2 = jq3Var3;
                    z5 = z6;
                } else {
                    if (i9 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i4 == 0) {
                    }
                    j = ((bc1) k93Var.m6078j(xl1.f40532a)).f2457a;
                    nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                    jq3Var3 = nc1Var.f23586a0;
                    f = lq4.f20234b;
                    if (jq3Var3 == null) {
                        long j11 = bc1.f2454h;
                        jq3Var3 = new jq3(j11, j, j11, bc1.m1005c(f, j));
                        j2 = j;
                        nc1Var.f23586a0 = jq3Var3;
                    } else {
                        j2 = j;
                    }
                    j3 = jq3Var3.f16681b;
                    if (!ua9.m10669a(j3, j2)) {
                        jM1005c = bc1.m1005c(f, j2);
                        long j12 = jq3Var3.f16680a;
                        long j13 = jq3Var3.f16682c;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jM1005c == 16) {
                            jM1005c = jq3Var3.f16683d;
                        }
                        jq3Var3 = new jq3(j12, j4, j13, jM1005c);
                    }
                    i7 = i6 & (-465921);
                    k78VarM8320a = p78.m8320a(b04.f1923u, k93Var);
                    ob5Var5 = ob5Var4;
                    jq3Var2 = jq3Var3;
                    z5 = z6;
                }
                k93Var.m6091q();
                int i11 = i7 << 3;
                m12807e(ob5Var5, w73Var, z5, k78VarM8320a, jq3Var2, m83Var, k93Var, (i7 & 3670016) | ((i7 >> 3) & 14) | (i11 & 112) | (i7 & 896) | (i11 & 458752));
                k78Var2 = k78VarM8320a;
                z4 = z5;
                ob5Var3 = ob5Var5;
            } else {
                k93Var.m6056W();
                jq3Var2 = jq3Var;
                ob5Var3 = ob5Var2;
                z4 = z2;
                k78Var2 = k78Var;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, jq3Var2, k78Var2, m83Var, i, i2);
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
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                i6 = 90112 | i3;
            }
            if ((1572864 & i) == 0) {
                if (k93Var.m6074h(m83Var)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i6 |= i8;
            }
            if ((599187 & i6) != 599186) {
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
                    j = ((bc1) k93Var.m6078j(xl1.f40532a)).f2457a;
                    nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                    jq3Var3 = nc1Var.f23586a0;
                    f = lq4.f20234b;
                    if (jq3Var3 == null) {
                        long j14 = bc1.f2454h;
                        jq3Var3 = new jq3(j14, j, j14, bc1.m1005c(f, j));
                        j2 = j;
                        nc1Var.f23586a0 = jq3Var3;
                    } else {
                        j2 = j;
                    }
                    j3 = jq3Var3.f16681b;
                    if (!ua9.m10669a(j3, j2)) {
                        jM1005c = bc1.m1005c(f, j2);
                        long j15 = jq3Var3.f16680a;
                        long j16 = jq3Var3.f16682c;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jM1005c == 16) {
                            jM1005c = jq3Var3.f16683d;
                        }
                        jq3Var3 = new jq3(j15, j4, j16, jM1005c);
                    }
                    i7 = i6 & (-465921);
                    k78VarM8320a = p78.m8320a(b04.f1923u, k93Var);
                    ob5Var5 = ob5Var4;
                    jq3Var2 = jq3Var3;
                    z5 = z6;
                } else {
                    if (i9 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i4 == 0) {
                    }
                    j = ((bc1) k93Var.m6078j(xl1.f40532a)).f2457a;
                    nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                    jq3Var3 = nc1Var.f23586a0;
                    f = lq4.f20234b;
                    if (jq3Var3 == null) {
                        long j17 = bc1.f2454h;
                        jq3Var3 = new jq3(j17, j, j17, bc1.m1005c(f, j));
                        j2 = j;
                        nc1Var.f23586a0 = jq3Var3;
                    } else {
                        j2 = j;
                    }
                    j3 = jq3Var3.f16681b;
                    if (!ua9.m10669a(j3, j2)) {
                        jM1005c = bc1.m1005c(f, j2);
                        long j18 = jq3Var3.f16680a;
                        long j19 = jq3Var3.f16682c;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jM1005c == 16) {
                            jM1005c = jq3Var3.f16683d;
                        }
                        jq3Var3 = new jq3(j18, j4, j19, jM1005c);
                    }
                    i7 = i6 & (-465921);
                    k78VarM8320a = p78.m8320a(b04.f1923u, k93Var);
                    ob5Var5 = ob5Var4;
                    jq3Var2 = jq3Var3;
                    z5 = z6;
                }
                k93Var.m6091q();
                int i12 = i7 << 3;
                m12807e(ob5Var5, w73Var, z5, k78VarM8320a, jq3Var2, m83Var, k93Var, (i7 & 3670016) | ((i7 >> 3) & 14) | (i12 & 112) | (i7 & 896) | (i12 & 458752));
                k78Var2 = k78VarM8320a;
                z4 = z5;
                ob5Var3 = ob5Var5;
            } else {
                k93Var.m6056W();
                jq3Var2 = jq3Var;
                ob5Var3 = ob5Var2;
                z4 = z2;
                k78Var2 = k78Var;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, jq3Var2, k78Var2, m83Var, i, i2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            i3 |= 1024;
        }
        i6 = i3 | 24576;
        if ((196608 & i) == 0) {
            i6 = 90112 | i3;
        }
        if ((1572864 & i) == 0) {
            if (k93Var.m6074h(m83Var)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i6 |= i8;
        }
        if ((599187 & i6) != 599186) {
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
                j = ((bc1) k93Var.m6078j(xl1.f40532a)).f2457a;
                nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                jq3Var3 = nc1Var.f23586a0;
                f = lq4.f20234b;
                if (jq3Var3 == null) {
                    long j110 = bc1.f2454h;
                    jq3Var3 = new jq3(j110, j, j110, bc1.m1005c(f, j));
                    j2 = j;
                    nc1Var.f23586a0 = jq3Var3;
                } else {
                    j2 = j;
                }
                j3 = jq3Var3.f16681b;
                if (!ua9.m10669a(j3, j2)) {
                    jM1005c = bc1.m1005c(f, j2);
                    long j111 = jq3Var3.f16680a;
                    long j112 = jq3Var3.f16682c;
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jM1005c == 16) {
                        jM1005c = jq3Var3.f16683d;
                    }
                    jq3Var3 = new jq3(j111, j4, j112, jM1005c);
                }
                i7 = i6 & (-465921);
                k78VarM8320a = p78.m8320a(b04.f1923u, k93Var);
                ob5Var5 = ob5Var4;
                jq3Var2 = jq3Var3;
                z5 = z6;
            } else {
                if (i9 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i4 == 0) {
                }
                j = ((bc1) k93Var.m6078j(xl1.f40532a)).f2457a;
                nc1Var = ((e15) k93Var.m6078j(h15.f12043a)).f7018a;
                jq3Var3 = nc1Var.f23586a0;
                f = lq4.f20234b;
                if (jq3Var3 == null) {
                    long j113 = bc1.f2454h;
                    jq3Var3 = new jq3(j113, j, j113, bc1.m1005c(f, j));
                    j2 = j;
                    nc1Var.f23586a0 = jq3Var3;
                } else {
                    j2 = j;
                }
                j3 = jq3Var3.f16681b;
                if (!ua9.m10669a(j3, j2)) {
                    jM1005c = bc1.m1005c(f, j2);
                    long j114 = jq3Var3.f16680a;
                    long j115 = jq3Var3.f16682c;
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jM1005c == 16) {
                        jM1005c = jq3Var3.f16683d;
                    }
                    jq3Var3 = new jq3(j114, j4, j115, jM1005c);
                }
                i7 = i6 & (-465921);
                k78VarM8320a = p78.m8320a(b04.f1923u, k93Var);
                ob5Var5 = ob5Var4;
                jq3Var2 = jq3Var3;
                z5 = z6;
            }
            k93Var.m6091q();
            int i13 = i7 << 3;
            m12807e(ob5Var5, w73Var, z5, k78VarM8320a, jq3Var2, m83Var, k93Var, (i7 & 3670016) | ((i7 >> 3) & 14) | (i13 & 112) | (i7 & 896) | (i13 & 458752));
            k78Var2 = k78VarM8320a;
            z4 = z5;
            ob5Var3 = ob5Var5;
        } else {
            k93Var.m6056W();
            jq3Var2 = jq3Var;
            ob5Var3 = ob5Var2;
            z4 = z2;
            k78Var2 = k78Var;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new z50(w73Var, ob5Var3, z4, jq3Var2, k78Var2, m83Var, i, i2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m12807e(ob5 ob5Var, w73 w73Var, boolean z, k78 k78Var, jq3 jq3Var, m83 m83Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-1134296466);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(k78Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(jq3Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6070f(null) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var.m6074h(m83Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (599187 & i3) != 599186)) {
            k93Var.m6065c0(976976045);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ee5();
                k93Var.m6083l0(objM6051Q);
            }
            ee5 ee5Var = (ee5) objM6051Q;
            k93Var.m6090p(false);
            ik3 ik3Var = e14.f7015a;
            ob5 ob5VarMo6714D = ob5Var.mo6714D(va5.f36806i);
            float f = b04.f1924v;
            long jM336e = AbstractC0021ak.m336e(b04.f1925w + f + f, 40.0f);
            ob5 ob5VarMo6714D2 = ds7.m2497p(C0863x8.m11969p(e72.m2814h(ob8.m7971o(ob5VarMo6714D, jb2.m5558b(jM336e), jb2.m5557a(jM336e)), k78Var), z ? jq3Var.f16680a : jq3Var.f16682c, k78Var), ee5Var, qr7.m8924a(7, 0.0f), z, new tr7(0), w73Var, 8).mo6714D(new l91(new op0((byte) 26)));
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D2);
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
            yb4.m12572b(xl1.f40532a.mo1659a(new bc1(z ? jq3Var.f16681b : jq3Var.f16683d)), m83Var, k93Var, 8 | ((i3 >> 15) & 112));
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qw0(ob5Var, w73Var, z, k78Var, jq3Var, m83Var, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final i54 m12808f(Number number, String str) {
        return new i54(m12796J(number, str), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
    }

    /* JADX INFO: renamed from: g */
    public static final i54 m12809g(g48 g48Var) {
        g48Var.getClass();
        String str = "Value of type '" + g48Var.mo3220a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + g48Var.mo536e() + '\'';
        g48Var.mo3220a();
        return new i54(str, "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m12810i(float f, Float f2) {
        return f2 != null && f == f2.floatValue();
    }

    /* JADX INFO: renamed from: j */
    public static boolean m12811j(Float f, float f2) {
        return f != null && f.floatValue() == f2;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m12812k(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: l */
    public static final Bitmap m12813l(C0765ul c0765ul) {
        if (c0765ul instanceof C0765ul) {
            return c0765ul.f35826a;
        }
        px7.m8575l("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final vz3 m12814m(fm9 fm9Var, k93 k93Var) {
        return new vz3(fm9Var, (e42) k93Var.m6078j(oj1.f25525h));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[LOOP:0: B:22:0x0066->B:25:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004e A[EDGE_INSN: B:30:0x004e->B:18:0x004e BREAK  A[LOOP:0: B:22:0x0066->B:25:0x0072], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:21:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: n */
    public static final java.lang.Object m12815n(p000.ep8 r7, p000.gt6 r8, p000.ev0 r9) {
        /*
            boolean r0 = r9 instanceof p000.s13
            if (r0 == 0) goto L13
            r0 = r9
            s13 r0 = (p000.s13) r0
            int r1 = r0.f31422o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31422o = r1
            goto L18
        L13:
            s13 r0 = new s13
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f31421n
            int r1 = r0.f31422o
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2d
            gt6 r7 = r0.f31420m
            ep8 r8 = r0.f31419l
            p000.yy4.m12769w(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L5d
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            r7 = 0
            return r7
        L34:
            p000.yy4.m12769w(r9)
            fp8 r9 = r7.f8176m
            ft6 r9 = r9.f9778B
            java.util.List r9 = r9.f9983a
            int r1 = r9.size()
            r4 = r2
        L42:
            if (r4 >= r1) goto L78
            java.lang.Object r5 = r9.get(r4)
            nt6 r5 = (p000.nt6) r5
            boolean r5 = r5.f24346d
            if (r5 == 0) goto L75
        L4e:
            r0.f31419l = r7
            r0.f31420m = r8
            r0.f31422o = r3
            java.lang.Object r9 = r7.m3135c(r8, r0)
            ap1 r1 = p000.ap1.f1423i
            if (r9 != r1) goto L5d
            return r1
        L5d:
            ft6 r9 = (p000.ft6) r9
            java.util.List r9 = r9.f9983a
            int r1 = r9.size()
            r4 = r2
        L66:
            if (r4 >= r1) goto L78
            java.lang.Object r5 = r9.get(r4)
            nt6 r5 = (p000.nt6) r5
            boolean r5 = r5.f24346d
            if (r5 != 0) goto L4e
            int r4 = r4 + 1
            goto L66
        L75:
            int r4 = r4 + 1
            goto L42
        L78:
            dc9 r7 = p000.dc9.f5870a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.z14.m12815n(ep8, gt6, ev0):java.lang.Object");
    }

    /* JADX INFO: renamed from: o */
    public static final Object m12816o(rt6 rt6Var, m83 m83Var, nn1 nn1Var) {
        Object objM3602n1 = ((fp8) rt6Var).m3602n1(new wq0(nn1Var.mo914q(), m83Var, null, (byte) 1), nn1Var);
        return objM3602n1 == ap1.f1423i ? objM3602n1 : dc9.f5870a;
    }

    /* JADX INFO: renamed from: p */
    public static final Integer m12817p(int i) {
        return new Integer(i);
    }

    /* JADX INFO: renamed from: q */
    public static final Long m12818q(long j) {
        return new Long(j);
    }

    /* JADX INFO: renamed from: r */
    public static final int m12819r(xu4 xu4Var, AbstractC0685sf abstractC0685sf) {
        xu4 xu4VarMo5188w0 = xu4Var.mo5188w0();
        if (xu4VarMo5188w0 == null) {
            sy3.m9965b("Child of " + xu4Var + " cannot be null when calculating alignment line");
        }
        if (xu4Var.mo5151C0().mo278c().containsKey(abstractC0685sf)) {
            Integer num = (Integer) xu4Var.mo5151C0().mo278c().get(abstractC0685sf);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iMo3179W = xu4VarMo5188w0.mo3179W(abstractC0685sf);
            if (iMo3179W != Integer.MIN_VALUE) {
                boolean z = xu4Var.f40907v;
                boolean z2 = xu4Var.f40908w;
                xu4VarMo5188w0.f40907v = true;
                xu4Var.f40908w = true;
                xu4Var.mo5163R0();
                xu4VarMo5188w0.f40907v = z;
                xu4Var.f40908w = z2;
                return iMo3179W + ((int) (abstractC0685sf instanceof ik3 ? xu4VarMo5188w0.mo5155E0() & 4294967295L : xu4VarMo5188w0.mo5155E0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: t */
    public static int m12820t(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: u */
    public static int m12821u(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public static final Object m12822v(jj1 jj1Var, cb7 cb7Var) {
        if (!((nb5) jj1Var).f23501i.f23514v) {
            sy3.m9965b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        n16 n16Var = (n16) C0823w5.m11355R(jj1Var).f33824J;
        n16Var.getClass();
        return j15.m5433A(n16Var, cb7Var);
    }

    /* JADX INFO: renamed from: w */
    public static final String m12823w(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        if (i >= 0) {
            sb.append("Unexpected JSON token at offset " + i + ": ");
        }
        sb.append(str);
        if (str2 != null && !nl8.m7654p0(str2)) {
            sb.append(" at path: ");
            sb.append(str2);
        }
        if (str3 != null && !nl8.m7654p0(str3)) {
            sb.append("\n".concat(str3));
        }
        if (str4 != null) {
            sb.append("\nJSON input: ");
            sb.append(str4);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: x */
    public static final pr3 m12824x() {
        pr3 pr3Var = f42702l;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("AutoMirrored.Filled.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(20.0f, 11.0f);
        vk1Var.m11047A(7.83f);
        vk1Var.m11050D(5.59f, -5.59f);
        vk1Var.m11049C(12.0f, 4.0f);
        vk1Var.m11050D(-8.0f, 8.0f);
        vk1Var.m11050D(8.0f, 8.0f);
        vk1Var.m11050D(1.41f, -1.41f);
        vk1Var.m11049C(7.83f, 13.0f);
        vk1Var.m11047A(20.0f);
        vk1Var.m11061O(-2.0f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f42702l = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: y */
    public static float m12825y(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return gl2.m4143b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: z */
    public static final pr3 m12826z() {
        pr3 pr3Var = f42703m;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.FavoriteBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1VarM7216d = ml1.m7216d(16.5f, 3.0f);
        vk1VarM7216d.m11066y(-1.74f, 0.0f, -3.41f, 0.81f, -4.5f, 2.09f);
        vk1VarM7216d.m11065x(10.91f, 3.81f, 9.24f, 3.0f, 7.5f, 3.0f);
        vk1VarM7216d.m11065x(4.42f, 3.0f, 2.0f, 5.42f, 2.0f, 8.5f);
        vk1VarM7216d.m11066y(0.0f, 3.78f, 3.4f, 6.86f, 8.55f, 11.54f);
        vk1VarM7216d.m11049C(12.0f, 21.35f);
        vk1VarM7216d.m11050D(1.45f, -1.32f);
        vk1VarM7216d.m11065x(18.6f, 15.36f, 22.0f, 12.28f, 22.0f, 8.5f);
        vk1VarM7216d.m11065x(22.0f, 5.42f, 19.58f, 3.0f, 16.5f, 3.0f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(12.1f, 18.55f);
        vk1VarM7216d.m11050D(-0.1f, 0.1f);
        vk1VarM7216d.m11050D(-0.1f, -0.1f);
        vk1VarM7216d.m11065x(7.14f, 14.24f, 4.0f, 11.39f, 4.0f, 8.5f);
        vk1VarM7216d.m11065x(4.0f, 6.5f, 5.5f, 5.0f, 7.5f, 5.0f);
        vk1VarM7216d.m11066y(1.54f, 0.0f, 3.04f, 0.99f, 3.57f, 2.36f);
        vk1VarM7216d.m11048B(1.87f);
        vk1VarM7216d.m11065x(13.46f, 5.99f, 14.96f, 5.0f, 16.5f, 5.0f);
        vk1VarM7216d.m11066y(2.0f, 0.0f, 3.5f, 1.5f, 3.5f, 3.5f);
        vk1VarM7216d.m11066y(0.0f, 2.89f, -3.14f, 5.74f, -7.9f, 10.05f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f42703m = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo582h(int i, int i2, ce4 ce4Var, l36 l36Var, int i3);

    /* JADX INFO: renamed from: s */
    public Integer mo583s(l36 l36Var) {
        return null;
    }
}
