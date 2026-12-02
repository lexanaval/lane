package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t24 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33268i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f33269j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f33270k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f33271l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f33272m;

    public /* synthetic */ t24(String str, w73 w73Var, boolean z, boolean z2) {
        this.f33271l = str;
        this.f33272m = w73Var;
        this.f33269j = z;
        this.f33270k = z2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f33268i;
        dc9 dc9Var = dc9.f5870a;
        lb5 lb5Var = lb5.f19503i;
        boolean z = this.f33270k;
        Object obj4 = this.f33272m;
        Object obj5 = this.f33271l;
        switch (b) {
            case 0:
                re9 re9Var = (re9) obj5;
                z24 z24Var = (z24) obj4;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else if (this.f33269j) {
                    k93Var.m6065c0(-465116215);
                    lq3.m6935a(hz0.m4781o0(), ec4.m2880a((dl8) bk8.f2854b0.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 22.0f), jo7.m5801h(4288539530L), k93Var, 3456, 0);
                    k93Var.m6090p(false);
                } else if (!z) {
                    k93Var.m6065c0(-465108671);
                    lq3.m6935a(a25.m57k(), ec4.m2880a((dl8) bk8.f2856c0.getValue(), new Object[]{re9Var.f30383a}, k93Var), ob8.m7970n(lb5Var, 24.0f), bc1.m1005c(z24Var.m12868a(re9Var.f30389g) ? 1.0f : 0.4f, bc1.f2451e), k93Var, 384, 0);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-465111289);
                    pw8.m8565b("…", null, tb1.f33635b, qu4.m8959o(22), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24582, 0, 262122);
                    k93Var.m6090p(false);
                }
                break;
            default:
                String str = (String) obj5;
                w73 w73Var = (w73) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(lb5Var, 1.0f), bc1.m1005c(0.1f, bc1.f2451e), e65.f7205r);
                    boolean zM6070f = k93Var2.m6070f(str);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new li4(str, (byte) 29);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    qp4.m8843b(w73Var, e38.m2744b(ob5VarM11969p, false, (y73) objM6051Q), this.f33269j, null, null, e72.m2831y(-127135419, new eb3((byte) 8, z), k93Var2), k93Var2, 196608, 24);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ t24(boolean z, boolean z2, re9 re9Var, z24 z24Var) {
        this.f33269j = z;
        this.f33270k = z2;
        this.f33271l = re9Var;
        this.f33272m = z24Var;
    }
}
