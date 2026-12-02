package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class up5 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35976i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ iq5 f35977j;

    public /* synthetic */ up5(iq5 iq5Var, byte b) {
        this.f35976i = b;
        this.f35977j = iq5Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String strM2880a;
        String strM2880a2;
        byte b = this.f35976i;
        dc9 dc9Var = dc9.f5870a;
        iq5 iq5Var = this.f35977j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    if (nl8.m7654p0(iq5Var.f15030e)) {
                        k93Var.m6065c0(-1680675715);
                        int iOrdinal = iq5Var.f15031f.ordinal();
                        if (iOrdinal == 0) {
                            k93Var.m6065c0(-1439686588);
                            strM2880a = ec4.m2880a((dl8) gk8.f11342C0.getValue(), new Object[0], k93Var);
                            k93Var.m6090p(false);
                        } else if (iOrdinal == 1) {
                            k93Var.m6065c0(-1439683001);
                            strM2880a = ec4.m2880a((dl8) gk8.f11435z0.getValue(), new Object[0], k93Var);
                            k93Var.m6090p(false);
                        } else {
                            if (iOrdinal != 2) {
                                throw tc5.m10163f(-1439688667, k93Var, false);
                            }
                            k93Var.m6065c0(-1439679420);
                            strM2880a = ec4.m2880a((dl8) gk8.f11431x0.getValue(), new Object[0], k93Var);
                            k93Var.m6090p(false);
                        }
                    } else {
                        k93Var.m6065c0(-1439690506);
                        strM2880a = ec4.m2880a((dl8) gk8.f11372R0.getValue(), new Object[0], k93Var);
                    }
                    k93Var.m6090p(false);
                    String str = strM2880a;
                    if (nl8.m7654p0(iq5Var.f15030e)) {
                        k93Var.m6065c0(-1439674356);
                        strM2880a2 = ec4.m2880a((dl8) tj8.f34136g0.getValue(), new Object[0], k93Var);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-1680165456);
                        k93Var.m6090p(false);
                        strM2880a2 = null;
                    }
                    cq5.m2054b(str, strM2880a2, null, k93Var, 0, 4);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            default:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    lq3.m6935a(s85.m9671r(), ec4.m2880a((dl8) tk8.f34230E.getValue(), new Object[0], k93Var2), ob8.m7970n(lb5.f19503i, 24.0f), iq5Var.m5238b() == es6.f8336k ? cq5.f4951c : bc1.f2451e, k93Var2, 384, 0);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
        }
    }
}
