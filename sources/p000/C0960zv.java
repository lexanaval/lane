package p000;

/* JADX INFO: renamed from: zv */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0960zv extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43957m;

    /* JADX INFO: renamed from: n */
    public byte f43958n;

    /* JADX INFO: renamed from: o */
    public long f43959o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f43960p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f43961q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0960zv(Object obj, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f43957m = b;
        this.f43961q = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f43957m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f43961q;
        switch (b) {
            case 0:
                C0960zv c0960zv = new C0960zv((C0147dw) obj4, (nn1) obj3, (byte) 0);
                c0960zv.f43960p = (b36) obj;
                return c0960zv.mo7w(dc9Var);
            case 1:
                long jLongValue = ((Number) obj2).longValue();
                C0960zv c0960zv2 = new C0960zv((wd0) obj4, (nn1) obj3, (byte) 1);
                c0960zv2.f43960p = (md4) obj;
                c0960zv2.f43959o = jLongValue;
                return c0960zv2.mo7w(dc9Var);
            default:
                long jLongValue2 = ((Number) obj2).longValue();
                C0960zv c0960zv3 = new C0960zv((md6) obj4, (nn1) obj3, (byte) 2);
                c0960zv3.f43960p = (kd6) obj;
                c0960zv3.f43959o = jLongValue2;
                return c0960zv3.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        long jLongValue;
        Object objM9501P;
        Object objM4991K;
        Object objM4991K2;
        boolean zBooleanValue;
        Object objMo37c;
        byte b = this.f43957m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f43961q;
        hd6 hd6VarM4475a = null;
        switch (b) {
            case 0:
                C0147dw c0147dw = (C0147dw) obj2;
                b36 b36Var = (b36) this.f43960p;
                byte b2 = this.f43958n;
                if (b2 != 0) {
                    if (b2 == 1) {
                        jLongValue = this.f43959o;
                        yy4.m12769w(obj);
                        objM9501P = obj;
                    } else {
                        if (b2 == 2) {
                            yy4.m12769w(obj);
                            return dc9Var;
                        }
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                if (!c0147dw.f6762b.m11147a(((ho3) b36Var.f2007i).f13108a.m219b())) {
                    return dc9Var;
                }
                jLongValue = ((Number) c0147dw.f6763c.mo240b()).longValue();
                this.f43960p = b36Var;
                this.f43959o = jLongValue;
                this.f43958n = (byte) 1;
                objM9501P = s05.m9501P(20000L, new C0111cw(c0147dw, jLongValue, null), this);
                if (objM9501P != ap1Var) {
                }
                return ap1Var;
                xt7 xt7Var = (xt7) objM9501P;
                if (xt7Var == null) {
                    bf2.m1141l("No verified Lane API route available");
                    return null;
                }
                vd9 vd9VarM8844c = qp4.m8844c(xt7Var.f40879a);
                Object obj3 = b36Var.f2007i;
                ab9 ab9Var = ((ho3) obj3).f13108a;
                eb9 eb9Var = vd9VarM8844c.f36928r;
                eb9Var.getClass();
                ab9Var.f478d = eb9Var;
                ho3 ho3Var = (ho3) obj3;
                ab9 ab9Var2 = ho3Var.f13108a;
                ab9Var2.f475a = vd9VarM8844c.f36919i;
                ab9Var2.m222e(vd9VarM8844c.m11002b());
                ho3Var.f13113f.m12205e(AbstractC0221fw.f10131a, xt7Var);
                this.f43960p = null;
                this.f43959o = jLongValue;
                this.f43958n = (byte) 2;
                if (b36Var.mo846c(this) != ap1Var) {
                    return dc9Var;
                }
                return ap1Var;
            case 1:
                md4 md4Var = (md4) this.f43960p;
                long j = this.f43959o;
                byte b3 = this.f43958n;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    boolean z = md4Var.f22066b;
                    id0 id0Var = ((wd0) obj2).f38570b;
                    if (z) {
                        Long l = new Long(j);
                        this.f43960p = null;
                        this.f43959o = j;
                        this.f43958n = (byte) 1;
                        objM4991K2 = id0Var.m4991K(md4Var, true, l, this);
                        if (objM4991K2 == ap1Var) {
                            return ap1Var;
                        }
                        zBooleanValue = ((Boolean) objM4991K2).booleanValue();
                    } else {
                        Long l2 = new Long(j);
                        this.f43960p = null;
                        this.f43959o = j;
                        this.f43958n = (byte) 2;
                        objM4991K = id0Var.m4991K(md4Var, false, l2, this);
                        if (objM4991K == ap1Var) {
                            return ap1Var;
                        }
                        zBooleanValue = ((Boolean) objM4991K).booleanValue();
                    }
                } else if (b3 == 1) {
                    yy4.m12769w(obj);
                    objM4991K2 = obj;
                    zBooleanValue = ((Boolean) objM4991K2).booleanValue();
                } else {
                    if (b3 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM4991K = obj;
                    zBooleanValue = ((Boolean) objM4991K).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            default:
                md6 md6Var = (md6) obj2;
                kd6 kd6Var = (kd6) this.f43960p;
                long j2 = this.f43959o;
                byte b4 = this.f43958n;
                if (b4 == 0) {
                    yy4.m12769w(obj);
                    C0887xw c0887xw = md6Var.f22078e;
                    this.f43960p = kd6Var;
                    this.f43959o = j2;
                    this.f43958n = (byte) 1;
                    objMo37c = c0887xw.mo37c(this);
                    if (objMo37c != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objMo37c = obj;
                qq7 qq7Var = (qq7) objMo37c;
                qo1 qo1Var = this.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (!md6Var.m7162u(kd6Var, j2)) {
                    return dc9Var;
                }
                if ((qq7Var instanceof pq7) && ((Boolean) ((pq7) qq7Var).f27693a).booleanValue()) {
                    this.f43960p = null;
                    this.f43959o = j2;
                    this.f43958n = (byte) 2;
                    if (md6Var.m7161t(kd6Var, this) != ap1Var) {
                        return dc9Var;
                    }
                    return ap1Var;
                }
                mg8 mg8Var = md6Var.f22079f;
                hd6 hd6Var = (hd6) mg8Var.getValue();
                if (hd6Var != null) {
                    hd6VarM4475a = hd6.m4475a(hd6Var, null, false, false, qq7Var instanceof nq7 ? jd4.m5641b(mc4.f21859r4, new Object[0]) : jd4.m5641b(mc4.f21869re, new Object[0]), 167);
                }
                mg8Var.m7180l(hd6VarM4475a);
                return dc9Var;
        }
    }
}
