package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j21 {

    /* JADX INFO: renamed from: a */
    public final float f15558a;

    public j21(float f) {
        this.f15558a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j21)) {
            return false;
        }
        return gb2.m3991c(0.0f, 0.0f) && gb2.m3991c(0.0f, 0.0f) && gb2.m3991c(0.0f, 0.0f) && gb2.m3991c(this.f15558a, ((j21) obj).f15558a) && gb2.m3991c(0.0f, 0.0f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f15558a) * 31;
    }
}
