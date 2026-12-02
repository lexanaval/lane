package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ax8 {

    /* JADX INFO: renamed from: a */
    public final int f1822a;

    public final boolean equals(Object obj) {
        if (obj instanceof ax8) {
            return this.f1822a == ((ax8) obj).f1822a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1822a);
    }

    public final String toString() {
        int i = this.f1822a;
        if (i == 1) {
            return "Linearity.Linear";
        }
        if (i == 2) {
            return "Linearity.FontHinting";
        }
        return i == 3 ? "Linearity.None" : "Invalid";
    }
}
