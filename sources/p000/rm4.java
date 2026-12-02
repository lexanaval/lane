package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rm4 {

    /* JADX INFO: renamed from: a */
    public final um4 f30743a;

    /* JADX INFO: renamed from: b */
    public final String f30744b;

    /* JADX INFO: renamed from: c */
    public final String f30745c;

    public rm4(um4 um4Var, String str, String str2) {
        this.f30743a = um4Var;
        this.f30744b = str;
        this.f30745c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rm4)) {
            return false;
        }
        rm4 rm4Var = (rm4) obj;
        return this.f30743a.equals(rm4Var.f30743a) && this.f30744b.equals(rm4Var.f30744b) && z14.m12812k(this.f30745c, rm4Var.f30745c);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f30743a.hashCode() * 31, this.f30744b, 31);
        String str = this.f30745c;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibrarySortKey(item=");
        sb.append(this.f30743a);
        sb.append(", name=");
        sb.append(this.f30744b);
        sb.append(", author=");
        return ov6.m8187o(sb, this.f30745c, ")");
    }
}
