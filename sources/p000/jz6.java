package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jz6 {

    /* JADX INFO: renamed from: a */
    public final String f17053a;

    /* JADX INFO: renamed from: b */
    public final String f17054b;

    /* JADX INFO: renamed from: c */
    public final String f17055c;

    public jz6(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f17053a = str;
        this.f17054b = str2;
        this.f17055c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jz6)) {
            return false;
        }
        jz6 jz6Var = (jz6) obj;
        return z14.m12812k(this.f17053a, jz6Var.f17053a) && z14.m12812k(this.f17054b, jz6Var.f17054b) && z14.m12812k(this.f17055c, jz6Var.f17055c);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f17053a.hashCode() * 31, this.f17054b, 31);
        String str = this.f17055c;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("PremiumGiftRecipient(laneId=", this.f17053a, ", displayedName=", this.f17054b, ", avatarUrl="), this.f17055c, ")");
    }
}
