package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dg3 {

    /* JADX INFO: renamed from: a */
    public final String f6104a;

    /* JADX INFO: renamed from: b */
    public final short f6105b;

    /* JADX INFO: renamed from: c */
    public final short f6106c;

    /* JADX WARN: Multi-variable type inference failed */
    public dg3(int i, String str, int i2) {
        str.getClass();
        this.f6104a = str;
        this.f6105b = i;
        this.f6106c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg3)) {
            return false;
        }
        dg3 dg3Var = (dg3) obj;
        return z14.m12812k(this.f6104a, dg3Var.f6104a) && this.f6105b == dg3Var.f6105b && this.f6106c == dg3Var.f6106c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6106c) + tc5.m10160c(this.f6105b, this.f6104a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeArtworkPrefetchRequest(url=");
        sb.append(this.f6104a);
        sb.append(", widthDp=");
        sb.append((int) this.f6105b);
        sb.append(", heightDp=");
        return tc5.m10171n(sb, this.f6106c, ")");
    }
}
