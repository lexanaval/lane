package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qp6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29198i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f29199j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f29200k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f29201l;

    public /* synthetic */ qp6(boolean z, w73 w73Var, ef5 ef5Var, byte b) {
        this.f29198i = b;
        this.f29199j = z;
        this.f29200k = w73Var;
        this.f29201l = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f29198i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f29201l;
        w73 w73Var = this.f29200k;
        boolean z = this.f29199j;
        switch (b) {
            case 0:
                if (!z) {
                    ef5Var.setValue(Boolean.FALSE);
                    w73Var.mo240b();
                }
                break;
            default:
                if (z || w73Var == null) {
                    ef5Var.setValue(Boolean.TRUE);
                } else {
                    w73Var.mo240b();
                }
                break;
        }
        return dc9Var;
    }
}
