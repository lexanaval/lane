package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uq3 implements mt2 {

    /* JADX INFO: renamed from: a */
    public final oq3 f36012a;

    /* JADX INFO: renamed from: b */
    public final boolean f36013b;

    /* JADX INFO: renamed from: c */
    public final cv1 f36014c;

    public uq3(oq3 oq3Var, boolean z, cv1 cv1Var) {
        this.f36012a = oq3Var;
        this.f36013b = z;
        this.f36014c = cv1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uq3)) {
            return false;
        }
        uq3 uq3Var = (uq3) obj;
        return this.f36012a.equals(uq3Var.f36012a) && this.f36013b == uq3Var.f36013b && this.f36014c == uq3Var.f36014c;
    }

    public final int hashCode() {
        return this.f36014c.hashCode() + wv8.m11683b(this.f36012a.hashCode() * 31, 31, this.f36013b);
    }

    public final String toString() {
        return "ImageFetchResult(image=" + this.f36012a + ", isSampled=" + this.f36013b + ", dataSource=" + this.f36014c + ")";
    }
}
