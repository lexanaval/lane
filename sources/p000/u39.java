package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u39 {

    /* JADX INFO: renamed from: a */
    public final boolean f35064a;

    /* JADX INFO: renamed from: b */
    public final boolean f35065b;

    /* JADX INFO: renamed from: c */
    public final boolean f35066c;

    /* JADX INFO: renamed from: d */
    public final boolean f35067d;

    /* JADX INFO: renamed from: e */
    public final String f35068e;

    public u39(boolean z, boolean z2, boolean z3, boolean z4, String str) {
        this.f35064a = z;
        this.f35065b = z2;
        this.f35066c = z3;
        this.f35067d = z4;
        this.f35068e = str;
    }

    /* JADX INFO: renamed from: a */
    public static u39 m10602a(u39 u39Var, boolean z, boolean z2, boolean z3, boolean z4, String str, int i) {
        if ((i & 1) != 0) {
            z = u39Var.f35064a;
        }
        boolean z5 = z;
        if ((i & 2) != 0) {
            z2 = u39Var.f35065b;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = u39Var.f35066c;
        }
        boolean z7 = z3;
        if ((i & 8) != 0) {
            z4 = u39Var.f35067d;
        }
        boolean z8 = z4;
        if ((i & 16) != 0) {
            str = u39Var.f35068e;
        }
        u39Var.getClass();
        return new u39(z5, z6, z7, z8, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u39)) {
            return false;
        }
        u39 u39Var = (u39) obj;
        return this.f35064a == u39Var.f35064a && this.f35065b == u39Var.f35065b && this.f35066c == u39Var.f35066c && this.f35067d == u39Var.f35067d && z14.m12812k(this.f35068e, u39Var.f35068e);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(Boolean.hashCode(this.f35064a) * 31, 31, this.f35065b), 31, this.f35066c), 31, this.f35067d);
        String str = this.f35068e;
        return iM11683b + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackDownloadState(downloaded=");
        sb.append(this.f35064a);
        sb.append(", checking=");
        sb.append(this.f35065b);
        sb.append(", inProgress=");
        tc5.m10157B(sb, this.f35066c, ", known=", this.f35067d, ", error=");
        return ov6.m8187o(sb, this.f35068e, ")");
    }

    public /* synthetic */ u39() {
        this(false, false, false, false, null);
    }
}
