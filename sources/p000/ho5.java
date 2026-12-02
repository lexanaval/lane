package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ho5 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13115i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jo5 f13116j;

    public /* synthetic */ ho5(jo5 jo5Var, byte b) {
        this.f13115i = b;
        this.f13116j = jo5Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f13115i;
        dc9 dc9Var = dc9.f5870a;
        jo5 jo5Var = this.f13116j;
        switch (b) {
            case 0:
                jo5Var.f16518f.m3052j();
                break;
            default:
                ((Number) obj).longValue();
                jo5Var.f16518f.m3051i();
                break;
        }
        return dc9Var;
    }
}
