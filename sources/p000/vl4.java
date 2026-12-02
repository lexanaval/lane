package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vl4 {

    /* JADX INFO: renamed from: a */
    public final String f37245a;

    /* JADX INFO: renamed from: b */
    public final int f37246b;

    /* JADX INFO: renamed from: c */
    public final String f37247c;

    public vl4(int i, String str, String str2) {
        str.getClass();
        this.f37245a = str;
        this.f37246b = i;
        this.f37247c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl4)) {
            return false;
        }
        vl4 vl4Var = (vl4) obj;
        return z14.m12812k(this.f37245a, vl4Var.f37245a) && this.f37246b == vl4Var.f37246b && this.f37247c.equals(vl4Var.f37247c);
    }

    public final int hashCode() {
        return this.f37247c.hashCode() + tc5.m10160c(this.f37246b, this.f37245a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryOverviewItemEntity(owner=");
        sb.append(this.f37245a);
        sb.append(", position=");
        sb.append(this.f37246b);
        sb.append(", payload=");
        return ov6.m8187o(sb, this.f37247c, ")");
    }
}
