package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ju0 {
    public static final iu0 Companion = new iu0();

    /* JADX INFO: renamed from: a */
    public final String f16784a;

    /* JADX INFO: renamed from: b */
    public final String f16785b;

    /* JADX INFO: renamed from: c */
    public final String f16786c;

    public /* synthetic */ ju0(int i, String str, String str2, String str3) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, hu0.f13321a.mo24e());
            throw null;
        }
        this.f16784a = str;
        if ((i & 2) == 0) {
            this.f16785b = null;
        } else {
            this.f16785b = str2;
        }
        if ((i & 4) == 0) {
            this.f16786c = null;
        } else {
            this.f16786c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju0)) {
            return false;
        }
        ju0 ju0Var = (ju0) obj;
        return z14.m12812k(this.f16784a, ju0Var.f16784a) && z14.m12812k(this.f16785b, ju0Var.f16785b) && z14.m12812k(this.f16786c, ju0Var.f16786c);
    }

    public final int hashCode() {
        int iHashCode = this.f16784a.hashCode() * 31;
        String str = this.f16785b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f16786c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("BadgeSubject(kind=", this.f16784a, ", platform=", this.f16785b, ", id="), this.f16786c, ")");
    }
}
