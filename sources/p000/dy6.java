package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dy6 {

    /* JADX INFO: renamed from: a */
    public final String f6899a;

    /* JADX INFO: renamed from: b */
    public final String f6900b;

    /* JADX INFO: renamed from: c */
    public final String f6901c;

    /* JADX INFO: renamed from: d */
    public final String f6902d;

    public dy6(String str, String str2, String str3, String str4) {
        str4.getClass();
        this.f6899a = str;
        this.f6900b = str2;
        this.f6901c = str3;
        this.f6902d = str4;
    }

    /* JADX INFO: renamed from: a */
    public static dy6 m2624a(dy6 dy6Var, String str, String str2, String str3, String str4, int i) {
        if ((i & 1) != 0) {
            str = dy6Var.f6899a;
        }
        if ((i & 2) != 0) {
            str2 = dy6Var.f6900b;
        }
        if ((i & 4) != 0) {
            str3 = dy6Var.f6901c;
        }
        if ((i & 8) != 0) {
            str4 = dy6Var.f6902d;
        }
        dy6Var.getClass();
        str4.getClass();
        return new dy6(str, str2, str3, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy6)) {
            return false;
        }
        dy6 dy6Var = (dy6) obj;
        return z14.m12812k(this.f6899a, dy6Var.f6899a) && z14.m12812k(this.f6900b, dy6Var.f6900b) && z14.m12812k(this.f6901c, dy6Var.f6901c) && z14.m12812k(this.f6902d, dy6Var.f6902d);
    }

    public final int hashCode() {
        String str = this.f6899a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f6900b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f6901c;
        return this.f6902d.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("PremiumCustomizationPreview(simpsonUrl=", this.f6899a, ", wtfUrl=", this.f6900b, ", nyanCatUrl="), this.f6901c, ", displayName=", this.f6902d, ")");
    }
}
