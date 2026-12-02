package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cl5 {

    /* JADX INFO: renamed from: a */
    public final String f4613a;

    /* JADX INFO: renamed from: b */
    public final String f4614b;

    /* JADX INFO: renamed from: c */
    public final bl5 f4615c;

    /* JADX INFO: renamed from: d */
    public final ws2 f4616d;

    public cl5(String str, String str2, bl5 bl5Var, ws2 ws2Var) {
        this.f4613a = str;
        this.f4614b = str2;
        this.f4615c = bl5Var;
        this.f4616d = ws2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cl5)) {
            return false;
        }
        cl5 cl5Var = (cl5) obj;
        return this.f4613a.equals(cl5Var.f4613a) && z14.m12812k(this.f4614b, cl5Var.f4614b) && this.f4615c.equals(cl5Var.f4615c) && this.f4616d.equals(cl5Var.f4616d);
    }

    public final int hashCode() {
        return this.f4616d.f39193a.hashCode() + tc5.m10162e(this.f4615c.f2916a, wv8.m11684c(this.f4613a.hashCode() * 31, this.f4614b, 31), 961);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("NetworkRequest(url=", this.f4613a, ", method=", this.f4614b, ", headers=");
        sbM7228p.append(this.f4615c);
        sbM7228p.append(", body=null, extras=");
        sbM7228p.append(this.f4616d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
