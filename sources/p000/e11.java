package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e11 extends pn1 {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f7006l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ f11 f7007m;

    /* JADX INFO: renamed from: n */
    public int f7008n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e11(f11 f11Var, pn1 pn1Var) {
        super(pn1Var);
        this.f7007m = f11Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        this.f7006l = obj;
        this.f7008n |= Integer.MIN_VALUE;
        Object objM3240G = this.f7007m.m3240G(null, 0, 0L, this);
        return objM3240G == ap1.f1423i ? objM3240G : new g81(objM3240G);
    }
}
