package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jo4 {

    /* JADX INFO: renamed from: a */
    public final int f16513a;

    public final boolean equals(Object obj) {
        if (obj instanceof jo4) {
            return this.f16513a == ((jo4) obj).f16513a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16513a);
    }

    public final String toString() {
        int i = this.f16513a;
        if (i == 0) {
            return "LineHeightStyle.Mode.Fixed";
        }
        if (i == 1) {
            return "LineHeightStyle.Mode.Minimum";
        }
        return i == 2 ? "LineHeightStyle.Mode.Tight" : "Invalid";
    }
}
