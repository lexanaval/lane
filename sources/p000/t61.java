package p000;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class t61 extends l92 implements s61, bp1, yk9 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ long f33420n;

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ long f33421o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ long f33422p;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: l */
    public final nn1 f33423l;

    /* JADX INFO: renamed from: m */
    public final qo1 f33424m;

    static {
        Unsafe unsafe = t00.f33165a;
        f33420n = unsafe.objectFieldOffset(t61.class.getDeclaredField("_decisionAndIndex$volatile"));
        f33422p = unsafe.objectFieldOffset(t61.class.getDeclaredField("_state$volatile"));
        f33421o = unsafe.objectFieldOffset(t61.class.getDeclaredField("_parentHandle$volatile"));
    }

    public t61(int i, nn1 nn1Var) {
        super(i);
        this.f33423l = nn1Var;
        this.f33424m = nn1Var.mo914q();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0748u4.f35069i;
    }

    /* JADX INFO: renamed from: B */
    public static void m10074B(xm5 xm5Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + xm5Var + ", already has " + obj).toString());
    }

    /* JADX INFO: renamed from: G */
    public static Object m10075G(xm5 xm5Var, Object obj, int i, n83 n83Var) {
        if (obj instanceof of1) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (n83Var != null || (xm5Var instanceof j61)) {
            return new mf1(obj, xm5Var instanceof j61 ? (j61) xm5Var : null, n83Var, (CancellationException) null, 16);
        }
        return obj;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m10076A() {
        if (this.f19413k == 2) {
            return t00.f33165a.getObjectVolatile((j92) this.f33423l, j92.f15913p) != null;
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public String mo10053C() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: D */
    public final void m10077D() {
        t61 t61Var;
        nn1 nn1Var = this.f33423l;
        Throwable th = null;
        j92 j92Var = nn1Var instanceof j92 ? (j92) nn1Var : null;
        if (j92Var != null) {
            long j = j92.f15913p;
            loop0: while (true) {
                Object objectVolatile = t00.f33165a.getObjectVolatile(j92Var, j);
                jl9 jl9Var = jo7.f16537k;
                if (objectVolatile == jl9Var) {
                    while (true) {
                        Unsafe unsafe = t00.f33165a;
                        t61 t61Var2 = this;
                        t61Var = t61Var2;
                        if (unsafe.compareAndSwapObject(j92Var, j92.f15913p, jl9Var, t61Var2)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(j92Var, j) != jl9Var) {
                            break;
                        } else {
                            this = t61Var;
                        }
                    }
                    this = t61Var;
                } else {
                    t61Var = this;
                    if (!(objectVolatile instanceof Throwable)) {
                        fr2.m3619r(ov6.m8186n(objectVolatile, "Inconsistent state "));
                        return;
                    }
                    while (true) {
                        Unsafe unsafe2 = t00.f33165a;
                        if (unsafe2.compareAndSwapObject(j92Var, j92.f15913p, objectVolatile, (Object) null)) {
                            th = (Throwable) objectVolatile;
                            break;
                        } else if (unsafe2.getObjectVolatile(j92Var, j) != objectVolatile) {
                            fr2.m3618q("Failed requirement.");
                            return;
                        }
                    }
                }
            }
            if (th != null) {
                t61Var.m10084o();
                t61Var.mo9633a(th);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m10078E(Object obj, int i, n83 n83Var) throws i92 {
        t61 t61Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f33422p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof xm5)) {
                t61 t61Var2 = this;
                if (objectVolatile instanceof v61) {
                    v61 v61Var = (v61) objectVolatile;
                    if (unsafe.compareAndSwapInt(v61Var, v61.f36649c, 0, 1)) {
                        if (n83Var != null) {
                            t61Var2.m10082l(n83Var, v61Var.f25289a, obj);
                            return;
                        }
                        return;
                    }
                }
                fr2.m3619r(ov6.m8186n(obj, "Already resumed, but proposed with update "));
                return;
            }
            Object objM10075G = m10075G((xm5) objectVolatile, obj, i, n83Var);
            while (true) {
                Unsafe unsafe2 = t00.f33165a;
                t61Var = this;
                if (unsafe2.compareAndSwapObject(t61Var, f33422p, objectVolatile, objM10075G)) {
                    if (!t61Var.m10076A()) {
                        t61Var.m10084o();
                    }
                    t61Var.m10085p(i);
                    return;
                } else if (unsafe2.getObjectVolatile(t61Var, j) != objectVolatile) {
                    break;
                } else {
                    this = t61Var;
                }
            }
            this = t61Var;
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m10079F(so1 so1Var) {
        nn1 nn1Var = this.f33423l;
        j92 j92Var = nn1Var instanceof j92 ? (j92) nn1Var : null;
        m10078E(dc9.f5870a, (j92Var != null ? j92Var.f15914l : null) == so1Var ? 4 : this.f19413k, null);
    }

    /* JADX INFO: renamed from: H */
    public final jl9 m10080H(Object obj, n83 n83Var) {
        t61 t61Var;
        jl9 jl9Var = jo7.f16527a;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f33422p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof xm5)) {
                return null;
            }
            Object objM10075G = m10075G((xm5) objectVolatile, obj, this.f19413k, n83Var);
            while (true) {
                Unsafe unsafe2 = t00.f33165a;
                t61Var = this;
                if (unsafe2.compareAndSwapObject(t61Var, f33422p, objectVolatile, objM10075G)) {
                    if (!t61Var.m10076A()) {
                        t61Var.m10084o();
                    }
                    return jl9Var;
                }
                if (unsafe2.getObjectVolatile(t61Var, j) != objectVolatile) {
                    break;
                }
                this = t61Var;
            }
            this = t61Var;
        }
    }

    @Override // p000.s61
    /* JADX INFO: renamed from: a */
    public final boolean mo9633a(Throwable th) {
        Throwable cancellationException;
        t61 t61Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f33422p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof xm5)) {
                return false;
            }
            boolean z = (objectVolatile instanceof j61) || (objectVolatile instanceof y18);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            v61 v61Var = new v61(cancellationException, z);
            while (true) {
                Unsafe unsafe2 = t00.f33165a;
                t61Var = this;
                if (unsafe2.compareAndSwapObject(t61Var, f33422p, objectVolatile, v61Var)) {
                    xm5 xm5Var = (xm5) objectVolatile;
                    if (xm5Var instanceof j61) {
                        t61Var.m10081j((j61) objectVolatile, th);
                    } else if (xm5Var instanceof y18) {
                        t61Var.m10083m((y18) objectVolatile, th);
                    }
                    if (!t61Var.m10076A()) {
                        t61Var.m10084o();
                    }
                    t61Var.m10085p(t61Var.f19413k);
                    return true;
                }
                if (unsafe2.getObjectVolatile(t61Var, j) != objectVolatile) {
                    break;
                }
                this = t61Var;
            }
            this = t61Var;
        }
    }

    @Override // p000.yk9
    /* JADX INFO: renamed from: b */
    public final void mo3287b(y18 y18Var, int i) {
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f33420n;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                fr2.m3619r("invokeOnCancellation should be called at most once");
                return;
            }
            t61 t61Var = this;
            if (unsafe.compareAndSwapInt(t61Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                t61Var.m10091y(y18Var);
                return;
            }
            this = t61Var;
        }
    }

    @Override // p000.l92
    /* JADX INFO: renamed from: c */
    public final void mo6670c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        t61 t61Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f33422p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof xm5) {
                fr2.m3619r("Not completed");
                return;
            }
            if (objectVolatile instanceof of1) {
                return;
            }
            if (objectVolatile instanceof mf1) {
                mf1 mf1Var = (mf1) objectVolatile;
                if (mf1Var.f22135e != null) {
                    fr2.m3619r("Must be called at most once");
                    return;
                }
                mf1 mf1VarM7169a = mf1.m7169a(mf1Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = t00.f33165a;
                    t61 t61Var2 = this;
                    if (unsafe2.compareAndSwapObject(t61Var2, f33422p, objectVolatile, mf1VarM7169a)) {
                        j61 j61Var = mf1Var.f22132b;
                        if (j61Var != null) {
                            t61Var2.m10081j(j61Var, cancellationException);
                        }
                        n83 n83Var = mf1Var.f22133c;
                        if (n83Var != null) {
                            t61Var2.m10082l(n83Var, cancellationException, mf1Var.f22131a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(t61Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        t61Var = t61Var2;
                        break;
                    }
                    this = t61Var2;
                }
            } else {
                t61 t61Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                mf1 mf1Var2 = new mf1(objectVolatile, (j61) null, (n83) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    mf1 mf1Var3 = mf1Var2;
                    Unsafe unsafe3 = t00.f33165a;
                    t61Var = t61Var3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(t61Var, f33422p, objectVolatile, mf1Var3);
                    mf1Var2 = mf1Var3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(t61Var, j) != objectVolatile) {
                        break;
                    } else {
                        t61Var3 = t61Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = t61Var;
        }
    }

    @Override // p000.l92
    /* JADX INFO: renamed from: d */
    public final nn1 mo5534d() {
        return this.f33423l;
    }

    @Override // p000.bp1
    /* JADX INFO: renamed from: e */
    public final bp1 mo1232e() {
        nn1 nn1Var = this.f33423l;
        if (nn1Var instanceof bp1) {
            return (bp1) nn1Var;
        }
        return null;
    }

    @Override // p000.l92
    /* JADX INFO: renamed from: f */
    public final Throwable mo6671f(Object obj) {
        Throwable thMo6671f = super.mo6671f(obj);
        if (thMo6671f != null) {
            return thMo6671f;
        }
        return null;
    }

    @Override // p000.l92
    /* JADX INFO: renamed from: g */
    public final Object mo6672g(Object obj) {
        return obj instanceof mf1 ? ((mf1) obj).f22131a : obj;
    }

    @Override // p000.l92
    /* JADX INFO: renamed from: i */
    public final Object mo5535i() {
        return m10087u();
    }

    /* JADX INFO: renamed from: j */
    public final void m10081j(j61 j61Var, Throwable th) {
        try {
            j61Var.mo3286a(th);
        } catch (Throwable th2) {
            l14.m6475w(this.f33424m, new sf1("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        Throwable thM9410a = rq7.m9410a(obj);
        if (thM9410a != null) {
            obj = new of1(thM9410a, false);
        }
        m10078E(obj, this.f19413k, null);
    }

    /* JADX INFO: renamed from: l */
    public final void m10082l(n83 n83Var, Throwable th, Object obj) {
        qo1 qo1Var = this.f33424m;
        try {
            n83Var.mo25g(th, obj, qo1Var);
        } catch (Throwable th2) {
            l14.m6475w(qo1Var, new sf1("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m10083m(y18 y18Var, Throwable th) {
        qo1 qo1Var = this.f33424m;
        int intVolatile = t00.f33165a.getIntVolatile(this, f33420n) & 536870911;
        if (intVolatile == 536870911) {
            fr2.m3619r("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            y18Var.mo4436h(intVolatile, qo1Var);
        } catch (Throwable th2) {
            l14.m6475w(qo1Var, new sf1("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // p000.s61
    /* JADX INFO: renamed from: n */
    public final jl9 mo9634n(Object obj, n83 n83Var) {
        return m10080H(obj, n83Var);
    }

    /* JADX INFO: renamed from: o */
    public final void m10084o() {
        Unsafe unsafe = t00.f33165a;
        long j = f33421o;
        z92 z92Var = (z92) unsafe.getObjectVolatile(this, j);
        if (z92Var == null) {
            return;
        }
        z92Var.mo1627a();
        unsafe.putObjectVolatile(this, j, qm5.f28993i);
    }

    /* JADX INFO: renamed from: p */
    public final void m10085p(int i) throws i92 {
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f33420n;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    fr2.m3619r("Already resumed");
                    return;
                }
                boolean z = i == 4;
                nn1 nn1Var = this.f33423l;
                if (!z && (nn1Var instanceof j92)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.f19413k;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        j92 j92Var = (j92) nn1Var;
                        so1 so1Var = j92Var.f15914l;
                        qo1 qo1VarMo914q = j92Var.f15915m.mo914q();
                        if (jo7.m5790M(so1Var, qo1VarMo914q)) {
                            jo7.m5789L(so1Var, qo1VarMo914q, this);
                            return;
                        }
                        gr2 gr2VarM13153a = zx8.m13153a();
                        if (gr2VarM13153a.f11674k >= 4294967296L) {
                            gr2VarM13153a.m4260d0(this);
                            return;
                        }
                        gr2VarM13153a.m4261e0(true);
                        try {
                            a25.m68v(this, nn1Var, true);
                            do {
                            } while (gr2VarM13153a.m4263g0());
                        } catch (Throwable th) {
                            try {
                                this.m6673h(th);
                            } finally {
                                gr2VarM13153a.m4259c0(true);
                            }
                        }
                        return;
                    }
                }
                a25.m68v(this, nn1Var, z);
                return;
            }
            t61 t61Var = this;
            if (unsafe.compareAndSwapInt(t61Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = t61Var;
            }
        }
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        return this.f33424m;
    }

    @Override // p000.s61
    /* JADX INFO: renamed from: r */
    public final void mo9635r(Object obj, n83 n83Var) throws i92 {
        m10078E(obj, this.f19413k, n83Var);
    }

    /* JADX INFO: renamed from: s */
    public Throwable mo10054s(b44 b44Var) {
        return b44Var.mo907w();
    }

    /* JADX INFO: renamed from: t */
    public final Object m10086t() {
        p34 p34Var;
        boolean zM10076A = m10076A();
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f33420n;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    fr2.m3619r("Already suspended");
                    return null;
                }
                if (zM10076A) {
                    this.m10077D();
                }
                Object objM10087u = this.m10087u();
                if (objM10087u instanceof of1) {
                    throw ((of1) objM10087u).f25289a;
                }
                int i2 = this.f19413k;
                if ((i2 != 1 && i2 != 2) || (p34Var = (p34) this.f33424m.mo89O(ko3.f18367w)) == null || p34Var.mo892g()) {
                    return this.mo6672g(objM10087u);
                }
                CancellationException cancellationExceptionMo907w = p34Var.mo907w();
                this.mo6670c(cancellationExceptionMo907w);
                throw cancellationExceptionMo907w;
            }
            t61 t61Var = this;
            if (unsafe.compareAndSwapInt(t61Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((z92) unsafe.getObjectVolatile(t61Var, f33421o)) == null) {
                    t61Var.m10089w();
                }
                if (zM10076A) {
                    t61Var.m10077D();
                }
                return ap1.f1423i;
            }
            this = t61Var;
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(mo10053C());
        sb.append('(');
        sb.append(iz1.m5346P(this.f33423l));
        sb.append("){");
        Object objM10087u = m10087u();
        if (objM10087u instanceof xm5) {
            str = "Active";
        } else {
            str = objM10087u instanceof v61 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(iz1.m5334B(this));
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final Object m10087u() {
        return t00.f33165a.getObjectVolatile(this, f33422p);
    }

    /* JADX INFO: renamed from: v */
    public final void m10088v() {
        z92 z92VarM10089w = m10089w();
        if (z92VarM10089w == null || (m10087u() instanceof xm5)) {
            return;
        }
        z92VarM10089w.mo1627a();
        t00.f33165a.putObjectVolatile(this, f33421o, qm5.f28993i);
    }

    /* JADX INFO: renamed from: w */
    public final z92 m10089w() {
        p34 p34Var = (p34) this.f33424m.mo89O(ko3.f18367w);
        if (p34Var == null) {
            return null;
        }
        z92 z92VarM741E = b04.m741E(p34Var, true, new g91(this));
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f33421o;
            t61 t61Var = this;
            if (unsafe.compareAndSwapObject(t61Var, j, (Object) null, z92VarM741E) || unsafe.getObjectVolatile(t61Var, j) != null) {
                break;
            }
            this = t61Var;
        }
        return z92VarM741E;
    }

    /* JADX INFO: renamed from: x */
    public final void m10090x(y73 y73Var) {
        m10091y(new i61(y73Var, (byte) 1));
    }

    /* JADX INFO: renamed from: y */
    public final void m10091y(xm5 xm5Var) {
        xm5 xm5Var2;
        t61 t61Var;
        t61 t61Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = t00.f33165a;
            long j = f33422p;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof C0748u4) {
                while (true) {
                    Unsafe unsafe3 = t00.f33165a;
                    t61 t61Var3 = this;
                    xm5 xm5Var3 = xm5Var;
                    t61Var = t61Var3;
                    xm5Var2 = xm5Var3;
                    if (!unsafe3.compareAndSwapObject(t61Var3, f33422p, objectVolatile, xm5Var3)) {
                        if (unsafe3.getObjectVolatile(t61Var, j) != objectVolatile) {
                            break;
                        }
                        this = t61Var;
                        xm5Var = xm5Var2;
                    } else {
                        return;
                    }
                }
            } else {
                xm5Var2 = xm5Var;
                t61Var = this;
                if ((objectVolatile instanceof j61) || (objectVolatile instanceof y18)) {
                    m10074B(xm5Var2, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof of1) {
                    of1 of1Var = (of1) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(of1Var, of1.f25288b, 0, 1)) {
                        m10074B(xm5Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof v61) {
                        Throwable th = of1Var.f25289a;
                        if (xm5Var2 instanceof j61) {
                            t61Var.m10081j((j61) xm5Var2, th);
                            return;
                        } else {
                            t61Var.m10083m((y18) xm5Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof mf1) {
                    mf1 mf1Var = (mf1) objectVolatile;
                    if (mf1Var.f22132b != null) {
                        m10074B(xm5Var2, objectVolatile);
                        throw null;
                    }
                    if (xm5Var2 instanceof y18) {
                        return;
                    }
                    j61 j61Var = (j61) xm5Var2;
                    Throwable th2 = mf1Var.f22135e;
                    if (th2 != null) {
                        t61Var.m10081j(j61Var, th2);
                        return;
                    }
                    mf1 mf1VarM7169a = mf1.m7169a(mf1Var, j61Var, null, 29);
                    do {
                        unsafe = t00.f33165a;
                        if (unsafe.compareAndSwapObject(t61Var, f33422p, objectVolatile, mf1VarM7169a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(t61Var, j) == objectVolatile);
                } else {
                    if (xm5Var2 instanceof y18) {
                        return;
                    }
                    mf1 mf1Var2 = new mf1(objectVolatile, (j61) xm5Var2, (n83) null, (CancellationException) null, 28);
                    while (true) {
                        mf1 mf1Var3 = mf1Var2;
                        Unsafe unsafe4 = t00.f33165a;
                        t61Var2 = t61Var;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(t61Var2, f33422p, objectVolatile, mf1Var3);
                        mf1Var2 = mf1Var3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(t61Var2, j) != objectVolatile) {
                            break;
                        } else {
                            t61Var = t61Var2;
                        }
                    }
                }
                this = t61Var2;
                xm5Var = xm5Var2;
            }
            t61Var2 = t61Var;
            this = t61Var2;
            xm5Var = xm5Var2;
        }
    }

    @Override // p000.s61
    /* JADX INFO: renamed from: z */
    public final void mo9636z(Object obj) {
        m10085p(this.f19413k);
    }
}
