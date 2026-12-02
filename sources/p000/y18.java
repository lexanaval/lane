package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y18 extends wj1 implements xm5 {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f41185m = AtomicIntegerFieldUpdater.newUpdater(y18.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ long f41186n = t00.f33165a.objectFieldOffset(y18.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    /* JADX INFO: renamed from: l */
    public final long f41187l;

    public y18(long j, y18 y18Var, int i) {
        super(y18Var);
        this.f41187l = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // p000.wj1
    /* JADX INFO: renamed from: d */
    public final boolean mo11571d() {
        return t00.f33165a.getIntVolatile(this, f41186n) == mo4435g() && m11570c() != null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12394f() {
        return f41185m.addAndGet(this, -65536) == mo4435g() && m11570c() != null;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo4435g();

    /* JADX INFO: renamed from: h */
    public abstract void mo4436h(int i, qo1 qo1Var);

    /* JADX INFO: renamed from: i */
    public final void m12395i() {
        if (f41185m.incrementAndGet(this) == mo4435g()) {
            m11572e();
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12396j() {
        while (true) {
            Unsafe unsafe = t00.f33165a;
            long j = f41186n;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.mo4435g() && this.m11570c() != null) {
                return false;
            }
            y18 y18Var = this;
            if (unsafe.compareAndSwapInt(y18Var, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = y18Var;
        }
    }
}
