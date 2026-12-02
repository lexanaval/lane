package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cr6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f4998m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ fr6 f4999n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f5000o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f5001p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f5002q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f5003r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f5004s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr6(fr6 fr6Var, String str, String str2, int i, long j, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f4999n = fr6Var;
        this.f5000o = str;
        this.f5001p = str2;
        this.f5002q = i;
        this.f5003r = j;
        this.f5004s = j2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((cr6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new cr6(this.f4999n, this.f5000o, this.f5001p, this.f5002q, this.f5003r, this.f5004s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object value;
        fs6 fs6Var;
        Object objMo272m;
        Object value2;
        fs6 fs6Var2;
        cs6 cs6Var;
        Object value3;
        fs6 fs6Var3;
        Object value4;
        fs6 fs6Var4;
        Object value5;
        fs6 fs6Var5;
        boolean z = this.f4998m;
        int i = this.f5002q;
        fr6 fr6Var = this.f4999n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                ls6 ls6Var = fr6Var.f9872c;
                String str = this.f5000o;
                String str2 = this.f5001p;
                Integer num = new Integer(i);
                this.f4998m = true;
                objMo272m = ls6Var.mo272m(str, str2, num, this);
                ap1 ap1Var = ap1.f1423i;
                if (objMo272m == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objMo272m = obj;
            }
            qq7 qq7Var = (qq7) objMo272m;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (this.f4999n.m3632g(this.f5003r, this.f5000o, this.f5004s)) {
                qq7 qq7VarM10885Q = v15.m10885Q(qq7Var, i);
                if (qq7VarM10885Q instanceof nq7) {
                    mg8 mg8Var = fr6Var.f9881l;
                    do {
                        value4 = mg8Var.getValue();
                        fs6Var4 = (fs6) value4;
                    } while (!mg8Var.m7179k(value4, fs6.m3650b(fs6Var4, null, null, cs6.m2101a(fs6Var4.f9925c, null, null, false, false, true, null, 95), null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435451)));
                } else {
                    if (!(qq7VarM10885Q instanceof pq7)) {
                        throw new sf1();
                    }
                    fr6Var.f9858B = i;
                    mg8 mg8Var2 = fr6Var.f9881l;
                    do {
                        value2 = mg8Var2.getValue();
                        fs6Var2 = (fs6) value2;
                        cs6Var = fs6Var2.f9925c;
                    } while (!mg8Var2.m7179k(value2, fs6.m3650b(fs6Var2, null, null, cs6.m2101a(cs6Var, null, v15.m10870B(xb1.m12073x0(cs6Var.f5041b, ((kx5) ((pq7) qq7VarM10885Q).f27693a).f18780a)), false, i < ((kx5) ((pq7) qq7VarM10885Q).f27693a).f18784e, false, null, 77), null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435451)));
                }
                if (this.f4999n.m3632g(this.f5003r, this.f5000o, this.f5004s)) {
                    fr6Var.f9860D = null;
                    mg8 mg8Var3 = fr6Var.f9881l;
                    do {
                        value3 = mg8Var3.getValue();
                        fs6Var3 = (fs6) value3;
                    } while (!mg8Var3.m7179k(value3, fs6.m3650b(fs6Var3, null, null, cs6.m2101a(fs6Var3.f9925c, null, null, false, false, false, null, 119), null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435451)));
                }
            } else {
                if (this.f4999n.m3632g(this.f5003r, this.f5000o, this.f5004s)) {
                    fr6Var.f9860D = null;
                    mg8 mg8Var4 = fr6Var.f9881l;
                    do {
                        value5 = mg8Var4.getValue();
                        fs6Var5 = (fs6) value5;
                    } while (!mg8Var4.m7179k(value5, fs6.m3650b(fs6Var5, null, null, cs6.m2101a(fs6Var5.f9925c, null, null, false, false, false, null, 119), null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435451)));
                }
            }
            return dc9.f5870a;
        } catch (Throwable th) {
            if (this.f4999n.m3632g(this.f5003r, this.f5000o, this.f5004s)) {
                fr6Var.f9860D = null;
                mg8 mg8Var5 = fr6Var.f9881l;
                do {
                    value = mg8Var5.getValue();
                    fs6Var = (fs6) value;
                } while (!mg8Var5.m7179k(value, fs6.m3650b(fs6Var, null, null, cs6.m2101a(fs6Var.f9925c, null, null, false, false, false, null, 119), null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435451)));
            }
            throw th;
        }
    }
}
