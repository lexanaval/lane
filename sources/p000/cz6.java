package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cz6 {

    /* JADX INFO: renamed from: a */
    public final t07 f5300a;

    /* JADX INFO: renamed from: b */
    public final String f5301b;

    /* JADX INFO: renamed from: c */
    public final String f5302c;

    /* JADX INFO: renamed from: d */
    public final String f5303d;

    public cz6(t07 t07Var, String str, String str2, String str3) {
        t07Var.getClass();
        str.getClass();
        this.f5300a = t07Var;
        this.f5301b = str;
        this.f5302c = str2;
        this.f5303d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz6)) {
            return false;
        }
        cz6 cz6Var = (cz6) obj;
        return z14.m12812k(this.f5300a, cz6Var.f5300a) && z14.m12812k(this.f5301b, cz6Var.f5301b) && this.f5302c.equals(cz6Var.f5302c) && z14.m12812k(this.f5303d, cz6Var.f5303d);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f5300a.hashCode() * 31, this.f5301b, 31), this.f5302c, 31);
        String str = this.f5303d;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GiftPayload(owner=");
        sb.append(this.f5300a);
        sb.append(", recipientId=");
        sb.append(this.f5301b);
        sb.append(", plan=");
        return ml1.m7225m(sb, this.f5302c, ", message=", this.f5303d, ")");
    }
}
