package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kg9 implements pg9 {

    /* JADX INFO: renamed from: a */
    public final String f17891a;

    public kg9(String str) {
        this.f17891a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof kg9) && this.f17891a.equals(((kg9) obj).f17891a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f17891a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Available(username=", this.f17891a, ")");
    }
}
