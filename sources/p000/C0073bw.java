package p000;

/* JADX INFO: renamed from: bw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0073bw extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f3305m;

    /* JADX INFO: renamed from: n */
    public xt7 f3306n;

    /* JADX INFO: renamed from: o */
    public Exception f3307o;

    /* JADX INFO: renamed from: p */
    public byte f3308p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ b36 f3309q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C0147dw f3310r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0073bw(C0147dw c0147dw, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f3305m = b;
        this.f3310r = c0147dw;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f3305m;
        dc9 dc9Var = dc9.f5870a;
        C0147dw c0147dw = this.f3310r;
        b36 b36Var = (b36) obj;
        switch (b) {
            case 0:
                C0073bw c0073bw = new C0073bw(c0147dw, (nn1) obj3, (byte) 0);
                c0073bw.f3309q = b36Var;
                return c0073bw.mo7w(dc9Var);
            default:
                C0073bw c0073bw2 = new C0073bw(c0147dw, (nn1) obj3, (byte) 1);
                c0073bw2.f3309q = b36Var;
                return c0073bw2.mo7w(dc9Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Exception {
        xt7 xt7Var;
        xt7 xt7Var2;
        xt7 xt7Var3;
        byte b = this.f3305m;
        C0147dw c0147dw = this.f3310r;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                b36 b36Var = this.f3309q;
                byte b2 = this.f3308p;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    xt7Var = (xt7) ((ho3) b36Var.f2007i).f13113f.m12204d(AbstractC0221fw.f10131a);
                    if (xt7Var != null) {
                        try {
                            this.f3309q = null;
                            this.f3306n = xt7Var;
                            this.f3308p = (byte) 1;
                            if (b36Var.mo846c(this) == ap1Var) {
                                return ap1Var;
                            }
                        } catch (Exception e) {
                            e = e;
                            this.f3309q = null;
                            this.f3306n = null;
                            this.f3307o = e;
                            this.f3308p = (byte) 2;
                            C0431ll c0431ll = C0147dw.f6759d;
                            if (c0147dw.m2580b(xt7Var, e, this) == ap1Var) {
                                return ap1Var;
                            }
                            throw e;
                        }
                    }
                    return dc9Var;
                }
                if (b2 != 1) {
                    if (b2 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Exception exc = this.f3307o;
                    yy4.m12769w(obj);
                    throw exc;
                }
                xt7 xt7Var4 = this.f3306n;
                try {
                    yy4.m12769w(obj);
                    return dc9Var;
                } catch (Exception e2) {
                    e = e2;
                    xt7Var = xt7Var4;
                    this.f3309q = null;
                    this.f3306n = null;
                    this.f3307o = e;
                    this.f3308p = (byte) 2;
                    C0431ll c0431ll2 = C0147dw.f6759d;
                    if (c0147dw.m2580b(xt7Var, e, this) == ap1Var) {
                        return ap1Var;
                    }
                    throw e;
                }
            default:
                b36 b36Var2 = this.f3309q;
                byte b3 = this.f3308p;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    xt7Var2 = (xt7) ((nm3) b36Var2.f2007i).m7668d().getAttributes().m12204d(AbstractC0221fw.f10131a);
                    if (xt7Var2 != null) {
                        try {
                            this.f3309q = null;
                            this.f3306n = xt7Var2;
                            this.f3308p = (byte) 1;
                            Object objMo846c = b36Var2.mo846c(this);
                            if (objMo846c == ap1Var) {
                                return ap1Var;
                            }
                            xt7Var3 = xt7Var2;
                            obj = objMo846c;
                        } catch (Exception e3) {
                            e = e3;
                            this.f3309q = null;
                            this.f3306n = null;
                            this.f3307o = e;
                            this.f3308p = (byte) 2;
                            C0431ll c0431ll3 = C0147dw.f6759d;
                            if (c0147dw.m2580b(xt7Var2, e, this) == ap1Var) {
                                return ap1Var;
                            }
                            throw e;
                        }
                    }
                    return dc9Var;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Exception exc2 = this.f3307o;
                    yy4.m12769w(obj);
                    throw exc2;
                }
                xt7Var3 = this.f3306n;
                try {
                    yy4.m12769w(obj);
                } catch (Exception e4) {
                    xt7 xt7Var5 = xt7Var3;
                    e = e4;
                    xt7Var2 = xt7Var5;
                    this.f3309q = null;
                    this.f3306n = null;
                    this.f3307o = e;
                    this.f3308p = (byte) 2;
                    C0431ll c0431ll4 = C0147dw.f6759d;
                    if (c0147dw.m2580b(xt7Var2, e, this) == ap1Var) {
                        return ap1Var;
                    }
                    throw e;
                }
                return dc9Var;
        }
    }
}
