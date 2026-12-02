package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class of3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25294i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pf3 f25295j;

    public /* synthetic */ of3(pf3 pf3Var, byte b) {
        this.f25294i = b;
        this.f25295j = pf3Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f25294i;
        dc9 dc9Var = dc9.f5870a;
        pf3 pf3Var = this.f25295j;
        switch (b) {
            case 0:
                da9 da9Var = pf3Var.f27222D;
                if (da9Var == null) {
                    throw ml1.m7215c("Font resolution state is not set.");
                }
                da9Var.getValue();
                return dc9Var;
            default:
                da9 da9Var2 = pf3Var.f27222D;
                if (da9Var2 == null) {
                    throw ml1.m7215c("Font resolution state is not set.");
                }
                da9Var2.getValue();
                return dc9Var;
        }
    }
}
