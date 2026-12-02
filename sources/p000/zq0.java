package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zq0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43743i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f43744j;

    public /* synthetic */ zq0(ef5 ef5Var, byte b) {
        this.f43743i = b;
        this.f43744j = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f43743i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f43744j;
        switch (b) {
            case 0:
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 1:
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 2:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 3:
                int i = zu0.f43938b;
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 4:
                be4 be4Var = (be4) ef5Var.getValue();
                if (be4Var != null) {
                    return be4Var;
                }
                vy3.m11160d("Required value was null.");
                fr2.m3617p();
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (ef5Var != null) {
                    return (List) ef5Var.getValue();
                }
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Boolean bool = (Boolean) ef5Var.getValue();
                bool.booleanValue();
                return bool;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                List list = bq1.f3119c;
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 9:
                ef5Var.setValue(Boolean.valueOf(!((Boolean) ef5Var.getValue()).booleanValue()));
                return dc9Var;
            case 10:
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 11:
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 12:
                ef5Var.setValue(Boolean.valueOf(!((Boolean) ef5Var.getValue()).booleanValue()));
                return Boolean.TRUE;
            case 13:
                ((w73) ef5Var.getValue()).mo240b();
                return Boolean.TRUE;
            case 14:
                ((w73) ef5Var.getValue()).mo240b();
                return Boolean.TRUE;
            case 15:
                Boolean bool2 = (Boolean) ef5Var.getValue();
                bool2.getClass();
                return bool2;
            case 16:
                return (jf2) ((w73) ef5Var.getValue()).mo240b();
            case 17:
                ef5Var.setValue(Boolean.valueOf(!((Boolean) ef5Var.getValue()).booleanValue()));
                return dc9Var;
            case 18:
                List list2 = em2.f7976c;
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 19:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 20:
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 21:
                ef5Var.setValue(null);
                return dc9Var;
            case 22:
                ((y73) ef5Var.getValue()).mo37c(null);
                return dc9Var;
            case 23:
                ef5Var.setValue(null);
                return dc9Var;
            case 24:
                ef5Var.setValue(null);
                return dc9Var;
            case 25:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 26:
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 27:
                C0913yl c0913yl = (C0913yl) ef5Var.getValue();
                if (c0913yl != null && !c0913yl.f42008g && c0913yl.f42009h != null) {
                    c0913yl.m12666c(null, true);
                    c0913yl.f42002a.reload();
                }
                return dc9Var;
            case 28:
                ef5Var.setValue(Integer.valueOf(((Number) ef5Var.getValue()).intValue() + 1));
                return dc9Var;
            default:
                return new sf4((y73) ef5Var.getValue());
        }
    }
}
