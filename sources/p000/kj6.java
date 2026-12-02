package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kj6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17998i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f17999j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f18000k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f18001l;

    public /* synthetic */ kj6(long j, String str, boolean z) {
        this.f18000k = j;
        this.f17999j = z;
        this.f18001l = str;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f17998i;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f18001l;
        long j = this.f18000k;
        boolean z = this.f17999j;
        switch (b) {
            case 0:
                String str = (String) obj4;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    pw8.m8565b(str, ni0.m7530Q(lb5.f19503i, 12.0f, 16.0f), bc1.m1005c(z ? 1.0f : 0.45f, j), qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 2, 0, null, null, k93Var, 24624, 24624, 243560);
                }
                break;
            default:
                hc7 hc7Var = (hc7) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    yb4.m12575e(Boolean.valueOf(z), null, qu4.m8970z(pc5.f27111k, k93Var2), null, e72.m2831y(-2064098104, new C0012ab(j, hc7Var, (byte) 4), k93Var2), k93Var2, 24576, 10);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ kj6(boolean z, long j, hc7 hc7Var) {
        this.f17999j = z;
        this.f18000k = j;
        this.f18001l = hc7Var;
    }
}
