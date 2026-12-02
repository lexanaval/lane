package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uv3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36177m;

    /* JADX INFO: renamed from: n */
    public boolean f36178n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f36179o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ aw3 f36180p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ t07 f36181q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uv3(aw3 aw3Var, t07 t07Var, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36177m = b;
        this.f36180p = aw3Var;
        this.f36181q = t07Var;
        this.f36179o = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36177m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((uv3) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
            case 1:
                return ((uv3) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
            case 2:
                return ((uv3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                ((uv3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1.f1423i;
            case 4:
                return ((uv3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((uv3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f36177m;
        t07 t07Var = this.f36181q;
        aw3 aw3Var = this.f36180p;
        switch (b) {
            case 0:
                uv3 uv3Var = new uv3(aw3Var, t07Var, nn1Var, (byte) 0);
                uv3Var.f36179o = ((Number) obj).longValue();
                return uv3Var;
            case 1:
                uv3 uv3Var2 = new uv3(aw3Var, t07Var, nn1Var, (byte) 1);
                uv3Var2.f36179o = ((Number) obj).longValue();
                return uv3Var2;
            case 2:
                return new uv3(this.f36180p, this.f36181q, this.f36179o, nn1Var, (byte) 2);
            case 3:
                return new uv3(this.f36180p, this.f36181q, this.f36179o, nn1Var, (byte) 3);
            case 4:
                return new uv3(this.f36180p, this.f36181q, this.f36179o, nn1Var, (byte) 4);
            default:
                return new uv3(this.f36180p, this.f36181q, this.f36179o, nn1Var, (byte) 5);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objMo37c;
        Object value;
        pv3 pv3VarM8512a;
        byte b = this.f36177m;
        t07 t07Var = this.f36181q;
        aw3 aw3Var = this.f36180p;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                long j = this.f36179o;
                boolean z = this.f36178n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        objMo37c = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                u11 u11Var = aw3Var.f1752h;
                this.f36179o = j;
                this.f36178n = true;
                objMo37c = u11Var.mo37c(this);
                if (objMo37c == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objMo37c;
                qo1 qo1Var = this.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!aw3Var.m666x(j, t07Var)) {
                    return dc9Var;
                }
                mg8 mg8Var = aw3Var.f1755k;
                do {
                    value = mg8Var.getValue();
                    pv3 pv3Var = (pv3) value;
                    if (qq7Var instanceof pq7) {
                        pv3VarM8512a = pv3.m8512a(pv3Var, null, null, null, false, false, null, null, 0L, 0, null, 0, false, null, false, false, (List) ((pq7) qq7Var).f27693a, false, null, false, null, null, null, false, 16580607);
                    } else {
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                            return null;
                        }
                        pv3VarM8512a = pv3.m8512a(pv3Var, null, null, null, false, false, null, null, 0L, 0, null, 0, false, null, false, false, null, false, jd4.m5641b(mc4.f21950x2, new Object[0]), false, null, null, null, false, 16383999);
                    }
                } while (!mg8Var.m7179k(value, pv3VarM8512a));
                return dc9Var;
            case 1:
                long j2 = this.f36179o;
                boolean z2 = this.f36178n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f36179o = j2;
                    this.f36178n = true;
                    return aw3Var.m656D(t07Var, j2, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.f36178n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                aw3 aw3Var2 = this.f36180p;
                qe7 qe7Var = aw3Var2.f1749e;
                yv3 yv3Var = new yv3(aw3Var2, this.f36181q, this.f36179o, (byte) 0);
                this.f36178n = true;
                qe7Var.mo418a(yv3Var, this);
                return ap1Var;
            case 3:
                boolean z4 = this.f36178n;
                if (z4) {
                    if (z4) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                aw3 aw3Var3 = this.f36180p;
                se7 se7Var = aw3Var3.f1750f;
                yv3 yv3Var2 = new yv3(aw3Var3, this.f36181q, this.f36179o, (byte) 1);
                this.f36178n = true;
                se7Var.mo418a(yv3Var2, this);
                return ap1Var;
            case 4:
                boolean z5 = this.f36178n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                aw3 aw3Var4 = this.f36180p;
                se7 se7Var2 = aw3Var4.f1751g;
                yv3 yv3Var3 = new yv3(aw3Var4, this.f36181q, this.f36179o, (byte) 2);
                this.f36178n = true;
                se7Var2.mo418a(new s10(new ak7(), yv3Var3, (byte) 3), this);
                return ap1Var;
            default:
                boolean z6 = this.f36178n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                aw3 aw3Var5 = this.f36180p;
                C0203fe c0203fe = new C0203fe(aw3Var5.f1757m, aw3Var5.f1758n, new zv3(3, null), (byte) 2);
                C0609qe c0609qe = new C0609qe(aw3Var5, this.f36181q, this.f36179o, null);
                this.f36178n = true;
                return jo7.m5810q(c0203fe, c0609qe, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uv3(aw3 aw3Var, t07 t07Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36177m = b;
        this.f36180p = aw3Var;
        this.f36181q = t07Var;
    }
}
