package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nq7 implements qq7 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0518ny f24238a;

    public nq7(InterfaceC0518ny interfaceC0518ny) {
        interfaceC0518ny.getClass();
        this.f24238a = interfaceC0518ny;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nq7) && z14.m12812k(this.f24238a, ((nq7) obj).f24238a);
    }

    public final int hashCode() {
        return this.f24238a.hashCode();
    }

    public final String toString() {
        return "Error(error=" + this.f24238a + ")";
    }
}
