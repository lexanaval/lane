package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k13 {

    /* JADX INFO: renamed from: a */
    public final int f17131a;

    public /* synthetic */ k13(int i) {
        this.f17131a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k13) {
            return this.f17131a == ((k13) obj).f17131a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f17131a);
    }

    public final String toString() {
        int i = this.f17131a;
        if (i == 0) {
            return "None";
        }
        if (i == 1) {
            return "Weight";
        }
        if (i == 2) {
            return "Style";
        }
        return i == 65535 ? "All" : "Invalid";
    }
}
