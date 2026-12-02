package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xq1 {
    public static final wq1 Companion = new wq1();

    /* JADX INFO: renamed from: a */
    public final String f40760a;

    /* JADX INFO: renamed from: b */
    public final String f40761b;

    /* JADX INFO: renamed from: c */
    public final String f40762c;

    public /* synthetic */ xq1(int i, String str, String str2, String str3) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, vq1.f37436a.mo24e());
            throw null;
        }
        this.f40760a = str;
        this.f40761b = str2;
        if ((i & 4) == 0) {
            this.f40762c = null;
        } else {
            this.f40762c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xq1)) {
            return false;
        }
        xq1 xq1Var = (xq1) obj;
        return z14.m12812k(this.f40760a, xq1Var.f40760a) && z14.m12812k(this.f40761b, xq1Var.f40761b) && z14.m12812k(this.f40762c, xq1Var.f40762c);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f40760a.hashCode() * 31, this.f40761b, 31);
        String str = this.f40762c;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("CreateTrackComment(text=", this.f40760a, ", trackId=", this.f40761b, ", attachment="), this.f40762c, ")");
    }

    public xq1(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f40760a = str;
        this.f40761b = str2;
        this.f40762c = str3;
    }
}
