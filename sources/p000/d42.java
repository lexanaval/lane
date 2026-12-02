package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d42 {

    /* JADX INFO: renamed from: a */
    public int f5496a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d42) && this.f5496a == ((d42) obj).f5496a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5496a);
    }

    public final String toString() {
        return tc5.m10168k(this.f5496a, "DeltaCounter(count=", ")");
    }
}
