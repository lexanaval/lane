package p000;

/* JADX INFO: renamed from: s8 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0678s8 extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ String f31764m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ long f31765n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ t07 f31766o;

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj2).longValue();
        C0678s8 c0678s8 = new C0678s8(4, (nn1) obj4);
        c0678s8.f31764m = (String) obj;
        c0678s8.f31765n = jLongValue;
        c0678s8.f31766o = (t07) obj3;
        return c0678s8.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f31764m;
        long j = this.f31765n;
        t07 t07Var = this.f31766o;
        yy4.m12769w(obj);
        return new d99(str, new Long(j), t07Var);
    }
}
