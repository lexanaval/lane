package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class p62 {
    public static final o62 Companion = new o62();

    /* JADX INFO: renamed from: a */
    public final String f26867a;

    /* JADX INFO: renamed from: b */
    public final String f26868b;

    /* JADX INFO: renamed from: c */
    public final String f26869c;

    /* JADX INFO: renamed from: d */
    public final String f26870d;

    /* JADX INFO: renamed from: e */
    public final String f26871e;

    public /* synthetic */ p62(int i, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, n62.f23324a.mo24e());
            throw null;
        }
        this.f26867a = str;
        this.f26868b = str2;
        this.f26869c = str3;
        this.f26870d = str4;
        this.f26871e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p62)) {
            return false;
        }
        p62 p62Var = (p62) obj;
        return z14.m12812k(this.f26867a, p62Var.f26867a) && z14.m12812k(this.f26868b, p62Var.f26868b) && z14.m12812k(this.f26869c, p62Var.f26869c) && z14.m12812k(this.f26870d, p62Var.f26870d) && z14.m12812k(this.f26871e, p62Var.f26871e);
    }

    public final int hashCode() {
        return this.f26871e.hashCode() + wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f26867a.hashCode() * 31, this.f26868b, 31), this.f26869c, 31), this.f26870d, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("DiagnosticDeviceContext(installationId=", this.f26867a, ", appVersion=", this.f26868b, ", platform=");
        ml1.m7235w(sbM7228p, this.f26869c, ", osVersion=", this.f26870d, ", deviceModel=");
        return ov6.m8187o(sbM7228p, this.f26871e, ")");
    }

    public p62(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.f26867a = str;
        this.f26868b = str2;
        this.f26869c = str3;
        this.f26870d = str4;
        this.f26871e = str5;
    }
}
