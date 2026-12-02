package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s25 implements p35 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31460i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r35 f31461j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ s45 f31462k;

    public /* synthetic */ s25(r35 r35Var, s45 s45Var, byte b) {
        this.f31460i = b;
        this.f31461j = r35Var;
        this.f31462k = s45Var;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f31460i;
        s45 s45Var = this.f31462k;
        r35 r35Var = this.f31461j;
        switch (b) {
            case 0:
                dq3Var.mo1274g0(r35Var.f29894c, i, s45Var.m9584b(r35Var.m9177o(), true), true);
                break;
            default:
                dq3Var.mo1267b0(r35Var.f29894c, i, s45Var.m9584b(r35Var.m9177o(), true));
                break;
        }
    }
}
