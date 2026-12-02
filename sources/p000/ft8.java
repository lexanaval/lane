package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ft8 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9991i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ot8 f9992j;

    public /* synthetic */ ft8(ot8 ot8Var, byte b) {
        this.f9991i = b;
        this.f9992j = ot8Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f9991i;
        px8 px8Var = px8.f28113k;
        dc9 dc9Var = dc9.f5870a;
        ot8 ot8Var = this.f9992j;
        switch (b) {
            case 0:
                e65.m2776G(ot8Var.m7465b1(), null, null, new jt8(ot8Var, null, (byte) 1), 3);
                return Boolean.TRUE;
            case 1:
                ot8Var.f26232N = (dm9) z14.m12822v(ot8Var, oj1.f25538u);
                ot8Var.f26219A.f27972h = ot8Var.m8141t1();
                if (ot8Var.m8141t1() && ot8Var.f26233O == null) {
                    ot8Var.f26233O = e65.m2776G(ot8Var.m7465b1(), null, null, new jt8(ot8Var, null, (byte) 4), 3);
                } else if (!ot8Var.m8141t1()) {
                    xf8 xf8Var = ot8Var.f26233O;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    ot8Var.f26233O = null;
                }
                return dc9Var;
            case 2:
                C0823w5.m11351N(ot8Var);
                return dc9Var;
            case 3:
                C0823w5.m11351N(ot8Var);
                return dc9Var;
            case 4:
                a25.m62p(ot8Var);
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                a25.m62p(ot8Var);
                return dt8.f6686a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                e65.m2776G(ot8Var.m7465b1(), null, null, new jt8(ot8Var, null, (byte) 2), 3);
                return Boolean.TRUE;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ot8Var.f26240y.f26926a.m11142b().f37527k.toString();
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                if (!ot8Var.m8141t1()) {
                    f03 f03Var = ot8Var.f26228J;
                    if (f03Var.f23514v) {
                        zz2.m13178w1(f03Var.f8658D);
                    }
                } else if (!ot8Var.f26222D) {
                    ((u32) ot8Var.m8143v1()).m10601b();
                }
                return Boolean.TRUE;
            case 9:
                if (!ot8Var.m8141t1()) {
                    f03 f03Var2 = ot8Var.f26228J;
                    if (f03Var2.f23514v) {
                        zz2.m13178w1(f03Var2.f8658D);
                    }
                }
                ot8Var.f26219A.m8559x(px8Var);
                return Boolean.TRUE;
            case 10:
                e65.m2776G(ot8Var.m7465b1(), null, null, new jt8(ot8Var, null, (byte) 0), 3);
                return Boolean.TRUE;
            case 11:
                if (ot8Var.f26237S != null) {
                    ((u32) ot8Var.m8143v1()).m10601b();
                } else {
                    ot8Var.m8144w1(true);
                }
                return dc9Var;
            default:
                ot8Var.f26219A.m8559x(px8Var);
                return dc9Var;
        }
    }
}
