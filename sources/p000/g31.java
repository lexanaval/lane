package p000;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g31 implements n31, l41 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ long f10417f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ long f10418g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ long f10419h;
    private volatile int flushBufferSize;

    /* JADX INFO: renamed from: b */
    public final t01 f10420b = new t01();

    /* JADX INFO: renamed from: c */
    public final Object f10421c = new Object();
    volatile /* synthetic */ Object suspensionSlot = y21.f41189b;

    /* JADX INFO: renamed from: d */
    public final t01 f10422d = new t01();

    /* JADX INFO: renamed from: e */
    public final t01 f10423e = new t01();
    volatile /* synthetic */ Object _closedCause = null;
    private volatile /* synthetic */ Object closeHandler = null;

    static {
        Unsafe unsafe = t00.f33165a;
        f10419h = unsafe.objectFieldOffset(g31.class.getDeclaredField("suspensionSlot"));
        f10417f = unsafe.objectFieldOffset(g31.class.getDeclaredField("_closedCause"));
        f10418g = unsafe.objectFieldOffset(g31.class.getDeclaredField("closeHandler"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.n31
    /* JADX INFO: renamed from: a */
    public final void mo1156a(Throwable th) {
        g31 g31Var;
        Throwable thM2807a;
        if (this._closedCause != null) {
            return;
        }
        bb1 bb1Var = new bb1(th);
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f10417f;
            g31Var = this;
            if (unsafe.compareAndSwapObject(g31Var, j, (Object) null, bb1Var) || unsafe.getObjectVolatile(g31Var, j) != null) {
                break;
            } else {
                this = g31Var;
            }
        }
        Throwable th2 = bb1Var.f2403a;
        if (th2 == 0) {
            thM2807a = null;
        } else if (th2 instanceof un1) {
            thM2807a = ((un1) th2).mo7678a();
        } else {
            thM2807a = th2 instanceof CancellationException ? e72.m2807a(((CancellationException) th2).getMessage(), bb1Var.f2403a) : new eb1(th2);
        }
        g31Var.m3916j(thM2807a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.n31
    /* JADX INFO: renamed from: b */
    public final Throwable mo1157b() {
        Throwable th;
        bb1 bb1Var = (bb1) this._closedCause;
        if (bb1Var == null || (th = bb1Var.f2403a) == 0) {
            return null;
        }
        if (th instanceof un1) {
            return ((un1) th).mo7678a();
        }
        return th instanceof CancellationException ? e72.m2807a(((CancellationException) th).getMessage(), bb1Var.f2403a) : new eb1(th);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[LOOP:0: B:27:0x0076->B:33:0x0099, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0106  */
    /* JADX WARN: Code duplicated, block: B:67:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0106 -> B:62:0x0107). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:67:0x00a0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.l41
    /* JADX INFO: renamed from: c */
    public final java.lang.Object mo3912c(p000.nn1 r22) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.g31.mo3912c(nn1):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.l41
    /* JADX INFO: renamed from: d */
    public final t01 mo3913d() throws Throwable {
        Throwable thM2807a;
        if (this._closedCause == null) {
            return this.f10423e;
        }
        bb1 bb1Var = (bb1) this._closedCause;
        if (bb1Var != null) {
            Throwable th = bb1Var.f2403a;
            if (th == 0) {
                thM2807a = null;
            } else if (th instanceof un1) {
                thM2807a = ((un1) th).mo7678a();
            } else {
                thM2807a = th instanceof CancellationException ? e72.m2807a(((CancellationException) th).getMessage(), bb1Var.f2403a) : new gb1(th);
            }
            if (thM2807a != null) {
                throw thM2807a;
            }
        }
        throw new gb1(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.l41
    /* JADX INFO: renamed from: e */
    public final Object mo3914e(nn1 nn1Var) {
        f31 f31Var;
        bb1 bb1Var;
        if (nn1Var instanceof f31) {
            f31Var = (f31) nn1Var;
            int i = f31Var.f8773n;
            if ((i & Integer.MIN_VALUE) != 0) {
                f31Var.f8773n = i - Integer.MIN_VALUE;
            } else {
                f31Var = new f31(this, nn1Var);
            }
        } else {
            f31Var = new f31(this, nn1Var);
        }
        Object obj = f31Var.f8771l;
        int i2 = f31Var.f8773n;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                f31Var.f8773n = 1;
                Object objMo3912c = mo3912c(f31Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo3912c == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
            while (true) {
                Unsafe unsafe = t00.f33165a;
                long j = f10417f;
                g31 g31Var = this;
                boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(g31Var, j, (Object) null, bb1Var);
                dc9 dc9Var = dc9.f5870a;
                if (zCompareAndSwapObject) {
                    g31Var.m3916j(null);
                    return dc9Var;
                }
                if (unsafe.getObjectVolatile(g31Var, j) != null) {
                    return dc9Var;
                }
                this = g31Var;
            }
        } catch (Throwable unused) {
        }
        bb1Var = mr9.f22676a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.n31
    /* JADX INFO: renamed from: f */
    public final t01 mo1158f() throws Throwable {
        Throwable thM2807a;
        bb1 bb1Var = (bb1) this._closedCause;
        if (bb1Var != null) {
            Throwable th = bb1Var.f2403a;
            if (th == 0) {
                thM2807a = null;
            } else if (th instanceof un1) {
                thM2807a = ((un1) th).mo7678a();
            } else {
                thM2807a = th instanceof CancellationException ? e72.m2807a(((CancellationException) th).getMessage(), bb1Var.f2403a) : new gb1(th);
            }
            if (thM2807a != null) {
                throw thM2807a;
            }
        }
        if (this.f10422d.mo287r()) {
            m3918l();
        }
        return this.f10422d;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af A[LOOP:0: B:28:0x0089->B:34:0x00af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x012a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0128 -> B:62:0x012b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:76:0x00a9
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.n31
    /* JADX INFO: renamed from: g */
    public final java.lang.Object mo1159g(int r19, p000.nn1 r20) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.g31.mo1159g(int, nn1):java.lang.Object");
    }

    @Override // p000.n31
    /* JADX INFO: renamed from: h */
    public final boolean mo1160h() {
        if (mo1157b() == null) {
            return this._closedCause != null && this.flushBufferSize == 0 && this.f10422d.mo287r();
        }
        return true;
    }

    @Override // p000.l41
    /* JADX INFO: renamed from: i */
    public final boolean mo3915i() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final void m3916j(Throwable th) {
        x21 x21Var;
        if (th != null) {
            x21Var = new x21(th);
        } else {
            c31.f3600a.getClass();
            x21Var = fv7.f10070A;
        }
        c31 c31Var = (c31) t00.f33165a.getAndSetObject(this, f10419h, x21Var);
        if (c31Var instanceof a31) {
            ((a31) c31Var).m83a(th);
        }
        y73 y73Var = (y73) t00.f33165a.getAndSetObject(this, f10418g, (Object) null);
        if (y73Var != null) {
            y73Var.mo37c(th);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3917k() {
        if (this.f10423e.mo287r()) {
            return;
        }
        synchronized (this.f10421c) {
            t01 t01Var = this.f10423e;
            int i = (int) t01Var.f33168k;
            this.f10420b.m9980t(t01Var);
            this.flushBufferSize += i;
        }
        c31 c31Var = (c31) this.suspensionSlot;
        if (!(c31Var instanceof z21)) {
            return;
        }
        y21 y21Var = y21.f41189b;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f10419h;
            g31 g31Var = this;
            if (unsafe.compareAndSwapObject(g31Var, j, c31Var, y21Var)) {
                ((a31) c31Var).m84b();
                return;
            } else if (unsafe.getObjectVolatile(g31Var, j) != c31Var) {
                return;
            } else {
                this = g31Var;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3918l() {
        synchronized (this.f10421c) {
            this.f10420b.m9981u(this.f10422d);
            this.flushBufferSize = 0;
        }
        c31 c31Var = (c31) this.suspensionSlot;
        if (!(c31Var instanceof b31)) {
            return;
        }
        y21 y21Var = y21.f41189b;
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f10419h;
            g31 g31Var = this;
            if (unsafe.compareAndSwapObject(g31Var, j, c31Var, y21Var)) {
                ((a31) c31Var).m84b();
                return;
            } else if (unsafe.getObjectVolatile(g31Var, j) != c31Var) {
                return;
            } else {
                this = g31Var;
            }
        }
    }

    public final String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }
}
