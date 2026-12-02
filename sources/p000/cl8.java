package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cl8 implements rd7 {

    /* JADX INFO: renamed from: a */
    public final String f4631a;

    public cl8(String str) {
        this.f4631a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof cl8) && this.f4631a.equals(((cl8) obj).f4631a);
        }
        return true;
    }

    @Override // p000.rd7
    public final String getValue() {
        return this.f4631a;
    }

    public final int hashCode() {
        return this.f4631a.hashCode();
    }

    public final String toString() {
        return this.f4631a;
    }
}
