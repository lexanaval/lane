package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zv3 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ boolean f43970m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ boolean f43971n;

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        zv3 zv3Var = new zv3(3, (nn1) obj3);
        zv3Var.f43970m = zBooleanValue;
        zv3Var.f43971n = zBooleanValue2;
        return zv3Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f43970m;
        boolean z2 = this.f43971n;
        yy4.m12769w(obj);
        return Boolean.valueOf(z && z2);
    }
}
