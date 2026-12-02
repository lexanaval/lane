package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e39 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7081i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ g39 f7082j;

    public /* synthetic */ e39(g39 g39Var, byte b) {
        this.f7081i = b;
        this.f7082j = g39Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f7081i;
        dc9 dc9Var = dc9.f5870a;
        g39 g39Var = this.f7082j;
        switch (b) {
            case 0:
                g39Var.f10452b.m1533O();
                break;
            default:
                c39 c39Var = g39Var.f10452b;
                c39Var.m1533O();
                mg8 mg8Var = c39Var.f3658j;
                d39 d39Var = (d39) mg8Var.getValue();
                String str = d39Var.f5469w;
                if (str != null && d39Var.f5447a != null && c39Var.f3659k.f36466a != null) {
                    mg8Var.m7181m(null, d39.m2214b(d39Var, null, 0L, 0L, false, false, false, null, null, false, null, null, 0L, null, null, null, false, null, false, null, null, null, null, null, og0.m8006b(str, d39Var.f5471y, (e57) c39Var.f3656h.mo37c(str)), null, 0L, null, null, null, false, null, null, null, -16777217, 15));
                }
                break;
        }
        return dc9Var;
    }
}
