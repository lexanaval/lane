package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class og9 implements pg9 {

    /* JADX INFO: renamed from: a */
    public final String f25372a;

    public og9(String str) {
        this.f25372a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof og9) && this.f25372a.equals(((og9) obj).f25372a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f25372a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Taken(username=", this.f25372a, ")");
    }
}
