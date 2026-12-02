package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ej5 {

    /* JADX INFO: renamed from: a */
    public final boolean f7838a;

    /* JADX INFO: renamed from: b */
    public final boolean f7839b;

    /* JADX INFO: renamed from: c */
    public final int f7840c;

    /* JADX INFO: renamed from: d */
    public final boolean f7841d;

    /* JADX INFO: renamed from: e */
    public final boolean f7842e;

    /* JADX INFO: renamed from: f */
    public final int f7843f;

    /* JADX INFO: renamed from: g */
    public final int f7844g;

    /* JADX INFO: renamed from: h */
    public p91 f7845h;

    public ej5(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2, int i3) {
        this.f7838a = z;
        this.f7839b = z2;
        this.f7840c = i;
        this.f7841d = z3;
        this.f7842e = z4;
        this.f7843f = i2;
        this.f7844g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ej5)) {
            return false;
        }
        ej5 ej5Var = (ej5) obj;
        return this.f7838a == ej5Var.f7838a && this.f7839b == ej5Var.f7839b && this.f7840c == ej5Var.f7840c && z14.m12812k(this.f7845h, ej5Var.f7845h) && this.f7841d == ej5Var.f7841d && this.f7842e == ej5Var.f7842e && this.f7843f == ej5Var.f7843f && this.f7844g == ej5Var.f7844g;
    }

    public final int hashCode() {
        int i = (((((this.f7838a ? 1 : 0) * 31) + (this.f7839b ? 1 : 0)) * 31) + this.f7840c) * 961;
        p91 p91Var = this.f7845h;
        return ((((((((((((i + (p91Var != null ? p91Var.hashCode() : 0)) * 961) + (this.f7841d ? 1 : 0)) * 31) + (this.f7842e ? 1 : 0)) * 31) + this.f7843f) * 31) + this.f7844g) * 31) - 1) * 31) - 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ej5.class.getSimpleName());
        sb.append("(");
        if (this.f7838a) {
            sb.append("launchSingleTop ");
        }
        if (this.f7839b) {
            sb.append("restoreState ");
        }
        int i = this.f7844g;
        int i2 = this.f7843f;
        if (i2 != -1 || i != -1) {
            sb.append("anim(enterAnim=0x");
            sb.append(Integer.toHexString(i2));
            sb.append(" exitAnim=0x");
            sb.append(Integer.toHexString(i));
            sb.append(" popEnterAnim=0xffffffff popExitAnim=0xffffffff)");
        }
        return sb.toString();
    }
}
