package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t69 {

    /* JADX INFO: renamed from: a */
    public final boolean f33455a;

    /* JADX INFO: renamed from: b */
    public final boolean f33456b;

    /* JADX INFO: renamed from: c */
    public final boolean f33457c;

    /* JADX INFO: renamed from: d */
    public final boolean f33458d;

    /* JADX INFO: renamed from: e */
    public final String f33459e;

    public /* synthetic */ t69(int i, String str, boolean z, boolean z2) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) == 0, false, (i & 16) != 0 ? null : str);
    }

    /* JADX INFO: renamed from: a */
    public static t69 m10092a(t69 t69Var, boolean z, String str, int i) {
        boolean z2 = t69Var.f33455a;
        boolean z3 = t69Var.f33456b;
        boolean z4 = (i & 4) != 0 ? t69Var.f33457c : false;
        if ((i & 8) != 0) {
            z = t69Var.f33458d;
        }
        boolean z5 = z;
        if ((i & 16) != 0) {
            str = t69Var.f33459e;
        }
        t69Var.getClass();
        return new t69(z2, z3, z4, z5, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t69)) {
            return false;
        }
        t69 t69Var = (t69) obj;
        return this.f33455a == t69Var.f33455a && this.f33456b == t69Var.f33456b && this.f33457c == t69Var.f33457c && this.f33458d == t69Var.f33458d && z14.m12812k(this.f33459e, t69Var.f33459e);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(Boolean.hashCode(this.f33455a) * 31, 31, this.f33456b), 31, this.f33457c), 31, this.f33458d);
        String str = this.f33459e;
        return iM11683b + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackStatusUiState(isKnown=");
        sb.append(this.f33455a);
        sb.append(", isStatusTrack=");
        sb.append(this.f33456b);
        sb.append(", isChecking=");
        tc5.m10157B(sb, this.f33457c, ", isUpdating=", this.f33458d, ", error=");
        return ov6.m8187o(sb, this.f33459e, ")");
    }

    public t69(boolean z, boolean z2, boolean z3, boolean z4, String str) {
        this.f33455a = z;
        this.f33456b = z2;
        this.f33457c = z3;
        this.f33458d = z4;
        this.f33459e = str;
    }
}
