package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lh4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19763i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f19764j;

    public /* synthetic */ lh4(ef5 ef5Var, byte b) {
        this.f19763i = b;
        this.f19764j = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f19763i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f19764j;
        switch (b) {
            case 0:
                return (jh4) ((w73) ef5Var.getValue()).mo240b();
            case 1:
                return new mi4((y73) ef5Var.getValue());
            case 2:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 3:
                ef5Var.setValue(null);
                return dc9Var;
            case 4:
                return (be4) ef5Var.getValue();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return (List) ef5Var.getValue();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                fy4.m3753h(ef5Var, false);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ef5Var.setValue(null);
                return dc9Var;
            case 9:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 10:
                ef5Var.setValue(null);
                return dc9Var;
            case 11:
                ef5Var.setValue(null);
                return dc9Var;
            case 12:
                fy4.m3749f(ef5Var, true);
                return dc9Var;
            case 13:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 14:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 15:
                ef5Var.setValue(null);
                return dc9Var;
            case 16:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 17:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 18:
                fy4.m3751g(ef5Var, true);
                return dc9Var;
            case 19:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 20:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 21:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 22:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 23:
                ef5Var.setValue(null);
                return dc9Var;
            case 24:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 25:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 26:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 27:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 28:
                ef5Var.setValue(null);
                return dc9Var;
            default:
                ef5Var.setValue(null);
                return dc9Var;
        }
    }
}
