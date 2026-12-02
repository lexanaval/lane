package p000;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z1a implements u3a, gs5, yr5, wr5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42722i;

    /* JADX INFO: renamed from: j */
    public final Executor f42723j;

    /* JADX INFO: renamed from: k */
    public final on1 f42724k;

    /* JADX INFO: renamed from: l */
    public final z3a f42725l;

    public /* synthetic */ z1a(Executor executor, on1 on1Var, z3a z3aVar, byte b) {
        this.f42722i = b;
        this.f42723j = executor;
        this.f42724k = on1Var;
        this.f42725l = z3aVar;
    }

    @Override // p000.u3a
    /* JADX INFO: renamed from: a */
    public final void mo9567a(z3a z3aVar) {
        byte b = this.f42722i;
        Executor executor = this.f42723j;
        boolean z = false;
        switch (b) {
            case 0:
                executor.execute(new a93(this, z3aVar, z, (byte) 12));
                break;
            default:
                executor.execute(new a93(this, z3aVar, z, (byte) 13));
                break;
        }
    }

    @Override // p000.gs5
    /* JADX INFO: renamed from: b */
    public final void mo2861b(Object obj) {
        this.f42725l.m12882j(obj);
    }

    @Override // p000.wr5
    /* JADX INFO: renamed from: m */
    public final void mo9568m() {
        this.f42725l.m12884l();
    }

    @Override // p000.yr5
    /* JADX INFO: renamed from: p */
    public final void mo1647p(Exception exc) {
        this.f42725l.m12883k(exc);
    }
}
