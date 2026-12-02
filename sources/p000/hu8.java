package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hu8 implements iu8 {

    /* JADX INFO: renamed from: i */
    public final int f13359i;

    public hu8(int i, int i2) {
        i = (i2 & 2) != 0 ? Integer.MAX_VALUE : i;
        this.f13359i = i;
        if (1 <= i) {
            return;
        }
        vy3.m11157a("Expected 1 ≤ minHeightInLines ≤ maxHeightInLines, were 1, " + i);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && hu8.class == obj.getClass() && this.f13359i == ((hu8) obj).f13359i;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + this.f13359i;
    }

    public final String toString() {
        return tc5.m10168k(this.f13359i, "MultiLine(minHeightInLines=1, maxHeightInLines=", ")");
    }
}
