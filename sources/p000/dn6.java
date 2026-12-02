package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dn6 {

    /* JADX INFO: renamed from: a */
    public final String f6406a;

    /* JADX INFO: renamed from: b */
    public final int f6407b;

    /* JADX INFO: renamed from: c */
    public final int f6408c;

    /* JADX INFO: renamed from: d */
    public final es6 f6409d;

    public dn6(String str, int i, int i2, es6 es6Var) {
        str.getClass();
        es6Var.getClass();
        this.f6406a = str;
        this.f6407b = i;
        this.f6408c = i2;
        this.f6409d = es6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dn6)) {
            return false;
        }
        dn6 dn6Var = (dn6) obj;
        return z14.m12812k(this.f6406a, dn6Var.f6406a) && this.f6407b == dn6Var.f6407b && this.f6408c == dn6Var.f6408c && this.f6409d == dn6Var.f6409d;
    }

    public final int hashCode() {
        return this.f6409d.hashCode() + tc5.m10160c(this.f6408c, tc5.m10160c(this.f6407b, this.f6406a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "PageKey(playlistId=" + this.f6406a + ", page=" + this.f6407b + ", pageSize=" + this.f6408c + ", sort=" + this.f6409d + ")";
    }
}
