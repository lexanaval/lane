package p000;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hh0 extends s34 {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ long f12795p = t00.f33165a.objectFieldOffset(hh0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: m */
    public final t61 f12796m;

    /* JADX INFO: renamed from: n */
    public z92 f12797n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ jh0 f12798o;

    public hh0(jh0 jh0Var, t61 t61Var) {
        this.f12798o = jh0Var;
        this.f12796m = t61Var;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: n */
    public final void mo996n(Throwable th) {
        t61 t61Var = this.f12796m;
        if (th != null) {
            jl9 jl9VarM10080H = t61Var.m10080H(new of1(th, false), null);
            if (jl9VarM10080H != null) {
                t61Var.mo9636z(jl9VarM10080H);
                ih0 ih0Var = (ih0) t00.f33165a.getObjectVolatile(this, f12795p);
                if (ih0Var != null) {
                    ih0Var.m5102b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = jh0.f16231b;
        jh0 jh0Var = this.f12798o;
        if (atomicIntegerFieldUpdater.decrementAndGet(jh0Var) == 0) {
            y22[] y22VarArr = jh0Var.f16232a;
            ArrayList arrayList = new ArrayList(y22VarArr.length);
            for (y22 y22Var : y22VarArr) {
                arrayList.add(y22Var.m12398j());
            }
            t61Var.mo913k(arrayList);
        }
    }
}
