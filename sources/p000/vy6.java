package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vy6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37827i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ qz6 f37828j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ rz6 f37829k;

    public /* synthetic */ vy6(qz6 qz6Var, rz6 rz6Var, byte b) {
        this.f37827i = b;
        this.f37828j = qz6Var;
        this.f37829k = rz6Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        Integer num;
        byte b = this.f37827i;
        dc9 dc9Var = dc9.f5870a;
        lb5 lb5Var = lb5.f19503i;
        qz6 qz6Var = qz6.f29609l;
        String strM5641b = "Lifetime";
        rz6 rz6Var = this.f37829k;
        qz6 qz6Var2 = this.f37828j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((wy2) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                    return dc9Var;
                }
                int iOrdinal = qz6Var2.ordinal();
                if (iOrdinal == 0) {
                    strM5641b = jd4.m5641b(mc4.f21720i7, new Object[0]);
                } else if (iOrdinal == 1) {
                    strM5641b = jd4.m5641b(mc4.f21690g7, new Object[0]);
                } else if (iOrdinal != 2) {
                    fr2.m3615n();
                    return null;
                }
                pw8.m8565b(strM5641b, null, qz6Var2 == qz6Var ? zy6.f44100b : bc1.f2451e, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 1597440, 48, 259882);
                num = rz6Var != null ? rz6Var.f31357f : null;
                if (num == null) {
                    k93Var.m6065c0(605145877);
                    k93Var.m6090p(false);
                    return dc9Var;
                }
                k93Var.m6065c0(605145878);
                pw8.m8565b(tc5.m10168k(num.intValue(), "-", "%"), ni0.m7530Q(C0863x8.m11969p(lb5Var, bc1.m1005c(0.08f, bc1.f2451e), ot7.f26218a), 5.0f, 3.0f), zy6.f44099a, qu4.m8959o(9), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(13), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                k93Var.m6090p(false);
                return dc9Var;
            default:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((wy2) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                    return dc9Var;
                }
                int iOrdinal2 = qz6Var2.ordinal();
                if (iOrdinal2 == 0) {
                    strM5641b = jd4.m5641b(mc4.f21720i7, new Object[0]);
                } else if (iOrdinal2 == 1) {
                    strM5641b = jd4.m5641b(mc4.f21690g7, new Object[0]);
                } else if (iOrdinal2 != 2) {
                    fr2.m3615n();
                    return null;
                }
                pw8.m8565b(strM5641b, null, qz6Var2 == qz6Var ? vz6.f37852c : bc1.f2451e, qu4.m8959o(14), null, p13.f26602n, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var2, 1597440, 48, 259882);
                num = rz6Var != null ? rz6Var.f31357f : null;
                if (num == null) {
                    k93Var2.m6065c0(1008733098);
                    k93Var2.m6090p(false);
                    return dc9Var;
                }
                k93Var2.m6065c0(1008733099);
                pw8.m8565b(tc5.m10168k(num.intValue(), "-", "%"), ni0.m7530Q(C0863x8.m11969p(lb5Var, bc1.m1005c(0.08f, bc1.f2451e), ot7.f26218a), 5.0f, 3.0f), vz6.f37850a, qu4.m8958n(9.5d), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(13), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                k93Var2.m6090p(false);
                return dc9Var;
        }
    }
}
