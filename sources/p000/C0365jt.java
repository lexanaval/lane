package p000;

/* JADX INFO: renamed from: jt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0365jt extends AbstractC0476mt {

    /* JADX INFO: renamed from: a */
    public float f16753a;

    /* JADX INFO: renamed from: b */
    public float f16754b;

    public C0365jt(float f, float f2) {
        this.f16753a = f;
        this.f16754b = f2;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: a */
    public final float mo4703a(int i) {
        if (i == 0) {
            return this.f16753a;
        }
        if (i != 1) {
            return 0.0f;
        }
        return this.f16754b;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: b */
    public final int mo5842b() {
        return 2;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: c */
    public final AbstractC0476mt mo5843c() {
        return new C0365jt(0.0f, 0.0f);
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: d */
    public final void mo4704d() {
        this.f16753a = 0.0f;
        this.f16754b = 0.0f;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: e */
    public final void mo4705e(int i, float f) {
        if (i == 0) {
            this.f16753a = f;
        } else {
            if (i != 1) {
                return;
            }
            this.f16754b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0365jt)) {
            return false;
        }
        C0365jt c0365jt = (C0365jt) obj;
        return c0365jt.f16753a == this.f16753a && c0365jt.f16754b == this.f16754b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f16754b) + (Float.hashCode(this.f16753a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f16753a + ", v2 = " + this.f16754b;
    }
}
