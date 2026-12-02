package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ub1 {

    /* JADX INFO: renamed from: a */
    public final int f35376a;

    /* JADX INFO: renamed from: b */
    public final int f35377b;

    public ub1(int i, int i2) {
        this.f35376a = i;
        this.f35377b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub1)) {
            return false;
        }
        ub1 ub1Var = (ub1) obj;
        return this.f35376a == ub1Var.f35376a && this.f35377b == ub1Var.f35377b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35377b) + (Integer.hashCode(this.f35376a) * 31);
    }

    public final String toString() {
        return tc5.m10169l("CollectionInfo(rowCount=", this.f35376a, ", columnCount=", this.f35377b, ")");
    }
}
