package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yq7 {

    /* JADX INFO: renamed from: a */
    public final String f42250a;

    /* JADX INFO: renamed from: b */
    public final boolean f42251b;

    public yq7(String str, boolean z) {
        this.f42250a = str;
        this.f42251b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yq7)) {
            return false;
        }
        yq7 yq7Var = (yq7) obj;
        return this.f42250a.equals(yq7Var.f42250a) && this.f42251b == yq7Var.f42251b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f42251b) + (this.f42250a.hashCode() * 31);
    }

    public final String toString() {
        return "RetiringPlaybackState(trackId=" + this.f42250a + ", isPlaying=" + this.f42251b + ")";
    }
}
