package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y25 implements p35 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41214i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r35 f41215j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f41216k;

    public /* synthetic */ y25(r35 r35Var, float f, byte b) {
        this.f41214i = b;
        this.f41215j = r35Var;
        this.f41216k = f;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f41214i;
        float f = this.f41216k;
        r35 r35Var = this.f41215j;
        switch (b) {
            case 0:
                dq3Var.mo1295t(r35Var.f29894c, i, f);
                break;
            case 1:
                dq3Var.mo1297u(r35Var.f29894c, i, f);
                break;
            default:
                int iM9177o = r35Var.m9177o();
                a45 a45Var = r35Var.f29894c;
                if (iM9177o < 6) {
                    dq3Var.mo1297u(a45Var, i, f);
                } else {
                    dq3Var.mo1282m(a45Var, i);
                }
                break;
        }
    }
}
