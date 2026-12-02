package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tc7 {

    /* JADX INFO: renamed from: a */
    public final String f33724a;

    public tc7(String str) {
        this.f33724a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof tc7) && this.f33724a.equals(((tc7) obj).f33724a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f33724a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Profile(laneId=", this.f33724a, ")");
    }
}
