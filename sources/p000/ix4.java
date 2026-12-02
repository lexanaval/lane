package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ix4 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15339i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f15340j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f15341k;

    public /* synthetic */ ix4(ef5 ef5Var, ef5 ef5Var2, byte b) {
        this.f15339i = b;
        this.f15340j = ef5Var;
        this.f15341k = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15339i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        ef5 ef5Var = this.f15341k;
        ef5 ef5Var2 = this.f15340j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    Object objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new dw3(ef5Var2, ef5Var, (byte) 6);
                        k93Var.m6083l0(objM6051Q);
                    }
                    o99.m7873s((w73) objM6051Q, null, false, null, null, null, ds7.f6622d, k93Var, 805306374, 510);
                }
                break;
            default:
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    boolean z = !((rq6) ef5Var.getValue()).f31012e;
                    boolean zM6070f = k93Var2.m6070f(ef5Var2);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q2 == c0769up) {
                        objM6051Q2 = new pp6(ef5Var2, (byte) 6);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    o99.m7873s((w73) objM6051Q2, null, z, null, null, null, kg3.f17837n, k93Var2, 805306368, 506);
                }
                break;
        }
        return dc9Var;
    }
}
