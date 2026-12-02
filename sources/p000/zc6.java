package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zc6 {

    /* JADX INFO: renamed from: d */
    public static final byte f43150d = j39.f15649n;

    /* JADX INFO: renamed from: a */
    public final String f43151a;

    /* JADX INFO: renamed from: b */
    public final j39 f43152b;

    /* JADX INFO: renamed from: c */
    public final String f43153c;

    public zc6(String str, j39 j39Var, String str2) {
        j39Var.getClass();
        str2.getClass();
        this.f43151a = str;
        this.f43152b = j39Var;
        this.f43153c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zc6)) {
            return false;
        }
        zc6 zc6Var = (zc6) obj;
        return this.f43151a.equals(zc6Var.f43151a) && z14.m12812k(this.f43152b, zc6Var.f43152b) && z14.m12812k(this.f43153c, zc6Var.f43153c);
    }

    public final int hashCode() {
        return this.f43153c.hashCode() + ((this.f43152b.hashCode() + (this.f43151a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerDownloadBanner(id=");
        sb.append(this.f43151a);
        sb.append(", track=");
        sb.append(this.f43152b);
        sb.append(", message=");
        return ov6.m8187o(sb, this.f43153c, ")");
    }
}
