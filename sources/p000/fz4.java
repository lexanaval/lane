package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fz4 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10262i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ uz4 f10263j;

    public /* synthetic */ fz4(uz4 uz4Var, byte b) {
        this.f10262i = b;
        this.f10263j = uz4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m3865a(long j, nn1 nn1Var) {
        kz4 kz4Var;
        Object value;
        if (nn1Var instanceof kz4) {
            kz4Var = (kz4) nn1Var;
            int i = kz4Var.f18862n;
            if ((i & Integer.MIN_VALUE) != 0) {
                kz4Var.f18862n = i - Integer.MIN_VALUE;
            } else {
                kz4Var = new kz4(this, nn1Var);
            }
        } else {
            kz4Var = new kz4(this, nn1Var);
        }
        Object objM5082f = kz4Var.f18860l;
        int i2 = kz4Var.f18862n;
        uz4 uz4Var = this.f10263j;
        if (i2 == 0) {
            yy4.m12769w(objM5082f);
            ig9 ig9Var = uz4Var.f36310b;
            kz4Var.f18862n = 1;
            objM5082f = ig9Var.m5082f(kz4Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM5082f == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM5082f);
        }
        C0561p3 c0561p3 = (C0561p3) objM5082f;
        if (c0561p3 != null) {
            mg8 mg8Var = uz4Var.f36323o;
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, cz4.m2181a((cz4) value, vz4.m11172K(c0561p3), false, null, 0L, null, 30)));
        }
        return dc9.f5870a;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        Object value;
        Object value2;
        byte b = this.f10262i;
        dc9 dc9Var = dc9.f5870a;
        uz4 uz4Var = this.f10263j;
        switch (b) {
            case 0:
                ng0 ng0Var = (ng0) obj;
                mg8 mg8Var = uz4Var.f36323o;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, cz4.m2181a((cz4) value, null, false, null, 0L, ng0Var, 15)));
                return dc9Var;
            case 1:
                return m3865a(((Number) obj).longValue(), nn1Var);
            default:
                ua5 ua5Var = (ua5) obj;
                mg8 mg8Var2 = uz4Var.f36323o;
                do {
                    value2 = mg8Var2.getValue();
                } while (!mg8Var2.m7179k(value2, cz4.m2181a((cz4) value2, null, false, ua5Var, 0L, null, 27)));
                return dc9Var;
        }
    }
}
