package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o50 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24835i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y60 f24836j;

    public /* synthetic */ o50(y60 y60Var, byte b) {
        this.f24835i = b;
        this.f24836j = y60Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f24835i;
        y60 y60Var = this.f24836j;
        switch (b) {
            case 0:
                y60Var.m12453y(true);
                return dc9.f5870a;
            case 1:
                fb4 fb4Var = ((n60) y60Var.f41396d.getValue()).f23308a;
                if (fb4Var != null) {
                    return new kh7(EnumC0527o6.f24867k, fb4Var.f9151b, fb4Var.f9152c, fb4Var.f9150a);
                }
                return null;
            case 2:
                return y60Var.f41395c.m5004m();
            case 3:
                return Long.valueOf(y60Var.f41395c.m5005n());
            case 4:
                id0 id0Var = y60Var.f41395c;
                String strM5004m = id0Var.m5004m();
                if (id0Var.f14301A) {
                    return null;
                }
                return strM5004m;
            default:
                return Long.valueOf(y60Var.f41395c.m5005n());
        }
    }
}
