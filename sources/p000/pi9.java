package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pi9 {

    /* JADX INFO: renamed from: a */
    public final ww2 f27355a;

    /* JADX INFO: renamed from: b */
    public AbstractC0476mt f27356b;

    /* JADX INFO: renamed from: c */
    public AbstractC0476mt f27357c;

    /* JADX INFO: renamed from: d */
    public AbstractC0476mt f27358d;

    /* JADX INFO: renamed from: e */
    public final float f27359e;

    public pi9(ww2 ww2Var) {
        this.f27355a = ww2Var;
        this.f27359e = ww2Var.mo3690b();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0476mt m8435a(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2) {
        AbstractC0476mt abstractC0476mtMo5843c = this.f27357c;
        if (abstractC0476mtMo5843c == null) {
            abstractC0476mtMo5843c = abstractC0476mt.mo5843c();
            this.f27357c = abstractC0476mtMo5843c;
        }
        int iMo5842b = abstractC0476mtMo5843c.mo5842b();
        int i = 0;
        while (true) {
            AbstractC0476mt abstractC0476mt3 = this.f27357c;
            if (i >= iMo5842b) {
                if (abstractC0476mt3 != null) {
                    return abstractC0476mt3;
                }
                z14.m12800N("velocityVector");
                throw null;
            }
            if (abstractC0476mt3 == null) {
                z14.m12800N("velocityVector");
                throw null;
            }
            abstractC0476mt.getClass();
            abstractC0476mt3.mo4705e(i, this.f27355a.mo3692e(abstractC0476mt2.mo4703a(i), j));
            i++;
        }
    }
}
