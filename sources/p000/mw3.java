package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mw3 {

    /* JADX INFO: renamed from: a */
    public final String f22859a;

    /* JADX INFO: renamed from: b */
    public final String f22860b;

    /* JADX INFO: renamed from: c */
    public final String f22861c;

    /* JADX INFO: renamed from: d */
    public final String f22862d;

    /* JADX INFO: renamed from: e */
    public final lw3 f22863e;

    /* JADX INFO: renamed from: f */
    public final String f22864f;

    public mw3(String str, String str2, String str3, String str4, lw3 lw3Var, String str5) {
        tc5.m10180w(str, str2, str4);
        this.f22859a = str;
        this.f22860b = str2;
        this.f22861c = str3;
        this.f22862d = str4;
        this.f22863e = lw3Var;
        this.f22864f = str5;
    }

    /* JADX INFO: renamed from: a */
    public static mw3 m7342a(mw3 mw3Var, lw3 lw3Var, String str, int i) {
        String str2 = mw3Var.f22859a;
        String str3 = mw3Var.f22860b;
        String str4 = mw3Var.f22861c;
        String str5 = mw3Var.f22862d;
        if ((i & 32) != 0) {
            str = mw3Var.f22864f;
        }
        mw3Var.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        return new mw3(str2, str3, str4, str5, lw3Var, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mw3)) {
            return false;
        }
        mw3 mw3Var = (mw3) obj;
        return z14.m12812k(this.f22859a, mw3Var.f22859a) && z14.m12812k(this.f22860b, mw3Var.f22860b) && z14.m12812k(this.f22861c, mw3Var.f22861c) && z14.m12812k(this.f22862d, mw3Var.f22862d) && this.f22863e == mw3Var.f22863e && z14.m12812k(this.f22864f, mw3Var.f22864f);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f22859a.hashCode() * 31, this.f22860b, 31);
        String str = this.f22861c;
        int iM11684c2 = wv8.m11684c((iM11684c + (str == null ? 0 : str.hashCode())) * 31, this.f22862d, 31);
        lw3 lw3Var = this.f22863e;
        int iHashCode = (iM11684c2 + (lw3Var == null ? 0 : lw3Var.hashCode())) * 31;
        String str2 = this.f22864f;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("InAppNotificationUi(id=", this.f22859a, ", actorName=", this.f22860b, ", actorAvatarUrl=");
        ml1.m7235w(sbM7228p, this.f22861c, ", message=", this.f22862d, ", followState=");
        sbM7228p.append(this.f22863e);
        sbM7228p.append(", errorMessage=");
        sbM7228p.append(this.f22864f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
