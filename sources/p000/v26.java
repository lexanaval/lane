package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v26 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36458i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f36459j;

    public /* synthetic */ v26(ef5 ef5Var, byte b) {
        this.f36458i = b;
        this.f36459j = ef5Var;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x016c  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f36458i;
        d98 d98Var = d98.f5742i;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f36459j;
        switch (b) {
            case 0:
                lx5 lx5Var = (lx5) obj;
                lx5Var.getClass();
                ef5Var.setValue(lx5Var);
                return dc9Var;
            case 1:
                long j = ((x04) obj).f39501a;
                ef5Var.setValue(new ib8((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                return dc9Var;
            case 2:
                ef5Var.setValue(ve3.m11008a((ve3) ef5Var.getValue(), ((Integer) obj).intValue(), 0, 0, 6));
                return dc9Var;
            case 3:
                ef5Var.setValue((be4) obj);
                return dc9Var;
            case 4:
                d98 d98Var2 = (d98) obj;
                d98Var2.getClass();
                if (d98Var2 != d98Var || !((Boolean) ef5Var.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                sw8 sw8Var = (sw8) obj;
                sw8Var.getClass();
                ef5Var.setValue(sw8Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ef5Var.setValue((rf6) obj);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                d98 d98Var3 = (d98) obj;
                d98Var3.getClass();
                if (d98Var3 != d98Var || !((Boolean) ef5Var.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                lx5 lx5Var2 = (lx5) obj;
                lx5Var2.getClass();
                ef5Var.setValue(lx5Var2);
                return dc9Var;
            case 9:
                be4 be4Var = (be4) obj;
                be4Var.getClass();
                ef5Var.setValue(be4Var);
                return dc9Var;
            case 10:
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                ef5Var.setValue(Boolean.TRUE);
                return new jb3(sn4Var, ef5Var, (byte) 3);
            case 11:
                be4 be4Var2 = (be4) obj;
                be4Var2.getClass();
                ef5Var.setValue(Boolean.valueOf(!C0863x8.m11972s(be4Var2, true).m10736j()));
                return dc9Var;
            case 12:
                g80 g80Var = (g80) obj;
                g80Var.getClass();
                ef5Var.setValue(g80Var.f10690a);
                return dc9Var;
            case 13:
                ((y73) ef5Var.getValue()).mo37c(Float.valueOf(nv4.m7751j(((Float) obj).floatValue(), 0.0f, 359.999f)));
                return Boolean.TRUE;
            case 14:
                be4 be4Var3 = (be4) obj;
                be4Var3.getClass();
                if (!C0863x8.m11972s(be4Var3, true).m10736j()) {
                    ef5Var.setValue(Boolean.TRUE);
                }
                return dc9Var;
            case 15:
                List list = (List) obj;
                list.getClass();
                ef5Var.setValue(list);
                return dc9Var;
            case 16:
                be4 be4Var4 = (be4) obj;
                be4Var4.getClass();
                ef5Var.setValue(be4Var4);
                return dc9Var;
            case 17:
                List list2 = (List) obj;
                list2.getClass();
                ef5Var.setValue(list2);
                return dc9Var;
            case 18:
                ((g80) obj).getClass();
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 19:
                ((e80) obj).getClass();
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 20:
                be4 be4Var5 = (be4) obj;
                be4Var5.getClass();
                ef5Var.setValue(C0863x8.m11972s(be4Var5, true));
                return dc9Var;
            case 21:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ef5Var.setValue(bool);
                return dc9Var;
            case 22:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ef5Var.setValue(bool2);
                return dc9Var;
            case 23:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((y73) ef5Var.getValue()).mo37c(f)).floatValue());
            case 24:
                int i = c18.f3538d;
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 25:
                int i2 = c18.f3538d;
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
            case 26:
                be4 be4Var6 = (be4) obj;
                be4Var6.getClass();
                ef5Var.setValue(be4Var6);
                return dc9Var;
            case 27:
                ((y73) ef5Var.getValue()).mo37c((nq5) obj);
                return dc9Var;
            case 28:
                ef5Var.setValue((be4) obj);
                return dc9Var;
            default:
                ef5Var.setValue(new nq5(((be4) obj).mo643r(0L)));
                return dc9Var;
        }
    }
}
