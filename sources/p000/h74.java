package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h74 extends nb5 {
    @Override // p000.nb5
    /* JADX INFO: renamed from: f1 */
    public final void mo3f1() {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S = C0823w5.m11356S(this);
        viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S.f19858Q0++;
        viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S.getView().setKeepScreenOn(viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S.f19858Q0 > 0);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: g1 */
    public final void mo4g1() {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S = C0823w5.m11356S(this);
        viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S.f19858Q0--;
        viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S.getView().setKeepScreenOn(viewTreeObserverOnGlobalLayoutListenerC0429ljM11356S.f19858Q0 > 0);
    }
}
