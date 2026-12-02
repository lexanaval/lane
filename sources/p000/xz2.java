package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xz2 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41078i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f41079j;

    public /* synthetic */ xz2(yi4 yi4Var, int i) {
        this.f41078i = (byte) 1;
        this.f41079j = i;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f41078i;
        int i = this.f41079j;
        switch (b) {
            case 0:
                return Boolean.valueOf(((zz2) obj).m13179n1(i));
            case 1:
                vh4 vh4Var = (vh4) obj;
                nd8 nd8VarM4155c = gm7.m4155c();
                gm7.m4158f(nd8VarM4155c, gm7.m4156d(nd8VarM4155c), nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null);
                int i2 = vh4Var.f37089a;
                if (i2 == -1) {
                    i2 = 2;
                }
                for (int i3 = 0; i3 < i2; i3++) {
                    vh4Var.m11031a(i + i3);
                }
                return dc9.f5870a;
            case 2:
                return Integer.valueOf((((Integer) obj).intValue() * i) / 8);
            case 3:
                return Integer.valueOf((((Integer) obj).intValue() * i) / 8);
            case 4:
                return Integer.valueOf(((-i) * ((Integer) obj).intValue()) / 8);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return Integer.valueOf(((-i) * ((Integer) obj).intValue()) / 8);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return Integer.valueOf((((Integer) obj).intValue() * i) / 8);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Integer.valueOf(((-i) * ((Integer) obj).intValue()) / 8);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                v56 v56Var = (v56) obj;
                v56Var.getClass();
                return v56.m10956a(v56Var, false, ((long) nv4.m7752k(i, 0, 12)) * 1000, false, false, null, 29);
            case 9:
                return Integer.valueOf((((Integer) obj).intValue() / 8) * i);
            case 10:
                return Integer.valueOf(((-((Integer) obj).intValue()) / 8) * i);
            case 11:
                return Integer.valueOf((((Integer) obj).intValue() / 9) * i);
            case 12:
                return Integer.valueOf(((-((Integer) obj).intValue()) / 9) * i);
            default:
                ((Integer) obj).getClass();
                return Integer.valueOf(i);
        }
    }

    public /* synthetic */ xz2(int i, byte b) {
        this.f41078i = b;
        this.f41079j = i;
    }
}
