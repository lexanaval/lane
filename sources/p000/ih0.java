package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ih0 implements j61 {

    /* JADX INFO: renamed from: i */
    public final hh0[] f14572i;

    public ih0(hh0[] hh0VarArr) {
        this.f14572i = hh0VarArr;
    }

    @Override // p000.j61
    /* JADX INFO: renamed from: a */
    public final void mo3286a(Throwable th) {
        m5102b();
    }

    /* JADX INFO: renamed from: b */
    public final void m5102b() {
        for (hh0 hh0Var : this.f14572i) {
            z92 z92Var = hh0Var.f12797n;
            if (z92Var == null) {
                z14.m12800N("handle");
                throw null;
            }
            z92Var.mo1627a();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f14572i + ']';
    }
}
