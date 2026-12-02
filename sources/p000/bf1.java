package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bf1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2573m;

    /* JADX INFO: renamed from: n */
    public boolean f2574n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f2575o;

    /* JADX INFO: renamed from: p */
    public Object f2576p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f2577q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f2578r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bf1(boolean z, Object obj, Object obj2, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f2573m = b;
        this.f2575o = z;
        this.f2576p = obj;
        this.f2577q = obj2;
        this.f2578r = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2573m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((bf1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((bf1) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 2:
                return ((bf1) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 3:
                return ((bf1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((bf1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f2573m;
        Object obj2 = this.f2578r;
        Object obj3 = this.f2577q;
        switch (b) {
            case 0:
                return new bf1(this.f2575o, (Long) this.f2576p, (v27) obj3, (iy5) obj2, nn1Var, (byte) 0);
            case 1:
                bf1 bf1Var = new bf1((rn5) obj3, (String) obj2, this.f2575o, nn1Var, (byte) 1);
                bf1Var.f2576p = obj;
                return bf1Var;
            case 2:
                bf1 bf1Var2 = new bf1((sh6) obj3, (String) obj2, this.f2575o, nn1Var, (byte) 2);
                bf1Var2.f2576p = obj;
                return bf1Var2;
            case 3:
                return new bf1((ef5) obj3, this.f2575o, (ee5) obj2, nn1Var);
            default:
                return new bf1(this.f2575o, (mg4) this.f2576p, (List) obj3, (ef5) obj2, nn1Var, (byte) 4);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f2573m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f2578r;
        Object obj3 = this.f2577q;
        boolean z = this.f2575o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                iy5 iy5Var = (iy5) obj2;
                v27 v27Var = (v27) obj3;
                Long l = (Long) this.f2576p;
                boolean z2 = this.f2574n;
                if (!z2) {
                    yy4.m12769w(obj);
                    if (!z || l == null || v27Var.f36460a.f35580l) {
                        return dc9Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                do {
                    u07 u07Var = u07.f34945a;
                    iy5Var.m5329i(re2.m9258d(yy8.m12773a(u07.f34946b)));
                    if (v27Var.m10937a(iy5Var.m5328h()) >= l.longValue()) {
                        return dc9Var;
                    }
                    this.f2574n = true;
                } while (C0860x5.m11865s(1000L, this) != ap1Var);
                return ap1Var;
            case 1:
                String str = (String) this.f2576p;
                boolean z3 = this.f2574n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ((rn5) obj3).f30821a;
                String str2 = (String) obj2;
                bq7 bq7Var = new bq7(str2, z);
                this.f2576p = null;
                this.f2574n = true;
                Object objM10561t1 = tx9Var.m10561t1(str2, bq7Var, str, this);
                return objM10561t1 == ap1Var ? ap1Var : objM10561t1;
            case 2:
                String str3 = (String) this.f2576p;
                boolean z4 = this.f2574n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                j68 j68Var = new j68(z);
                this.f2576p = null;
                this.f2574n = true;
                Object objM10437B1 = ((sh6) obj3).f32300a.m10437B1((String) obj2, j68Var, str3, this);
                return objM10437B1 == ap1Var ? ap1Var : objM10437B1;
            case 3:
                ef5 ef5Var = (ef5) obj3;
                boolean z5 = this.f2574n;
                if (!z5) {
                    yy4.m12769w(obj);
                    d37 d37Var = (d37) ef5Var.getValue();
                    if (d37Var == null) {
                        return dc9Var;
                    }
                    ee5 ee5Var = (ee5) obj2;
                    a14 e37Var = z ? new e37(d37Var) : new c37(d37Var);
                    if (ee5Var != null) {
                        this.f2576p = ef5Var;
                        this.f2574n = true;
                        if (ee5Var.m2885a(e37Var, this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (!z5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ef5Var = (ef5) this.f2576p;
                    yy4.m12769w(obj);
                }
                ef5Var.setValue(null);
                return dc9Var;
            default:
                boolean z6 = this.f2574n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if (!z) {
                    return dc9Var;
                }
                ex2 ex2VarM5373w = iz1.m5373w(s05.m9492G(new e29((mg4) this.f2576p, (List) obj3, (byte) 4)));
                C0942zd c0942zd = new C0942zd((ef5) obj2, (byte) 14);
                this.f2574n = true;
                return ex2VarM5373w.mo418a(c0942zd, this) == ap1Var ? ap1Var : dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bf1(Object obj, String str, boolean z, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f2573m = b;
        this.f2577q = obj;
        this.f2578r = str;
        this.f2575o = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf1(ef5 ef5Var, boolean z, ee5 ee5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2573m = (byte) 3;
        this.f2577q = ef5Var;
        this.f2575o = z;
        this.f2578r = ee5Var;
    }
}
