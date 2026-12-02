package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zh2 extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ boolean f43383m;

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        zh2 zh2Var = new zh2(4, (nn1) obj4);
        zh2Var.f43383m = zBooleanValue;
        return zh2Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f43383m;
        yy4.m12769w(obj);
        return Boolean.valueOf(z);
    }
}
