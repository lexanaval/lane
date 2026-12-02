package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wf4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38632i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ mg4 f38633j;

    public /* synthetic */ wf4(mg4 mg4Var, byte b) {
        this.f38632i = b;
        this.f38633j = mg4Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f38632i;
        mg4 mg4Var = this.f38633j;
        switch (b) {
            case 0:
                return Integer.valueOf(((cg4) mg4Var.f22183e.getValue()).f4246m);
            default:
                dg4 dg4Var = (dg4) xb1.m12068s0(mg4Var.m7175g().f4247n);
                return Integer.valueOf(dg4Var != null ? dg4Var.f6107a : -1);
        }
    }
}
