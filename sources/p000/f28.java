package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f28 implements j61, yk9 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ long f8757n = t00.f33165a.objectFieldOffset(f28.class.getDeclaredField("state$volatile"));

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f8758o = 0;

    /* JADX INFO: renamed from: i */
    public final qo1 f8759i;

    /* JADX INFO: renamed from: k */
    public Object f8761k;
    private volatile /* synthetic */ Object state$volatile = dz0.f6924j;

    /* JADX INFO: renamed from: j */
    public ArrayList f8760j = new ArrayList(2);

    /* JADX INFO: renamed from: l */
    public int f8762l = -1;

    /* JADX INFO: renamed from: m */
    public Object f8763m = dz0.f6927m;

    public f28(qo1 qo1Var) {
        this.f8759i = qo1Var;
    }

    /* JADX INFO: renamed from: d */
    public static Object m3285d(f28 f28Var, pn1 pn1Var) {
        return t00.f33165a.getObjectVolatile(f28Var, f8757n) instanceof d28 ? f28Var.m3288c(pn1Var) : f28Var.m3289e(pn1Var);
    }

    @Override // p000.j61
    /* JADX INFO: renamed from: a */
    public final void mo3286a(Throwable th) {
        f28 f28Var;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f8757n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == dz0.f6925k) {
                return;
            }
            jl9 jl9Var = dz0.f6926l;
            while (true) {
                Unsafe unsafe2 = t00.f33165a;
                f28Var = this;
                if (unsafe2.compareAndSwapObject(f28Var, f8757n, objectVolatile, jl9Var)) {
                    ArrayList arrayList = f28Var.f8760j;
                    if (arrayList == null) {
                        return;
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((d28) obj).m2195a();
                    }
                    f28Var.f8763m = dz0.f6927m;
                    f28Var.f8760j = null;
                    return;
                }
                if (unsafe2.getObjectVolatile(f28Var, j) != objectVolatile) {
                    break;
                } else {
                    this = f28Var;
                }
            }
            this = f28Var;
        }
    }

    @Override // p000.yk9
    /* JADX INFO: renamed from: b */
    public final void mo3287b(y18 y18Var, int i) {
        this.f8761k = y18Var;
        this.f8762l = i;
    }

    /* JADX INFO: renamed from: c */
    public final Object m3288c(pn1 pn1Var) {
        Unsafe unsafe = t00.f33165a;
        long j = f8757n;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        objectVolatile.getClass();
        d28 d28Var = (d28) objectVolatile;
        Object obj = d28Var.f5394d;
        Object obj2 = this.f8763m;
        ArrayList arrayList = this.f8760j;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                d28 d28Var2 = (d28) obj3;
                if (d28Var2 != d28Var) {
                    d28Var2.m2195a();
                }
            }
            t00.f33165a.putObjectVolatile(this, j, dz0.f6925k);
            this.f8763m = dz0.f6927m;
            this.f8760j = null;
        }
        Object objMo25g = d28Var.f5393c.mo25g(d28Var.f5391a, obj, obj2);
        nn1 nn1Var = d28Var.f5395e;
        return obj == dz0.f6928n ? ((y73) nn1Var).mo37c(pn1Var) : ((m83) nn1Var).mo5o(objMo25g, pn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: e */
    public final Object m3289e(pn1 pn1Var) throws i92 {
        e28 e28Var;
        Object obj;
        t61 t61Var;
        Unsafe unsafe;
        if (pn1Var instanceof e28) {
            e28Var = (e28) pn1Var;
            int i = e28Var.f7057n;
            if ((i & Integer.MIN_VALUE) != 0) {
                e28Var.f7057n = i - Integer.MIN_VALUE;
            } else {
                e28Var = new e28(this, pn1Var);
            }
        } else {
            e28Var = new e28(this, pn1Var);
        }
        e28 e28Var2 = e28Var;
        Object obj2 = e28Var2.f7055l;
        int i2 = e28Var2.f7057n;
        Object obj3 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj2);
            e28Var2.f7057n = 1;
            t61 t61Var2 = new t61(1, iz1.m5335C(e28Var2));
            t61Var2.m10088v();
            loop0: while (true) {
                Unsafe unsafe2 = t00.f33165a;
                long j = f8757n;
                Object objectVolatile = unsafe2.getObjectVolatile(this, j);
                t61 t61Var3 = t61Var2;
                jl9 jl9Var = dz0.f6924j;
                obj = dc9.f5870a;
                if (objectVolatile == jl9Var) {
                    t61 t61Var4 = t61Var3;
                    while (true) {
                        Unsafe unsafe3 = t00.f33165a;
                        t61Var = t61Var4;
                        if (!unsafe3.compareAndSwapObject(this, f8757n, objectVolatile, t61Var4)) {
                            if (unsafe3.getObjectVolatile(this, j) != objectVolatile) {
                                break;
                            }
                            t61Var4 = t61Var;
                        } else {
                            t61Var.m10091y(this);
                            break loop0;
                        }
                    }
                    t61Var2 = t61Var;
                } else {
                    t61Var = t61Var3;
                    if (!(objectVolatile instanceof List)) {
                        if (!(objectVolatile instanceof d28)) {
                            fr2.m3619r(ov6.m8186n(objectVolatile, "unexpected state: "));
                            return null;
                        }
                        d28 d28Var = (d28) objectVolatile;
                        Object obj4 = this.f8763m;
                        C0867xc c0867xc = d28Var.f5396f;
                        t61Var.mo9635r(obj, c0867xc != null ? (n83) c0867xc.mo25g(this, d28Var.f5394d, obj4) : null);
                        break;
                    }
                    do {
                        unsafe = t00.f33165a;
                        if (unsafe.compareAndSwapObject(this, f8757n, objectVolatile, jl9Var)) {
                            Iterator it = ((Iterable) objectVolatile).iterator();
                            while (it.hasNext()) {
                                d28 d28VarM3290f = m3290f(it.next());
                                d28VarM3290f.getClass();
                                d28VarM3290f.f5397g = null;
                                d28VarM3290f.f5398h = -1;
                                m3293i(d28VarM3290f, true);
                            }
                            break;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    t61Var2 = t61Var;
                }
            }
            Object objM10086t = t61Var.m10086t();
            if (objM10086t == obj3) {
                obj = objM10086t;
            }
            if (obj != obj3) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                yy4.m12769w(obj2);
                return obj2;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj2);
        e28Var2.f7057n = 2;
        Object objM3288c = m3288c(e28Var2);
        return objM3288c == obj3 ? obj3 : objM3288c;
    }

    /* JADX INFO: renamed from: f */
    public final d28 m3290f(Object obj) {
        Object obj2;
        ArrayList arrayList = this.f8760j;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i);
            i++;
        } while (((d28) obj2).f5391a != obj);
        d28 d28Var = (d28) obj2;
        if (d28Var != null) {
            return d28Var;
        }
        b85.m937f(obj, " is not found", "Clause with object ");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final void m3291g(ep3 ep3Var, y73 y73Var) {
        m3293i(new d28(this, (b44) ep3Var.f8166j, (n83) ep3Var.f8167k, ih1.f14574k, dz0.f6928n, (zo8) y73Var, null), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final void m3292h(s58 s58Var, m83 m83Var) {
        m3293i(new d28(this, s58Var.f31635j, (n83) s58Var.f31636k, (n83) s58Var.f31637l, null, (zo8) m83Var, (C0867xc) s58Var.f31638m), false);
    }

    /* JADX INFO: renamed from: i */
    public final void m3293i(d28 d28Var, boolean z) {
        Object obj = d28Var.f5391a;
        Unsafe unsafe = t00.f33165a;
        long j = f8757n;
        if (unsafe.getObjectVolatile(this, j) instanceof d28) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.f8760j;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((d28) obj2).f5391a == obj) {
                        b85.m938g(obj, "Cannot use select clauses on the same object: ");
                        return;
                    }
                }
            }
        }
        d28Var.f5392b.mo25g(obj, this, d28Var.f5394d);
        if (this.f8763m != dz0.f6927m) {
            t00.f33165a.putObjectVolatile(this, j, d28Var);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.f8760j;
            arrayList2.getClass();
            arrayList2.add(d28Var);
        }
        d28Var.f5397g = this.f8761k;
        d28Var.f5398h = this.f8762l;
        this.f8761k = null;
        this.f8762l = -1;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m3294j(Object obj, Object obj2) {
        return m3295k(obj, obj2) == 0;
    }

    /* JADX INFO: renamed from: k */
    public final int m3295k(Object obj, Object obj2) {
        f28 f28Var;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Unsafe unsafe3 = t00.f33165a;
            long j = f8757n;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (objectVolatile instanceof s61) {
                d28 d28VarM3290f = this.m3290f(obj);
                if (d28VarM3290f != null) {
                    C0867xc c0867xc = d28VarM3290f.f5396f;
                    n83 n83Var = c0867xc != null ? (n83) c0867xc.mo25g(this, d28VarM3290f.f5394d, obj2) : null;
                    while (true) {
                        Unsafe unsafe4 = t00.f33165a;
                        f28Var = this;
                        if (!unsafe4.compareAndSwapObject(f28Var, f8757n, objectVolatile, d28VarM3290f)) {
                            if (unsafe4.getObjectVolatile(f28Var, j) != objectVolatile) {
                                break;
                            }
                            this = f28Var;
                        } else {
                            s61 s61Var = (s61) objectVolatile;
                            f28Var.f8763m = obj2;
                            jl9 jl9VarMo9634n = s61Var.mo9634n(dc9.f5870a, n83Var);
                            if (jl9VarMo9634n == null) {
                                f28Var.f8763m = dz0.f6927m;
                                return 2;
                            }
                            s61Var.mo9636z(jl9VarMo9634n);
                            return 0;
                        }
                    }
                } else {
                    continue;
                }
            } else {
                f28Var = this;
                if (z14.m12812k(objectVolatile, dz0.f6925k) || (objectVolatile instanceof d28)) {
                    return 3;
                }
                if (z14.m12812k(objectVolatile, dz0.f6926l)) {
                    return 2;
                }
                if (z14.m12812k(objectVolatile, dz0.f6924j)) {
                    List listM13004D = zl5.m13004D(obj);
                    do {
                        unsafe2 = t00.f33165a;
                        if (unsafe2.compareAndSwapObject(f28Var, f8757n, objectVolatile, listM13004D)) {
                            return 1;
                        }
                    } while (unsafe2.getObjectVolatile(f28Var, j) == objectVolatile);
                } else {
                    if (!(objectVolatile instanceof List)) {
                        fr2.m3619r(ov6.m8186n(objectVolatile, "Unexpected state: "));
                        return 0;
                    }
                    ArrayList arrayListM12074y0 = xb1.m12074y0((Collection) objectVolatile, obj);
                    do {
                        unsafe = t00.f33165a;
                        if (unsafe.compareAndSwapObject(f28Var, f8757n, objectVolatile, arrayListM12074y0)) {
                            return 1;
                        }
                    } while (unsafe.getObjectVolatile(f28Var, j) == objectVolatile);
                }
            }
            this = f28Var;
        }
    }
}
