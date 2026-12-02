package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a47 {

    /* JADX INFO: renamed from: a */
    public final b47 f152a;

    /* JADX INFO: renamed from: b */
    public final String f153b;

    /* JADX INFO: renamed from: c */
    public final String f154c;

    public a47(b47 b47Var, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f152a = b47Var;
        this.f153b = str;
        this.f154c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a47)) {
            return false;
        }
        a47 a47Var = (a47) obj;
        return this.f152a == a47Var.f152a && z14.m12812k(this.f153b, a47Var.f153b) && z14.m12812k(this.f154c, a47Var.f154c);
    }

    public final int hashCode() {
        return this.f154c.hashCode() + wv8.m11684c(this.f152a.hashCode() * 31, this.f153b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacyRow(setting=");
        sb.append(this.f152a);
        sb.append(", title=");
        sb.append(this.f153b);
        sb.append(", description=");
        return ov6.m8187o(sb, this.f154c, ")");
    }
}
