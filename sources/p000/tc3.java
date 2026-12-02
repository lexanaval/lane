package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tc3 implements vc3 {

    /* JADX INFO: renamed from: a */
    public final String f33698a;

    public tc3(String str) {
        this.f33698a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof tc3) && this.f33698a.equals(((tc3) obj).f33698a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f33698a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("Failure(message=", this.f33698a, ")");
    }
}
