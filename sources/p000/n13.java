package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n13 implements l13 {

    /* JADX INFO: renamed from: a */
    public final int f23107a;

    public n13(int i) {
        this.f23107a = i;
    }

    @Override // p000.l13
    /* JADX INFO: renamed from: a */
    public final float mo6444a() {
        return this.f23107a;
    }

    @Override // p000.l13
    /* JADX INFO: renamed from: b */
    public final String mo6445b() {
        return "wght";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n13) && this.f23107a == ((n13) obj).f23107a;
    }

    public final int hashCode() {
        return 113071012 + this.f23107a;
    }

    public final String toString() {
        return tc5.m10168k(this.f23107a, "FontVariation.Setting(axisName='wght', value=", ")");
    }
}
