package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d11 extends pn1 {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f5338l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ f11 f5339m;

    /* JADX INFO: renamed from: n */
    public int f5340n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d11(f11 f11Var, pn1 pn1Var) {
        super(pn1Var);
        this.f5339m = f11Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        this.f5338l = obj;
        this.f5340n |= Integer.MIN_VALUE;
        Object objM3233F = f11.m3233F(this.f5339m, this);
        return objM3233F == ap1.f1423i ? objM3233F : new g81(objM3233F);
    }
}
