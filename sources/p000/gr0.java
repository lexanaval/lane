package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gr0 implements fx2, v83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11661i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ChoreographerFrameCallbackC0539oi f11662j;

    public /* synthetic */ gr0(ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi, byte b) {
        this.f11661i = b;
        this.f11662j = choreographerFrameCallbackC0539oi;
    }

    @Override // p000.v83
    /* JADX INFO: renamed from: a */
    public final i83 mo2293a() {
        switch (this.f11661i) {
            case 0:
                return new C0567p9(2, this.f11662j, ChoreographerFrameCallbackC0539oi.class, "setFullscreenFramingProgress", "setFullscreenFramingProgress(F)V", 4);
            case 1:
                return new C0567p9(2, this.f11662j, ChoreographerFrameCallbackC0539oi.class, "setRevealProgress", "setRevealProgress(F)V", 4);
            default:
                return new C0567p9(2, this.f11662j, ChoreographerFrameCallbackC0539oi.class, "setPresentationAlpha", "setPresentationAlpha(F)V", 4);
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f11661i) {
            case 0:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
            case 1:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
            default:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
        }
    }

    public final int hashCode() {
        switch (this.f11661i) {
            case 0:
                break;
            case 1:
                break;
        }
        return mo2293a().hashCode();
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f11661i;
        dc9 dc9Var = dc9.f5870a;
        ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = this.f11662j;
        switch (b) {
            case 0:
                choreographerFrameCallbackC0539oi.m8025k(((Number) obj).floatValue());
                break;
            case 1:
                choreographerFrameCallbackC0539oi.m8029o(((Number) obj).floatValue());
                break;
            default:
                choreographerFrameCallbackC0539oi.m8027m(((Number) obj).floatValue());
                break;
        }
        return dc9Var;
    }
}
