package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a53 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f169i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f170j;

    public /* synthetic */ a53(ef5 ef5Var, byte b) {
        this.f169i = b;
        this.f170j = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f169i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f170j;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ef5Var.setValue(bool);
                return dc9Var;
            case 1:
                sa6 sa6Var = (sa6) obj;
                sa6Var.getClass();
                return (qc6) ((y73) ef5Var.getValue()).mo37c(sa6Var);
            case 2:
                long j = ((x04) obj).f39501a;
                ef5Var.setValue(new ib8((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                return dc9Var;
            case 3:
                be4 be4Var = (be4) obj;
                be4Var.getClass();
                ef5Var.setValue(be4Var);
                return dc9Var;
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                x53 x53Var = (x53) ef5Var.getValue();
                if (iIntValue > 0) {
                    x53Var.m11877b();
                } else {
                    l86 l86Var = x53Var.f39754c;
                    sa6 sa6Var2 = (sa6) l86Var.f19399y.f32186i.getValue();
                    int i = sa6Var2.f32008b;
                    if (i > 0) {
                        int i2 = i - 1;
                        x53Var.f39755d.m4529b(sa6Var2, i2);
                        l86Var.m6664v0(i2);
                    }
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                ef5Var.setValue(Boolean.TRUE);
                return new jb3(sn4Var, ef5Var, (byte) 0);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                x04 x04Var = (x04) obj;
                long j2 = x04Var.f39501a;
                ef5Var.setValue(x04Var);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                be4 be4Var2 = (be4) obj;
                be4Var2.getClass();
                uj7 uj7VarM11972s = C0863x8.m11972s(be4Var2, true);
                ef5Var.setValue(Boolean.valueOf(!uj7VarM11972s.m10736j() && uj7VarM11972s.m10737k(C0863x8.m11972s(C0863x8.m11930E(be4Var2), true))));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                be4 be4Var3 = (be4) obj;
                be4Var3.getClass();
                ef5Var.setValue(C0863x8.m11972s(be4Var3, true));
                return dc9Var;
            case 9:
                String str = (String) obj;
                str.getClass();
                ef5Var.setValue(str);
                return dc9Var;
            case 10:
                sn4 sn4Var2 = (sn4) obj;
                sn4Var2.getClass();
                ef5Var.setValue(Boolean.TRUE);
                return new jb3(sn4Var2, ef5Var, (byte) 1);
            case 11:
                el9 el9Var = (el9) obj;
                el9Var.getClass();
                ef5Var.setValue(el9Var);
                return dc9Var;
            case 12:
                bw3 bw3Var = (bw3) obj;
                bw3Var.getClass();
                ((y73) ef5Var.getValue()).mo37c(bw3Var);
                return dc9Var;
            case 13:
                cw3 cw3Var = (cw3) obj;
                cw3Var.getClass();
                ((y73) ef5Var.getValue()).mo37c(cw3Var);
                return dc9Var;
            case 14:
                ((y73) ef5Var.getValue()).mo37c((C0913yl) obj);
                return dc9Var;
            case 15:
                bw3 bw3Var2 = (bw3) obj;
                bw3Var2.getClass();
                ef5Var.setValue(bw3Var2);
                return dc9Var;
            case 16:
                ef5Var.setValue((C0913yl) obj);
                return dc9Var;
            case 17:
                String str2 = (String) obj;
                str2.getClass();
                ef5Var.setValue(str2);
                return dc9Var;
            case 18:
                ((x92) obj).getClass();
                return new C0198f9(ef5Var, (byte) 13);
            case 19:
                String str3 = (String) obj;
                str3.getClass();
                ef5Var.setValue(str3);
                return dc9Var;
            case 20:
                be4 be4Var4 = (be4) obj;
                be4Var4.getClass();
                ef5Var.setValue(be4Var4);
                return dc9Var;
            case 21:
                jz6 jz6Var = (jz6) obj;
                jz6Var.getClass();
                ef5Var.setValue(jz6Var);
                return dc9Var;
            case 22:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ef5Var.setValue(bool2);
                return dc9Var;
            case 23:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                sa6 sa6Var3 = ef5Var != null ? (sa6) ef5Var.getValue() : null;
                float fM7751j = 0.0f;
                if (sa6Var3 != null) {
                    long j3 = sa6Var3.f32013g;
                    if (j3 > 0) {
                        fM7751j = nv4.m7751j(sa6Var3.f32012f / j3, 0.0f, 1.0f);
                    }
                } else {
                    fM7751j = nv4.m7751j(0.0f, 0.0f, 1.0f);
                }
                md2.m7146Y(md2Var, bc1.m1005c(0.05f, bc1.f2451e), 0L, 0L, 0.0f, null, null, 126);
                md2.m7146Y(md2Var, jo7.m5801h(4292335575L), 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * fM7751j)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L), 0.0f, null, null, 122);
                return dc9Var;
            case 24:
                be4 be4Var5 = (be4) obj;
                be4Var5.getClass();
                ef5Var.setValue(Float.valueOf((int) (be4Var5.mo642k() >> 32)));
                return dc9Var;
            case 25:
                ((g80) obj).getClass();
                ef5Var.setValue(Boolean.TRUE);
                return dc9Var;
            case 26:
                ((e80) obj).getClass();
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            case 27:
                ef5Var.setValue(ve3.m11008a((ve3) ef5Var.getValue(), 0, ((Integer) obj).intValue(), 0, 5));
                return dc9Var;
            case 28:
                ef5Var.setValue(ve3.m11008a((ve3) ef5Var.getValue(), 0, 0, ((Integer) obj).intValue(), 3));
                return dc9Var;
            default:
                ((e80) obj).getClass();
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
        }
    }
}
