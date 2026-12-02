package p000;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import com.skiy.lane.R;
import java.lang.reflect.Method;
import java.nio.charset.CharsetEncoder;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jo7 {

    /* JADX INFO: renamed from: a */
    public static final jl9 f16527a = new jl9("RESUME_TOKEN", (byte) 23);

    /* JADX INFO: renamed from: b */
    public static final bh1 f16528b = new bh1(1019197131, false, new dh1((byte) 22));

    /* JADX INFO: renamed from: c */
    public static final bh1 f16529c = new bh1(-513691936, false, new mh1((byte) 3));

    /* JADX INFO: renamed from: d */
    public static final bh1 f16530d = new bh1(436957947, false, new nh1((byte) 29));

    /* JADX INFO: renamed from: e */
    public static final bh1 f16531e = new bh1(1634821221, false, new ph1((byte) 0));

    /* JADX INFO: renamed from: f */
    public static final bh1 f16532f = new bh1(148108645, false, new ph1((byte) 1));

    /* JADX INFO: renamed from: g */
    public static final bh1 f16533g = new bh1(1305640935, false, new ph1((byte) 2));

    /* JADX INFO: renamed from: h */
    public static final bh1 f16534h = new bh1(1631577772, false, new lh1((byte) 18));

    /* JADX INFO: renamed from: i */
    public static final bh1 f16535i = new bh1(-2084623379, false, new lh1((byte) 19));

    /* JADX INFO: renamed from: j */
    public static final jl9 f16536j = new jl9("UNDEFINED", (byte) 23);

    /* JADX INFO: renamed from: k */
    public static final jl9 f16537k = new jl9("REUSABLE_CLAIMED", (byte) 23);

    /* JADX INFO: renamed from: l */
    public static final C0826w8 f16538l;

    /* JADX INFO: renamed from: m */
    public static final C0826w8 f16539m;

    /* JADX INFO: renamed from: n */
    public static final gs7 f16540n;

    /* JADX INFO: renamed from: o */
    public static final gs7 f16541o;

    /* JADX INFO: renamed from: p */
    public static final a78 f16542p;

    /* JADX INFO: renamed from: q */
    public static final Object f16543q;

    /* JADX INFO: renamed from: r */
    public static volatile ri0 f16544r = null;

    /* JADX INFO: renamed from: s */
    public static pr3 f16545s = null;

    /* JADX INFO: renamed from: t */
    public static boolean f16546t = false;

    /* JADX INFO: renamed from: u */
    public static Method f16547u;

    static {
        Boolean bool = Boolean.FALSE;
        f16538l = new C0826w8(bool);
        f16539m = new C0826w8(bool);
        f16540n = new gs7(1, 2, (byte) 2);
        f16541o = new gs7(2, 3, (byte) 3);
        f16542p = new a78((byte) 15);
        f16543q = new Object();
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m5778A(Context context) {
        NotificationChannel notificationChannel;
        context.getClass();
        if (Build.VERSION.SDK_INT >= 33 && r00.m9091i(context, "android.permission.POST_NOTIFICATIONS") != 0) {
            return false;
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        return notificationManager.areNotificationsEnabled() && ((notificationChannel = notificationManager.getNotificationChannel("lane_notifications")) == null || notificationChannel.getImportance() != 0);
    }

    /* JADX INFO: renamed from: B */
    public static final long m5779B(long j, long j2, float f) {
        lr5 lr5Var = sc1.f32100x;
        long jM1004b = bc1.m1004b(j, lr5Var);
        long jM1004b2 = bc1.m1004b(j2, lr5Var);
        float fM1006d = bc1.m1006d(jM1004b);
        float fM1010h = bc1.m1010h(jM1004b);
        float fM1009g = bc1.m1009g(jM1004b);
        float fM1007e = bc1.m1007e(jM1004b);
        float fM1006d2 = bc1.m1006d(jM1004b2);
        float fM1010h2 = bc1.m1010h(jM1004b2);
        float fM1009g2 = bc1.m1009g(jM1004b2);
        float fM1007e2 = bc1.m1007e(jM1004b2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return bc1.m1004b(m5804k(i15.m4843m(fM1010h, fM1010h2, f), i15.m4843m(fM1009g, fM1009g2, f), i15.m4843m(fM1007e, fM1007e2, f), i15.m4843m(fM1006d, fM1006d2, f), lr5Var), bc1.m1008f(j2));
    }

    /* JADX INFO: renamed from: C */
    public static final float m5780C(long j) {
        qc1 qc1VarM1008f = bc1.m1008f(j);
        if (!ds7.m2506y(qc1VarM1008f.f28593b, 12884901888L)) {
            ry3.m9449a("The specified color must be encoded in an RGB color space. The supplied color space is ".concat(ds7.m2478T(qc1VarM1008f.f28593b)));
        }
        er7 er7Var = ((ir7) qc1VarM1008f).f15076p;
        double dMo954b = er7Var.mo954b(bc1.m1010h(j));
        float fMo954b = (float) ((er7Var.mo954b(bc1.m1007e(j)) * 0.0722d) + (er7Var.mo954b(bc1.m1009g(j)) * 0.7152d) + (dMo954b * 0.2126d));
        if (fMo954b < 0.0f) {
            fMo954b = 0.0f;
        }
        if (fMo954b > 1.0f) {
            return 1.0f;
        }
        return fMo954b;
    }

    /* JADX INFO: renamed from: D */
    public static final String m5781D(long j) {
        Object oq7Var;
        try {
            a04 a04Var = a04.f11k;
            a04 a04VarM13112r = C0958zt.m13112r(j);
            dz8.Companion.getClass();
            bs4 bs4VarM5841a = vz4.m11174M(a04VarM13112r, dz8.f6955b).m5841a();
            LocalDate localDate = bs4VarM5841a.f3198i;
            oq7Var = nl8.m7659u0(2, String.valueOf(localDate.getDayOfMonth())) + "." + nl8.m7659u0(2, String.valueOf(bs4VarM5841a.m1316a().ordinal() + 1)) + "." + nl8.m7659u0(4, String.valueOf(localDate.getYear()));
        } catch (Throwable th) {
            oq7Var = new oq7(th);
        }
        if (oq7Var instanceof oq7) {
            oq7Var = null;
        }
        return (String) oq7Var;
    }

    /* JADX INFO: renamed from: E */
    public static final ob5 m5782E(ob5 ob5Var, y73 y73Var) {
        return ob5Var.mo6714D(new zq5(y73Var, true));
    }

    /* JADX INFO: renamed from: F */
    public static final ob5 m5783F(ob5 ob5Var, float f, float f2) {
        return ob5Var.mo6714D(new oq5(f, f2));
    }

    /* JADX INFO: renamed from: G */
    public static ob5 m5784G(ob5 ob5Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return m5783F(ob5Var, f, f2);
    }

    /* JADX INFO: renamed from: H */
    public static final int m5785H(dg4 dg4Var, bv5 bv5Var) {
        return (int) (bv5Var == bv5.f3294i ? dg4Var.f6129w & 4294967295L : dg4Var.f6129w >> 32);
    }

    /* JADX INFO: renamed from: I */
    public static an1 m5786I(String str) throws ri0 {
        str.getClass();
        if (nl8.m7654p0(str)) {
            return an1.f1089n;
        }
        we3 we3Var = (we3) xb1.m12067r0(C0823w5.m11342E(str));
        String str2 = we3Var.f38610a;
        List list = we3Var.f38611b;
        int iM7651m0 = nl8.m7651m0(str2, '/', 0, 6);
        if (iM7651m0 == -1) {
            if (z14.m12812k(nl8.m7639L0(str2).toString(), "*")) {
                return an1.f1089n;
            }
            throw new ri0(str);
        }
        String string = nl8.m7639L0(nl8.m7637J0(iM7651m0, str2)).toString();
        if (string.length() == 0) {
            throw new ri0(str);
        }
        String string2 = nl8.m7639L0(str2.substring(iM7651m0 + 1)).toString();
        if (nl8.m7642d0(string, ' ') || nl8.m7642d0(string2, ' ')) {
            throw new ri0(str);
        }
        if (string2.length() == 0 || nl8.m7642d0(string2, '/')) {
            throw new ri0(str);
        }
        return new an1(string, string2, list);
    }

    /* JADX INFO: renamed from: J */
    public static final cy3 m5787J(String str, k93 k93Var, int i) {
        Object objM6051Q = k93Var.m6051Q();
        if (objM6051Q == ti1.f33974a) {
            objM6051Q = new cy3();
            k93Var.m6083l0(objM6051Q);
        }
        cy3 cy3Var = (cy3) objM6051Q;
        cy3Var.m2163a(0, k93Var);
        return cy3Var;
    }

    /* JADX INFO: renamed from: K */
    public static final void m5788K(nn1 nn1Var, Object obj) throws i92 {
        if (!(nn1Var instanceof j92)) {
            nn1Var.mo913k(obj);
            return;
        }
        j92 j92Var = (j92) nn1Var;
        so1 so1Var = j92Var.f15914l;
        pn1 pn1Var = j92Var.f15915m;
        Throwable thM9410a = rq7.m9410a(obj);
        Object of1Var = thM9410a == null ? obj : new of1(thM9410a, false);
        if (m5790M(so1Var, pn1Var.mo914q())) {
            j92Var.f15916n = of1Var;
            j92Var.f19413k = 1;
            m5789L(so1Var, pn1Var.mo914q(), j92Var);
            return;
        }
        gr2 gr2VarM13153a = zx8.m13153a();
        if (gr2VarM13153a.f11674k >= 4294967296L) {
            j92Var.f15916n = of1Var;
            j92Var.f19413k = 1;
            gr2VarM13153a.m4260d0(j92Var);
            return;
        }
        gr2VarM13153a.m4261e0(true);
        try {
            p34 p34Var = (p34) pn1Var.mo914q().mo89O(ko3.f18367w);
            if (p34Var == null || p34Var.mo892g()) {
                Object obj2 = j92Var.f15917o;
                qo1 qo1VarMo914q = pn1Var.mo914q();
                Object objM11781R = x11.m11781R(qo1VarMo914q, obj2);
                wb9 wb9VarM11846O = objM11781R != x11.f39568q ? C0860x5.m11846O(pn1Var, qo1VarMo914q, objM11781R) : null;
                try {
                    pn1Var.mo913k(obj);
                    if (wb9VarM11846O == null || wb9VarM11846O.m11454u0()) {
                        x11.m11773J(qo1VarMo914q, objM11781R);
                    }
                } catch (Throwable th) {
                    if (wb9VarM11846O == null || wb9VarM11846O.m11454u0()) {
                        x11.m11773J(qo1VarMo914q, objM11781R);
                    }
                    throw th;
                }
            } else {
                j92Var.mo913k(yy4.m12758l(p34Var.mo907w()));
            }
            while (gr2VarM13153a.m4263g0()) {
            }
        } catch (Throwable th2) {
            try {
                j92Var.m6673h(th2);
            } finally {
                gr2VarM13153a.m4259c0(true);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public static final void m5789L(so1 so1Var, qo1 qo1Var, Runnable runnable) throws i92 {
        try {
            so1Var.mo840Y(qo1Var, runnable);
        } catch (Throwable th) {
            throw new i92(th, so1Var, qo1Var);
        }
    }

    /* JADX INFO: renamed from: M */
    public static final boolean m5790M(so1 so1Var, qo1 qo1Var) throws i92 {
        try {
            return so1Var.mo841a0(qo1Var);
        } catch (Throwable th) {
            throw new i92(th, so1Var, qo1Var);
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m5791N(EditorInfo editorInfo, CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            AbstractC0783v2.m10935i(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i >= 30) {
            AbstractC0783v2.m10935i(editorInfo, charSequence);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        if (i2 <= i3) {
            i3 = i2;
            i2 = i3;
        }
        int length = charSequence.length();
        if (i3 < 0 || i2 > length) {
            m5792O(editorInfo, null, 0, 0);
            return;
        }
        int i4 = editorInfo.inputType & 4095;
        if (i4 == 129 || i4 == 225 || i4 == 18) {
            m5792O(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            m5792O(editorInfo, charSequence, i3, i2);
            return;
        }
        int i5 = i2 - i3;
        int i6 = i5 > 1024 ? 0 : i5;
        int i7 = 2048 - i6;
        int iMin = Math.min(charSequence.length() - i2, i7 - Math.min(i3, (int) (((double) i7) * 0.8d)));
        int iMin2 = Math.min(i3, i7 - iMin);
        int i8 = i3 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i8))) {
            i8++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i2 + iMin) - 1))) {
            iMin--;
        }
        int i9 = iMin2 + i6;
        m5792O(editorInfo, i6 != i5 ? TextUtils.concat(charSequence.subSequence(i8, i8 + iMin2), charSequence.subSequence(i2, iMin + i2)) : charSequence.subSequence(i8, i9 + iMin + i8), iMin2, i9);
    }

    /* JADX INFO: renamed from: O */
    public static void m5792O(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    /* JADX INFO: renamed from: P */
    public static final int m5793P(long j) {
        float[] fArr = sc1.f32077a;
        return (int) (bc1.m1004b(j, sc1.f32081e) >>> 32);
    }

    /* JADX INFO: renamed from: a */
    public static final void m5794a(C0421lb c0421lb, long j, ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        c0421lb.getClass();
        k93Var2.m6067d0(-216310557);
        int i2 = i | (k93Var2.m6070f(c0421lb) ? 4 : 2) | (k93Var2.m6068e(j) ? 32 : 16) | (k93Var2.m6070f(ob5Var) ? 256 : 128);
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            long j2 = bc1.f2451e;
            long jM5779B = m5779B(j2, j, 0.22f);
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(ob5Var, 1.0f), 0.0f, 32.0f, 0.0f, 12.0f, 5);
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
            String strM2880a = ec4.m2880a((dl8) kk8.f18159Q0.getValue(), new Object[0], k93Var2);
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(17);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new C0856x1((byte) 15);
                k93Var2.m6083l0(objM6051Q);
            }
            lb5 lb5Var = lb5.f19503i;
            pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q), j2, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
            k93Var2 = k93Var;
            C0863x8.m11953b(ov6.m8180h(lb5Var, 20.0f, k93Var2, lb5Var, 1.0f), null, e72.m2831y(-1464420945, new C0012ab(c0421lb, jM5779B, (byte) 0), k93Var2), k93Var2, 3078, 6);
            String str = c0421lb.f19477c;
            if (str == null) {
                k93Var2.m6065c0(849719991);
                k93Var2.m6090p(false);
            } else {
                tc5.m10179v(k93Var2, 849719992, lb5Var, 12.0f, k93Var2);
                m5795b(384, jM5779B, k93Var2, ob8.m7962f(lb5Var, 1.0f), xb1.m12066q0(r00.m9055G(new String[]{c0421lb.f19476b, str}), " ", null, null, null, 62));
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0052bb(c0421lb, j, ob5Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5795b(int i, long j, k93 k93Var, ob5 ob5Var, String str) {
        k93Var.m6067d0(1090858482);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6068e(j) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            C0863x8.m11953b(ob5Var, fv7.f10110o, e72.m2831y(-755989796, new C0088cb(e42Var, str, q03VarM1997D, j, zw8.m13149a(gp4.m4226E(2, 6, 0, k93Var), str, new lx8(0L, qu4.m8959o(18), p13.f26603o, null, q03VarM1997D, 0L, null, null, 0, 0, qu4.m8959o(24), null, 16646105), 0L, null, null, 996), (byte) 0), k93Var), k93Var, 3126, 4);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0052bb(str, j, ob5Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5796c(fu0 fu0Var, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        final fu0 fu0Var2;
        fu0Var.getClass();
        k93Var.m6067d0(-747077707);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6066d(fu0Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            final long jM5809p = m5809p(fu0Var);
            final long jM1005c = bc1.m1005c(0.5f, jM5809p);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7971o = ob8.m7971o(lb5Var, 18.0f, 16.0f);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new op0((byte) 13);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5VarM7971o, (y73) objM6051Q);
            boolean zM6068e = ((i3 & 14) == 4) | k93Var.m6068e(jM5809p) | k93Var.m6068e(jM1005c);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6068e || objM6051Q2 == c0769up) {
                fu0Var2 = fu0Var;
                y73 y73Var = new y73() { // from class: gu0
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj) {
                        md2 md2Var = (md2) obj;
                        md2Var.getClass();
                        char c = ' ';
                        long j = 4294967295L;
                        float fMin = Math.min(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * 0.14f, Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * 0.16f);
                        float f = fMin / 2.0f;
                        float fIntBitsToFloat = (Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * 0.9f) - f;
                        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - fMin) / 4.0f;
                        int i4 = 0;
                        while (i4 < 5) {
                            float f2 = i4;
                            float f3 = (f2 * fIntBitsToFloat2) + f;
                            char c2 = c;
                            long j2 = j;
                            md2.m7139F0(md2Var, i4 <= fu0Var2.ordinal() ? jM5809p : jM1005c, (((long) Float.floatToRawIntBits(f3)) << c2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2), (((long) Float.floatToRawIntBits(f3)) << c2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat - ((((f2 * 0.125f) + 0.31f) * Float.intBitsToFloat((int) (md2Var.mo7155h() & j))) - fMin))) & j2), fMin, 1, 480);
                            i4++;
                            c = c2;
                            j = j2;
                        }
                        return dc9.f5870a;
                    }
                };
                k93Var.m6083l0(y73Var);
                objM6051Q2 = y73Var;
            } else {
                fu0Var2 = fu0Var;
            }
            z14.m12803a(ob5VarM2743a, (y73) objM6051Q2, k93Var, 0);
            ob5Var = lb5Var;
        } else {
            fu0Var2 = fu0Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(fu0Var2, ob5Var, i, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m5797d(fu0 fu0Var, ob5 ob5Var, boolean z, k93 k93Var, int i) {
        ob5 ob5Var2;
        boolean z2;
        k93 k93Var2 = k93Var;
        fu0Var.getClass();
        k93Var2.m6067d0(843807219);
        int i2 = i | (k93Var2.m6066d(fu0Var.ordinal()) ? 4 : 2) | 432;
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            long jM5809p = m5809p(fu0Var);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(6.0f, true, new fr2((byte) 3)), fv7.f10119x, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, lb5Var);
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
            k93Var2.m6065c0(1038688808);
            pw8.m8565b("SIGNAL", null, m5801h(4287466893L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 24966, 48, 259946);
            k93Var.m6090p(false);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(5.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, lb5Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            m5796c(fu0Var, null, k93Var, i2 & 14);
            pw8.m8565b(fu0Var.name(), null, jM5809p, qu4.m8959o(13), null, p13.f26604p, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 1597440, 48, 259882);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            z2 = true;
            ob5Var2 = lb5Var;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
            z2 = z;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9(fu0Var, ob5Var2, z2, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0160  */
    /* JADX WARN: Code duplicated, block: B:103:0x0164  */
    /* JADX WARN: Code duplicated, block: B:104:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x016c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0174  */
    /* JADX WARN: Code duplicated, block: B:110:0x0179  */
    /* JADX WARN: Code duplicated, block: B:111:0x017b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0181  */
    /* JADX WARN: Code duplicated, block: B:114:0x018a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0197  */
    /* JADX WARN: Code duplicated, block: B:121:0x019d  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x0105  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0117  */
    /* JADX WARN: Code duplicated, block: B:84:0x011d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0120  */
    /* JADX WARN: Code duplicated, block: B:87:0x0126  */
    /* JADX WARN: Code duplicated, block: B:88:0x0130  */
    /* JADX WARN: Code duplicated, block: B:92:0x0146  */
    /* JADX WARN: Code duplicated, block: B:95:0x014c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x015b  */
    /* JADX INFO: renamed from: e */
    public static final long m5798e(float f, float f2, float f3, float f4, qc1 qc1Var) {
        int i;
        int i2;
        short s;
        float fMo5251b;
        float fMo5250a;
        int iFloatToRawIntBits;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        short s2;
        int i9;
        float fMo5251b2;
        float fMo5250a2;
        int iFloatToRawIntBits2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        short s3;
        int i16;
        float f5;
        if (qc1Var.mo5252c()) {
            float f6 = f4 < 0.0f ? 0.0f : f4;
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            int i17 = ((int) ((f6 * 255.0f) + 0.5f)) << 24;
            float f7 = f < 0.0f ? 0.0f : f;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i18 = i17 | (((int) ((f7 * 255.0f) + 0.5f)) << 16);
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i19 = i18 | (((int) ((f8 * 255.0f) + 0.5f)) << 8);
            f5 = f3 >= 0.0f ? f3 : 0.0f;
            long j = ((long) (i19 | ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i20 = bc1.f2456j;
            return j;
        }
        int i21 = qc1Var.f28594c;
        if (i21 == -1) {
            ry3.m9449a("Unknown color space, please use a color space in ColorSpaces");
        }
        int i22 = 0;
        float fMo5251b3 = qc1Var.mo5251b(0);
        float fMo5250a3 = qc1Var.mo5250a(0);
        if (f >= fMo5251b3) {
            fMo5251b3 = f;
        }
        if (fMo5251b3 <= fMo5250a3) {
            fMo5250a3 = fMo5251b3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fMo5250a3);
        int i23 = iFloatToRawIntBits3 >>> 31;
        int i24 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i25 = iFloatToRawIntBits3 & 8388607;
        if (i24 == 255) {
            i2 = i25 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i24 - 112;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else {
                if (i > 0) {
                    int i26 = i25 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        s = (short) ((((i << 10) | i26) + 1) | (i23 << 15));
                    } else {
                        i2 = i26;
                    }
                    fMo5251b = qc1Var.mo5251b(1);
                    fMo5250a = qc1Var.mo5250a(1);
                    if (f2 >= fMo5251b) {
                        fMo5251b = f2;
                    }
                    if (fMo5251b <= fMo5250a) {
                        fMo5250a = fMo5251b;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fMo5250a);
                    i3 = iFloatToRawIntBits >>> 31;
                    i4 = (iFloatToRawIntBits >>> 23) & 255;
                    i5 = iFloatToRawIntBits & 8388607;
                    if (i4 == 255) {
                        if (i5 != 0) {
                            i8 = 512;
                        } else {
                            i8 = 0;
                        }
                        i6 = 31;
                    } else {
                        i6 = i4 - 112;
                        if (i6 >= 31) {
                            i8 = 0;
                            i6 = 49;
                        } else {
                            if (i6 <= 0) {
                                i7 = i5 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                                } else {
                                    i8 = i7;
                                }
                                fMo5251b2 = qc1Var.mo5251b(2);
                                fMo5250a2 = qc1Var.mo5250a(2);
                                if (f3 >= fMo5251b2) {
                                    fMo5251b2 = f3;
                                }
                                if (fMo5251b2 <= fMo5250a2) {
                                    fMo5250a2 = fMo5251b2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo5250a2);
                                i10 = iFloatToRawIntBits2 >>> 31;
                                i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i12 = 8388607 & iFloatToRawIntBits2;
                                if (i11 == 255) {
                                    i15 = i12 != 0 ? 512 : 0;
                                    i22 = 31;
                                } else {
                                    i13 = i11 - 112;
                                    if (i13 >= 31) {
                                        i15 = 0;
                                        i22 = 49;
                                    } else {
                                        if (i13 <= 0) {
                                            i14 = i12 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                                            } else {
                                                i15 = i14;
                                                i22 = i13;
                                            }
                                            f5 = f4 >= 0.0f ? f4 : 0.0f;
                                            long j2 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                                            int i27 = bc1.f2456j;
                                            return j2;
                                        }
                                        if (i13 >= -10) {
                                            i16 = (i12 | 8388608) >> (1 - i13);
                                            if ((i16 & 4096) != 0) {
                                                i16 += 8192;
                                            }
                                            i15 = i16 >> 13;
                                        } else {
                                            i15 = 0;
                                        }
                                    }
                                }
                                s3 = (short) ((i10 << 15) | (i22 << 10) | i15);
                                if (f4 >= 0.0f) {
                                }
                                long j3 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                                int i28 = bc1.f2456j;
                                return j3;
                            }
                            if (i6 >= -10) {
                                i9 = (i5 | 8388608) >> (1 - i6);
                                if ((i9 & 4096) != 0) {
                                    i9 += 8192;
                                }
                                i8 = i9 >> 13;
                                i6 = 0;
                            } else {
                                i8 = 0;
                                i6 = 0;
                            }
                        }
                    }
                    s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
                    fMo5251b2 = qc1Var.mo5251b(2);
                    fMo5250a2 = qc1Var.mo5250a(2);
                    if (f3 >= fMo5251b2) {
                        fMo5251b2 = f3;
                    }
                    if (fMo5251b2 <= fMo5250a2) {
                        fMo5250a2 = fMo5251b2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo5250a2);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i15 = i12 != 0 ? 512 : 0;
                        i22 = 31;
                    } else {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            i15 = 0;
                            i22 = 49;
                        } else {
                            if (i13 <= 0) {
                                i14 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                                } else {
                                    i15 = i14;
                                    i22 = i13;
                                }
                                if (f4 >= 0.0f) {
                                }
                                long j4 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                                int i29 = bc1.f2456j;
                                return j4;
                            }
                            if (i13 >= -10) {
                                i16 = (i12 | 8388608) >> (1 - i13);
                                if ((i16 & 4096) != 0) {
                                    i16 += 8192;
                                }
                                i15 = i16 >> 13;
                            } else {
                                i15 = 0;
                            }
                        }
                    }
                    s3 = (short) ((i10 << 15) | (i22 << 10) | i15);
                    if (f4 >= 0.0f) {
                    }
                    long j5 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                    int i210 = bc1.f2456j;
                    return j5;
                }
                if (i >= -10) {
                    int i30 = (i25 | 8388608) >> (1 - i);
                    if ((i30 & 4096) != 0) {
                        i30 += 8192;
                    }
                    i2 = i30 >> 13;
                    i = 0;
                } else {
                    i2 = 0;
                    i = 0;
                }
            }
        }
        s = (short) ((i23 << 15) | (i << 10) | i2);
        fMo5251b = qc1Var.mo5251b(1);
        fMo5250a = qc1Var.mo5250a(1);
        if (f2 >= fMo5251b) {
            fMo5251b = f2;
        }
        if (fMo5251b <= fMo5250a) {
            fMo5250a = fMo5251b;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fMo5250a);
        i3 = iFloatToRawIntBits >>> 31;
        i4 = (iFloatToRawIntBits >>> 23) & 255;
        i5 = iFloatToRawIntBits & 8388607;
        if (i4 == 255) {
            if (i5 != 0) {
                i8 = 512;
            } else {
                i8 = 0;
            }
            i6 = 31;
        } else {
            i6 = i4 - 112;
            if (i6 >= 31) {
                i8 = 0;
                i6 = 49;
            } else {
                if (i6 <= 0) {
                    i7 = i5 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                    } else {
                        i8 = i7;
                    }
                    fMo5251b2 = qc1Var.mo5251b(2);
                    fMo5250a2 = qc1Var.mo5250a(2);
                    if (f3 >= fMo5251b2) {
                        fMo5251b2 = f3;
                    }
                    if (fMo5251b2 <= fMo5250a2) {
                        fMo5250a2 = fMo5251b2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo5250a2);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i15 = i12 != 0 ? 512 : 0;
                        i22 = 31;
                    } else {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            i15 = 0;
                            i22 = 49;
                        } else {
                            if (i13 <= 0) {
                                i14 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                                } else {
                                    i15 = i14;
                                    i22 = i13;
                                }
                                if (f4 >= 0.0f) {
                                }
                                long j6 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                                int i211 = bc1.f2456j;
                                return j6;
                            }
                            if (i13 >= -10) {
                                i16 = (i12 | 8388608) >> (1 - i13);
                                if ((i16 & 4096) != 0) {
                                    i16 += 8192;
                                }
                                i15 = i16 >> 13;
                            } else {
                                i15 = 0;
                            }
                        }
                    }
                    s3 = (short) ((i10 << 15) | (i22 << 10) | i15);
                    if (f4 >= 0.0f) {
                    }
                    long j7 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                    int i212 = bc1.f2456j;
                    return j7;
                }
                if (i6 >= -10) {
                    i9 = (i5 | 8388608) >> (1 - i6);
                    if ((i9 & 4096) != 0) {
                        i9 += 8192;
                    }
                    i8 = i9 >> 13;
                    i6 = 0;
                } else {
                    i8 = 0;
                    i6 = 0;
                }
            }
        }
        s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
        fMo5251b2 = qc1Var.mo5251b(2);
        fMo5250a2 = qc1Var.mo5250a(2);
        if (f3 >= fMo5251b2) {
            fMo5251b2 = f3;
        }
        if (fMo5251b2 <= fMo5250a2) {
            fMo5250a2 = fMo5251b2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo5250a2);
        i10 = iFloatToRawIntBits2 >>> 31;
        i11 = (iFloatToRawIntBits2 >>> 23) & 255;
        i12 = 8388607 & iFloatToRawIntBits2;
        if (i11 == 255) {
            i15 = i12 != 0 ? 512 : 0;
            i22 = 31;
        } else {
            i13 = i11 - 112;
            if (i13 >= 31) {
                i15 = 0;
                i22 = 49;
            } else {
                if (i13 <= 0) {
                    i14 = i12 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        s3 = (short) ((((i13 << 10) | i14) + 1) | (i10 << 15));
                    } else {
                        i15 = i14;
                        i22 = i13;
                    }
                    if (f4 >= 0.0f) {
                    }
                    long j8 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
                    int i213 = bc1.f2456j;
                    return j8;
                }
                if (i13 >= -10) {
                    i16 = (i12 | 8388608) >> (1 - i13);
                    if ((i16 & 4096) != 0) {
                        i16 += 8192;
                    }
                    i15 = i16 >> 13;
                } else {
                    i15 = 0;
                }
            }
        }
        s3 = (short) ((i10 << 15) | (i22 << 10) | i15);
        if (f4 >= 0.0f) {
        }
        long j9 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) i21) & 63);
        int i214 = bc1.f2456j;
        return j9;
    }

    /* JADX INFO: renamed from: f */
    public static final long m5799f(int i) {
        long j = ((long) i) << 32;
        int i2 = bc1.f2456j;
        return j;
    }

    /* JADX INFO: renamed from: g */
    public static final long m5800g(int i, int i2, int i3, int i4) {
        return m5799f(((i4 & 255) << 24) | ((i & 255) << 16) | ((i2 & 255) << 8) | (i3 & 255));
    }

    /* JADX INFO: renamed from: h */
    public static final long m5801h(long j) {
        long j2 = j << 32;
        int i = bc1.f2456j;
        return j2;
    }

    /* JADX INFO: renamed from: i */
    public static long m5802i(float f, float f2, float f3, float f4, int i) {
        if ((i & 8) != 0) {
            f4 = 1.0f;
        }
        return m5798e(f, f2, f3, f4, sc1.f32081e);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0093  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:33:0x0098  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0103  */
    /* JADX WARN: Code duplicated, block: B:65:0x010d  */
    /* JADX INFO: renamed from: k */
    public static final long m5804k(float f, float f2, float f3, float f4, qc1 qc1Var) {
        int i;
        int i2;
        short s;
        int iFloatToRawIntBits;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        short s2;
        int i9;
        int iFloatToRawIntBits2;
        int i10;
        int i11;
        int i12;
        int i13;
        short s3;
        int i14;
        if (qc1Var.mo5252c()) {
            long j = ((long) ((((((int) ((f4 * 255.0f) + 0.5f)) << 24) | (((int) ((f * 255.0f) + 0.5f)) << 16)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f3) + 0.5f)))) << 32;
            int i15 = bc1.f2456j;
            return j;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f);
        int i16 = iFloatToRawIntBits3 >>> 31;
        int i17 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i18 = iFloatToRawIntBits3 & 8388607;
        int i19 = 49;
        int i20 = 0;
        if (i17 == 255) {
            i2 = i18 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i17 - 112;
            if (i >= 31) {
                i = 49;
                i2 = 0;
            } else {
                if (i > 0) {
                    int i21 = i18 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        s = (short) ((((i << 10) | i21) + 1) | (i16 << 15));
                    } else {
                        i2 = i21;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(f2);
                    i3 = iFloatToRawIntBits >>> 31;
                    i4 = (iFloatToRawIntBits >>> 23) & 255;
                    i5 = iFloatToRawIntBits & 8388607;
                    if (i4 == 255) {
                        if (i5 != 0) {
                            i8 = 512;
                        } else {
                            i8 = 0;
                        }
                        i6 = 31;
                    } else {
                        i6 = i4 - 112;
                        if (i6 >= 31) {
                            i6 = 49;
                            i8 = 0;
                        } else {
                            if (i6 <= 0) {
                                i7 = i5 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                                } else {
                                    i8 = i7;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                                i10 = iFloatToRawIntBits2 >>> 31;
                                i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i12 = 8388607 & iFloatToRawIntBits2;
                                if (i11 == 255) {
                                    i13 = i11 - 112;
                                    if (i13 >= 31) {
                                        if (i13 <= 0) {
                                            i20 = i12 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                s3 = (short) ((((i13 << 10) | i20) + 1) | (i10 << 15));
                                            } else {
                                                i19 = i13;
                                            }
                                        } else if (i13 >= -10) {
                                            i14 = (i12 | 8388608) >> (1 - i13);
                                            if ((i14 & 4096) != 0) {
                                                i14 += 8192;
                                            }
                                            i19 = 0;
                                            i20 = i14 >> 13;
                                        } else {
                                            i19 = 0;
                                        }
                                    }
                                    long jMax = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) qc1Var.f28594c) & 63);
                                    int i22 = bc1.f2456j;
                                    return jMax;
                                }
                                i20 = i12 == 0 ? 0 : 512;
                                i19 = 31;
                                s3 = (short) ((i10 << 15) | (i19 << 10) | i20);
                                long jMax2 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) qc1Var.f28594c) & 63);
                                int i23 = bc1.f2456j;
                                return jMax2;
                            }
                            if (i6 >= -10) {
                                i9 = (i5 | 8388608) >> (1 - i6);
                                if ((i9 & 4096) != 0) {
                                    i9 += 8192;
                                }
                                i8 = i9 >> 13;
                                i6 = 0;
                            } else {
                                i8 = 0;
                                i6 = 0;
                            }
                        }
                    }
                    s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            if (i13 <= 0) {
                                i20 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i20) + 1) | (i10 << 15));
                                } else {
                                    i19 = i13;
                                }
                            } else if (i13 >= -10) {
                                i14 = (i12 | 8388608) >> (1 - i13);
                                if ((i14 & 4096) != 0) {
                                    i14 += 8192;
                                }
                                i19 = 0;
                                i20 = i14 >> 13;
                            } else {
                                i19 = 0;
                            }
                        }
                        long jMax3 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) qc1Var.f28594c) & 63);
                        int i24 = bc1.f2456j;
                        return jMax3;
                    }
                    i20 = i12 == 0 ? 0 : 512;
                    i19 = 31;
                    s3 = (short) ((i10 << 15) | (i19 << 10) | i20);
                    long jMax4 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) qc1Var.f28594c) & 63);
                    int i25 = bc1.f2456j;
                    return jMax4;
                }
                if (i >= -10) {
                    int i26 = (i18 | 8388608) >> (1 - i);
                    if ((i26 & 4096) != 0) {
                        i26 += 8192;
                    }
                    i2 = i26 >> 13;
                    i = 0;
                } else {
                    i2 = 0;
                    i = 0;
                }
            }
        }
        s = (short) ((i16 << 15) | (i << 10) | i2);
        iFloatToRawIntBits = Float.floatToRawIntBits(f2);
        i3 = iFloatToRawIntBits >>> 31;
        i4 = (iFloatToRawIntBits >>> 23) & 255;
        i5 = iFloatToRawIntBits & 8388607;
        if (i4 == 255) {
            if (i5 != 0) {
                i8 = 512;
            } else {
                i8 = 0;
            }
            i6 = 31;
        } else {
            i6 = i4 - 112;
            if (i6 >= 31) {
                i6 = 49;
                i8 = 0;
            } else {
                if (i6 <= 0) {
                    i7 = i5 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        s2 = (short) ((((i6 << 10) | i7) + 1) | (i3 << 15));
                    } else {
                        i8 = i7;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                    i10 = iFloatToRawIntBits2 >>> 31;
                    i11 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i12 = 8388607 & iFloatToRawIntBits2;
                    if (i11 == 255) {
                        i13 = i11 - 112;
                        if (i13 >= 31) {
                            if (i13 <= 0) {
                                i20 = i12 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    s3 = (short) ((((i13 << 10) | i20) + 1) | (i10 << 15));
                                } else {
                                    i19 = i13;
                                }
                            } else if (i13 >= -10) {
                                i14 = (i12 | 8388608) >> (1 - i13);
                                if ((i14 & 4096) != 0) {
                                    i14 += 8192;
                                }
                                i19 = 0;
                                i20 = i14 >> 13;
                            } else {
                                i19 = 0;
                            }
                        }
                        long jMax5 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) qc1Var.f28594c) & 63);
                        int i27 = bc1.f2456j;
                        return jMax5;
                    }
                    i20 = i12 == 0 ? 0 : 512;
                    i19 = 31;
                    s3 = (short) ((i10 << 15) | (i19 << 10) | i20);
                    long jMax6 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) qc1Var.f28594c) & 63);
                    int i28 = bc1.f2456j;
                    return jMax6;
                }
                if (i6 >= -10) {
                    i9 = (i5 | 8388608) >> (1 - i6);
                    if ((i9 & 4096) != 0) {
                        i9 += 8192;
                    }
                    i8 = i9 >> 13;
                    i6 = 0;
                } else {
                    i8 = 0;
                    i6 = 0;
                }
            }
        }
        s2 = (short) ((i3 << 15) | (i6 << 10) | i8);
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
        i10 = iFloatToRawIntBits2 >>> 31;
        i11 = (iFloatToRawIntBits2 >>> 23) & 255;
        i12 = 8388607 & iFloatToRawIntBits2;
        if (i11 == 255) {
            i13 = i11 - 112;
            if (i13 >= 31) {
                if (i13 <= 0) {
                    i20 = i12 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        s3 = (short) ((((i13 << 10) | i20) + 1) | (i10 << 15));
                    } else {
                        i19 = i13;
                    }
                } else if (i13 >= -10) {
                    i14 = (i12 | 8388608) >> (1 - i13);
                    if ((i14 & 4096) != 0) {
                        i14 += 8192;
                    }
                    i19 = 0;
                    i20 = i14 >> 13;
                } else {
                    i19 = 0;
                }
            }
            long jMax7 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) qc1Var.f28594c) & 63);
            int i29 = bc1.f2456j;
            return jMax7;
        }
        i20 = i12 == 0 ? 0 : 512;
        i19 = 31;
        s3 = (short) ((i10 << 15) | (i19 << 10) | i20);
        long jMax8 = ((((long) s) & 65535) << 48) | ((((long) s2) & 65535) << 32) | ((((long) s3) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) qc1Var.f28594c) & 63);
        int i210 = bc1.f2456j;
        return jMax8;
    }

    /* JADX INFO: renamed from: l */
    public static final ob5 m5805l(y73 y73Var) {
        return new zq5(y73Var, false);
    }

    /* JADX INFO: renamed from: m */
    public static final by3 m5806m(cy3 cy3Var, float f, float f2, ay3 ay3Var, String str, k93 k93Var, int i, int i2) {
        Float fValueOf = Float.valueOf(f);
        Float fValueOf2 = Float.valueOf(f2);
        int i3 = (i & 1022) | 32768 | ((i << 3) & 458752);
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (objM6051Q == obj) {
            objM6051Q = new by3(cy3Var, fValueOf, fValueOf2, ay3Var);
            k93Var.m6083l0(objM6051Q);
        }
        by3 by3Var = (by3) objM6051Q;
        boolean z = true;
        boolean z2 = (((i3 & 112) ^ 48) > 32 && k93Var.m6074h(fValueOf)) || (i3 & 48) == 32;
        if ((((i3 & 896) ^ 384) <= 256 || !k93Var.m6074h(fValueOf2)) && (i3 & 384) != 256) {
            z = false;
        }
        boolean zM6074h = z2 | z | k93Var.m6074h(ay3Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == obj) {
            Object c0533oc = new C0533oc(fValueOf, by3Var, fValueOf2, ay3Var, (byte) 16);
            k93Var.m6083l0(c0533oc);
            objM6051Q2 = c0533oc;
        }
        ni0.m7568q((w73) objM6051Q2, k93Var);
        boolean zM6074h2 = k93Var.m6074h(cy3Var);
        Object objM6051Q3 = k93Var.m6051Q();
        if (zM6074h2 || objM6051Q3 == obj) {
            objM6051Q3 = new sa3(cy3Var, by3Var, (byte) 15);
            k93Var.m6083l0(objM6051Q3);
        }
        ni0.m7542b(by3Var, (y73) objM6051Q3, k93Var);
        return by3Var;
    }

    /* JADX INFO: renamed from: n */
    public static final lx5 m5807n(oq3 oq3Var, Context context, int i) {
        if (oq3Var instanceof sx0) {
            return x11.m11784c(new C0765ul(((sx0) oq3Var).f32993a), i);
        }
        return oq3Var instanceof vd2 ? new yd2(ld0.m6757j(oq3Var, context.getResources()).mutate()) : new xq3(oq3Var);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public static final Object m5808o(qn4 qn4Var, pn1 pn1Var) throws Throwable {
        xn4 xn4Var;
        qn4 qn4Var2;
        ck7 ck7Var;
        Throwable th;
        ln4 ln4Var;
        ln4 ln4Var2;
        if (pn1Var instanceof xn4) {
            xn4Var = (xn4) pn1Var;
            int i = xn4Var.f40649o;
            if ((i & Integer.MIN_VALUE) != 0) {
                xn4Var.f40649o = i - Integer.MIN_VALUE;
            } else {
                xn4Var = new xn4(pn1Var);
            }
        } else {
            xn4Var = new xn4(pn1Var);
        }
        Object obj = xn4Var.f40648n;
        int i2 = xn4Var.f40649o;
        dc9 dc9Var = dc9.f5870a;
        if (i2 != 0) {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck7Var = xn4Var.f40647m;
            qn4Var2 = xn4Var.f40646l;
            try {
                yy4.m12769w(obj);
                ln4Var2 = (ln4) ck7Var.f4584i;
                if (ln4Var2 != null) {
                    qn4Var2.m8805f(ln4Var2);
                }
                return dc9Var;
            } catch (Throwable th2) {
                th = th2;
                ln4Var = (ln4) ck7Var.f4584i;
                if (ln4Var != null) {
                    qn4Var2.m8805f(ln4Var);
                }
                throw th;
            }
        }
        yy4.m12769w(obj);
        if (qn4Var.f29073h.compareTo(en4.f8026l) >= 0) {
            return dc9Var;
        }
        ck7 ck7Var2 = new ck7();
        try {
            xn4Var.f40646l = qn4Var;
            xn4Var.f40647m = ck7Var2;
            xn4Var.f40649o = 1;
            t61 t61Var = new t61(1, iz1.m5335C(xn4Var));
            t61Var.m10088v();
            yn4 yn4Var = new yn4(t61Var);
            ck7Var2.f4584i = yn4Var;
            qn4Var.m8800a(yn4Var);
            Object objM10086t = t61Var.m10086t();
            ap1 ap1Var = ap1.f1423i;
            if (objM10086t == ap1Var) {
                return ap1Var;
            }
            qn4Var2 = qn4Var;
            ck7Var = ck7Var2;
            ln4Var2 = (ln4) ck7Var.f4584i;
            if (ln4Var2 != null) {
                qn4Var2.m8805f(ln4Var2);
            }
            return dc9Var;
        } catch (Throwable th3) {
            qn4Var2 = qn4Var;
            ck7Var = ck7Var2;
            th = th3;
            ln4Var = (ln4) ck7Var.f4584i;
            if (ln4Var != null) {
                qn4Var2.m8805f(ln4Var);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public static final long m5809p(fu0 fu0Var) {
        fu0Var.getClass();
        int iOrdinal = fu0Var.ordinal();
        if (iOrdinal == 0) {
            int i = bc1.f2456j;
            return bc1.f2451e;
        }
        if (iOrdinal == 1) {
            return m5801h(4286101720L);
        }
        if (iOrdinal == 2) {
            return m5801h(4290158827L);
        }
        if (iOrdinal == 3) {
            return m5801h(4293371768L);
        }
        if (iOrdinal == 4) {
            return m5801h(4294913851L);
        }
        fr2.m3615n();
        return 0L;
    }

    /* JADX INFO: renamed from: q */
    public static final Object m5810q(ex2 ex2Var, m83 m83Var, nn1 nn1Var) {
        int i = cy2.f5261a;
        Object objMo418a = ds7.m2492k(new d81(new by2(m83Var, (nn1) null, (byte) 0), ex2Var, tn2.f34412i, -2, v01.f36342i), 0).mo418a(wm5.f38964i, nn1Var);
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (objMo418a != ap1Var) {
            objMo418a = dc9Var;
        }
        return objMo418a == ap1Var ? objMo418a : dc9Var;
    }

    /* JADX INFO: renamed from: r */
    public static final long m5811r(long j, long j2) {
        float f;
        float f2;
        long jM1004b = bc1.m1004b(j, bc1.m1008f(j2));
        float fM1006d = bc1.m1006d(j2);
        float fM1006d2 = bc1.m1006d(jM1004b);
        float f3 = 1.0f - fM1006d2;
        float f4 = (fM1006d * f3) + fM1006d2;
        float fM1010h = bc1.m1010h(jM1004b);
        float fM1010h2 = bc1.m1010h(j2);
        float f5 = 0.0f;
        if (f4 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((fM1010h2 * fM1006d) * f3) + (fM1010h * fM1006d2)) / f4;
        }
        float fM1009g = bc1.m1009g(jM1004b);
        float fM1009g2 = bc1.m1009g(j2);
        if (f4 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fM1009g2 * fM1006d) * f3) + (fM1009g * fM1006d2)) / f4;
        }
        float fM1007e = bc1.m1007e(jM1004b);
        float fM1007e2 = bc1.m1007e(j2);
        if (f4 != 0.0f) {
            f5 = (((fM1007e2 * fM1006d) * f3) + (fM1007e * fM1006d2)) / f4;
        }
        return m5804k(f, f2, f5, f4, bc1.m1008f(j2));
    }

    /* JADX INFO: renamed from: s */
    public static final oo4 m5812s(long j, float f, float f2) {
        bp4 bp4VarM13037p = zl5.m13037p();
        if (f > 0.0f) {
            bp4VarM13037p.add(new ox5(Float.valueOf(0.0f), new bc1(bc1.f2451e)));
        }
        int i = 0;
        while (true) {
            if (i >= 65) {
                break;
            }
            float f3 = i / 64.0f;
            bp4VarM13037p.add(new ox5(Float.valueOf(((f2 - f) * f3) + f), new bc1(bc1.m1005c(nv4.m7751j(1.0f - (((((6.0f * f3) - 15.0f) * f3) + 10.0f) * ((f3 * f3) * f3)), 0.0f, 1.0f), bc1.f2451e))));
            i++;
        }
        if (f2 < 1.0f) {
            bp4VarM13037p.add(new ox5(Float.valueOf(1.0f), new bc1(bc1.f2454h)));
        }
        ox5[] ox5VarArr = (ox5[]) zl5.m13034m(bp4VarM13037p).toArray(new ox5[0]);
        ox5[] ox5VarArr2 = (ox5[]) Arrays.copyOf(ox5VarArr, ox5VarArr.length);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        return C0958zt.m13108E(ox5VarArr2, fIntBitsToFloat >= 1.0f ? fIntBitsToFloat : 1.0f, 8);
    }

    /* JADX INFO: renamed from: t */
    public static final void m5813t(Context context) {
        context.getClass();
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        NotificationChannel notificationChannel = new NotificationChannel("lane_notifications", e72.m2826t(context, R.string.push_notification_channel_name), 3);
        notificationChannel.setDescription(e72.m2826t(context, R.string.push_notification_channel_description));
        notificationChannel.setLockscreenVisibility(0);
        notificationManager.createNotificationChannel(notificationChannel);
    }

    /* JADX INFO: renamed from: u */
    public static final void m5814u(ku7 ku7Var) {
        ku7Var.getClass();
        bp4 bp4VarM13037p = zl5.m13037p();
        qu7 qu7VarMo2194W = ku7Var.mo2194W("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (qu7VarMo2194W.mo2568U()) {
            try {
                bp4VarM13037p.add(qu7VarMo2194W.mo2567G(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kf2.m6232l(qu7VarMo2194W, th);
                    throw th2;
                }
            }
        }
        kf2.m6232l(qu7VarMo2194W, null);
        ListIterator listIterator = zl5.m13034m(bp4VarM13037p).listIterator(0);
        while (true) {
            ag3 ag3Var = (ag3) listIterator;
            if (!ag3Var.hasNext()) {
                return;
            }
            String str = (String) ag3Var.next();
            if (ul8.m10761Y(str, "room_fts_content_sync_", false)) {
                cr4.m2073i(ku7Var, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static final byte[] m5815v(CharsetEncoder charsetEncoder, String str, int i, int i2) {
        charsetEncoder.getClass();
        if (i == 0 && i2 == str.length()) {
            byte[] bytes = str.getBytes(charsetEncoder.charset());
            bytes.getClass();
            return bytes;
        }
        byte[] bytes2 = str.substring(i, i2).getBytes(charsetEncoder.charset());
        bytes2.getClass();
        return bytes2;
    }

    /* JADX INFO: renamed from: w */
    public static final Integer m5816w(z43 z43Var) {
        Object next;
        int i = z43Var.f42840c;
        if (i < 1) {
            i = 1;
        }
        Iterator it = new s04(1, i, 1).iterator();
        while (((r04) it).f29677k) {
            next = ((l04) it).next();
            if (!z43Var.f42838a.containsKey(Integer.valueOf(((Number) next).intValue()))) {
                return (Integer) next;
            }
        }
        next = null;
        return (Integer) next;
    }

    /* JADX INFO: renamed from: x */
    public static final pr3 m5817x() {
        pr3 pr3Var = f16545s;
        if (pr3Var != null) {
            return pr3Var;
        }
        or3 or3Var = new or3("Outlined.DoneAll", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = hi9.f12865a;
        te8 te8Var = new te8(bc1.f2448b);
        vk1 vk1Var = new vk1((byte) 14);
        vk1Var.m11052F(18.0f, 7.0f);
        vk1Var.m11050D(-1.41f, -1.41f);
        vk1Var.m11050D(-6.34f, 6.34f);
        vk1Var.m11050D(1.41f, 1.41f);
        vk1Var.m11049C(18.0f, 7.0f);
        vk1Var.m11064w();
        vk1Var.m11052F(22.24f, 5.59f);
        vk1Var.m11049C(11.66f, 16.17f);
        vk1Var.m11049C(7.48f, 12.0f);
        vk1Var.m11050D(-1.41f, 1.41f);
        vk1Var.m11049C(11.66f, 19.0f);
        vk1Var.m11050D(12.0f, -12.0f);
        vk1Var.m11050D(-1.42f, -1.41f);
        vk1Var.m11064w();
        vk1Var.m11052F(0.41f, 13.41f);
        vk1Var.m11049C(6.0f, 19.0f);
        vk1Var.m11050D(1.41f, -1.41f);
        vk1Var.m11049C(1.83f, 12.0f);
        vk1Var.m11049C(0.41f, 13.41f);
        vk1Var.m11064w();
        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
        pr3 pr3VarM8125e = or3Var.m8125e();
        f16545s = pr3VarM8125e;
        return pr3VarM8125e;
    }

    /* JADX INFO: renamed from: y */
    public static Object m5818y(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC0820w2.m11244d(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static final ob5 m5819z(ob5 ob5Var, final float f, final float f2, final boolean z) {
        ob5Var.getClass();
        return ld0.m6765r(z14.m12788B(ob5Var, new va3((byte) 8)), new y73() { // from class: ue3
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                oo4 oo4VarM13108E;
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                boolean z2 = z;
                float f3 = f;
                float f4 = f2;
                if (z2) {
                    oo4VarM13108E = jo7.m5812s(u41Var.f35073i.mo4499h(), f3, f4);
                } else {
                    Float fValueOf = Float.valueOf(0.0f);
                    long j = bc1.f2451e;
                    oo4VarM13108E = C0958zt.m13108E(new ox5[]{new ox5(fValueOf, new bc1(j)), new ox5(Float.valueOf(f3), new bc1(j)), new ox5(Float.valueOf(f4), new bc1(bc1.f2454h))}, 0.0f, 14);
                }
                return u41Var.m10605d(new i30(oo4VarM13108E, (byte) 3));
            }
        });
    }
}
