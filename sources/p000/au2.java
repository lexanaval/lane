package p000;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class au2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f1678a;

    /* JADX INFO: renamed from: b */
    public boolean f1679b;

    /* JADX INFO: renamed from: c */
    public boolean f1680c;

    /* JADX INFO: renamed from: d */
    public final Object f1681d;

    /* JADX INFO: renamed from: e */
    public final Object f1682e;

    /* JADX INFO: renamed from: f */
    public final Object f1683f;

    /* JADX INFO: renamed from: g */
    public final Object f1684g;

    /* JADX INFO: renamed from: h */
    public final Object f1685h;

    /* JADX INFO: renamed from: i */
    public Object f1686i;

    public au2(sx1 sx1Var, ks7 ks7Var, zh6 zh6Var) {
        int i;
        this.f1678a = (byte) 2;
        as7 as7Var = sx1Var.f32999f;
        C0958zt c0958zt = sx1Var.f32996c;
        jl9 jl9Var = sx1Var.f33005l;
        String str = sx1Var.f32995b;
        this.f1681d = sx1Var;
        this.f1682e = ks7Var;
        this.f1683f = sx1Var.f32998e;
        r33 r33Var = null;
        if (jl9Var != null) {
            this.f1685h = null;
            dz3 dz3Var = new dz3(this, jl9Var);
            int iOrdinal = as7Var.ordinal();
            if (iOrdinal == 1) {
                i = 1;
            } else {
                if (iOrdinal != 2) {
                    throw new IllegalStateException(("Can't get max number of reader for journal mode '" + as7Var + '\'').toString());
                }
                i = 4;
            }
            int iOrdinal2 = as7Var.ordinal();
            if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                throw new IllegalStateException(("Can't get max number of writers for journal mode '" + as7Var + '\'').toString());
            }
            this.f1684g = new mk1(dz3Var, str, i);
        } else {
            if (c0958zt == null) {
                fr2.m3618q("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            r33Var = new r33(sx1Var.f32994a, str, new tf1(this, ks7Var.f18543a));
            this.f1685h = r33Var;
            vk1 vk1Var = new vk1();
            vk1Var.f37208i = r33Var;
            this.f1684g = new gz5(vk1Var, str, zh6Var);
        }
        boolean z = as7Var == as7.f1604j;
        if (r33Var != null) {
            r33Var.setWriteAheadLoggingEnabled(z);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m596b(ku7 ku7Var) {
        qu7 qu7VarMo2194W = ku7Var.mo2194W("PRAGMA busy_timeout");
        try {
            qu7VarMo2194W.mo2568U();
            long j = qu7VarMo2194W.getLong(0);
            kf2.m6232l(qu7VarMo2194W, null);
            if (j < 3000) {
                cr4.m2073i(ku7Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kf2.m6232l(qu7VarMo2194W, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX INFO: renamed from: e */
    public static boolean m597e(te4 te4Var, nl1 nl1Var) throws Throwable {
        boolean zM3174B0;
        te4 te4Var2 = te4Var.f33847p;
        xe4 xe4Var = te4Var.f33829O;
        if (te4Var2 == null) {
            return false;
        }
        if (nl1Var == null) {
            ev4 ev4Var = xe4Var.f40199q;
            nl1 nl1Var2 = ev4Var != null ? ev4Var.f8463v : null;
            if (nl1Var2 == null || te4Var2 == null) {
                zM3174B0 = false;
            } else {
                ev4Var.getClass();
                zM3174B0 = ev4Var.m3174B0(nl1Var2.f24018a);
            }
        } else if (te4Var2 != null) {
            ev4 ev4Var2 = xe4Var.f40199q;
            ev4Var2.getClass();
            zM3174B0 = ev4Var2.m3174B0(nl1Var.f24018a);
        } else {
            zM3174B0 = false;
        }
        te4 te4VarM10252u = te4Var.m10252u();
        if (zM3174B0 && te4VarM10252u != null) {
            if (te4VarM10252u.f33847p == null) {
                te4.m10200Y(te4VarM10252u, false, 3);
                return zM3174B0;
            }
            if (te4Var.m10250s() == re4.f30359i) {
                te4.m10199W(te4VarM10252u, false, 3);
                return zM3174B0;
            }
            if (te4Var.m10250s() == re4.f30360j) {
                te4VarM10252u.m10224V(false);
            }
        }
        return zM3174B0;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m598f(te4 te4Var, nl1 nl1Var) throws Throwable {
        boolean zM9125B0;
        re4 re4Var = re4.f30361k;
        if (nl1Var != null) {
            if (te4Var.f33825K == re4Var) {
                te4Var.m10232e();
            }
            zM9125B0 = te4Var.f33829O.f40198p.m9125B0(nl1Var.f24018a);
        } else {
            r15 r15Var = te4Var.f33829O.f40198p;
            nl1 nl1Var2 = r15Var.f29755r ? new nl1(r15Var.f19046l) : null;
            if (nl1Var2 != null) {
                if (te4Var.f33825K == re4Var) {
                    te4Var.m10232e();
                }
                zM9125B0 = te4Var.f33829O.f40198p.m9125B0(nl1Var2.f24018a);
            } else {
                te4Var.getClass();
                zM9125B0 = false;
            }
        }
        te4 te4VarM10252u = te4Var.m10252u();
        if (zM9125B0 && te4VarM10252u != null) {
            if (te4Var.m10249r() == re4.f30359i) {
                te4.m10200Y(te4VarM10252u, false, 3);
                return zM9125B0;
            }
            if (te4Var.m10249r() == re4.f30360j) {
                te4VarM10252u.m10225X(false);
            }
        }
        return zM9125B0;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m599k(te4 te4Var) {
        ev4 ev4Var;
        ue4 ue4Var;
        if (te4Var.f33829O.f40187e) {
            return (te4Var.m10250s() == re4.f30361k && ((ev4Var = te4Var.f33829O.f40199q) == null || (ue4Var = ev4Var.f8444A) == null || !ue4Var.m10694e())) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m600l(te4 te4Var) {
        if (!te4Var.m10248q()) {
            return false;
        }
        do {
            if (te4Var.m10249r() == re4.f30361k && !te4Var.f33829O.f40198p.f29736G.m10694e()) {
                te4 te4VarM10252u = te4Var.m10252u();
                if ((te4VarM10252u != null ? te4VarM10252u.f33829O.f40186d : null) != pe4.f27187i) {
                    return false;
                }
            }
            te4Var = te4Var.m10252u();
            if (te4Var == null) {
                return false;
            }
        } while (!te4Var.m10214L());
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m601m(te4 te4Var) {
        ev4 ev4Var;
        ue4 ue4Var;
        xe4 xe4Var = te4Var.f33829O;
        return te4Var.m10214L() || xe4Var.f40198p.f29732C || m600l(te4Var) || z14.m12812k(te4Var.m10215M(), Boolean.TRUE) || m599k(te4Var) || xe4Var.f40198p.f29736G.m10694e() || !((ev4Var = xe4Var.f40199q) == null || (ue4Var = ev4Var.f8444A) == null || !ue4Var.m10694e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [nb5] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [nb5] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: a */
    public final void m602a() {
        kf5 kf5Var = (kf5) this.f1684g;
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            C0288hp c0288hp = ((te4) objArr[i2]).f33828N;
            yy3 yy3Var = (yy3) c0288hp.f13141d;
            boolean zM5755g = jm5.m5755g(4194304);
            nb5 nb5Var = yy3Var.f42525k0;
            if (zM5755g || (nb5Var = nb5Var.f23505m) != null) {
                wl5 wl5Var = im5.f14780d0;
                for (nb5 nb5VarM5178m1 = yy3Var.m5178m1(zM5755g); nb5VarM5178m1 != null && (nb5VarM5178m1.f23504l & 4194304) != 0; nb5VarM5178m1 = nb5VarM5178m1.f23506n) {
                    if ((nb5VarM5178m1.f23503k & 4194304) != 0) {
                        ?? M11348K = nb5VarM5178m1;
                        ?? kf5Var2 = 0;
                        while (M11348K != 0) {
                            if (M11348K instanceof zd4) {
                                ((zd4) M11348K).mo2458r((yy3) c0288hp.f13141d);
                            } else if ((M11348K.f23503k & 4194304) != 0 && (M11348K instanceof k32)) {
                                nb5 nb5Var2 = ((k32) M11348K).f17225x;
                                int i3 = 0;
                                M11348K = M11348K;
                                kf5Var2 = kf5Var2;
                                while (nb5Var2 != null) {
                                    if ((nb5Var2.f23503k & 4194304) != 0) {
                                        i3++;
                                        kf5Var2 = kf5Var2;
                                        if (i3 == 1) {
                                            M11348K = nb5Var2;
                                        } else {
                                            if (kf5Var2 == 0) {
                                                kf5Var2 = new kf5(0, new nb5[16]);
                                            }
                                            if (M11348K != 0) {
                                                kf5Var2.m6248b(M11348K);
                                                M11348K = 0;
                                            }
                                            kf5Var2.m6248b(nb5Var2);
                                        }
                                    }
                                    nb5Var2 = nb5Var2.f23506n;
                                    M11348K = M11348K;
                                    kf5Var2 = kf5Var2;
                                }
                                if (i3 != 1) {
                                }
                            }
                            M11348K = C0823w5.m11348K(kf5Var2);
                        }
                    }
                    if (nb5VarM5178m1 == nb5Var) {
                        break;
                    }
                }
            }
        }
        kf5Var.m6253g();
    }

    /* JADX INFO: renamed from: c */
    public final void m603c(ku7 ku7Var) throws Throwable {
        Object oq7Var;
        ks7 ks7Var = (ks7) this.f1682e;
        m596b(ku7Var);
        sx1 sx1Var = (sx1) this.f1681d;
        as7 as7Var = sx1Var.f32999f;
        as7 as7Var2 = as7.f1604j;
        if (as7Var == as7Var2) {
            cr4.m2073i(ku7Var, "PRAGMA journal_mode = WAL");
        } else {
            cr4.m2073i(ku7Var, "PRAGMA journal_mode = TRUNCATE");
        }
        if (sx1Var.f32999f == as7Var2) {
            cr4.m2073i(ku7Var, "PRAGMA synchronous = NORMAL");
        } else {
            cr4.m2073i(ku7Var, "PRAGMA synchronous = FULL");
        }
        qu7 qu7VarMo2194W = ku7Var.mo2194W("PRAGMA user_version");
        try {
            qu7VarMo2194W.mo2568U();
            int i = (int) qu7VarMo2194W.getLong(0);
            kf2.m6232l(qu7VarMo2194W, null);
            int i2 = ks7Var.f18543a;
            int i3 = ks7Var.f18543a;
            if (i != i2) {
                cr4.m2073i(ku7Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        m612q(ku7Var);
                    } else {
                        m613r(ku7Var, i, i3);
                    }
                    cr4.m2073i(ku7Var, "PRAGMA user_version = " + i3);
                    oq7Var = dc9.f5870a;
                } catch (Throwable th) {
                    oq7Var = new oq7(th);
                }
                if (!(oq7Var instanceof oq7)) {
                    cr4.m2073i(ku7Var, "END TRANSACTION");
                }
                Throwable thM9410a = rq7.m9410a(oq7Var);
                if (thM9410a != null) {
                    cr4.m2073i(ku7Var, "ROLLBACK TRANSACTION");
                    throw thM9410a;
                }
            }
            m614s(ku7Var);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                kf2.m6232l(qu7VarMo2194W, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m604d(boolean z) {
        d65 d65Var = (d65) this.f1683f;
        kf5 kf5Var = (kf5) d65Var.f5580j;
        if (z) {
            te4 te4Var = (te4) this.f1681d;
            if (te4Var.f33838X > 0) {
                kf5Var.m6253g();
                kf5Var.m6248b(te4Var);
                te4Var.f33837W = true;
            }
        }
        if (kf5Var.f17778k != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                d65Var.m2253f();
            } finally {
                Trace.endSection();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m605g() {
        kf5 kf5Var = (kf5) this.f1685h;
        int i = kf5Var.f17778k;
        if (i != 0) {
            Object[] objArr = kf5Var.f17776i;
            for (int i2 = 0; i2 < i; i2++) {
                p15 p15Var = (p15) objArr[i2];
                if (p15Var.f26631a.m10213K()) {
                    boolean z = p15Var.f26632b;
                    te4 te4Var = p15Var.f26631a;
                    boolean z2 = p15Var.f26633c;
                    if (z) {
                        te4.m10199W(te4Var, z2, 2);
                    } else {
                        te4.m10200Y(te4Var, z2, 2);
                    }
                }
            }
            kf5Var.m6253g();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m606h(te4 te4Var) {
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var2 = (te4) objArr[i2];
            if (z14.m12812k(te4Var2.m10215M(), Boolean.TRUE) && !te4Var2.f33839Y) {
                if (((oa1) this.f1682e).m7918o(te4Var2)) {
                    te4Var2.m10216N();
                }
                m606h(te4Var2);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m607i(te4 te4Var, boolean z) {
        if (!this.f1679b) {
            sy3.m9965b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? te4Var.f33829O.f40187e : te4Var.m10248q()) {
            sy3.m9964a("node not yet measured");
        }
        m608j(te4Var, z);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:51:0x0078 A[SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public final void m608j(te4 te4Var, boolean z) throws Throwable {
        ev4 ev4Var;
        ue4 ue4Var;
        boolean zM5465u;
        xe4 xe4Var;
        boolean zM10248q;
        boolean zM10248q2;
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var2 = (te4) objArr[i2];
            re4 re4Var = re4.f30359i;
            if (z) {
                if (te4Var2.m10250s() == re4Var || ((ev4Var = te4Var2.f33829O.f40199q) != null && (ue4Var = ev4Var.f8444A) != null && ue4Var.m10694e())) {
                    zM5465u = j15.m5465u(te4Var2);
                    xe4Var = te4Var2.f33829O;
                    if (zM5465u) {
                        if (xe4Var.f40187e) {
                            m607i(te4Var2, true);
                        } else {
                            m607i(te4Var2, true);
                        }
                    }
                    if (z) {
                        zM10248q = xe4Var.f40187e;
                    } else {
                        zM10248q = te4Var2.m10248q();
                    }
                    if (zM10248q) {
                        m616u(te4Var2, z);
                    }
                    if (z) {
                        zM10248q2 = xe4Var.f40187e;
                    } else {
                        zM10248q2 = te4Var2.m10248q();
                    }
                    if (!zM10248q2) {
                        m608j(te4Var2, z);
                    }
                }
            } else if (te4Var2.m10249r() == re4Var || te4Var2.f33829O.f40198p.f29736G.m10694e()) {
                zM5465u = j15.m5465u(te4Var2);
                xe4Var = te4Var2.f33829O;
                if (zM5465u && !z) {
                    if (xe4Var.f40187e || !((oa1) this.f1682e).m7918o(te4Var2)) {
                        m607i(te4Var2, true);
                    } else {
                        m616u(te4Var2, true);
                    }
                }
                if (z) {
                    zM10248q = xe4Var.f40187e;
                } else {
                    zM10248q = te4Var2.m10248q();
                }
                if (zM10248q) {
                    m616u(te4Var2, z);
                }
                if (z) {
                    zM10248q2 = xe4Var.f40187e;
                } else {
                    zM10248q2 = te4Var2.m10248q();
                }
                if (!zM10248q2) {
                    m608j(te4Var2, z);
                }
            }
        }
        if (z ? te4Var.f33829O.f40187e : te4Var.m10248q()) {
            m616u(te4Var, z);
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m609n(w73 w73Var) {
        boolean z;
        boolean z2;
        te4 te4Var;
        boolean z3;
        boolean zM616u;
        oa1 oa1Var = (oa1) this.f1682e;
        rg2 rg2Var = (rg2) oa1Var.f25076j;
        te4 te4Var2 = (te4) this.f1681d;
        if (!te4Var2.m10213K()) {
            sy3.m9964a("performMeasureAndLayout called with unattached root");
        }
        if (!te4Var2.m10214L()) {
            sy3.m9964a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f1679b) {
            sy3.m9964a("performMeasureAndLayout called during measure layout");
        }
        boolean z4 = false;
        if (((nl1) this.f1686i) != null) {
            this.f1679b = true;
            this.f1680c = true;
            try {
                if (oa1Var.m7893J()) {
                    z = false;
                    while (true) {
                        rg2 rg2Var2 = (rg2) oa1Var.f25078l;
                        ue8 ue8Var = (ue8) rg2Var2.f30433j;
                        rg2 rg2Var3 = (rg2) oa1Var.f25077k;
                        ue8 ue8Var2 = (ue8) rg2Var3.f30433j;
                        if (!((ue8) rg2Var.f30433j).isEmpty()) {
                            te4Var = (te4) ((ue8) rg2Var.f30433j).first();
                            rg2Var.m9280u(te4Var);
                            z3 = te4Var.f33847p != null;
                            z2 = false;
                        } else if (!ue8Var2.isEmpty()) {
                            te4Var = (te4) ue8Var2.first();
                            rg2Var3.m9280u(te4Var);
                            z3 = te4Var.f33847p != null;
                            z2 = true;
                        } else {
                            if (ue8Var.isEmpty()) {
                                break;
                            }
                            te4 te4Var3 = (te4) ue8Var.first();
                            rg2Var2.m9280u(te4Var3);
                            z2 = true;
                            te4Var = te4Var3;
                            z3 = false;
                        }
                        if (z2) {
                            zM616u = m615t(te4Var, z3);
                        } else {
                            zM616u = m616u(te4Var, z3);
                            if (te4Var.f33829O.f40188f) {
                                oa1Var.m7910d(te4Var, m24.f20718j);
                            }
                            if (te4Var.m10247p()) {
                                oa1Var.m7910d(te4Var, m24.f20720l);
                            }
                        }
                        if (te4Var == te4Var2 && zM616u) {
                            z = true;
                        }
                    }
                    if (w73Var != null) {
                        w73Var.mo240b();
                    }
                } else {
                    z = false;
                }
                this.f1679b = false;
                this.f1680c = false;
                z4 = z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.f1679b = false;
                    this.f1680c = false;
                    throw th2;
                }
            }
        }
        m602a();
        return z4;
    }

    /* JADX INFO: renamed from: o */
    public final void m610o(te4 te4Var, long j) {
        te4 te4Var2 = (te4) this.f1681d;
        boolean z = te4Var.f33839Y;
        xe4 xe4Var = te4Var.f33829O;
        if (z) {
            return;
        }
        if (te4Var == te4Var2) {
            sy3.m9964a("measureAndLayout called on root");
        }
        if (!te4Var2.m10213K()) {
            sy3.m9964a("performMeasureAndLayout called with unattached root");
        }
        if (!te4Var2.m10214L()) {
            sy3.m9964a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f1679b) {
            sy3.m9964a("performMeasureAndLayout called during measure layout");
        }
        if (((nl1) this.f1686i) != null) {
            this.f1679b = true;
            this.f1680c = false;
            try {
                oa1 oa1Var = (oa1) this.f1682e;
                ((rg2) oa1Var.f25076j).m9280u(te4Var);
                ((rg2) oa1Var.f25077k).m9280u(te4Var);
                ((rg2) oa1Var.f25078l).m9280u(te4Var);
                if ((m597e(te4Var, new nl1(j)) || xe4Var.f40188f) && z14.m12812k(te4Var.m10215M(), Boolean.TRUE)) {
                    te4Var.m10216N();
                }
                m606h(te4Var);
                if (te4Var.f33825K == re4.f30361k) {
                    te4Var.m10232e();
                }
                boolean zM9125B0 = xe4Var.f40198p.m9125B0(j);
                te4 te4VarM10252u = te4Var.m10252u();
                if (zM9125B0 && te4VarM10252u != null) {
                    if (te4Var.m10249r() == re4.f30359i) {
                        te4.m10200Y(te4VarM10252u, false, 3);
                    } else if (te4Var.m10249r() == re4.f30360j) {
                        te4VarM10252u.m10225X(false);
                    }
                }
                if (te4Var.m10247p() && te4Var.m10214L()) {
                    te4Var.m10223U();
                    d65 d65Var = (d65) this.f1683f;
                    if (te4Var.f33838X > 0) {
                        ((kf5) d65Var.f5580j).m6248b(te4Var);
                        te4Var.f33837W = true;
                    }
                }
                m605g();
                this.f1679b = false;
                this.f1680c = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.f1679b = false;
                    this.f1680c = false;
                    throw th2;
                }
            }
        }
        m602a();
    }

    /* JADX INFO: renamed from: p */
    public final void m611p() {
        te4 te4Var = (te4) this.f1681d;
        oa1 oa1Var = (oa1) this.f1682e;
        if (oa1Var.m7893J()) {
            if (!te4Var.m10213K()) {
                sy3.m9964a("performMeasureAndLayout called with unattached root");
            }
            if (!te4Var.m10214L()) {
                sy3.m9964a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f1679b) {
                sy3.m9964a("performMeasureAndLayout called during measure layout");
            }
            if (((nl1) this.f1686i) != null) {
                this.f1679b = true;
                this.f1680c = false;
                try {
                    if ((((ue8) ((rg2) oa1Var.f25078l).f30433j).isEmpty() || ((ue8) ((rg2) oa1Var.f25076j).f30433j).isEmpty()) ? false : true) {
                        if (te4Var.f33847p != null) {
                            m618w(te4Var, true);
                        } else {
                            m617v(te4Var);
                        }
                    }
                    m618w(te4Var, false);
                    this.f1679b = false;
                    this.f1680c = false;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.f1679b = false;
                        this.f1680c = false;
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m612q(ku7 ku7Var) {
        ks7 ks7Var = (ks7) this.f1682e;
        ku7Var.getClass();
        qu7 qu7VarMo2194W = ku7Var.mo2194W("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (qu7VarMo2194W.mo2568U() && qu7VarMo2194W.getLong(0) == 0) {
                z = true;
            }
            kf2.m6232l(qu7VarMo2194W, null);
            ks7Var.mo2235a(ku7Var);
            if (!z) {
                js7 js7VarMo2241g = ks7Var.mo2241g(ku7Var);
                if (!js7VarMo2241g.f16746b) {
                    b85.m953w(js7VarMo2241g.f16745a, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            m620y(ku7Var);
            ks7Var.mo2237c(ku7Var);
            Iterator it = ((List) this.f1683f).iterator();
            while (it.hasNext()) {
                ((yr7) it.next()).getClass();
                if (ku7Var instanceof ko8) {
                    ((ko8) ku7Var).f18386i.getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kf2.m6232l(qu7VarMo2194W, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:82:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[LOOP:2: B:9:0x002b->B:86:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x007f A[SYNTHETIC] */
    /* JADX INFO: renamed from: r */
    public final void m613r(ku7 ku7Var, int i, int i2) {
        ox5 ox5Var;
        Iterable iterable;
        Iterator it;
        boolean z;
        int iIntValue;
        ks7 ks7Var = (ks7) this.f1682e;
        ku7Var.getClass();
        sx1 sx1Var = (sx1) this.f1681d;
        LinkedHashMap linkedHashMap = (LinkedHashMap) sx1Var.f32997d.f1944i;
        if (i == i2) {
            iterable = wn2.f38991i;
        } else {
            boolean z2 = i2 > i;
            ArrayList arrayList = new ArrayList();
            int i3 = i;
            while (true) {
                if (z2) {
                    if (i3 < i2) {
                        TreeMap treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                        if (treeMap != null) {
                            ox5Var = new ox5(treeMap, treeMap.descendingKeySet());
                        } else {
                            ox5Var = null;
                        }
                        if (ox5Var != null) {
                            Map map = (Map) ox5Var.f26456i;
                            it = ((Iterable) ox5Var.f26457j).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                iIntValue = ((Number) it.next()).intValue();
                                if (!z2) {
                                    if (i2 <= iIntValue && iIntValue < i3) {
                                        Object obj = map.get(Integer.valueOf(iIntValue));
                                        obj.getClass();
                                        arrayList.add(obj);
                                        z = true;
                                        i3 = iIntValue;
                                        break;
                                        break;
                                    }
                                } else if (i3 + 1 <= iIntValue && iIntValue <= i2) {
                                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                                    obj2.getClass();
                                    arrayList.add(obj2);
                                    z = true;
                                    i3 = iIntValue;
                                    break;
                                }
                            }
                            if (!z) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                } else if (i3 > i2) {
                    TreeMap treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                    if (treeMap2 == null) {
                        ox5Var = null;
                    } else {
                        ox5Var = new ox5(treeMap2, treeMap2.keySet());
                    }
                    if (ox5Var != null) {
                        Map map2 = (Map) ox5Var.f26456i;
                        it = ((Iterable) ox5Var.f26457j).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z = false;
                                break;
                                break;
                            }
                            iIntValue = ((Number) it.next()).intValue();
                            if (!z2) {
                                if (i3 + 1 <= iIntValue) {
                                    continue;
                                }
                            } else if (i2 <= iIntValue) {
                                continue;
                            }
                        }
                        if (!z) {
                        }
                    }
                    iterable = null;
                } else {
                    iterable = arrayList;
                }
            }
        }
        if (iterable == null) {
            sx1Var.getClass();
            if (!sx1Var.f33002i.contains(Integer.valueOf(i))) {
                throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
            ks7Var.mo2236b(ku7Var);
            Iterator it2 = ((List) this.f1683f).iterator();
            while (it2.hasNext()) {
                ((yr7) it2.next()).getClass();
                if (ku7Var instanceof ko8) {
                    ((ko8) ku7Var).f18386i.getClass();
                }
            }
            ks7Var.mo2235a(ku7Var);
            return;
        }
        ks7Var.mo2240f(ku7Var);
        Iterator it3 = iterable.iterator();
        while (it3.hasNext()) {
            byte b = ((gs7) it3.next()).f11756c;
            ku7Var.getClass();
            switch (b) {
                case 0:
                    cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `library_overview` (`owner` TEXT NOT NULL, `likedTracksCount` INTEGER NOT NULL, PRIMARY KEY(`owner`))");
                    cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `library_overview_item` (`owner` TEXT NOT NULL, `position` INTEGER NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`owner`, `position`), FOREIGN KEY(`owner`) REFERENCES `library_overview`(`owner`) ON UPDATE NO ACTION ON DELETE CASCADE)");
                    break;
                case 1:
                    cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `offline_track_metadata` (`owner` TEXT NOT NULL, `platform` TEXT NOT NULL, `songId` TEXT NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`owner`, `platform`, `songId`))");
                    break;
                case 2:
                    cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `playlist_download_manifest` (`owner` TEXT NOT NULL, `platform` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`owner`, `platform`, `playlistId`))");
                    cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS `playlist_download_track` (`owner` TEXT NOT NULL, `collectionPlatform` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `platform` TEXT NOT NULL, `songId` TEXT NOT NULL, `position` INTEGER NOT NULL, `payload` TEXT NOT NULL, PRIMARY KEY(`owner`, `collectionPlatform`, `playlistId`, `platform`, `songId`), FOREIGN KEY(`owner`, `collectionPlatform`, `playlistId`) REFERENCES `playlist_download_manifest`(`owner`, `platform`, `playlistId`) ON UPDATE NO ACTION ON DELETE CASCADE)");
                    break;
                default:
                    cr4.m2073i(ku7Var, "ALTER TABLE `playlist_download_track` RENAME TO `playlist_download_track_v2`");
                    cr4.m2073i(ku7Var, "ALTER TABLE `playlist_download_manifest` RENAME TO `playlist_download_manifest_v2`");
                    cr4.m2073i(ku7Var, "CREATE TABLE `playlist_download_manifest` (`owner` TEXT NOT NULL, `platform` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `payload` TEXT NOT NULL, `collectionType` TEXT NOT NULL, `albumPayload` TEXT, PRIMARY KEY(`owner`, `collectionType`, `platform`, `playlistId`))");
                    cr4.m2073i(ku7Var, "CREATE TABLE `playlist_download_track` (`owner` TEXT NOT NULL, `collectionPlatform` TEXT NOT NULL, `playlistId` TEXT NOT NULL, `platform` TEXT NOT NULL, `songId` TEXT NOT NULL, `position` INTEGER NOT NULL, `payload` TEXT NOT NULL, `collectionType` TEXT NOT NULL, PRIMARY KEY(`owner`, `collectionType`, `collectionPlatform`, `playlistId`, `platform`, `songId`), FOREIGN KEY(`owner`, `collectionType`, `collectionPlatform`, `playlistId`) REFERENCES `playlist_download_manifest`(`owner`, `collectionType`, `platform`, `playlistId`) ON UPDATE NO ACTION ON DELETE CASCADE)");
                    cr4.m2073i(ku7Var, "INSERT INTO `playlist_download_manifest` (`owner`, `platform`, `playlistId`, `payload`, `collectionType`, `albumPayload`) SELECT `owner`, `platform`, `playlistId`, `payload`, 'playlist', NULL FROM `playlist_download_manifest_v2`");
                    cr4.m2073i(ku7Var, "INSERT INTO `playlist_download_track` (`owner`, `collectionPlatform`, `playlistId`, `platform`, `songId`, `position`, `payload`, `collectionType`) SELECT `owner`, `collectionPlatform`, `playlistId`, `platform`, `songId`, `position`, `payload`, 'playlist' FROM `playlist_download_track_v2`");
                    cr4.m2073i(ku7Var, "DROP TABLE `playlist_download_track_v2`");
                    cr4.m2073i(ku7Var, "DROP TABLE `playlist_download_manifest_v2`");
                    break;
            }
        }
        js7 js7VarMo2241g = ks7Var.mo2241g(ku7Var);
        if (!js7VarMo2241g.f16746b) {
            b85.m953w(js7VarMo2241g.f16745a, "Migration didn't properly handle: ");
        } else {
            ks7Var.mo2239e(ku7Var);
            m620y(ku7Var);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m614s(ku7 ku7Var) throws Throwable {
        Object oq7Var;
        ku7Var.getClass();
        ks7 ks7Var = (ks7) this.f1682e;
        qu7 qu7VarMo2194W = ku7Var.mo2194W("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = qu7VarMo2194W.mo2568U() && qu7VarMo2194W.getLong(0) != 0;
            kf2.m6232l(qu7VarMo2194W, null);
            if (z) {
                qu7 qu7VarMo2194W2 = ku7Var.mo2194W("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strMo2567G = qu7VarMo2194W2.mo2568U() ? qu7VarMo2194W2.mo2567G(0) : null;
                    kf2.m6232l(qu7VarMo2194W2, null);
                    if (!ks7Var.f18544b.equals(strMo2567G) && !ks7Var.f18545c.equals(strMo2567G)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + ks7Var.f18544b + ", found: " + strMo2567G).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        kf2.m6232l(qu7VarMo2194W2, th);
                        throw th2;
                    }
                }
            } else {
                cr4.m2073i(ku7Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    js7 js7VarMo2241g = ks7Var.mo2241g(ku7Var);
                    if (!js7VarMo2241g.f16746b) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + js7VarMo2241g.f16745a).toString());
                    }
                    ks7Var.mo2239e(ku7Var);
                    m620y(ku7Var);
                    oq7Var = dc9.f5870a;
                    if (!(oq7Var instanceof oq7)) {
                        cr4.m2073i(ku7Var, "END TRANSACTION");
                    }
                    Throwable thM9410a = rq7.m9410a(oq7Var);
                    if (thM9410a != null) {
                        cr4.m2073i(ku7Var, "ROLLBACK TRANSACTION");
                        throw thM9410a;
                    }
                } catch (Throwable th3) {
                    oq7Var = new oq7(th3);
                }
            }
            ks7Var.mo2238d(ku7Var);
            for (yr7 yr7Var : (List) this.f1683f) {
                yr7Var.getClass();
                if (ku7Var instanceof ko8) {
                    m33 m33Var = ((ko8) ku7Var).f18386i;
                    m33Var.getClass();
                    yr7Var.f42279a.mo37c(m33Var);
                }
            }
            this.f1679b = true;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                kf2.m6232l(qu7VarMo2194W, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m615t(te4 te4Var, boolean z) {
        nl1 nl1Var;
        te4 te4Var2 = (te4) this.f1681d;
        boolean z2 = te4Var.f33839Y;
        xe4 xe4Var = te4Var.f33829O;
        boolean zM597e = false;
        if (!z2 && m601m(te4Var)) {
            if (te4Var == te4Var2) {
                nl1Var = (nl1) this.f1686i;
                nl1Var.getClass();
            } else {
                nl1Var = null;
            }
            if (z) {
                zM597e = xe4Var.f40187e ? m597e(te4Var, nl1Var) : false;
                if ((zM597e || xe4Var.f40188f) && z14.m12812k(te4Var.m10215M(), Boolean.TRUE)) {
                    te4Var.m10216N();
                }
            } else {
                boolean zM598f = te4Var.m10248q() ? m598f(te4Var, nl1Var) : false;
                if (te4Var.m10247p()) {
                    if (te4Var != te4Var2) {
                        te4 te4VarM10252u = te4Var.m10252u();
                        if (te4VarM10252u != null && te4VarM10252u.m10214L() && xe4Var.f40198p.f29732C) {
                            te4Var.m10223U();
                        }
                    } else {
                        if (te4Var.f33825K == re4.f30361k) {
                            te4Var.m10234f();
                        }
                        te4 te4VarM10252u2 = te4Var.m10252u();
                        k36.m5998j(te4VarM10252u2 != null ? ((yy3) te4VarM10252u2.f33828N.f13141d).f40909x : we4.m11489a(te4Var).getPlacementScope(), xe4Var.f40198p, 0, 0);
                    }
                    d65 d65Var = (d65) this.f1683f;
                    if (te4Var.f33838X > 0) {
                        ((kf5) d65Var.f5580j).m6248b(te4Var);
                        te4Var.f33837W = true;
                    }
                }
                zM597e = zM598f;
            }
            m605g();
        }
        return zM597e;
    }

    public final String toString() {
        switch (this.f1678a) {
            case 0:
                Map map = (Map) this.f1686i;
                Long l = (Long) this.f1685h;
                Long l2 = (Long) this.f1684g;
                Long l3 = (Long) this.f1683f;
                Long l4 = (Long) this.f1682e;
                ArrayList arrayList = new ArrayList();
                if (this.f1679b) {
                    arrayList.add("isRegularFile");
                }
                if (this.f1680c) {
                    arrayList.add("isDirectory");
                }
                if (l4 != null) {
                    arrayList.add("byteCount=" + l4.longValue());
                }
                if (l3 != null) {
                    arrayList.add("createdAt=" + l3.longValue());
                }
                if (l2 != null) {
                    arrayList.add("lastModifiedAt=" + l2.longValue());
                }
                if (l != null) {
                    arrayList.add("lastAccessedAt=" + l.longValue());
                }
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return xb1.m12066q0(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m616u(te4 te4Var, boolean z) throws Throwable {
        nl1 nl1Var;
        boolean zM598f = false;
        if (!te4Var.f33839Y && m601m(te4Var)) {
            if (te4Var == ((te4) this.f1681d)) {
                nl1Var = (nl1) this.f1686i;
                nl1Var.getClass();
            } else {
                nl1Var = null;
            }
            if (z) {
                if (te4Var.f33829O.f40187e) {
                    zM598f = m597e(te4Var, nl1Var);
                }
            } else if (te4Var.m10248q()) {
                zM598f = m598f(te4Var, nl1Var);
            }
            m605g();
        }
        return zM598f;
    }

    /* JADX INFO: renamed from: v */
    public final void m617v(te4 te4Var) throws Throwable {
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var2 = (te4) objArr[i2];
            if (te4Var2.m10249r() == re4.f30359i || te4Var2.f33829O.f40198p.f29736G.m10694e()) {
                if (j15.m5465u(te4Var2)) {
                    m618w(te4Var2, true);
                } else {
                    m617v(te4Var2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m618w(te4 te4Var, boolean z) throws Throwable {
        nl1 nl1Var;
        if (te4Var.f33839Y) {
            return;
        }
        if (te4Var == ((te4) this.f1681d)) {
            nl1Var = (nl1) this.f1686i;
            nl1Var.getClass();
        } else {
            nl1Var = null;
        }
        if (z) {
            m597e(te4Var, nl1Var);
        } else {
            m598f(te4Var, nl1Var);
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m619x(te4 te4Var, boolean z) {
        int iOrdinal = te4Var.f33829O.f40186d.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                ((kf5) this.f1685h).m6248b(new p15(te4Var, false, z));
            } else {
                if (iOrdinal != 4) {
                    fr2.m3615n();
                    return false;
                }
                if (!te4Var.m10248q() || z) {
                    te4Var.f33829O.f40198p.f29733D = true;
                    if (!te4Var.f33839Y && (te4Var.m10214L() || m600l(te4Var))) {
                        te4 te4VarM10252u = te4Var.m10252u();
                        if (te4VarM10252u == null || !te4VarM10252u.m10248q()) {
                            ((oa1) this.f1682e).m7910d(te4Var, m24.f20719k);
                        }
                        if (!this.f1680c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public final void m620y(ku7 ku7Var) {
        cr4.m2073i(ku7Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        cr4.m2073i(ku7Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((ks7) this.f1682e).f18544b + "')");
    }

    /* JADX INFO: renamed from: z */
    public final void m621z(long j) {
        te4 te4Var = (te4) this.f1681d;
        nl1 nl1Var = (nl1) this.f1686i;
        if (nl1Var == null ? false : nl1.m7597b(nl1Var.f24018a, j)) {
            return;
        }
        if (this.f1679b) {
            sy3.m9964a("updateRootConstraints called while measuring");
        }
        this.f1686i = new nl1(j);
        boolean zM10213K = te4Var.m10213K();
        xe4 xe4Var = te4Var.f33829O;
        if (zM10213K) {
            te4 te4Var2 = te4Var.f33847p;
            if (te4Var2 != null) {
                xe4Var.f40187e = true;
            }
            xe4Var.f40198p.f29733D = true;
            ((oa1) this.f1682e).m7910d(te4Var, te4Var2 != null ? m24.f20717i : m24.f20719k);
        }
    }

    public au2(sx1 sx1Var, oa7 oa7Var, zh6 zh6Var) {
        this.f1678a = (byte) 2;
        this.f1681d = sx1Var;
        this.f1682e = new xr7(-1, "", "");
        ArrayList arrayList = sx1Var.f32998e;
        this.f1683f = arrayList;
        xb1.m12074y0(arrayList, new yr7(new j17(this, (byte) 12)));
        Executor executor = sx1Var.f33000g;
        Executor executor2 = sx1Var.f33001h;
        executor.getClass();
        executor2.getClass();
        throw new ym5(0);
    }

    public au2(te4 te4Var) {
        this.f1678a = (byte) 1;
        this.f1681d = te4Var;
        this.f1682e = new oa1((byte) 21);
        this.f1683f = new d65((byte) 19);
        this.f1684g = new kf5(0, new te4[16]);
        this.f1685h = new kf5(0, new p15[16]);
    }

    public au2(boolean z, boolean z2, hz5 hz5Var, Long l, Long l2, Long l3, Long l4, Map map) {
        this.f1678a = (byte) 0;
        map.getClass();
        this.f1679b = z;
        this.f1680c = z2;
        this.f1681d = hz5Var;
        this.f1682e = l;
        this.f1683f = l2;
        this.f1684g = l3;
        this.f1685h = l4;
        this.f1686i = s05.m9497L(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ au2(boolean z, boolean z2, hz5 hz5Var, Long l, Long l2, Long l3, Long l4) {
        this(z, z2, hz5Var, l, l2, l3, l4, xn2.f40641i);
        this.f1678a = (byte) 0;
    }
}
