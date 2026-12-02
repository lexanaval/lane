package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class at5 implements yj5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ gy5 f1637i;

    public at5(gy5 gy5Var) {
        this.f1637i = gy5Var;
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: I */
    public final long mo589I(long j, int i, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
        gy5 gy5Var = this.f1637i;
        if (fIntBitsToFloat > 0.0f) {
            gy5Var.m4325i(0.0f);
        } else {
            gy5Var.m4325i(gy5Var.m4324h() - Float.intBitsToFloat((int) (j & 4294967295L)));
        }
        if (gy5Var.m4324h() >= 0.0f) {
            return 0L;
        }
        gy5Var.m4325i(0.0f);
        return 0L;
    }
}
