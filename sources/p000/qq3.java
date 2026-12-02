package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qq3 {

    /* JADX INFO: renamed from: a */
    public final int f29222a;

    public /* synthetic */ qq3(int i) {
        this.f29222a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qq3) {
            return this.f29222a == ((qq3) obj).f29222a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29222a);
    }

    public final String toString() {
        int i = this.f29222a;
        if (i == 0) {
            return "Argb8888";
        }
        if (i == 1) {
            return "Alpha8";
        }
        if (i == 2) {
            return "Rgb565";
        }
        if (i == 3) {
            return "F16";
        }
        return i == 4 ? "Gpu" : "Unknown";
    }
}
