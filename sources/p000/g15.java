package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g15 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10344i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ fa9 f10345j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bh1 f10346k;

    public /* synthetic */ g15(fa9 fa9Var, bh1 bh1Var, byte b) {
        this.f10344i = b;
        this.f10345j = fa9Var;
        this.f10346k = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10344i;
        dc9 dc9Var = dc9.f5870a;
        bh1 bh1Var = this.f10346k;
        fa9 fa9Var = this.f10345j;
        k93 k93Var = (k93) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    vu6.m11108a(e72.m2831y(-241536773, new g15(fa9Var, bh1Var, (byte) 1), k93Var), k93Var, 6);
                }
                break;
            default:
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    pw8.m8564a(fa9Var.f9104j, bh1Var, k93Var, 0);
                }
                break;
        }
        return dc9Var;
    }
}
