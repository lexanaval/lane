package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q27 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28265i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ f11 f28266j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ se7 f28267k;

    public /* synthetic */ q27(f11 f11Var, se7 se7Var, byte b) {
        this.f28265i = b;
        this.f28266j = f11Var;
        this.f28267k = se7Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f28265i;
        se7 se7Var = this.f28267k;
        f11 f11Var = this.f28266j;
        switch (b) {
            case 0:
                return f11Var.mo3251b(nn1Var, new u17((t07) se7Var.f32186i.getValue(), (String) obj));
            default:
                return f11Var.mo3251b(nn1Var, new g27((sa6) se7Var.f32186i.getValue()));
        }
    }
}
