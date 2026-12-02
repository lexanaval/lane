package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m13 implements l13 {

    /* JADX INFO: renamed from: a */
    public final float f20669a;

    public m13(float f) {
        this.f20669a = f;
    }

    @Override // p000.l13
    /* JADX INFO: renamed from: a */
    public final float mo6444a() {
        return this.f20669a;
    }

    @Override // p000.l13
    /* JADX INFO: renamed from: b */
    public final String mo6445b() {
        return "ital";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m13) && this.f20669a == ((m13) obj).f20669a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20669a) + 100522026;
    }

    public final String toString() {
        return ov6.m8184l(this.f20669a, "FontVariation.Setting(axisName='ital', value=", ")");
    }
}
