package p000;

import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.webkit.WebResourceResponse;
import androidx.versionedparcelable.ParcelImpl;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fy5 {

    /* JADX INFO: renamed from: a */
    public static final nf1 f10216a = new nf1((byte) 2);

    /* JADX INFO: renamed from: b */
    public static final bh1 f10217b = new bh1(759698998, false, new dh1((byte) 19));

    /* JADX INFO: renamed from: c */
    public static final bh1 f10218c = new bh1(-935429340, false, new lh1((byte) 8));

    /* JADX INFO: renamed from: d */
    public static final bh1 f10219d = new bh1(1424366281, false, new nh1((byte) 23));

    /* JADX INFO: renamed from: e */
    public static final bh1 f10220e = new bh1(-1275095657, false, new nh1((byte) 24));

    /* JADX INFO: renamed from: f */
    public static final bh1 f10221f = new bh1(-1587107812, false, new nh1((byte) 25));

    /* JADX INFO: renamed from: g */
    public static final bh1 f10222g = new bh1(-662696868, false, new nh1((byte) 26));

    /* JADX INFO: renamed from: h */
    public static final c03 f10223h = new c03((byte) 21);

    /* JADX INFO: renamed from: i */
    public static final C0826w8 f10224i = new C0826w8(Boolean.TRUE);

    /* JADX INFO: renamed from: j */
    public static final ci5 f10225j = new ci5((byte) 1);

    /* JADX INFO: renamed from: k */
    public static final gs7 f10226k = new gs7(4, 5, (byte) 0);

    /* JADX INFO: renamed from: l */
    public static final StackTraceElement[] f10227l = new StackTraceElement[0];

    /* JADX INFO: renamed from: m */
    public static final kt2 f10228m;

    /* JADX INFO: renamed from: n */
    public static final kt2 f10229n;

    /* JADX INFO: renamed from: o */
    public static final kt2[] f10230o;

    /* JADX INFO: renamed from: p */
    public static pr3 f10231p;

    /* JADX INFO: renamed from: q */
    public static pr3 f10232q;

    /* JADX INFO: renamed from: r */
    public static pr3 f10233r;

    static {
        kt2 kt2Var = new kt2(9L, "auth_api_credentials_begin_sign_in");
        kt2 kt2Var2 = new kt2(2L, "auth_api_credentials_sign_out");
        f10228m = kt2Var2;
        kt2 kt2Var3 = new kt2(1L, "auth_api_credentials_authorize");
        kt2 kt2Var4 = new kt2(1L, "auth_api_credentials_revoke_access");
        kt2 kt2Var5 = new kt2(4L, "auth_api_credentials_save_password");
        kt2 kt2Var6 = new kt2(6L, "auth_api_credentials_get_sign_in_intent");
        f10229n = kt2Var6;
        f10230o = new kt2[]{kt2Var, kt2Var2, kt2Var3, kt2Var4, kt2Var5, kt2Var6, new kt2(3L, "auth_api_credentials_save_account_linking_token"), new kt2(3L, "auth_api_credentials_get_phone_number_hint_intent")};
    }

    /* JADX INFO: renamed from: A */
    public static final int m3791A(fd5 fd5Var, long j, be4 be4Var, zj9 zj9Var) {
        long jMo633L;
        int iM3836y;
        if (be4Var == null || (iM3836y = m3836y(fd5Var, (jMo633L = be4Var.mo633L(j)), zj9Var)) == -1) {
            return -1;
        }
        return fd5Var.m3459g(nq5.m7689a(jMo633L, 1, (fd5Var.m3454b(iM3836y) + fd5Var.m3458f(iM3836y)) / 2.0f));
    }

    /* JADX INFO: renamed from: B */
    public static final long m3792B(sw8 sw8Var, long j, long j2, be4 be4Var, zj9 zj9Var) {
        if (sw8Var != null) {
            fd5 fd5Var = sw8Var.f32983b;
            if (be4Var != null) {
                long jMo633L = be4Var.mo633L(j);
                long jMo633L2 = be4Var.mo633L(j2);
                int iM3836y = m3836y(fd5Var, jMo633L, zj9Var);
                int iM3836y2 = m3836y(fd5Var, jMo633L2, zj9Var);
                if (iM3836y != -1) {
                    if (iM3836y2 != -1) {
                        iM3836y = Math.min(iM3836y, iM3836y2);
                    }
                    iM3836y2 = iM3836y;
                } else if (iM3836y2 == -1) {
                    return dx8.f6868b;
                }
                float fM3454b = (fd5Var.m3454b(iM3836y2) + fd5Var.m3458f(iM3836y2)) / 2.0f;
                int i = (int) (jMo633L >> 32);
                int i2 = (int) (jMo633L2 >> 32);
                return fd5Var.m3460h(new uj7(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), fM3454b - 0.1f, Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), fM3454b + 0.1f), 0, ko3.f18350J);
            }
        }
        return dx8.f6868b;
    }

    /* JADX INFO: renamed from: C */
    public static final long m3793C(sj4 sj4Var, uj7 uj7Var, int i) {
        tw8 tw8VarM9871d = sj4Var.m9871d();
        fd5 fd5Var = tw8VarM9871d != null ? tw8VarM9871d.f34799a.f32983b : null;
        be4 be4VarM9870c = sj4Var.m9870c();
        return (fd5Var == null || be4VarM9870c == null) ? dx8.f6868b : fd5Var.m3460h(uj7Var.m10739m(be4VarM9870c.mo633L(0L)), i, ko3.f18351K);
    }

    /* JADX INFO: renamed from: D */
    public static final long m3794D(uw8 uw8Var, uj7 uj7Var, int i) {
        sw8 sw8VarM10814c = uw8Var.m10814c();
        fd5 fd5Var = sw8VarM10814c != null ? sw8VarM10814c.f32983b : null;
        be4 be4VarM10816e = uw8Var.m10816e();
        return (fd5Var == null || be4VarM10816e == null) ? dx8.f6868b : fd5Var.m3460h(uj7Var.m10739m(be4VarM10816e.mo633L(0L)), i, ko3.f18351K);
    }

    /* JADX INFO: renamed from: E */
    public static final long m3795E(sj4 sj4Var, uj7 uj7Var, uj7 uj7Var2, int i) {
        long jM3793C = m3793C(sj4Var, uj7Var, i);
        if (dx8.m2611d(jM3793C)) {
            return dx8.f6868b;
        }
        long jM3793C2 = m3793C(sj4Var, uj7Var2, i);
        return dx8.m2611d(jM3793C2) ? dx8.f6868b : qr4.m8900c((int) (jM3793C >> 32), (int) (jM3793C2 & 4294967295L));
    }

    /* JADX INFO: renamed from: F */
    public static final long m3796F(uw8 uw8Var, uj7 uj7Var, uj7 uj7Var2, int i) {
        long jM3794D = m3794D(uw8Var, uj7Var, i);
        if (dx8.m2611d(jM3794D)) {
            return dx8.f6868b;
        }
        long jM3794D2 = m3794D(uw8Var, uj7Var2, i);
        return dx8.m2611d(jM3794D2) ? dx8.f6868b : qr4.m8900c((int) (jM3794D >> 32), (int) (jM3794D2 & 4294967295L));
    }

    /* JADX INFO: renamed from: G */
    public static hj9 m3797G(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(fy5.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable("a");
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).f1366i;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: H */
    public static final xl9 m3798H(long j) {
        int i = (int) (j & 4294967295L);
        if (i < 0) {
            return null;
        }
        return i == 0 ? xl9.f40581i : xl9.f40582j;
    }

    /* JADX INFO: renamed from: I */
    public static d74 m3799I(r99 r99Var) {
        return new d74(f74.f8932i, r99Var);
    }

    /* JADX INFO: renamed from: J */
    public static final boolean m3800J(sw8 sw8Var, int i) {
        fd5 fd5Var = sw8Var.f32983b;
        int iM3456d = fd5Var.m3456d(i);
        return i == sw8Var.m9956i(iM3456d) || i == fd5Var.m3455c(iM3456d, false) ? sw8Var.m9957j(i) != sw8Var.m9948a(i) : sw8Var.m9948a(i) != sw8Var.m9948a(i - 1);
    }

    /* JADX INFO: renamed from: K */
    public static final boolean m3801K(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    /* JADX INFO: renamed from: L */
    public static final boolean m3802L(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    /* JADX INFO: renamed from: M */
    public static final boolean m3803M(int i) {
        int type;
        return (!m3802L(i) || (type = Character.getType(i)) == 14 || type == 13 || i == 10) ? false : true;
    }

    /* JADX INFO: renamed from: N */
    public static final long m3804N(CharSequence charSequence, int i) {
        int iCharCount = i;
        while (iCharCount > 0) {
            int iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            if (!m3802L(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (i < charSequence.length()) {
            int iCodePointAt = Character.codePointAt(charSequence, i);
            if (!m3802L(iCodePointAt)) {
                break;
            }
            i += Character.charCount(iCodePointAt);
        }
        return qr4.m8900c(iCharCount, i);
    }

    /* JADX INFO: renamed from: O */
    public static final String m3805O(uk5 uk5Var) {
        if (z14.m12812k(uk5Var, qk5.f28926i)) {
            return jd4.m5641b(mc4.f21362K8, new Object[0]);
        }
        if (z14.m12812k(uk5Var, sk5.f32500i)) {
            return jd4.m5641b(mc4.f21246Cc, new Object[0]);
        }
        if (!(uk5Var instanceof pk5)) {
            if ((uk5Var instanceof rk5) || (uk5Var instanceof tk5)) {
                return jd4.m5641b(mc4.f21357K3, new Object[0]);
            }
            fr2.m3615n();
            return null;
        }
        int i = ((pk5) uk5Var).f27406i;
        if (i == 400) {
            return jd4.m5641b(mc4.f21279F0, new Object[0]);
        }
        if (i == 413) {
            return jd4.m5641b(mc4.f21560Xb, new Object[0]);
        }
        if (i != 403) {
            return i != 404 ? jd4.m5641b(mc4.f21357K3, new Object[0]) : jd4.m5641b(mc4.f21803nc, new Object[0]);
        }
        return jd4.m5641b(mc4.f21622be, new Object[0]);
    }

    /* JADX INFO: renamed from: P */
    public static final List m3806P(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(xb1.m12058i0(list));
        }
        return wn2.f38991i;
    }

    /* JADX INFO: renamed from: Q */
    public static final Map m3807Q(Map map) {
        int size = map.size();
        if (size == 0) {
            return xn2.f40641i;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) xb1.m12057h0(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    /* JADX INFO: renamed from: R */
    public static final long m3808R(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: S */
    public static Object m3809S(l41 l41Var, byte[] bArr, pn1 pn1Var) {
        l41Var.mo3913d().m9983y(bArr.length, bArr);
        Object objM6470r = l14.m6470r(l41Var, pn1Var);
        return objM6470r == ap1.f1423i ? objM6470r : dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: T */
    public static final Object m3810T(l41 l41Var, af8 af8Var, pn1 pn1Var) throws EOFException {
        n41 n41Var;
        af8 af8Var2;
        if (pn1Var instanceof n41) {
            n41Var = (n41) pn1Var;
            int i = n41Var.f23206o;
            if ((i & Integer.MIN_VALUE) != 0) {
                n41Var.f23206o = i - Integer.MIN_VALUE;
            } else {
                n41Var = new n41(pn1Var);
            }
        } else {
            n41Var = new n41(pn1Var);
        }
        Object obj = n41Var.f23205n;
        int i2 = n41Var.f23206o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            af8Var2 = af8Var;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            af8 af8Var3 = n41Var.f23204m;
            l41 l41Var2 = n41Var.f23203l;
            yy4.m12769w(obj);
            af8Var2 = af8Var3;
            l41Var = l41Var2;
        }
        while (!af8Var2.mo287r()) {
            t01 t01VarMo3913d = l41Var.mo3913d();
            long j = af8Var2.mo285b().f33168k;
            t01VarMo3913d.getClass();
            if (j >= 0) {
                long j2 = j;
                while (j2 > 0) {
                    long jMo4814s = af8Var2.mo4814s(t01VarMo3913d, j2);
                    if (jMo4814s == -1) {
                        throw new EOFException(ml1.m7223k(j - j2, " were read.", tc5.m10176s(j, "Source exhausted before reading ", " bytes. Only ")));
                    }
                    j2 -= jMo4814s;
                }
            } else {
                fr2.m3611j(ml1.m7222j(j, "byteCount (", ") < 0"));
            }
            n41Var.f23203l = l41Var;
            n41Var.f23204m = af8Var2;
            n41Var.f23206o = 1;
            Object objM6470r = l14.m6470r(l41Var, n41Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM6470r == ap1Var) {
                return ap1Var;
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: U */
    public static gl9 m3811U(zo1 zo1Var, qo1 qo1Var, m83 m83Var, int i) {
        if ((i & 1) != 0) {
            qo1Var = tn2.f34412i;
        }
        zo1Var.getClass();
        qo1Var.getClass();
        g31 g31Var = new g31();
        xf8 xf8VarM2776G = e65.m2776G(zo1Var, qo1Var, null, new C0404kv(m83Var, g31Var, null), 2);
        xf8VarM2776G.mo878S(new m41(g31Var, (byte) 0));
        return new gl9(g31Var, xf8VarM2776G);
    }

    /* JADX INFO: renamed from: a */
    public static final void m3812a(o20 o20Var, w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        int i2;
        Object obj;
        yi4 yi4Var;
        Object c0594q;
        y73 y73Var;
        o20Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(1126813714);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(o20Var) : k93Var.m6074h(o20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            obj = w73Var3;
            i2 |= k93Var.m6074h(obj) ? 2048 : 1024;
        } else {
            obj = w73Var3;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
            Object[] objArr = {o20Var.f24715i, Integer.valueOf(o20Var.f24712f.size()), Boolean.valueOf(o20Var.f24713g), o20Var.f24721o};
            boolean zM6070f = ((i3 & 14) == 4 || ((i3 & 8) != 0 && k93Var.m6074h(o20Var))) | k93Var.m6070f(yi4VarM322a) | ((i3 & 7168) == 2048);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                yi4Var = yi4VarM322a;
                y73Var = null;
                c0594q = new C0594q(o20Var, yi4Var, obj, null, (byte) 11);
                k93Var.m6083l0(c0594q);
            } else {
                yi4Var = yi4VarM322a;
                c0594q = objM6051Q;
                y73Var = null;
            }
            ni0.m7562n(objArr, (m83) c0594q, k93Var);
            iz1.m5362i(w73Var, gp4.m4224C(y73Var, k93Var, 6, 2), null, null, null, 0.0f, false, ot7.m8137c(28.0f, 28.0f, 12), n20.f23135b, 0L, bc1.m1005c(0.72f, bc1.f2448b), null, null, null, e72.m2831y(1743593854, new kh4(yi4Var, o20Var, w73Var2, w73Var3, (byte) 4), k93Var), k93Var, (i3 >> 3) & 14, 196656, 30332);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf((Object) o20Var, w73Var, w73Var2, (i83) w73Var3, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m3813b(int i, k93 k93Var, ob5 ob5Var, boolean z) {
        int i2;
        qn4 qn4VarMo1185g;
        k93Var.m6067d0(-1625480468);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new gy5(0.0f);
                k93Var.m6083l0(objM6051Q);
            }
            gy5 gy5Var = (gy5) objM6051Q;
            if (z) {
                k93Var.m6065c0(1281372213);
                qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1067847665);
                k93Var.m6090p(false);
                qn4VarMo1185g = null;
            }
            Object objM4226E = gp4.m4226E(1, 6, 0, k93Var);
            Object objM1996C = cp4.m1996C(k93Var);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zM6074h = k93Var.m6074h(qn4VarMo1185g);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                objM6051Q2 = new lq0(qn4VarMo1185g, gy5Var, null, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7558l(qn4VarMo1185g, boolValueOf, (m83) objM6051Q2, k93Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = new op0((byte) 1);
                k93Var.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5Var, (y73) objM6051Q3);
            boolean zM6070f = k93Var.m6070f(objM4226E) | k93Var.m6070f(objM1996C);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f || objM6051Q4 == obj) {
                objM6051Q4 = new C0643ra(objM4226E, objM1996C, gy5Var, (byte) 5);
                k93Var.m6083l0(objM6051Q4);
            }
            xo4.m12268c(k93Var, ld0.m6765r(ob5VarM2743a, (y73) objM6051Q4));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fq0(ob5Var, z, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static f11 m3814c(int i, int i2, v01 v01Var) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        v01 v01Var2 = v01.f36342i;
        if (i3 != 0) {
            v01Var = v01Var2;
        }
        if (i == -2) {
            if (v01Var != v01Var2) {
                return new zj1(1, v01Var, null);
            }
            u71.f35226c.getClass();
            return new f11(t71.f33466b, null);
        }
        if (i == -1) {
            if (v01Var == v01Var2) {
                return new zj1(1, v01.f36343j, null);
            }
            fr2.m3618q("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return v01Var == v01Var2 ? new f11(0, null) : new zj1(1, v01Var, null);
        }
        if (i != Integer.MAX_VALUE) {
            return v01Var == v01Var2 ? new f11(i, null) : new zj1(i, v01Var, null);
        }
        return new f11(Integer.MAX_VALUE, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068 A[PHI: r1
  0x0068: PHI (r1v6 ob5) = (r1v3 ob5), (r1v7 ob5) binds: [B:39:0x0070, B:34:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m3815d(ob5 ob5Var, float f, long j, k93 k93Var, final int i, final int i2) {
        ob5 ob5Var2;
        int i3;
        float f2;
        boolean z;
        final long j2;
        final ob5 ob5Var3;
        final float f3;
        hj7 hj7VarM6095u;
        ob5 ob5Var4;
        float f4;
        boolean z2;
        Object objM6051Q;
        k93Var.m6067d0(75144485);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            ob5Var2 = ob5Var;
        } else if ((i & 6) == 0) {
            ob5Var2 = ob5Var;
            i3 = i | (k93Var.m6070f(ob5Var2) ? 4 : 2);
        } else {
            ob5Var2 = ob5Var;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                f2 = f;
                i3 |= k93Var.m6064c(f2) ? 32 : 16;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i3 & 1, z)) {
                k93Var.m6058Y();
                if ((i & 1) != 0 || k93Var.m6036B()) {
                    if (i4 != 0) {
                        ob5Var4 = lb5.f19503i;
                    } else {
                        ob5Var4 = ob5Var2;
                    }
                    if (i5 != 0) {
                        f4 = ga2.f10756a;
                    }
                    k93Var.m6091q();
                    ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), f4);
                    z2 = (i3 & 112) == 32;
                    objM6051Q = k93Var.m6051Q();
                    if (!z2 || objM6051Q == ti1.f33974a) {
                        j2 = j;
                        objM6051Q = new ha2(f4, j2);
                        k93Var.m6083l0(objM6051Q);
                    } else {
                        j2 = j;
                    }
                    z14.m12803a(ob5VarM7964h, (y73) objM6051Q, k93Var, 0);
                    ob5Var3 = ob5Var4;
                    f3 = f4;
                } else {
                    k93Var.m6056W();
                    ob5Var4 = ob5Var2;
                }
                f4 = f2;
                k93Var.m6091q();
                ob5 ob5VarM7964h2 = ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), f4);
                if ((i3 & 112) == 32) {
                }
                objM6051Q = k93Var.m6051Q();
                if (z2) {
                    j2 = j;
                    objM6051Q = new ha2(f4, j2);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    j2 = j;
                    objM6051Q = new ha2(f4, j2);
                    k93Var.m6083l0(objM6051Q);
                }
                z14.m12803a(ob5VarM7964h2, (y73) objM6051Q, k93Var, 0);
                ob5Var3 = ob5Var4;
                f3 = f4;
            } else {
                j2 = j;
                k93Var.m6056W();
                ob5Var3 = ob5Var2;
                f3 = f2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: ia2
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        fy5.m3815d(ob5Var3, f3, j2, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i3 |= 48;
        f2 = f;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i3 & 1, z)) {
            k93Var.m6058Y();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i5 != 0) {
                    f4 = ga2.f10756a;
                } else {
                    f4 = f2;
                }
            } else {
                if (i4 != 0) {
                    ob5Var4 = lb5.f19503i;
                } else {
                    ob5Var4 = ob5Var2;
                }
                if (i5 != 0) {
                    f4 = ga2.f10756a;
                } else {
                    f4 = f2;
                }
            }
            k93Var.m6091q();
            ob5 ob5VarM7964h3 = ob8.m7964h(ob8.m7962f(ob5Var4, 1.0f), f4);
            if ((i3 & 112) == 32) {
            }
            objM6051Q = k93Var.m6051Q();
            if (z2) {
                j2 = j;
                objM6051Q = new ha2(f4, j2);
                k93Var.m6083l0(objM6051Q);
            } else {
                j2 = j;
                objM6051Q = new ha2(f4, j2);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5VarM7964h3, (y73) objM6051Q, k93Var, 0);
            ob5Var3 = ob5Var4;
            f3 = f4;
        } else {
            j2 = j;
            k93Var.m6056W();
            ob5Var3 = ob5Var2;
            f3 = f2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ia2
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fy5.m3815d(ob5Var3, f3, j2, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:71:0x0133  */
    /* JADX WARN: Code duplicated, block: B:74:0x0143  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static final void m3816e(final od3 od3Var, final ob5 ob5Var, mg4 mg4Var, final iw5 iw5Var, final b00 b00Var, final InterfaceC0927yz interfaceC0927yz, n02 n02Var, boolean z, C0098cl c0098cl, final y73 y73Var, k93 k93Var, final int i, final int i2) {
        ob5 ob5Var2;
        mg4 mg4Var2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        final n02 n02Var2;
        final boolean z3;
        final C0098cl c0098cl2;
        final mg4 mg4VarM8013a;
        hj7 hj7VarM6095u;
        int i6;
        kz1 kz1VarM7494a;
        boolean zM6070f;
        Object objM6051Q;
        n02 n02Var3;
        int i7;
        C0098cl c0098clM11680b;
        boolean z4;
        boolean z5;
        Object objM6051Q2;
        InterfaceC0927yz interfaceC0927yz2;
        int i8;
        k93Var.m6067d0(-2072102870);
        int i9 = (k93Var.m6070f(od3Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            ob5Var2 = ob5Var;
            i9 |= k93Var.m6070f(ob5Var2) ? 32 : 16;
        } else {
            ob5Var2 = ob5Var;
        }
        if ((i2 & 4) == 0) {
            mg4Var2 = mg4Var;
            int i10 = k93Var.m6070f(mg4Var2) ? 256 : 128;
            i3 = i9 | i10;
            if ((i & 3072) == 0) {
                if (k93Var.m6070f(iw5Var)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i3 |= i8;
            }
            i4 = i3 | 373317632;
            if (k93Var.m6074h(y73Var)) {
                i5 = 4;
            } else {
                i5 = 2;
            }
            if ((306783379 & i4) == 306783378 || (i5 & 3) != 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (k93Var.m6053T(i4 & 1, z2)) {
                k93Var.m6058Y();
                i6 = i & 1;
                Object obj = ti1.f33974a;
                if (i6 != 0 || k93Var.m6036B()) {
                    if ((i2 & 4) != 0) {
                        mg4VarM8013a = og4.m8013a(k93Var);
                        i4 &= -897;
                    } else {
                        mg4VarM8013a = mg4Var2;
                    }
                    kz1VarM7494a = nf8.m7494a(k93Var);
                    zM6070f = k93Var.m6070f(kz1VarM7494a);
                    objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == obj) {
                        objM6051Q = new n02(kz1VarM7494a);
                        k93Var.m6083l0(objM6051Q);
                    }
                    n02Var3 = (n02) objM6051Q;
                    i7 = i4 & (-1908408321);
                    c0098clM11680b = wv5.m11680b(k93Var);
                    z4 = true;
                } else {
                    k93Var.m6056W();
                    if ((i2 & 4) != 0) {
                        i4 &= -897;
                    }
                    i7 = i4 & (-1908408321);
                    z4 = z;
                    mg4VarM8013a = mg4Var2;
                    n02Var3 = n02Var;
                    c0098clM11680b = c0098cl;
                }
                k93Var.m6091q();
                int i11 = (i7 & 14) | 48;
                z5 = (((i11 & 14) ^ 6) <= 4 && k93Var.m6070f(od3Var)) || (i11 & 6) == 4;
                objM6051Q2 = k93Var.m6051Q();
                if (!z5 || objM6051Q2 == obj) {
                    interfaceC0927yz2 = interfaceC0927yz;
                    objM6051Q2 = new qd3(new pt3(od3Var, interfaceC0927yz2));
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    interfaceC0927yz2 = interfaceC0927yz;
                }
                int i12 = i7 >> 3;
                vv6.m11120f(ob5Var2, mg4VarM8013a, (qd3) objM6051Q2, iw5Var, n02Var3, z4, c0098clM11680b, b00Var, interfaceC0927yz2, y73Var, k93Var, (i12 & 14) | 196608 | (i12 & 112) | (i7 & 7168) | 817913856, 6 | ((i5 << 3) & 112));
                c0098cl2 = c0098clM11680b;
                z3 = z4;
                n02Var2 = n02Var3;
            } else {
                k93Var.m6056W();
                n02Var2 = n02Var;
                z3 = z;
                c0098cl2 = c0098cl;
                mg4VarM8013a = mg4Var2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: of4
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        fy5.m3816e(od3Var, ob5Var, mg4VarM8013a, iw5Var, b00Var, interfaceC0927yz, n02Var2, z3, c0098cl2, y73Var, (k93) obj2, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        mg4Var2 = mg4Var;
        i3 = i9 | i10;
        if ((i & 3072) == 0) {
            if (k93Var.m6070f(iw5Var)) {
                i8 = 2048;
            } else {
                i8 = 1024;
            }
            i3 |= i8;
        }
        i4 = i3 | 373317632;
        if (k93Var.m6074h(y73Var)) {
            i5 = 4;
        } else {
            i5 = 2;
        }
        if ((306783379 & i4) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (k93Var.m6053T(i4 & 1, z2)) {
            k93Var.m6058Y();
            i6 = i & 1;
            Object obj2 = ti1.f33974a;
            if (i6 != 0) {
                if ((i2 & 4) != 0) {
                    mg4VarM8013a = og4.m8013a(k93Var);
                    i4 &= -897;
                } else {
                    mg4VarM8013a = mg4Var2;
                }
                kz1VarM7494a = nf8.m7494a(k93Var);
                zM6070f = k93Var.m6070f(kz1VarM7494a);
                objM6051Q = k93Var.m6051Q();
                if (zM6070f) {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                }
                n02Var3 = (n02) objM6051Q;
                i7 = i4 & (-1908408321);
                c0098clM11680b = wv5.m11680b(k93Var);
                z4 = true;
            } else {
                if ((i2 & 4) != 0) {
                    mg4VarM8013a = og4.m8013a(k93Var);
                    i4 &= -897;
                } else {
                    mg4VarM8013a = mg4Var2;
                }
                kz1VarM7494a = nf8.m7494a(k93Var);
                zM6070f = k93Var.m6070f(kz1VarM7494a);
                objM6051Q = k93Var.m6051Q();
                if (zM6070f) {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new n02(kz1VarM7494a);
                    k93Var.m6083l0(objM6051Q);
                }
                n02Var3 = (n02) objM6051Q;
                i7 = i4 & (-1908408321);
                c0098clM11680b = wv5.m11680b(k93Var);
                z4 = true;
            }
            k93Var.m6091q();
            int i13 = (i7 & 14) | 48;
            if (((i13 & 14) ^ 6) <= 4) {
            }
            objM6051Q2 = k93Var.m6051Q();
            if (z5) {
                interfaceC0927yz2 = interfaceC0927yz;
                objM6051Q2 = new qd3(new pt3(od3Var, interfaceC0927yz2));
                k93Var.m6083l0(objM6051Q2);
            } else {
                interfaceC0927yz2 = interfaceC0927yz;
                objM6051Q2 = new qd3(new pt3(od3Var, interfaceC0927yz2));
                k93Var.m6083l0(objM6051Q2);
            }
            int i14 = i7 >> 3;
            vv6.m11120f(ob5Var2, mg4VarM8013a, (qd3) objM6051Q2, iw5Var, n02Var3, z4, c0098clM11680b, b00Var, interfaceC0927yz2, y73Var, k93Var, (i14 & 14) | 196608 | (i14 & 112) | (i7 & 7168) | 817913856, 6 | ((i5 << 3) & 112));
            c0098cl2 = c0098clM11680b;
            z3 = z4;
            n02Var2 = n02Var3;
        } else {
            k93Var.m6056W();
            n02Var2 = n02Var;
            z3 = z;
            c0098cl2 = c0098cl;
            mg4VarM8013a = mg4Var2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: of4
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    fy5.m3816e(od3Var, ob5Var, mg4VarM8013a, iw5Var, b00Var, interfaceC0927yz, n02Var2, z3, c0098cl2, y73Var, (k93) obj3, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m3817f(Object obj, mn4 mn4Var, y73 y73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(1220373486);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                mn4Var = (mn4) k93Var.m6078j(os4.f26174a);
            } else {
                k93Var.m6056W();
            }
            int i3 = i2 & (-113);
            k93Var.m6091q();
            boolean zM6070f = k93Var.m6070f(obj) | k93Var.m6070f(mn4Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new sn4(mn4Var.mo1185g());
                k93Var.m6083l0(objM6051Q);
            }
            m3821j(mn4Var, (sn4) objM6051Q, y73Var, k93Var, i3 & 896);
        } else {
            k93Var.m6056W();
        }
        mn4 mn4Var2 = mn4Var;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 17, i, obj, mn4Var2, y73Var);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m3818g(Object obj, Object obj2, mn4 mn4Var, y73 y73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(752680142);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                mn4Var = (mn4) k93Var.m6078j(os4.f26174a);
            } else {
                k93Var.m6056W();
            }
            int i3 = i2 & (-897);
            k93Var.m6091q();
            boolean zM6070f = k93Var.m6070f(obj) | k93Var.m6070f(obj2) | k93Var.m6070f(mn4Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new sn4(mn4Var.mo1185g());
                k93Var.m6083l0(objM6051Q);
            }
            m3821j(mn4Var, (sn4) objM6051Q, y73Var, k93Var, (i3 >> 3) & 896);
        } else {
            k93Var.m6056W();
        }
        mn4 mn4Var2 = mn4Var;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf(obj, obj2, mn4Var2, y73Var, i, (byte) 10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m3819h(Object obj, Object obj2, Object obj3, mn4 mn4Var, y73 y73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-485941842);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(obj3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                mn4Var = (mn4) k93Var.m6078j(os4.f26174a);
            } else {
                k93Var.m6056W();
            }
            int i3 = i2 & (-7169);
            k93Var.m6091q();
            boolean zM6070f = k93Var.m6070f(obj) | k93Var.m6070f(obj2) | k93Var.m6070f(obj3) | k93Var.m6070f(mn4Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new sn4(mn4Var.mo1185g());
                k93Var.m6083l0(objM6051Q);
            }
            m3821j(mn4Var, (sn4) objM6051Q, y73Var, k93Var, (i3 >> 6) & 896);
        } else {
            k93Var.m6056W();
        }
        mn4 mn4Var2 = mn4Var;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(obj, obj2, obj3, mn4Var2, y73Var, i, (byte) 8);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m3820i(Object[] objArr, mn4 mn4Var, y73 y73Var, k93 k93Var, int i) {
        k93Var.m6067d0(-781756895);
        int i2 = i | 16 | (k93Var.m6074h(y73Var) ? 256 : 128);
        k93Var.m6061a0(350901714, Integer.valueOf(objArr.length));
        int i3 = i2 | (k93Var.m6066d(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i3 |= k93Var.m6074h(obj) ? 4 : 0;
        }
        k93Var.m6090p(false);
        if ((i3 & 14) == 0) {
            i3 |= 2;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                mn4Var = (mn4) k93Var.m6078j(os4.f26174a);
            } else {
                k93Var.m6056W();
            }
            int i4 = i3 & (-113);
            k93Var.m6091q();
            rf8 rf8Var = new rf8(2);
            rf8Var.m9268a(objArr);
            ArrayList arrayList = rf8Var.f30415a;
            arrayList.add(mn4Var);
            boolean zM6070f = false;
            for (Object obj2 : arrayList.toArray(new Object[arrayList.size()])) {
                zM6070f |= k93Var.m6070f(obj2);
            }
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new sn4(mn4Var.mo1185g());
                k93Var.m6083l0(objM6051Q);
            }
            m3821j(mn4Var, (sn4) objM6051Q, y73Var, k93Var, i4 & 896);
        } else {
            k93Var.m6056W();
        }
        mn4 mn4Var2 = mn4Var;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0618qn((byte) 20, i, objArr, mn4Var2, y73Var);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m3821j(mn4 mn4Var, sn4 sn4Var, y73 y73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(912823238);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(mn4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(sn4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean zM6074h = k93Var.m6074h(sn4Var) | ((i2 & 896) == 256) | k93Var.m6074h(mn4Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new kf3(mn4Var, sn4Var, y73Var, (byte) 11);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7547f(mn4Var, sn4Var, (y73) objM6051Q, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 18, i, mn4Var, sn4Var, y73Var);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m3822k(Boolean bool, AbstractC0375k2 abstractC0375k2, mn4 mn4Var, y73 y73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(696924721);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(bool) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(abstractC0375k2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                mn4Var = (mn4) k93Var.m6078j(os4.f26174a);
            } else {
                k93Var.m6056W();
            }
            int i3 = i2 & (-897);
            k93Var.m6091q();
            boolean zM6070f = k93Var.m6070f(bool) | k93Var.m6070f(abstractC0375k2) | k93Var.m6070f(mn4Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new wn4(mn4Var.mo1185g());
                k93Var.m6083l0(objM6051Q);
            }
            m3823l(mn4Var, (wn4) objM6051Q, y73Var, k93Var, (i3 >> 3) & 896);
        } else {
            k93Var.m6056W();
        }
        mn4 mn4Var2 = mn4Var;
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf(bool, abstractC0375k2, mn4Var2, y73Var, i, (byte) 9);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m3823l(mn4 mn4Var, wn4 wn4Var, y73 y73Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(228371534);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(mn4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(wn4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            boolean zM6074h = k93Var.m6074h(wn4Var) | ((i2 & 896) == 256) | k93Var.m6074h(mn4Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new kf3(mn4Var, wn4Var, y73Var, (byte) 10);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7547f(mn4Var, wn4Var, (y73) objM6051Q, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 16, i, mn4Var, wn4Var, y73Var);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m3824m(final fb4 fb4Var, final o20 o20Var, final float f, final boolean z, final w73 w73Var, k93 k93Var, final int i) {
        nn1 nn1Var;
        Object c0280hh;
        boolean z2;
        fb4Var.getClass();
        Object obj = fb4Var.f9151b;
        o20Var.getClass();
        List list = o20Var.f24712f;
        Object obj2 = o20Var.f24711e;
        k93Var.m6067d0(121046139);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? k93Var.m6070f(fb4Var) : k93Var.m6074h(fb4Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(o20Var) : k93Var.m6074h(o20Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6064c(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6072g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zM6070f = k93Var.m6070f(obj2) | k93Var.m6070f(list);
            Object objM6051Q = k93Var.m6051Q();
            Object obj3 = ti1.f33974a;
            Object obj4 = objM6051Q;
            if (zM6070f || objM6051Q == obj3) {
                ArrayList arrayListM12073x0 = xb1.m12073x0(zl5.m13007G(obj2), list);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                int size = arrayListM12073x0.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj5 = arrayListM12073x0.get(i3);
                    i3++;
                    if (hashSet.add(((w00) obj5).f37886a)) {
                        arrayList.add(obj5);
                    }
                }
                k93Var.m6083l0(arrayList);
                obj4 = arrayList;
            }
            List list2 = (List) obj4;
            Object objM4851u = i15.m4851u(list2, k93Var);
            final boolean zM3357y = f95.m3357y(k93Var);
            boolean z3 = z && !o20Var.f24716j && ((en4) vv6.m11127m(((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var).getValue()).compareTo(en4.f8027m) >= 0;
            boolean z4 = list2.size() > 4;
            boolean z5 = z3 && (!zM3357y || z4);
            obj.getClass();
            boolean zM6070f2 = k93Var.m6070f(obj);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj3) {
                objM6051Q2 = new v85();
                k93Var.m6083l0(objM6051Q2);
            }
            final v85 v85Var = (v85) objM6051Q2;
            Boolean boolValueOf = Boolean.valueOf(z5);
            boolean zM6072g = k93Var.m6072g(z5) | k93Var.m6070f(v85Var);
            int i4 = i2;
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6072g || objM6051Q3 == obj3) {
                objM6051Q3 = new w60(z5, v85Var, (nn1) null);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7558l(v85Var, boolValueOf, (m83) objM6051Q3, k93Var);
            boolean zM6070f3 = k93Var.m6070f(v85Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q4 == obj3) {
                objM6051Q4 = ae8.m271b(new C0083c6(v85Var, (byte) 11));
                k93Var.m6083l0(objM6051Q4);
            }
            jg8 jg8Var = (jg8) objM6051Q4;
            boolean zM6070f4 = k93Var.m6070f(obj);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q5 == obj3) {
                objM6051Q5 = i15.m4847q(wn2.f38991i);
                k93Var.m6083l0(objM6051Q5);
            }
            ef5 ef5Var = (ef5) objM6051Q5;
            boolean zM6070f5 = k93Var.m6070f(obj);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q6 == obj3) {
                objM6051Q6 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q6);
            }
            ef5 ef5Var2 = (ef5) objM6051Q6;
            Long lValueOf = Long.valueOf(((Number) jg8Var.getValue()).longValue());
            boolean zM6070f6 = k93Var.m6070f(ef5Var) | k93Var.m6070f(objM4851u) | k93Var.m6070f(jg8Var);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f6 || objM6051Q7 == obj3) {
                objM6051Q7 = new C0872xh(objM4851u, jg8Var, ef5Var, null, (byte) 3);
                nn1Var = null;
                k93Var.m6083l0(objM6051Q7);
            } else {
                nn1Var = null;
            }
            ni0.m7558l(v85Var, lValueOf, (m83) objM6051Q7, k93Var);
            boolean zM6070f7 = k93Var.m6070f(ef5Var) | k93Var.m6074h(list2);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f7 || objM6051Q8 == obj3) {
                objM6051Q8 = new u10(list2, ef5Var, nn1Var, (byte) 0);
                k93Var.m6083l0(objM6051Q8);
            }
            ni0.m7556k((m83) objM6051Q8, k93Var, list2);
            boolean zM6070f8 = k93Var.m6070f((List) ef5Var.getValue()) | k93Var.m6070f(list2);
            Object objM6051Q9 = k93Var.m6051Q();
            Object obj6 = objM6051Q9;
            if (zM6070f8 || objM6051Q9 == obj3) {
                int iM9521t = s05.m9521t(yb1.m12566V(list2, 10));
                if (iM9521t < 16) {
                    iM9521t = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
                for (Object obj7 : list2) {
                    linkedHashMap.put(((w00) obj7).f37886a, obj7);
                }
                List list3 = (List) ef5Var.getValue();
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    w00 w00Var = (w00) it.next();
                    Iterator it2 = it;
                    w00 w00Var2 = (w00) linkedHashMap.get(w00Var.f37886a);
                    if (w00Var2 != null) {
                        w00Var = w00Var2;
                    }
                    arrayList2.add(w00Var);
                    it = it2;
                }
                k93Var.m6083l0(arrayList2);
                obj6 = arrayList2;
            }
            final List list4 = (List) obj6;
            Object[] objArr = {list2, (List) ef5Var.getValue(), o20Var.f24715i, Boolean.valueOf(o20Var.f24713g), o20Var.f24721o, Boolean.valueOf(z3)};
            boolean zM6072g2 = ((i4 & 112) == 32 || ((i4 & 64) != 0 && k93Var.m6074h(o20Var))) | k93Var.m6072g(z3) | k93Var.m6070f(ef5Var2) | k93Var.m6074h(list2) | k93Var.m6070f(ef5Var) | ((i4 & 57344) == 16384);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6072g2 || objM6051Q10 == obj3) {
                z2 = false;
                c0280hh = new C0280hh(o20Var, z3, list2, w73Var, ef5Var2, ef5Var, (nn1) null);
                k93Var.m6083l0(c0280hh);
            } else {
                c0280hh = objM6051Q10;
                z2 = false;
            }
            ni0.m7562n(objArr, (m83) c0280hh, k93Var);
            final float fMo184b = ((e42) k93Var.m6078j(oj1.f25525h)).mo184b();
            ob5 ob5VarM6747Q = ld0.m6747Q(ob8.m7962f(lb5.f19503i, 1.0f), ld0.m6740H(k93Var), z2, 14);
            gb2 gb2Var = new gb2(f);
            gb2 gb2Var2 = new gb2(470.0f);
            if (gb2Var.compareTo(gb2Var2) < 0) {
                gb2Var = gb2Var2;
            }
            final boolean z6 = z4;
            C0863x8.m11953b(ob8.m7964h(ob5VarM6747Q, gb2Var.f10801i), null, e72.m2831y(189696741, new n83() { // from class: o10
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v17 */
                /* JADX WARN: Type inference failed for: r0v18, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r0v22 */
                /* JADX WARN: Type inference failed for: r10v0 */
                /* JADX WARN: Type inference failed for: r10v1, types: [byte, int] */
                /* JADX WARN: Type inference failed for: r10v9 */
                /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Throwable] */
                /* JADX WARN: Type inference failed for: r7v17 */
                /* JADX WARN: Type inference failed for: r7v2 */
                /* JADX WARN: Type inference failed for: r7v3, types: [int] */
                /* JADX WARN: Type inference failed for: r9v1 */
                /* JADX WARN: Type inference failed for: r9v2, types: [nn1, ze2] */
                /* JADX WARN: Type inference failed for: r9v6 */
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj8, Object obj9, Object obj10) {
                    float f2;
                    w00 w00Var3;
                    lb5 lb5Var;
                    float f3;
                    C0769up c0769up;
                    dc9 dc9Var;
                    ?? r0;
                    float f4;
                    o10 o10Var = this;
                    wz0 wz0Var = (wz0) obj8;
                    k93 k93Var2 = (k93) obj9;
                    int iIntValue = ((Integer) obj10).intValue();
                    wz0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var2.m6070f(wz0Var) ? 4 : 2;
                    }
                    ?? r10 = 0;
                    boolean zM6053T = k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18);
                    dc9 dc9Var2 = dc9.f5870a;
                    if (!zM6053T) {
                        k93Var2.m6056W();
                        return dc9Var2;
                    }
                    if (gb2.m3990b(wz0Var.m11729d(), 160.0f) >= 0) {
                        boolean zM6064c = k93Var2.m6064c(wz0Var.m11729d()) | k93Var2.m6064c(wz0Var.m11728c());
                        Object objM6051Q11 = k93Var2.m6051Q();
                        float f5 = 144.0f;
                        C0769up c0769up2 = ti1.f33974a;
                        ?? r9 = 0;
                        if (zM6064c || objM6051Q11 == c0769up2) {
                            float fM11729d = wz0Var.m11729d();
                            float fM11728c = wz0Var.m11728c();
                            if (Math.abs(fM11729d) > Float.MAX_VALUE || fM11729d < 160.0f || Math.abs(fM11728c) > Float.MAX_VALUE || fM11728c < 444.0f) {
                                fr2.m3618q("Failed requirement.");
                                return null;
                            }
                            float f6 = fM11729d < 300.0f ? 56.0f : 64.0f;
                            float f7 = (((144.0f + f6) / 2.0f) + 10.0f) / 150.0f;
                            float f8 = f7 * f7;
                            float fSqrt = (float) Math.sqrt((float) Math.sqrt(1.0f - (f8 * f8)));
                            float fMin = Math.min(0.33f * fM11729d, Math.min(132.0f, (((((fM11729d - 12.0f) * fSqrt) - f6) - 20.0f) / (fSqrt + 1.0f)) - 2.0f));
                            float f9 = fMin < 1.0f ? 1.0f : fMin;
                            objM6051Q11 = new w85(fM11729d, fM11728c, f9, f6, ((fM11729d - f9) / 2.0f) - 6.0f);
                            k93Var2.m6083l0(objM6051Q11);
                        }
                        w85 w85Var = (w85) objM6051Q11;
                        float f10 = w85Var.f38356d;
                        float f11 = w85Var.f38355c;
                        fb4 fb4Var2 = fb4Var;
                        float f12 = 12.0f;
                        String str = fb4Var2.f9155f;
                        float fM11729d2 = (wz0Var.m11729d() - f10) / 2.0f;
                        float fM11728c2 = (wz0Var.m11728c() - f10) / 2.0f;
                        lb5 lb5Var2 = lb5.f19503i;
                        ob5 ob5VarM5783F = jo7.m5783F(lb5Var2, fM11729d2, fM11728c2);
                        boolean zM6074h = k93Var2.m6074h(fb4Var2);
                        Object objM6051Q12 = k93Var2.m6051Q();
                        int i5 = 19;
                        if (zM6074h || objM6051Q12 == c0769up2) {
                            objM6051Q12 = new m41(fb4Var2, (byte) 19);
                            k93Var2.m6083l0(objM6051Q12);
                        }
                        ob5 ob5VarM2744b = e38.m2744b(ob5VarM5783F, false, (y73) objM6051Q12);
                        C0769up c0769up3 = c0769up2;
                        float f13 = f11;
                        w85 w85Var2 = w85Var;
                        n20.m7408b(f10, 0, 0, k93Var2, ob5VarM2744b, str);
                        int i6 = 0;
                        for (Object obj11 : list4) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                ?? r4 = r9;
                                zl5.m13018R();
                                throw r4;
                            }
                            w00 w00Var4 = (w00) obj11;
                            k93Var2.m6061a0(-1185609424, w00Var4.f37886a);
                            Object objM6051Q13 = k93Var2.m6051Q();
                            final boolean z7 = zM3357y;
                            if (objM6051Q13 == c0769up3) {
                                objM6051Q13 = i15.m4847q(Boolean.valueOf(z7));
                                k93Var2.m6083l0(objM6051Q13);
                            }
                            ef5 ef5Var3 = (ef5) objM6051Q13;
                            Object objM6051Q14 = k93Var2.m6051Q();
                            if (objM6051Q14 == c0769up3) {
                                objM6051Q14 = new v10(ef5Var3, r9, r10);
                                k93Var2.m6083l0(objM6051Q14);
                            }
                            ni0.m7556k((m83) objM6051Q14, k93Var2, dc9Var2);
                            int i8 = i5;
                            final int i9 = i6;
                            final jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((Boolean) ef5Var3.getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11780Q(z7 ? r10 : 600, r10, r9, 6), "memorial-candle-entrance", k93Var2, 3072, 20);
                            float fMin2 = Math.min(72.0f, f13);
                            ob5 ob5VarM7971o = ob8.m7971o(lb5Var2, f13 + f12, f5);
                            final v85 v85Var2 = v85Var;
                            boolean zM6070f9 = k93Var2.m6070f(v85Var2) | k93Var2.m6074h(w85Var2) | k93Var2.m6066d(i9) | k93Var2.m6072g(z7);
                            final float f14 = fMo184b;
                            boolean zM6064c2 = zM6070f9 | k93Var2.m6064c(f14);
                            final w85 w85Var3 = w85Var2;
                            final boolean z8 = z6;
                            boolean zM6072g3 = zM6064c2 | k93Var2.m6072g(z8);
                            final o20 o20Var2 = o20Var;
                            boolean zM6074h2 = zM6072g3 | k93Var2.m6074h(o20Var2) | k93Var2.m6070f(jg8VarM8873b);
                            Object objM6051Q15 = k93Var2.m6051Q();
                            if (zM6074h2 || objM6051Q15 == c0769up3) {
                                objM6051Q15 = new y73() { // from class: r10
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj12) {
                                        ar7 ar7Var = (ar7) obj12;
                                        ar7Var.getClass();
                                        v85 v85Var3 = v85Var2;
                                        long jM5328h = v85Var3.f36749a.m5328h();
                                        boolean zBooleanValue = ((Boolean) v85Var3.f36750b.getValue()).booleanValue();
                                        boolean z9 = z7;
                                        long j = (z9 || !zBooleanValue) ? 0L : jM5328h;
                                        if (j < 0) {
                                            j = 0;
                                        }
                                        double d = (((j % 96000) / 96000.0d) * 2.0d * 3.141592653589793d) + (((((double) i9) * 3.141592653589793d) / 2.0d) - 1.5707963267948966d);
                                        double dCos = Math.cos(d);
                                        double dSin = Math.sin(d);
                                        double dSqrt = Math.sqrt(Math.sqrt((dSin * dSin * dSin * dSin) + (dCos * dCos * dCos * dCos)));
                                        w85 w85Var4 = w85Var3;
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((w85Var4.f38357e * ((float) (dCos / dSqrt))) + (w85Var4.f38353a / 2.0f)) - (w85Var4.f38355c / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(((150.0f * ((float) (dSin / dSqrt))) + (w85Var4.f38354b / 2.0f)) - 72.0f)) & 4294967295L);
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) - 6.0f;
                                        float f15 = f14;
                                        ar7Var.m559B(fIntBitsToFloat * f15);
                                        ar7Var.m560D(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) * f15);
                                        float fM10159b = 1.0f;
                                        if (zBooleanValue && (!z9 || jM5328h >= 800)) {
                                            if (jM5328h < 0) {
                                                jM5328h = 0;
                                            }
                                            boolean z10 = z8;
                                            if (z10) {
                                                jM5328h %= 5000;
                                            }
                                            float fMin3 = Math.min((float) nv4.m7750i(jM5328h / 800.0d, 0.0d, 1.0d), z10 ? (float) nv4.m7750i((5000 - jM5328h) / 800.0d, 0.0d, 1.0d) : 1.0f);
                                            fM10159b = tc5.m10159b(fMin3, 2.0f, 3.0f, fMin3 * fMin3);
                                        }
                                        ar7Var.m562c(o20Var2.f24716j ? 0.0f : ((Number) jg8VarM8873b.getValue()).floatValue() * fM10159b);
                                        return dc9.f5870a;
                                    }
                                };
                                k93Var2.m6083l0(objM6051Q15);
                            }
                            ob5 ob5VarM12788B = z14.m12788B(ob5VarM7971o, (y73) objM6051Q15);
                            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                            int iHashCode = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l = k93Var2.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM12788B);
                            ni1.f23866d.getClass();
                            k93Var2.m6071f0();
                            boolean z9 = k93Var2.f17469S;
                            dc4 dc4Var = te4.f33812a0;
                            if (z9) {
                                k93Var2.m6080k(dc4Var);
                            } else {
                                k93Var2.m6089o0();
                            }
                            qh1 qh1Var = fv7.f10075F;
                            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                            qh1 qh1Var2 = fv7.f10074E;
                            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            qh1 qh1Var3 = fv7.f10076G;
                            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                            tt4.m10369D(k93Var2);
                            qh1 qh1Var4 = fv7.f10073D;
                            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7960d(lb5Var2, 1.0f), 6.0f, 0.0f, 2);
                            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
                            dc9 dc9Var3 = dc9Var2;
                            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l2 = k93Var2.m6082l();
                            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                            k93Var2.m6071f0();
                            if (k93Var2.f17469S) {
                                k93Var2.m6080k(dc4Var);
                            } else {
                                k93Var2.m6089o0();
                            }
                            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                            ob5 ob5VarMo6714D = ob8.m7962f(lb5Var2, 1.0f).mo6714D(new if4(1.0f, true));
                            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10112q, false);
                            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                            n16 n16VarM6082l3 = k93Var2.m6082l();
                            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
                            k93Var2.m6071f0();
                            if (k93Var2.f17469S) {
                                k93Var2.m6080k(dc4Var);
                            } else {
                                k93Var2.m6089o0();
                            }
                            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
                            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                            if (nl8.m7654p0(w00Var4.f37887b)) {
                                f2 = fMin2;
                                w00Var3 = w00Var4;
                                lb5Var = lb5Var2;
                                f3 = f13;
                                c0769up = c0769up3;
                                dc9Var = dc9Var3;
                                r0 = 0;
                                f4 = 144.0f;
                                k93Var2.m6065c0(2034232465);
                                k93Var2.m6090p(false);
                            } else {
                                k93Var2.m6065c0(2033963385);
                                k93 k93Var3 = k93Var2;
                                f2 = fMin2;
                                f3 = f13;
                                w00Var3 = w00Var4;
                                c0769up = c0769up3;
                                lb5Var = lb5Var2;
                                dc9Var = dc9Var3;
                                f4 = 144.0f;
                                r0 = 0;
                                pw8.m8565b(w00Var4.f37887b, null, bc1.f2451e, qu4.m8959o(13), null, null, cp4.m1997D(k93Var3), 0L, null, new ir8(3), qu4.m8959o(i8), 2, false, 3, 0, null, null, k93Var3, 24960, 25008, 238442);
                                k93Var2 = k93Var3;
                                k93Var2.m6090p(false);
                            }
                            ov6.m8170A(k93Var2, true, lb5Var, 12.0f, k93Var2);
                            re9 re9Var = w00Var3.f37889d;
                            fy5.m3825n(f2, r0, k93Var2, null, re9Var != null ? re9Var.f30387e : null);
                            ov6.m8196x(k93Var2, true, true, r0);
                            r10 = r0;
                            lb5Var2 = lb5Var;
                            f12 = 12.0f;
                            r9 = 0;
                            i6 = i7;
                            i5 = i8;
                            c0769up3 = c0769up;
                            f5 = f4;
                            f13 = f3;
                            dc9Var2 = dc9Var;
                            o10Var = this;
                            w85Var2 = w85Var3;
                        }
                    }
                    return dc9Var2;
                }
            }, k93Var), k93Var, 3072, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: p10
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj8, Object obj9) {
                    ((Integer) obj9).getClass();
                    fy5.m3824m(fb4Var, o20Var, f, z, w73Var, (k93) obj8, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m3825n(float f, int i, k93 k93Var, ob5 ob5Var, String str) {
        String str2;
        int i2;
        ob5 ob5Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1105281899);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = i | (k93Var2.m6070f(str2) ? 4 : 2);
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6064c(f) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            lb5 lb5Var = lb5.f19503i;
            if (objM6051Q == c0769up) {
                objM6051Q = k15.m5965v(lb5Var, bc1.f2454h, zl5.m13004D(new pe8(jo7.m5801h(4294948446L), 4540476161790420390L, 0.32352942f, 0.23529412f, 0.1f)), null, 12);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5Var3 = (ob5) objM6051Q;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7970n);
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
            qz0.m9034a(ob8.m7967k(ob8.m7979w(uz0.f36301a.m10834b(lb5Var, fv7.f10109n), 1), 1.7f * f).mo6714D(ob5Var3), k93Var2, 0);
            vv6.m11118d(hr3.m4698b((ae2) ud2.f35481w.getValue(), k93Var2, 0), null, ob8.m7960d(lb5Var, 1.0f), null, null, 0.0f, null, k93Var, 440, 120);
            k93Var2 = k93Var;
            n20.m7408b(0.36f * f, i3 & 14, 0, k93Var2, jo7.m5783F(lb5Var, 0.34f * f, 0.54f * f), str2);
            k93Var2.m6090p(true);
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new q10((byte) 0, f, i, ob5Var2, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
    /* JADX INFO: renamed from: o */
    public static final void m3826o(w00 w00Var, k93 k93Var, int i) {
        byte b;
        String str;
        boolean z;
        String str2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(892736051);
        int i2 = i | ((i & 8) == 0 ? k93Var2.m6070f(w00Var) : k93Var2.m6074h(w00Var) ? 4 : 2);
        if (k93Var2.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5 ob5VarM7962f = ob8.m7962f(lb5.f19503i, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var2, 6);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z2 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            re9 re9Var = w00Var.f37889d;
            String strM2880a = null;
            n20.m7408b(42.0f, 48, 4, k93Var2, null, re9Var != null ? re9Var.f30387e : null);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(6.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            if (re9Var != null && (str2 = re9Var.f30383a) != null) {
                if (nl8.m7654p0(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    strM2880a = str2;
                } else if (re9Var != null) {
                    strM2880a = str;
                }
            } else if (re9Var != null && (str = re9Var.f30385c) != null && !nl8.m7654p0(str)) {
                strM2880a = str;
            }
            if (strM2880a == null) {
                k93Var2.m6065c0(1689904304);
                z = false;
                strM2880a = ec4.m2880a((dl8) gj8.f11286r.getValue(), new Object[0], k93Var2);
            } else {
                z = false;
                k93Var2.m6065c0(1689900243);
            }
            k93Var2.m6090p(z);
            String str3 = strM2880a;
            long j = n20.f23136c;
            pw8.m8565b(str3, null, j, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24576, 0, 261994);
            if (nl8.m7654p0(w00Var.f37887b)) {
                k93Var.m6065c0(847739997);
                b = 0;
                pw8.m8565b(ec4.m2880a((dl8) bk8.f2830M0.getValue(), new Object[0], k93Var), null, j, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24576, 0, 261994);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var.m6065c0(847601179);
                pw8.m8565b(w00Var.f37887b, null, bc1.f2451e, qu4.m8959o(15), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
                b = 0;
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            b = 0;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new n10(w00Var, i, b);
        }
    }

    /* JADX INFO: renamed from: p */
    public static final long m3827p(long j, CharSequence charSequence) {
        int i = dx8.f6869c;
        int iCharCount = (int) (j >> 32);
        int iCharCount2 = (int) (4294967295L & j);
        int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(charSequence, iCharCount) : 10;
        int iCodePointAt = iCharCount2 < charSequence.length() ? Character.codePointAt(charSequence, iCharCount2) : 10;
        if (m3803M(iCodePointBefore) && (m3802L(iCodePointAt) || m3801K(iCodePointAt))) {
            do {
                iCharCount -= Character.charCount(iCodePointBefore);
                if (iCharCount == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            } while (m3803M(iCodePointBefore));
            return qr4.m8900c(iCharCount, iCharCount2);
        }
        if (!m3803M(iCodePointAt)) {
            return j;
        }
        if (!m3802L(iCodePointBefore) && !m3801K(iCodePointBefore)) {
            return j;
        }
        do {
            iCharCount2 += Character.charCount(iCodePointAt);
            if (iCharCount2 == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
        } while (m3803M(iCodePointAt));
        return qr4.m8900c(iCharCount, iCharCount2);
    }

    /* JADX INFO: renamed from: q */
    public static WebResourceResponse m3828q() {
        Map mapSingletonMap = Collections.singletonMap("Cache-Control", "no-store");
        mapSingletonMap.getClass();
        return new WebResourceResponse("text/plain", "UTF-8", 403, "Blocked", mapSingletonMap, new ByteArrayInputStream(new byte[0]));
    }

    /* JADX INFO: renamed from: r */
    public static final void m3829r(l41 l41Var, Throwable th) {
        l41Var.getClass();
        if (th != null) {
            l41Var.m6528a(th);
            return;
        }
        C0557p c0557p = new C0557p(1, l41Var, l41.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 22);
        nf1 nf1Var = f10216a;
        try {
            jo7.m5788K(iz1.m5335C(new a24(c0557p)), dc9.f5870a);
        } catch (Throwable th2) {
            C0863x8.m11979z(nf1Var, th2);
            throw null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static final ef5 m3830s(ex2 ex2Var, Object obj, k93 k93Var, int i) {
        return m3831t(ex2Var, obj, ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var, (i & 14) | (((i >> 3) & 8) << 3) | (i & 112) | (i & 7168) | (i & 57344));
    }

    /* JADX INFO: renamed from: t */
    public static final ef5 m3831t(ex2 ex2Var, Object obj, qn4 qn4Var, k93 k93Var, int i) {
        en4 en4Var = en4.f8026l;
        tn2 tn2Var = tn2.f34412i;
        Object[] objArr = {ex2Var, qn4Var, en4Var, tn2Var};
        boolean zM6074h = k93Var.m6074h(qn4Var) | ((((i & 7168) ^ 3072) > 2048 && k93Var.m6066d(en4Var.ordinal())) || (i & 3072) == 2048) | k93Var.m6074h(tn2Var) | k93Var.m6074h(ex2Var);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6074h || objM6051Q == ti1.f33974a) {
            objM6051Q = new x42(qn4Var, ex2Var, null, (byte) 4);
            k93Var.m6083l0(objM6051Q);
        }
        return vz4.m11210x(obj, objArr, (m83) objM6051Q, k93Var);
    }

    /* JADX INFO: renamed from: u */
    public static final ef5 m3832u(kg8 kg8Var, k93 k93Var, int i) {
        int i2 = i & 14;
        int i3 = i << 3;
        return m3831t(kg8Var, kg8Var.getValue(), ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var, i2 | (i3 & 7168) | (i3 & 57344));
    }

    /* JADX INFO: renamed from: v */
    public static long m3833v(int i, xl9 xl9Var) {
        int i2 = gu1.f11808a[xl9Var.ordinal()];
        int i3 = -1;
        if (i2 != -1) {
            i3 = 1;
            if (i2 == 1) {
                i3 = 0;
            } else if (i2 != 2) {
                fr2.m3615n();
                return 0L;
            }
        }
        return (((long) i) << 32) | (((long) i3) & 4294967295L);
    }

    /* JADX INFO: renamed from: w */
    public static final pr3 m3834w() {
        pr3 pr3Var = f10231p;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.Album", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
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
        vk1VarM7216d.m11052F(12.0f, 7.5f);
        vk1VarM7216d.m11066y(-2.49f, 0.0f, -4.5f, 2.01f, -4.5f, 4.5f);
        vk1VarM7216d.m11056J(2.01f, 4.5f, 4.5f, 4.5f);
        vk1VarM7216d.m11056J(4.5f, -2.01f, 4.5f, -4.5f);
        vk1VarM7216d.m11056J(-2.01f, -4.5f, -4.5f, -4.5f);
        vk1VarM7216d.m11064w();
        vk1VarM7216d.m11052F(12.0f, 13.0f);
        vk1VarM7216d.m11066y(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        vk1VarM7216d.m11056J(0.45f, -1.0f, 1.0f, -1.0f);
        vk1VarM7216d.m11056J(1.0f, 0.45f, 1.0f, 1.0f);
        vk1VarM7216d.m11056J(-0.45f, 1.0f, -1.0f, 1.0f);
        vk1VarM7216d.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f10231p = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: x */
    public static final r43 m3835x(z43 z43Var) {
        z43Var.getClass();
        Map map = z43Var.f42838a;
        Collection collectionValues = map.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((List) it.next()).isEmpty()) {
                    return r43.f29967k;
                }
            }
        }
        if (z43Var.f42842e != null) {
            return r43.f29968l;
        }
        return (!map.containsKey(1) || map.size() < z43Var.f42840c) ? r43.f29965i : r43.f29966j;
    }

    /* JADX INFO: renamed from: y */
    public static final int m3836y(fd5 fd5Var, long j, zj9 zj9Var) {
        float fMo12297g = zj9Var != null ? zj9Var.mo12297g() : 0.0f;
        int i = (int) (4294967295L & j);
        int iM3457e = fd5Var.m3457e(Float.intBitsToFloat(i));
        if (Float.intBitsToFloat(i) < fd5Var.m3458f(iM3457e) - fMo12297g || Float.intBitsToFloat(i) > fd5Var.m3454b(iM3457e) + fMo12297g) {
            return -1;
        }
        int i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) < (-fMo12297g) || Float.intBitsToFloat(i2) > fd5Var.f9234d + fMo12297g) {
            return -1;
        }
        return iM3457e;
    }

    /* JADX INFO: renamed from: z */
    public static final a74 m3837z(a74 a74Var) {
        a74Var.getClass();
        return a74Var.mo24e().mo3925c() ? a74Var : new so5(a74Var);
    }
}
