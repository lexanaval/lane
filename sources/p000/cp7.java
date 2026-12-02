package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class cp7 {
    public static final bp7 Companion = new bp7();

    /* JADX INFO: renamed from: a */
    public final String f4912a;

    /* JADX INFO: renamed from: b */
    public final String f4913b;

    /* JADX INFO: renamed from: c */
    public final String f4914c;

    /* JADX INFO: renamed from: d */
    public final String f4915d;

    /* JADX INFO: renamed from: e */
    public final Long f4916e;

    /* JADX INFO: renamed from: f */
    public final String f4917f;

    public /* synthetic */ cp7(int i, String str, String str2, String str3, String str4, Long l, String str5) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, ap7.f1446a.mo24e());
            throw null;
        }
        this.f4912a = str;
        this.f4913b = str2;
        this.f4914c = str3;
        if ((i & 8) == 0) {
            this.f4915d = null;
        } else {
            this.f4915d = str4;
        }
        if ((i & 16) == 0) {
            this.f4916e = null;
        } else {
            this.f4916e = l;
        }
        if ((i & 32) == 0) {
            this.f4917f = null;
        } else {
            this.f4917f = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp7)) {
            return false;
        }
        cp7 cp7Var = (cp7) obj;
        return z14.m12812k(this.f4912a, cp7Var.f4912a) && z14.m12812k(this.f4913b, cp7Var.f4913b) && z14.m12812k(this.f4914c, cp7Var.f4914c) && z14.m12812k(this.f4915d, cp7Var.f4915d) && z14.m12812k(this.f4916e, cp7Var.f4916e) && z14.m12812k(this.f4917f, cp7Var.f4917f);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f4912a.hashCode() * 31, this.f4913b, 31), this.f4914c, 31);
        String str = this.f4915d;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.f4916e;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.f4917f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ResourcePreloadItem(id=", this.f4912a, ", url=", this.f4913b, ", version=");
        ml1.m7235w(sbM7228p, this.f4914c, ", mimeType=", this.f4915d, ", bytes=");
        sbM7228p.append(this.f4916e);
        sbM7228p.append(", sha256=");
        sbM7228p.append(this.f4917f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
