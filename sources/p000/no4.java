package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class no4 implements g13 {

    /* JADX INFO: renamed from: a */
    public final float f24147a;

    public no4(float f) {
        this.f24147a = f;
    }

    @Override // p000.g13
    /* JADX INFO: renamed from: a */
    public final float mo3897a(float f) {
        return f / this.f24147a;
    }

    @Override // p000.g13
    /* JADX INFO: renamed from: b */
    public final float mo3898b(float f) {
        return f * this.f24147a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof no4) && Float.compare(this.f24147a, ((no4) obj).f24147a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24147a);
    }

    public final String toString() {
        return ov6.m8184l(this.f24147a, "LinearFontScaleConverter(fontScale=", ")");
    }
}
