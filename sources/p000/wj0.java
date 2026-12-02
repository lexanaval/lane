package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wj0 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38830i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f38831j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f38832k;

    public /* synthetic */ wj0(String str, String str2, byte b) {
        this.f38830i = b;
        this.f38831j = str;
        this.f38832k = str2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        k93 k93Var;
        byte b = this.f38830i;
        dc9 dc9Var = dc9.f5870a;
        dc4 dc4Var = te4.f33812a0;
        lb5 lb5Var = lb5.f19503i;
        String str = this.f38831j;
        switch (b) {
            case 0:
                k93 k93Var2 = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((wy2) obj).getClass();
                if (!k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    String strM2880a = ec4.m2880a((dl8) kk8.f18146K.getValue(), new Object[0], k93Var2);
                    long j = yj0.f41957a;
                    pw8.m8565b(strM2880a, null, j, qu4.m8959o(10), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259946);
                    k93 k93Var3 = k93Var2;
                    ob5 ob5VarM2477S = ds7.m2477S(C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 16.0f), ot7.f26218a), jo7.m5801h(4280690214L), e65.f7205r), "badge_award_owner_avatar");
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l = k93Var3.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM2477S);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var3, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var3);
                    tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P);
                    String str2 = this.f38832k;
                    uz0 uz0Var = uz0.f36301a;
                    if (str2 == null || nl8.m7654p0(str2)) {
                        k93Var3.m6065c0(-1080735603);
                        lq3.m6935a(kf2.m6237q(), null, uz0Var.mo10593a(lb5Var), j, k93Var3, 3120, 0);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(-1081001118);
                        l14.m6457d(str2, null, uz0Var.mo10593a(lb5Var), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var3, 12582960, 0, 8056);
                        k93Var3 = k93Var3;
                        k93Var3.m6090p(false);
                    }
                    k93Var3.m6090p(true);
                    if (nl8.m7654p0(str)) {
                        str = null;
                    }
                    String strConcat = str != null ? "@".concat(nl8.m7661w0(str, "@")) : null;
                    if (strConcat == null) {
                        k93Var3.m6065c0(-646491434);
                        strConcat = ec4.m2880a((dl8) gj8.f11297w0.getValue(), new Object[0], k93Var3);
                    } else {
                        k93Var3.m6065c0(-646494658);
                    }
                    k93Var3.m6090p(false);
                    pw8.m8565b(strConcat, null, bc1.f2451e, qu4.m8959o(10), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259946);
                }
                break;
            default:
                m83 m83Var = (m83) obj;
                k93 k93Var4 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                m83Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var4.m6074h(m83Var) ? 4 : 2;
                }
                int i = iIntValue2;
                if (!k93Var4.m6053T(i & 1, (i & 19) != 18)) {
                    k93Var4.m6056W();
                } else {
                    ob5 ob5VarM7531R = ni0.m7531R(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 64.0f, 0.0f, 2), 24.0f, 0.0f, 2);
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10108m, false);
                    int iHashCode2 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l2 = k93Var4.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var4, s15VarM9036c2);
                    tt4.m10372G(fv7.f10074E, k93Var4, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var4, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var4);
                    tt4.m10372G(fv7.f10073D, k93Var4, ob5VarM11941P2);
                    if (str.length() == 0) {
                        k93Var4.m6065c0(307437501);
                        pw8.m8565b(this.f38832k, null, nv3.f24433a, qu4.m8959o(14), null, null, cp4.m1997D(k93Var4), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var4, 24576, 24576, 245610);
                        k93Var = k93Var4;
                        k93Var.m6090p(false);
                    } else {
                        k93Var = k93Var4;
                        k93Var.m6065c0(307552821);
                        k93Var.m6090p(false);
                    }
                    ml1.m7231s(i & 14, m83Var, k93Var, true);
                }
                break;
        }
        return dc9Var;
    }
}
