package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class az2 {

    /* JADX INFO: renamed from: a */
    public final byte f1869a;

    /* JADX INFO: renamed from: a */
    public static String m709a(int i) {
        if (i == 1) {
            return "Next";
        }
        if (i == 2) {
            return "Previous";
        }
        if (i == 3) {
            return "Left";
        }
        if (i == 4) {
            return "Right";
        }
        if (i == 5) {
            return "Up";
        }
        if (i == 6) {
            return "Down";
        }
        if (i == 7) {
            return "Enter";
        }
        return i == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof az2) {
            return this.f1869a == ((az2) obj).f1869a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1869a);
    }

    public final String toString() {
        return m709a(this.f1869a);
    }
}
