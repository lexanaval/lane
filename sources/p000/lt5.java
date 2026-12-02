package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lt5 {

    /* JADX INFO: renamed from: a */
    public final String f20380a;

    public lt5(String str) {
        this.f20380a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof lt5) && this.f20380a.equals(((lt5) obj).f20380a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f20380a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("OpaqueKey(key=", this.f20380a, ")");
    }
}
