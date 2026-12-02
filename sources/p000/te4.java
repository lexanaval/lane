package p000;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class te4 implements bi1, aw5, ni1 {

    /* JADX INFO: renamed from: Z */
    public static final at7 f33811Z = new at7("Undefined intrinsics block and it is required", (byte) 1);

    /* JADX INFO: renamed from: a0 */
    public static final dc4 f33812a0 = new dc4((byte) 9);

    /* JADX INFO: renamed from: b0 */
    public static final oe4 f33813b0 = new oe4();

    /* JADX INFO: renamed from: c0 */
    public static final C0878xn f33814c0 = new C0878xn((byte) 5);

    /* JADX INFO: renamed from: A */
    public c38 f33815A;

    /* JADX INFO: renamed from: B */
    public boolean f33816B;

    /* JADX INFO: renamed from: C */
    public final kf5 f33817C;

    /* JADX INFO: renamed from: D */
    public boolean f33818D;

    /* JADX INFO: renamed from: E */
    public s15 f33819E;

    /* JADX INFO: renamed from: F */
    public dz3 f33820F;

    /* JADX INFO: renamed from: G */
    public e42 f33821G;

    /* JADX INFO: renamed from: H */
    public ce4 f33822H;

    /* JADX INFO: renamed from: I */
    public zj9 f33823I;

    /* JADX INFO: renamed from: J */
    public lj1 f33824J;

    /* JADX INFO: renamed from: K */
    public re4 f33825K;

    /* JADX INFO: renamed from: L */
    public re4 f33826L;

    /* JADX INFO: renamed from: M */
    public boolean f33827M;

    /* JADX INFO: renamed from: N */
    public final C0288hp f33828N;

    /* JADX INFO: renamed from: O */
    public final xe4 f33829O;

    /* JADX INFO: renamed from: P */
    public gf4 f33830P;

    /* JADX INFO: renamed from: Q */
    public im5 f33831Q;

    /* JADX INFO: renamed from: R */
    public boolean f33832R;

    /* JADX INFO: renamed from: S */
    public ob5 f33833S;

    /* JADX INFO: renamed from: T */
    public ob5 f33834T;

    /* JADX INFO: renamed from: U */
    public C0918yq f33835U;

    /* JADX INFO: renamed from: V */
    public C0955zq f33836V;

    /* JADX INFO: renamed from: W */
    public boolean f33837W;

    /* JADX INFO: renamed from: X */
    public int f33838X;

    /* JADX INFO: renamed from: Y */
    public boolean f33839Y;

    /* JADX INFO: renamed from: i */
    public final boolean f33840i;

    /* JADX INFO: renamed from: j */
    public int f33841j;

    /* JADX INFO: renamed from: k */
    public boolean f33842k;

    /* JADX INFO: renamed from: l */
    public long f33843l;

    /* JADX INFO: renamed from: m */
    public boolean f33844m;

    /* JADX INFO: renamed from: n */
    public boolean f33845n;

    /* JADX INFO: renamed from: o */
    public int f33846o;

    /* JADX INFO: renamed from: p */
    public te4 f33847p;

    /* JADX INFO: renamed from: q */
    public int f33848q;

    /* JADX INFO: renamed from: r */
    public final dz3 f33849r;

    /* JADX INFO: renamed from: s */
    public kf5 f33850s;

    /* JADX INFO: renamed from: t */
    public boolean f33851t;

    /* JADX INFO: renamed from: u */
    public te4 f33852u;

    /* JADX INFO: renamed from: v */
    public ViewTreeObserverOnGlobalLayoutListenerC0429lj f33853v;

    /* JADX INFO: renamed from: w */
    public ak9 f33854w;

    /* JADX INFO: renamed from: x */
    public int f33855x;

    /* JADX INFO: renamed from: y */
    public boolean f33856y;

    /* JADX INFO: renamed from: z */
    public boolean f33857z;

    public te4(int i, boolean z) {
        this.f33840i = z;
        this.f33841j = i;
        this.f33843l = 9223372034707292159L;
        this.f33844m = true;
        this.f33845n = true;
        this.f33846o = -4;
        this.f33849r = new dz3(new kf5(0, new te4[16]), new xh2(this, (byte) 19), (byte) 18);
        this.f33817C = new kf5(0, new te4[16]);
        this.f33818D = true;
        this.f33819E = f33811Z;
        this.f33821G = we4.f38612a;
        this.f33822H = ce4.f4130i;
        this.f33823I = f33813b0;
        lj1.f19921e.getClass();
        this.f33824J = kj1.f17956b;
        re4 re4Var = re4.f30361k;
        this.f33825K = re4Var;
        this.f33826L = re4Var;
        this.f33828N = new C0288hp(this);
        this.f33829O = new xe4(this);
        this.f33832R = true;
        this.f33833S = lb5.f19503i;
    }

    /* JADX INFO: renamed from: W */
    public static void m10199W(te4 te4Var, boolean z, int i) {
        te4 te4VarM10252u;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (te4Var.f33847p == null) {
            sy3.m9965b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = te4Var.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj == null || te4Var.f33856y || te4Var.f33840i) {
            return;
        }
        viewTreeObserverOnGlobalLayoutListenerC0429lj.m6832A(te4Var, true, z, z2);
        if (z3) {
            ev4 ev4Var = te4Var.f33829O.f40199q;
            ev4Var.getClass();
            xe4 xe4Var = ev4Var.f8455n;
            te4 te4VarM10252u2 = xe4Var.f40183a.m10252u();
            re4 re4Var = xe4Var.f40183a.f33825K;
            if (te4VarM10252u2 == null || re4Var == re4.f30361k) {
                return;
            }
            while (te4VarM10252u2.f33825K == re4Var && (te4VarM10252u = te4VarM10252u2.m10252u()) != null) {
                te4VarM10252u2 = te4VarM10252u;
            }
            int iOrdinal = re4Var.ordinal();
            if (iOrdinal == 0) {
                if (te4VarM10252u2.f33847p != null) {
                    m10199W(te4VarM10252u2, z, 6);
                    return;
                } else {
                    m10200Y(te4VarM10252u2, z, 6);
                    return;
                }
            }
            if (iOrdinal != 1) {
                fr2.m3619r("Intrinsics isn't used by the parent");
            } else if (te4VarM10252u2.f33847p != null) {
                te4VarM10252u2.m10224V(z);
            } else {
                te4VarM10252u2.m10225X(z);
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public static void m10200Y(te4 te4Var, boolean z, int i) {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj;
        te4 te4VarM10252u;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (te4Var.f33856y || te4Var.f33840i || (viewTreeObserverOnGlobalLayoutListenerC0429lj = te4Var.f33853v) == null) {
            return;
        }
        viewTreeObserverOnGlobalLayoutListenerC0429lj.m6832A(te4Var, false, z, z2);
        if (z3) {
            xe4 xe4Var = te4Var.f33829O.f40198p.f29751n;
            te4 te4VarM10252u2 = xe4Var.f40183a.m10252u();
            re4 re4Var = xe4Var.f40183a.f33825K;
            if (te4VarM10252u2 == null || re4Var == re4.f30361k) {
                return;
            }
            while (te4VarM10252u2.f33825K == re4Var && (te4VarM10252u = te4VarM10252u2.m10252u()) != null) {
                te4VarM10252u2 = te4VarM10252u;
            }
            int iOrdinal = re4Var.ordinal();
            if (iOrdinal == 0) {
                m10200Y(te4VarM10252u2, z, 6);
            } else if (iOrdinal == 1) {
                te4VarM10252u2.m10225X(z);
            } else {
                fr2.m3619r("Intrinsics isn't used by the parent");
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public static void m10201Z(te4 te4Var) {
        int i = se4.f32178a[te4Var.f33829O.f40186d.ordinal()];
        xe4 xe4Var = te4Var.f33829O;
        if (i != 1) {
            bf2.m1145p(xe4Var.f40186d, "Unexpected state ");
            return;
        }
        if (xe4Var.f40187e) {
            m10199W(te4Var, true, 6);
            return;
        }
        if (xe4Var.f40188f) {
            te4Var.m10224V(true);
        }
        if (te4Var.m10248q()) {
            m10200Y(te4Var, true, 6);
        } else if (te4Var.m10247p()) {
            te4Var.m10225X(true);
        }
    }

    /* JADX INFO: renamed from: j */
    private final String m10202j(te4 te4Var) {
        String strM10236g = m10236g(0);
        te4 te4Var2 = te4Var.f33852u;
        return "Cannot insert " + te4Var + " because it already has a parent or an owner. This tree: " + strM10236g + " Other tree: " + (te4Var2 != null ? te4Var2.m10236g(0) : null);
    }

    /* JADX INFO: renamed from: A */
    public final kf5 m10203A() {
        m10241i0();
        if (this.f33848q == 0) {
            return (kf5) this.f33849r.f6937j;
        }
        kf5 kf5Var = this.f33850s;
        kf5Var.getClass();
        return kf5Var;
    }

    /* JADX INFO: renamed from: B */
    public final void m10204B(long j, cg3 cg3Var, int i, boolean z) {
        C0288hp c0288hp = this.f33828N;
        im5 im5Var = (im5) c0288hp.f13142e;
        wl5 wl5Var = im5.f14780d0;
        ((im5) c0288hp.f13142e).m5181p1(im5.f14785i0, im5Var.m5172g1(j), cg3Var, i, z);
    }

    /* JADX INFO: renamed from: C */
    public final void m10205C(int i, te4 te4Var) {
        if (te4Var.f33852u != null && te4Var.f33853v != null) {
            sy3.m9965b(m10202j(te4Var));
        }
        te4Var.f33852u = this;
        dz3 dz3Var = this.f33849r;
        ((kf5) dz3Var.f6937j).m6247a(i, te4Var);
        ((xh2) dz3Var.f6938k).mo240b();
        m10220R();
        if (te4Var.f33840i) {
            this.f33848q++;
        }
        m10212J();
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
            te4Var.m10230d(viewTreeObserverOnGlobalLayoutListenerC0429lj);
        }
        if (te4Var.f33829O.f40194l > 0) {
            xe4 xe4Var = this.f33829O;
            xe4Var.m12103d(xe4Var.f40194l + 1);
        }
        if (te4Var.f33838X > 0) {
            m10231d0(this.f33838X + 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [nb5] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX INFO: renamed from: D */
    public final void m10206D(boolean z) {
        if (z) {
            te4 te4VarM10252u = m10252u();
            if (te4VarM10252u != null) {
                te4VarM10252u.m10207E();
            } else {
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v;
                if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.invalidate();
                }
            }
        }
        nb5 nb5Var = (nb5) this.f33828N.f13144g;
        if ((nb5Var.f23504l & 2) != 0) {
            while (nb5Var != null) {
                if ((nb5Var.f23503k & 2) != 0) {
                    ?? M11348K = nb5Var;
                    ?? kf5Var = 0;
                    while (M11348K != 0) {
                        if (M11348K instanceof ke4) {
                            zv5 zv5Var = C0823w5.m11352O((ke4) M11348K, 2).f14812b0;
                            if (zv5Var != null) {
                                ((gd3) zv5Var).m4032c();
                            }
                        } else if ((M11348K.f23503k & 2) != 0 && (M11348K instanceof k32)) {
                            nb5 nb5Var2 = ((k32) M11348K).f17225x;
                            int i = 0;
                            M11348K = M11348K;
                            kf5Var = kf5Var;
                            while (nb5Var2 != null) {
                                if ((nb5Var2.f23503k & 2) != 0) {
                                    i++;
                                    kf5Var = kf5Var;
                                    if (i == 1) {
                                        M11348K = nb5Var2;
                                    } else {
                                        if (kf5Var == 0) {
                                            kf5Var = new kf5(0, new nb5[16]);
                                        }
                                        if (M11348K != 0) {
                                            kf5Var.m6248b(M11348K);
                                            M11348K = 0;
                                        }
                                        kf5Var.m6248b(nb5Var2);
                                    }
                                }
                                nb5Var2 = nb5Var2.f23506n;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                            }
                            if (i != 1) {
                            }
                        }
                        M11348K = C0823w5.m11348K(kf5Var);
                    }
                }
                if ((nb5Var.f23504l & 2) == 0) {
                    break;
                } else {
                    nb5Var = nb5Var.f23506n;
                }
            }
        }
        kf5 kf5VarM10203A = m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i2 = kf5VarM10203A.f17778k;
        for (int i3 = 0; i3 < i2; i3++) {
            ((te4) objArr[i3]).m10206D(false);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m10207E() {
        if (this.f33832R) {
            C0288hp c0288hp = this.f33828N;
            im5 im5Var = (yy3) c0288hp.f13141d;
            im5 im5Var2 = ((im5) c0288hp.f13142e).f14789E;
            this.f33831Q = null;
            while (!z14.m12812k(im5Var, im5Var2)) {
                if ((im5Var != null ? im5Var.f14812b0 : null) != null) {
                    this.f33831Q = im5Var;
                    break;
                }
                im5Var = im5Var != null ? im5Var.f14789E : null;
            }
            this.f33832R = false;
        }
        im5 im5Var3 = this.f33831Q;
        if (im5Var3 != null) {
            if (im5Var3.f14812b0 == null) {
                throw ov6.m8177e("layer was not set. This error is usually caused by operating off of the UI thread. Did you call invalidate() instead of postInvalidate()?");
            }
            im5Var3.m5183r1();
            return;
        }
        te4 te4VarM10252u = m10252u();
        if (te4VarM10252u != null) {
            te4VarM10252u.m10207E();
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
            viewTreeObserverOnGlobalLayoutListenerC0429lj.invalidate();
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m10208F() {
        C0288hp c0288hp = this.f33828N;
        im5 im5Var = (im5) c0288hp.f13142e;
        yy3 yy3Var = (yy3) c0288hp.f13141d;
        while (im5Var != yy3Var) {
            im5Var.getClass();
            me4 me4Var = (me4) im5Var;
            zv5 zv5Var = me4Var.f14812b0;
            if (zv5Var != null) {
                ((gd3) zv5Var).m4032c();
            }
            im5Var = me4Var.f14788D;
        }
        zv5 zv5Var2 = yy3Var.f14812b0;
        if (zv5Var2 != null) {
            ((gd3) zv5Var2).m4032c();
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m10209G() {
        m10200Y(this, false, 7);
        kf5 kf5VarM10203A = m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ((te4) objArr[i2]).m10209G();
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m10210H() {
        if (this.f33840i) {
            te4 te4VarM10252u = m10252u();
            if (te4VarM10252u != null) {
                te4VarM10252u.m10210H();
                return;
            }
            return;
        }
        if (this.f33847p != null) {
            m10199W(this, false, 7);
        } else {
            m10200Y(this, false, 7);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m10211I() {
        if (this.f33816B) {
            return;
        }
        if (((em5) this.f33828N.f13140c).f23506n != null || this.f33834T != null) {
            this.f33857z = true;
            return;
        }
        c38 c38Var = this.f33815A;
        this.f33816B = true;
        ck7 ck7Var = new ck7();
        ck7Var.f4584i = new c38();
        bw5 snapshotObserver = we4.m11489a(this).getSnapshotObserver();
        snapshotObserver.f3348a.m4495d(new nt3(this, ck7Var, (byte) 7), snapshotObserver.f3351d, this);
        this.f33816B = false;
        this.f33815A = (c38) ck7Var.f4584i;
        this.f33857z = false;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a = we4.m11489a(this);
        viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.getSemanticsOwner().m6009b(this, c38Var);
        viewTreeObserverOnGlobalLayoutListenerC0429ljM11489a.m6834C();
    }

    /* JADX INFO: renamed from: J */
    public final void m10212J() {
        te4 te4Var;
        if (this.f33848q > 0) {
            this.f33851t = true;
        }
        if (!this.f33840i || (te4Var = this.f33852u) == null) {
            return;
        }
        te4Var.m10212J();
    }

    /* JADX INFO: renamed from: K */
    public final boolean m10213K() {
        return this.f33853v != null;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m10214L() {
        return this.f33829O.f40198p.f29731B;
    }

    /* JADX INFO: renamed from: M */
    public final Boolean m10215M() {
        ev4 ev4Var = this.f33829O.f40199q;
        if (ev4Var != null) {
            return Boolean.valueOf(ev4Var.f8467z != dv4.f6746k);
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public final void m10216N() {
        te4 te4VarM10252u;
        if (this.f33825K == re4.f30361k) {
            m10234f();
        }
        ev4 ev4Var = this.f33829O.f40199q;
        ev4Var.getClass();
        try {
            ev4Var.f8456o = true;
            if (!ev4Var.f8461t) {
                sy3.m9965b("replace() called on item that was not placed");
            }
            ev4Var.f8454K = false;
            boolean z = ev4Var.f8467z != dv4.f6746k;
            ev4Var.m3173A0(ev4Var.f8464w, ev4Var.f8465x, ev4Var.f8466y);
            if (z && !ev4Var.f8454K && (te4VarM10252u = ev4Var.f8455n.f40183a.m10252u()) != null) {
                te4VarM10252u.m10224V(false);
            }
        } finally {
            ev4Var.f8456o = false;
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m10217O(int i, int i2, int i3) {
        int i4;
        int i5;
        if (i == i2) {
            return;
        }
        for (int i6 = 0; i6 < i3; i6++) {
            if (i > i2) {
                i5 = i + i6;
                i4 = i2 + i6;
            } else {
                i4 = (i2 + i3) - 2;
                i5 = i;
            }
            dz3 dz3Var = this.f33849r;
            kf5 kf5Var = (kf5) dz3Var.f6937j;
            xh2 xh2Var = (xh2) dz3Var.f6938k;
            Object objM6257k = kf5Var.m6257k(i5);
            xh2Var.mo240b();
            ((kf5) dz3Var.f6937j).m6247a(i4, (te4) objM6257k);
            xh2Var.mo240b();
        }
        m10220R();
        m10212J();
        m10210H();
    }

    /* JADX INFO: renamed from: P */
    public final void m10218P(te4 te4Var) {
        if (te4Var.f33829O.f40194l > 0) {
            xe4 xe4Var = this.f33829O;
            xe4Var.m12103d(xe4Var.f40194l - 1);
        }
        if (this.f33853v != null) {
            te4Var.m10238h();
        }
        te4Var.f33852u = null;
        if (te4Var.f33838X > 0) {
            m10231d0(this.f33838X - 1);
        }
        ((im5) te4Var.f33828N.f13142e).f14789E = null;
        if (te4Var.f33840i) {
            this.f33848q--;
            kf5 kf5Var = (kf5) te4Var.f33849r.f6937j;
            Object[] objArr = kf5Var.f17776i;
            int i = kf5Var.f17778k;
            for (int i2 = 0; i2 < i; i2++) {
                ((im5) ((te4) objArr[i2]).f33828N.f13142e).f14789E = null;
            }
        }
        m10212J();
        m10220R();
    }

    /* JADX INFO: renamed from: Q */
    public final void m10219Q(im5 im5Var) {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v;
        vj7 rectManager = viewTreeObserverOnGlobalLayoutListenerC0429lj != null ? viewTreeObserverOnGlobalLayoutListenerC0429lj.getRectManager() : null;
        xe4 xe4Var = this.f33829O;
        boolean z = xe4Var.f40186d != pe4.f27191m || m10248q() || m10247p();
        if (this.f33846o != -4 && rectManager != null) {
            if (im5Var == ((im5) this.f33828N.f13142e)) {
                this.f33845n = true;
                if (!z) {
                    rectManager.m11041g(this);
                }
            } else {
                this.f33844m = true;
                kf5 kf5VarM10203A = m10203A();
                Object[] objArr = kf5VarM10203A.f17776i;
                int i = kf5VarM10203A.f17778k;
                for (int i2 = 0; i2 < i; i2++) {
                    te4 te4Var = (te4) objArr[i2];
                    te4Var.f33845n = true;
                    if (!z) {
                        rectManager.m11041g(te4Var);
                    }
                }
                if (this.f33846o != -4) {
                    rectManager.f37186f = true;
                    int iM11039d = rectManager.m11039d(this);
                    long[] jArr = (long[]) rectManager.f37183c.f43517k;
                    int i3 = iM11039d + 2;
                    long j = jArr[i3];
                    jArr[i3] = j | (((j >> 63) & 1) << 60);
                }
                rectManager.m11043j();
            }
        }
        xe4Var.f40198p.m9126C0();
    }

    /* JADX INFO: renamed from: R */
    public final void m10220R() {
        if (!this.f33840i) {
            this.f33818D = true;
            return;
        }
        te4 te4VarM10252u = m10252u();
        if (te4VarM10252u != null) {
            te4VarM10252u.m10220R();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m10221S() {
        dz3 dz3Var = this.f33849r;
        int i = ((kf5) dz3Var.f6937j).f17778k;
        while (true) {
            i--;
            kf5 kf5Var = (kf5) dz3Var.f6937j;
            if (-1 >= i) {
                kf5Var.m6253g();
                ((xh2) dz3Var.f6938k).mo240b();
                return;
            }
            m10218P((te4) kf5Var.f17776i[i]);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m10222T(int i, int i2) {
        if (i2 < 0) {
            sy3.m9964a("count (" + i2 + ") must be greater than 0");
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            dz3 dz3Var = this.f33849r;
            m10218P((te4) ((kf5) dz3Var.f6937j).f17776i[i3]);
            Object objM6257k = ((kf5) dz3Var.f6937j).m6257k(i3);
            ((xh2) dz3Var.f6938k).mo240b();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m10223U() {
        te4 te4VarM10252u;
        if (this.f33825K == re4.f30361k) {
            m10234f();
        }
        r15 r15Var = this.f33829O.f40198p;
        xe4 xe4Var = r15Var.f29751n;
        try {
            r15Var.f29752o = true;
            if (!r15Var.f29756s) {
                sy3.m9965b("replace called on unplaced item");
            }
            boolean z = r15Var.f29731B;
            r15Var.m9132x0(r15Var.f29759v, r15Var.f29762y, r15Var.f29760w, r15Var.f29761x);
            if (z && !r15Var.f29744O && (te4VarM10252u = xe4Var.f40183a.m10252u()) != null) {
                te4VarM10252u.m10225X(false);
            }
            r15Var.f29752o = false;
        } catch (Throwable th) {
            try {
                xe4Var.f40183a.m10228b0(th);
                throw null;
            } catch (Throwable th2) {
                r15Var.f29752o = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m10224V(boolean z) {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj;
        if (this.f33840i || (viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v) == null) {
            return;
        }
        viewTreeObserverOnGlobalLayoutListenerC0429lj.m6833B(this, true, z);
    }

    /* JADX INFO: renamed from: X */
    public final void m10225X(boolean z) {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj;
        if (this.f33840i || (viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v) == null) {
            return;
        }
        viewTreeObserverOnGlobalLayoutListenerC0429lj.m6833B(this, false, z);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5901. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: a */
    public final void m10226a(p000.ob5 r24) {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.te4.m10226a(ob5):void");
    }

    /* JADX INFO: renamed from: a0 */
    public final void m10227a0() {
        kf5 kf5VarM10203A = m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var = (te4) objArr[i2];
            re4 re4Var = te4Var.f33826L;
            te4Var.f33825K = re4Var;
            if (re4Var != re4.f30361k) {
                te4Var.m10227a0();
            }
        }
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: b */
    public final void mo1173b() {
        ak9 ak9Var = this.f33854w;
        if (ak9Var != null) {
            ak9Var.mo1173b();
        }
        gf4 gf4Var = this.f33830P;
        if (gf4Var != null) {
            gf4Var.mo1173b();
        }
        C0288hp c0288hp = this.f33828N;
        im5 im5Var = ((yy3) c0288hp.f13141d).f14788D;
        for (im5 im5Var2 = (im5) c0288hp.f13142e; !z14.m12812k(im5Var2, im5Var) && im5Var2 != null; im5Var2 = im5Var2.f14788D) {
            im5Var2.m5189w1();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m10228b0(Throwable th) throws Throwable {
        lj1 lj1Var = this.f33824J;
        we2 we2Var = gj1.f11202a;
        n16 n16Var = (n16) lj1Var;
        n16Var.getClass();
        fj1 fj1Var = (fj1) j15.m5433A(n16Var, we2Var);
        if (fj1Var == null) {
            throw th;
        }
        r00.m9112s0(th, new ee1(fj1Var, this, (byte) 2));
        throw th;
    }

    @Override // p000.bi1
    /* JADX INFO: renamed from: c */
    public final void mo1174c() {
        C0538oh autofillManager;
        ak9 ak9Var = this.f33854w;
        if (ak9Var != null) {
            ak9Var.mo1174c();
        }
        gf4 gf4Var = this.f33830P;
        if (gf4Var != null) {
            gf4Var.m4079i(true);
        }
        this.f33839Y = true;
        nb5 nb5Var = (dq8) this.f33828N.f13143f;
        for (nb5 nb5Var2 = nb5Var; nb5Var2 != null; nb5Var2 = nb5Var2.f23505m) {
            if (nb5Var2.f23514v) {
                nb5Var2.mo5988i1();
            }
        }
        for (nb5 nb5Var3 = nb5Var; nb5Var3 != null; nb5Var3 = nb5Var3.f23505m) {
            if (nb5Var3.f23514v) {
                nb5Var3.mo5990k1();
            }
        }
        while (nb5Var != null) {
            if (nb5Var.f23514v) {
                nb5Var.mo5987e1();
            }
            nb5Var = nb5Var.f23505m;
        }
        if (m10213K()) {
            this.f33815A = null;
            this.f33857z = false;
        }
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj == null || (autofillManager = viewTreeObserverOnGlobalLayoutListenerC0429lj.getAutofillManager()) == null || !autofillManager.f25380p.m2350f(this.f33841j)) {
            return;
        }
        autofillManager.f25373i.m2263s(autofillManager.f25375k, this.f33841j, false);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m10229c0(e42 e42Var) {
        if (z14.m12812k(this.f33821G, e42Var)) {
            return;
        }
        this.f33821G = e42Var;
        m10210H();
        te4 te4VarM10252u = m10252u();
        if (te4VarM10252u != null) {
            te4VarM10252u.m10207E();
        } else {
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v;
            if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                viewTreeObserverOnGlobalLayoutListenerC0429lj.invalidate();
            }
        }
        m10208F();
        for (nb5 nb5Var = (nb5) this.f33828N.f13144g; nb5Var != null; nb5Var = nb5Var.f23506n) {
            nb5Var.mo3601f();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10230d(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        te4 te4Var;
        c38 c38VarM10254w;
        if (this.f33853v != null) {
            sy3.m9965b("Cannot attach " + this + " as it already is attached.  Tree: " + m10236g(0));
        }
        te4 te4Var2 = this.f33852u;
        if (te4Var2 != null && !z14.m12812k(te4Var2.f33853v, viewTreeObserverOnGlobalLayoutListenerC0429lj)) {
            te4 te4VarM10252u = m10252u();
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2 = te4VarM10252u != null ? te4VarM10252u.f33853v : null;
            String strM10236g = m10236g(0);
            te4 te4Var3 = this.f33852u;
            sy3.m9965b("Attaching to a different owner(" + viewTreeObserverOnGlobalLayoutListenerC0429lj + ") than the parent's owner(" + viewTreeObserverOnGlobalLayoutListenerC0429lj2 + "). This tree: " + strM10236g + " Parent tree: " + (te4Var3 != null ? te4Var3.m10236g(0) : null));
        }
        te4 te4VarM10252u2 = m10252u();
        xe4 xe4Var = this.f33829O;
        if (te4VarM10252u2 == null) {
            xe4Var.f40198p.f29731B = true;
            viewTreeObserverOnGlobalLayoutListenerC0429lj.getRectManager().m11041g(this);
            ev4 ev4Var = xe4Var.f40199q;
            if (ev4Var != null) {
                ev4Var.f8467z = dv4.f6744i;
            }
        }
        C0288hp c0288hp = this.f33828N;
        ((im5) c0288hp.f13142e).f14789E = te4VarM10252u2 != null ? (yy3) te4VarM10252u2.f33828N.f13141d : null;
        this.f33853v = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f33855x = (te4VarM10252u2 != null ? te4VarM10252u2.f33855x : -1) + 1;
        ob5 ob5Var = this.f33834T;
        if (ob5Var != null) {
            m10226a(ob5Var);
        }
        this.f33834T = null;
        viewTreeObserverOnGlobalLayoutListenerC0429lj.m13216getLayoutNodes().m1685i(this.f33841j, this);
        te4 te4Var4 = this.f33852u;
        if (te4Var4 == null || (te4Var = te4Var4.f33847p) == null) {
            te4Var = this.f33847p;
        }
        m10233e0(te4Var);
        if (this.f33847p == null && c0288hp.m4646g(512)) {
            m10233e0(this);
        }
        if (!this.f33839Y) {
            for (nb5 nb5Var = (nb5) c0288hp.f13144g; nb5Var != null; nb5Var = nb5Var.f23506n) {
                nb5Var.mo5986d1();
            }
        }
        kf5 kf5Var = (kf5) this.f33849r.f6937j;
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ((te4) objArr[i2]).m10230d(viewTreeObserverOnGlobalLayoutListenerC0429lj);
        }
        if (!this.f33839Y) {
            c0288hp.m4648i();
        }
        m10210H();
        if (te4VarM10252u2 != null) {
            te4VarM10252u2.m10210H();
        }
        C0918yq c0918yq = this.f33835U;
        if (c0918yq != null) {
            c0918yq.mo37c(viewTreeObserverOnGlobalLayoutListenerC0429lj);
        }
        xe4Var.m12109j();
        if (!this.f33839Y && c0288hp.m4646g(8)) {
            m10211I();
        }
        C0538oh autofillManager = viewTreeObserverOnGlobalLayoutListenerC0429lj.getAutofillManager();
        if (autofillManager == null || (c38VarM10254w = m10254w()) == null || !c38VarM10254w.f3627i.m12111b(l38.f19088r)) {
            return;
        }
        autofillManager.f25380p.m2345a(this.f33841j);
        autofillManager.f25373i.m2263s(autofillManager.f25375k, this.f33841j, true);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m10231d0(int i) {
        te4 te4VarM10252u;
        te4 te4VarM10252u2;
        int i2 = this.f33838X;
        if (i2 != i) {
            if (i > 0 && i2 == 0 && (te4VarM10252u2 = m10252u()) != null) {
                te4VarM10252u2.m10231d0(te4VarM10252u2.f33838X + 1);
            }
            if (i == 0 && this.f33838X > 0 && (te4VarM10252u = m10252u()) != null) {
                te4VarM10252u.m10231d0(te4VarM10252u.f33838X - 1);
            }
            this.f33838X = i;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m10232e() {
        this.f33826L = this.f33825K;
        re4 re4Var = re4.f30361k;
        this.f33825K = re4Var;
        kf5 kf5VarM10203A = m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var = (te4) objArr[i2];
            if (te4Var.f33825K != re4Var) {
                te4Var.m10232e();
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m10233e0(te4 te4Var) {
        if (z14.m12812k(te4Var, this.f33847p)) {
            return;
        }
        this.f33847p = te4Var;
        xe4 xe4Var = this.f33829O;
        if (te4Var != null) {
            if (xe4Var.f40199q == null) {
                xe4Var.f40199q = new ev4(xe4Var);
            }
            C0288hp c0288hp = this.f33828N;
            im5 im5Var = ((yy3) c0288hp.f13141d).f14788D;
            for (im5 im5Var2 = (im5) c0288hp.f13142e; !z14.m12812k(im5Var2, im5Var) && im5Var2 != null; im5Var2 = im5Var2.f14788D) {
                im5Var2.mo5170e1();
            }
        } else {
            xe4Var.f40199q = null;
            xe4Var.f40188f = false;
            xe4Var.f40187e = false;
        }
        m10210H();
    }

    /* JADX INFO: renamed from: f */
    public final void m10234f() {
        this.f33826L = this.f33825K;
        this.f33825K = re4.f30361k;
        kf5 kf5VarM10203A = m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var = (te4) objArr[i2];
            if (te4Var.f33825K == re4.f30360j) {
                te4Var.m10234f();
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m10235f0(s15 s15Var) {
        if (z14.m12812k(this.f33819E, s15Var)) {
            return;
        }
        this.f33819E = s15Var;
        dz3 dz3Var = this.f33820F;
        if (dz3Var != null) {
            ((ky5) dz3Var.f6938k).setValue(s15Var);
        }
        m10210H();
    }

    /* JADX INFO: renamed from: g */
    public final String m10236g(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        kf5 kf5VarM10203A = m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i3 = kf5VarM10203A.f17778k;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(((te4) objArr[i4]).m10236g(i + 1));
        }
        String string = sb.toString();
        return i == 0 ? string.substring(0, string.length() - 1) : string;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m10237g0(ob5 ob5Var) {
        if (this.f33840i && this.f33833S != lb5.f19503i) {
            sy3.m9964a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.f33839Y) {
            sy3.m9964a("modifier is updated when deactivated");
        }
        if (!m10213K()) {
            this.f33834T = ob5Var;
            return;
        }
        m10226a(ob5Var);
        if (this.f33857z) {
            m10211I();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m10238h() {
        ue4 ue4Var;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj == null) {
            te4 te4VarM10252u = m10252u();
            sy3.m9966c("Cannot detach node that is already detached!  Tree: " + (te4VarM10252u != null ? te4VarM10252u.m10236g(0) : null));
            fr2.m3617p();
            return;
        }
        te4 te4VarM10252u2 = m10252u();
        xe4 xe4Var = this.f33829O;
        if (te4VarM10252u2 != null) {
            te4VarM10252u2.m10207E();
            te4VarM10252u2.m10210H();
            r15 r15Var = xe4Var.f40198p;
            re4 re4Var = re4.f30361k;
            r15Var.f29757t = re4Var;
            ev4 ev4Var = xe4Var.f40199q;
            if (ev4Var != null) {
                ev4Var.f8459r = re4Var;
            }
        }
        ue4 ue4Var2 = xe4Var.f40198p.f29736G;
        ue4Var2.f35553b = true;
        ue4Var2.f35554c = false;
        ue4Var2.f35556e = false;
        ue4Var2.f35555d = false;
        ue4Var2.f35557f = false;
        ue4Var2.f35558g = false;
        ue4Var2.f35559h = null;
        ev4 ev4Var2 = xe4Var.f40199q;
        if (ev4Var2 != null && (ue4Var = ev4Var2.f8444A) != null) {
            ue4Var.f35553b = true;
            ue4Var.f35554c = false;
            ue4Var.f35556e = false;
            ue4Var.f35555d = false;
            ue4Var.f35557f = false;
            ue4Var.f35558g = false;
            ue4Var.f35559h = null;
        }
        C0288hp c0288hp = this.f33828N;
        nb5 nb5Var = (dq8) c0288hp.f13143f;
        im5 im5Var = ((yy3) c0288hp.f13141d).f14788D;
        for (im5 im5Var2 = (im5) c0288hp.f13142e; !z14.m12812k(im5Var2, im5Var) && im5Var2 != null; im5Var2 = im5Var2.f14788D) {
            im5Var2.m5152C1();
            if (im5Var2.f14787C.m10214L()) {
                im5Var2.m5191x1();
            }
        }
        C0955zq c0955zq = this.f33836V;
        if (c0955zq != null) {
            c0955zq.mo37c(viewTreeObserverOnGlobalLayoutListenerC0429lj);
        }
        for (nb5 nb5Var2 = nb5Var; nb5Var2 != null; nb5Var2 = nb5Var2.f23505m) {
            if (nb5Var2.f23514v) {
                nb5Var2.mo5990k1();
            }
        }
        this.f33856y = true;
        kf5 kf5Var = (kf5) this.f33849r.f6937j;
        Object[] objArr = kf5Var.f17776i;
        int i = kf5Var.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            ((te4) objArr[i2]).m10238h();
        }
        this.f33856y = false;
        while (nb5Var != null) {
            if (nb5Var.f23514v) {
                nb5Var.mo5987e1();
            }
            nb5Var = nb5Var.f23505m;
        }
        viewTreeObserverOnGlobalLayoutListenerC0429lj.m13216getLayoutNodes().m1683g(this.f33841j);
        au2 au2Var = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19866b0;
        oa1 oa1Var = (oa1) au2Var.f1682e;
        ((rg2) oa1Var.f25076j).m9280u(this);
        ((rg2) oa1Var.f25077k).m9280u(this);
        ((rg2) oa1Var.f25078l).m9280u(this);
        ((kf5) ((d65) au2Var.f1683f).f5580j).m6256j(this);
        viewTreeObserverOnGlobalLayoutListenerC0429lj.f19860S = true;
        C0538oh autofillManager = viewTreeObserverOnGlobalLayoutListenerC0429lj.getAutofillManager();
        if (autofillManager != null && autofillManager.f25380p.m2350f(this.f33841j)) {
            autofillManager.f25373i.m2263s(autofillManager.f25375k, this.f33841j, false);
        }
        viewTreeObserverOnGlobalLayoutListenerC0429lj.getRectManager().m11042h(this);
        this.f33853v = null;
        m10233e0(null);
        this.f33855x = 0;
        r15 r15Var2 = xe4Var.f40198p;
        r15Var2.f29754q = Integer.MAX_VALUE;
        r15Var2.f29753p = Integer.MAX_VALUE;
        r15Var2.f29731B = false;
        ev4 ev4Var3 = xe4Var.f40199q;
        if (ev4Var3 != null) {
            ev4Var3.f8458q = Integer.MAX_VALUE;
            ev4Var3.f8457p = Integer.MAX_VALUE;
            ev4Var3.f8467z = dv4.f6746k;
        }
        if (c0288hp.m4646g(8)) {
            c38 c38Var = this.f33815A;
            this.f33815A = null;
            this.f33857z = false;
            viewTreeObserverOnGlobalLayoutListenerC0429lj.getSemanticsOwner().m6009b(this, c38Var);
            viewTreeObserverOnGlobalLayoutListenerC0429lj.m6834C();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [nb5] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [nb5] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [kf5] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [kf5] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX INFO: renamed from: h0 */
    public final void m10239h0(zj9 zj9Var) {
        if (z14.m12812k(this.f33823I, zj9Var)) {
            return;
        }
        this.f33823I = zj9Var;
        nb5 nb5Var = (nb5) this.f33828N.f13144g;
        if ((nb5Var.f23504l & 16) != 0) {
            while (nb5Var != null) {
                if ((nb5Var.f23503k & 16) != 0) {
                    ?? M11348K = nb5Var;
                    ?? kf5Var = 0;
                    while (M11348K != 0) {
                        if (M11348K instanceof qt6) {
                            ((qt6) M11348K).mo3600R0();
                        } else if ((M11348K.f23503k & 16) != 0 && (M11348K instanceof k32)) {
                            nb5 nb5Var2 = ((k32) M11348K).f17225x;
                            int i = 0;
                            M11348K = M11348K;
                            kf5Var = kf5Var;
                            while (nb5Var2 != null) {
                                if ((nb5Var2.f23503k & 16) != 0) {
                                    i++;
                                    kf5Var = kf5Var;
                                    if (i == 1) {
                                        M11348K = nb5Var2;
                                    } else {
                                        if (kf5Var == 0) {
                                            kf5Var = new kf5(0, new nb5[16]);
                                        }
                                        if (M11348K != 0) {
                                            kf5Var.m6248b(M11348K);
                                            M11348K = 0;
                                        }
                                        kf5Var.m6248b(nb5Var2);
                                    }
                                }
                                nb5Var2 = nb5Var2.f23506n;
                                M11348K = M11348K;
                                kf5Var = kf5Var;
                            }
                            if (i != 1) {
                            }
                        }
                        M11348K = C0823w5.m11348K(kf5Var);
                    }
                }
                if ((nb5Var.f23504l & 16) == 0) {
                    return;
                } else {
                    nb5Var = nb5Var.f23506n;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m10240i(x61 x61Var, dd3 dd3Var) {
        try {
            ((im5) this.f33828N.f13142e).m5168c1(x61Var, dd3Var);
        } catch (Throwable th) {
            m10228b0(th);
            throw null;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m10241i0() {
        if (this.f33848q <= 0 || !this.f33851t) {
            return;
        }
        this.f33851t = false;
        kf5 kf5Var = this.f33850s;
        if (kf5Var == null) {
            kf5Var = new kf5(0, new te4[16]);
            this.f33850s = kf5Var;
        }
        kf5Var.m6253g();
        kf5 kf5Var2 = (kf5) this.f33849r.f6937j;
        Object[] objArr = kf5Var2.f17776i;
        int i = kf5Var2.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var = (te4) objArr[i2];
            if (te4Var.f33840i) {
                kf5Var.m6249c(kf5Var.f17778k, te4Var.m10203A());
            } else {
                kf5Var.m6248b(te4Var);
            }
        }
        xe4 xe4Var = this.f33829O;
        xe4Var.f40198p.f29738I = true;
        ev4 ev4Var = xe4Var.f40199q;
        if (ev4Var != null) {
            ev4Var.f8446C = true;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m10242k() {
        if (this.f33847p != null) {
            m10199W(this, false, 5);
        } else {
            m10200Y(this, false, 5);
        }
        r15 r15Var = this.f33829O.f40198p;
        nl1 nl1Var = r15Var.f29755r ? new nl1(r15Var.f19046l) : null;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f33853v;
        if (nl1Var != null) {
            if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
                viewTreeObserverOnGlobalLayoutListenerC0429lj.m6859w(this, nl1Var.f24018a);
            }
        } else if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
            viewTreeObserverOnGlobalLayoutListenerC0429lj.m6858v(true);
        }
    }

    /* JADX INFO: renamed from: l */
    public final List m10243l() {
        ev4 ev4Var = this.f33829O.f40199q;
        ev4Var.getClass();
        kf5 kf5Var = ev4Var.f8445B;
        xe4 xe4Var = ev4Var.f8455n;
        xe4Var.f40183a.m10245n();
        if (!ev4Var.f8446C) {
            return kf5Var.m6252f();
        }
        te4 te4Var = xe4Var.f40183a;
        kf5 kf5VarM10203A = te4Var.m10203A();
        Object[] objArr = kf5VarM10203A.f17776i;
        int i = kf5VarM10203A.f17778k;
        for (int i2 = 0; i2 < i; i2++) {
            te4 te4Var2 = (te4) objArr[i2];
            int i3 = kf5Var.f17778k;
            ev4 ev4Var2 = te4Var2.f33829O.f40199q;
            ev4Var2.getClass();
            if (i3 <= i2) {
                kf5Var.m6248b(ev4Var2);
            } else {
                Object[] objArr2 = kf5Var.f17776i;
                Object obj = objArr2[i2];
                objArr2[i2] = ev4Var2;
            }
        }
        kf5Var.m6258l(((kf5) ((ne5) te4Var.m10245n()).f23723j).f17778k, kf5Var.f17778k);
        ev4Var.f8446C = false;
        return kf5Var.m6252f();
    }

    /* JADX INFO: renamed from: m */
    public final List m10244m() {
        return this.f33829O.f40198p.m9127m0();
    }

    /* JADX INFO: renamed from: n */
    public final List m10245n() {
        return m10203A().m6252f();
    }

    /* JADX INFO: renamed from: o */
    public final List m10246o() {
        return ((kf5) this.f33849r.f6937j).m6252f();
    }

    /* JADX INFO: renamed from: p */
    public final boolean m10247p() {
        return this.f33829O.f40198p.f29734E;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m10248q() {
        return this.f33829O.f40198p.f29733D;
    }

    /* JADX INFO: renamed from: r */
    public final re4 m10249r() {
        return this.f33829O.f40198p.f29757t;
    }

    /* JADX INFO: renamed from: s */
    public final re4 m10250s() {
        re4 re4Var;
        ev4 ev4Var = this.f33829O.f40199q;
        return (ev4Var == null || (re4Var = ev4Var.f8459r) == null) ? re4.f30361k : re4Var;
    }

    /* JADX INFO: renamed from: t */
    public final dz3 m10251t() {
        dz3 dz3Var = this.f33820F;
        if (dz3Var != null) {
            return dz3Var;
        }
        dz3 dz3Var2 = new dz3(this, this.f33819E);
        this.f33820F = dz3Var2;
        return dz3Var2;
    }

    public final String toString() {
        return j15.m5439G(this) + " children: " + ((kf5) ((ne5) m10245n()).f23723j).f17778k + " measurePolicy: " + this.f33819E + " deactivated: " + this.f33839Y + " isVirtual: " + this.f33840i + " isPlaced: " + m10214L();
    }

    /* JADX INFO: renamed from: u */
    public final te4 m10252u() {
        te4 te4Var = this.f33852u;
        while (te4Var != null && te4Var.f33840i) {
            te4Var = te4Var.f33852u;
        }
        return te4Var;
    }

    /* JADX INFO: renamed from: v */
    public final int m10253v() {
        return this.f33829O.f40198p.f29754q;
    }

    /* JADX INFO: renamed from: w */
    public final c38 m10254w() {
        if (m10213K() && !this.f33839Y && this.f33828N.m4646g(8)) {
            return this.f33815A;
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public final float m10255x() {
        return this.f33829O.f40198p.f29743N;
    }

    /* JADX INFO: renamed from: y */
    public final kf5 m10256y() {
        boolean z = this.f33818D;
        kf5 kf5Var = this.f33817C;
        if (z) {
            kf5Var.m6253g();
            kf5Var.m6249c(kf5Var.f17778k, m10203A());
            Arrays.sort(kf5Var.f17776i, 0, kf5Var.f17778k, f33814c0);
            this.f33818D = false;
        }
        return kf5Var;
    }

    @Override // p000.aw5
    /* JADX INFO: renamed from: z */
    public final boolean mo669z() {
        return m10213K();
    }

    public te4(int i) {
        this(e38.f7080a.addAndGet(1), (i & 1) == 0);
    }
}
