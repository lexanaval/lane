package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lj4 extends nb5 implements e56, jj1, sb3 {

    /* JADX INFO: renamed from: w */
    public C0174em f19937w;

    /* JADX INFO: renamed from: x */
    public sj4 f19938x;

    /* JADX INFO: renamed from: y */
    public yu8 f19939y;

    /* JADX INFO: renamed from: z */
    public final ky5 f19940z = i15.m4847q(null);

    public lj4(C0174em c0174em, sj4 sj4Var, yu8 yu8Var) {
        this.f19937w = c0174em;
        this.f19938x = sj4Var;
        this.f19939y = yu8Var;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        C0174em c0174em = this.f19937w;
        if (c0174em.f7966a != null) {
            vy3.m11159c("Expected textInputModifierNode to be null");
        }
        c0174em.f7966a = this;
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        this.f19937w.m3013k(this);
    }

    @Override // p000.sb3
    /* JADX INFO: renamed from: p0 */
    public final void mo581p0(im5 im5Var) {
        this.f19940z.setValue(im5Var);
    }
}
