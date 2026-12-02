package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k50 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17315i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f17316j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f17317k;

    public /* synthetic */ k50(w73 w73Var, ef5 ef5Var, byte b) {
        this.f17315i = b;
        this.f17316j = w73Var;
        this.f17317k = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f17315i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f17317k;
        w73 w73Var = this.f17316j;
        switch (b) {
            case 0:
                ef5Var.setValue(null);
                w73Var.mo240b();
                break;
            case 1:
                ef5Var.setValue(Boolean.FALSE);
                w73Var.mo240b();
                break;
            case 2:
                if (!((Boolean) ef5Var.getValue()).booleanValue()) {
                    ef5Var.setValue(Boolean.TRUE);
                } else {
                    w73Var.mo240b();
                }
                break;
            case 3:
                if (!((rq6) ef5Var.getValue()).f31008a) {
                    w73Var.mo240b();
                }
                break;
            case 4:
                if (!((rq6) ef5Var.getValue()).f31008a) {
                    w73Var.mo240b();
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (!((Boolean) ef5Var.getValue()).booleanValue()) {
                    w73Var.mo240b();
                } else {
                    ef5Var.setValue(Boolean.FALSE);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ef5Var.setValue(Boolean.FALSE);
                w73Var.mo240b();
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                w73Var.mo240b();
                ef5Var.setValue(Boolean.TRUE);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ef5Var.setValue(Boolean.FALSE);
                w73Var.mo240b();
                break;
            default:
                ((w73) ef5Var.getValue()).mo240b();
                w73Var.mo240b();
                break;
        }
        return dc9Var;
    }
}
