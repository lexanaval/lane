package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ir8 {

    /* JADX INFO: renamed from: a */
    public final int f15078a;

    public /* synthetic */ ir8(int i) {
        this.f15078a = i;
    }

    /* JADX INFO: renamed from: a */
    public static String m5256a(int i) {
        if (i == 1) {
            return "Left";
        }
        if (i == 2) {
            return "Right";
        }
        if (i == 3) {
            return "Center";
        }
        if (i == 4) {
            return "Justify";
        }
        if (i == 5) {
            return "Start";
        }
        if (i == 6) {
            return "End";
        }
        return i == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ir8) {
            return this.f15078a == ((ir8) obj).f15078a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15078a);
    }

    public final String toString() {
        return m5256a(this.f15078a);
    }
}
