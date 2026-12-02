package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z10 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42597i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ o20 f42598j;

    public /* synthetic */ z10(o20 o20Var, byte b) {
        this.f42597i = b;
        this.f42598j = o20Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String strM2880a;
        String strM2880a2;
        byte b = this.f42597i;
        dc9 dc9Var = dc9.f5870a;
        o20 o20Var = this.f42598j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    if (o20Var.f24718l) {
                        k93Var.m6065c0(2084119875);
                        strM2880a = ec4.m2880a((dl8) ok8.f25758T.getValue(), new Object[0], k93Var);
                    } else {
                        k93Var.m6065c0(2084121249);
                        strM2880a = ec4.m2880a((dl8) ok8.f25756S.getValue(), new Object[0], k93Var);
                    }
                    k93Var.m6090p(false);
                    pw8.m8565b(strM2880a, null, bc1.f2448b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                }
                break;
            case 1:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    Long l = o20Var.f24710d;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        long j = jLongValue < 0 ? 0L : jLongValue;
                        strM2880a2 = jd4.m5642c(j, mc4.f21767l8, mc4.f21736j8, mc4.f21751k8, Long.valueOf(j));
                    } else {
                        strM2880a2 = null;
                    }
                    if (strM2880a2 == null) {
                        k93Var2.m6065c0(-1657503983);
                        strM2880a2 = ec4.m2880a((dl8) gj8.f11223D.getValue(), new Object[0], k93Var2);
                    } else {
                        k93Var2.m6065c0(-1657505471);
                    }
                    k93Var2.m6090p(false);
                    long j2 = n20.f23136c;
                    q03 q03VarM1997D = cp4.m1997D(k93Var2);
                    pw8.m8565b(strM2880a2, null, j2, qu4.m8959o(14), null, null, q03VarM1997D, 0L, null, new ir8(3), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 258922);
                }
                break;
            default:
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    k93Var3.m6056W();
                } else {
                    boolean z = o20Var.f24719m;
                    lb5 lb5Var = lb5.f19503i;
                    if (!z) {
                        k93Var3.m6065c0(-492191552);
                        lq3.m6935a(iz1.m5333A(), ec4.m2880a((dl8) ok8.f25769b.getValue(), new Object[0], k93Var3), ob8.m7970n(lb5Var, 24.0f), jo7.m5801h(4285474092L), k93Var3, 3456, 0);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(953950151);
                        la7.m6675a(ob8.m7970n(lb5Var, 22.0f), jo7.m5801h(4285474092L), 2.0f, 0L, 0, 0.0f, k93Var3, 438, 56);
                        k93Var3.m6090p(false);
                    }
                }
                break;
        }
        return dc9Var;
    }
}
