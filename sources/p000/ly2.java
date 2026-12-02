package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ly2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ int f20541m;

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ly2) mo6u((nn1) obj2, Integer.valueOf(((Number) obj).intValue()))).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        ly2 ly2Var = new ly2(2, nn1Var);
        ly2Var.f20541m = ((Number) obj).intValue();
        return ly2Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        int i = this.f20541m;
        yy4.m12769w(obj);
        return Boolean.valueOf(i > 0);
    }
}
