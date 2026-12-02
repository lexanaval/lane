package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kk0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18104i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f18105j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f18106k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f18107l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ef5 f18108m;

    public /* synthetic */ kk0(ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, byte b) {
        this.f18104i = b;
        this.f18105j = ef5Var;
        this.f18106k = ef5Var2;
        this.f18107l = ef5Var3;
        this.f18108m = ef5Var4;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f18104i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f18108m;
        ef5 ef5Var2 = this.f18107l;
        ef5 ef5Var3 = this.f18106k;
        ef5 ef5Var4 = this.f18105j;
        switch (b) {
            case 0:
                if (!((Boolean) ef5Var4.getValue()).booleanValue()) {
                    ef5Var4.setValue(Boolean.TRUE);
                    (((oh0) ef5Var3.getValue()) == oh0.f25383j ? (w73) ef5Var2.getValue() : (w73) ef5Var.getValue()).mo240b();
                }
                break;
            default:
                if (!((Boolean) ef5Var4.getValue()).booleanValue()) {
                    ef5Var4.setValue(Boolean.TRUE);
                    w73 w73Var = (w73) ef5Var3.getValue();
                    if (((io0) ef5Var2.getValue()) == io0.f14923j && w73Var != null) {
                        w73Var.mo240b();
                    } else {
                        ((w73) ef5Var.getValue()).mo240b();
                    }
                }
                break;
        }
        return dc9Var;
    }
}
