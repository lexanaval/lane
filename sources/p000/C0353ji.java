package p000;

/* JADX INFO: renamed from: ji */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0353ji implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f16255i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f16256j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f16257k;

    public /* synthetic */ C0353ji(Object obj, float f, byte b) {
        this.f16255i = b;
        this.f16257k = obj;
        this.f16256j = f;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f16255i;
        float f = this.f16256j;
        Object obj = this.f16257k;
        switch (b) {
            case 0:
                double d = 1.0d - ((double) f);
                ((ChoreographerFrameCallbackC0539oi) obj).f25431s.m8149e((-12.0d) * d, d * 8.0d);
                return dc9.f5870a;
            default:
                float fM7751j = nv4.m7751j(((Number) ((y73) obj).mo37c(Float.valueOf(f))).floatValue(), 0.0f, 1.0f);
                return Float.valueOf((3.0f - (fM7751j * 2.0f)) * fM7751j * fM7751j);
        }
    }
}
