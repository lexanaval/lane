package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ne8 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23729i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0617qm f23730j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ uj7 f23731k;

    public /* synthetic */ ne8(C0617qm c0617qm, uj7 uj7Var, byte b) {
        this.f23729i = b;
        this.f23730j = c0617qm;
        this.f23731k = uj7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f23729i;
        dc9 dc9Var = dc9.f5870a;
        uj7 uj7Var = this.f23731k;
        md2 md2Var = (md2) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        md2Var.getClass();
        switch (b) {
            case 0:
                float fM7751j = nv4.m7751j(fFloatValue, 0.0f, 1.0f);
                C0617qm c0617qm = this.f23730j;
                c0617qm.m8757h(fM7751j);
                md2Var.mo194y0().m7923v().mo9344l(uj7Var.f35799a, uj7Var.f35800b, uj7Var.f35801c, uj7Var.f35802d, c0617qm);
                break;
            default:
                float fM7751j2 = nv4.m7751j(fFloatValue, 0.0f, 1.0f);
                C0617qm c0617qm2 = this.f23730j;
                c0617qm2.m8757h(fM7751j2);
                md2Var.mo194y0().m7923v().mo9344l(uj7Var.f35799a, uj7Var.f35800b, uj7Var.f35801c, uj7Var.f35802d, c0617qm2);
                break;
        }
        return dc9Var;
    }
}
