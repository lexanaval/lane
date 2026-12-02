package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zq3 {

    /* JADX INFO: renamed from: f */
    public static final zq3 f43754f;

    /* JADX INFO: renamed from: a */
    public final ku2 f43755a;

    /* JADX INFO: renamed from: b */
    public final qo1 f43756b;

    /* JADX INFO: renamed from: c */
    public final qo1 f43757c;

    /* JADX INFO: renamed from: d */
    public final qb8 f43758d;

    /* JADX INFO: renamed from: e */
    public final ws2 f43759e;

    static {
        o64 o64Var = ku2.f18597i;
        f22 f22Var = p92.f26968a;
        b12 b12Var = b12.f1947k;
        f43754f = new zq3(o64Var, b12Var, b12Var, qb8.f28581g, ws2.f39192b);
    }

    public zq3(ku2 ku2Var, qo1 qo1Var, qo1 qo1Var2, qb8 qb8Var, ws2 ws2Var) {
        this.f43755a = ku2Var;
        this.f43756b = qo1Var;
        this.f43757c = qo1Var2;
        this.f43758d = qb8Var;
        this.f43759e = ws2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zq3)) {
            return false;
        }
        zq3 zq3Var = (zq3) obj;
        return z14.m12812k(this.f43755a, zq3Var.f43755a) && z14.m12812k(this.f43756b, zq3Var.f43756b) && z14.m12812k(this.f43757c, zq3Var.f43757c) && z14.m12812k(this.f43758d, zq3Var.f43758d) && z14.m12812k(this.f43759e, zq3Var.f43759e);
    }

    public final int hashCode() {
        int iHashCode = (this.f43757c.hashCode() + ((this.f43756b.hashCode() + (this.f43755a.hashCode() * 961)) * 31)) * 31;
        w41 w41Var = w41.f38099k;
        int iHashCode2 = (w41Var.hashCode() + ((w41Var.hashCode() + ((w41Var.hashCode() + iHashCode) * 31)) * 31)) * 31;
        C0767un c0767un = C0767un.f35905t;
        return this.f43759e.f39193a.hashCode() + ((tu6.f34695i.hashCode() + ((dx7.f6866j.hashCode() + ((this.f43758d.hashCode() + ((c0767un.hashCode() + ((c0767un.hashCode() + ((c0767un.hashCode() + iHashCode2) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        C0767un c0767un = C0767un.f35905t;
        StringBuilder sb = new StringBuilder("Defaults(fileSystem=");
        sb.append(this.f43755a);
        sb.append(", interceptorCoroutineContext=");
        sb.append(tn2.f34412i);
        sb.append(", fetcherCoroutineContext=");
        sb.append(this.f43756b);
        sb.append(", decoderCoroutineContext=");
        sb.append(this.f43757c);
        sb.append(", memoryCachePolicy=");
        w41 w41Var = w41.f38099k;
        sb.append(w41Var);
        sb.append(", diskCachePolicy=");
        sb.append(w41Var);
        sb.append(", networkCachePolicy=");
        sb.append(w41Var);
        sb.append(", placeholderFactory=");
        sb.append(c0767un);
        sb.append(", errorFactory=");
        sb.append(c0767un);
        sb.append(", fallbackFactory=");
        sb.append(c0767un);
        sb.append(", sizeResolver=");
        sb.append(this.f43758d);
        sb.append(", scale=");
        sb.append(dx7.f6866j);
        sb.append(", precision=");
        sb.append(tu6.f34695i);
        sb.append(", extras=");
        sb.append(this.f43759e);
        sb.append(")");
        return sb.toString();
    }
}
