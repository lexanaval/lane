package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class mu0 {
    public static final lu0 Companion = new lu0();

    /* JADX INFO: renamed from: a */
    public final String f22773a;

    /* JADX INFO: renamed from: b */
    public final String f22774b;

    /* JADX INFO: renamed from: c */
    public final String f22775c;

    public /* synthetic */ mu0(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, ku0.f18592a.mo24e());
            throw null;
        }
        this.f22773a = str;
        this.f22774b = str2;
        this.f22775c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mu0)) {
            return false;
        }
        mu0 mu0Var = (mu0) obj;
        return z14.m12812k(this.f22773a, mu0Var.f22773a) && z14.m12812k(this.f22774b, mu0Var.f22774b) && z14.m12812k(this.f22775c, mu0Var.f22775c);
    }

    public final int hashCode() {
        return this.f22775c.hashCode() + wv8.m11684c(this.f22773a.hashCode() * 31, this.f22774b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("BadgeText(ru=", this.f22773a, ", uk=", this.f22774b, ", en="), this.f22775c, ")");
    }
}
