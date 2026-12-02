package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f40 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8789i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f8790j;

    public /* synthetic */ f40(ef5 ef5Var, byte b) {
        this.f8789i = b;
        this.f8790j = ef5Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String strM2880a;
        String strM2880a2;
        byte b = this.f8789i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f8790j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    if (nl8.m7654p0((String) ef5Var.getValue())) {
                        k93Var.m6065c0(-1342834208);
                        strM2880a = ec4.m2880a((dl8) gk8.f11370Q0.getValue(), new Object[0], k93Var);
                    } else {
                        k93Var.m6065c0(-1342832549);
                        strM2880a = ec4.m2880a((dl8) gk8.f11372R0.getValue(), new Object[0], k93Var);
                    }
                    k93Var.m6090p(false);
                    pw8.m8565b(strM2880a, null, t40.f33327b, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                }
                break;
            case 1:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((du7) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    if (((rq6) ef5Var.getValue()).f31012e) {
                        k93Var2.m6065c0(2016856768);
                        strM2880a2 = ec4.m2880a((dl8) tj8.f34111S.getValue(), new Object[0], k93Var2);
                    } else {
                        k93Var2.m6065c0(2016858206);
                        strM2880a2 = ec4.m2880a((dl8) tj8.f34103O.getValue(), new Object[0], k93Var2);
                    }
                    k93Var2.m6090p(false);
                    pw8.m8565b(strM2880a2, null, jo7.m5801h(4294091426L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 384, 0, 262138);
                }
                break;
            default:
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    k93Var3.m6056W();
                } else {
                    String strM2880a3 = ec4.m2880a((dl8) cj8.f4421F.getValue(), new Object[0], k93Var3);
                    boolean z = ((String) ef5Var.getValue()) == null;
                    boolean zM6070f = k93Var3.m6070f(ef5Var);
                    Object objM6051Q = k93Var3.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new in8(ef5Var, (byte) 11);
                        k93Var3.m6083l0(objM6051Q);
                    }
                    le9.m6786a(strM2880a3, z, (w73) objM6051Q, k93Var3, 0);
                }
                break;
        }
        return dc9Var;
    }
}
