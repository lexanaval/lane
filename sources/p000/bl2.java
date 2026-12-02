package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bl2 extends zo8 implements q83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ boolean f2908m;

    public bl2(nn1 nn1Var) {
        super(6, nn1Var);
    }

    @Override // p000.q83
    /* JADX INFO: renamed from: s */
    public final Object mo1172s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        ((Boolean) obj2).getClass();
        ((Number) obj3).longValue();
        ((Number) obj4).longValue();
        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
        bl2 bl2Var = new bl2((nn1) serializable);
        bl2Var.f2908m = zBooleanValue;
        return bl2Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f2908m;
        yy4.m12769w(obj);
        return Boolean.valueOf(z);
    }
}
