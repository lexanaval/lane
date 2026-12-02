package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nr7 {

    /* JADX INFO: renamed from: a */
    public final long f24279a = bc1.f2455i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr7)) {
            return false;
        }
        long j = ((nr7) obj).f24279a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f24279a, j);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f24279a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) bc1.m1011i(this.f24279a)) + ", rippleAlpha=null)";
    }
}
