package p000;

/* JADX INFO: renamed from: kt */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0402kt extends AbstractC0476mt {

    /* JADX INFO: renamed from: a */
    public float f18553a;

    /* JADX INFO: renamed from: b */
    public float f18554b;

    /* JADX INFO: renamed from: c */
    public float f18555c;

    public C0402kt(float f, float f2, float f3) {
        this.f18553a = f;
        this.f18554b = f2;
        this.f18555c = f3;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: a */
    public final float mo4703a(int i) {
        if (i == 0) {
            return this.f18553a;
        }
        if (i == 1) {
            return this.f18554b;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.f18555c;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: b */
    public final int mo5842b() {
        return 3;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: c */
    public final AbstractC0476mt mo5843c() {
        return new C0402kt(0.0f, 0.0f, 0.0f);
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: d */
    public final void mo4704d() {
        this.f18553a = 0.0f;
        this.f18554b = 0.0f;
        this.f18555c = 0.0f;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: e */
    public final void mo4705e(int i, float f) {
        if (i == 0) {
            this.f18553a = f;
        } else if (i == 1) {
            this.f18554b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.f18555c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0402kt)) {
            return false;
        }
        C0402kt c0402kt = (C0402kt) obj;
        return c0402kt.f18553a == this.f18553a && c0402kt.f18554b == this.f18554b && c0402kt.f18555c == this.f18555c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f18555c) + ml1.m7213a(this.f18554b, Float.hashCode(this.f18553a) * 31, 31);
    }

    public final String toString() {
        float f = this.f18553a;
        float f2 = this.f18554b;
        float f3 = this.f18555c;
        StringBuilder sbM7227o = ml1.m7227o("AnimationVector3D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        sbM7227o.append(f3);
        return sbM7227o.toString();
    }
}
