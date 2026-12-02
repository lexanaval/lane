package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ko2 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18338i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ fx2 f18339j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ck7 f18340k;

    public ko2(fx2 fx2Var, ck7 ck7Var) {
        this.f18338i = (byte) 1;
        this.f18339j = fx2Var;
        this.f18340k = ck7Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        sx2 sx2Var;
        byte b = this.f18338i;
        Object obj2 = dc9.f5870a;
        fx2 fx2Var = this.f18339j;
        ck7 ck7Var = this.f18340k;
        switch (b) {
            case 0:
                C0440lu c0440luM7262a = ((mo2) obj).m7262a();
                if (c0440luM7262a.equals(ck7Var.f4584i)) {
                    return obj2;
                }
                ck7Var.f4584i = c0440luM7262a;
                return fx2Var.mo104j(c0440luM7262a, nn1Var);
            case 1:
                if (nn1Var instanceof sx2) {
                    sx2Var = (sx2) nn1Var;
                    int i = sx2Var.f33008n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        sx2Var.f33008n = i - Integer.MIN_VALUE;
                    } else {
                        sx2Var = new sx2(this, nn1Var);
                    }
                } else {
                    sx2Var = new sx2(this, nn1Var);
                }
                Object obj3 = sx2Var.f33006l;
                int i2 = sx2Var.f33008n;
                try {
                    if (i2 == 0) {
                        yy4.m12769w(obj3);
                        sx2Var.f33008n = 1;
                        Object objMo104j = fx2Var.mo104j(obj, sx2Var);
                        ap1 ap1Var = ap1.f1423i;
                        if (objMo104j == ap1Var) {
                            obj2 = ap1Var;
                        }
                    } else {
                        if (i2 != 1) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj3);
                    }
                    return obj2;
                } catch (Throwable th) {
                    ck7Var.f4584i = th;
                    throw th;
                }
            default:
                long j = ((mo2) obj).f22548f;
                Long l = (Long) ck7Var.f4584i;
                if (l != null && j == l.longValue()) {
                    return obj2;
                }
                ck7Var.f4584i = new Long(j);
                return fx2Var.mo104j(new Long(j), nn1Var);
        }
    }

    public /* synthetic */ ko2(ck7 ck7Var, fx2 fx2Var, byte b) {
        this.f18338i = b;
        this.f18340k = ck7Var;
        this.f18339j = fx2Var;
    }
}
