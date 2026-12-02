package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ab6 {

    /* JADX INFO: renamed from: a */
    public final String f464a;

    /* JADX INFO: renamed from: b */
    public final String f465b;

    /* JADX INFO: renamed from: c */
    public final String f466c;

    /* JADX INFO: renamed from: d */
    public final e19 f467d;

    /* JADX INFO: renamed from: e */
    public final cb6 f468e;

    public ab6(String str, String str2, String str3, e19 e19Var, cb6 cb6Var) {
        str2.getClass();
        cb6Var.getClass();
        this.f464a = str;
        this.f465b = str2;
        this.f466c = str3;
        this.f467d = e19Var;
        this.f468e = cb6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab6)) {
            return false;
        }
        ab6 ab6Var = (ab6) obj;
        return z14.m12812k(this.f464a, ab6Var.f464a) && z14.m12812k(this.f465b, ab6Var.f465b) && z14.m12812k(this.f466c, ab6Var.f466c) && this.f467d == ab6Var.f467d && this.f468e == ab6Var.f468e;
    }

    public final int hashCode() {
        String str = this.f464a;
        int iM11684c = wv8.m11684c((str == null ? 0 : str.hashCode()) * 31, this.f465b, 31);
        String str2 = this.f466c;
        return this.f468e.hashCode() + ((this.f467d.hashCode() + ((iM11684c + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("Key(session=", this.f464a, ", trackId=", this.f465b, ", refId=");
        sbM7228p.append(this.f466c);
        sbM7228p.append(", effect=");
        sbM7228p.append(this.f467d);
        sbM7228p.append(", quality=");
        sbM7228p.append(this.f468e);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
