package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s04 extends q04 {

    /* JADX INFO: renamed from: l */
    public static final s04 f31383l = new s04(1, 0, 1);

    @Override // p000.q04
    public final boolean equals(Object obj) {
        if (!(obj instanceof s04)) {
            return false;
        }
        if (isEmpty() && ((s04) obj).isEmpty()) {
            return true;
        }
        s04 s04Var = (s04) obj;
        return this.f28185i == s04Var.f28185i && this.f28186j == s04Var.f28186j;
    }

    @Override // p000.q04
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f28185i * 31) + this.f28186j;
    }

    @Override // p000.q04
    public final boolean isEmpty() {
        return this.f28185i > this.f28186j;
    }

    @Override // p000.q04
    public final String toString() {
        return this.f28185i + ".." + this.f28186j;
    }
}
