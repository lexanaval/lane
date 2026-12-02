package p000;

/* JADX INFO: renamed from: kj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0392kj extends pn1 {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f17952l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0429lj f17953m;

    /* JADX INFO: renamed from: n */
    public int f17954n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0392kj(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, pn1 pn1Var) {
        super(pn1Var);
        this.f17953m = viewTreeObserverOnGlobalLayoutListenerC0429lj;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        this.f17952l = obj;
        this.f17954n |= Integer.MIN_VALUE;
        this.f17953m.m6845N(null, this);
        return ap1.f1423i;
    }
}
