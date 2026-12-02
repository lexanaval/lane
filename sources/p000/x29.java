package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x29 {

    /* JADX INFO: renamed from: a */
    public final String f39647a;

    /* JADX INFO: renamed from: b */
    public final yd1 f39648b;

    /* JADX INFO: renamed from: c */
    public final String f39649c;

    public x29(String str, yd1 yd1Var, String str2) {
        str.getClass();
        yd1Var.getClass();
        this.f39647a = str;
        this.f39648b = yd1Var;
        this.f39649c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x29)) {
            return false;
        }
        x29 x29Var = (x29) obj;
        return z14.m12812k(this.f39647a, x29Var.f39647a) && this.f39648b == x29Var.f39648b && z14.m12812k(this.f39649c, x29Var.f39649c);
    }

    public final int hashCode() {
        int iHashCode = (this.f39648b.hashCode() + (this.f39647a.hashCode() * 31)) * 31;
        String str = this.f39649c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportPayload(id=");
        sb.append(this.f39647a);
        sb.append(", reason=");
        sb.append(this.f39648b);
        sb.append(", details=");
        return ov6.m8187o(sb, this.f39649c, ")");
    }
}
