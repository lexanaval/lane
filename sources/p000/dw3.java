package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dw3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6772i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f6773j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f6774k;

    public /* synthetic */ dw3(ef5 ef5Var, ef5 ef5Var2, byte b) {
        this.f6772i = b;
        this.f6773j = ef5Var;
        this.f6774k = ef5Var2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f6772i;
        boolean z = false;
        i = 0;
        int i = 0;
        z = false;
        z = false;
        z = false;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f6774k;
        ef5 ef5Var2 = this.f6773j;
        switch (b) {
            case 0:
                if (((Boolean) ef5Var2.getValue()).booleanValue()) {
                    ((w73) ef5Var.getValue()).mo240b();
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ef5Var2.setValue(5);
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 2:
                ef5Var2.setValue(Boolean.FALSE);
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 3:
                ef5Var2.setValue(1);
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 4:
                Boolean bool = Boolean.FALSE;
                ef5Var2.setValue(bool);
                ef5Var.setValue(bool);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                w73 w73Var = (w73) ef5Var2.getValue();
                ef5Var.setValue(null);
                ef5Var2.setValue(null);
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Boolean bool2 = Boolean.FALSE;
                ef5Var2.setValue(bool2);
                ef5Var.setValue(bool2);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ef5Var2.setValue(0);
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ef5Var2.setValue(Boolean.FALSE);
                ef5Var.setValue(0);
                return dc9Var;
            case 9:
                ef5Var2.setValue(Boolean.FALSE);
                fy4.m3753h(ef5Var, true);
                return dc9Var;
            case 10:
                ef5Var2.setValue(Boolean.TRUE);
                fy4.m3753h(ef5Var, true);
                return dc9Var;
            case 11:
                ef5Var2.setValue(Boolean.FALSE);
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 12:
                ef5Var2.setValue(null);
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 13:
                Boolean bool3 = Boolean.FALSE;
                ef5Var2.setValue(bool3);
                ((y73) ef5Var.getValue()).mo37c(bool3);
                return dc9Var;
            case 14:
                if (!((rq6) ef5Var2.getValue()).f31012e) {
                    ef5Var.setValue(Boolean.FALSE);
                }
                return dc9Var;
            case 15:
                List list = x57.f39772d;
                ef5Var2.setValue(null);
                ef5Var.setValue(new nq5(0L));
                return dc9Var;
            case 16:
                uj7 uj7Var = (uj7) ef5Var2.getValue();
                uj7 uj7Var2 = (uj7) ef5Var.getValue();
                uj7Var.getClass();
                if (!uj7Var.m10736j() && (uj7Var2 == null || (!uj7Var2.m10736j() && uj7Var.m10737k(uj7Var2)))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                if (ef5Var2.getValue() != null && ef5Var.getValue() != null) {
                    Object value = ef5Var2.getValue();
                    value.getClass();
                    long jMo643r = ((be4) value).mo643r(0L);
                    Object value2 = ef5Var.getValue();
                    value2.getClass();
                    long j = ((nq5) value2).f24231a;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                    long j2 = j & 4294967295L;
                    if (fIntBitsToFloat <= Float.intBitsToFloat((int) (jMo643r >> 32))) {
                        i = Float.intBitsToFloat((int) j2) < Float.intBitsToFloat((int) (jMo643r & 4294967295L)) ? 1 : 3;
                    } else {
                        i = Float.intBitsToFloat((int) j2) < Float.intBitsToFloat((int) (jMo643r & 4294967295L)) ? 2 : 4;
                    }
                }
                return Integer.valueOf(i);
        }
    }
}
