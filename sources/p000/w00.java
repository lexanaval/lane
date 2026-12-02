package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class w00 {
    public static final v00 Companion = new v00();

    /* JADX INFO: renamed from: e */
    public static final byte f37885e = re9.f30381p;

    /* JADX INFO: renamed from: a */
    public final String f37886a;

    /* JADX INFO: renamed from: b */
    public final String f37887b;

    /* JADX INFO: renamed from: c */
    public final long f37888c;

    /* JADX INFO: renamed from: d */
    public final re9 f37889d;

    public /* synthetic */ w00(int i, String str, String str2, long j, re9 re9Var) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, u00.f34923a.mo24e());
            throw null;
        }
        this.f37886a = str;
        this.f37887b = str2;
        this.f37888c = j;
        this.f37889d = re9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w00)) {
            return false;
        }
        w00 w00Var = (w00) obj;
        return z14.m12812k(this.f37886a, w00Var.f37886a) && z14.m12812k(this.f37887b, w00Var.f37887b) && this.f37888c == w00Var.f37888c && z14.m12812k(this.f37889d, w00Var.f37889d);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11684c(this.f37886a.hashCode() * 31, this.f37887b, 31), 31, this.f37888c);
        re9 re9Var = this.f37889d;
        return iM10161d + (re9Var == null ? 0 : re9Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ArtistCandle(id=", this.f37886a, ", text=", this.f37887b, ", timestamp=");
        sbM7228p.append(this.f37888c);
        sbM7228p.append(", author=");
        sbM7228p.append(this.f37889d);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
