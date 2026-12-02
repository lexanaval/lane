package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kk6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18122i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ok6 f18123j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f18124k;

    public /* synthetic */ kk6(ok6 ok6Var, ef5 ef5Var, byte b) {
        this.f18122i = b;
        this.f18123j = ok6Var;
        this.f18124k = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f18122i;
        ef5 ef5Var = this.f18124k;
        ok6 ok6Var = this.f18123j;
        switch (b) {
            case 0:
                return Boolean.valueOf((((Boolean) ef5Var.getValue()).booleanValue() || ok6Var.f25718e) ? false : true);
            default:
                mt7 mt7Var = mk6.f22381c;
                ((y73) ef5Var.getValue()).mo37c(ok6Var);
                return dc9.f5870a;
        }
    }
}
