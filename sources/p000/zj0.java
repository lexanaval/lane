package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zj0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f43451m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ck0 f43452n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ t07 f43453o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f43454p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f43455q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f43456r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ oj0 f43457s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj0(ck0 ck0Var, t07 t07Var, long j, long j2, long j3, oj0 oj0Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43452n = ck0Var;
        this.f43453o = t07Var;
        this.f43454p = j;
        this.f43455q = j2;
        this.f43456r = j3;
        this.f43457s = oj0Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((zj0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new zj0(this.f43452n, this.f43453o, this.f43454p, this.f43455q, this.f43456r, this.f43457s, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00af  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM1783k;
        nk0 nk0VarM7593a;
        boolean z = this.f43451m;
        long j = this.f43455q;
        ck0 ck0Var = this.f43452n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                C0007a6 c0007a6 = new C0007a6(ck0Var, this.f43457s, null, (byte) 8);
                this.f43451m = true;
                objM1783k = ck0Var.m1783k(c0007a6, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM1783k == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objM1783k = obj;
            }
            qq7 qq7Var = (qq7) objM1783k;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            boolean zM1777d = ck0Var.m1777d(this.f43454p, this.f43453o);
            dc9 dc9Var = dc9.f5870a;
            if (zM1777d && ck0Var.f4530m == j && ck0Var.m1775b(this.f43456r)) {
                mg8 mg8Var = ck0Var.f4525h;
                if (qq7Var instanceof pq7) {
                    nk0VarM7593a = nk0.m7593a((nk0) mg8Var.getValue(), 0L, null, (fj0) ((pq7) qq7Var).f27693a, false, null, false, 103);
                } else {
                    if (!(qq7Var instanceof nq7)) {
                        throw new sf1();
                    }
                    nk0VarM7593a = nk0.m7593a((nk0) mg8Var.getValue(), 0L, null, null, false, jd4.m5641b(mc4.f21236C2, new Object[0]), true, 7);
                }
                mg8Var.getClass();
                mg8Var.m7181m(null, nk0VarM7593a);
                if (ck0Var.f4530m == j) {
                    ck0Var.f4532o = null;
                }
            } else if (ck0Var.f4530m == j) {
                ck0Var.f4532o = null;
            }
            return dc9Var;
        } catch (Throwable th) {
            if (ck0Var.f4530m == j) {
                ck0Var.f4532o = null;
            }
            throw th;
        }
    }
}
