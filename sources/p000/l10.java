package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class l10 {
    public static final k10 Companion = new k10();

    /* JADX INFO: renamed from: a */
    public final String f18897a;

    /* JADX INFO: renamed from: b */
    public final String f18898b;

    /* JADX INFO: renamed from: c */
    public final String f18899c;

    public /* synthetic */ l10(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, j10.f15489a.mo24e());
            throw null;
        }
        this.f18897a = str;
        this.f18898b = str2;
        this.f18899c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l10)) {
            return false;
        }
        l10 l10Var = (l10) obj;
        return z14.m12812k(this.f18897a, l10Var.f18897a) && z14.m12812k(this.f18898b, l10Var.f18898b) && z14.m12812k(this.f18899c, l10Var.f18899c);
    }

    public final int hashCode() {
        return this.f18899c.hashCode() + wv8.m11684c(this.f18897a.hashCode() * 31, this.f18898b, 31);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("ArtistInfo(id=", this.f18897a, ", name=", this.f18898b, ", avatarUrl="), this.f18899c, ")");
    }
}
