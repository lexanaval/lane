package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class in8 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14919i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f14920j;

    public /* synthetic */ in8(ef5 ef5Var, byte b) {
        this.f14919i = b;
        this.f14920j = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f14919i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f14920j;
        switch (b) {
            case 0:
                ef5Var.setValue(null);
                return dc9Var;
            case 1:
                ef5Var.setValue(null);
                return dc9Var;
            case 2:
                ef5Var.setValue(mn8.f22518k);
                return dc9Var;
            case 3:
                ef5Var.setValue(mn8.f22517j);
                return dc9Var;
            case 4:
                return (be4) ef5Var.getValue();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((q19) ef5Var.getValue()).mo1510k();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return Boolean.valueOf(!((d39) ef5Var.getValue()).f5443G);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((q19) ef5Var.getValue()).mo1505f();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ef5Var.setValue(null);
                return dc9Var;
            case 9:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 10:
                ((w73) ef5Var.getValue()).mo240b();
                return Boolean.TRUE;
            case 11:
                ef5Var.setValue(null);
                return dc9Var;
            case 12:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 13:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 14:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 15:
                return (be4) ef5Var.getValue();
            case 16:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            default:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
        }
    }
}
