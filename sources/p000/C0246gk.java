package p000;

/* JADX INFO: renamed from: gk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0246gk extends pn1 {

    /* JADX INFO: renamed from: l */
    public w01 f11312l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f11313m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC0283hk f11314n;

    /* JADX INFO: renamed from: o */
    public int f11315o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0246gk(ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk, pn1 pn1Var) {
        super(pn1Var);
        this.f11314n = viewOnAttachStateChangeListenerC0283hk;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        this.f11313m = obj;
        this.f11315o |= Integer.MIN_VALUE;
        return this.f11314n.m4579a(this);
    }
}
