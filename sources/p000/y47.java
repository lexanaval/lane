package p000;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y47 extends AbstractC0116d0 implements u71, x38 {

    /* JADX INFO: renamed from: m */
    public final f11 f41303m;

    public y47(qo1 qo1Var, f11 f11Var) {
        super(qo1Var, true);
        this.f41303m = f11Var;
    }

    @Override // p000.b44
    /* JADX INFO: renamed from: E */
    public final void mo868E(Throwable th) {
        CancellationException cancellationException = (CancellationException) th;
        this.f41303m.m3254e(cancellationException, true);
        m867D(cancellationException);
    }

    @Override // p000.x38
    /* JADX INFO: renamed from: b */
    public final Object mo3251b(nn1 nn1Var, Object obj) {
        return this.f41303m.mo3251b(nn1Var, obj);
    }

    @Override // p000.x38
    /* JADX INFO: renamed from: c */
    public final boolean mo3252c(Throwable th) {
        return this.f41303m.m3254e(th, false);
    }

    @Override // p000.x38
    /* JADX INFO: renamed from: d */
    public final Object mo3253d(Object obj) {
        return this.f41303m.mo3253d(obj);
    }

    @Override // p000.b44, p000.p34
    /* JADX INFO: renamed from: i */
    public final void mo895i(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new q34(mo870G(), null, this);
        }
        mo868E(cancellationException);
    }

    @Override // p000.u71
    public final w01 iterator() {
        f11 f11Var = this.f41303m;
        f11Var.getClass();
        return new w01(f11Var);
    }

    @Override // p000.u71
    /* JADX INFO: renamed from: m */
    public final s58 mo3262m() {
        return this.f41303m.mo3262m();
    }

    @Override // p000.u71
    /* JADX INFO: renamed from: o */
    public final Object mo3264o() {
        return this.f41303m.mo3264o();
    }

    @Override // p000.AbstractC0116d0
    /* JADX INFO: renamed from: q0 */
    public final void mo2184q0(Throwable th, boolean z) {
        if (this.f41303m.m3254e(th, false) || z) {
            return;
        }
        l14.m6475w(this.f5314l, th);
    }

    @Override // p000.AbstractC0116d0
    /* JADX INFO: renamed from: r0 */
    public final void mo2185r0(Object obj) {
        this.f41303m.mo3252c(null);
    }

    @Override // p000.u71
    /* JADX INFO: renamed from: s */
    public final Object mo3268s(nn1 nn1Var) {
        return this.f41303m.mo3268s(nn1Var);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m12434t0(C0804vn c0804vn) {
        Unsafe unsafe;
        Unsafe unsafe2;
        f11 f11Var = this.f41303m;
        f11Var.getClass();
        long j = f11.f8688t;
        do {
            unsafe = t00.f33165a;
            if (unsafe.compareAndSwapObject(f11Var, f11.f8688t, (Object) null, c0804vn)) {
                return;
            }
        } while (unsafe.getObjectVolatile(f11Var, j) == null);
        while (true) {
            Object objectVolatile = t00.f33165a.getObjectVolatile(f11Var, j);
            jl9 jl9Var = h11.f12033q;
            if (objectVolatile != jl9Var) {
                if (objectVolatile == h11.f12034r) {
                    fr2.m3619r("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    fr2.m3619r(ov6.m8186n(objectVolatile, "Another handler is already registered: "));
                    return;
                }
            }
            jl9 jl9Var2 = h11.f12034r;
            do {
                unsafe2 = t00.f33165a;
                if (unsafe2.compareAndSwapObject(f11Var, f11.f8688t, jl9Var, jl9Var2)) {
                    c0804vn.mo37c(f11Var.m3263n());
                    return;
                }
            } while (unsafe2.getObjectVolatile(f11Var, j) == jl9Var);
        }
    }

    @Override // p000.u71
    /* JADX INFO: renamed from: v */
    public final Object mo3271v(cd1 cd1Var) {
        f11 f11Var = this.f41303m;
        f11Var.getClass();
        return f11.m3233F(f11Var, cd1Var);
    }
}
