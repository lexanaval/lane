package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class up1 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35972i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ eq1 f35973j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f35974k;

    public /* synthetic */ up1(eq1 eq1Var, ef5 ef5Var) {
        this.f35973j = eq1Var;
        this.f35974k = ef5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Object value;
        byte b = this.f35972i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f35974k;
        eq1 eq1Var = this.f35973j;
        switch (b) {
            case 0:
                if (((Boolean) ef5Var.getValue()).booleanValue()) {
                    eq1Var.f8193b.m2052h();
                }
                break;
            default:
                C0864x9 c0864x9 = new C0864x9(ef5Var, (byte) 25);
                cq1 cq1Var = eq1Var.f8193b;
                cq1Var.getClass();
                cq1Var.m2049e();
                mg8 mg8Var = cq1Var.f4938g;
                dq1 dq1Var = (dq1) mg8Var.getValue();
                boolean zM2445b = dq1Var.m2445b();
                b45 b45Var = dq1Var.f6503c;
                if (zM2445b) {
                    if (b45Var != null && C0823w5.m11384u(b45Var) && cq1Var.f4945n <= ((Number) cq1Var.f4937f.mo240b()).longValue()) {
                        cq1Var.m2051g(b45Var);
                    } else {
                        long j = cq1Var.f4940i;
                        ox5 ox5Var = cq1Var.f4942k;
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, dq1.m2444a((dq1) value, null, null, null, true, null, false, null, 103)));
                        cq1Var.f4943l = e65.m2776G(cq1Var.f4933b, null, null, new C0455m8((Object) dq1Var, (Object) cq1Var, j, (Object) ox5Var, (Object) c0864x9, (nn1) null, (byte) 2), 3);
                    }
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ up1(ef5 ef5Var, eq1 eq1Var) {
        this.f35974k = ef5Var;
        this.f35973j = eq1Var;
    }
}
