package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b51 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2088i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ mw5 f2089j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ j05 f2090k;

    public /* synthetic */ b51(mw5 mw5Var, j05 j05Var, byte b) {
        this.f2088i = b;
        this.f2089j = mw5Var;
        this.f2090k = j05Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2088i;
        dc9 dc9Var = dc9.f5870a;
        j05 j05Var = this.f2090k;
        mw5 mw5Var = this.f2089j;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                mw5Var.m7345c(j05Var, iIntValue, iIntValue2);
                break;
            default:
                mw5Var.m7345c(j05Var, iIntValue, iIntValue2);
                break;
        }
        return dc9Var;
    }
}
