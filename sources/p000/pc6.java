package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pc6 {

    /* JADX INFO: renamed from: a */
    public final ox5 f27115a;

    /* JADX INFO: renamed from: b */
    public final String f27116b;

    /* JADX INFO: renamed from: c */
    public final lx5 f27117c;

    public pc6(ox5 ox5Var, String str, lx5 lx5Var) {
        this.f27115a = ox5Var;
        this.f27116b = str;
        this.f27117c = lx5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pc6)) {
            return false;
        }
        pc6 pc6Var = (pc6) obj;
        return z14.m12812k(this.f27115a, pc6Var.f27115a) && this.f27116b.equals(pc6Var.f27116b) && this.f27117c.equals(pc6Var.f27117c);
    }

    public final int hashCode() {
        ox5 ox5Var = this.f27115a;
        return this.f27117c.hashCode() + wv8.m11684c((ox5Var == null ? 0 : ox5Var.hashCode()) * 31, this.f27116b, 31);
    }

    public final String toString() {
        return "PlayerArtworkSource(trackKey=" + this.f27115a + ", url=" + this.f27116b + ", painter=" + this.f27117c + ")";
    }
}
