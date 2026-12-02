package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q58 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final qn4 f28399i;

    /* JADX INFO: renamed from: j */
    public final dn4 f28400j;

    /* JADX INFO: renamed from: k */
    public boolean f28401k;

    public q58(qn4 qn4Var, dn4 dn4Var) {
        dn4Var.getClass();
        this.f28399i = qn4Var;
        this.f28400j = dn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f28401k) {
            return;
        }
        this.f28399i.m8803d(this.f28400j);
        this.f28401k = true;
    }
}
