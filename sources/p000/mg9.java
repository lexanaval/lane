package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mg9 implements pg9 {

    /* JADX INFO: renamed from: a */
    public final String f22220a;

    public mg9(String str) {
        str.getClass();
        this.f22220a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mg9) && z14.m12812k(this.f22220a, ((mg9) obj).f22220a);
    }

    public final int hashCode() {
        return this.f22220a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Error(message=", this.f22220a, ")");
    }
}
