package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s2a implements u3a, gs5, yr5, wr5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31501i;

    /* JADX INFO: renamed from: j */
    public final Object f31502j;

    /* JADX INFO: renamed from: k */
    public final Executor f31503k;

    /* JADX INFO: renamed from: l */
    public final Object f31504l;

    public s2a(Executor executor, xr5 xr5Var) {
        this.f31501i = (byte) 1;
        this.f31502j = new Object();
        this.f31503k = executor;
        this.f31504l = xr5Var;
    }

    /* JADX INFO: renamed from: c */
    private final void m9566c(z3a z3aVar) {
        if (z3aVar.m12881i()) {
            synchronized (this.f31502j) {
            }
            this.f31503k.execute(new a93(this, z3aVar, false, (byte) 17));
        }
    }

    @Override // p000.u3a
    /* JADX INFO: renamed from: a */
    public final void mo9567a(z3a z3aVar) {
        switch (this.f31501i) {
            case 0:
                if (z3aVar.f42808d) {
                    synchronized (this.f31502j) {
                        break;
                    }
                    ((m0a) this.f31503k).getClass();
                    synchronized (this.f31502j) {
                        ((wr5) this.f31504l).mo9568m();
                        break;
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.f31502j) {
                    break;
                }
                this.f31503k.execute(new a93(this, z3aVar, false, (byte) 14));
                return;
            case 2:
                if (z3aVar.m12881i() || z3aVar.f42808d) {
                    return;
                }
                synchronized (this.f31502j) {
                    break;
                }
                this.f31503k.execute(new a93(this, z3aVar, false, (byte) 15));
                return;
            case 3:
                m9566c(z3aVar);
                return;
            default:
                this.f31503k.execute(new a93(this, z3aVar, false, (byte) 19));
                return;
        }
    }

    @Override // p000.gs5
    /* JADX INFO: renamed from: b */
    public final void mo2861b(Object obj) {
        ((z3a) this.f31504l).m12882j(obj);
    }

    @Override // p000.wr5
    /* JADX INFO: renamed from: m */
    public final void mo9568m() {
        ((z3a) this.f31504l).m12884l();
    }

    @Override // p000.yr5
    /* JADX INFO: renamed from: p */
    public final void mo1647p(Exception exc) {
        ((z3a) this.f31504l).m12883k(exc);
    }

    public s2a(Executor executor, yr5 yr5Var) {
        this.f31501i = (byte) 2;
        this.f31502j = new Object();
        this.f31503k = executor;
        this.f31504l = yr5Var;
    }

    public s2a(Executor executor, gs5 gs5Var) {
        this.f31501i = (byte) 3;
        this.f31502j = new Object();
        this.f31503k = executor;
        this.f31504l = gs5Var;
    }

    public s2a(Executor executor, vn8 vn8Var, z3a z3aVar) {
        this.f31501i = (byte) 4;
        this.f31503k = executor;
        this.f31502j = vn8Var;
        this.f31504l = z3aVar;
    }

    public s2a(m0a m0aVar, wr5 wr5Var) {
        this.f31501i = (byte) 0;
        this.f31502j = new Object();
        this.f31503k = m0aVar;
        this.f31504l = wr5Var;
    }
}
