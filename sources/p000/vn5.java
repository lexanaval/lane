package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vn5 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37332i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f37333j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f37334k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f37335l;

    public /* synthetic */ vn5(boolean z, boolean z2, String str, byte b) {
        this.f37332i = b;
        this.f37333j = z;
        this.f37334k = z2;
        this.f37335l = str;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        k93 k93Var;
        lb5 lb5Var;
        String strM2880a;
        byte b = this.f37332i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f37334k;
        boolean z2 = this.f37333j;
        switch (b) {
            case 0:
                k93 k93Var2 = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    pw8.m8565b(this.f37335l, null, bc1.m1005c(z ? 1.0f : 0.5f, z2 ? bc1.f2448b : zn5.f43641b), qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 1, 0, null, null, k93Var2, 1597440, 24624, 243498);
                }
                break;
            default:
                tz0 tz0Var = (tz0) obj;
                k93 k93Var3 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                tz0Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var3.m6070f(tz0Var) ? 4 : 2;
                }
                if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    k93Var3.m6056W();
                } else {
                    lb5 lb5Var2 = lb5.f19503i;
                    qz0.m9034a(C0863x8.m11969p(tz0Var.mo10593a(lb5Var2), bc1.m1005c((z2 || z) ? 1.0f : 0.55f, vz6.f37852c), ot7.f26218a), k93Var3, 0);
                    ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7962f(lb5Var2, 1.0f), 16.0f, 16.0f);
                    cu7 cu7VarM628a = au7.m628a(r00.f29643d, fv7.f10115t, k93Var3, 54);
                    int iHashCode = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l = k93Var3.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7530Q);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(te4.f33812a0);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var3, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var3);
                    tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
                    if (z) {
                        k93Var3.m6065c0(-1130666263);
                        long j = bc1.f2448b;
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 18.0f);
                        Object objM6051Q = k93Var3.m6051Q();
                        if (objM6051Q == ti1.f33974a) {
                            objM6051Q = new yy6((byte) 5);
                            k93Var3.m6083l0(objM6051Q);
                        }
                        ob5 ob5VarM2744b = e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q);
                        lb5Var = lb5Var2;
                        la7.m6675a(ob5VarM2744b, j, 2.0f, 0L, 0, 0.0f, k93Var3, 432, 56);
                        k93Var = k93Var3;
                        xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 10.0f));
                        k93Var.m6090p(false);
                    } else {
                        k93Var = k93Var3;
                        lb5Var = lb5Var2;
                        k93Var.m6065c0(-1130403910);
                        k93Var.m6090p(false);
                    }
                    if (z) {
                        k93Var.m6065c0(-1837578217);
                        strM2880a = ec4.m2880a((dl8) kk8.f18136F.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    } else {
                        String str = this.f37335l;
                        if (str != null) {
                            k93Var.m6065c0(-1837575357);
                            strM2880a = ec4.m2880a((dl8) tk8.f34262V.getValue(), new Object[]{str}, k93Var);
                            k93Var.m6090p(false);
                        } else {
                            k93Var.m6065c0(-1837572686);
                            strM2880a = ec4.m2880a((dl8) xj8.f40431M0.getValue(), new Object[0], k93Var);
                            k93Var.m6090p(false);
                        }
                    }
                    pw8.m8565b(strM2880a, new if4(1.0f, true), bc1.f2448b, qu4.m8959o(14), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(24), 0, false, 0, 0, null, null, k93Var, 1597824, 48, 258856);
                    if (z) {
                        k93Var.m6065c0(-1837563579);
                        xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 28.0f));
                    } else {
                        k93Var.m6065c0(-1129868230);
                    }
                    k93Var.m6090p(false);
                    k93Var.m6090p(true);
                }
                break;
        }
        return dc9Var;
    }
}
