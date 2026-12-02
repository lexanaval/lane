package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fg3 {

    /* JADX INFO: renamed from: a */
    public final EnumC0527o6 f9349a;

    /* JADX INFO: renamed from: b */
    public final String f9350b;

    /* JADX INFO: renamed from: c */
    public final String f9351c;

    /* JADX INFO: renamed from: d */
    public final ri7 f9352d;

    static {
        qi7 qi7Var = ri7.Companion;
    }

    public fg3(EnumC0527o6 enumC0527o6, String str, String str2, ri7 ri7Var) {
        this.f9349a = enumC0527o6;
        this.f9350b = str;
        this.f9351c = str2;
        this.f9352d = ri7Var;
    }

    /* JADX INFO: renamed from: a */
    public final C0563p5 m3502a() {
        EnumC0309i9 enumC0309i9;
        ri7 ri7Var = this.f9352d;
        String str = this.f9350b;
        if (ri7Var != null) {
            return new C0563p5(EnumC0309i9.f14080l, str);
        }
        int iOrdinal = this.f9349a.ordinal();
        if (iOrdinal == 0) {
            enumC0309i9 = EnumC0309i9.f14085q;
        } else if (iOrdinal == 1) {
            enumC0309i9 = EnumC0309i9.f14083o;
        } else if (iOrdinal == 2) {
            enumC0309i9 = EnumC0309i9.f14082n;
        } else {
            if (iOrdinal != 3) {
                fr2.m3615n();
                return null;
            }
            enumC0309i9 = EnumC0309i9.f14081m;
        }
        return new C0563p5(enumC0309i9, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg3)) {
            return false;
        }
        fg3 fg3Var = (fg3) obj;
        return this.f9349a == fg3Var.f9349a && this.f9350b.equals(fg3Var.f9350b) && z14.m12812k(this.f9351c, fg3Var.f9351c) && z14.m12812k(this.f9352d, fg3Var.f9352d);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f9349a.hashCode() * 31, this.f9350b, 31);
        String str = this.f9351c;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        ri7 ri7Var = this.f9352d;
        return iHashCode + (ri7Var != null ? ri7Var.hashCode() : 0);
    }

    public final String toString() {
        return "HomeCardOpen(kind=" + this.f9349a + ", entityId=" + this.f9350b + ", platform=" + this.f9351c + ", tracking=" + this.f9352d + ")";
    }
}
