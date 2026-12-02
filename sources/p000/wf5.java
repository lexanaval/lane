package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wf5 implements s61, yk9 {

    /* JADX INFO: renamed from: i */
    public final t61 f38634i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xf5 f38635j;

    public wf5(xf5 xf5Var, t61 t61Var) {
        this.f38635j = xf5Var;
        this.f38634i = t61Var;
    }

    @Override // p000.s61
    /* JADX INFO: renamed from: a */
    public final boolean mo9633a(Throwable th) {
        return this.f38634i.mo9633a(th);
    }

    @Override // p000.yk9
    /* JADX INFO: renamed from: b */
    public final void mo3287b(y18 y18Var, int i) {
        this.f38634i.mo3287b(y18Var, i);
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: k */
    public final void mo913k(Object obj) {
        this.f38634i.mo913k(obj);
    }

    @Override // p000.s61
    /* JADX INFO: renamed from: n */
    public final jl9 mo9634n(Object obj, n83 n83Var) {
        xf5 xf5Var = this.f38635j;
        C0867xc c0867xc = new C0867xc(xf5Var, this);
        jl9 jl9VarM10080H = this.f38634i.m10080H((dc9) obj, c0867xc);
        if (jl9VarM10080H != null) {
            xf5.f40240q.set(xf5Var, null);
        }
        return jl9VarM10080H;
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public final qo1 mo914q() {
        return this.f38634i.f33424m;
    }

    @Override // p000.s61
    /* JADX INFO: renamed from: r */
    public final void mo9635r(Object obj, n83 n83Var) throws i92 {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = xf5.f40240q;
        xf5 xf5Var = this.f38635j;
        atomicReferenceFieldUpdater.set(xf5Var, null);
        oy4 oy4Var = new oy4(xf5Var, this, (byte) 4);
        t61 t61Var = this.f38634i;
        t61Var.m10078E(dc9.f5870a, t61Var.f19413k, new C0867xc((Object) oy4Var, (byte) 9));
    }

    @Override // p000.s61
    /* JADX INFO: renamed from: z */
    public final void mo9636z(Object obj) {
        this.f38634i.mo9636z(obj);
    }
}
