package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c72 {

    /* JADX INFO: renamed from: a */
    public final d72 f3796a;

    /* JADX INFO: renamed from: b */
    public final int f3797b;

    /* JADX INFO: renamed from: c */
    public final String f3798c;

    /* JADX INFO: renamed from: d */
    public final String f3799d;

    public c72(d72 d72Var, int i, String str, String str2, int i2) {
        i = (i2 & 2) != 0 ? 0 : i;
        str = (i2 & 4) != 0 ? null : str;
        str2 = (i2 & 8) != 0 ? null : str2;
        this.f3796a = d72Var;
        this.f3797b = i;
        this.f3798c = str;
        this.f3799d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c72)) {
            return false;
        }
        c72 c72Var = (c72) obj;
        return this.f3796a == c72Var.f3796a && this.f3797b == c72Var.f3797b && z14.m12812k(this.f3798c, c72Var.f3798c) && z14.m12812k(this.f3799d, c72Var.f3799d);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f3797b, this.f3796a.hashCode() * 31, 31);
        String str = this.f3798c;
        int iHashCode = (iM10160c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3799d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiagnosticUploadResult(status=");
        sb.append(this.f3796a);
        sb.append(", uploaded=");
        sb.append(this.f3797b);
        sb.append(", batchId=");
        return ml1.m7225m(sb, this.f3798c, ", errorCode=", this.f3799d, ")");
    }
}
