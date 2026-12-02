package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p60 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26865i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y60 f26866j;

    public /* synthetic */ p60(y60 y60Var, byte b) {
        this.f26865i = b;
        this.f26866j = y60Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        Object value;
        byte b = this.f26865i;
        y60 y60Var = this.f26866j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                y60Var.f41397e.m301e();
                y60Var.f41399g.m11760b(null);
                break;
            default:
                bg7 bg7Var = (bg7) obj;
                mg8 mg8Var = y60Var.f41396d;
                n60 n60Var = (n60) mg8Var.getValue();
                if (bg7Var.f2619a == dg7.f6138k) {
                    String str = bg7Var.f2620b;
                    fb4 fb4Var = n60Var.f23308a;
                    if (z14.m12812k(str, fb4Var != null ? fb4Var.f9151b : null) && bg7Var.f2622d.equals(y60Var.f41395c.f14322p.f32186i.getValue()) && !n60Var.f23318k && y60Var.m12450v(y60Var.f41405m)) {
                        y60Var.f41410r++;
                        xf8 xf8Var = y60Var.f41409q;
                        if (xf8Var != null) {
                            xf8Var.mo895i(null);
                        }
                        y60Var.f41409q = null;
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, n60.m7419a((n60) value, null, null, null, false, null, null, false, Boolean.valueOf(bg7Var.f2621c), false, false, null, 0L, false, 13567)));
                    }
                }
                break;
        }
        return dc9Var;
    }
}
