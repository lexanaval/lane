package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ty6 {
    public static final sy6 Companion = new sy6();

    /* JADX INFO: renamed from: a */
    public final String f34855a;

    /* JADX INFO: renamed from: b */
    public final String f34856b;

    /* JADX INFO: renamed from: c */
    public final String f34857c;

    /* JADX INFO: renamed from: d */
    public final String f34858d;

    public /* synthetic */ ty6(int i, String str, String str2, String str3, String str4) {
        if (11 != (i & 11)) {
            s85.m9651F(i, 11, ry6.f31323a.mo24e());
            throw null;
        }
        this.f34855a = str;
        this.f34856b = str2;
        if ((i & 4) == 0) {
            this.f34857c = null;
        } else {
            this.f34857c = str3;
        }
        this.f34858d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ty6)) {
            return false;
        }
        ty6 ty6Var = (ty6) obj;
        return z14.m12812k(this.f34855a, ty6Var.f34855a) && z14.m12812k(this.f34856b, ty6Var.f34856b) && z14.m12812k(this.f34857c, ty6Var.f34857c) && z14.m12812k(this.f34858d, ty6Var.f34858d);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f34855a.hashCode() * 31, this.f34856b, 31);
        String str = this.f34857c;
        return this.f34858d.hashCode() + ((iM11684c + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return ml1.m7224l("PremiumGiftPaymentRequest(plan=", this.f34856b, ")");
    }

    public ty6(String str, String str2, String str3, String str4) {
        tc5.m10180w(str, str2, str4);
        this.f34855a = str;
        this.f34856b = str2;
        this.f34857c = str3;
        this.f34858d = str4;
    }
}
