package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s71 {

    /* JADX INFO: renamed from: a */
    public int f31716a;

    /* JADX INFO: renamed from: b */
    public int f31717b;

    /* JADX INFO: renamed from: c */
    public int f31718c;

    /* JADX INFO: renamed from: d */
    public int f31719d;

    /* JADX INFO: renamed from: e */
    public boolean f31720e;

    public s71(boolean z, int i, int i2, int i3, int i4) {
        this.f31716a = i;
        this.f31717b = i2;
        this.f31718c = i3;
        this.f31719d = i4;
        this.f31720e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s71)) {
            return false;
        }
        s71 s71Var = (s71) obj;
        return this.f31716a == s71Var.f31716a && this.f31717b == s71Var.f31717b && this.f31718c == s71Var.f31718c && this.f31719d == s71Var.f31719d && this.f31720e == s71Var.f31720e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31720e) + tc5.m10160c(this.f31719d, tc5.m10160c(this.f31718c, tc5.m10160c(this.f31717b, Integer.hashCode(this.f31716a) * 31, 31), 31), 31);
    }

    public final String toString() {
        int i = this.f31716a;
        int i2 = this.f31717b;
        int i3 = this.f31718c;
        int i4 = this.f31719d;
        boolean z = this.f31720e;
        StringBuilder sbM10178u = tc5.m10178u("Change(preStart=", i, ", preEnd=", i2, ", originalStart=");
        sbM10178u.append(i3);
        sbM10178u.append(", originalEnd=");
        sbM10178u.append(i4);
        sbM10178u.append(", isFromHardwareSource=");
        return tc5.m10174q(sbM10178u, z, ")");
    }
}
