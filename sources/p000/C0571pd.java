package p000;

/* JADX INFO: renamed from: pd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0571pd implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27124i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f27125j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f27126k;

    public /* synthetic */ C0571pd(int i, String str, boolean z) {
        this.f27124i = (byte) 4;
        this.f27125j = z;
        this.f27126k = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27124i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f27125j;
        Object obj3 = this.f27126k;
        switch (b) {
            case 0:
                bh1 bh1Var = (bh1) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    we2 we2Var = xl1.f40532a;
                    long jM1005c = AbstractC0498ne.f23708b;
                    if (!z) {
                        jM1005c = bc1.m1005c(0.35f, jM1005c);
                    }
                    yb4.m12572b(we2Var.mo1659a(new bc1(jM1005c)), bh1Var, k93Var, 8);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                dz0.m2631K((yu8) obj3, z, (k93) obj, i15.m4828F(1));
                break;
            case 2:
                Long l = (Long) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else if (l == null) {
                    k93Var2.m6065c0(402037195);
                    pw8.m8565b(ec4.m2880a((dl8) xj8.f40465j.getValue(), new Object[0], k93Var2), null, sk2.f32489d, qu4.m8959o(16), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261994);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(401466671);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new yf2((byte) 18);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM2744b = e38.m2744b(lb5Var, true, (y73) objM6051Q);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    String strM3686o = fv7.m3686o(l.longValue());
                    if (z) {
                        strM3686o = "≈ ".concat(strM3686o);
                    }
                    sk2.m9875a(strM3686o, sk2.f32487b, k93Var2, 48);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 3.0f));
                    pw8.m8565b(jd4.m5642c(l.longValue(), mc4.f21269E5, mc4.f21284F5, mc4.f21299G5, new Object[0]), null, bc1.f2451e, qu4.m8959o(17), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261994);
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(false);
                }
                break;
            case 3:
                fs6 fs6Var = (fs6) obj3;
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k93Var3.m6056W();
                } else {
                    lq3.m6935a(z ? a25.m58l() : fs6Var.f9938p ? C0863x8.m11936K() : z14.m12787A(), null, null, 0L, k93Var3, 48, 12);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                kn8.m6355d(i15.m4828F(1), (k93) obj, (String) obj3, z);
                break;
            default:
                ((Integer) obj2).getClass();
                tt4.m10379e((C0255gt) obj3, z, (k93) obj, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0571pd(Long l, boolean z) {
        this.f27124i = (byte) 2;
        this.f27126k = l;
        this.f27125j = z;
    }

    public /* synthetic */ C0571pd(Object obj, boolean z, int i, byte b) {
        this.f27124i = b;
        this.f27126k = obj;
        this.f27125j = z;
    }

    public /* synthetic */ C0571pd(boolean z, Object obj, byte b) {
        this.f27124i = b;
        this.f27125j = z;
        this.f27126k = obj;
    }
}
