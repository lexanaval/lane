package p000;

/* JADX INFO: renamed from: lt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0439lt extends AbstractC0476mt {

    /* JADX INFO: renamed from: a */
    public float f20349a;

    /* JADX INFO: renamed from: b */
    public float f20350b;

    /* JADX INFO: renamed from: c */
    public float f20351c;

    /* JADX INFO: renamed from: d */
    public float f20352d;

    public C0439lt(float f, float f2, float f3, float f4) {
        this.f20349a = f;
        this.f20350b = f2;
        this.f20351c = f3;
        this.f20352d = f4;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: a */
    public final float mo4703a(int i) {
        if (i == 0) {
            return this.f20349a;
        }
        if (i == 1) {
            return this.f20350b;
        }
        if (i == 2) {
            return this.f20351c;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.f20352d;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: b */
    public final int mo5842b() {
        return 4;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: c */
    public final AbstractC0476mt mo5843c() {
        return new C0439lt(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: d */
    public final void mo4704d() {
        this.f20349a = 0.0f;
        this.f20350b = 0.0f;
        this.f20351c = 0.0f;
        this.f20352d = 0.0f;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: e */
    public final void mo4705e(int i, float f) {
        if (i == 0) {
            this.f20349a = f;
            return;
        }
        if (i == 1) {
            this.f20350b = f;
        } else if (i == 2) {
            this.f20351c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.f20352d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0439lt)) {
            return false;
        }
        C0439lt c0439lt = (C0439lt) obj;
        return c0439lt.f20349a == this.f20349a && c0439lt.f20350b == this.f20350b && c0439lt.f20351c == this.f20351c && c0439lt.f20352d == this.f20352d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20352d) + ml1.m7213a(this.f20351c, ml1.m7213a(this.f20350b, Float.hashCode(this.f20349a) * 31, 31), 31);
    }

    public final String toString() {
        float f = this.f20349a;
        float f2 = this.f20350b;
        float f3 = this.f20351c;
        float f4 = this.f20352d;
        StringBuilder sbM7227o = ml1.m7227o("AnimationVector4D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbM7227o.append(f3);
        sbM7227o.append(", v4 = ");
        sbM7227o.append(f4);
        return sbM7227o.toString();
    }
}
