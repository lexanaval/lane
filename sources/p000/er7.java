package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class er7 implements na2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8319i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ir7 f8320j;

    public /* synthetic */ er7(ir7 ir7Var, byte b) {
        this.f8319i = b;
        this.f8320j = ir7Var;
    }

    @Override // p000.na2
    /* JADX INFO: renamed from: b */
    public final double mo954b(double d) {
        byte b = this.f8319i;
        ir7 ir7Var = this.f8320j;
        switch (b) {
            case 0:
                return nv4.m7750i(ir7Var.f15071k.mo954b(d), ir7Var.f15065e, ir7Var.f15066f);
            default:
                return ir7Var.f15074n.mo954b(nv4.m7750i(d, ir7Var.f15065e, ir7Var.f15066f));
        }
    }
}
