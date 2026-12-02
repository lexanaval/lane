package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vt6 {

    /* JADX INFO: renamed from: a */
    public final byte f37559a;

    /* JADX INFO: renamed from: a */
    public static String m11106a(int i) {
        if (i == 1) {
            return "Touch";
        }
        if (i == 2) {
            return "Mouse";
        }
        if (i != 3) {
            return i != 4 ? "Unknown" : "Eraser";
        }
        return "Stylus";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vt6) {
            return this.f37559a == ((vt6) obj).f37559a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f37559a);
    }

    public final String toString() {
        return m11106a(this.f37559a);
    }
}
