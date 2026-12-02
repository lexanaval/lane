package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qp3 {

    /* JADX INFO: renamed from: a */
    public final int f29183a;

    /* JADX INFO: renamed from: a */
    public static String m8831a(int i) {
        if (i == 1) {
            return "Hyphens.None";
        }
        if (i == 2) {
            return "Hyphens.Auto";
        }
        return i == 0 ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qp3) {
            return this.f29183a == ((qp3) obj).f29183a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29183a);
    }

    public final String toString() {
        return m8831a(this.f29183a);
    }
}
