package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j13 {

    /* JADX INFO: renamed from: a */
    public final int f15492a;

    public /* synthetic */ j13(int i) {
        this.f15492a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j13) {
            return this.f15492a == ((j13) obj).f15492a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15492a);
    }

    public final String toString() {
        int i = this.f15492a;
        if (i == 0) {
            return "Normal";
        }
        return i == 1 ? "Italic" : "Invalid";
    }
}
