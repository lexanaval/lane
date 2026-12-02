package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gu3 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f11814m;

    /* JADX INFO: renamed from: n */
    public boolean f11815n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ t07 f11816o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ long f11817p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ hu3 f11818q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gu3(hu3 hu3Var, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f11814m = b;
        this.f11818q = hu3Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f11814m;
        dc9 dc9Var = dc9.f5870a;
        hu3 hu3Var = this.f11818q;
        t07 t07Var = (t07) obj;
        long jLongValue = ((Number) obj2).longValue();
        nn1 nn1Var = (nn1) obj3;
        switch (b) {
            case 0:
                gu3 gu3Var = new gu3(hu3Var, nn1Var, (byte) 0);
                gu3Var.f11816o = t07Var;
                gu3Var.f11817p = jLongValue;
                return gu3Var.mo7w(dc9Var);
            default:
                gu3 gu3Var2 = new gu3(hu3Var, nn1Var, (byte) 1);
                gu3Var2.f11816o = t07Var;
                gu3Var2.f11817p = jLongValue;
                return gu3Var2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f11814m;
        ap1 ap1Var = ap1.f1423i;
        hu3 hu3Var = this.f11818q;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                t07 t07Var = this.f11816o;
                long j = this.f11817p;
                boolean z = this.f11815n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f11816o = null;
                    this.f11817p = j;
                    this.f11815n = true;
                    if (hu3Var.m4713x(t07Var, j, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                mg8 mg8Var = hu3Var.f13335f;
                t07 t07Var2 = this.f11816o;
                long j2 = this.f11817p;
                boolean z2 = this.f11815n;
                if (!z2) {
                    yy4.m12769w(obj);
                    C0887xw c0887xw = hu3Var.f13334e;
                    this.f11816o = t07Var2;
                    this.f11817p = j2;
                    this.f11815n = true;
                    obj = c0887xw.mo37c(this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                qq7 qq7Var = (qq7) obj;
                qo1 qo1Var = this.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (hu3Var.m4710u(j2, t07Var2)) {
                    if ((qq7Var instanceof pq7) && ((Boolean) ((pq7) qq7Var).f27693a).booleanValue()) {
                        hu3Var.m4709t(null);
                    } else {
                        bu3 bu3Var = ((xt3) mg8Var.getValue()).f40873b;
                        if (bu3Var != null) {
                            mg8Var.m7181m(null, xt3.m12316a((xt3) mg8Var.getValue(), bu3.m1320a(bu3Var, null, null, false, false, qq7Var instanceof nq7 ? jd4.m5641b(mc4.f21859r4, new Object[0]) : jd4.m5641b(mc4.f21869re, new Object[0]), 159)));
                        }
                    }
                }
                return dc9Var;
        }
    }
}
