package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class am6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1072i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f1073j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ re9 f1074k;

    public /* synthetic */ am6(boolean z, re9 re9Var, byte b) {
        this.f1072i = b;
        this.f1073j = z;
        this.f1074k = re9Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f1072i;
        dc9 dc9Var = dc9.f5870a;
        lb5 lb5Var = lb5.f19503i;
        re9 re9Var = this.f1074k;
        boolean z = this.f1073j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else if (!z) {
                    k93Var.m6065c0(-678045331);
                    lq3.m6935a(du4.m2566z(), ec4.m2880a((dl8) bk8.f2852a0.getValue(), new Object[]{re9Var.f30383a}, k93Var), ob8.m7970n(lb5Var, 24.0f), bc1.f2451e, k93Var, 3456, 0);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-678047905);
                    pw8.m8565b("…", null, tb1.f33635b, qu4.m8959o(22), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24582, 0, 262122);
                    k93Var.m6090p(false);
                }
                break;
            default:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else if (!z) {
                    k93Var2.m6065c0(-14332526);
                    lq3.m6935a(du4.m2566z(), ec4.m2880a((dl8) cj8.f4474i.getValue(), new Object[]{re9Var.f30383a}, k93Var2), ob8.m7970n(lb5Var, 24.0f), bc1.f2451e, k93Var2, 3456, 0);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(-14335098);
                    pw8.m8565b("…", null, tb1.f33635b, qu4.m8959o(22), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24582, 0, 262122);
                    k93Var2.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
