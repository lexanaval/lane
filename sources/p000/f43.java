package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f43 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8795i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ bh1 f8796j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f8797k;

    public /* synthetic */ f43(bh1 bh1Var, boolean z, byte b) {
        this.f8795i = b;
        this.f8796j = bh1Var;
        this.f8797k = z;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f8795i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f8797k;
        bh1 bh1Var = this.f8796j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    bh1Var.mo25g(Boolean.valueOf(z), k93Var, 0);
                }
                break;
            default:
                wz0 wz0Var = (wz0) obj;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= k93Var2.m6070f(wz0Var) ? 4 : 2;
                }
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    k93Var2.m6056W();
                } else {
                    lb5 lb5Var = lb5.f19503i;
                    bh1Var.mo25g(z ? ob8.m7960d(lb5Var, 1.0f) : ob8.m7970n(lb5Var, ((gb2) C0860x5.m11839H(new gb2(wz0Var.m11729d()), new gb2(wz0Var.m11728c()))).f10801i), k93Var2, 0);
                }
                break;
        }
        return dc9Var;
    }
}
