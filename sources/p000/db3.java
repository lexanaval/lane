package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class db3 {

    /* JADX INFO: renamed from: a */
    public final String f5796a;

    /* JADX INFO: renamed from: b */
    public final String f5797b;

    /* JADX INFO: renamed from: c */
    public final String f5798c;

    /* JADX INFO: renamed from: d */
    public final qz6 f5799d;

    /* JADX INFO: renamed from: e */
    public final String f5800e;

    /* JADX INFO: renamed from: f */
    public final boolean f5801f;

    public db3(String str, String str2, String str3, qz6 qz6Var, String str4, int i) {
        str3 = (i & 4) != 0 ? null : str3;
        boolean z = (i & 32) == 0;
        str.getClass();
        str2.getClass();
        this.f5796a = str;
        this.f5797b = str2;
        this.f5798c = str3;
        this.f5799d = qz6Var;
        this.f5800e = str4;
        this.f5801f = z;
    }

    /* JADX INFO: renamed from: a */
    public final String m2289a() {
        int iOrdinal = this.f5799d.ordinal();
        if (iOrdinal == 0) {
            return jd4.m5641b(mc4.f21720i7, new Object[0]);
        }
        if (iOrdinal == 1) {
            return jd4.m5641b(mc4.f21690g7, new Object[0]);
        }
        if (iOrdinal == 2) {
            return jd4.m5641b(mc4.f21599a6, new Object[0]);
        }
        fr2.m3615n();
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db3)) {
            return false;
        }
        db3 db3Var = (db3) obj;
        return z14.m12812k(this.f5796a, db3Var.f5796a) && z14.m12812k(this.f5797b, db3Var.f5797b) && z14.m12812k(this.f5798c, db3Var.f5798c) && this.f5799d == db3Var.f5799d && z14.m12812k(this.f5800e, db3Var.f5800e) && this.f5801f == db3Var.f5801f;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f5796a.hashCode() * 31, this.f5797b, 31);
        String str = this.f5798c;
        int iHashCode = (this.f5799d.hashCode() + ((iM11684c + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f5800e;
        return Boolean.hashCode(this.f5801f) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("GiftReceivedPresentation(giftId=", this.f5796a, ", senderName=", this.f5797b, ", senderAvatarUrl=");
        sbM7228p.append(this.f5798c);
        sbM7228p.append(", plan=");
        sbM7228p.append(this.f5799d);
        sbM7228p.append(", message=");
        sbM7228p.append(this.f5800e);
        sbM7228p.append(", preview=");
        sbM7228p.append(this.f5801f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
