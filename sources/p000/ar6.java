package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ar6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f1537m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ fr6 f1538n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f1539o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f1540p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f1541q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ es6 f1542r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f1543s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f1544t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f1545u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar6(fr6 fr6Var, String str, int i, String str2, es6 es6Var, long j, String str3, int i2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f1538n = fr6Var;
        this.f1539o = str;
        this.f1540p = i;
        this.f1541q = str2;
        this.f1542r = es6Var;
        this.f1543s = j;
        this.f1544t = str3;
        this.f1545u = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ar6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new ar6(this.f1538n, this.f1539o, this.f1540p, this.f1541q, this.f1542r, this.f1543s, this.f1544t, this.f1545u, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object value;
        Object objM3634i;
        qq7 qq7Var;
        dc9 dc9Var;
        Object value2;
        Object value3;
        Object value4;
        fr6 fr6Var = this.f1538n;
        mg8 mg8Var = fr6Var.f9881l;
        boolean z = this.f1537m;
        int i = this.f1545u;
        String str = this.f1544t;
        qo1 qo1Var = this.f27540j;
        long j = this.f1543s;
        String str2 = this.f1539o;
        try {
            if (!z) {
                yy4.m12769w(obj);
                String str3 = this.f1539o;
                int i2 = this.f1540p;
                String str4 = this.f1541q;
                es6 es6Var = this.f1542r;
                this.f1537m = true;
                objM3634i = fr6Var.m3634i(str3, i2, str4, es6Var, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM3634i == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objM3634i = obj;
            }
            qq7 qq7Var2 = (qq7) objM3634i;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            boolean zM3631f = fr6Var.m3631f(j, str2);
            dc9 dc9Var2 = dc9.f5870a;
            if (!zM3631f) {
                if (fr6Var.m3631f(j, str2)) {
                    do {
                        value4 = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value4, fs6.m3650b((fs6) value4, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268434943)));
                    if (b04.m742F(qo1Var)) {
                        String str5 = ((fs6) mg8Var.getValue()).f9925c.f5040a;
                        if (!nl8.m7654p0(str5)) {
                            fr6Var.m3638q(z14.m12812k(nl8.m7639L0(str5).toString(), str) ? i : 1, 0L, str5, true);
                            return dc9Var2;
                        }
                    }
                }
                return dc9Var2;
            }
            if (qq7Var2 instanceof nq7) {
                do {
                    value3 = mg8Var.getValue();
                } while (!mg8Var.m7179k(value3, fs6.m3650b((fs6) value3, null, null, null, null, false, false, 0L, null, false, false, false, false, false, jd4.m5641b(mc4.f21763l4, new Object[0]), false, false, false, null, false, null, false, null, false, null, null, false, 268419071)));
                dc9Var = dc9Var2;
            } else {
                if (!(qq7Var2 instanceof pq7)) {
                    throw new sf1();
                }
                kx5 kx5Var = ((cl6) ((pq7) qq7Var2).f27693a).f4618b;
                int i3 = kx5Var.f18782c;
                int i4 = kx5Var.f18784e;
                fr6Var.f9890u = i3;
                fr6Var.f9891v = i4;
                while (true) {
                    Object value5 = mg8Var.getValue();
                    fs6 fs6Var = (fs6) value5;
                    qq7Var = qq7Var2;
                    dc9Var = dc9Var2;
                    if (mg8Var.m7179k(value5, fs6.m3650b(fs6Var, ((cl6) ((pq7) qq7Var2).f27693a).f4617a, v15.m10870B(kx5Var.f18780a), null, null, false, false, kx5Var.f18781b, ((cl6) ((pq7) qq7Var).f27693a).f4619c, false, false, false, kx5Var.f18782c < i4, false, null, fs6Var.f9938p || ((cl6) ((pq7) qq7Var).f27693a).f4620d, false, false, null, false, null, false, null, ((cl6) ((pq7) qq7Var).f27693a).f4620d, ((cl6) ((pq7) qq7Var).f27693a).f4621e, ((cl6) ((pq7) qq7Var).f27693a).f4622f, ((cl6) ((pq7) qq7Var2).f27693a).f4623g, 16723772))) {
                        break;
                    }
                    qq7Var2 = qq7Var;
                    dc9Var2 = dc9Var;
                }
                if (!((cl6) ((pq7) qq7Var).f27693a).f4620d) {
                    fr6Var.m3637p(str2, j, ((cl6) ((pq7) qq7Var).f27693a).f4617a);
                }
            }
            if (!fr6Var.m3631f(j, str2)) {
                return dc9Var;
            }
            do {
                value2 = mg8Var.getValue();
            } while (!mg8Var.m7179k(value2, fs6.m3650b((fs6) value2, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268434943)));
            if (!b04.m742F(qo1Var)) {
                return dc9Var;
            }
            String str6 = ((fs6) mg8Var.getValue()).f9925c.f5040a;
            if (nl8.m7654p0(str6)) {
                return dc9Var;
            }
            fr6Var.m3638q(z14.m12812k(nl8.m7639L0(str6).toString(), str) ? i : 1, 0L, str6, true);
            return dc9Var;
        } catch (Throwable th) {
            if (fr6Var.m3631f(j, str2)) {
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, fs6.m3650b((fs6) value, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268434943)));
                qo1Var.getClass();
                if (b04.m742F(qo1Var)) {
                    String str7 = ((fs6) mg8Var.getValue()).f9925c.f5040a;
                    if (!nl8.m7654p0(str7)) {
                        fr6Var.m3638q(z14.m12812k(nl8.m7639L0(str7).toString(), str) ? i : 1, 0L, str7, true);
                    }
                }
            }
            throw th;
        }
    }
}
