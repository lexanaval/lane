package p000;

/* JADX INFO: renamed from: rp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0658rp implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30904i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f30905j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f30906k;

    public /* synthetic */ C0658rp(byte b, w73 w73Var, boolean z) {
        this.f30904i = b;
        this.f30905j = w73Var;
        this.f30906k = z;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f30904i;
        boolean z = this.f30906k;
        C0769up c0769up = ti1.f33974a;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ob5 ob5Var = (ob5) obj;
                k93 k93Var = (k93) obj2;
                ((Integer) obj3).getClass();
                k93Var.m6065c0(-196777734);
                long j = ((fx8) k93Var.m6078j(gx8.f11915a)).f10202a;
                boolean zM6068e = k93Var.m6068e(j);
                w73 w73Var = this.f30905j;
                boolean zM6070f = zM6068e | k93Var.m6070f(w73Var) | k93Var.m6072g(z);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = new C0695sp(j, w73Var, z);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5 ob5VarM6765r = ld0.m6765r(ob5Var, (y73) objM6051Q);
                k93Var.m6090p(false);
                return ob5VarM6765r;
            case 1:
                k93 k93Var2 = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ve1.m11007a(this.f30905j, ni0.m7533T(lb5.f19503i, 0.0f, 24.0f, 0.0f, 0.0f, 13), z ? 8.0f : 24.0f, k93Var2, 48, 0);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                k93 k93Var3 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((InterfaceC0883xs) obj).getClass();
                if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var3, 48);
                    int iHashCode = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l = k93Var3.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, lb5Var);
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
                    xo4.m12268c(k93Var3, ob8.m7974r(lb5Var, 24.0f));
                    o99.m7866l(hr3.m4698b((ae2) ud2.f35445D.getValue(), k93Var3, 0), ec4.m2880a((dl8) gk8.f11422t.getValue(), new Object[0], k93Var3), this.f30905j, null, 48, 25, this.f30906k, k93Var3, 221192, 8);
                    k93Var3.m6090p(true);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            default:
                tz0 tz0Var = (tz0) obj;
                k93 k93Var4 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                tz0Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= k93Var4.m6070f(tz0Var) ? 4 : 2;
                }
                if (k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    String strM5641b = jd4.m5641b(mc4.f21977z, new Object[0]);
                    ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5Var);
                    boolean zM6072g = k93Var4.m6072g(false);
                    Object objM6051Q2 = k93Var4.m6051Q();
                    if (zM6072g || objM6051Q2 == c0769up) {
                        objM6051Q2 = new lk6((byte) 26);
                        k93Var4.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(ob5VarMo10593a, false, (y73) objM6051Q2);
                    boolean z2 = this.f30906k;
                    qp4.m8843b(this.f30905j, ob5VarM2744b, z2, strM5641b, null, e72.m2831y(-715631814, new eb3((byte) 7, z2), k93Var4), k93Var4, 196608, 16);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
        }
    }
}
