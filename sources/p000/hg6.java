package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hg6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12769i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yi4 f12770j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f12771k;

    public /* synthetic */ hg6(yi4 yi4Var, int i, byte b) {
        this.f12769i = b;
        this.f12770j = yi4Var;
        this.f12771k = i;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f12769i;
        int i = this.f12771k;
        yi4 yi4Var = this.f12770j;
        switch (b) {
            case 0:
                return Integer.valueOf(yi4Var.m12645i() + (yi4Var.m12644h() * i));
            default:
                ri4 ri4VarM12646j = yi4Var.m12646j();
                si4 si4Var = (si4) xb1.m12068s0(ri4VarM12646j.f30566l);
                int i2 = si4Var != null ? si4Var.f32344a : -1;
                return Boolean.valueOf(ri4VarM12646j.f30569o >= i && i2 >= 0 && i2 >= i + (-5));
        }
    }
}
