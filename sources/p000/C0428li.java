package p000;

/* JADX INFO: renamed from: li */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0428li implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19778i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ChoreographerFrameCallbackC0539oi f19779j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f19780k;

    public /* synthetic */ C0428li(ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi, boolean z, byte b) {
        this.f19778i = b;
        this.f19779j = choreographerFrameCallbackC0539oi;
        this.f19780k = z;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f19778i) {
            case 0:
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = this.f19779j;
                choreographerFrameCallbackC0539oi.f25434v.m2302E(this.f19780k && choreographerFrameCallbackC0539oi.f25419Q > 0.0f && choreographerFrameCallbackC0539oi.f25435w != null);
                break;
            default:
                this.f19779j.f25431s.f26256d = this.f19780k;
                break;
        }
        return dc9.f5870a;
    }
}
