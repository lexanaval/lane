package p000;

/* JADX INFO: renamed from: t4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0711t4 {

    /* JADX INFO: renamed from: a */
    public final String f33322a;

    /* JADX INFO: renamed from: b */
    public final String f33323b;

    /* JADX INFO: renamed from: c */
    public final byte f33324c;

    /* JADX INFO: renamed from: d */
    public final String f33325d;

    /* JADX WARN: Multi-variable type inference failed */
    public C0711t4(int i, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f33322a = str;
        this.f33323b = str2;
        this.f33324c = i;
        this.f33325d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0711t4)) {
            return false;
        }
        C0711t4 c0711t4 = (C0711t4) obj;
        return z14.m12812k(this.f33322a, c0711t4.f33322a) && z14.m12812k(this.f33323b, c0711t4.f33323b) && this.f33324c == c0711t4.f33324c && z14.m12812k(this.f33325d, c0711t4.f33325d);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f33324c, wv8.m11684c(this.f33322a.hashCode() * 31, this.f33323b, 31), 31);
        String str = this.f33325d;
        return iM10160c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ActivationBenefit(title=", this.f33322a, ", body=", this.f33323b, ", icon=");
        sbM7228p.append((int) this.f33324c);
        sbM7228p.append(", emphasis=");
        sbM7228p.append(this.f33325d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
