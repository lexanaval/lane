package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y63 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41413i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ eh6 f41414j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f41415k;

    public /* synthetic */ y63(ef5 ef5Var, eh6 eh6Var) {
        this.f41413i = (byte) 2;
        this.f41415k = ef5Var;
        this.f41414j = eh6Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        long jM2901e;
        boolean z;
        sa6 sa6Var;
        byte b = this.f41413i;
        eh6 eh6Var = this.f41414j;
        ef5 ef5Var = this.f41415k;
        switch (b) {
            case 0:
                jM2901e = eh6Var.m2901e((sa6) ef5Var.getValue());
                break;
            case 1:
                jM2901e = eh6Var.m2899c((sa6) ef5Var.getValue());
                break;
            default:
                sa6 sa6Var2 = (sa6) ef5Var.getValue();
                long jM2899c = eh6Var.m2899c(sa6Var2);
                Float fValueOf = Float.valueOf(jM2899c > 0 ? nv4.m7751j(eh6Var.m2901e(sa6Var2) / jM2899c, 0.0f, 1.0f) : 0.0f);
                dh6 dh6VarM2900d = eh6Var.m2900d();
                if (dh6VarM2900d != null && (sa6Var = dh6VarM2900d.f6166b) != null) {
                    z = s85.m9674u(sa6Var, sa6Var2);
                }
                return new ox5(fValueOf, Boolean.valueOf(z));
        }
        return Long.valueOf(jM2901e);
    }

    public /* synthetic */ y63(eh6 eh6Var, ef5 ef5Var, byte b) {
        this.f41413i = b;
        this.f41414j = eh6Var;
        this.f41415k = ef5Var;
    }
}
