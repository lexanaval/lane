package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lx4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20523i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f20524j;

    public /* synthetic */ lx4(ef5 ef5Var, byte b) {
        this.f20523i = b;
        this.f20524j = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f20523i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f20524j;
        switch (b) {
            case 0:
                ef5Var.setValue(null);
                return dc9Var;
            case 1:
                ef5Var.setValue(null);
                return dc9Var;
            case 2:
                fy4.m3749f(ef5Var, false);
                return dc9Var;
            case 3:
                ef5Var.setValue(null);
                return dc9Var;
            case 4:
                fy4.m3751g(ef5Var, false);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                List list = (List) ef5Var.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (z14.m12812k(((bi5) obj).f2691j.f28867i, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 9:
                be4 be4Var = (be4) ef5Var.getValue();
                if (be4Var != null) {
                    return be4Var;
                }
                vy3.m11160d("Required value was null.");
                fr2.m3617p();
                return null;
            case 10:
                return Boolean.valueOf(!((Boolean) ef5Var.getValue()).booleanValue());
            case 11:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 12:
                ef5Var.setValue(null);
                return dc9Var;
            case 13:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 14:
                return (EnumC0218ft) ef5Var.getValue();
            case 15:
                return (Long) ef5Var.getValue();
            case 16:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 17:
                return Boolean.valueOf(((Float) ef5Var.getValue()) != null);
            case 18:
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 19:
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 20:
                ef5Var.setValue(null);
                return dc9Var;
            case 21:
                ef5Var.setValue(null);
                return dc9Var;
            case 22:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 23:
                ef5Var.setValue(null);
                return dc9Var;
            case 24:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 25:
                ef5Var.setValue(null);
                return dc9Var;
            case 26:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 27:
                return (be4) ef5Var.getValue();
            case 28:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            default:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
        }
    }
}
