package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b44 implements p34 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ long f2056i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ long f2057j;

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f2058k = 0;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = t00.f33165a;
        f2057j = unsafe.objectFieldOffset(b44.class.getDeclaredField("_state$volatile"));
        f2056i = unsafe.objectFieldOffset(b44.class.getDeclaredField("_parentHandle$volatile"));
    }

    public b44(boolean z) {
        this._state$volatile = z ? AbstractC0021ak.f948z : AbstractC0021ak.f947y;
    }

    /* JADX INFO: renamed from: g0 */
    public static i91 m864g0(ft4 ft4Var) {
        while (ft4Var.mo3662k()) {
            ft4Var = ft4Var.m3661j();
        }
        while (true) {
            ft4Var = ft4Var.m3660i();
            if (!ft4Var.mo3662k()) {
                if (ft4Var instanceof i91) {
                    return (i91) ft4Var;
                }
                if (ft4Var instanceof km5) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    public static String m865n0(Object obj) {
        if (!(obj instanceof v34)) {
            if (obj instanceof yw3) {
                return ((yw3) obj).mo6333g() ? "Active" : "New";
            }
            return obj instanceof of1 ? "Cancelled" : "Completed";
        }
        v34 v34Var = (v34) obj;
        if (v34Var.m10940c()) {
            return "Cancelling";
        }
        return v34Var.m10941d() ? "Completing" : "Active";
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: A */
    public final qo1 mo87A(po1 po1Var) {
        return x11.m11769D(this, po1Var);
    }

    /* JADX INFO: renamed from: C */
    public final Object m866C(nn1 nn1Var) throws Throwable {
        Object objM882W;
        do {
            objM882W = m882W();
            if (!(objM882W instanceof yw3)) {
                if (objM882W instanceof of1) {
                    throw ((of1) objM882W).f25289a;
                }
                return AbstractC0021ak.m330H(objM882W);
            }
        } while (m902m0(objM882W) < 0);
        t34 t34Var = new t34(iz1.m5335C(nn1Var), this);
        t34Var.m10088v();
        t34Var.m10091y(new i61(b04.m741E(this, true, new vq7(t34Var)), (byte) 2));
        return t34Var.m10086t();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[PHI: r0
  0x0037: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #0 {, blocks: (B:22:0x0046, B:24:0x0055, B:27:0x005c, B:33:0x0073, B:31:0x0069, B:32:0x006d), top: B:80:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c A[Catch: all -> 0x008a, TRY_ENTER, TryCatch #0 {, blocks: (B:22:0x0046, B:24:0x0055, B:27:0x005c, B:33:0x0073, B:31:0x0069, B:32:0x006d), top: B:80:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[Catch: all -> 0x008a, TryCatch #0 {, blocks: (B:22:0x0046, B:24:0x0055, B:27:0x005c, B:33:0x0073, B:31:0x0069, B:32:0x006d), top: B:80:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6 A[LOOP:2: B:54:0x00ae->B:60:0x00c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:80:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00da A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x003b, please report this as an issue */
    /* JADX INFO: renamed from: D */
    public final boolean m867D(Object obj) {
        b44 b44Var;
        Throwable thM874M;
        Object objM882W;
        Throwable thM10939b;
        jl9 jl9Var;
        Object objM903o0;
        yw3 yw3Var;
        km5 km5VarM881V;
        v34 v34Var;
        Unsafe unsafe;
        long j;
        Object objM903o1 = AbstractC0021ak.f942t;
        if (mo880U()) {
            do {
                Object objM882W2 = m882W();
                if (!(objM882W2 instanceof yw3) || ((objM882W2 instanceof v34) && ((v34) objM882W2).m10941d())) {
                    objM903o1 = AbstractC0021ak.f942t;
                    break;
                }
                objM903o1 = m903o0(objM882W2, new of1(m874M(obj), false));
            } while (objM903o1 == AbstractC0021ak.f944v);
            if (objM903o1 != AbstractC0021ak.f943u) {
                if (objM903o1 == AbstractC0021ak.f942t) {
                    thM874M = null;
                    loop1: while (true) {
                        objM882W = this.m882W();
                        if (objM882W instanceof v34) {
                            if (objM882W instanceof yw3) {
                                if (thM874M == null) {
                                    thM874M = this.m874M(obj);
                                }
                                yw3Var = (yw3) objM882W;
                                if (yw3Var.mo6333g()) {
                                    km5VarM881V = this.m881V(yw3Var);
                                    if (km5VarM881V == null) {
                                        b44Var = this;
                                    } else {
                                        v34Var = new v34(km5VarM881V, thM874M);
                                        while (true) {
                                            unsafe = t00.f33165a;
                                            j = f2057j;
                                            b44Var = this;
                                            if (unsafe.compareAndSwapObject(b44Var, j, yw3Var, v34Var)) {
                                                b44Var.m894h0(km5VarM881V, thM874M);
                                                objM903o0 = AbstractC0021ak.f942t;
                                            } else if (unsafe.getObjectVolatile(b44Var, j) == yw3Var) {
                                                this = b44Var;
                                            }
                                        }
                                    }
                                    this = b44Var;
                                } else {
                                    b44Var = this;
                                    objM903o0 = b44Var.m903o0(objM882W, new of1(thM874M, false));
                                    if (objM903o0 != AbstractC0021ak.f942t) {
                                        fr2.m3619r(ov6.m8186n(objM882W, "Cannot happen in "));
                                        return false;
                                    }
                                    if (objM903o0 == AbstractC0021ak.f944v) {
                                        this = b44Var;
                                    }
                                }
                            } else {
                                b44Var = this;
                                objM903o0 = AbstractC0021ak.f945w;
                            }
                            objM903o1 = objM903o0;
                            break;
                        }
                        synchronized (objM882W) {
                            if (t00.f33165a.getObjectVolatile((v34) objM882W, v34.f36497j) == AbstractC0021ak.f946x) {
                                jl9Var = AbstractC0021ak.f945w;
                            } else {
                                boolean zM10940c = ((v34) objM882W).m10940c();
                                if (obj == null || !zM10940c) {
                                    if (thM874M == null) {
                                        thM874M = this.m874M(obj);
                                    }
                                    ((v34) objM882W).m10938a(thM874M);
                                }
                                thM10939b = zM10940c ? null : ((v34) objM882W).m10939b();
                                if (thM10939b != null) {
                                    this.m894h0(((v34) objM882W).f36500i, thM10939b);
                                }
                                jl9Var = AbstractC0021ak.f942t;
                            }
                        }
                        b44Var = this;
                        objM903o1 = jl9Var;
                        break;
                    }
                }
                b44Var = this;
                if (objM903o1 != AbstractC0021ak.f942t && objM903o1 != AbstractC0021ak.f943u) {
                    if (objM903o1 == AbstractC0021ak.f945w) {
                        return false;
                    }
                    b44Var.mo893h(objM903o1);
                    return true;
                }
            }
        } else {
            if (objM903o1 == AbstractC0021ak.f942t) {
                thM874M = null;
                loop1: while (true) {
                    objM882W = this.m882W();
                    if (objM882W instanceof v34) {
                        if (objM882W instanceof yw3) {
                            if (thM874M == null) {
                                thM874M = this.m874M(obj);
                            }
                            yw3Var = (yw3) objM882W;
                            if (yw3Var.mo6333g()) {
                                km5VarM881V = this.m881V(yw3Var);
                                if (km5VarM881V == null) {
                                    b44Var = this;
                                } else {
                                    v34Var = new v34(km5VarM881V, thM874M);
                                    while (true) {
                                        unsafe = t00.f33165a;
                                        j = f2057j;
                                        b44Var = this;
                                        if (unsafe.compareAndSwapObject(b44Var, j, yw3Var, v34Var)) {
                                            b44Var.m894h0(km5VarM881V, thM874M);
                                            objM903o0 = AbstractC0021ak.f942t;
                                        } else if (unsafe.getObjectVolatile(b44Var, j) == yw3Var) {
                                            this = b44Var;
                                        }
                                    }
                                }
                                this = b44Var;
                            } else {
                                b44Var = this;
                                objM903o0 = b44Var.m903o0(objM882W, new of1(thM874M, false));
                                if (objM903o0 != AbstractC0021ak.f942t) {
                                    fr2.m3619r(ov6.m8186n(objM882W, "Cannot happen in "));
                                    return false;
                                }
                                if (objM903o0 == AbstractC0021ak.f944v) {
                                    this = b44Var;
                                }
                            }
                        } else {
                            b44Var = this;
                            objM903o0 = AbstractC0021ak.f945w;
                        }
                        objM903o1 = objM903o0;
                        break;
                    }
                    synchronized (objM882W) {
                        if (t00.f33165a.getObjectVolatile((v34) objM882W, v34.f36497j) == AbstractC0021ak.f946x) {
                            jl9Var = AbstractC0021ak.f945w;
                        } else {
                            boolean zM10940c2 = ((v34) objM882W).m10940c();
                            if (obj == null) {
                                if (thM874M == null) {
                                    thM874M = this.m874M(obj);
                                }
                                ((v34) objM882W).m10938a(thM874M);
                            } else {
                                if (thM874M == null) {
                                    thM874M = this.m874M(obj);
                                }
                                ((v34) objM882W).m10938a(thM874M);
                            }
                            if (zM10940c2) {
                            }
                            if (thM10939b != null) {
                                this.m894h0(((v34) objM882W).f36500i, thM10939b);
                            }
                            jl9Var = AbstractC0021ak.f942t;
                        }
                        b44Var = this;
                        objM903o1 = jl9Var;
                        break;
                    }
                }
            }
            b44Var = this;
            if (objM903o1 != AbstractC0021ak.f942t) {
                if (objM903o1 == AbstractC0021ak.f945w) {
                    return false;
                }
                b44Var.mo893h(objM903o1);
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public void mo868E(Throwable th) {
        m867D(th);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m869F(Throwable th) {
        if (mo888c0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        h91 h91Var = (h91) t00.f33165a.getObjectVolatile(this, f2056i);
        if (h91Var == null || h91Var == qm5.f28993i) {
            return z;
        }
        return h91Var.mo4454b(th) || z;
    }

    /* JADX INFO: renamed from: G */
    public String mo870G() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: I */
    public boolean mo871I(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m867D(th) && mo877R();
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: J */
    public final qo1 mo88J(qo1 qo1Var) {
        return x11.m11770E(this, qo1Var);
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: K */
    public final ep3 mo872K() {
        a44 a44Var = a44.f145p;
        o99.m7877w(3, a44Var);
        return new ep3(this, a44Var, (byte) 26);
    }

    /* JADX INFO: renamed from: L */
    public final void m873L(yw3 yw3Var, Object obj) {
        Unsafe unsafe = t00.f33165a;
        long j = f2056i;
        h91 h91Var = (h91) unsafe.getObjectVolatile(this, j);
        if (h91Var != null) {
            h91Var.mo1627a();
            unsafe.putObjectVolatile(this, j, qm5.f28993i);
        }
        sf1 sf1Var = null;
        of1 of1Var = obj instanceof of1 ? (of1) obj : null;
        Throwable th = of1Var != null ? of1Var.f25289a : null;
        if (yw3Var instanceof s34) {
            try {
                ((s34) yw3Var).mo996n(th);
                return;
            } catch (Throwable th2) {
                mo884Y(new sf1("Exception in completion handler " + yw3Var + " for " + this, th2));
                return;
            }
        }
        km5 km5VarMo6334h = yw3Var.mo6334h();
        if (km5VarMo6334h != null) {
            km5VarMo6334h.m3656c(new dp4(1), 1);
            Object objM3659f = km5VarMo6334h.m3659f();
            objM3659f.getClass();
            for (ft4 ft4VarM3660i = (ft4) objM3659f; !ft4VarM3660i.equals(km5VarMo6334h); ft4VarM3660i = ft4VarM3660i.m3660i()) {
                if (ft4VarM3660i instanceof s34) {
                    try {
                        ((s34) ft4VarM3660i).mo996n(th);
                    } catch (Throwable th3) {
                        if (sf1Var != null) {
                            kf2.m6228h(sf1Var, th3);
                        } else {
                            sf1Var = new sf1("Exception in completion handler " + ft4VarM3660i + " for " + this, th3);
                        }
                    }
                }
            }
            if (sf1Var != null) {
                mo884Y(sf1Var);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public final Throwable m874M(Object obj) {
        Throwable thM10939b;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new q34(mo870G(), null, this) : th;
        }
        obj.getClass();
        b44 b44Var = (b44) obj;
        Object objM882W = b44Var.m882W();
        if (objM882W instanceof v34) {
            thM10939b = ((v34) objM882W).m10939b();
        } else if (objM882W instanceof of1) {
            thM10939b = ((of1) objM882W).f25289a;
        } else {
            if (objM882W instanceof yw3) {
                fr2.m3619r(ov6.m8186n(objM882W, "Cannot be cancelling child in this state: "));
                return null;
            }
            thM10939b = null;
        }
        CancellationException cancellationException = thM10939b instanceof CancellationException ? (CancellationException) thM10939b : null;
        return cancellationException == null ? new q34("Parent job is ".concat(m865n0(objM882W)), thM10939b, b44Var) : cancellationException;
    }

    /* JADX INFO: renamed from: N */
    public final Object m875N(v34 v34Var, Object obj) throws Throwable {
        Throwable th;
        b44 b44Var;
        v34 v34Var2;
        of1 of1Var = obj instanceof of1 ? (of1) obj : null;
        Throwable th2 = of1Var != null ? of1Var.f25289a : null;
        synchronized (v34Var) {
            try {
                v34Var.m10940c();
                ArrayList arrayListM10942e = v34Var.m10942e(th2);
                Throwable thM876Q = m876Q(v34Var, arrayListM10942e);
                if (thM876Q != null) {
                    try {
                        if (arrayListM10942e.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListM10942e.size()));
                            int size = arrayListM10942e.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayListM10942e.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != thM876Q && th3 != thM876Q && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    kf2.m6228h(thM876Q, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thM876Q != null && thM876Q != th2) {
                    obj = new of1(thM876Q, false);
                }
                if (thM876Q != null && (m869F(thM876Q) || mo883X(thM876Q))) {
                    obj.getClass();
                    t00.f33165a.compareAndSwapInt((of1) obj, of1.f25288b, 0, 1);
                }
                mo896i0(obj);
                Object cx3Var = obj instanceof yw3 ? new cx3((yw3) obj) : obj;
                while (true) {
                    Unsafe unsafe = t00.f33165a;
                    long j = f2057j;
                    b44Var = this;
                    v34Var2 = v34Var;
                    if (unsafe.compareAndSwapObject(b44Var, j, v34Var2, cx3Var) || unsafe.getObjectVolatile(b44Var, j) != v34Var2) {
                        break;
                    }
                    this = b44Var;
                    v34Var = v34Var2;
                }
                b44Var.m873L(v34Var2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: O */
    public final oo1 mo89O(po1 po1Var) {
        return x11.m11801y(this, po1Var);
    }

    /* JADX INFO: renamed from: Q */
    public final Throwable m876Q(v34 v34Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (v34Var.m10940c()) {
                return new q34(mo870G(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof nz8) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof nz8)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* JADX INFO: renamed from: R */
    public boolean mo877R() {
        return true;
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: S */
    public final z92 mo878S(y73 y73Var) {
        return m886a0(true, new e34(y73Var));
    }

    /* JADX INFO: renamed from: T */
    public final s58 m879T() {
        y34 y34Var = y34.f41249p;
        o99.m7877w(3, y34Var);
        z34 z34Var = z34.f42790p;
        o99.m7877w(3, z34Var);
        return new s58(this, y34Var, z34Var, null, (byte) 20);
    }

    /* JADX INFO: renamed from: U */
    public boolean mo880U() {
        return this instanceof ff1;
    }

    /* JADX INFO: renamed from: V */
    public final km5 m881V(yw3 yw3Var) {
        km5 km5VarMo6334h = yw3Var.mo6334h();
        if (km5VarMo6334h != null) {
            return km5VarMo6334h;
        }
        if (yw3Var instanceof pn2) {
            return new km5();
        }
        if (yw3Var instanceof s34) {
            m901l0((s34) yw3Var);
            return null;
        }
        fr2.m3613l(yw3Var, "State should have list: ");
        return null;
    }

    /* JADX INFO: renamed from: W */
    public final Object m882W() {
        return t00.f33165a.getObjectVolatile(this, f2057j);
    }

    /* JADX INFO: renamed from: X */
    public boolean mo883X(Throwable th) {
        return false;
    }

    /* JADX INFO: renamed from: Z */
    public final void m885Z(p34 p34Var) {
        long j = f2056i;
        qm5 qm5Var = qm5.f28993i;
        if (p34Var == null) {
            t00.f33165a.putObjectVolatile(this, j, qm5Var);
            return;
        }
        p34Var.start();
        h91 h91VarMo904p = p34Var.mo904p(this);
        Unsafe unsafe = t00.f33165a;
        unsafe.putObjectVolatile(this, j, h91VarMo904p);
        if (m887b0()) {
            h91VarMo904p.mo1627a();
            unsafe.putObjectVolatile(this, j, qm5Var);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final z92 m886a0(boolean z, s34 s34Var) {
        b44 b44Var;
        s34 s34Var2;
        boolean zM3656c;
        s34Var.f31515l = this;
        loop0: while (true) {
            Object objM882W = this.m882W();
            if (!(objM882W instanceof pn2)) {
                b44Var = this;
                s34Var2 = s34Var;
                boolean z2 = objM882W instanceof yw3;
                qm5 qm5Var = qm5.f28993i;
                if (z2) {
                    yw3 yw3Var = (yw3) objM882W;
                    km5 km5VarMo6334h = yw3Var.mo6334h();
                    if (km5VarMo6334h == null) {
                        b44Var.m901l0((s34) objM882W);
                    } else {
                        if (s34Var2.mo995m()) {
                            v34 v34Var = yw3Var instanceof v34 ? (v34) yw3Var : null;
                            Throwable thM10939b = v34Var != null ? v34Var.m10939b() : null;
                            if (thM10939b == null) {
                                zM3656c = km5VarMo6334h.m3656c(s34Var2, 5);
                            } else if (z) {
                                s34Var2.mo996n(thM10939b);
                                return qm5Var;
                            }
                        } else {
                            zM3656c = km5VarMo6334h.m3656c(s34Var2, 1);
                        }
                        if (zM3656c) {
                            break;
                        }
                    }
                    this = b44Var;
                    s34Var = s34Var2;
                } else if (z) {
                    Object objM882W2 = b44Var.m882W();
                    of1 of1Var = objM882W2 instanceof of1 ? (of1) objM882W2 : null;
                    s34Var2.mo996n(of1Var != null ? of1Var.f25289a : null);
                }
                return qm5Var;
            }
            pn2 pn2Var = (pn2) objM882W;
            if (pn2Var.f27542i) {
                while (true) {
                    Unsafe unsafe = t00.f33165a;
                    long j = f2057j;
                    b44Var = this;
                    s34Var2 = s34Var;
                    if (!unsafe.compareAndSwapObject(b44Var, j, objM882W, s34Var2)) {
                        if (unsafe.getObjectVolatile(b44Var, j) != objM882W) {
                            break;
                        }
                        this = b44Var;
                        s34Var = s34Var2;
                    } else {
                        break loop0;
                    }
                }
            } else {
                b44Var = this;
                s34Var2 = s34Var;
                b44Var.m899k0(pn2Var);
            }
            this = b44Var;
            s34Var = s34Var2;
        }
        return s34Var2;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m887b0() {
        return !(m882W() instanceof yw3);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean mo888c0() {
        return this instanceof dy0;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m889d0(Object obj) {
        Object objM903o0;
        do {
            objM903o0 = m903o0(m882W(), obj);
            if (objM903o0 == AbstractC0021ak.f942t) {
                return false;
            }
            if (objM903o0 == AbstractC0021ak.f943u) {
                return true;
            }
        } while (objM903o0 == AbstractC0021ak.f944v);
        mo893h(objM903o0);
        return true;
    }

    /* JADX INFO: renamed from: e0 */
    public final Object m890e0(Object obj) {
        Object objM903o0;
        do {
            objM903o0 = m903o0(m882W(), obj);
            if (objM903o0 == AbstractC0021ak.f942t) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                of1 of1Var = obj instanceof of1 ? (of1) obj : null;
                throw new IllegalStateException(str, of1Var != null ? of1Var.f25289a : null);
            }
        } while (objM903o0 == AbstractC0021ak.f944v);
        return objM903o0;
    }

    /* JADX INFO: renamed from: f0 */
    public String mo891f0() {
        return getClass().getSimpleName();
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: g */
    public final boolean mo892g() {
        Object objM882W = m882W();
        return (objM882W instanceof yw3) && ((yw3) objM882W).mo6333g();
    }

    @Override // p000.oo1
    public final po1 getKey() {
        return ko3.f18367w;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m894h0(km5 km5Var, Throwable th) {
        km5Var.m3656c(new dp4(4), 4);
        Object objM3659f = km5Var.m3659f();
        objM3659f.getClass();
        sf1 sf1Var = null;
        for (ft4 ft4VarM3660i = (ft4) objM3659f; !ft4VarM3660i.equals(km5Var); ft4VarM3660i = ft4VarM3660i.m3660i()) {
            if ((ft4VarM3660i instanceof s34) && ((s34) ft4VarM3660i).mo995m()) {
                try {
                    ((s34) ft4VarM3660i).mo996n(th);
                } catch (Throwable th2) {
                    if (sf1Var != null) {
                        kf2.m6228h(sf1Var, th2);
                    } else {
                        sf1Var = new sf1("Exception in completion handler " + ft4VarM3660i + " for " + this, th2);
                    }
                }
            }
        }
        if (sf1Var != null) {
            mo884Y(sf1Var);
        }
        m869F(th);
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: i */
    public void mo895i(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new q34(mo870G(), null, this);
        }
        mo868E(cancellationException);
    }

    @Override // p000.p34
    public final boolean isCancelled() {
        Object objM882W = m882W();
        if (objM882W instanceof of1) {
            return true;
        }
        return (objM882W instanceof v34) && ((v34) objM882W).m10940c();
    }

    /* JADX INFO: renamed from: j */
    public final Object m897j() throws Throwable {
        Object objM882W = m882W();
        if (objM882W instanceof yw3) {
            fr2.m3619r("This job has not completed yet");
            return null;
        }
        if (objM882W instanceof of1) {
            throw ((of1) objM882W).f25289a;
        }
        return AbstractC0021ak.m330H(objM882W);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m899k0(pn2 pn2Var) {
        km5 km5Var = new km5();
        Object ww3Var = pn2Var.f27542i ? km5Var : new ww3(km5Var);
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f2057j;
            b44 b44Var = this;
            pn2 pn2Var2 = pn2Var;
            if (unsafe.compareAndSwapObject(b44Var, j, pn2Var2, ww3Var) || unsafe.getObjectVolatile(b44Var, j) != pn2Var2) {
                return;
            }
            this = b44Var;
            pn2Var = pn2Var2;
        }
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: l */
    public final z92 mo900l(boolean z, boolean z2, y73 y73Var) {
        return m886a0(z2, z ? new d34(y73Var) : new e34(y73Var));
    }

    /* JADX INFO: renamed from: l0 */
    public final void m901l0(s34 s34Var) {
        s34 s34Var2;
        b44 b44Var;
        km5 km5Var = new km5();
        Unsafe unsafe = t00.f33165a;
        unsafe.putObjectVolatile(km5Var, ft4.f9980j, s34Var);
        long j = ft4.f9979i;
        unsafe.putObjectVolatile(km5Var, j, s34Var);
        loop0: while (true) {
            if (s34Var.m3659f() != s34Var) {
                s34Var2 = s34Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = t00.f33165a;
                s34Var2 = s34Var;
                if (unsafe2.compareAndSwapObject(s34Var2, ft4.f9979i, s34Var, km5Var)) {
                    km5Var.m3658e(s34Var2);
                    break loop0;
                }
                b44Var = this;
                s34Var = s34Var2;
                if (unsafe2.getObjectVolatile(s34Var2, j) != s34Var2) {
                    break;
                } else {
                    this = b44Var;
                }
            }
            this = b44Var;
        }
        ft4 ft4VarM3660i = s34Var2.m3660i();
        while (true) {
            Unsafe unsafe3 = t00.f33165a;
            long j2 = f2057j;
            b44 b44Var2 = this;
            if (unsafe3.compareAndSwapObject(b44Var2, j2, s34Var2, ft4VarM3660i) || unsafe3.getObjectVolatile(b44Var2, j2) != s34Var2) {
                return;
            } else {
                this = b44Var2;
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final int m902m0(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof pn2;
        long j = f2057j;
        if (z) {
            if (((pn2) obj).f27542i) {
                return 0;
            }
            pn2 pn2Var = AbstractC0021ak.f948z;
            do {
                unsafe2 = t00.f33165a;
                if (unsafe2.compareAndSwapObject(this, f2057j, obj, pn2Var)) {
                    mo898j0();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof ww3)) {
            return 0;
        }
        km5 km5Var = ((ww3) obj).f39362i;
        do {
            unsafe = t00.f33165a;
            if (unsafe.compareAndSwapObject(this, f2057j, obj, km5Var)) {
                mo898j0();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    /* JADX INFO: renamed from: o0 */
    public final Object m903o0(Object obj, Object obj2) {
        jl9 jl9Var;
        if (!(obj instanceof yw3)) {
            return AbstractC0021ak.f942t;
        }
        if ((!(obj instanceof pn2) && !(obj instanceof s34)) || (obj instanceof i91) || (obj2 instanceof of1)) {
            b44 b44Var = this;
            yw3 yw3Var = (yw3) obj;
            km5 km5VarM881V = b44Var.m881V(yw3Var);
            if (km5VarM881V == null) {
                return AbstractC0021ak.f944v;
            }
            v34 v34Var = yw3Var instanceof v34 ? (v34) yw3Var : null;
            if (v34Var == null) {
                v34Var = new v34(km5VarM881V, null);
            }
            v34 v34Var2 = v34Var;
            synchronized (v34Var2) {
                if (!v34Var2.m10941d()) {
                    t00.f33165a.putIntVolatile(v34Var2, v34.f36498k, 1);
                    if (v34Var2 != yw3Var) {
                        while (true) {
                            Unsafe unsafe = t00.f33165a;
                            long j = f2057j;
                            b44 b44Var2 = b44Var;
                            b44Var = b44Var2;
                            if (unsafe.compareAndSwapObject(b44Var2, j, yw3Var, v34Var2)) {
                                break;
                            }
                            if (unsafe.getObjectVolatile(b44Var, j) != yw3Var) {
                                jl9Var = AbstractC0021ak.f944v;
                            }
                        }
                    }
                    boolean zM10940c = v34Var2.m10940c();
                    of1 of1Var = obj2 instanceof of1 ? (of1) obj2 : null;
                    if (of1Var != null) {
                        v34Var2.m10938a(of1Var.f25289a);
                    }
                    Throwable thM10939b = zM10940c ? null : v34Var2.m10939b();
                    if (thM10939b != null) {
                        b44Var.m894h0(km5VarM881V, thM10939b);
                    }
                    i91 i91VarM864g0 = m864g0(km5VarM881V);
                    if (i91VarM864g0 != null && b44Var.m905p0(v34Var2, i91VarM864g0, obj2)) {
                        return AbstractC0021ak.f943u;
                    }
                    km5VarM881V.m3656c(new dp4(2), 2);
                    i91 i91VarM864g1 = m864g0(km5VarM881V);
                    return (i91VarM864g1 == null || !b44Var.m905p0(v34Var2, i91VarM864g1, obj2)) ? b44Var.m875N(v34Var2, obj2) : AbstractC0021ak.f943u;
                }
                jl9Var = AbstractC0021ak.f942t;
                return jl9Var;
            }
        }
        yw3 yw3Var2 = (yw3) obj;
        Object cx3Var = obj2 instanceof yw3 ? new cx3((yw3) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = t00.f33165a;
            long j2 = f2057j;
            b44 b44Var3 = this;
            if (unsafe2.compareAndSwapObject(b44Var3, j2, yw3Var2, cx3Var)) {
                b44Var3.mo896i0(obj2);
                b44Var3.m873L(yw3Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(b44Var3, j2) != yw3Var2) {
                return AbstractC0021ak.f944v;
            }
            this = b44Var3;
        }
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: p */
    public final h91 mo904p(b44 b44Var) {
        b44 b44Var2;
        i91 i91Var = new i91(b44Var);
        i91Var.f31515l = this;
        loop0: while (true) {
            Object objM882W = this.m882W();
            if (objM882W instanceof pn2) {
                pn2 pn2Var = (pn2) objM882W;
                if (pn2Var.f27542i) {
                    while (true) {
                        Unsafe unsafe = t00.f33165a;
                        long j = f2057j;
                        b44Var2 = this;
                        if (!unsafe.compareAndSwapObject(b44Var2, j, objM882W, i91Var)) {
                            if (unsafe.getObjectVolatile(b44Var2, j) != objM882W) {
                                break;
                            }
                            this = b44Var2;
                        } else {
                            break loop0;
                        }
                    }
                } else {
                    b44Var2 = this;
                    b44Var2.m899k0(pn2Var);
                }
                this = b44Var2;
            } else {
                b44Var2 = this;
                boolean z = objM882W instanceof yw3;
                qm5 qm5Var = qm5.f28993i;
                Throwable thM10939b = null;
                if (!z) {
                    Object objM882W2 = b44Var2.m882W();
                    of1 of1Var = objM882W2 instanceof of1 ? (of1) objM882W2 : null;
                    i91Var.mo996n(of1Var != null ? of1Var.f25289a : null);
                    return qm5Var;
                }
                km5 km5VarMo6334h = ((yw3) objM882W).mo6334h();
                if (km5VarMo6334h != null) {
                    if (km5VarMo6334h.m3656c(i91Var, 7)) {
                        break;
                    }
                    boolean zM3656c = km5VarMo6334h.m3656c(i91Var, 3);
                    Object objM882W3 = b44Var2.m882W();
                    if (objM882W3 instanceof v34) {
                        thM10939b = ((v34) objM882W3).m10939b();
                    } else {
                        of1 of1Var2 = objM882W3 instanceof of1 ? (of1) objM882W3 : null;
                        if (of1Var2 != null) {
                            thM10939b = of1Var2.f25289a;
                        }
                    }
                    i91Var.mo996n(thM10939b);
                    if (zM3656c) {
                        break;
                    }
                    return qm5Var;
                }
                b44Var2.m901l0((s34) objM882W);
                this = b44Var2;
            }
        }
        return i91Var;
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m905p0(v34 v34Var, i91 i91Var, Object obj) {
        while (b04.m741E(i91Var.f14089m, false, new u34(this, v34Var, i91Var, obj)) == qm5.f28993i) {
            i91Var = m864g0(i91Var);
            if (i91Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.p34
    public final boolean start() {
        int iM902m0;
        do {
            iM902m0 = m902m0(m882W());
            if (iM902m0 == 0) {
                return false;
            }
        } while (iM902m0 != 1);
        return true;
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: t */
    public final Object mo906t(nn1 nn1Var) {
        Object objM882W;
        dc9 dc9Var;
        do {
            objM882W = m882W();
            boolean z = objM882W instanceof yw3;
            dc9Var = dc9.f5870a;
            if (!z) {
                b04.m782t(nn1Var.mo914q());
                return dc9Var;
            }
        } while (m902m0(objM882W) < 0);
        t61 t61Var = new t61(1, iz1.m5335C(nn1Var));
        t61Var.m10088v();
        t61Var.m10091y(new i61(b04.m741E(this, true, new wq7(t61Var)), (byte) 2));
        Object objM10086t = t61Var.m10086t();
        ap1 ap1Var = ap1.f1423i;
        if (objM10086t != ap1Var) {
            objM10086t = dc9Var;
        }
        return objM10086t == ap1Var ? objM10086t : dc9Var;
    }

    public final String toString() {
        return (mo891f0() + '{' + m865n0(m882W()) + '}') + '@' + iz1.m5334B(this);
    }

    @Override // p000.p34
    /* JADX INFO: renamed from: w */
    public final CancellationException mo907w() {
        CancellationException cancellationException;
        Object objM882W = m882W();
        if (objM882W instanceof v34) {
            Throwable thM10939b = ((v34) objM882W).m10939b();
            if (thM10939b == null) {
                fr2.m3613l(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thM10939b instanceof CancellationException ? (CancellationException) thM10939b : null;
            return cancellationException == null ? new q34(strConcat, thM10939b, this) : cancellationException;
        }
        if (objM882W instanceof yw3) {
            fr2.m3613l(this, "Job is still new or active: ");
            return null;
        }
        if (!(objM882W instanceof of1)) {
            return new q34(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((of1) objM882W).f25289a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new q34(mo870G(), th, this) : cancellationException;
    }

    /* JADX INFO: renamed from: x */
    public void mo908x(Object obj) {
        mo893h(obj);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: y */
    public final Object mo90y(m83 m83Var, Object obj) {
        return m83Var.mo5o(obj, this);
    }

    /* JADX INFO: renamed from: j0 */
    public void mo898j0() {
    }

    /* JADX INFO: renamed from: Y */
    public void mo884Y(sf1 sf1Var) {
        throw sf1Var;
    }

    /* JADX INFO: renamed from: h */
    public void mo893h(Object obj) {
    }

    /* JADX INFO: renamed from: i0 */
    public void mo896i0(Object obj) {
    }
}
