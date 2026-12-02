package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class os5 {
    public static final ns5 Companion = new ns5();

    /* JADX INFO: renamed from: a */
    public final String f26175a;

    /* JADX INFO: renamed from: b */
    public final String f26176b;

    /* JADX INFO: renamed from: c */
    public final String f26177c;

    public /* synthetic */ os5(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, ms5.f22708a.mo24e());
            throw null;
        }
        this.f26175a = str;
        this.f26176b = str2;
        this.f26177c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof os5)) {
            return false;
        }
        os5 os5Var = (os5) obj;
        return z14.m12812k(this.f26175a, os5Var.f26175a) && z14.m12812k(this.f26176b, os5Var.f26176b) && z14.m12812k(this.f26177c, os5Var.f26177c);
    }

    public final int hashCode() {
        return this.f26177c.hashCode() + wv8.m11684c(this.f26175a.hashCode() * 31, this.f26176b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("OnboardingRoute(name=", this.f26175a, ", username=", this.f26176b, ", avatarUrl="), this.f26177c, ")");
    }

    public os5(String str, String str2, String str3) {
        tc5.m10180w(str, str2, str3);
        this.f26175a = str;
        this.f26176b = str2;
        this.f26177c = str3;
    }
}
