package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bw3 {

    /* JADX INFO: renamed from: a */
    public final boolean f3338a;

    /* JADX INFO: renamed from: b */
    public final boolean f3339b;

    /* JADX INFO: renamed from: c */
    public final String f3340c;

    public /* synthetic */ bw3(int i, String str) {
        this((i & 4) != 0 ? null : str, false, (i & 2) != 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw3)) {
            return false;
        }
        bw3 bw3Var = (bw3) obj;
        return this.f3338a == bw3Var.f3338a && this.f3339b == bw3Var.f3339b && z14.m12812k(this.f3340c, bw3Var.f3340c);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(Boolean.hashCode(this.f3338a) * 31, 31, this.f3339b);
        String str = this.f3340c;
        return iM11683b + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImportWebNavigationState(canGoBack=");
        sb.append(this.f3338a);
        sb.append(", loading=");
        sb.append(this.f3339b);
        sb.append(", errorMessage=");
        return ov6.m8187o(sb, this.f3340c, ")");
    }

    public bw3(String str, boolean z, boolean z2) {
        this.f3338a = z;
        this.f3339b = z2;
        this.f3340c = str;
    }
}
