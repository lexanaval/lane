package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ur0 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36043i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f36044j;

    public /* synthetic */ ur0(int i, byte b) {
        this.f36043i = b;
        this.f36044j = i;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f36043i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f36044j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    pw8.m8565b(jd4.m5642c(i, mc4.f21728j0, mc4.f21743k0, mc4.f21759l0, Integer.valueOf(i)), ni0.m7533T(lb5.f19503i, 0.0f, 24.0f, 0.0f, 12.0f, 5), xr0.f40799b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 25008, 48, 259944);
                }
                break;
            default:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    String strM2880a = ec4.m2880a((dl8) ok8.f25800q0.getValue(), new Object[]{Integer.valueOf(i)}, k93Var2);
                    ob5 ob5VarM7531R = ni0.m7531R(lb5.f19503i, 20.0f, 0.0f, 2);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new lk6((byte) 27);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    pw8.m8565b(strM2880a, e38.m2744b(ob5VarM7531R, false, (y73) objM6051Q), bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var2, 24960, 24960, 241512);
                }
                break;
        }
        return dc9Var;
    }
}
