package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t74 {

    /* JADX INFO: renamed from: a */
    public final int f33475a;

    /* JADX INFO: renamed from: a */
    public static String m10096a(int i) {
        if (i == -1) {
            return "Unspecified";
        }
        if (i == 0) {
            return "None";
        }
        if (i == 1) {
            return "Characters";
        }
        if (i == 2) {
            return "Words";
        }
        return i == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t74) {
            return this.f33475a == ((t74) obj).f33475a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33475a);
    }

    public final String toString() {
        return m10096a(this.f33475a);
    }
}
