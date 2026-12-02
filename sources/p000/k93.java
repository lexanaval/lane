package p000;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k93 {

    /* JADX INFO: renamed from: A */
    public int f17451A;

    /* JADX INFO: renamed from: B */
    public int f17452B;

    /* JADX INFO: renamed from: C */
    public boolean f17453C;

    /* JADX INFO: renamed from: D */
    public final j93 f17454D;

    /* JADX INFO: renamed from: E */
    public final ArrayList f17455E;

    /* JADX INFO: renamed from: F */
    public boolean f17456F;

    /* JADX INFO: renamed from: G */
    public fc8 f17457G;

    /* JADX INFO: renamed from: H */
    public gc8 f17458H;

    /* JADX INFO: renamed from: I */
    public jc8 f17459I;

    /* JADX INFO: renamed from: J */
    public boolean f17460J;

    /* JADX INFO: renamed from: K */
    public n16 f17461K;

    /* JADX INFO: renamed from: L */
    public q71 f17462L;

    /* JADX INFO: renamed from: M */
    public final ui1 f17463M;

    /* JADX INFO: renamed from: N */
    public e93 f17464N;

    /* JADX INFO: renamed from: O */
    public lw2 f17465O;

    /* JADX INFO: renamed from: P */
    public t98 f17466P;

    /* JADX INFO: renamed from: Q */
    public final fj1 f17467Q;

    /* JADX INFO: renamed from: R */
    public final qo1 f17468R;

    /* JADX INFO: renamed from: S */
    public boolean f17469S;

    /* JADX INFO: renamed from: T */
    public long f17470T;

    /* JADX INFO: renamed from: U */
    public l93 f17471U;

    /* JADX INFO: renamed from: a */
    public final lb9 f17472a;

    /* JADX INFO: renamed from: b */
    public final cj1 f17473b;

    /* JADX INFO: renamed from: c */
    public final gc8 f17474c;

    /* JADX INFO: renamed from: d */
    public final af5 f17475d;

    /* JADX INFO: renamed from: e */
    public final q71 f17476e;

    /* JADX INFO: renamed from: f */
    public final q71 f17477f;

    /* JADX INFO: renamed from: g */
    public final jl9 f17478g;

    /* JADX INFO: renamed from: h */
    public final hj1 f17479h;

    /* JADX INFO: renamed from: j */
    public n93 f17481j;

    /* JADX INFO: renamed from: k */
    public int f17482k;

    /* JADX INFO: renamed from: l */
    public int f17483l;

    /* JADX INFO: renamed from: m */
    public int f17484m;

    /* JADX INFO: renamed from: o */
    public int[] f17486o;

    /* JADX INFO: renamed from: p */
    public ae5 f17487p;

    /* JADX INFO: renamed from: q */
    public boolean f17488q;

    /* JADX INFO: renamed from: r */
    public boolean f17489r;

    /* JADX INFO: renamed from: v */
    public ce5 f17493v;

    /* JADX INFO: renamed from: w */
    public boolean f17494w;

    /* JADX INFO: renamed from: y */
    public boolean f17496y;

    /* JADX INFO: renamed from: i */
    public final ArrayList f17480i = new ArrayList();

    /* JADX INFO: renamed from: n */
    public final y04 f17485n = new y04((byte) 1);

    /* JADX INFO: renamed from: s */
    public final ArrayList f17490s = new ArrayList();

    /* JADX INFO: renamed from: t */
    public final y04 f17491t = new y04((byte) 1);

    /* JADX INFO: renamed from: u */
    public n16 f17492u = n16.f23114l;

    /* JADX INFO: renamed from: x */
    public final y04 f17495x = new y04((byte) 1);

    /* JADX INFO: renamed from: z */
    public int f17497z = -1;

    public k93(lb9 lb9Var, cj1 cj1Var, gc8 gc8Var, af5 af5Var, q71 q71Var, q71 q71Var2, jl9 jl9Var, hj1 hj1Var) {
        this.f17472a = lb9Var;
        this.f17473b = cj1Var;
        this.f17474c = gc8Var;
        this.f17475d = af5Var;
        this.f17476e = q71Var;
        this.f17477f = q71Var2;
        this.f17478g = jl9Var;
        this.f17479h = hj1Var;
        this.f17453C = cj1Var.mo1753f() || cj1Var.mo1751d();
        this.f17454D = new j93(this, (byte) 0);
        this.f17455E = new ArrayList();
        fc8 fc8VarM4014f = gc8Var.m4014f();
        fc8VarM4014f.m3388c();
        this.f17457G = fc8VarM4014f;
        gc8 gc8Var2 = new gc8();
        if (cj1Var.mo1753f()) {
            gc8Var2.m4013c();
        }
        if (cj1Var.mo1751d()) {
            gc8Var2.f10872s = new ce5();
        }
        this.f17458H = gc8Var2;
        jc8 jc8VarM4015g = gc8Var2.m4015g();
        jc8VarM4015g.m5587e(true);
        this.f17459I = jc8VarM4015g;
        this.f17463M = new ui1(this, q71Var);
        fc8 fc8VarM4014f2 = this.f17458H.m4014f();
        try {
            e93 e93VarM3386a = fc8VarM4014f2.m3386a(0);
            fc8VarM4014f2.m3388c();
            this.f17464N = e93VarM3386a;
            this.f17465O = new lw2();
            this.f17467Q = new fj1(this);
            qo1 qo1VarMo1757j = cj1Var.mo1757j();
            qo1 qo1VarM6037C = m6037C();
            this.f17468R = qo1VarMo1757j.mo88J(qo1VarM6037C == null ? tn2.f34412i : qo1VarM6037C);
        } catch (Throwable th) {
            fc8VarM4014f2.m3388c();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0191  */
    /* JADX WARN: Code duplicated, block: B:129:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0186  */
    /* JADX WARN: Code duplicated, block: B:97:0x0188  */
    /* JADX INFO: renamed from: S */
    public static final int m6034S(k93 k93Var, int i, boolean z, int i2) throws Throwable {
        int i3;
        boolean z2;
        int i4;
        long[] jArr;
        int i5;
        int i6;
        fc8 fc8Var;
        fc8 fc8Var2 = k93Var.f17457G;
        int i7 = 0;
        if (fc8Var2.m3395j(i)) {
            int iM3394i = fc8Var2.m3394i(i);
            Object objM3401p = fc8Var2.m3401p(fc8Var2.f9200b, i);
            if (iM3394i == 206 && z14.m12812k(objM3401p, xi1.f40346e)) {
                Object objM3393h = fc8Var2.m3393h(i, 0);
                o93 o93Var = objM3393h instanceof o93 ? (o93) objM3393h : null;
                yl7 yl7Var = o93Var != null ? o93Var.f25019a : null;
                h93 h93Var = yl7Var instanceof h93 ? (h93) yl7Var : null;
                if (h93Var != null) {
                    ye5 ye5Var = h93Var.f12399i.f14095e;
                    Object[] objArr = ye5Var.f41744b;
                    long[] jArr2 = ye5Var.f41743a;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j = jArr2[i8];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8;
                                int i10 = 8 - ((~(i8 - length)) >>> 31);
                                int i11 = i7;
                                while (i11 < i10) {
                                    if ((255 & j) < 128) {
                                        k93 k93Var2 = (k93) objArr[(i8 << 3) + i11];
                                        gc8 gc8Var = k93Var2.f17474c;
                                        if (gc8Var.f10863j <= 0 || (gc8Var.f10862i[1] & 67108864) == 0) {
                                            i6 = i7;
                                        } else {
                                            hj1 hj1Var = k93Var2.f17479h;
                                            synchronized (hj1Var.f12876l) {
                                                try {
                                                    hj1Var.m4556p();
                                                    xe5 xe5Var = hj1Var.f12886v;
                                                    hj1Var.f12886v = i15.m4839i();
                                                    try {
                                                        hj1Var.f12871D.m6077i0(xe5Var);
                                                    } catch (Throwable th) {
                                                        hj1Var.f12886v = xe5Var;
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            q71 q71Var = new q71();
                                            k93Var2.f17462L = q71Var;
                                            fc8 fc8VarM4014f = k93Var2.f17474c.m4014f();
                                            try {
                                                k93Var2.f17457G = fc8VarM4014f;
                                                ui1 ui1Var = k93Var2.f17463M;
                                                q71 q71Var2 = ui1Var.f35686b;
                                                try {
                                                    ui1Var.f35686b = q71Var;
                                                    k93Var2.m6052R(0);
                                                    ui1 ui1Var2 = k93Var2.f17463M;
                                                    ui1Var2.m10716b();
                                                    try {
                                                        if (ui1Var2.f35687c) {
                                                            fc8Var = fc8VarM4014f;
                                                            try {
                                                                ui1Var2.f35686b.f28453G.m10809N(lu5.f20397c);
                                                                if (ui1Var2.f35687c) {
                                                                    ui1Var2.m10718d(false);
                                                                    ui1Var2.m10718d(false);
                                                                    ui1Var2.f35686b.f28453G.m10809N(vt5.f37558c);
                                                                    i6 = 0;
                                                                    ui1Var2.f35687c = false;
                                                                }
                                                                ui1Var.f35686b = q71Var2;
                                                                fc8Var.m3388c();
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                ui1Var.f35686b = q71Var2;
                                                                throw th;
                                                            }
                                                        } else {
                                                            fc8Var = fc8VarM4014f;
                                                        }
                                                        ui1Var.f35686b = q71Var2;
                                                        fc8Var.m3388c();
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        fc8Var.m3388c();
                                                        throw th;
                                                    }
                                                    i6 = 0;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    fc8Var = fc8VarM4014f;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                fc8Var = fc8VarM4014f;
                                            }
                                        }
                                        k93Var.f17473b.mo1765r(k93Var2.f17479h);
                                    } else {
                                        jArr2 = jArr2;
                                        i6 = i7;
                                        i9 = i9;
                                    }
                                    j >>= i9;
                                    i11++;
                                    i9 = i9;
                                    i7 = i6;
                                    jArr2 = jArr2;
                                }
                                jArr = jArr2;
                                i5 = i7;
                                if (i10 != i9) {
                                    break;
                                }
                            } else {
                                jArr = jArr2;
                                i5 = i7;
                            }
                            if (i8 == length) {
                                break;
                            }
                            i8++;
                            i7 = i5;
                            jArr2 = jArr;
                        }
                    }
                }
                return fc8Var2.m3400o(i);
            }
            i3 = 1;
            if (!fc8Var2.m3397l(i)) {
                return fc8Var2.m3400o(i);
            }
        } else {
            i3 = 1;
            if (fc8Var2.m3389d(i)) {
                int i12 = fc8Var2.f9200b[(i * 5) + 3] + i;
                int iM6034S = 0;
                for (int i13 = i + 1; i13 < i12; i13 += fc8Var2.f9200b[(i13 * 5) + 3]) {
                    boolean zM3397l = fc8Var2.m3397l(i13);
                    if (zM3397l) {
                        k93Var.f17463M.m10717c();
                        ui1 ui1Var3 = k93Var.f17463M;
                        Object objM3399n = fc8Var2.m3399n(i13);
                        ui1Var3.m10717c();
                        ui1Var3.f35692h.add(objM3399n);
                    } else {
                        if (!z) {
                            z2 = false;
                        }
                        if (zM3397l) {
                            i4 = 0;
                        } else {
                            i4 = i2 + iM6034S;
                        }
                        iM6034S += m6034S(k93Var, i13, z2, i4);
                        if (zM3397l) {
                            k93Var.f17463M.m10717c();
                            k93Var.f17463M.m10715a();
                        }
                    }
                    z2 = true;
                    if (zM3397l) {
                        i4 = 0;
                    } else {
                        i4 = i2 + iM6034S;
                    }
                    iM6034S += m6034S(k93Var, i13, z2, i4);
                    if (zM3397l) {
                        k93Var.f17463M.m10717c();
                        k93Var.f17463M.m10715a();
                    }
                }
                if (!fc8Var2.m3397l(i)) {
                    return iM6034S;
                }
            } else if (!fc8Var2.m3397l(i)) {
                return fc8Var2.m3400o(i);
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: A */
    public final hj7 m6035A() {
        if (this.f17451A != 0) {
            return null;
        }
        ArrayList arrayList = this.f17455E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (hj7) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m6036B() {
        if (!m6039E() || this.f17494w) {
            return true;
        }
        hj7 hj7VarM6035A = m6035A();
        return (hj7VarM6035A == null || (hj7VarM6035A.f12918b & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: C */
    public final fj1 m6037C() {
        if (this.f17473b.mo1758k()) {
            return this.f17467Q;
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m6038D() {
        return this.f17469S;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m6039E() {
        hj7 hj7VarM6035A;
        return (this.f17469S || this.f17496y || this.f17494w || (hj7VarM6035A = m6035A()) == null || (hj7VarM6035A.f12918b & 8) != 0) ? false : true;
    }

    /* JADX INFO: renamed from: F */
    public final void m6040F(ArrayList arrayList) {
        k93 k93Var = this;
        q71 q71Var = k93Var.f17477f;
        ui1 ui1Var = k93Var.f17463M;
        q71 q71Var2 = ui1Var.f35686b;
        try {
            ui1Var.f35686b = q71Var;
            q71Var.f28453G.m10809N(ju5.f16792c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ox5 ox5Var = (ox5) arrayList.get(i);
                ad5 ad5Var = (ad5) ox5Var.f26456i;
                ad5Var.getClass();
                e93 e93VarM6758k = ld0.m6758k(null);
                gc8 gc8VarM4969a = ic8.m4969a(null);
                int iM4012a = gc8VarM4969a.m4012a(e93VarM6758k);
                u04 u04Var = new u04();
                ui1Var.m10716b();
                uu5 uu5Var = ui1Var.f35686b.f28453G;
                uu5Var.m10809N(st5.f32850c);
                gp4.m4231J(uu5Var, 0, u04Var, 1, e93VarM6758k);
                if (gc8VarM4969a == k93Var.f17458H) {
                    if (!k93Var.f17459I.f16052w) {
                        xi1.m12177a("Check failed");
                    }
                    k93Var.m6098x();
                }
                fc8 fc8VarM4014f = gc8VarM4969a.m4014f();
                try {
                    fc8VarM4014f.m3403r(iM4012a);
                    ui1Var.f35690f = iM4012a;
                    q71 q71Var3 = new q71();
                    k93Var.m6046L(null, null, null, wn2.f38991i, new C0053bc(k93Var, q71Var3, fc8VarM4014f, ad5Var));
                    q71 q71Var4 = ui1Var.f35686b;
                    q71Var4.getClass();
                    if (!q71Var3.f28453G.m10808M()) {
                        uu5 uu5Var2 = q71Var4.f28453G;
                        uu5Var2.m10809N(ot5.f26214c);
                        gp4.m4231J(uu5Var2, 0, q71Var3, 1, u04Var);
                    }
                    fc8VarM4014f.m3388c();
                    ui1Var.f35686b.f28453G.m10809N(lu5.f20397c);
                    i++;
                    k93Var = this;
                } catch (Throwable th) {
                    fc8VarM4014f.m3388c();
                    throw th;
                }
            }
            ui1Var.m10716b();
            ui1Var.f35686b.f28453G.m10809N(wt5.f39276c);
            ui1Var.f35690f = 0;
            ui1Var.f35686b = q71Var2;
        } catch (Throwable th2) {
            ui1Var.f35686b = q71Var2;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m6041G(n16 n16Var, Object obj) {
        m6061a0(126665345, null);
        m6043I();
        m6085m0(obj);
        long j = this.f17470T;
        try {
            this.f17470T = 126665345L;
            if (this.f17469S) {
                jc8.m5562y(this.f17459I);
            }
            boolean z = (this.f17469S || z14.m12812k(this.f17457G.m3391f(), n16Var)) ? false : true;
            if (z) {
                m6049O(n16Var);
            }
            m6057X(202, 0, xi1.f40344c, n16Var);
            this.f17461K = null;
            boolean z2 = this.f17494w;
            this.f17494w = z;
            b04.m740D(new bh1(-59194059, true, new C0928z(obj, (byte) 25)), this);
            this.f17494w = z2;
            m6090p(false);
            this.f17461K = null;
            this.f17470T = j;
            m6090p(false);
        } catch (Throwable th) {
            try {
                r00.m9112s0(th, new g93(this, (byte) 2));
                throw th;
            } catch (Throwable th2) {
                m6090p(false);
                this.f17461K = null;
                this.f17470T = j;
                m6090p(false);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final Object m6042H(Object obj, Object obj2) {
        fc8 fc8Var = this.f17457G;
        int i = fc8Var.f9205g;
        Object objM11935J = C0863x8.m11935J(i < fc8Var.f9206h ? fc8Var.m3401p(fc8Var.f9200b, i) : null, obj, obj2);
        return objM11935J == null ? new c44(obj, obj2) : objM11935J;
    }

    /* JADX INFO: renamed from: I */
    public final Object m6043I() {
        boolean z = this.f17469S;
        C0769up c0769up = ti1.f33974a;
        if (!z) {
            Object objM3398m = this.f17457G.m3398m();
            if (!this.f17496y || (objM3398m instanceof zq7)) {
                return objM3398m;
            }
        } else if (this.f17489r) {
            xi1.m12177a("A call to createNode(), emitNode() or useNode() expected");
            return c0769up;
        }
        return c0769up;
    }

    /* JADX INFO: renamed from: J */
    public final List m6044J() {
        cj1 cj1Var = this.f17473b;
        bj1 bj1VarMo1755h = cj1Var.mo1755h();
        hj1 hj1Var = bj1VarMo1755h != null ? (hj1) bj1VarMo1755h : null;
        if (hj1Var != null) {
            gc8 gc8Var = hj1Var.f12878n;
            fc8 fc8VarM4014f = ic8.m4969a(gc8Var).m4014f();
            try {
                Integer numM6298u = kg3.m6298u(fc8VarM4014f, cj1Var, 0, fc8VarM4014f.f9201c);
                fc8VarM4014f.m3388c();
                if (numM6298u != null) {
                    fc8 fc8VarM4014f2 = ic8.m4969a(gc8Var).m4014f();
                    try {
                        return xb1.m12073x0(kg3.m6278O(fc8VarM4014f2, numM6298u.intValue(), 0), hj1Var.f12871D.m6044J());
                    } finally {
                        fc8VarM4014f2.m3388c();
                    }
                }
            } catch (Throwable th) {
                fc8VarM4014f.m3388c();
                throw th;
            }
        }
        return wn2.f38991i;
    }

    /* JADX INFO: renamed from: K */
    public final int m6045K(int i) {
        int iM3402q = this.f17457G.m3402q(i) + 1;
        int i2 = 0;
        while (iM3402q < i) {
            if (!this.f17457G.m3396k(iM3402q)) {
                i2++;
            }
            iM3402q += this.f17457G.f9200b[(iM3402q * 5) + 3];
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #1 {all -> 0x005c, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:10:0x0027, B:9:0x0024, B:13:0x002e, B:18:0x003a, B:20:0x0042, B:22:0x0048, B:23:0x004c, B:24:0x004d, B:26:0x0053, B:19:0x003e), top: B:34:0x0005, inners: #0 }] */
    /* JADX INFO: renamed from: L */
    public final Object m6046L(hj1 hj1Var, hj1 hj1Var2, Integer num, List list, w73 w73Var) {
        Object objMo240b;
        boolean z = this.f17456F;
        int i = this.f17482k;
        try {
            this.f17456F = true;
            this.f17482k = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ox5 ox5Var = (ox5) list.get(i2);
                hj7 hj7Var = (hj7) ox5Var.f26456i;
                Object obj = ox5Var.f26457j;
                if (obj != null) {
                    m6075h0(hj7Var, obj);
                } else {
                    m6075h0(hj7Var, null);
                }
            }
            if (hj1Var == null) {
                objMo240b = w73Var.mo240b();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (hj1Var2 == null || hj1Var2 == hj1Var || iIntValue < 0) {
                    objMo240b = w73Var.mo240b();
                } else {
                    hj1Var.f12890z = hj1Var2;
                    hj1Var.f12868A = iIntValue;
                    try {
                        objMo240b = w73Var.mo240b();
                        hj1Var.f12890z = null;
                        hj1Var.f12868A = 0;
                    } catch (Throwable th) {
                        hj1Var.f12890z = null;
                        hj1Var.f12868A = 0;
                        throw th;
                    }
                }
                if (objMo240b == null) {
                    objMo240b = w73Var.mo240b();
                }
            }
            this.f17456F = z;
            this.f17482k = i;
            return objMo240b;
        } catch (Throwable th2) {
            this.f17456F = z;
            this.f17482k = i;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x02e6 A[LOOP:5: B:130:0x02a4->B:143:0x02e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:187:0x02ed A[EDGE_INSN: B:187:0x02ed->B:144:0x02ed BREAK  A[LOOP:5: B:130:0x02a4->B:143:0x02e6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x011a A[LOOP:7: B:36:0x00c3->B:55:0x011a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:60:0x0131  */
    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:9:0x003d  */
    /* JADX WARN: Multi-variable type inference failed */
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
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:71:0x016e
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: M */
    public final void m6047M() {
        /*
            Method dump skipped, instruction units count: 868
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.k93.m6047M():void");
    }

    /* JADX INFO: renamed from: N */
    public final void m6048N() throws Throwable {
        int i;
        m6052R(this.f17457G.f9205g);
        ui1 ui1Var = this.f17463M;
        ui1Var.m10718d(false);
        y04 y04Var = ui1Var.f35688d;
        k93 k93Var = ui1Var.f35685a;
        fc8 fc8Var = k93Var.f17457G;
        if (fc8Var.f9201c > 0 && y04Var.m12374c(-2) != (i = fc8Var.f9207i)) {
            if (!ui1Var.f35687c && ui1Var.f35689e) {
                ui1Var.m10718d(false);
                ui1Var.f35686b.f28453G.m10809N(zt5.f43922c);
                ui1Var.f35687c = true;
            }
            if (i > 0) {
                e93 e93VarM3386a = fc8Var.m3386a(i);
                y04Var.m12376e(i);
                ui1Var.m10718d(false);
                uu5 uu5Var = ui1Var.f35686b.f28453G;
                uu5Var.m10809N(yt5.f42334c);
                gp4.m4230I(uu5Var, 0, e93VarM3386a);
                ui1Var.f35687c = true;
            }
        }
        ui1Var.f35686b.f28453G.m10809N(hu5.f13348c);
        int i2 = ui1Var.f35690f;
        fc8 fc8Var2 = k93Var.f17457G;
        ui1Var.f35690f = fc8Var2.f9200b[(fc8Var2.f9205g * 5) + 3] + i2;
    }

    /* JADX INFO: renamed from: O */
    public final void m6049O(n16 n16Var) {
        ce5 ce5Var = this.f17493v;
        if (ce5Var == null) {
            ce5Var = new ce5();
            this.f17493v = ce5Var;
        }
        ce5Var.m1685i(this.f17457G.f9205g, n16Var);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX INFO: renamed from: P */
    public final void m6050P(int i, int i2, int i3) {
        fc8 fc8Var = this.f17457G;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            if (fc8Var.m3402q(i) == i2) {
                i3 = i2;
            } else if (fc8Var.m3402q(i2) == i) {
                i3 = i;
            } else if (fc8Var.m3402q(i) == fc8Var.m3402q(i2)) {
                i3 = fc8Var.m3402q(i);
            } else {
                int iM3402q = i;
                int i4 = 0;
                while (iM3402q > 0 && iM3402q != i3) {
                    iM3402q = fc8Var.m3402q(iM3402q);
                    i4++;
                }
                int iM3402q2 = i2;
                int i5 = 0;
                while (iM3402q2 > 0 && iM3402q2 != i3) {
                    iM3402q2 = fc8Var.m3402q(iM3402q2);
                    i5++;
                }
                int i6 = i4 - i5;
                int iM3402q3 = i;
                for (int i7 = 0; i7 < i6; i7++) {
                    iM3402q3 = fc8Var.m3402q(iM3402q3);
                }
                int i8 = i5 - i4;
                int iM3402q4 = i2;
                for (int i9 = 0; i9 < i8; i9++) {
                    iM3402q4 = fc8Var.m3402q(iM3402q4);
                }
                i3 = iM3402q3;
                for (int iM3402q5 = iM3402q4; i3 != iM3402q5; iM3402q5 = fc8Var.m3402q(iM3402q5)) {
                    i3 = fc8Var.m3402q(i3);
                }
            }
        }
        while (i > 0 && i != i3) {
            if (fc8Var.m3397l(i)) {
                this.f17463M.m10715a();
            }
            i = fc8Var.m3402q(i);
        }
        m6088o(i2, i3);
    }

    /* JADX INFO: renamed from: Q */
    public final Object m6051Q() {
        boolean z = this.f17469S;
        C0769up c0769up = ti1.f33974a;
        if (!z) {
            Object objM3398m = this.f17457G.m3398m();
            if (!this.f17496y || (objM3398m instanceof zq7)) {
                return objM3398m instanceof o93 ? ((o93) objM3398m).f25019a : objM3398m;
            }
        } else if (this.f17489r) {
            xi1.m12177a("A call to createNode(), emitNode() or useNode() expected");
            return c0769up;
        }
        return c0769up;
    }

    /* JADX INFO: renamed from: R */
    public final void m6052R(int i) throws Throwable {
        boolean zM3397l = this.f17457G.m3397l(i);
        ui1 ui1Var = this.f17463M;
        if (zM3397l) {
            ui1Var.m10717c();
            Object objM3399n = this.f17457G.m3399n(i);
            ui1Var.m10717c();
            ui1Var.f35692h.add(objM3399n);
        }
        m6034S(this, i, zM3397l, 0);
        ui1Var.m10717c();
        if (zM3397l) {
            ui1Var.m10715a();
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m6053T(int i, boolean z) {
        hj7 hj7VarM6035A;
        if ((i & 1) == 0 && (this.f17469S || this.f17496y)) {
            t98 t98Var = this.f17466P;
            if (t98Var != null && (hj7VarM6035A = m6035A()) != null && t98Var.mo1148d()) {
                int i2 = hj7VarM6035A.f12918b;
                if ((i2 & 512) != 0) {
                    return true;
                }
                int i3 = i2 | 1;
                hj7VarM6035A.f12918b = i3;
                hj7VarM6035A.f12918b = (this.f17496y ? i2 | 129 : i3 & (-129)) | 256;
                uu5 uu5Var = this.f17463M.f35686b.f28453G;
                uu5Var.m10809N(gu5.f11820c);
                gp4.m4230I(uu5Var, 0, hj7VarM6035A);
                this.f17473b.mo1764q(hj7VarM6035A);
                return false;
            }
        } else if (!z && m6039E()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX INFO: renamed from: U */
    public final void m6054U() {
        long jRotateLeft;
        if (this.f17490s.isEmpty()) {
            this.f17483l = this.f17457G.m3404s() + this.f17483l;
            return;
        }
        fc8 fc8Var = this.f17457G;
        int iM3392g = fc8Var.m3392g();
        int[] iArr = fc8Var.f9200b;
        int i = fc8Var.f9205g;
        Object objM3401p = i < fc8Var.f9206h ? fc8Var.m3401p(iArr, i) : null;
        Object objM3391f = fc8Var.m3391f();
        int i2 = this.f17484m;
        C0769up c0769up = ti1.f33974a;
        if (objM3401p == null) {
            if (objM3391f == null || iM3392g != 207 || objM3391f.equals(c0769up)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.f17470T, 3) ^ ((long) iM3392g), 3) ^ ((long) i2);
            } else {
                this.f17470T = Long.rotateLeft(Long.rotateLeft(this.f17470T, 3) ^ ((long) objM3391f.hashCode()), 3) ^ ((long) i2);
            }
            m6063b0(null, (iArr[(fc8Var.f9205g * 5) + 1] & 1073741824) != 0);
            m6047M();
            fc8Var.m3390e();
            if (objM3401p != null) {
                if (objM3401p instanceof Enum) {
                    this.f17470T = Long.rotateRight(Long.rotateRight(this.f17470T, 3) ^ ((long) ((Enum) objM3401p).ordinal()), 3);
                } else {
                    this.f17470T = Long.rotateRight(Long.rotateRight(this.f17470T, 3) ^ ((long) objM3401p.hashCode()), 3);
                }
            }
            if (objM3391f == null && iM3392g == 207 && !objM3391f.equals(c0769up)) {
                this.f17470T = Long.rotateRight(Long.rotateRight(this.f17470T ^ ((long) i2), 3) ^ ((long) objM3391f.hashCode()), 3);
                return;
            } else {
                this.f17470T = Long.rotateRight(Long.rotateRight(this.f17470T ^ ((long) i2), 3) ^ ((long) iM3392g), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.f17470T, 3) ^ ((long) (objM3401p instanceof Enum ? ((Enum) objM3401p).ordinal() : objM3401p.hashCode())), 3);
        this.f17470T = jRotateLeft;
        m6063b0(null, (iArr[(fc8Var.f9205g * 5) + 1] & 1073741824) != 0);
        m6047M();
        fc8Var.m3390e();
        if (objM3401p != null) {
            if (objM3391f == null) {
            }
            this.f17470T = Long.rotateRight(Long.rotateRight(this.f17470T ^ ((long) i2), 3) ^ ((long) iM3392g), 3);
        } else if (objM3401p instanceof Enum) {
            this.f17470T = Long.rotateRight(Long.rotateRight(this.f17470T, 3) ^ ((long) ((Enum) objM3401p).ordinal()), 3);
        } else {
            this.f17470T = Long.rotateRight(Long.rotateRight(this.f17470T, 3) ^ ((long) objM3401p.hashCode()), 3);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m6055V() {
        fc8 fc8Var = this.f17457G;
        int i = fc8Var.f9207i;
        this.f17483l = i >= 0 ? fc8Var.f9200b[(i * 5) + 1] & 67108863 : 0;
        fc8Var.m3405t();
    }

    /* JADX INFO: renamed from: W */
    public final void m6056W() {
        if (this.f17483l != 0) {
            xi1.m12177a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.f17469S) {
            return;
        }
        hj7 hj7VarM6035A = m6035A();
        if (hj7VarM6035A != null) {
            int i = hj7VarM6035A.f12918b;
            if ((i & 128) == 0) {
                hj7VarM6035A.f12918b = i | 16;
            }
        }
        if (this.f17490s.isEmpty()) {
            m6055V();
        } else {
            m6047M();
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x031f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0335  */
    /* JADX WARN: Code duplicated, block: B:177:0x0350  */
    /* JADX WARN: Code duplicated, block: B:178:0x0356 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0358 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x035c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0363  */
    /* JADX WARN: Code duplicated, block: B:185:0x0366  */
    /* JADX WARN: Code duplicated, block: B:186:0x0368  */
    /* JADX WARN: Code duplicated, block: B:190:0x0396  */
    /* JADX WARN: Code duplicated, block: B:191:0x0398  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x0106  */
    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0120  */
    /* JADX WARN: Code duplicated, block: B:70:0x0124  */
    /* JADX WARN: Code duplicated, block: B:75:0x0148  */
    /* JADX WARN: Code duplicated, block: B:77:0x0150  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:81:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0170  */
    /* JADX WARN: Code duplicated, block: B:84:0x0174  */
    /* JADX WARN: Code duplicated, block: B:86:0x0181  */
    /* JADX WARN: Code duplicated, block: B:89:0x0189  */
    /* JADX WARN: Code duplicated, block: B:91:0x0192  */
    /* JADX INFO: renamed from: X */
    public final void m6057X(int i, int i2, Object obj, Object obj2) {
        long jRotateLeft;
        boolean z;
        boolean z2;
        boolean z3;
        n93 n93Var;
        n93 n93Var2;
        ArrayList arrayList;
        ce5 ce5Var;
        int i3;
        Object objValueOf;
        xe5 xe5Var;
        Object objM12116g;
        pe5 pe5Var;
        jc8 jc8Var;
        int i4;
        Object obj3;
        int i5;
        int i6;
        Object[] objArr;
        Object[] objArr2;
        int i7;
        int i8;
        int i9;
        fc8 fc8Var;
        int[] iArr;
        ArrayList arrayList2;
        int i10;
        int i11;
        int i12;
        fc8 fc8Var2;
        int i13;
        Object objM3401p;
        jc8 jc8Var2;
        int i14;
        n93 n93Var3;
        Object obj4 = obj;
        if (this.f17489r) {
            xi1.m12177a("A call to createNode(), emitNode() or useNode() expected");
        }
        int i15 = this.f17484m;
        Object obj5 = ti1.f33974a;
        if (obj4 == null) {
            if (obj2 == null || i != 207 || obj2.equals(obj5)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.f17470T, 3) ^ ((long) i), 3) ^ ((long) i15);
            } else {
                this.f17470T = Long.rotateLeft(Long.rotateLeft(this.f17470T, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i15);
            }
            if (obj4 == null) {
                this.f17484m++;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.f17469S) {
                this.f17457G.f9209k++;
                jc8Var2 = this.f17459I;
                i14 = jc8Var2.f16049t;
                if (z) {
                    jc8Var2.m5578P(i, obj5, true, obj5);
                } else if (obj2 != null) {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    jc8Var2.m5578P(i, obj4, false, obj2);
                } else {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    jc8Var2.m5578P(i, obj4, false, obj5);
                }
                n93Var3 = this.f17481j;
                if (n93Var3 != null) {
                    int i16 = (-2) - i14;
                    l74 l74Var = new l74(-1, i, i16, -1);
                    n93Var3.f23450e.m1685i(i16, new sd3(-1, this.f17482k - n93Var3.f23447b, 0));
                    n93Var3.f23449d.add(l74Var);
                }
                m6097w(z, null);
                return;
            }
            if (i2 == 1 || !this.f17496y) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (this.f17481j == null) {
                int iM3392g = this.f17457G.m3392g();
                if (!z2 && iM3392g == i) {
                    fc8Var2 = this.f17457G;
                    i13 = fc8Var2.f9205g;
                    if (i13 < fc8Var2.f9206h) {
                        objM3401p = fc8Var2.m3401p(fc8Var2.f9200b, i13);
                    } else {
                        objM3401p = null;
                    }
                    if (z14.m12812k(obj4, objM3401p)) {
                        m6063b0(obj2, z);
                        z3 = z2;
                    }
                }
                fc8Var = this.f17457G;
                iArr = fc8Var.f9200b;
                arrayList2 = new ArrayList();
                if (fc8Var.f9209k <= 0) {
                    i10 = fc8Var.f9205g;
                    while (i10 < fc8Var.f9206h) {
                        int i17 = i10 * 5;
                        int i18 = iArr[i17];
                        Object objM3401p2 = fc8Var.m3401p(iArr, i10);
                        i11 = iArr[i17 + 1];
                        if ((i11 & 1073741824) != 0) {
                            i12 = 1;
                        } else {
                            i12 = i11 & 67108863;
                        }
                        arrayList2.add(new l74(objM3401p2, i18, i10, i12));
                        i10 += iArr[i17 + 3];
                        z2 = z2;
                    }
                }
                z3 = z2;
                this.f17481j = new n93(this.f17482k, arrayList2);
            } else {
                z3 = z2;
            }
            n93Var = this.f17481j;
            if (n93Var != null) {
                arrayList = n93Var.f23449d;
                ce5Var = n93Var.f23450e;
                i3 = n93Var.f23447b;
                if (obj4 != null) {
                    objValueOf = new c44(Integer.valueOf(i), obj4);
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                xe5Var = ((qd5) n93Var.f23451f.getValue()).f28651a;
                objM12116g = xe5Var.m12116g(objValueOf);
                if (objM12116g == null) {
                    objM12116g = null;
                } else if (objM12116g instanceof pe5) {
                    pe5Var = (pe5) objM12116g;
                    Object objM8404l = pe5Var.m8404l(0);
                    if (pe5Var.m8401i()) {
                        xe5Var.m12120k(objValueOf);
                    }
                    if (pe5Var.f27194b == 1) {
                        xe5Var.m12122m(objValueOf, pe5Var.m8398f());
                    }
                    objM12116g = objM8404l;
                } else {
                    xe5Var.m12120k(objValueOf);
                }
                l74 l74Var2 = (l74) objM12116g;
                if (!z3 || l74Var2 == null) {
                    this.f17457G.f9209k++;
                    this.f17469S = true;
                    this.f17461K = null;
                    if (this.f17459I.f16052w) {
                        jc8 jc8VarM4015g = this.f17458H.m4015g();
                        this.f17459I = jc8VarM4015g;
                        jc8VarM4015g.m5574L();
                        this.f17460J = false;
                        this.f17461K = null;
                    }
                    this.f17459I.m5586d();
                    jc8Var = this.f17459I;
                    int i19 = jc8Var.f16049t;
                    if (z) {
                        jc8Var.m5578P(i, obj5, true, obj5);
                        i4 = 0;
                    } else if (obj2 != null) {
                        if (obj != null) {
                            obj5 = obj;
                        }
                        i4 = 0;
                        jc8Var.m5578P(i, obj5, false, obj2);
                    } else {
                        i4 = 0;
                        if (obj == null) {
                            obj3 = obj5;
                        } else {
                            obj3 = obj;
                        }
                        jc8Var.m5578P(i, obj3, false, obj5);
                    }
                    this.f17464N = this.f17459I.m5584b(i19);
                    int i20 = (-2) - i19;
                    l74 l74Var3 = new l74(-1, i, i20, -1);
                    ce5Var.m1685i(i20, new sd3(-1, this.f17482k - i3, i4));
                    arrayList.add(l74Var3);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i5 = i4;
                    } else {
                        i5 = this.f17482k;
                    }
                    n93Var2 = new n93(i5, arrayList3);
                } else {
                    int i21 = l74Var2.f19262c;
                    arrayList.add(l74Var2);
                    sd3 sd3Var = (sd3) ce5Var.m7396b(i21);
                    this.f17482k = (sd3Var != null ? sd3Var.f32138b : -1) + i3;
                    sd3 sd3Var2 = (sd3) ce5Var.m7396b(i21);
                    int i22 = sd3Var2 != null ? sd3Var2.f32137a : -1;
                    int i23 = n93Var.f23448c;
                    int i24 = i22 - i23;
                    int i25 = 8;
                    if (i22 <= i23) {
                        i6 = i24;
                        if (i23 > i22) {
                            Object[] objArr3 = ce5Var.f23083c;
                            long[] jArr = ce5Var.f23081a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i26 = 0;
                                while (true) {
                                    long j = jArr[i26];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i27 = 8 - ((~(i26 - length)) >>> 31);
                                        int i28 = 0;
                                        while (i28 < i27) {
                                            if ((j & 255) >= 128) {
                                                objArr2 = objArr3;
                                            } else {
                                                sd3 sd3Var3 = (sd3) objArr3[(i26 << 3) + i28];
                                                int i29 = sd3Var3.f32137a;
                                                if (i29 == i22) {
                                                    sd3Var3.f32137a = i23;
                                                    objArr2 = objArr3;
                                                } else {
                                                    objArr2 = objArr3;
                                                    if (i22 + 1 <= i29 && i29 < i23) {
                                                        sd3Var3.f32137a = i29 - 1;
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                            i28++;
                                            objArr3 = objArr2;
                                        }
                                        objArr = objArr3;
                                        if (i27 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr = objArr3;
                                    }
                                    if (i26 == length) {
                                        break;
                                    }
                                    i26++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                    } else {
                        Object[] objArr4 = ce5Var.f23083c;
                        long[] jArr2 = ce5Var.f23081a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i30 = 0;
                            while (true) {
                                long j2 = jArr2[i30];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i31 = 8 - ((~(i30 - length2)) >>> 31);
                                    int i32 = 0;
                                    while (i32 < i31) {
                                        if ((j2 & 255) < 128) {
                                            i9 = i25;
                                            sd3 sd3Var4 = (sd3) objArr4[(i30 << 3) + i32];
                                            i8 = i24;
                                            int i33 = sd3Var4.f32137a;
                                            if (i33 == i22) {
                                                sd3Var4.f32137a = i23;
                                            } else if (i23 <= i33 && i33 < i22) {
                                                sd3Var4.f32137a = i33 + 1;
                                            }
                                        } else {
                                            i8 = i24;
                                            i9 = i25;
                                        }
                                        j2 >>= i9;
                                        i32++;
                                        i24 = i8;
                                        i25 = i9;
                                    }
                                    i6 = i24;
                                    if (i31 != i25) {
                                        break;
                                    }
                                } else {
                                    i6 = i24;
                                }
                                if (i30 == length2) {
                                    break;
                                }
                                i30++;
                                i24 = i6;
                                i25 = 8;
                            }
                        } else {
                            i6 = i24;
                        }
                    }
                    ui1 ui1Var = this.f17463M;
                    int i34 = ui1Var.f35690f;
                    k93 k93Var = ui1Var.f35685a;
                    ui1Var.f35690f = (i21 - k93Var.f17457G.f9205g) + i34;
                    this.f17457G.m3403r(i21);
                    if (i6 > 0) {
                        ui1Var.m10718d(false);
                        y04 y04Var = ui1Var.f35688d;
                        fc8 fc8Var3 = k93Var.f17457G;
                        if (fc8Var3.f9201c > 0 && y04Var.m12374c(-2) != (i7 = fc8Var3.f9207i)) {
                            if (!ui1Var.f35687c && ui1Var.f35689e) {
                                ui1Var.m10718d(false);
                                ui1Var.f35686b.f28453G.m10809N(zt5.f43922c);
                                ui1Var.f35687c = true;
                            }
                            if (i7 > 0) {
                                e93 e93VarM3386a = fc8Var3.m3386a(i7);
                                y04Var.m12376e(i7);
                                ui1Var.m10718d(false);
                                uu5 uu5Var = ui1Var.f35686b.f28453G;
                                uu5Var.m10809N(yt5.f42334c);
                                gp4.m4230I(uu5Var, 0, e93VarM3386a);
                                ui1Var.f35687c = true;
                            }
                        }
                        uu5 uu5Var2 = ui1Var.f35686b.f28453G;
                        uu5Var2.m10809N(du5.f6710c);
                        uu5Var2.f36146g[uu5Var2.f36147h - uu5Var2.f36144e[uu5Var2.f36145f - 1].f32892a] = i6;
                    }
                    m6063b0(obj2, z);
                    n93Var2 = null;
                }
            } else {
                n93Var2 = null;
            }
            m6097w(z, n93Var2);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.f17470T, 3) ^ ((long) (obj4 instanceof Enum ? ((Enum) obj4).ordinal() : obj4.hashCode())), 3);
        this.f17470T = jRotateLeft;
        if (obj4 == null) {
            this.f17484m++;
        }
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.f17469S) {
            this.f17457G.f9209k++;
            jc8Var2 = this.f17459I;
            i14 = jc8Var2.f16049t;
            if (z) {
                jc8Var2.m5578P(i, obj5, true, obj5);
            } else if (obj2 != null) {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                jc8Var2.m5578P(i, obj4, false, obj2);
            } else {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                jc8Var2.m5578P(i, obj4, false, obj5);
            }
            n93Var3 = this.f17481j;
            if (n93Var3 != null) {
                int i110 = (-2) - i14;
                l74 l74Var4 = new l74(-1, i, i110, -1);
                n93Var3.f23450e.m1685i(i110, new sd3(-1, this.f17482k - n93Var3.f23447b, 0));
                n93Var3.f23449d.add(l74Var4);
            }
            m6097w(z, null);
            return;
        }
        if (i2 == 1) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (this.f17481j == null) {
            int iM3392g2 = this.f17457G.m3392g();
            if (!z2) {
                fc8Var2 = this.f17457G;
                i13 = fc8Var2.f9205g;
                if (i13 < fc8Var2.f9206h) {
                    objM3401p = fc8Var2.m3401p(fc8Var2.f9200b, i13);
                } else {
                    objM3401p = null;
                }
                if (z14.m12812k(obj4, objM3401p)) {
                    m6063b0(obj2, z);
                    z3 = z2;
                }
            }
            fc8Var = this.f17457G;
            iArr = fc8Var.f9200b;
            arrayList2 = new ArrayList();
            if (fc8Var.f9209k <= 0) {
                i10 = fc8Var.f9205g;
                while (i10 < fc8Var.f9206h) {
                    int i111 = i10 * 5;
                    int i112 = iArr[i111];
                    Object objM3401p3 = fc8Var.m3401p(iArr, i10);
                    i11 = iArr[i111 + 1];
                    if ((i11 & 1073741824) != 0) {
                        i12 = 1;
                    } else {
                        i12 = i11 & 67108863;
                    }
                    arrayList2.add(new l74(objM3401p3, i112, i10, i12));
                    i10 += iArr[i111 + 3];
                    z2 = z2;
                }
            }
            z3 = z2;
            this.f17481j = new n93(this.f17482k, arrayList2);
        } else {
            z3 = z2;
        }
        n93Var = this.f17481j;
        if (n93Var != null) {
            arrayList = n93Var.f23449d;
            ce5Var = n93Var.f23450e;
            i3 = n93Var.f23447b;
            if (obj4 != null) {
                objValueOf = new c44(Integer.valueOf(i), obj4);
            } else {
                objValueOf = Integer.valueOf(i);
            }
            xe5Var = ((qd5) n93Var.f23451f.getValue()).f28651a;
            objM12116g = xe5Var.m12116g(objValueOf);
            if (objM12116g == null) {
                objM12116g = null;
            } else if (objM12116g instanceof pe5) {
                pe5Var = (pe5) objM12116g;
                Object objM8404l2 = pe5Var.m8404l(0);
                if (pe5Var.m8401i()) {
                    xe5Var.m12120k(objValueOf);
                }
                if (pe5Var.f27194b == 1) {
                    xe5Var.m12122m(objValueOf, pe5Var.m8398f());
                }
                objM12116g = objM8404l2;
            } else {
                xe5Var.m12120k(objValueOf);
            }
            l74 l74Var5 = (l74) objM12116g;
            if (z3) {
            }
            this.f17457G.f9209k++;
            this.f17469S = true;
            this.f17461K = null;
            if (this.f17459I.f16052w) {
                jc8 jc8VarM4015g2 = this.f17458H.m4015g();
                this.f17459I = jc8VarM4015g2;
                jc8VarM4015g2.m5574L();
                this.f17460J = false;
                this.f17461K = null;
            }
            this.f17459I.m5586d();
            jc8Var = this.f17459I;
            int i113 = jc8Var.f16049t;
            if (z) {
                jc8Var.m5578P(i, obj5, true, obj5);
                i4 = 0;
            } else if (obj2 != null) {
                if (obj != null) {
                    obj5 = obj;
                }
                i4 = 0;
                jc8Var.m5578P(i, obj5, false, obj2);
            } else {
                i4 = 0;
                if (obj == null) {
                    obj3 = obj5;
                } else {
                    obj3 = obj;
                }
                jc8Var.m5578P(i, obj3, false, obj5);
            }
            this.f17464N = this.f17459I.m5584b(i113);
            int i210 = (-2) - i113;
            l74 l74Var6 = new l74(-1, i, i210, -1);
            ce5Var.m1685i(i210, new sd3(-1, this.f17482k - i3, i4));
            arrayList.add(l74Var6);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i5 = i4;
            } else {
                i5 = this.f17482k;
            }
            n93Var2 = new n93(i5, arrayList4);
        } else {
            n93Var2 = null;
        }
        m6097w(z, n93Var2);
    }

    /* JADX INFO: renamed from: Y */
    public final void m6058Y() {
        m6057X(-127, 0, null, null);
    }

    /* JADX INFO: renamed from: Z */
    public final void m6059Z(int i, lt5 lt5Var) {
        m6057X(i, 0, lt5Var, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m6060a() {
        m6076i();
        this.f17480i.clear();
        this.f17485n.f41105b = 0;
        this.f17491t.f41105b = 0;
        this.f17495x.f41105b = 0;
        this.f17493v = null;
        lw2 lw2Var = this.f17465O;
        lw2Var.f20476f.m10806K();
        lw2Var.f20475e.m10806K();
        this.f17470T = 0L;
        this.f17451A = 0;
        this.f17489r = false;
        this.f17469S = false;
        this.f17496y = false;
        this.f17456F = false;
        this.f17497z = -1;
        fc8 fc8Var = this.f17457G;
        if (!fc8Var.f9204f) {
            fc8Var.m3388c();
        }
        if (this.f17459I.f16052w) {
            return;
        }
        m6098x();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m6061a0(int i, Object obj) {
        m6057X(i, 0, obj, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m6062b(m83 m83Var, Object obj) {
        if (this.f17469S) {
            uu5 uu5Var = this.f17465O.f20475e;
            uu5Var.m10809N(pu5.f27890c);
            gp4.m4230I(uu5Var, 0, obj);
            o99.m7877w(2, m83Var);
            gp4.m4230I(uu5Var, 1, m83Var);
            return;
        }
        ui1 ui1Var = this.f17463M;
        ui1Var.m10716b();
        uu5 uu5Var2 = ui1Var.f35686b.f28453G;
        uu5Var2.m10809N(pu5.f27890c);
        o99.m7877w(2, m83Var);
        gp4.m4231J(uu5Var2, 0, obj, 1, m83Var);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m6063b0(Object obj, boolean z) {
        if (z) {
            fc8 fc8Var = this.f17457G;
            if (fc8Var.f9209k <= 0) {
                if ((fc8Var.f9200b[(fc8Var.f9205g * 5) + 1] & 1073741824) == 0) {
                    yu6.m12719a("Expected a node group");
                }
                fc8Var.m3406u();
                return;
            }
            return;
        }
        if (obj != null && this.f17457G.m3391f() != obj) {
            ui1 ui1Var = this.f17463M;
            ui1Var.getClass();
            ui1Var.m10718d(false);
            uu5 uu5Var = ui1Var.f35686b.f28453G;
            uu5Var.m10809N(ou5.f26287c);
            gp4.m4230I(uu5Var, 0, obj);
        }
        this.f17457G.m3406u();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6064c(float f) {
        Object objM6043I = m6043I();
        if ((objM6043I instanceof Float) && f == ((Number) objM6043I).floatValue()) {
            return false;
        }
        m6085m0(Float.valueOf(f));
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m6065c0(int i) {
        int i2;
        int i3;
        if (this.f17481j != null) {
            m6057X(i, 0, null, null);
            return;
        }
        if (this.f17489r) {
            xi1.m12177a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.f17470T = Long.rotateLeft(Long.rotateLeft(this.f17470T, 3) ^ ((long) i), 3) ^ ((long) this.f17484m);
        this.f17484m++;
        fc8 fc8Var = this.f17457G;
        boolean z = this.f17469S;
        C0769up c0769up = ti1.f33974a;
        if (z) {
            fc8Var.f9209k++;
            this.f17459I.m5578P(i, c0769up, false, c0769up);
            m6097w(false, null);
            return;
        }
        if (fc8Var.m3392g() == i && ((i3 = fc8Var.f9205g) >= fc8Var.f9206h || (fc8Var.f9200b[(i3 * 5) + 1] & 536870912) == 0)) {
            fc8Var.m3406u();
            m6097w(false, null);
            return;
        }
        if (fc8Var.f9209k <= 0 && (i2 = fc8Var.f9205g) != fc8Var.f9206h) {
            int i4 = this.f17482k;
            m6048N();
            this.f17463M.m10719e(i4, fc8Var.m3404s());
            C0863x8.m11945U(this.f17490s, i2, fc8Var.f9205g);
        }
        fc8Var.f9209k++;
        this.f17469S = true;
        this.f17461K = null;
        if (this.f17459I.f16052w) {
            jc8 jc8VarM4015g = this.f17458H.m4015g();
            this.f17459I = jc8VarM4015g;
            jc8VarM4015g.m5574L();
            this.f17460J = false;
            this.f17461K = null;
        }
        jc8 jc8Var = this.f17459I;
        jc8Var.m5586d();
        int i5 = jc8Var.f16049t;
        jc8Var.m5578P(i, c0769up, false, c0769up);
        this.f17464N = jc8Var.m5584b(i5);
        m6097w(false, null);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6066d(int i) {
        Object objM6043I = m6043I();
        if ((objM6043I instanceof Integer) && i == ((Number) objM6043I).intValue()) {
            return false;
        }
        m6085m0(Integer.valueOf(i));
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    public final k93 m6067d0(int i) {
        hj7 hj7Var;
        boolean z;
        m6065c0(i);
        boolean z2 = this.f17469S;
        jl9 jl9Var = this.f17478g;
        ArrayList arrayList = this.f17455E;
        hj1 hj1Var = this.f17479h;
        if (z2) {
            hj7 hj7Var2 = new hj7(hj1Var);
            arrayList.add(hj7Var2);
            m6085m0(hj7Var2);
            hj7Var2.f12921e = this.f17452B;
            hj7Var2.f12918b &= -17;
            jl9Var.m5735a();
            return this;
        }
        int i2 = this.f17457G.f9207i;
        ArrayList arrayList2 = this.f17490s;
        int iM11929D = C0863x8.m11929D(i2, arrayList2);
        n24 n24Var = iM11929D >= 0 ? (n24) arrayList2.remove(iM11929D) : null;
        Object objM3398m = this.f17457G.m3398m();
        if (z14.m12812k(objM3398m, ti1.f33974a)) {
            hj7Var = new hj7(hj1Var);
            m6085m0(hj7Var);
        } else {
            objM3398m.getClass();
            hj7Var = (hj7) objM3398m;
        }
        if (n24Var == null) {
            int i3 = hj7Var.f12918b;
            if ((i3 & 64) != 0) {
                hj7Var.f12918b = i3 & (-65);
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        int i4 = hj7Var.f12918b;
        hj7Var.f12918b = z ? i4 | 8 : i4 & (-9);
        arrayList.add(hj7Var);
        hj7Var.f12921e = this.f17452B;
        hj7Var.f12918b &= -17;
        jl9Var.m5735a();
        int i5 = hj7Var.f12918b;
        if ((i5 & 256) != 0) {
            hj7Var.f12918b = (i5 & (-257)) | 512;
            uu5 uu5Var = this.f17463M.f35686b.f28453G;
            uu5Var.m10809N(mu5.f22793c);
            gp4.m4230I(uu5Var, 0, hj7Var);
            if (!this.f17496y) {
                int i6 = hj7Var.f12918b;
                if ((i6 & 128) != 0) {
                    this.f17496y = true;
                    this.f17497z = this.f17457G.f9207i;
                    hj7Var.f12918b = i6 | 1024;
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6068e(long j) {
        Object objM6043I = m6043I();
        if ((objM6043I instanceof Long) && j == ((Number) objM6043I).longValue()) {
            return false;
        }
        m6085m0(Long.valueOf(j));
        return true;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m6069e0(Object obj) {
        if (!this.f17469S && this.f17457G.m3392g() == 207 && !z14.m12812k(this.f17457G.m3391f(), obj) && this.f17497z < 0) {
            this.f17497z = this.f17457G.f9205g;
            this.f17496y = true;
        }
        m6057X(207, 0, null, obj);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6070f(Object obj) {
        if (z14.m12812k(m6043I(), obj)) {
            return false;
        }
        m6085m0(obj);
        return true;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m6071f0() {
        m6057X(125, 2, null, null);
        this.f17489r = true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6072g(boolean z) {
        Object objM6043I = m6043I();
        if ((objM6043I instanceof Boolean) && z == ((Boolean) objM6043I).booleanValue()) {
            return false;
        }
        m6085m0(Boolean.valueOf(z));
        return true;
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
    /* JADX INFO: renamed from: g0 */
    public final void m6073g0() {
        this.f17484m = 0;
        this.f17457G = this.f17474c.m4014f();
        m6057X(100, 0, null, null);
        cj1 cj1Var = this.f17473b;
        cj1Var.mo1767t();
        n16 n16VarMo1756i = cj1Var.mo1756i();
        this.f17495x.m12376e(this.f17494w ? 1 : 0);
        this.f17494w = m6070f(n16VarMo1756i);
        this.f17461K = null;
        if (!this.f17488q) {
            this.f17488q = cj1Var.mo1752e();
        }
        boolean zMo1753f = this.f17453C;
        if (!zMo1753f) {
            zMo1753f = cj1Var.mo1753f();
            this.f17453C = zMo1753f;
        }
        if (zMo1753f) {
            we2 we2Var = gj1.f11202a;
            we2Var.getClass();
            n16VarMo1756i = n16VarMo1756i.m7402e(we2Var, new ah8(m6037C()));
        }
        this.f17492u = n16VarMo1756i;
        Set set = (Set) j15.m5433A(n16VarMo1756i, yz3.f42541a);
        if (set != null) {
            set.add(m6099y());
            cj1Var.mo1762o(set);
        }
        m6057X(Long.hashCode(cj1Var.mo1754g()), 0, null, null);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m6074h(Object obj) {
        if (m6043I() == obj) {
            return false;
        }
        m6085m0(obj);
        return true;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m6075h0(hj7 hj7Var, Object obj) {
        e93 e93Var = hj7Var.f12919c;
        if (e93Var == null) {
            return false;
        }
        int iM4012a = this.f17457G.f9199a.m4012a(ld0.m6758k(e93Var));
        if (!this.f17456F || iM4012a < this.f17457G.f9205g) {
            return false;
        }
        ArrayList arrayList = this.f17490s;
        int iM11929D = C0863x8.m11929D(iM4012a, arrayList);
        if (iM11929D < 0) {
            int i = -(iM11929D + 1);
            if (!(obj instanceof q42)) {
                obj = null;
            }
            arrayList.add(i, new n24(hj7Var, iM4012a, obj));
            return true;
        }
        n24 n24Var = (n24) arrayList.get(iM11929D);
        if (!(obj instanceof q42)) {
            n24Var.f23143c = null;
            return true;
        }
        Object obj2 = n24Var.f23143c;
        if (obj2 == null) {
            n24Var.f23143c = obj;
            return true;
        }
        if (obj2 instanceof ye5) {
            ((ye5) obj2).m12610a(obj);
            return true;
        }
        ye5 ye5Var = hx7.f13446a;
        ye5 ye5Var2 = new ye5(2);
        ye5Var2.m12620k(obj2);
        ye5Var2.m12620k(obj);
        n24Var.f23143c = ye5Var2;
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m6076i() {
        this.f17481j = null;
        this.f17482k = 0;
        this.f17483l = 0;
        this.f17470T = 0L;
        this.f17489r = false;
        ui1 ui1Var = this.f17463M;
        ui1Var.f35687c = false;
        ui1Var.f35688d.f41105b = 0;
        ui1Var.f35690f = 0;
        ui1Var.f35689e = true;
        ui1Var.f35691g = 0;
        ui1Var.f35692h.clear();
        ui1Var.f35693i = -1;
        ui1Var.f35694j = -1;
        ui1Var.f35695k = -1;
        ui1Var.f35696l = 0;
        this.f17455E.clear();
        this.f17486o = null;
        this.f17487p = null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[LOOP:1: B:20:0x0043->B:35:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 A[EDGE_INSN: B:43:0x0096->B:36:0x0096 BREAK  A[LOOP:1: B:20:0x0043->B:35:0x0093], SYNTHETIC] */
    /* JADX INFO: renamed from: i0 */
    public final void m6077i0(xe5 xe5Var) {
        ArrayList arrayList = this.f17490s;
        for (int iM13046y = zl5.m13046y(arrayList); -1 < iM13046y; iM13046y--) {
            n24 n24Var = (n24) arrayList.get(iM13046y);
            e93 e93Var = n24Var.f23141a.f12919c;
            e93 e93VarM6758k = e93Var != null ? ld0.m6758k(e93Var) : null;
            if (e93VarM6758k == null || !e93VarM6758k.m2867a()) {
                arrayList.remove(iM13046y);
            } else {
                int i = n24Var.f23142b;
                int i2 = e93VarM6758k.f7356a;
                if (i != i2) {
                    n24Var.f23142b = i2;
                }
            }
        }
        Object[] objArr = xe5Var.f40201b;
        Object[] objArr2 = xe5Var.f40202c;
        long[] jArr = xe5Var.f40200a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            obj.getClass();
                            hj7 hj7Var = (hj7) obj;
                            e93 e93Var2 = hj7Var.f12919c;
                            if (e93Var2 != null) {
                                int i7 = ld0.m6758k(e93Var2).f7356a;
                                if (obj2 == fv7.f10093X) {
                                    obj2 = null;
                                }
                                arrayList.add(new n24(hj7Var, i7, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        ac1.m224X(arrayList, C0863x8.f39931j);
    }

    /* JADX INFO: renamed from: j */
    public final Object m6078j(cb7 cb7Var) {
        return j15.m5433A(m6082l(), cb7Var);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m6079j0(int i, int i2) {
        if (m6087n0(i) != i2) {
            if (i < 0) {
                ae5 ae5Var = this.f17487p;
                if (ae5Var == null) {
                    ae5Var = new ae5();
                    this.f17487p = ae5Var;
                }
                ae5Var.m264f(i, i2);
                return;
            }
            int[] iArr = this.f17486o;
            if (iArr == null) {
                int i3 = this.f17457G.f9201c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.f17486o = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6080k(w73 w73Var) {
        if (!this.f17489r) {
            xi1.m12177a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f17489r = false;
        if (!this.f17469S) {
            xi1.m12177a("createNode() can only be called when inserting");
        }
        y04 y04Var = this.f17485n;
        int i = y04Var.f41104a[y04Var.f41105b - 1];
        jc8 jc8Var = this.f17459I;
        e93 e93VarM5584b = jc8Var.m5584b(jc8Var.f16051v);
        this.f17483l++;
        lw2 lw2Var = this.f17465O;
        uu5 uu5Var = lw2Var.f20475e;
        uu5Var.m10809N(au5.f1689d);
        gp4.m4230I(uu5Var, 0, w73Var);
        uu5Var.f36146g[uu5Var.f36147h - uu5Var.f36144e[uu5Var.f36145f - 1].f32892a] = i;
        gp4.m4230I(uu5Var, 1, e93VarM5584b);
        uu5 uu5Var2 = lw2Var.f20476f;
        uu5Var2.m10809N(au5.f1690e);
        uu5Var2.f36146g[uu5Var2.f36147h - uu5Var2.f36144e[uu5Var2.f36145f - 1].f32892a] = i;
        gp4.m4230I(uu5Var2, 0, e93VarM5584b);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m6081k0(int i, int i2) {
        int iM6087n0 = m6087n0(i);
        if (iM6087n0 != i2) {
            int i3 = i2 - iM6087n0;
            ArrayList arrayList = this.f17480i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iM6087n1 = m6087n0(i) + i3;
                m6079j0(i, iM6087n1);
                for (int i4 = size; -1 < i4; i4--) {
                    n93 n93Var = (n93) arrayList.get(i4);
                    if (n93Var != null && n93Var.m7450a(i, iM6087n1)) {
                        size = i4 - 1;
                        break;
                    }
                }
                fc8 fc8Var = this.f17457G;
                if (i < 0) {
                    i = fc8Var.f9207i;
                } else if (fc8Var.m3397l(i)) {
                    return;
                } else {
                    i = this.f17457G.m3402q(i);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final n16 m6082l() {
        n16 n16Var;
        n16 n16Var2 = this.f17461K;
        if (n16Var2 != null) {
            return n16Var2;
        }
        int iM3402q = this.f17457G.f9207i;
        boolean z = this.f17469S;
        lt5 lt5Var = xi1.f40344c;
        if (z && this.f17460J) {
            int iM5566D = this.f17459I.f16051v;
            while (iM5566D > 0) {
                if (this.f17459I.m5599r(iM5566D) == 202 && z14.m12812k(this.f17459I.m5600s(iM5566D), lt5Var)) {
                    Object objM5597p = this.f17459I.m5597p(iM5566D);
                    objM5597p.getClass();
                    n16 n16Var3 = (n16) objM5597p;
                    this.f17461K = n16Var3;
                    return n16Var3;
                }
                jc8 jc8Var = this.f17459I;
                iM5566D = jc8Var.m5566D(jc8Var.f16031b, iM5566D);
            }
        }
        if (this.f17457G.f9201c > 0) {
            while (iM3402q > 0) {
                if (this.f17457G.m3394i(iM3402q) == 202) {
                    fc8 fc8Var = this.f17457G;
                    if (z14.m12812k(fc8Var.m3401p(fc8Var.f9200b, iM3402q), lt5Var)) {
                        ce5 ce5Var = this.f17493v;
                        if (ce5Var == null || (n16Var = (n16) ce5Var.m7396b(iM3402q)) == null) {
                            fc8 fc8Var2 = this.f17457G;
                            Object objM3387b = fc8Var2.m3387b(fc8Var2.f9200b, iM3402q);
                            objM3387b.getClass();
                            n16Var = (n16) objM3387b;
                        }
                        this.f17461K = n16Var;
                        return n16Var;
                    }
                }
                iM3402q = this.f17457G.m3402q(iM3402q);
            }
        }
        n16 n16Var4 = this.f17492u;
        this.f17461K = n16Var4;
        return n16Var4;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m6083l0(Object obj) {
        if (obj instanceof yl7) {
            o93 o93Var = new o93((yl7) obj, this.f17484m - 1);
            if (this.f17469S) {
                uu5 uu5Var = this.f17463M.f35686b.f28453G;
                uu5Var.m10809N(fu5.f10028c);
                gp4.m4230I(uu5Var, 0, o93Var);
            }
            this.f17475d.add(obj);
            obj = o93Var;
        }
        m6085m0(obj);
    }

    /* JADX INFO: renamed from: m */
    public final li1 m6084m() {
        Collection collection;
        if (!this.f17473b.mo1758k()) {
            return null;
        }
        bp4 bp4VarM13037p = zl5.m13037p();
        jc8 jc8Var = this.f17459I;
        bp4VarM13037p.addAll(kg3.m6294q(jc8Var, null, jc8Var.f16049t, null));
        fc8 fc8Var = this.f17457G;
        boolean z = fc8Var.f9204f;
        int[] iArr = fc8Var.f9200b;
        if (z || fc8Var.f9201c == 0) {
            collection = wn2.f38991i;
        } else {
            pe7 pe7Var = new pe7(fc8Var);
            int iM3402q = fc8Var.f9207i;
            Object objValueOf = Integer.valueOf(fc8Var.f9210l - ic8.m4972d(iArr, iM3402q));
            while (iM3402q >= 0) {
                pe7Var.m5303o1(fc8Var.m3394i(iM3402q), fc8Var.m3396k(iM3402q) ? fc8Var.m3401p(iArr, iM3402q) : ti1.f33974a, fc8Var.f9199a.m4017i(iM3402q), objValueOf);
                objValueOf = fc8Var.m3386a(iM3402q);
                iM3402q = fc8Var.m3402q(iM3402q);
            }
            collection = (ArrayList) pe7Var.f15247i;
        }
        bp4VarM13037p.addAll(collection);
        bp4VarM13037p.addAll(m6044J());
        return new li1(zl5.m13034m(bp4VarM13037p), this.f17453C);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m6085m0(Object obj) {
        if (this.f17469S) {
            jc8 jc8Var = this.f17459I;
            if (jc8Var.f16043n <= 0 || jc8Var.f16038i == jc8Var.f16040k) {
                jc8Var.m5567E(obj);
                return;
            }
            ce5 ce5Var = jc8Var.f16048s;
            if (ce5Var == null) {
                ce5Var = new ce5();
            }
            jc8Var.f16048s = ce5Var;
            int i = jc8Var.f16051v;
            Object objM7396b = ce5Var.m7396b(i);
            if (objM7396b == null) {
                objM7396b = new pe5();
                ce5Var.m1685i(i, objM7396b);
            }
            ((pe5) objM7396b).m8393a(obj);
            return;
        }
        fc8 fc8Var = this.f17457G;
        boolean z = fc8Var.f9212n;
        ui1 ui1Var = this.f17463M;
        if (!z) {
            e93 e93VarM3386a = fc8Var.m3386a(fc8Var.f9207i);
            uu5 uu5Var = ui1Var.f35686b.f28453G;
            uu5Var.m10809N(nt5.f24342c);
            gp4.m4231J(uu5Var, 0, e93VarM3386a, 1, obj);
            return;
        }
        int iM4972d = (fc8Var.f9210l - ic8.m4972d(fc8Var.f9200b, fc8Var.f9207i)) - 1;
        if (ui1Var.f35685a.f17457G.f9207i - ui1Var.f35690f >= 0) {
            ui1Var.m10718d(true);
            uu5 uu5Var2 = ui1Var.f35686b.f28453G;
            uu5Var2.m10809N(au5.f1692g);
            gp4.m4230I(uu5Var2, 0, obj);
            uu5Var2.f36146g[uu5Var2.f36147h - uu5Var2.f36144e[uu5Var2.f36145f - 1].f32892a] = iM4972d;
            return;
        }
        fc8 fc8Var2 = this.f17457G;
        e93 e93VarM3386a2 = fc8Var2.m3386a(fc8Var2.f9207i);
        uu5 uu5Var3 = ui1Var.f35686b.f28453G;
        uu5Var3.m10809N(au5.f1691f);
        gp4.m4231J(uu5Var3, 0, obj, 1, e93VarM3386a2);
        uu5Var3.f36146g[uu5Var3.f36147h - uu5Var3.f36144e[uu5Var3.f36145f - 1].f32892a] = iM4972d;
    }

    /* JADX INFO: renamed from: n */
    public final void m6086n(xe5 xe5Var, m83 m83Var) {
        ArrayList arrayList = this.f17490s;
        if (this.f17456F) {
            xi1.m12177a("Reentrant composition is not supported");
        }
        this.f17478g.m5735a();
        Trace.beginSection("Compose:recompose");
        try {
            this.f17452B = Long.hashCode(sd8.m9761h().mo2857g());
            this.f17493v = null;
            m6077i0(xe5Var);
            this.f17482k = 0;
            this.f17456F = true;
            try {
                m6073g0();
                Object objM6043I = m6043I();
                if (objM6043I != m83Var && m83Var != null) {
                    m6085m0(m83Var);
                }
                j93 j93Var = this.f17454D;
                kf5 kf5VarM270a = ae8.m270a();
                try {
                    kf5VarM270a.m6248b(j93Var);
                    lt5 lt5Var = xi1.f40342a;
                    if (m83Var != null) {
                        m6059Z(200, lt5Var);
                        b04.m740D(m83Var, this);
                        m6090p(false);
                    } else if (!this.f17494w || objM6043I == null || objM6043I.equals(ti1.f33974a)) {
                        m6054U();
                    } else {
                        m6059Z(200, lt5Var);
                        o99.m7877w(2, objM6043I);
                        b04.m740D((m83) objM6043I, this);
                        m6090p(false);
                    }
                    kf5VarM270a.m6257k(kf5VarM270a.f17778k - 1);
                    m6096v();
                    this.f17456F = false;
                    arrayList.clear();
                    if (!this.f17459I.f16052w) {
                        xi1.m12177a("Check failed");
                    }
                    m6098x();
                    Trace.endSection();
                } catch (Throwable th) {
                    kf5VarM270a.m6257k(kf5VarM270a.f17778k - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    r00.m9112s0(th2, new g93(this, (byte) 1));
                    throw th2;
                } catch (Throwable th3) {
                    this.f17456F = false;
                    arrayList.clear();
                    m6060a();
                    if (!this.f17459I.f16052w) {
                        xi1.m12177a("Check failed");
                    }
                    m6098x();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final int m6087n0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.f17486o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.f17457G.m3400o(i) : i2;
        }
        ae5 ae5Var = this.f17487p;
        if (ae5Var != null && ae5Var.m261c(i) >= 0) {
            int iM261c = ae5Var.m261c(i);
            if (iM261c >= 0) {
                return ae5Var.f630c[iM261c];
            }
            px7.m8571h(ov6.m8185m(i, "Cannot find value for key "));
        }
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public final void m6088o(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        m6088o(this.f17457G.m3402q(i), i2);
        if (this.f17457G.m3397l(i)) {
            Object objM3399n = this.f17457G.m3399n(i);
            ui1 ui1Var = this.f17463M;
            ui1Var.m10717c();
            ui1Var.f35692h.add(objM3399n);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m6089o0() {
        if (!this.f17489r) {
            xi1.m12177a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f17489r = false;
        if (this.f17469S) {
            xi1.m12177a("useNode() called while inserting");
        }
        fc8 fc8Var = this.f17457G;
        Object objM3399n = fc8Var.m3399n(fc8Var.f9207i);
        ui1 ui1Var = this.f17463M;
        ui1Var.m10717c();
        ui1Var.f35692h.add(objM3399n);
        if (this.f17496y && (objM3399n instanceof bi1)) {
            ui1Var.m10716b();
            ui1Var.f35686b.f28453G.m10809N(ru5.f31154c);
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0395  */
    /* JADX WARN: Code duplicated, block: B:197:0x0502  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX INFO: renamed from: p */
    public final void m6090p(boolean z) {
        long jRotateRight;
        y04 y04Var;
        ArrayList arrayList;
        int i;
        ?? r3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        y04 y04Var2;
        int i7;
        ye5 ye5Var;
        int i8;
        int i9;
        ArrayList arrayList2;
        ArrayList arrayList3;
        HashSet hashSet;
        int i10;
        int i11;
        Object[] objArr;
        long[] jArr;
        int i12;
        Object[] objArr2;
        long[] jArr2;
        int i13;
        Object[] objArr3;
        long[] jArr3;
        int i14;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        y04 y04Var3 = this.f17485n;
        int i15 = y04Var3.f41104a[y04Var3.f41105b - 2] - 1;
        boolean z2 = this.f17469S;
        C0769up c0769up = ti1.f33974a;
        if (z2) {
            jc8 jc8Var = this.f17459I;
            int i16 = jc8Var.f16051v;
            int iM5599r = jc8Var.m5599r(i16);
            Object objM5600s = this.f17459I.m5600s(i16);
            Object objM5597p = this.f17459I.m5597p(i16);
            if (objM5600s != null) {
                jRotateRight2 = Long.rotateRight(Long.rotateRight(this.f17470T, 3) ^ ((long) (objM5600s instanceof Enum ? ((Enum) objM5600s).ordinal() : objM5600s.hashCode())), 3);
            } else if (objM5597p == null || iM5599r != 207 || objM5597p.equals(c0769up)) {
                jRotateRight2 = Long.rotateRight(Long.rotateRight(this.f17470T ^ ((long) i15), 3) ^ ((long) iM5599r), 3);
            } else {
                this.f17470T = Long.rotateRight(Long.rotateRight(this.f17470T ^ ((long) i15), 3) ^ ((long) objM5597p.hashCode()), 3);
            }
            this.f17470T = jRotateRight2;
        } else {
            fc8 fc8Var = this.f17457G;
            int i17 = fc8Var.f9207i;
            int iM3394i = fc8Var.m3394i(i17);
            fc8 fc8Var2 = this.f17457G;
            Object objM3401p = fc8Var2.m3401p(fc8Var2.f9200b, i17);
            fc8 fc8Var3 = this.f17457G;
            Object objM3387b = fc8Var3.m3387b(fc8Var3.f9200b, i17);
            if (objM3401p != null) {
                jRotateRight = Long.rotateRight(Long.rotateRight(this.f17470T, 3) ^ ((long) (objM3401p instanceof Enum ? ((Enum) objM3401p).ordinal() : objM3401p.hashCode())), 3);
            } else if (objM3387b == null || iM3394i != 207 || objM3387b.equals(c0769up)) {
                jRotateRight = Long.rotateRight(Long.rotateRight(this.f17470T ^ ((long) i15), 3) ^ ((long) iM3394i), 3);
            } else {
                this.f17470T = Long.rotateRight(Long.rotateRight(this.f17470T ^ ((long) i15), 3) ^ ((long) objM3387b.hashCode()), 3);
            }
            this.f17470T = jRotateRight;
        }
        int i18 = this.f17483l;
        n93 n93Var = this.f17481j;
        ArrayList arrayList4 = this.f17490s;
        ui1 ui1Var = this.f17463M;
        if (n93Var != null) {
            ce5 ce5Var = n93Var.f23450e;
            int i19 = n93Var.f23447b;
            ArrayList arrayList5 = n93Var.f23446a;
            if (arrayList5.size() > 0) {
                ArrayList arrayList6 = n93Var.f23449d;
                HashSet hashSet2 = new HashSet(arrayList6.size());
                int size = arrayList6.size();
                for (int i20 = 0; i20 < size; i20++) {
                    hashSet2.add(arrayList6.get(i20));
                }
                i = -1;
                ye5 ye5Var2 = hx7.f13446a;
                ye5 ye5Var3 = new ye5();
                int size2 = arrayList6.size();
                int size3 = arrayList5.size();
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                while (i21 < size3) {
                    l74 l74Var = (l74) arrayList5.get(i21);
                    if (hashSet2.contains(l74Var)) {
                        y04Var2 = y04Var3;
                        i7 = i21;
                        if (!ye5Var3.m12612c(l74Var)) {
                            int i24 = i22;
                            if (i24 < size2) {
                                l74 l74Var2 = (l74) arrayList6.get(i24);
                                if (l74Var2 != l74Var) {
                                    sd3 sd3Var = (sd3) ce5Var.m7396b(l74Var2.f19262c);
                                    int i25 = sd3Var != null ? sd3Var.f32138b : -1;
                                    ye5Var3.m12610a(l74Var2);
                                    i10 = i23;
                                    if (i25 != i10) {
                                        sd3 sd3Var2 = (sd3) ce5Var.m7396b(l74Var2.f19262c);
                                        int i26 = sd3Var2 != null ? sd3Var2.f32139c : l74Var2.f19263d;
                                        ye5Var = ye5Var3;
                                        int i27 = i25 + i19;
                                        i8 = size2;
                                        int i28 = i10 + i19;
                                        i9 = i19;
                                        if (i26 > 0) {
                                            int i29 = ui1Var.f35696l;
                                            if (i29 > 0) {
                                                arrayList2 = arrayList5;
                                                if (ui1Var.f35694j == i27 - i29 && ui1Var.f35695k == i28 - i29) {
                                                    ui1Var.f35696l = i29 + i26;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                            ui1Var.m10717c();
                                            ui1Var.f35694j = i27;
                                            ui1Var.f35695k = i28;
                                            ui1Var.f35696l = i26;
                                        } else {
                                            arrayList2 = arrayList5;
                                            ui1Var.getClass();
                                        }
                                        if (i25 <= i10) {
                                            int i30 = i26;
                                            arrayList4 = arrayList4;
                                            arrayList3 = arrayList6;
                                            hashSet = hashSet2;
                                            if (i10 > i25) {
                                                Object[] objArr5 = ce5Var.f23083c;
                                                long[] jArr5 = ce5Var.f23081a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i31 = 0;
                                                    while (true) {
                                                        long j = jArr5[i31];
                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i32 = 8 - ((~(i31 - length)) >>> 31);
                                                            int i33 = 0;
                                                            while (i33 < i32) {
                                                                if ((j & 255) < 128) {
                                                                    objArr2 = objArr5;
                                                                    sd3 sd3Var3 = (sd3) objArr5[(i31 << 3) + i33];
                                                                    jArr2 = jArr5;
                                                                    int i34 = sd3Var3.f32138b;
                                                                    i13 = i25;
                                                                    if (i25 <= i34 && i34 < i13 + i30) {
                                                                        sd3Var3.f32138b = (i34 - i13) + i10;
                                                                    } else if (i13 + 1 <= i34 && i34 < i10) {
                                                                        sd3Var3.f32138b = i34 - i30;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr5;
                                                                    jArr2 = jArr5;
                                                                    i13 = i25;
                                                                }
                                                                j >>= 8;
                                                                i33++;
                                                                jArr5 = jArr2;
                                                                objArr5 = objArr2;
                                                                i25 = i13;
                                                            }
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i25;
                                                            if (i32 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i25;
                                                        }
                                                        if (i31 == length) {
                                                            break;
                                                        }
                                                        i31++;
                                                        jArr5 = jArr;
                                                        objArr5 = objArr;
                                                        i25 = i12;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr6 = ce5Var.f23083c;
                                            long[] jArr6 = ce5Var.f23081a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                arrayList3 = arrayList6;
                                                hashSet = hashSet2;
                                                int i35 = 0;
                                                while (true) {
                                                    long j2 = jArr6[i35];
                                                    int i36 = i26;
                                                    arrayList4 = arrayList4;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i37 = 8 - ((~(i35 - length2)) >>> 31);
                                                        int i38 = 0;
                                                        while (i38 < i37) {
                                                            if ((j2 & 255) < 128) {
                                                                i14 = i38;
                                                                sd3 sd3Var4 = (sd3) objArr6[(i35 << 3) + i38];
                                                                objArr4 = objArr6;
                                                                int i39 = sd3Var4.f32138b;
                                                                jArr4 = jArr6;
                                                                if (i25 <= i39 && i39 < i25 + i36) {
                                                                    sd3Var4.f32138b = (i39 - i25) + i10;
                                                                } else if (i10 <= i39 && i39 < i25) {
                                                                    sd3Var4.f32138b = i39 + i36;
                                                                }
                                                            } else {
                                                                i14 = i38;
                                                                objArr4 = objArr6;
                                                                jArr4 = jArr6;
                                                            }
                                                            j2 >>= 8;
                                                            i38 = i14 + 1;
                                                            objArr6 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                        if (i37 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i35 == length2) {
                                                        break;
                                                    }
                                                    i35++;
                                                    arrayList4 = arrayList4;
                                                    i26 = i36;
                                                    objArr6 = objArr3;
                                                    jArr6 = jArr3;
                                                }
                                            }
                                        }
                                        i11 = i7;
                                    } else {
                                        ye5Var = ye5Var3;
                                        i8 = size2;
                                        i9 = i19;
                                        arrayList2 = arrayList5;
                                    }
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i11 = i7;
                                } else {
                                    arrayList4 = arrayList4;
                                    ye5Var = ye5Var3;
                                    i8 = size2;
                                    i9 = i19;
                                    arrayList2 = arrayList5;
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i10 = i23;
                                    i11 = i7 + 1;
                                }
                                i22 = i24 + 1;
                                sd3 sd3Var5 = (sd3) ce5Var.m7396b(l74Var2.f19262c);
                                int i40 = i10 + (sd3Var5 != null ? sd3Var5.f32139c : l74Var2.f19263d);
                                i21 = i11;
                                n93Var = n93Var;
                                ye5Var3 = ye5Var;
                                size2 = i8;
                                i19 = i9;
                                arrayList5 = arrayList2;
                                arrayList6 = arrayList3;
                                hashSet2 = hashSet;
                                arrayList4 = arrayList4;
                                i23 = i40;
                                y04Var3 = y04Var2;
                            } else {
                                i22 = i24;
                                y04Var3 = y04Var2;
                                i21 = i7;
                            }
                        }
                    } else {
                        y04Var2 = y04Var3;
                        sd3 sd3Var6 = (sd3) ce5Var.m7396b(l74Var.f19262c);
                        int i41 = sd3Var6 != null ? sd3Var6.f32138b : -1;
                        int i42 = l74Var.f19262c;
                        i7 = i21;
                        ui1Var.m10719e(i41 + i19, l74Var.f19263d);
                        n93Var.m7450a(i42, 0);
                        ui1Var.f35690f = (i42 - ui1Var.f35685a.f17457G.f9205g) + ui1Var.f35690f;
                        this.f17457G.m3403r(i42);
                        m6048N();
                        this.f17457G.m3404s();
                        C0863x8.m11945U(arrayList4, i42, this.f17457G.f9200b[(i42 * 5) + 3] + i42);
                    }
                    i21 = i7 + 1;
                    y04Var3 = y04Var2;
                }
                y04Var = y04Var3;
                arrayList = arrayList4;
                ui1Var.m10717c();
                if (arrayList5.size() > 0) {
                    fc8 fc8Var4 = this.f17457G;
                    ui1Var.f35690f = (fc8Var4.f9206h - ui1Var.f35685a.f17457G.f9205g) + ui1Var.f35690f;
                    fc8Var4.m3405t();
                }
            } else {
                y04Var = y04Var3;
                arrayList = arrayList4;
                i = -1;
            }
        } else {
            y04Var = y04Var3;
            arrayList = arrayList4;
            i = -1;
        }
        boolean z3 = this.f17469S;
        if (!z3) {
            fc8 fc8Var5 = this.f17457G;
            int i43 = fc8Var5.f9211m - fc8Var5.f9210l;
            if (i43 > 0) {
                if (i43 > 0) {
                    ui1Var.m10718d(false);
                    y04 y04Var4 = ui1Var.f35688d;
                    fc8 fc8Var6 = ui1Var.f35685a.f17457G;
                    if (fc8Var6.f9201c > 0 && y04Var4.m12374c(-2) != (i6 = fc8Var6.f9207i)) {
                        if (!ui1Var.f35687c && ui1Var.f35689e) {
                            ui1Var.m10718d(false);
                            ui1Var.f35686b.f28453G.m10809N(zt5.f43922c);
                            ui1Var.f35687c = true;
                        }
                        if (i6 > 0) {
                            e93 e93VarM3386a = fc8Var6.m3386a(i6);
                            y04Var4.m12376e(i6);
                            ui1Var.m10718d(false);
                            uu5 uu5Var = ui1Var.f35686b.f28453G;
                            uu5Var.m10809N(yt5.f42334c);
                            gp4.m4230I(uu5Var, 0, e93VarM3386a);
                            ui1Var.f35687c = true;
                        }
                    }
                    uu5 uu5Var2 = ui1Var.f35686b.f28453G;
                    uu5Var2.m10809N(nu5.f24387c);
                    uu5Var2.f36146g[uu5Var2.f36147h - uu5Var2.f36144e[uu5Var2.f36145f - 1].f32892a] = i43;
                } else {
                    ui1Var.getClass();
                }
            }
        }
        int i44 = this.f17482k;
        while (true) {
            fc8 fc8Var7 = this.f17457G;
            if (fc8Var7.f9209k > 0 || (i5 = fc8Var7.f9205g) == fc8Var7.f9206h) {
                break;
            }
            m6048N();
            ui1Var.m10719e(i44, this.f17457G.m3404s());
            C0863x8.m11945U(arrayList, i5, this.f17457G.f9205g);
        }
        if (z3) {
            if (z) {
                lw2 lw2Var = this.f17465O;
                uu5 uu5Var3 = lw2Var.f20476f;
                if (uu5Var3.f36145f == 0) {
                    xi1.m12177a("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                uu5 uu5Var4 = lw2Var.f20475e;
                su5[] su5VarArr = uu5Var3.f36144e;
                int i45 = uu5Var3.f36145f - 1;
                uu5Var3.f36145f = i45;
                su5 su5Var = su5VarArr[i45];
                su5VarArr[i45] = null;
                uu5Var4.m10809N(su5Var);
                Object[] objArr7 = uu5Var3.f36148i;
                Object[] objArr8 = uu5Var4.f36148i;
                int i46 = uu5Var4.f36149j;
                int i47 = su5Var.f32893b;
                int i48 = uu5Var3.f36149j;
                int i49 = i48 - i47;
                System.arraycopy(objArr7, i49, objArr8, i46 - i47, i48 - i49);
                Object[] objArr9 = uu5Var3.f36148i;
                int i50 = uu5Var3.f36149j;
                Arrays.fill(objArr9, i50 - i47, i50, (Object) null);
                int[] iArr = uu5Var3.f36146g;
                int[] iArr2 = uu5Var4.f36146g;
                int i51 = uu5Var4.f36147h;
                int i52 = su5Var.f32892a;
                int i53 = uu5Var3.f36147h;
                r00.m9107q(i51 - i52, i53 - i52, i53, iArr, iArr2);
                uu5Var3.f36149j -= i47;
                uu5Var3.f36147h -= i52;
                i18 = 1;
            }
            fc8 fc8Var8 = this.f17457G;
            if (fc8Var8.f9209k <= 0) {
                yu6.m12719a("Unbalanced begin/end empty");
            }
            fc8Var8.f9209k--;
            jc8 jc8Var2 = this.f17459I;
            int i54 = jc8Var2.f16051v;
            jc8Var2.m5590i();
            if (this.f17457G.f9209k <= 0) {
                int i55 = (-2) - i54;
                this.f17459I.m5591j();
                this.f17459I.m5587e(true);
                e93 e93Var = this.f17464N;
                boolean zM10808M = this.f17465O.f20475e.m10808M();
                gc8 gc8Var = this.f17458H;
                if (zM10808M) {
                    ui1Var.m10716b();
                    ui1Var.m10718d(false);
                    y04 y04Var5 = ui1Var.f35688d;
                    fc8 fc8Var9 = ui1Var.f35685a.f17457G;
                    if (fc8Var9.f9201c <= 0 || y04Var5.m12374c(-2) == (i4 = fc8Var9.f9207i)) {
                        i3 = 1;
                    } else {
                        if (!ui1Var.f35687c && ui1Var.f35689e) {
                            ui1Var.m10718d(false);
                            ui1Var.f35686b.f28453G.m10809N(zt5.f43922c);
                            ui1Var.f35687c = true;
                        }
                        if (i4 > 0) {
                            e93 e93VarM3386a2 = fc8Var9.m3386a(i4);
                            y04Var5.m12376e(i4);
                            ui1Var.m10718d(false);
                            uu5 uu5Var5 = ui1Var.f35686b.f28453G;
                            uu5Var5.m10809N(yt5.f42334c);
                            gp4.m4230I(uu5Var5, 0, e93VarM3386a2);
                            i3 = 1;
                            ui1Var.f35687c = true;
                        } else {
                            i3 = 1;
                        }
                    }
                    ui1Var.m10717c();
                    uu5 uu5Var6 = ui1Var.f35686b.f28453G;
                    uu5Var6.m10809N(bu5.f3251c);
                    gp4.m4231J(uu5Var6, 0, e93Var, i3, gc8Var);
                    r3 = 0;
                } else {
                    lw2 lw2Var2 = this.f17465O;
                    ui1Var.m10716b();
                    ui1Var.m10718d(false);
                    y04 y04Var6 = ui1Var.f35688d;
                    fc8 fc8Var10 = ui1Var.f35685a.f17457G;
                    if (fc8Var10.f9201c > 0 && y04Var6.m12374c(-2) != (i2 = fc8Var10.f9207i)) {
                        if (!ui1Var.f35687c && ui1Var.f35689e) {
                            ui1Var.m10718d(false);
                            ui1Var.f35686b.f28453G.m10809N(zt5.f43922c);
                            ui1Var.f35687c = true;
                        }
                        if (i2 > 0) {
                            e93 e93VarM3386a3 = fc8Var10.m3386a(i2);
                            y04Var6.m12376e(i2);
                            ui1Var.m10718d(false);
                            uu5 uu5Var7 = ui1Var.f35686b.f28453G;
                            uu5Var7.m10809N(yt5.f42334c);
                            gp4.m4230I(uu5Var7, 0, e93VarM3386a3);
                            ui1Var.f35687c = true;
                        }
                    }
                    ui1Var.m10717c();
                    uu5 uu5Var8 = ui1Var.f35686b.f28453G;
                    uu5Var8.m10809N(cu5.f5115c);
                    int i56 = uu5Var8.f36149j - uu5Var8.f36144e[uu5Var8.f36145f - 1].f32893b;
                    Object[] objArr10 = uu5Var8.f36148i;
                    objArr10[i56] = e93Var;
                    objArr10[i56 + 1] = gc8Var;
                    objArr10[i56 + 2] = lw2Var2;
                    this.f17465O = new lw2();
                    r3 = 0;
                }
                this.f17469S = r3;
                if (this.f17474c.f10863j != 0) {
                    m6079j0(i55, r3);
                    m6081k0(i55, i18);
                }
            }
        } else {
            if (z) {
                ui1Var.m10715a();
            }
            int i57 = ui1Var.f35685a.f17457G.f9207i;
            y04 y04Var7 = ui1Var.f35688d;
            int i58 = i;
            if (y04Var7.m12374c(i58) > i57) {
                xi1.m12177a("Missed recording an endGroup");
            }
            if (y04Var7.m12374c(i58) == i57) {
                ui1Var.m10718d(false);
                y04Var7.m12375d();
                ui1Var.f35686b.f28453G.m10809N(vt5.f37558c);
            }
            int i59 = this.f17457G.f9207i;
            if (i18 != m6087n0(i59)) {
                m6081k0(i59, i18);
            }
            if (z) {
                i18 = 1;
            }
            this.f17457G.m3390e();
            ui1Var.m10717c();
        }
        ArrayList arrayList7 = this.f17480i;
        n93 n93Var2 = (n93) arrayList7.remove(arrayList7.size() - 1);
        if (n93Var2 != null && !z3) {
            n93Var2.f23448c++;
        }
        this.f17481j = n93Var2;
        this.f17482k = y04Var.m12375d() + i18;
        this.f17484m = y04Var.m12375d();
        this.f17483l = y04Var.m12375d() + i18;
    }

    /* JADX INFO: renamed from: q */
    public final void m6091q() {
        m6090p(false);
        hj7 hj7VarM6035A = m6035A();
        if (hj7VarM6035A != null) {
            int i = hj7VarM6035A.f12918b;
            if ((i & 1) != 0) {
                hj7VarM6035A.f12918b = i | 2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m6092r() {
        m6090p(false);
    }

    /* JADX INFO: renamed from: s */
    public final void m6093s() {
        m6090p(true);
    }

    /* JADX INFO: renamed from: t */
    public final void m6094t() {
        m6090p(false);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x007e A[LOOP:0: B:14:0x003d->B:26:0x007e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081 A[EDGE_INSN: B:27:0x0081->B:28:0x0082 BREAK  A[LOOP:0: B:14:0x003d->B:26:0x007e]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:59:0x0081 A[SYNTHETIC] */
    /* JADX INFO: renamed from: u */
    public final hj7 m6095u() {
        hj7 hj7Var;
        e93 e93VarM3386a;
        cx6 cx6Var;
        ArrayList arrayList = this.f17455E;
        hj7 hj7Var2 = !arrayList.isEmpty() ? (hj7) arrayList.remove(arrayList.size() - 1) : null;
        if (hj7Var2 != null) {
            hj7Var2.f12918b &= -9;
            this.f17478g.m5735a();
            int i = this.f17452B;
            le5 le5Var = hj7Var2.f12922f;
            if (le5Var == null || (hj7Var2.f12918b & 16) != 0) {
                cx6Var = null;
                break;
            }
            Object[] objArr = le5Var.f19640b;
            int[] iArr = le5Var.f19641c;
            long[] jArr = le5Var.f19639a;
            int length = jArr.length - 2;
            if (length < 0) {
                cx6Var = null;
                break;
            }
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            if (iArr[i5] != i) {
                                cx6Var = new cx6(hj7Var2, i, le5Var, (byte) 2);
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 == length) {
                            i2++;
                        }
                    }
                    cx6Var = null;
                    break;
                }
                if (i2 == length) {
                    cx6Var = null;
                    break;
                }
                i2++;
            }
            ui1 ui1Var = this.f17463M;
            if (cx6Var != null) {
                uu5 uu5Var = ui1Var.f35686b.f28453G;
                uu5Var.m10809N(ut5.f36118c);
                gp4.m4231J(uu5Var, 0, cx6Var, 1, this.f17479h);
            }
            int i6 = hj7Var2.f12918b;
            if ((i6 & 512) != 0) {
                hj7Var2.f12918b = i6 & (-513);
                uu5 uu5Var2 = ui1Var.f35686b.f28453G;
                uu5Var2.m10809N(xt5.f40876c);
                gp4.m4230I(uu5Var2, 0, hj7Var2);
                int i7 = hj7Var2.f12918b;
                hj7Var2.f12918b = i7 & (-129);
                if ((i7 & 1024) != 0) {
                    hj7Var2.f12918b = i7 & (-1153);
                    if (this.f17497z == this.f17457G.f9207i) {
                        this.f17496y = false;
                        this.f17497z = -1;
                    }
                }
            }
        }
        if (hj7Var2 != null) {
            int i8 = hj7Var2.f12918b;
            if ((i8 & 16) != 0 || ((i8 & 1) == 0 && !this.f17488q)) {
                hj7Var = null;
            } else {
                if (hj7Var2.f12919c == null) {
                    if (this.f17469S) {
                        jc8 jc8Var = this.f17459I;
                        e93VarM3386a = jc8Var.m5584b(jc8Var.f16051v);
                    } else {
                        fc8 fc8Var = this.f17457G;
                        e93VarM3386a = fc8Var.m3386a(fc8Var.f9207i);
                    }
                    hj7Var2.f12919c = e93VarM3386a;
                }
                hj7Var2.f12918b &= -5;
                hj7Var = hj7Var2;
            }
        } else {
            hj7Var = null;
        }
        m6090p(false);
        return hj7Var;
    }

    /* JADX INFO: renamed from: v */
    public final void m6096v() {
        m6090p(false);
        this.f17473b.mo1750c();
        m6090p(false);
        ui1 ui1Var = this.f17463M;
        if (ui1Var.f35687c) {
            ui1Var.m10718d(false);
            ui1Var.m10718d(false);
            ui1Var.f35686b.f28453G.m10809N(vt5.f37558c);
            ui1Var.f35687c = false;
        }
        ui1Var.m10716b();
        if (ui1Var.f35688d.f41105b != 0) {
            xi1.m12177a("Missed recording an endGroup()");
        }
        if (!this.f17480i.isEmpty()) {
            xi1.m12177a("Start/end imbalance");
        }
        m6076i();
        this.f17457G.m3388c();
        this.f17494w = this.f17495x.m12375d() != 0;
    }

    /* JADX INFO: renamed from: w */
    public final void m6097w(boolean z, n93 n93Var) {
        this.f17480i.add(this.f17481j);
        this.f17481j = n93Var;
        int i = this.f17483l;
        y04 y04Var = this.f17485n;
        y04Var.m12376e(i);
        y04Var.m12376e(this.f17484m);
        y04Var.m12376e(this.f17482k);
        if (z) {
            this.f17482k = 0;
        }
        this.f17483l = 0;
        this.f17484m = 0;
    }

    /* JADX INFO: renamed from: x */
    public final void m6098x() {
        gc8 gc8Var = new gc8();
        if (this.f17453C) {
            gc8Var.m4013c();
        }
        if (this.f17473b.mo1751d()) {
            gc8Var.f10872s = new ce5();
        }
        this.f17458H = gc8Var;
        jc8 jc8VarM4015g = gc8Var.m4015g();
        jc8VarM4015g.m5587e(true);
        this.f17459I = jc8VarM4015g;
    }

    /* JADX INFO: renamed from: y */
    public final ej1 m6099y() {
        l93 l93Var = this.f17471U;
        if (l93Var != null) {
            return l93Var;
        }
        l93 l93Var2 = new l93(this.f17479h);
        this.f17471U = l93Var2;
        return l93Var2;
    }

    /* JADX INFO: renamed from: z */
    public final n16 m6100z() {
        return m6082l();
    }
}
