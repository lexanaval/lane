package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sy7 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33109i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ty7 f33110j;

    public /* synthetic */ sy7(ty7 ty7Var, byte b) {
        this.f33109i = b;
        this.f33110j = ty7Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f33109i;
        ty7 ty7Var = this.f33110j;
        switch (b) {
            case 0:
                return Boolean.valueOf(ty7Var.f23514v);
            default:
                zz2 zz2Var = ty7Var.f34869b0;
                if (!zz2Var.f23501i.f23514v) {
                    return null;
                }
                uz2 uz2VarM13184s1 = zz2Var.m13184s1();
                if (!uz2VarM13184s1.m10835a()) {
                    return null;
                }
                if (uz2VarM13184s1.m10836b()) {
                    return zz2Var.m13182q1(null);
                }
                zz2 zz2VarM7376g = ((mz2) C0823w5.m11356S(zz2Var).getFocusOwner()).m7376g();
                if (zz2VarM7376g != null) {
                    return zz2VarM7376g.m13182q1(C0823w5.m11354Q(zz2Var));
                }
                return null;
        }
    }
}
