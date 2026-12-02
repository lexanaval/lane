package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c71 {

    /* JADX INFO: renamed from: a */
    public final String f3793a;

    /* JADX INFO: renamed from: b */
    public final xp2 f3794b;

    /* JADX INFO: renamed from: c */
    public final C0785v4 f3795c;

    static {
        wp2 wp2Var = xp2.Companion;
    }

    public c71(String str, xp2 xp2Var, C0785v4 c0785v4) {
        this.f3793a = str;
        this.f3794b = xp2Var;
        this.f3795c = c0785v4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c71)) {
            return false;
        }
        c71 c71Var = (c71) obj;
        return this.f3793a.equals(c71Var.f3793a) && this.f3794b.equals(c71Var.f3794b) && this.f3795c.equals(c71Var.f3795c);
    }

    public final int hashCode() {
        return this.f3795c.hashCode() + ((this.f3794b.hashCode() + (this.f3793a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CapturedHomeOpen(ownerKey=" + this.f3793a + ", event=" + this.f3794b + ", identity=" + this.f3795c + ")";
    }
}
