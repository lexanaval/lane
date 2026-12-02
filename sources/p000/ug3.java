package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ug3 {
    public static final tg3 Companion = new tg3();

    /* JADX INFO: renamed from: a */
    public final String f35638a;

    /* JADX INFO: renamed from: b */
    public final String f35639b;

    /* JADX INFO: renamed from: c */
    public final String f35640c;

    /* JADX INFO: renamed from: d */
    public final String f35641d;

    /* JADX INFO: renamed from: e */
    public final String f35642e;

    public /* synthetic */ ug3(int i, String str, String str2, String str3, String str4, String str5) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, sg3.f32239a.mo24e());
            throw null;
        }
        this.f35638a = str;
        this.f35639b = str2;
        this.f35640c = str3;
        if ((i & 8) == 0) {
            this.f35641d = "";
        } else {
            this.f35641d = str4;
        }
        if ((i & 16) == 0) {
            this.f35642e = null;
        } else {
            this.f35642e = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug3)) {
            return false;
        }
        ug3 ug3Var = (ug3) obj;
        return z14.m12812k(this.f35638a, ug3Var.f35638a) && z14.m12812k(this.f35639b, ug3Var.f35639b) && z14.m12812k(this.f35640c, ug3Var.f35640c) && z14.m12812k(this.f35641d, ug3Var.f35641d) && z14.m12812k(this.f35642e, ug3Var.f35642e);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f35638a.hashCode() * 31, this.f35639b, 31), this.f35640c, 31), this.f35641d, 31);
        String str = this.f35642e;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("HomeFeedContext(kind=", this.f35638a, ", id=", this.f35639b, ", title=");
        ml1.m7235w(sbM7228p, this.f35640c, ", imageUrl=", this.f35641d, ", platform=");
        return ov6.m8187o(sbM7228p, this.f35642e, ")");
    }
}
