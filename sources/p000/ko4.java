package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ko4 {

    /* JADX INFO: renamed from: a */
    public final int f18372a;

    public final boolean equals(Object obj) {
        if (obj instanceof ko4) {
            return this.f18372a == ((ko4) obj).f18372a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18372a);
    }

    public final String toString() {
        int i = this.f18372a;
        if (i == 1) {
            return "LineHeightStyle.Trim.FirstLineTop";
        }
        if (i == 16) {
            return "LineHeightStyle.Trim.LastLineBottom";
        }
        if (i == 17) {
            return "LineHeightStyle.Trim.Both";
        }
        return i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
    }
}
