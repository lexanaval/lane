package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r80 {

    /* JADX INFO: renamed from: a */
    public final C0206fh f30112a;

    public r80(C0206fh c0206fh) {
        this.f30112a = c0206fh;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof r80) && z14.m12812k(this.f30112a, ((r80) obj).f30112a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f30112a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.f30112a + ", loaderKey=null)";
    }
}
