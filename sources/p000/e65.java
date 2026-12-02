package p000;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e65 {

    /* JADX INFO: renamed from: i */
    public static final m78 f7196i = m78.f20990l;

    /* JADX INFO: renamed from: j */
    public static final bh1 f7197j = new bh1(1701547828, false, new dh1((byte) 15));

    /* JADX INFO: renamed from: k */
    public static final bh1 f7198k = new bh1(-1354452899, false, new dh1((byte) 16));

    /* JADX INFO: renamed from: l */
    public static final bh1 f7199l = new bh1(840232565, false, new lh1((byte) 6));

    /* JADX INFO: renamed from: m */
    public static final bh1 f7200m = new bh1(-518190573, false, new nh1((byte) 11));

    /* JADX INFO: renamed from: n */
    public static final bh1 f7201n = new bh1(-2111212086, false, new nh1((byte) 12));

    /* JADX INFO: renamed from: o */
    public static final ap1 f7202o = ap1.f1423i;

    /* JADX INFO: renamed from: p */
    public static final C0431ll f7203p = new C0431ll((byte) 18);

    /* JADX INFO: renamed from: q */
    public static final jl9 f7204q = new jl9("NO_OWNER", (byte) 23);

    /* JADX INFO: renamed from: r */
    public static final nk3 f7205r = new nk3((byte) 2);

    /* JADX INFO: renamed from: s */
    public static final kb2 f7206s = new kb2();

    /* JADX INFO: renamed from: t */
    public static final char[] f7207t = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: u */
    public static pr3 f7208u;

    /* JADX INFO: renamed from: A */
    public static long m2770A(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int iMin = Math.min(i3, 262142);
        int iMin2 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int i6 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    ol1.m8082l(i6);
                    fr2.m3617p();
                    return 0L;
                }
                i5 = 8190;
            }
        }
        return ol1.m8071a(Math.min(i5, i), i2 != Integer.MAX_VALUE ? Math.min(i5, i2) : Integer.MAX_VALUE, iMin, iMin2);
    }

    /* JADX INFO: renamed from: B */
    public static long m2771B(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int iMin = Math.min(i, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int i6 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    ol1.m8082l(i6);
                    fr2.m3617p();
                    return 0L;
                }
                i5 = 8190;
            }
        }
        return ol1.m8071a(iMin, iMin2, Math.min(i5, i3), i4 != Integer.MAX_VALUE ? Math.min(i5, i4) : Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: C */
    public static zf1 m2772C(String str, bf2 bf2Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qd7.m8700a(rf0.class));
        for (Class cls : new Class[0]) {
            qu4.m8953i(cls, "Null interface");
            hashSet.add(qd7.m8700a(cls));
        }
        k42 k42VarM6018a = k42.m6018a(Context.class);
        if (hashSet.contains(k42VarM6018a.f17262a)) {
            fr2.m3618q("Components are not allowed to depend on interfaces they themselves provide.");
            return null;
        }
        hashSet2.add(k42VarM6018a);
        return new zf1(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new rg1(str, bf2Var, (byte) 4), hashSet3);
    }

    /* JADX INFO: renamed from: D */
    public static ie3 m2773D(SSLSession sSLSession) throws IOException {
        List listM11724j;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            fr2.m3619r("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") || cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            bf2.m1141l("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        m91 m91VarM10784t = m91.f21041b.m10784t(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            fr2.m3619r("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            bf2.m1141l("tlsVersion == NONE");
            return null;
        }
        sz8.f33136j.getClass();
        sz8 sz8VarM6317b = kj7.m6317b(protocol);
        try {
            listM11724j = wx9.m11724j(sSLSession.getPeerCertificates());
        } catch (SSLPeerUnverifiedException unused) {
            listM11724j = wn2.f38991i;
        }
        return new ie3(sz8VarM6317b, m91VarM10784t, wx9.m11724j(sSLSession.getLocalCertificates()), new k12(listM11724j, (byte) 1));
    }

    /* JADX INFO: renamed from: E */
    public static lt7 m2774E(Display display, int i) {
        RoundedCorner roundedCorner;
        int i2;
        if (Build.VERSION.SDK_INT < 31 || (roundedCorner = display.getRoundedCorner(i)) == null) {
            return null;
        }
        int position = roundedCorner.getPosition();
        if (position != 0) {
            i2 = 1;
            if (position != 1) {
                i2 = 2;
                if (position != 2) {
                    i2 = 3;
                    if (position != 3) {
                        fr2.m3618q(ov6.m8185m(position, "Invalid position: "));
                        return null;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        return new lt7(i2, roundedCorner.getRadius(), roundedCorner.getCenter());
    }

    /* JADX INFO: renamed from: F */
    public static final xf8 m2775F(zo1 zo1Var, qo1 qo1Var, cp1 cp1Var, m83 m83Var) {
        qo1 qo1VarM11840I = C0860x5.m11840I(zo1Var, qo1Var);
        xf8 fj4Var = cp1Var == cp1.f4895j ? new fj4(qo1VarM11840I, m83Var) : new xf8(qo1VarM11840I, true);
        fj4Var.m2186s0(cp1Var, fj4Var, m83Var);
        return fj4Var;
    }

    /* JADX INFO: renamed from: G */
    public static xf8 m2776G(zo1 zo1Var, qo1 qo1Var, cp1 cp1Var, m83 m83Var, int i) {
        if ((i & 1) != 0) {
            qo1Var = tn2.f34412i;
        }
        if ((i & 2) != 0) {
            cp1Var = cp1.f4894i;
        }
        return m2775F(zo1Var, qo1Var, cp1Var, m83Var);
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m2777H(ul4 ul4Var, fb4 fb4Var) {
        ul4Var.getClass();
        fb4Var.getClass();
        String str = fb4Var.f9152c;
        if (ul4Var.f35841a == fm4.f9595k && z14.m12812k(ul4Var.f35842b, fb4Var.f9151b)) {
            return nl8.m7654p0(str) || ul8.m10755S(ul4Var.f35845e, str, true);
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public static void m2778K(double[] dArr, double[] dArr2, double[] dArr3, int i, int i2, double d, boolean z) {
        C0535oe c0535oe = new C0535oe();
        double d2 = ((double) (i2 - i)) / 2048.0d;
        if (z) {
            c0535oe.m7990a(dArr[i], dArr2[i], dArr3[i], d, 0.0d, 0.0d, d2);
        } else {
            c0535oe.m7990a(d, 0.0d, 0.0d, dArr[i2], dArr2[i2], dArr3[i2], d2);
        }
        if (i > i2) {
            return;
        }
        int i3 = i;
        while (true) {
            double d3 = ((double) (i3 - i)) / 2048.0d;
            double dM7750i = nv4.m7750i(d3 / c0535oe.f25246b, 0.0d, 1.0d);
            double[] dArr4 = c0535oe.f25245a;
            dArr[i3] = (((((((((dArr4[5] * dM7750i) + dArr4[4]) * dM7750i) + dArr4[3]) * dM7750i) + dArr4[2]) * dM7750i) + dArr4[1]) * dM7750i) + dArr4[0];
            double dM7750i2 = nv4.m7750i(d3 / c0535oe.f25246b, 0.0d, 1.0d);
            double d4 = (((((((5.0d * dM7750i2 * dArr4[5]) + (4.0d * dArr4[4])) * dM7750i2) + (3.0d * dArr4[3])) * dM7750i2) + (dArr4[2] * 2.0d)) * dM7750i2) + dArr4[1];
            double d5 = c0535oe.f25246b;
            dArr2[i3] = d4 / d5;
            double dM7750i3 = nv4.m7750i(d3 / d5, 0.0d, 1.0d);
            double d6 = (((((20.0d * dM7750i3 * dArr4[5]) + (12.0d * dArr4[4])) * dM7750i3) + (6.0d * dArr4[3])) * dM7750i3) + (2.0d * dArr4[2]);
            double d7 = c0535oe.f25246b;
            dArr3[i3] = d6 / (d7 * d7);
            if (i3 == i2) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public static final void m2779L(C0931z2 c0931z2, h38 h38Var) {
        int size;
        AccessibilityNodeInfo accessibilityNodeInfo = c0931z2.f42726a;
        Object objM12116g = h38Var.m4372k().f3627i.m12116g(l38.f19076f);
        if (objM12116g == null) {
            objM12116g = null;
        }
        ub1 ub1Var = (ub1) objM12116g;
        if (ub1Var != null) {
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ub1Var.f35376a, ub1Var.f35377b, false, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object objM12116g2 = h38Var.m4372k().f3627i.m12116g(l38.f19075e);
        if ((objM12116g2 != null ? objM12116g2 : null) != null) {
            List listM4371i = h38Var.m4371i((4 & 1) != 0 ? !h38Var.f12122b : false, (4 & 2) == 0);
            int size2 = listM4371i.size();
            for (int i = 0; i < size2; i++) {
                h38 h38Var2 = (h38) listM4371i.get(i);
                if (h38Var2.m4372k().f3627i.m12112c(l38.f19062K)) {
                    arrayList.add(h38Var2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int size3 = 1;
        if (m2789m(arrayList)) {
            size3 = arrayList.size();
            size = 1;
        } else {
            size = arrayList.size();
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size, size3, false, 0));
    }

    /* JADX INFO: renamed from: M */
    public static final ob5 m2780M(ob5 ob5Var, boolean z, boolean z2, w73 w73Var) {
        if (!z || !mm8.f22489a) {
            return ob5Var;
        }
        if (z2) {
            ob5Var = ob5Var.mo6714D(new nm8(f7206s));
        }
        return ob5Var.mo6714D(new km8(w73Var));
    }

    /* JADX INFO: renamed from: N */
    public static Bundle m2781N(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(e65.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    /* JADX INFO: renamed from: O */
    public static final Object m2782O(qo1 qo1Var, m83 m83Var, nn1 nn1Var) {
        Unsafe unsafe;
        long j;
        qo1 qo1VarMo914q = nn1Var.mo914q();
        qo1 qo1VarMo88J = !((Boolean) qo1Var.mo90y(new qh1((byte) 11), Boolean.FALSE)).booleanValue() ? qo1VarMo914q.mo88J(qo1Var) : C0860x5.m11866t(qo1VarMo914q, qo1Var, false);
        b04.m782t(qo1VarMo88J);
        if (qo1VarMo88J == qo1VarMo914q) {
            rx7 rx7Var = new rx7(nn1Var, qo1VarMo88J);
            return rq4.m9404v(rx7Var, true, rx7Var, m83Var);
        }
        fv7 fv7Var = fv7.f10078I;
        if (z14.m12812k(qo1VarMo88J.mo89O(fv7Var), qo1VarMo914q.mo89O(fv7Var))) {
            wb9 wb9Var = new wb9(nn1Var, qo1VarMo88J);
            qo1 qo1Var2 = wb9Var.f5314l;
            Object objM11781R = x11.m11781R(qo1Var2, null);
            try {
                return rq4.m9404v(wb9Var, true, wb9Var, m83Var);
            } finally {
                x11.m11773J(qo1Var2, objM11781R);
            }
        }
        k92 k92Var = new k92(nn1Var, qo1VarMo88J);
        try {
            jo7.m5788K(iz1.m5335C(iz1.m5371u(k92Var, k92Var, m83Var)), dc9.f5870a);
            do {
                unsafe = t00.f33165a;
                j = k92.f17450n;
                int intVolatile = unsafe.getIntVolatile(k92Var, j);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        fr2.m3619r("Already suspended");
                        return null;
                    }
                    Object objM330H = AbstractC0021ak.m330H(k92Var.m882W());
                    if (objM330H instanceof of1) {
                        throw ((of1) objM330H).f25289a;
                    }
                    return objM330H;
                }
            } while (!unsafe.compareAndSwapInt(k92Var, j, 0, 1));
            return ap1.f1423i;
        } catch (Throwable th) {
            C0863x8.m11979z(k92Var, th);
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m2783c(String str, m83 m83Var, w73 w73Var, y73 y73Var, k93 k93Var, int i) {
        str.getClass();
        m83Var.getClass();
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(2095176492);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(m83Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6074h(y73Var) ? 2048 : 1024);
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (z || objM6051Q == obj) {
                objM6051Q = i15.m4847q(0);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            boolean zM6066d = (i3 == 4) | k93Var.m6066d(((Number) ef5Var.getValue()).intValue());
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6066d || objM6051Q2 == obj) {
                objM6051Q2 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var2 = (ef5) objM6051Q2;
            ef5 ef5VarM4851u = i15.m4851u(m83Var, k93Var);
            boolean z2 = false;
            ef5 ef5VarM4851u2 = i15.m4851u(y73Var, k93Var);
            Integer numValueOf = Integer.valueOf(((Number) ef5Var.getValue()).intValue());
            boolean zM6070f = k93Var.m6070f(ef5VarM4851u);
            if (i3 == 4) {
                z2 = true;
            }
            boolean zM6070f2 = zM6070f | z2 | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5Var2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q3 == obj) {
                objM6051Q3 = new C0314ie(str, ef5VarM4851u, ef5VarM4851u2, ef5Var2, (nn1) null);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7558l(str, numValueOf, (m83) objM6051Q3, k93Var);
            uk5 uk5Var = (uk5) ef5Var2.getValue();
            ld0.m6748a(w73Var, e72.m2831y(1109297012, new iw3((Object) uk5Var, ef5Var, (byte) 1), k93Var), null, e72.m2831y(-1254544650, new C0202fd(w73Var, (byte) 4), k93Var), null, e72.m2831y(1642143801, new pt3(uk5Var, (byte) 3), k93Var), null, jo7.m5801h(4279900698L), 0L, 0L, 0L, null, k93Var, ((i2 >> 6) & 14) | 102239280, 0, 16052);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20(str, m83Var, w73Var, y73Var, i, (byte) 17);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m2784h(String str, w73 w73Var, y73 y73Var, k93 k93Var, int i) {
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(911263264);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            qx7 qx7VarM1626a = c84.m1626a(k93Var);
            boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = ov6.m8183k(v78.class, qx7VarM1626a, null, null, k93Var);
            }
            Object obj2 = (v78) objM6051Q;
            boolean zM6074h = k93Var.m6074h(obj2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                Object c0308i8 = new C0308i8(2, obj2, v78.class, "resolve", "resolve(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 28);
                k93Var.m6083l0(c0308i8);
                objM6051Q2 = c0308i8;
            }
            int i3 = i2 & 14;
            int i4 = i2 << 3;
            m2783c(str, (m83) ((x83) objM6051Q2), w73Var, y73Var, k93Var, i3 | (i4 & 896) | (i4 & 7168));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new xw3(str, w73Var, y73Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m2785i(String str, w73 w73Var, y73 y73Var, k93 k93Var, int i) {
        str.getClass();
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(475442873);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            qx7 qx7VarM1626a = c84.m1626a(k93Var);
            boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = ov6.m8183k(ig9.class, qx7VarM1626a, null, null, k93Var);
            }
            Object obj2 = (ig9) objM6051Q;
            boolean zM6074h = k93Var.m6074h(obj2);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == obj) {
                Object c0308i8 = new C0308i8(2, obj2, ig9.class, "getTrackForPlayback", "getTrackForPlayback$Lane_shared(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 29);
                k93Var.m6083l0(c0308i8);
                objM6051Q2 = c0308i8;
            }
            int i3 = i2 & 14;
            int i4 = i2 << 3;
            m2783c(str, (m83) ((x83) objM6051Q2), w73Var, y73Var, k93Var, i3 | (i4 & 896) | (i4 & 7168));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new xw3(str, w73Var, y73Var, i, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: j */
    public static xf5 m2786j() {
        return new xf5();
    }

    /* JADX INFO: renamed from: k */
    public static final void m2787k(CursorAnchorInfo.Builder builder, sw8 sw8Var, uj7 uj7Var) {
        if (uj7Var.m10736j()) {
            return;
        }
        fd5 fd5Var = sw8Var.f32983b;
        int i = fd5Var.f9236f - 1;
        if (i < 0) {
            i = 0;
        }
        int iM7752k = nv4.m7752k(fd5Var.m3457e(uj7Var.f35800b), 0, i);
        int iM7752k2 = nv4.m7752k(fd5Var.m3457e(uj7Var.f35802d), 0, i);
        if (iM7752k > iM7752k2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(sw8Var.m9954g(iM7752k), fd5Var.m3458f(iM7752k), sw8Var.m9955h(iM7752k), fd5Var.m3454b(iM7752k));
            if (iM7752k == iM7752k2) {
                return;
            } else {
                iM7752k++;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static z22 m2788l(zo1 zo1Var, qo1 qo1Var, cp1 cp1Var, m83 m83Var, int i) {
        if ((i & 1) != 0) {
            qo1Var = tn2.f34412i;
        }
        if ((i & 2) != 0) {
            cp1Var = cp1.f4894i;
        }
        qo1 qo1VarM11840I = C0860x5.m11840I(zo1Var, qo1Var);
        z22 mf4Var = cp1Var == cp1.f4895j ? new mf4(qo1VarM11840I, m83Var) : new z22(qo1VarM11840I, true);
        mf4Var.m2186s0(cp1Var, mf4Var, m83Var);
        return mf4Var;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m2789m(ArrayList arrayList) {
        List list;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = wn2.f38991i;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i = 0;
                while (i < size) {
                    i++;
                    Object obj2 = arrayList.get(i);
                    h38 h38Var = (h38) obj2;
                    h38 h38Var2 = (h38) obj;
                    arrayList2.add(new nq5((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (h38Var2.m4369g().m10732f() >> 32)) - Float.intBitsToFloat((int) (h38Var.m4369g().m10732f() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (h38Var2.m4369g().m10732f() & 4294967295L)) - Float.intBitsToFloat((int) (h38Var.m4369g().m10732f() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j = ((nq5) xb1.m12058i0(list)).f24231a;
            } else {
                if (list.isEmpty()) {
                    rp4.m9374c("Empty collection can't be reduced.");
                }
                Object objM12058i0 = xb1.m12058i0(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i2 = 1;
                    while (true) {
                        objM12058i0 = new nq5(nq5.m7695g(((nq5) objM12058i0).f24231a, ((nq5) list.get(i2)).f24231a));
                        if (i2 == size2) {
                            break;
                        }
                        i2++;
                    }
                }
                j = ((nq5) objM12058i0).f24231a;
            }
            if (Float.intBitsToFloat((int) (j & 4294967295L)) >= Float.intBitsToFloat((int) (j >> 32))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static final String m2790n(zo0 zo0Var) {
        if (z14.m12812k(zo0Var, yo0.f42122i)) {
            return jd4.m5641b(mc4.f21802nb, new Object[0]);
        }
        if (!(zo0Var instanceof vo0)) {
            return jd4.m5641b(mc4.f21311H2, new Object[0]);
        }
        int i = ((vo0) zo0Var).f37342i;
        if (i != 404) {
            return i != 429 ? jd4.m5641b(mc4.f21326I2, new Object[0]) : jd4.m5641b(mc4.f21636cd, new Object[0]);
        }
        return jd4.m5641b(mc4.f21545Wb, new Object[0]);
    }

    /* JADX INFO: renamed from: o */
    public static final void m2791o(long j, long j2, long j3) {
        if (j2 < 0 || j3 > j) {
            StringBuilder sbM10176s = tc5.m10176s(j2, "startIndex (", ") and endIndex (");
            sbM10176s.append(j3);
            sbM10176s.append(") are not within the range [0..size(");
            sbM10176s.append(j);
            sbM10176s.append("))");
            throw new IndexOutOfBoundsException(sbM10176s.toString());
        }
        if (j2 <= j3) {
            return;
        }
        StringBuilder sbM10176s2 = tc5.m10176s(j2, "startIndex (", ") > endIndex (");
        sbM10176s2.append(j3);
        sbM10176s2.append(')');
        throw new IllegalArgumentException(sbM10176s2.toString());
    }

    /* JADX INFO: renamed from: p */
    public static final void m2792p(long j, long j2) {
        if (0 > j || j < j2 || j2 < 0) {
            fr2.m3618q(ml1.m7223k(j, "))", tc5.m10176s(j2, "offset (0) and byteCount (", ") are not within the range [0..size(")));
        }
    }

    /* JADX INFO: renamed from: r */
    public static zf1 m2793r(String str, String str2) {
        rf0 rf0Var = new rf0(str, str2);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qd7.m8700a(rf0.class));
        return new zf1(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new xf1(rf0Var, (byte) 0), hashSet3);
    }

    /* JADX INFO: renamed from: s */
    public static void m2794s(ku2 ku2Var, hz5 hz5Var) {
        if (ku2Var.m6397u(hz5Var)) {
            return;
        }
        try {
            ku2Var.mo3976J(hz5Var, false).close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public static gk9 m2795t(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (gk9) objNewInstance;
            } catch (IllegalAccessException e) {
                b85.m942l("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                b85.m942l("Cannot create an instance of ", cls, e2);
                return null;
            }
        } catch (NoSuchMethodException e3) {
            b85.m942l("Cannot create an instance of ", cls, e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public static final double m2796u(double d, double d2, double d3) {
        double dM7750i = nv4.m7750i(d / 0.1d, 0.0d, 1.0d);
        return (((((((6.0d * dM7750i) - 15.0d) * dM7750i) + 10.0d) * ((dM7750i * dM7750i) * dM7750i)) - d2) * 121.0d) - (22.0d * d3);
    }

    /* JADX INFO: renamed from: v */
    public static final void m2797v(ku2 ku2Var, hz5 hz5Var) throws IOException {
        try {
            IOException iOException = null;
            for (hz5 hz5Var2 : ku2Var.mo3981w(hz5Var)) {
                try {
                    if (ku2Var.m6392A(hz5Var2).f1680c) {
                        m2797v(ku2Var, hz5Var2);
                    }
                    ku2Var.mo3980p(hz5Var2, false);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m2798w(fd5 fd5Var, x61 x61Var, o01 o01Var, float f, g78 g78Var, ms8 ms8Var, nd2 nd2Var) {
        x61Var.mo9341i();
        ArrayList arrayList = fd5Var.f9238h;
        if (arrayList.size() <= 1 || (o01Var instanceof te8)) {
            m2799x(fd5Var, x61Var, o01Var, f, g78Var, ms8Var, nd2Var);
        } else {
            if (!(o01Var instanceof d78)) {
                fr2.m3615n();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float f2 = 0.0f;
            for (int i = 0; i < size; i++) {
                C0692sm c0692sm = ((tx5) arrayList.get(i)).f34823a;
                f2 += c0692sm.f32534f;
                fMax = Math.max(fMax, c0692sm.m9898c());
            }
            Shader shaderMo321c = ((d78) o01Var).mo321c((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderMo321c.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C0692sm c0692sm2 = ((tx5) arrayList.get(i2)).f34823a;
                c0692sm2.m9901f(x61Var, new p01(shaderMo321c), f, g78Var, ms8Var, nd2Var);
                x61Var.mo9347o(0.0f, c0692sm2.f32534f);
                matrix.setTranslate(0.0f, -c0692sm2.f32534f);
                shaderMo321c.setLocalMatrix(matrix);
            }
        }
        x61Var.mo9349q();
    }

    /* JADX INFO: renamed from: x */
    public static final void m2799x(fd5 fd5Var, x61 x61Var, o01 o01Var, float f, g78 g78Var, ms8 ms8Var, nd2 nd2Var) {
        ArrayList arrayList = fd5Var.f9238h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            tx5 tx5Var = (tx5) arrayList.get(i);
            tx5Var.f34823a.m9901f(x61Var, o01Var, f, g78Var, ms8Var, nd2Var);
            x61Var.mo9347o(0.0f, tx5Var.f34823a.f32534f);
        }
    }

    /* JADX INFO: renamed from: y */
    public static final Object m2800y(lx5 lx5Var, e42 e42Var, ce4 ce4Var, pq3 pq3Var, zo8 zo8Var) {
        C0765ul c0765ulM13025d = zl5.m13025d(48, 48, 0, 28);
        a71 a71Var = new a71();
        C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
        z61 z61Var = a71Var.f300i;
        e42 e42Var2 = z61Var.f42957a;
        ce4 ce4Var2 = z61Var.f42958b;
        x61 x61Var = z61Var.f42959c;
        long j = z61Var.f42960d;
        z61Var.f42957a = e42Var;
        z61Var.f42958b = ce4Var;
        z61Var.f42959c = c0725tiM10713a;
        z61Var.f42960d = 4773815606124216320L;
        c0725tiM10713a.mo9341i();
        lx5.m7000h(lx5Var, a71Var, a71Var.mo7155h(), null, 6);
        c0725tiM10713a.mo9349q();
        z61Var.f42957a = e42Var2;
        z61Var.f42958b = ce4Var2;
        z61Var.f42959c = x61Var;
        z61Var.f42960d = j;
        return m2782O(p92.f26968a, new C0905yd(c0765ulM13025d, pq3Var, null, (byte) 18), zo8Var);
    }

    /* JADX INFO: renamed from: z */
    public static final long m2801z(long j, boolean z, int i, float f) {
        int iM7603h = ((z || i == 2 || i == 4 || i == 5) && nl1.m7599d(j)) ? nl1.m7603h(j) : Integer.MAX_VALUE;
        if (nl1.m7605j(j) != iM7603h) {
            iM7603h = nv4.m7752k(nv4.m7746e(f), nl1.m7605j(j), iM7603h);
        }
        return m2771B(0, iM7603h, 0, nl1.m7602g(j));
    }

    /* JADX INFO: renamed from: I */
    public abstract View mo2802I(int i);

    /* JADX INFO: renamed from: J */
    public abstract boolean mo2803J();

    /* JADX INFO: renamed from: q */
    public abstract List mo2804q(String str, List list);
}
