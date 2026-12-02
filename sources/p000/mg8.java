package p000;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mg8 extends AbstractC0930z1 implements ex2, y83, kg8, bf5 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ long f22218n = t00.f33165a.objectFieldOffset(mg8.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: m */
    public int f22219m;

    public mg8(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d2 A[Catch: all -> 0x00e5, TryCatch #0 {all -> 0x00e5, blocks: (B:14:0x0032, B:26:0x006a, B:28:0x0074, B:30:0x007a, B:31:0x007e, B:33:0x0081, B:42:0x00a1, B:44:0x00b0, B:45:0x00cc, B:47:0x00d2, B:49:0x00d8, B:50:0x00db, B:35:0x0087, B:39:0x008e, B:19:0x0044, B:22:0x004c, B:25:0x005a), top: B:58:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[LOOP:0: B:45:0x00cc->B:63:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00ae -> B:26:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final java.lang.Object mo418a(p000.fx2 r14, p000.nn1 r15) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mg8.mo418a(fx2, nn1):java.lang.Object");
    }

    @Override // p000.y83
    /* JADX INFO: renamed from: b */
    public final ex2 mo2841b(qo1 qo1Var, int i, v01 v01Var) {
        return (((i < 0 || i >= 2) && i != -2) || v01Var != v01.f36343j) ? iz1.m5376z(this, qo1Var, i, v01Var) : this;
    }

    @Override // p000.AbstractC0930z1
    /* JADX INFO: renamed from: d */
    public final AbstractC0003a2 mo7177d() {
        return new ng8();
    }

    @Override // p000.AbstractC0930z1
    /* JADX INFO: renamed from: e */
    public final AbstractC0003a2[] mo7178e() {
        return new ng8[2];
    }

    @Override // p000.kg8
    public final Object getValue() {
        jl9 jl9Var = vv6.f37618A;
        Object objectVolatile = t00.f33165a.getObjectVolatile(this, f22218n);
        if (objectVolatile == jl9Var) {
            return null;
        }
        return objectVolatile;
    }

    @Override // p000.bf5
    /* JADX INFO: renamed from: h */
    public final void mo1153h() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // p000.bf5
    /* JADX INFO: renamed from: i */
    public final boolean mo1154i(Object obj) {
        m7180l(obj);
        return true;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        m7180l(obj);
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m7179k(Object obj, Object obj2) {
        jl9 jl9Var = vv6.f37618A;
        if (obj == null) {
            obj = jl9Var;
        }
        if (obj2 == null) {
            obj2 = jl9Var;
        }
        return m7181m(obj, obj2);
    }

    /* JADX INFO: renamed from: l */
    public final void m7180l(Object obj) {
        if (obj == null) {
            obj = vv6.f37618A;
        }
        m7181m(null, obj);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m7181m(Object obj, Object obj2) {
        int i;
        AbstractC0003a2[] abstractC0003a2Arr;
        jl9 jl9Var;
        synchronized (this) {
            Unsafe unsafe = t00.f33165a;
            long j = f22218n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !z14.m12812k(objectVolatile, obj)) {
                return false;
            }
            if (!z14.m12812k(objectVolatile, obj2)) {
                unsafe.putObjectVolatile(this, j, obj2);
                int i2 = this.f22219m;
                if ((i2 & 1) == 0) {
                    int i3 = i2 + 1;
                    this.f22219m = i3;
                    AbstractC0003a2[] abstractC0003a2Arr2 = this.f42593i;
                    while (true) {
                        ng8[] ng8VarArr = (ng8[]) abstractC0003a2Arr2;
                        if (ng8VarArr != null) {
                            for (ng8 ng8Var : ng8VarArr) {
                                if (ng8Var != null) {
                                    AtomicReference atomicReference = ng8Var.f23808a;
                                    while (true) {
                                        Object obj3 = atomicReference.get();
                                        if (obj3 == null || obj3 == (jl9Var = a25.f74j)) {
                                            break;
                                        }
                                        jl9 jl9Var2 = a25.f73i;
                                        if (obj3 != jl9Var2) {
                                            do {
                                                if (atomicReference.compareAndSet(obj3, jl9Var2)) {
                                                    ((t61) obj3).mo913k(dc9.f5870a);
                                                    break;
                                                }
                                            } while (atomicReference.get() == obj3);
                                        } else {
                                            do {
                                                if (atomicReference.compareAndSet(obj3, jl9Var)) {
                                                    break;
                                                }
                                            } while (atomicReference.get() == obj3);
                                        }
                                    }
                                }
                            }
                        }
                        synchronized (this) {
                            i = this.f22219m;
                            if (i == i3) {
                                this.f22219m = i3 + 1;
                                return true;
                            }
                            abstractC0003a2Arr = this.f42593i;
                        }
                        abstractC0003a2Arr2 = abstractC0003a2Arr;
                        i3 = i;
                    }
                } else {
                    this.f22219m = i2 + 2;
                }
            }
            return true;
        }
    }
}
