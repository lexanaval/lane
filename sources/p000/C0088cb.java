package p000;

/* JADX INFO: renamed from: cb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0088cb implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3992i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f3993j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f3994k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3995l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f3996m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f3997n;

    public /* synthetic */ C0088cb(n52 n52Var, y73 y73Var, long j, v52 v52Var, w73 w73Var) {
        this.f3992i = (byte) 2;
        this.f3995l = n52Var;
        this.f3993j = y73Var;
        this.f3994k = j;
        this.f3996m = v52Var;
        this.f3997n = w73Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f3992i;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f3997n;
        Object obj5 = this.f3996m;
        Object obj6 = this.f3993j;
        Object obj7 = this.f3995l;
        byte b2 = 0;
        switch (b) {
            case 0:
                e42 e42Var = (e42) obj7;
                String str = (String) obj6;
                q03 q03Var = (q03) obj5;
                sw8 sw8Var = (sw8) obj4;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= k93Var.m6070f(wz0Var) ? 4 : 2;
                }
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    k93Var.m6056W();
                } else {
                    yb4.m12577g(str, ds7.m2477S(ob8.m7964h(ob8.m7974r(lb5Var, ((gb2) nv4.m7749h(new gb2(e42Var.mo854b0((int) (sw8Var.f32984c >> 32))), new gb2(wz0Var.m11729d()))).f10801i), e42Var.mo848G(qu4.m8959o(24))), "album-release-date"), q03Var, p13.f26603o, 0.8f, 32.0f, null, 0.0f, bc1.f2451e, this.f3994k, false, false, false, 0, ec4.m2880a((dl8) kk8.f18161R0.getValue(), new Object[]{str}, k93Var), null, k93Var, 100887552, 97472);
                }
                break;
            case 1:
                fj0 fj0Var = (fj0) obj7;
                String str2 = (String) obj6;
                y73 y73Var = (y73) obj5;
                ef5 ef5Var = (ef5) obj4;
                ob5 ob5Var = (ob5) obj;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ob5Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var2.m6070f(ob5Var) ? 4 : 2;
                }
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    k93Var2.m6056W();
                } else {
                    boolean zM6070f = k93Var2.m6070f(y73Var);
                    long j = this.f3994k;
                    boolean zM6068e = zM6070f | k93Var2.m6068e(j);
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6068e || objM6051Q == c0769up) {
                        objM6051Q = new fk0(y73Var, j, b2 == true ? 1 : 0);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    y73 y73Var2 = (y73) objM6051Q;
                    boolean zM6070f2 = k93Var2.m6070f(ef5Var);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0126da(ef5Var, (byte) 25);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    ej0 ej0Var = fj0.Companion;
                    yq0.m12705a(fj0Var, ob5Var, str2, y73Var2, (w73) objM6051Q2, null, false, k93Var2, (iIntValue2 << 3) & 112, 96);
                }
                break;
            default:
                n52 n52Var = (n52) obj7;
                y73 y73Var3 = (y73) obj6;
                v52 v52Var = (v52) obj5;
                w73 w73Var = (w73) obj4;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    k93Var3.m6056W();
                } else {
                    ob5 ob5VarM7530Q = ni0.m7530Q(lb5Var, 18.0f, 20.0f);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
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
                    tt4.m10372G(fv7.f10075F, k93Var3, xc1VarM11457a);
                    tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var3);
                    tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
                    pw8.m8565b(ec4.m2880a((dl8) tk8.f34310v0.getValue(), new Object[0], k93Var3), null, s52.f31600a, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259946);
                    xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 12.0f));
                    s52.m9587b(n52Var, y73Var3, this.f3994k, true, false, false, null, k93Var3, 3072, 112);
                    if (v52Var.m10954b().isEmpty()) {
                        k93Var3.m6065c0(1261955614);
                        k93Var3.m6090p(false);
                    } else {
                        tc5.m10179v(k93Var3, 1261252162, lb5Var, 8.0f, k93Var3);
                        o99.m7873s(w73Var, ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 48.0f, 0.0f, 2), !v52Var.m10955c(), null, null, null, e72.m2831y(-1764849924, new C0867xc((Object) v52Var, (byte) 11), k93Var3), k93Var3, 805306416, 504);
                        k93Var3.m6090p(false);
                    }
                    k93Var3.m6090p(true);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0088cb(Object obj, String str, Object obj2, long j, Object obj3, byte b) {
        this.f3992i = b;
        this.f3995l = obj;
        this.f3993j = str;
        this.f3996m = obj2;
        this.f3994k = j;
        this.f3997n = obj3;
    }
}
