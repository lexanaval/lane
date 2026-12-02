package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class we5 {

    /* JADX INFO: renamed from: a */
    public float f38613a = 0.0f;

    /* JADX INFO: renamed from: b */
    public float f38614b = 0.0f;

    /* JADX INFO: renamed from: c */
    public float f38615c = 0.0f;

    /* JADX INFO: renamed from: d */
    public float f38616d = 0.0f;

    /* JADX INFO: renamed from: a */
    public final void m11490a(float f, float f2, float f3, float f4) {
        this.f38613a = Math.max(f, this.f38613a);
        this.f38614b = Math.max(f2, this.f38614b);
        this.f38615c = Math.min(f3, this.f38615c);
        this.f38616d = Math.min(f4, this.f38616d);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11491b() {
        return (this.f38613a >= this.f38615c) | (this.f38614b >= this.f38616d);
    }

    /* JADX INFO: renamed from: c */
    public final void m11492c(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        this.f38613a += fIntBitsToFloat;
        this.f38614b += fIntBitsToFloat2;
        this.f38615c += fIntBitsToFloat;
        this.f38616d += fIntBitsToFloat2;
    }

    public final String toString() {
        String strM7563n0 = ni0.m7563n0(this.f38613a);
        String strM7563n1 = ni0.m7563n0(this.f38614b);
        return ml1.m7225m(ml1.m7228p("MutableRect(", strM7563n0, ", ", strM7563n1, ", "), ni0.m7563n0(this.f38615c), ", ", ni0.m7563n0(this.f38616d), ")");
    }
}
