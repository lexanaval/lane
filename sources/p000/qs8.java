package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qs8 {

    /* JADX INFO: renamed from: a */
    public final int f29304a;

    /* JADX INFO: renamed from: a */
    public static String m8928a(int i) {
        if (i == 1) {
            return "Ltr";
        }
        if (i == 2) {
            return "Rtl";
        }
        if (i == 3) {
            return "Content";
        }
        if (i == 4) {
            return "ContentOrLtr";
        }
        if (i == 5) {
            return "ContentOrRtl";
        }
        return i == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qs8) {
            return this.f29304a == ((qs8) obj).f29304a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29304a);
    }

    public final String toString() {
        return m8928a(this.f29304a);
    }
}
