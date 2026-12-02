package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m08 {

    /* JADX INFO: renamed from: a */
    public final String f20646a;

    /* JADX INFO: renamed from: b */
    public final f08 f20647b;

    /* JADX INFO: renamed from: c */
    public final g08 f20648c;

    /* JADX INFO: renamed from: d */
    public final int f20649d;

    public m08(String str, f08 f08Var, g08 g08Var, int i) {
        str.getClass();
        f08Var.getClass();
        g08Var.getClass();
        this.f20646a = str;
        this.f20647b = f08Var;
        this.f20648c = g08Var;
        this.f20649d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m08)) {
            return false;
        }
        m08 m08Var = (m08) obj;
        return z14.m12812k(this.f20646a, m08Var.f20646a) && this.f20647b == m08Var.f20647b && this.f20648c == m08Var.f20648c && this.f20649d == m08Var.f20649d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20649d) + ((this.f20648c.hashCode() + ((this.f20647b.hashCode() + (this.f20646a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SearchRequest(query=" + this.f20646a + ", mode=" + this.f20647b + ", platform=" + this.f20648c + ", revision=" + this.f20649d + ")";
    }

    public /* synthetic */ m08(String str, g08 g08Var, int i) {
        this((i & 1) != 0 ? "" : str, f08.f8670i, (i & 4) != 0 ? g08.All : g08Var, 0);
    }
}
