package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i40 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13700i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ m83 f13701j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f13702k;

    public /* synthetic */ i40(m83 m83Var, ef5 ef5Var, byte b) {
        this.f13700i = b;
        this.f13701j = m83Var;
        this.f13702k = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f13700i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f13702k;
        m83 m83Var = this.f13701j;
        switch (b) {
            case 0:
                m83Var.mo5o((String) ef5Var.getValue(), Boolean.TRUE);
                break;
            default:
                if (!((rq6) ef5Var.getValue()).f31008a) {
                    m83Var.mo5o(0, Boolean.TRUE);
                }
                break;
        }
        return dc9Var;
    }
}
