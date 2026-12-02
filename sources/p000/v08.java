package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v08 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36370i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ n83 f36371j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ e18 f36372k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ m83 f36373l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f36374m;

    public v08(n83 n83Var, wb4 wb4Var, e18 e18Var, m83 m83Var) {
        this.f36371j = n83Var;
        this.f36374m = wb4Var;
        this.f36372k = e18Var;
        this.f36373l = m83Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Object ob4Var;
        byte b = this.f36370i;
        dc9 dc9Var = dc9.f5870a;
        m83 m83Var = this.f36373l;
        e18 e18Var = this.f36372k;
        Object obj = this.f36374m;
        n83 n83Var = this.f36371j;
        switch (b) {
            case 0:
                cd8 cd8Var = (cd8) obj;
                cd8Var.getClass();
                if (cd8Var instanceof bd8) {
                    ob4Var = new vb4(((bd8) cd8Var).f2533a);
                } else if (cd8Var instanceof xc8) {
                    ob4Var = new rb4(((xc8) cd8Var).f40116a);
                } else {
                    if (!(cd8Var instanceof tc8)) {
                        fr2.m3615n();
                        return null;
                    }
                    ob4Var = new ob4(((tc8) cd8Var).f33725a);
                }
                String str = e18Var.f7024a;
                qc8 qc8Var = e18Var.f7029f;
                if (!((Boolean) n83Var.mo25g(ob4Var, str, qc8Var != null ? qc8Var.f28628b : null)).booleanValue()) {
                    return dc9Var;
                }
                m83Var.mo5o(ob4Var, null);
                return dc9Var;
            default:
                wb4 wb4Var = (wb4) obj;
                if (((Boolean) n83Var.mo25g(wb4Var, e18Var.f7024a, e18Var.f7031h)).booleanValue()) {
                    m83Var.mo5o(wb4Var, null);
                }
                return dc9Var;
        }
    }

    public v08(cd8 cd8Var, n83 n83Var, e18 e18Var, m83 m83Var) {
        this.f36374m = cd8Var;
        this.f36371j = n83Var;
        this.f36372k = e18Var;
        this.f36373l = m83Var;
    }
}
