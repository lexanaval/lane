package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r53 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30023i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f30024j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f30025k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f30026l;

    public /* synthetic */ r53(ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, byte b) {
        this.f30023i = b;
        this.f30024j = ef5Var;
        this.f30025k = ef5Var2;
        this.f30026l = ef5Var3;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f30023i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f30026l;
        ef5 ef5Var2 = this.f30025k;
        ef5 ef5Var3 = this.f30024j;
        switch (b) {
            case 0:
                ef5Var3.setValue(Boolean.FALSE);
                Boolean bool = Boolean.TRUE;
                ef5Var2.setValue(bool);
                ef5Var.setValue(bool);
                break;
            default:
                if (((sk4) ef5Var3.getValue()) != null && ((Boolean) ef5Var2.getValue()).booleanValue()) {
                    ef5Var.setValue(null);
                    ef5Var2.setValue(Boolean.FALSE);
                }
                break;
        }
        return dc9Var;
    }
}
