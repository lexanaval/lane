package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o27 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24739i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ f11 f24740j;

    public /* synthetic */ o27(f11 f11Var, byte b) {
        this.f24739i = b;
        this.f24740j = f11Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f24739i;
        f11 f11Var = this.f24740j;
        switch (b) {
            case 0:
                return f11Var.mo3251b(nn1Var, new v17((t07) obj));
            case 1:
                return f11Var.mo3251b(nn1Var, new x17(((Boolean) obj).booleanValue()));
            case 2:
                return f11Var.mo3251b(nn1Var, new b27((sa6) obj));
            default:
                return f11Var.mo3251b(nn1Var, new z17(gp4.m4253v((h17) obj)));
        }
    }
}
