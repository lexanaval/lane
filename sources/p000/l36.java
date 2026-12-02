package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l36 {

    /* JADX INFO: renamed from: i */
    public int f19043i;

    /* JADX INFO: renamed from: j */
    public int f19044j;

    /* JADX INFO: renamed from: k */
    public long f19045k = 0;

    /* JADX INFO: renamed from: l */
    public long f19046l = m36.f20785b;

    /* JADX INFO: renamed from: m */
    public long f19047m = 0;

    /* JADX INFO: renamed from: W */
    public abstract int mo3179W(AbstractC0685sf abstractC0685sf);

    /* JADX INFO: renamed from: X */
    public int mo3180X() {
        return (int) (this.f19045k & 4294967295L);
    }

    /* JADX INFO: renamed from: Z */
    public int mo3181Z() {
        return (int) (this.f19045k >> 32);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m6525a0() {
        this.f19043i = nv4.m7752k((int) (this.f19045k >> 32), nl1.m7605j(this.f19046l), nl1.m7603h(this.f19046l));
        int iM7752k = nv4.m7752k((int) (this.f19045k & 4294967295L), nl1.m7604i(this.f19046l), nl1.m7602g(this.f19046l));
        this.f19044j = iM7752k;
        int i = this.f19043i;
        long j = this.f19045k;
        this.f19047m = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (((long) ((iM7752k - ((int) (j & 4294967295L))) / 2)) & 4294967295L);
    }

    /* JADX INFO: renamed from: c0 */
    public abstract void mo3183c0(long j, float f, y73 y73Var);

    /* JADX INFO: renamed from: d0 */
    public void mo3184d0(long j, float f, dd3 dd3Var) {
        mo3183c0(j, f, null);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m6526i0(long j) {
        if (x04.m11749a(this.f19045k, j)) {
            return;
        }
        this.f19045k = j;
        m6525a0();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m6527j0(long j) {
        if (nl1.m7597b(this.f19046l, j)) {
            return;
        }
        this.f19046l = j;
        m6525a0();
    }

    /* JADX INFO: renamed from: y */
    public Object mo31y() {
        return null;
    }
}
