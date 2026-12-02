package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h19 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12056i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f12057j;

    public /* synthetic */ h19(ef5 ef5Var, byte b) {
        this.f12056i = b;
        this.f12057j = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f12056i;
        boolean z = true;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f12057j;
        switch (b) {
            case 0:
                d98 d98Var = (d98) obj;
                d98Var.getClass();
                if (d98Var == d98.f5742i && ((d39) ef5Var.getValue()).f5443G) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                g80 g80Var = (g80) obj;
                g80Var.getClass();
                oq3 oq3Var = g80Var.f10691b.f39005a;
                if (oq3Var.mo3994b() > 0 && oq3Var.mo3993a() > 0) {
                    ef5Var.setValue(Float.valueOf(oq3Var.mo3994b() / oq3Var.mo3993a()));
                }
                return dc9Var;
            case 2:
                C0568pa c0568pa = (C0568pa) obj;
                c0568pa.getClass();
                ((y73) ef5Var.getValue()).mo37c(c0568pa);
                return dc9Var;
            case 3:
                ((e80) obj).getClass();
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 4:
                Set set = (Set) obj;
                set.getClass();
                ef5Var.setValue(i15.m4848r((Set) ef5Var.getValue(), set));
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                n59 n59Var = (n59) obj;
                n59Var.getClass();
                ef5Var.setValue(n59Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                long j = ((x04) obj).f39501a;
                ef5Var.setValue(new ib8((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                be4 be4Var = (be4) obj;
                be4Var.getClass();
                ef5Var.setValue(Boolean.valueOf(!C0863x8.m11972s(be4Var, true).m10736j()));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                wc4 wc4Var = (wc4) obj;
                wc4Var.getClass();
                ((y73) ef5Var.getValue()).mo37c(wc4Var);
                return dc9Var;
            case 9:
                long j2 = ((x04) obj).f39501a;
                ef5Var.setValue(new ib8((((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L)));
                return dc9Var;
            case 10:
                g80 g80Var2 = (g80) obj;
                g80Var2.getClass();
                ef5Var.setValue(g80Var2.f10690a);
                return dc9Var;
            case 11:
                g80 g80Var3 = (g80) obj;
                g80Var3.getClass();
                ef5Var.setValue(g80Var3.f10690a);
                return dc9Var;
            case 12:
                be4 be4Var2 = (be4) obj;
                be4Var2.getClass();
                ef5Var.setValue(Boolean.valueOf(!C0863x8.m11972s(be4Var2, true).m10736j()));
                return dc9Var;
            case 13:
                String str = (String) obj;
                str.getClass();
                ef5Var.setValue(str);
                return dc9Var;
            case 14:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ef5Var.setValue(bool);
                return dc9Var;
            default:
                be4 be4Var3 = (be4) obj;
                be4Var3.getClass();
                ef5Var.setValue(be4Var3);
                return dc9Var;
        }
    }
}
