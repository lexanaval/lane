package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kv4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18615i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ lv4 f18616j;

    public /* synthetic */ kv4(lv4 lv4Var, byte b) {
        this.f18615i = b;
        this.f18616j = lv4Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f18615i;
        lv4 lv4Var = this.f18616j;
        switch (b) {
            case 0:
                lv4Var.m6996p1();
                return dc9.f5870a;
            case 1:
                return new nq5(lv4Var.f20433K);
            default:
                be4 be4Var = (be4) lv4Var.f20431I.getValue();
                return new nq5(be4Var != null ? be4Var.mo636P(0L) : 9205357640488583168L);
        }
    }
}
