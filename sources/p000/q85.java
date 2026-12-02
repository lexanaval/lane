package p000;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q85 extends Binder implements dq3 {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ int f28499p = 0;

    /* JADX INFO: renamed from: d */
    public final WeakReference f28500d;

    /* JADX INFO: renamed from: e */
    public final oa1 f28501e;

    /* JADX INFO: renamed from: f */
    public final CopyOnWriteArraySet f28502f;

    /* JADX INFO: renamed from: g */
    public el7 f28503g;

    /* JADX INFO: renamed from: h */
    public kl7 f28504h;

    /* JADX INFO: renamed from: i */
    public int f28505i;

    /* JADX INFO: renamed from: j */
    public es3 f28506j;

    /* JADX INFO: renamed from: k */
    public es3 f28507k;

    /* JADX INFO: renamed from: l */
    public int f28508l;

    /* JADX INFO: renamed from: m */
    public kz8 f28509m;

    /* JADX INFO: renamed from: n */
    public p85 f28510n;

    /* JADX INFO: renamed from: o */
    public o85 f28511o;

    public q85(n65 n65Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.f28500d = new WeakReference(n65Var);
        this.f28501e = new oa1(n65Var);
        this.f28502f = new CopyOnWriteArraySet();
        el7 el7Var = el7.f7951q;
        this.f28503g = el7Var;
        this.f28504h = kl7.f18250o;
        this.f28506j = el7Var;
        this.f28507k = el7Var;
        this.f28508l = 0;
    }

    /* JADX INFO: renamed from: B0 */
    public static up4 m8668B0(n65 n65Var, o55 o55Var, int i, n85 n85Var, tl1 tl1Var) {
        if (n65Var.m7434l()) {
            return cs3.f5035j;
        }
        up4 up4Var = (up4) n85Var.mo955k(n65Var, o55Var, i);
        r68 r68Var = new r68();
        up4Var.mo2098a(new z45(n65Var, r68Var, tl1Var, up4Var, (byte) 6), y82.f41511i);
        return r68Var;
    }

    /* JADX INFO: renamed from: J0 */
    public static void m8669J0(n65 n65Var, o55 o55Var, int i, b68 b68Var) {
        try {
            n55 n55Var = o55Var.f24853e;
            n55Var.getClass();
            n55Var.mo5531k(i, b68Var);
            n65Var.f23340c.m6025a(true, true);
        } catch (RemoteException e) {
            C0863x8.m11954b0("MediaSessionStub", "Failed to send result to controller " + o55Var, e);
        }
    }

    /* JADX INFO: renamed from: K0 */
    public static C0161e9 m8670K0(tl1 tl1Var) {
        return new C0161e9(new C0161e9(tl1Var, (byte) 18), (byte) 17);
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: A */
    public final void mo1247A(xp3 xp3Var, int i, int i2, Bundle bundle) {
        if (xp3Var == null || bundle == null || i2 < 0) {
            return;
        }
        m8683R(xp3Var, i, 20, new d85(new rg1(new u35(bundle, (byte) 1), new u75(this, i2, (byte) 1), (byte) 17), (byte) 1));
    }

    /* JADX INFO: renamed from: A0 */
    public final void m8671A0(xp3 xp3Var, final int i, final w58 w58Var, final int i2, final n85 n85Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final n65 n65Var = (n65) this.f28500d.get();
            if (n65Var != null && !n65Var.m7434l()) {
                final IBinder iBinderAsBinder = xp3Var.asBinder();
                m8674E0(new Runnable() { // from class: c85
                    @Override // java.lang.Runnable
                    public final void run() {
                        oa1 oa1Var = this.f3872i.f28501e;
                        o55 o55VarM7925x = oa1Var.m7925x(iBinderAsBinder);
                        if (o55VarM7925x == null || !oa1Var.m7892I(o55VarM7925x)) {
                            return;
                        }
                        w58 w58Var2 = w58Var;
                        n65 n65Var2 = n65Var;
                        int i3 = i;
                        if (w58Var2 == null) {
                            oa1Var.m7909a0();
                            hk1 hk1Var = (hk1) ((n00) oa1Var.f25077k).get(o55VarM7925x);
                            if (hk1Var == null || !hk1Var.f12942d.m11899a(i2)) {
                                q85.m8669J0(n65Var2, o55VarM7925x, i3, new b68(-4));
                                return;
                            }
                        } else if (!oa1Var.m7895L(o55VarM7925x, w58Var2)) {
                            q85.m8669J0(n65Var2, o55VarM7925x, i3, new b68(-4));
                            return;
                        }
                        n85Var.mo955k(n65Var2, o55VarM7925x, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: C */
    public final void mo1248C(xp3 xp3Var, int i, int i2) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 34, m8670K0(new h35(i2, (byte) 3)));
    }

    /* JADX INFO: renamed from: C0 */
    public final int m8672C0(o55 o55Var, kh6 kh6Var, int i) {
        if (kh6Var.mo1079m0(17)) {
            oa1 oa1Var = this.f28501e;
            if (!oa1Var.m7894K(o55Var, 17) && oa1Var.m7894K(o55Var, 16)) {
                return kh6Var.mo1077l0() + i;
            }
        }
        return i;
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: D */
    public final void mo1249D(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8685z0(xp3Var, i, new v75(this, (byte) 0));
    }

    /* JADX INFO: renamed from: D0 */
    public final void m8673D0(o55 o55Var, int i) {
        m8675F0(o55Var, i, 1, m8670K0(new rg1(this, o55Var, (byte) 15)));
    }

    /* JADX INFO: renamed from: E0 */
    public final void m8674E0(Runnable runnable) {
        n65 n65Var = (n65) this.f28500d.get();
        if (n65Var != null) {
            fh9.m3531f(n65Var.f23349l, runnable);
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: F */
    public final void mo1250F(xp3 xp3Var, int i, int i2) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 34, m8670K0(new h35(i2, (byte) 2)));
    }

    /* JADX INFO: renamed from: F0 */
    public final void m8675F0(final o55 o55Var, final int i, int i2, final n85 n85Var) {
        WeakReference weakReference = this.f28500d;
        n65 n65Var = (n65) weakReference.get();
        if (n65Var != null) {
            du4.m2560t(Looper.myLooper() == n65Var.f23349l.getLooper());
        }
        final n65 n65Var2 = (n65) weakReference.get();
        if (n65Var2 == null || n65Var2.m7434l()) {
            return;
        }
        oa1 oa1Var = this.f28501e;
        if (oa1Var.m7892I(o55Var)) {
            if (!oa1Var.m7894K(o55Var, i2)) {
                m8669J0(n65Var2, o55Var, i, new b68(-4));
                return;
            }
            l55 l55Var = n65Var2.f23342e;
            n65Var2.m7442u(o55Var);
            l55Var.getClass();
            if (i2 != 27) {
                oa1Var.m7912g(o55Var, i2, new gk1() { // from class: h85
                    @Override // p000.gk1
                    public final up4 run() {
                        return (up4) n85Var.mo955k(n65Var2, o55Var, i);
                    }
                });
            } else {
                n85Var.mo955k(n65Var2, o55Var, i);
                oa1Var.m7912g(o55Var, i2, new g85());
            }
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: G */
    public final void mo1251G(xp3 xp3Var, int i, IBinder iBinder, boolean z) {
        if (xp3Var == null || iBinder == null) {
            return;
        }
        m8683R(xp3Var, i, 20, new d85(new rg1(new w75(iBinder, z, (byte) 2), new b85((byte) 4), (byte) 16), (byte) 1));
    }

    /* JADX INFO: renamed from: G0 */
    public final void m8676G0() {
        this.f28500d.clear();
        oa1 oa1Var = this.f28501e;
        ((WeakReference) oa1Var.f25078l).clear();
        ms3 ms3VarM7924w = oa1Var.m7924w();
        int size = ms3VarM7924w.size();
        int i = 0;
        while (i < size) {
            Object obj = ms3VarM7924w.get(i);
            i++;
            o55 o55Var = (o55) obj;
            oa1Var.m7899Q(o55Var);
            n55 n55Var = o55Var.f24853e;
            if (n55Var != null) {
                n55Var.mo2509d();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.f28502f;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            n55 n55Var2 = ((o55) it.next()).f24853e;
            if (n55Var2 != null) {
                n55Var2.mo2509d();
            }
        }
        copyOnWriteArraySet.clear();
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: H */
    public final void mo1252H(xp3 xp3Var, int i, int i2, int i3) {
        if (xp3Var == null || i2 < 0 || i3 < i2) {
            return;
        }
        m8683R(xp3Var, i, 20, new C0161e9(new q75(this, i2, i3), (byte) 17));
    }

    /* JADX INFO: renamed from: H0 */
    public final void m8677H0(ac6 ac6Var, HashMap map) {
        String str;
        Object obj = ac6Var.f521d;
        if (obj == null || map.containsKey(obj) || (str = (String) this.f28507k.get(obj)) == null) {
            return;
        }
        map.put(obj, str);
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: I */
    public final void mo1253I(xp3 xp3Var, int i, int i2) {
        if (xp3Var == null || i2 < 0) {
            return;
        }
        m8683R(xp3Var, i, 20, new C0161e9(new u75(this, i2, (byte) 4), (byte) 17));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m8678I0(ac6 ac6Var, HashMap map) {
        String str;
        Object obj = ac6Var.f518a;
        if (obj == null || map.containsKey(obj) || (str = (String) this.f28506j.get(obj)) == null) {
            return;
        }
        map.put(obj, str);
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: K */
    public final void mo1254K(xp3 xp3Var, int i, int i2, int i3, IBinder iBinder) {
        if (xp3Var == null || iBinder == null || i2 < 0 || i3 < i2) {
            return;
        }
        m8683R(xp3Var, i, 20, new d85(new rg1(new t75(iBinder, (byte) 0), new q75(this, i2, i3), (byte) 17), (byte) 1));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: L */
    public final void mo1255L(xp3 xp3Var, int i, int i2, int i3) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 27, m8670K0(new q75(this, i2, i3)));
    }

    /* JADX INFO: renamed from: L0 */
    public final de6 m8679L0(de6 de6Var) {
        p85 p85Var;
        i69 i69Var;
        kz8 kz8Var = de6Var.f6001j;
        ac6 ac6Var = de6Var.f5995d;
        ac6 ac6Var2 = de6Var.f5996e;
        a68 a68Var = de6Var.f5994c;
        if (kz8Var.m6432l()) {
            return de6Var;
        }
        if (!Objects.equals(this.f28509m, kz8Var) || (p85Var = this.f28510n) == null) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            jz8 jz8Var = new jz8();
            for (int i = 0; i < kz8Var.mo4336k(); i++) {
                kz8Var.mo5389j(i, jz8Var);
                Object obj = jz8Var.f17077a;
                if (obj != null && !map.containsKey(obj)) {
                    String string = (String) this.f28506j.get(jz8Var.f17077a);
                    Object obj2 = jz8Var.f17077a;
                    if (string == null) {
                        int i2 = this.f28508l;
                        this.f28508l = i2 + 1;
                        String str = fh9.f9454a;
                        string = Integer.toString(i2, 36);
                    }
                    map.put(obj2, string);
                }
            }
            hz8 hz8Var = new hz8();
            for (int i3 = 0; i3 < kz8Var.mo4334g(); i3++) {
                kz8Var.mo5387e(i3, hz8Var, true);
                Object obj3 = hz8Var.f13553b;
                if (obj3 != null && !map2.containsKey(obj3)) {
                    String string2 = (String) this.f28507k.get(hz8Var.f13553b);
                    Object obj4 = hz8Var.f13553b;
                    if (string2 == null) {
                        int i4 = this.f28508l;
                        this.f28508l = i4 + 1;
                        String str2 = fh9.f9454a;
                        string2 = Integer.toString(i4, 36);
                    }
                    map2.put(obj4, string2);
                }
                Object obj5 = hz8Var.f13552a;
                if (obj5 != null && !map2.containsKey(obj5)) {
                    String string3 = (String) this.f28507k.get(hz8Var.f13552a);
                    Object obj6 = hz8Var.f13552a;
                    if (string3 == null) {
                        int i5 = this.f28508l;
                        this.f28508l = i5 + 1;
                        String str3 = fh9.f9454a;
                        string3 = Integer.toString(i5, 36);
                    }
                    map2.put(obj6, string3);
                }
            }
            m8678I0(a68Var.f275a, map);
            m8678I0(ac6Var, map);
            m8678I0(ac6Var2, map);
            m8677H0(a68Var.f275a, map2);
            m8677H0(ac6Var, map2);
            m8677H0(ac6Var2, map2);
            this.f28506j = es3.m3160g(map);
            this.f28507k = es3.m3160g(map2);
            this.f28509m = kz8Var;
            p85Var = new p85(kz8Var, this.f28506j, this.f28507k);
            this.f28510n = p85Var;
        }
        a68 a68Var2 = new a68(m8682P(a68Var.f275a), a68Var.f276b, a68Var.f277c, a68Var.f278d, a68Var.f279e, a68Var.f280f, a68Var.f281g, a68Var.f282h, a68Var.f283i, a68Var.f284j);
        ac6 ac6VarM8682P = m8682P(ac6Var);
        ac6 ac6VarM8682P2 = m8682P(ac6Var2);
        t86 t86Var = de6Var.f5992a;
        int i6 = de6Var.f5993b;
        int i7 = de6Var.f5997f;
        x86 x86Var = de6Var.f5998g;
        int i8 = de6Var.f5999h;
        boolean z = de6Var.f6000i;
        int i9 = de6Var.f6002k;
        nj9 nj9Var = de6Var.f6003l;
        w45 w45Var = de6Var.f6004m;
        float f = de6Var.f6005n;
        float f2 = de6Var.f6006o;
        int i10 = de6Var.f6007p;
        k90 k90Var = de6Var.f6008q;
        rt1 rt1Var = de6Var.f6009r;
        f52 f52Var = de6Var.f6010s;
        int i11 = de6Var.f6011t;
        boolean z2 = de6Var.f6012u;
        boolean z3 = de6Var.f6013v;
        int i12 = de6Var.f6014w;
        boolean z4 = de6Var.f6015x;
        boolean z5 = de6Var.f6016y;
        int i13 = de6Var.f6017z;
        int i14 = de6Var.f5985A;
        w45 w45Var2 = de6Var.f5986B;
        long j = de6Var.f5987C;
        long j2 = de6Var.f5988D;
        long j3 = de6Var.f5989E;
        b79 b79Var = de6Var.f5990F;
        i69 i69Var2 = de6Var.f5991G;
        if (!p85Var.m6432l()) {
            i69Var = i69Var2;
            boolean z6 = a68Var2.f275a.f519b < p85Var.f26946e.mo4336k();
            du4.m2560t(z6);
            return new de6(t86Var, i6, a68Var2, ac6VarM8682P, ac6VarM8682P2, i7, x86Var, i8, z, nj9Var, p85Var, i9, w45Var, f, f2, k90Var, i10, rt1Var, f52Var, i11, z2, z3, i12, i13, i14, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
        }
        i69Var = i69Var2;
        du4.m2560t(z6);
        return new de6(t86Var, i6, a68Var2, ac6VarM8682P, ac6VarM8682P2, i7, x86Var, i8, z, nj9Var, p85Var, i9, w45Var, f, f2, k90Var, i10, rt1Var, f52Var, i11, z2, z3, i12, i13, i14, z4, z5, w45Var2, j, j2, j3, b79Var, i69Var);
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: M */
    public final void mo1256M(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8685z0(xp3Var, i, new v75(this, (byte) 5));
    }

    /* JADX INFO: renamed from: M0 */
    public final de6 m8680M0(de6 de6Var) {
        ms3 ms3Var = de6Var.f5990F.f2229a;
        ds3 ds3Var = new ds3(4);
        C0950zl c0950zl = new C0950zl(4);
        int i = 0;
        for (int i2 = 0; i2 < ms3Var.size(); i2++) {
            v39 v39Var = ((a79) ms3Var.get(i2)).f321b;
            String str = v39Var.f36511b;
            String string = (String) this.f28503g.get(v39Var);
            if (string == null) {
                StringBuilder sb = new StringBuilder();
                int i3 = this.f28505i;
                this.f28505i = i3 + 1;
                String str2 = fh9.f9454a;
                sb.append(Integer.toString(i3, 36));
                sb.append("-");
                sb.append(str);
                string = sb.toString();
            }
            ds3Var.m2455o(v39Var, string);
            c0950zl.mo2452k(str, string);
        }
        this.f28503g = ds3Var.m2454n();
        this.f28504h = c0950zl.m12993d(false);
        j15.m5454j(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        while (i < ms3Var.size()) {
            a79 a79Var = (a79) ms3Var.get(i);
            a79 a79Var2 = new a79(m8681N0(a79Var.f321b), a79Var.f322c, a79Var.f323d, a79Var.f324e);
            int i5 = i4 + 1;
            int iM5258e = is3.m5258e(objArrCopyOf.length, i5);
            if (iM5258e > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
            }
            objArrCopyOf[i4] = a79Var2;
            i++;
            i4 = i5;
        }
        de6 de6VarM2354b = de6Var.m2354b(new b79(ms3.m7320j(i4, objArrCopyOf)));
        i69 i69Var = de6VarM2354b.f5991G;
        if (i69Var.f13898H.isEmpty()) {
            return de6VarM2354b;
        }
        h69 h69VarM4890a = i69Var.m4890a();
        h69VarM4890a.f12259H.clear();
        kc9 it = i69Var.f13898H.values().iterator();
        while (it.hasNext()) {
            e69 e69Var = (e69) it.next();
            e69 e69Var2 = new e69(m8681N0(e69Var.f7227a), e69Var.f7228b);
            h69VarM4890a.f12259H.put(e69Var2.f7227a, e69Var2);
        }
        return de6VarM2354b.m2366n(new i69(h69VarM4890a));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: N */
    public final void mo1257N(xp3 xp3Var, int i, int i2, long j) {
        if (xp3Var == null || i2 < 0) {
            return;
        }
        m8683R(xp3Var, i, 10, new C0161e9(new f35(i2, j, this), (byte) 17));
    }

    /* JADX INFO: renamed from: N0 */
    public final v39 m8681N0(v39 v39Var) {
        int i = v39Var.f36510a;
        String str = (String) this.f28503g.get(v39Var);
        if (str == null) {
            str = v39Var.f36511b;
        }
        int i2 = 0;
        while (true) {
            z13[] z13VarArr = v39Var.f36512c;
            if (i2 >= i) {
                return new v39(str, z13VarArr);
            }
            if (z13VarArr[i2].f42677m != null) {
                z13[] z13VarArr2 = new z13[i];
                for (int i3 = 0; i3 < i; i3++) {
                    z13 z13Var = z13VarArr[i3];
                    String str2 = z13Var.f42677m;
                    String str3 = str2 != null ? (String) this.f28504h.get(str2) : null;
                    if (str3 != null) {
                        y13 y13Var = new y13();
                        y13Var.f41146a = z13Var.f42665a;
                        y13Var.f41147b = z13Var.f42666b;
                        y13Var.f41148c = z13Var.f42667c;
                        y13Var.f41149d = z13Var.f42668d;
                        y13Var.f41150e = z13Var.f42669e;
                        y13Var.f41151f = z13Var.f42670f;
                        y13Var.f41152g = z13Var.f42671g;
                        y13Var.f41154i = z13Var.f42673i;
                        y13Var.f41155j = z13Var.f42674j;
                        y13Var.f41156k = z13Var.f42676l;
                        y13Var.f41158m = z13Var.f42678n;
                        y13Var.f41159n = z13Var.f42679o;
                        y13Var.f41160o = z13Var.f42680p;
                        y13Var.f41161p = z13Var.f42681q;
                        y13Var.f41162q = z13Var.f42682r;
                        y13Var.f41163r = z13Var.f42683s;
                        y13Var.f41164s = z13Var.f42684t;
                        y13Var.f41165t = z13Var.f42685u;
                        y13Var.f41166u = z13Var.f42686v;
                        y13Var.f41167v = z13Var.f42687w;
                        y13Var.f41168w = z13Var.f42688x;
                        y13Var.f41169x = z13Var.f42689y;
                        y13Var.f41170y = z13Var.f42690z;
                        y13Var.f41171z = z13Var.f42646A;
                        y13Var.f41129A = z13Var.f42647B;
                        y13Var.f41130B = z13Var.f42648C;
                        y13Var.f41131C = z13Var.f42649D;
                        y13Var.f41132D = z13Var.f42650E;
                        y13Var.f41133E = z13Var.f42651F;
                        y13Var.f41134F = z13Var.f42652G;
                        y13Var.f41135G = z13Var.f42653H;
                        y13Var.f41136H = z13Var.f42654I;
                        y13Var.f41137I = z13Var.f42655J;
                        y13Var.f41138J = z13Var.f42656K;
                        y13Var.f41139K = z13Var.f42657L;
                        y13Var.f41140L = z13Var.f42658M;
                        y13Var.f41141M = z13Var.f42659N;
                        y13Var.f41142N = z13Var.f42660O;
                        y13Var.f41143O = z13Var.f42661P;
                        y13Var.f41144P = z13Var.f42662Q;
                        y13Var.f41145Q = z13Var.f42663R;
                        y13Var.f41157l = str3;
                        z13VarArr2[i3] = new z13(y13Var);
                    } else {
                        z13VarArr2[i3] = z13Var;
                    }
                }
                return new v39(str, z13VarArr2);
            }
            i2++;
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: O */
    public final void mo1258O(xp3 xp3Var, int i, IBinder iBinder) {
        if (xp3Var == null || iBinder == null) {
            return;
        }
        m8683R(xp3Var, i, 20, new d85(new rg1(new t75(iBinder, (byte) 2), new x35((byte) 18), (byte) 17), (byte) 1));
    }

    /* JADX INFO: renamed from: P */
    public final ac6 m8682P(ac6 ac6Var) {
        Object obj;
        Object obj2 = ac6Var.f518a;
        if (obj2 == null) {
            obj2 = null;
            obj = null;
        } else {
            String str = (String) this.f28506j.get(obj2);
            if (str != null) {
                obj2 = str;
            }
            obj = null;
        }
        int i = ac6Var.f519b;
        Object obj3 = obj;
        s45 s45Var = ac6Var.f520c;
        Object obj4 = ac6Var.f521d;
        if (obj4 != null) {
            Object obj5 = (String) this.f28507k.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new ac6(obj2, i, s45Var, obj3, ac6Var.f522e, ac6Var.f523f, ac6Var.f524g, ac6Var.f525h, ac6Var.f526i);
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: Q */
    public final void mo1259Q(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 4, m8670K0(new x35((byte) 23)));
    }

    /* JADX INFO: renamed from: R */
    public final void m8683R(xp3 xp3Var, int i, final int i2, final n85 n85Var) {
        m8685z0(xp3Var, i, new m85() { // from class: a85
            @Override // p000.m85
            /* JADX INFO: renamed from: a */
            public final void mo197a(o55 o55Var, int i3) {
                this.f353a.m8675F0(o55Var, i3, i2, n85Var);
            }
        });
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: S */
    public final void mo1260S(xp3 xp3Var, int i, int i2, IBinder iBinder) {
        if (xp3Var == null || iBinder == null || i2 < 0) {
            return;
        }
        m8683R(xp3Var, i, 20, new d85(new rg1(new t75(iBinder, (byte) 1), new u75(this, i2, (byte) 3), (byte) 17), (byte) 1));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: T */
    public final void mo1261T(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 6, m8670K0(new x35((byte) 14)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: V */
    public final void mo1262V(xp3 xp3Var, int i, long j) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 5, m8670K0(new z75(j)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: W */
    public final void mo1263W(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 2, m8670K0(new x35((byte) 24)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: X */
    public final void mo1264X(xp3 xp3Var, int i, int i2) {
        if (xp3Var == null || i2 < 0) {
            return;
        }
        m8683R(xp3Var, i, 10, new C0161e9(new u75(this, i2, (byte) 0), (byte) 17));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: Z */
    public final void mo1265Z(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 26, m8670K0(new x35((byte) 17)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: a0 */
    public final void mo1266a0(xp3 xp3Var, int i, boolean z) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 1, m8670K0(new d35((byte) 1, z)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: b0 */
    public final void mo1267b0(xp3 xp3Var, int i, Bundle bundle) {
        mo1274g0(xp3Var, i, bundle, true);
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: c0 */
    public final void mo1268c0(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            n65 n65Var = (n65) this.f28500d.get();
            if (n65Var != null && !n65Var.m7434l()) {
                m8674E0(new s75(this, xp3Var.asBinder(), (byte) 0));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: e */
    public final void mo1269e(xp3 xp3Var, int i, Bundle bundle) {
        if (xp3Var == null || bundle == null) {
            return;
        }
        try {
            b68 b68VarM923a = b68.m923a(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                n65 n65Var = (n65) this.f28500d.get();
                if (n65Var != null && !n65Var.m7434l()) {
                    m8674E0(new c55((byte) 1, i, this, xp3Var.asBinder(), b68VarM923a));
                }
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: e0 */
    public final void mo1270e0(xp3 xp3Var, int i, Surface surface) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 27, m8670K0(new rg1(this, surface, (byte) 14)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: f */
    public final void mo1271f(xp3 xp3Var, int i, Bundle bundle, boolean z) {
        if (xp3Var == null || bundle == null) {
            return;
        }
        try {
            m8683R(xp3Var, i, 35, m8670K0(new w75(k90.m6032a(bundle), z, (byte) 1)));
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e);
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: f0 */
    public final void mo1272f0(xp3 xp3Var, int i, Bundle bundle) {
        n65 n65Var = (n65) this.f28500d.get();
        if (xp3Var == null || bundle == null || n65Var == null) {
            s05.m9514m(xp3Var);
            return;
        }
        try {
            Context context = n65Var.f23343f;
            nk1 nk1VarM7594a = nk1.m7594a(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            String str = nk1VarM7594a.f23977c;
            if (s05.m9510i(callingUid, context, str) == 1) {
                C0863x8.m11952a0("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                s05.m9514m(xp3Var);
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = nk1VarM7594a.f23978d;
            }
            try {
                i75 i75Var = new i75(callingPid, str, callingUid);
                boolean zM811t = b0a.m791r(context).m811t(i75Var);
                int i2 = nk1VarM7594a.f23975a;
                int i3 = nk1VarM7594a.f23976b;
                m8684k(xp3Var, new o55(i75Var, i2, i3, zM811t, new j85(xp3Var, i3), nk1VarM7594a.f23979e));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e);
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: g */
    public final void mo1273g(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8685z0(xp3Var, i, new v75(this, (byte) 4));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: g0 */
    public final void mo1274g0(xp3 xp3Var, int i, Bundle bundle, boolean z) {
        if (xp3Var == null || bundle == null) {
            return;
        }
        m8683R(xp3Var, i, 31, new d85(new rg1(new w75(bundle, z, (byte) 0), new b85((byte) 4), (byte) 16), (byte) 1));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: h0 */
    public final void mo1275h0(xp3 xp3Var) {
        if (xp3Var == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            n65 n65Var = (n65) this.f28500d.get();
            if (n65Var != null && !n65Var.m7434l()) {
                m8674E0(new s75(this, xp3Var.asBinder(), (byte) 1));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: i */
    public final void mo1276i(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 24, m8670K0(new x35((byte) 10)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: i0 */
    public final void mo1277i0(xp3 xp3Var, int i, int i2) {
        if (xp3Var == null || i2 < 0) {
            return;
        }
        m8683R(xp3Var, i, 25, m8670K0(new h35(i2, (byte) 5)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: j */
    public final void mo1278j(xp3 xp3Var, int i, Bundle bundle, long j) {
        if (xp3Var == null || bundle == null) {
            return;
        }
        m8683R(xp3Var, i, 31, new d85(new rg1(new l35(j, bundle), new b85((byte) 4), (byte) 16), (byte) 1));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: j0 */
    public final void mo1279j0(xp3 xp3Var, int i, Bundle bundle) {
        if (xp3Var == null || bundle == null) {
            return;
        }
        try {
            m8683R(xp3Var, i, 13, m8670K0(new z25(new x86(bundle.getFloat(x86.f39957d, 1.0f), bundle.getFloat(x86.f39958e, 1.0f)), (byte) 2)));
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m8684k(xp3 xp3Var, o55 o55Var) {
        if (xp3Var == null) {
            s05.m9514m(xp3Var);
            return;
        }
        n65 n65Var = (n65) this.f28500d.get();
        if (n65Var == null || n65Var.m7434l()) {
            s05.m9514m(xp3Var);
        } else {
            this.f28502f.add(o55Var);
            fh9.m3531f(n65Var.f23349l, new z45(this, n65Var, o55Var, xp3Var, (byte) 8));
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: k0 */
    public final void mo1280k0(xp3 xp3Var, int i, Bundle bundle, Bundle bundle2) {
        mo1287p(xp3Var, i, bundle, bundle2, false);
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: l0 */
    public final void mo1281l0(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 20, m8670K0(new x35((byte) 26)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: m */
    public final void mo1282m(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 24, m8670K0(new x35((byte) 21)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: m0 */
    public final void mo1283m0(xp3 xp3Var, int i, final boolean z, final int i2) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 34, m8670K0(new tl1() { // from class: y75
            @Override // p000.tl1
            public final void accept(Object obj) {
                ((kh6) obj).mo1102y(i2, z);
            }
        }));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: n */
    public final void mo1284n(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8685z0(xp3Var, i, new v75(this, (byte) 1));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: n0 */
    public final void mo1285n0(xp3 xp3Var, int i, Bundle bundle) {
        if (xp3Var == null || bundle == null) {
            return;
        }
        m8683R(xp3Var, i, 19, new d85(new u35(bundle, (byte) 4), (byte) 1));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: o0 */
    public final void mo1286o0(xp3 xp3Var, int i, Surface surface, int i2, int i3) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 27, m8670K0(new n35(this, surface, i2, i3, (byte) 2)));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        switch (i) {
            case 3002:
                mo1297u(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3003:
                mo1277i0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3004:
                mo1299v(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3005:
                mo1265Z(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3006:
                mo1290q0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3007:
                mo1274g0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                mo1278j(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR), parcel.readLong());
                return true;
            case 3009:
                mo1274g0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                mo1251G(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                mo1251G(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                mo1291r(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                return true;
            case 3013:
                mo1266a0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3014:
                mo1269e(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR));
                return true;
            case 3015:
                mo1272f0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR));
                return true;
            case 3016:
                xp3 xp3VarM106k = a45.m106k(parcel.readStrongBinder());
                int i3 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                mo1287p(xp3VarM106k, i3, (Bundle) C0863x8.m11943S(parcel, creator), (Bundle) C0863x8.m11943S(parcel, creator), false);
                return true;
            case 3017:
                mo1294s0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3018:
                mo1301w0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3019:
                mo1253I(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3020:
                mo1252H(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3021:
                mo1281l0(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3022:
                mo1298u0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3023:
                mo1296t0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3024:
                mo1284n(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3025:
                mo1273g(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3026:
                mo1263W(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3027:
                mo1279j0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR));
                return true;
            case 3028:
                mo1295t(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3029:
                xp3 xp3VarM106k2 = a45.m106k(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                Bundle bundle = (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR);
                if (xp3VarM106k2 != null && bundle != null) {
                    m8683R(xp3VarM106k2, i4, 20, new d85(new rg1(new u35(bundle, (byte) 3), new x35((byte) 19), (byte) 17), (byte) 1));
                }
                return true;
            case 3030:
                mo1247A(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR));
                return true;
            case 3031:
                mo1258O(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3032:
                mo1260S(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3033:
                mo1285n0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR));
                return true;
            case 3034:
                mo1292r0(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3035:
                mo1268c0(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3036:
                mo1259Q(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3037:
                mo1264X(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3038:
                mo1262V(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                return true;
            case 3039:
                mo1257N(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                return true;
            case 3040:
                mo1249D(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3041:
                mo1303y(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3042:
                mo1261T(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3043:
                mo1293s(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3044:
                mo1270e0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Surface) C0863x8.m11943S(parcel, Surface.CREATOR));
                return true;
            case 3045:
                mo1275h0(a45.m106k(parcel.readStrongBinder()));
                return true;
            case 3046:
                mo1288p0(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3047:
                mo1256M(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3048:
                mo1302x(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR));
                return true;
            case 3049:
                xp3 xp3VarM106k3 = a45.m106k(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                String string = parcel.readString();
                Bundle bundle2 = (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR);
                if (xp3VarM106k3 != null && string != null && bundle2 != null) {
                    if (TextUtils.isEmpty(string)) {
                        C0863x8.m11952a0("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            m8671A0(xp3VarM106k3, i5, null, 40010, new d85(new x35(string, ee7.m2887a(bundle2)), (byte) 1));
                        } catch (RuntimeException e) {
                            C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for Rating", e);
                        }
                    }
                }
                return true;
            case 3050:
                xp3 xp3VarM106k4 = a45.m106k(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                Bundle bundle3 = (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR);
                if (xp3VarM106k4 != null && bundle3 != null) {
                    try {
                        m8671A0(xp3VarM106k4, i6, null, 40010, new d85(new b85(ee7.m2887a(bundle3)), (byte) 1));
                    } catch (RuntimeException e2) {
                        C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for Rating", e2);
                    }
                }
                return true;
            case 3051:
                mo1289q(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3052:
                mo1248C(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3053:
                mo1250F(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3054:
                mo1283m0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                return true;
            case 3055:
                mo1300v0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR));
                return true;
            case 3056:
                mo1254K(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3057:
                mo1271f(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3058:
                mo1276i(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3059:
                mo1282m(a45.m106k(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3060:
                xp3 xp3VarM106k5 = a45.m106k(parcel.readStrongBinder());
                int i7 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                mo1287p(xp3VarM106k5, i7, (Bundle) C0863x8.m11943S(parcel, creator2), (Bundle) C0863x8.m11943S(parcel, creator2), parcel.readInt() != 0);
                return true;
            case 3061:
                mo1286o0(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), (Surface) C0863x8.m11943S(parcel, Surface.CREATOR), parcel.readInt(), parcel.readInt());
                return true;
            case 3062:
                mo1255L(a45.m106k(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            default:
                switch (i) {
                    case 4001:
                        xp3 xp3VarM106k6 = a45.m106k(parcel.readStrongBinder());
                        int i8 = parcel.readInt();
                        Bundle bundle4 = (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR);
                        if (xp3VarM106k6 != null) {
                            if (bundle4 != null) {
                                try {
                                    u45.m10606a(bundle4);
                                } catch (RuntimeException e3) {
                                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e3);
                                }
                            }
                            m8671A0(xp3VarM106k6, i8, null, 50000, new d85(new x35((byte) 22), (byte) 0));
                            break;
                        }
                        return true;
                    case 4002:
                        xp3 xp3VarM106k7 = a45.m106k(parcel.readStrongBinder());
                        int i9 = parcel.readInt();
                        String string2 = parcel.readString();
                        if (xp3VarM106k7 != null) {
                            if (TextUtils.isEmpty(string2)) {
                                C0863x8.m11952a0("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            m8671A0(xp3VarM106k7, i9, null, 50004, new d85(new x35((byte) 15), (byte) 0));
                            return true;
                        }
                        return true;
                    case 4003:
                        xp3 xp3VarM106k8 = a45.m106k(parcel.readStrongBinder());
                        int i10 = parcel.readInt();
                        String string3 = parcel.readString();
                        int i11 = parcel.readInt();
                        int i12 = parcel.readInt();
                        Bundle bundle5 = (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR);
                        if (xp3VarM106k8 != null) {
                            if (TextUtils.isEmpty(string3)) {
                                C0863x8.m11952a0("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (i11 < 0) {
                                C0863x8.m11952a0("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (i12 < 1) {
                                C0863x8.m11952a0("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle5 != null) {
                                    try {
                                        u45.m10606a(bundle5);
                                    } catch (RuntimeException e4) {
                                        C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e4);
                                    }
                                }
                                m8671A0(xp3VarM106k8, i10, null, 50003, new d85(new x35((byte) 9), (byte) 0));
                            }
                            break;
                        }
                        return true;
                    case 4004:
                        xp3 xp3VarM106k9 = a45.m106k(parcel.readStrongBinder());
                        int i13 = parcel.readInt();
                        String string4 = parcel.readString();
                        Bundle bundle6 = (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR);
                        if (xp3VarM106k9 != null) {
                            if (TextUtils.isEmpty(string4)) {
                                C0863x8.m11952a0("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle6 != null) {
                                    try {
                                        u45.m10606a(bundle6);
                                    } catch (RuntimeException e5) {
                                        C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e5);
                                    }
                                }
                                m8671A0(xp3VarM106k9, i13, null, 50005, new d85(new x35((byte) 27), (byte) 0));
                            }
                            break;
                        }
                        return true;
                    case 4005:
                        xp3 xp3VarM106k10 = a45.m106k(parcel.readStrongBinder());
                        int i14 = parcel.readInt();
                        String string5 = parcel.readString();
                        int i15 = parcel.readInt();
                        int i16 = parcel.readInt();
                        Bundle bundle7 = (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR);
                        if (xp3VarM106k10 != null) {
                            if (TextUtils.isEmpty(string5)) {
                                C0863x8.m11952a0("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (i15 < 0) {
                                C0863x8.m11952a0("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (i16 < 1) {
                                C0863x8.m11952a0("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle7 != null) {
                                    try {
                                        u45.m10606a(bundle7);
                                    } catch (RuntimeException e6) {
                                        C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e6);
                                    }
                                }
                                m8671A0(xp3VarM106k10, i14, null, 50006, new d85(new x35((byte) 20), (byte) 0));
                            }
                            break;
                        }
                        return true;
                    case 4006:
                        xp3 xp3VarM106k11 = a45.m106k(parcel.readStrongBinder());
                        int i17 = parcel.readInt();
                        String string6 = parcel.readString();
                        Bundle bundle8 = (Bundle) C0863x8.m11943S(parcel, Bundle.CREATOR);
                        if (xp3VarM106k11 != null) {
                            if (TextUtils.isEmpty(string6)) {
                                C0863x8.m11952a0("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle8 != null) {
                                    try {
                                        u45.m10606a(bundle8);
                                    } catch (RuntimeException e7) {
                                        C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e7);
                                    }
                                }
                                m8671A0(xp3VarM106k11, i17, null, 50001, new d85(new x35((byte) 25), (byte) 0));
                            }
                            break;
                        }
                        return true;
                    case 4007:
                        xp3 xp3VarM106k12 = a45.m106k(parcel.readStrongBinder());
                        int i18 = parcel.readInt();
                        String string7 = parcel.readString();
                        if (xp3VarM106k12 != null) {
                            if (TextUtils.isEmpty(string7)) {
                                C0863x8.m11952a0("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            m8671A0(xp3VarM106k12, i18, null, 50002, new d85(new x35((byte) 8), (byte) 0));
                            return true;
                        }
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: p */
    public final void mo1287p(final xp3 xp3Var, final int i, Bundle bundle, Bundle bundle2, boolean z) {
        Bundle bundleM3526a = fh9.m3526a(bundle2);
        if (xp3Var == null || bundle == null || bundleM3526a == null) {
            return;
        }
        try {
            final w58 w58VarM11395a = w58.m11395a(bundle);
            if (!kd1.m6180l(w58VarM11395a.f38262b)) {
                m8671A0(xp3Var, i, w58VarM11395a, 0, new d85(new x35(z, w58VarM11395a, bundleM3526a), (byte) 1));
                return;
            }
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                final n65 n65Var = (n65) this.f28500d.get();
                if (n65Var != null && !n65Var.m7434l()) {
                    final IBinder iBinderAsBinder = xp3Var.asBinder();
                    m8674E0(new Runnable() { // from class: e85
                        @Override // java.lang.Runnable
                        public final void run() {
                            w58 w58Var = w58VarM11395a;
                            String str = w58Var.f38262b;
                            n65 n65Var2 = n65Var;
                            int i2 = i;
                            q85 q85Var = this.f7305i;
                            oa1 oa1Var = q85Var.f28501e;
                            o55 o55VarM7925x = oa1Var.m7925x(iBinderAsBinder);
                            if (o55VarM7925x == null || !oa1Var.m7892I(o55VarM7925x)) {
                                return;
                            }
                            try {
                                kd1 kd1VarM6174c = kd1.m6174c(w58Var);
                                Object obj = kd1VarM6174c.f17640j;
                                int i3 = kd1VarM6174c.f17632b;
                                if (!kd1VarM6174c.m6182a()) {
                                    C0863x8.m11952a0("MediaSessionStub", "Can't execute predefined custom command: " + str);
                                    q85.m8669J0(n65Var2, o55VarM7925x, i2, new b68(-6));
                                    return;
                                }
                                w58 w58Var2 = kd1VarM6174c.f17631a;
                                boolean zBooleanValue = false;
                                if (w58Var2 != null) {
                                    du4.m2560t(w58Var2.f38261a == 40010);
                                    q85Var.m8671A0(xp3Var, i2, null, 40010, new d85(new i85(kd1VarM6174c), (byte) 1));
                                    return;
                                }
                                n65Var2.m7445x();
                                kh6 kh6Var = n65Var2.f23357t;
                                if (i3 == 1) {
                                    if (obj != null) {
                                        zBooleanValue = ((Boolean) obj).booleanValue();
                                    } else if (!kh6Var.mo1071i()) {
                                        zBooleanValue = true;
                                    }
                                }
                                if (zBooleanValue) {
                                    q85Var.m8673D0(o55VarM7925x, i2);
                                } else if (i3 == 31) {
                                    obj.getClass();
                                    q85Var.m8675F0(o55VarM7925x, i2, 31, new d85(new rg1(new C0161e9((s45) obj, (byte) 16), new b85((byte) 4), (byte) 16), (byte) 1));
                                } else {
                                    q85Var.m8675F0(o55VarM7925x, i2, i3, q85.m8670K0(new i85(kd1VarM6174c)));
                                }
                                oa1Var.m7922u(o55VarM7925x);
                            } catch (RuntimeException e) {
                                C0863x8.m11954b0("MediaSessionStub", "Failed to convert predefined custom command: " + str, e);
                                q85.m8669J0(n65Var2, o55VarM7925x, i2, new b68(-3));
                            }
                        }
                    });
                }
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: p0 */
    public final void mo1288p0(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8685z0(xp3Var, i, new v75(this, (byte) 6));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: q */
    public final void mo1289q(xp3 xp3Var, int i, int i2, int i3) {
        if (xp3Var == null || i2 < 0) {
            return;
        }
        m8683R(xp3Var, i, 33, m8670K0(new g35(i2, i3, (byte) 3)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: q0 */
    public final void mo1290q0(xp3 xp3Var, int i, boolean z) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 26, m8670K0(new d35((byte) 2, z)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: r */
    public final void mo1291r(xp3 xp3Var, int i, IBinder iBinder, int i2, long j) {
        if (xp3Var == null || iBinder == null) {
            return;
        }
        if (i2 == -1 || i2 >= 0) {
            m8683R(xp3Var, i, 20, new d85(new rg1(new f35(i2, j, iBinder), new b85((byte) 4), (byte) 16), (byte) 1));
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: r0 */
    public final void mo1292r0(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8685z0(xp3Var, i, new v75(this, (byte) 2));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: s */
    public final void mo1293s(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 8, m8670K0(new x35((byte) 11)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: s0 */
    public final void mo1294s0(xp3 xp3Var, int i, int i2) {
        if (xp3Var != null) {
            if (i2 == 2 || i2 == 0 || i2 == 1) {
                m8683R(xp3Var, i, 15, m8670K0(new h35(i2, (byte) 4)));
            }
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: t */
    public final void mo1295t(xp3 xp3Var, int i, float f) {
        if (xp3Var == null || f <= 0.0f) {
            return;
        }
        m8683R(xp3Var, i, 13, m8670K0(new pv0(f, (byte) 3)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: t0 */
    public final void mo1296t0(xp3 xp3Var, int i, final int i2, final int i3, final int i4) {
        if (xp3Var == null || i2 < 0 || i3 < i2 || i4 < 0) {
            return;
        }
        m8683R(xp3Var, i, 20, m8670K0(new tl1() { // from class: x75
            @Override // p000.tl1
            public final void accept(Object obj) {
                ((kh6) obj).mo1091s0(i2, i3, i4);
            }
        }));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: u */
    public final void mo1297u(xp3 xp3Var, int i, float f) {
        if (xp3Var == null || f < 0.0f || f > 1.0f) {
            return;
        }
        m8683R(xp3Var, i, 24, m8670K0(new pv0(f, (byte) 4)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: u0 */
    public final void mo1298u0(xp3 xp3Var, int i, int i2, int i3) {
        if (xp3Var == null || i2 < 0 || i3 < 0) {
            return;
        }
        m8683R(xp3Var, i, 20, m8670K0(new g35(i2, i3, (byte) 4)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: v */
    public final void mo1299v(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 26, m8670K0(new x35((byte) 13)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: v0 */
    public final void mo1300v0(xp3 xp3Var, int i, int i2, Bundle bundle) {
        if (xp3Var == null || bundle == null || i2 < 0) {
            return;
        }
        m8683R(xp3Var, i, 20, new d85(new rg1(new u35(bundle, (byte) 2), new u75(this, i2, (byte) 2), (byte) 17), (byte) 1));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: w0 */
    public final void mo1301w0(xp3 xp3Var, int i, boolean z) {
        if (xp3Var == null) {
            return;
        }
        m8683R(xp3Var, i, 14, m8670K0(new d35((byte) 3, z)));
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: x */
    public final void mo1302x(xp3 xp3Var, int i, Bundle bundle) {
        if (xp3Var == null || bundle == null) {
            return;
        }
        try {
            m8683R(xp3Var, i, 29, m8670K0(new rg1(this, i69.m4889b(bundle), (byte) 13)));
        } catch (RuntimeException e) {
            C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e);
        }
    }

    @Override // p000.dq3
    /* JADX INFO: renamed from: y */
    public final void mo1303y(xp3 xp3Var, int i) {
        if (xp3Var == null) {
            return;
        }
        m8685z0(xp3Var, i, new v75(this, (byte) 3));
    }

    /* JADX INFO: renamed from: z0 */
    public final void m8685z0(xp3 xp3Var, int i, m85 m85Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            n65 n65Var = (n65) this.f28500d.get();
            if (n65Var != null && !n65Var.m7434l()) {
                m8674E0(new c55(this, xp3Var.asBinder(), m85Var, i));
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
