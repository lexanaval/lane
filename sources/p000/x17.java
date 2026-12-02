package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x17 implements i27 {

    /* JADX INFO: renamed from: a */
    public final boolean f39587a;

    public x17(boolean z) {
        this.f39587a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x17) && this.f39587a == ((x17) obj).f39587a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f39587a);
    }

    public final String toString() {
        return "Foreground(value=" + this.f39587a + ")";
    }
}
