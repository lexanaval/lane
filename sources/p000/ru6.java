package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ru6 {

    /* JADX INFO: renamed from: a */
    public final int f31155a;

    /* JADX INFO: renamed from: b */
    public final boolean f31156b;

    /* JADX INFO: renamed from: c */
    public final boolean f31157c;

    /* JADX INFO: renamed from: d */
    public final boolean f31158d;

    /* JADX INFO: renamed from: e */
    public final boolean f31159e;

    /* JADX INFO: renamed from: f */
    public final short f31160f;

    public ru6(boolean z, boolean z2, boolean z3, boolean z4) {
        we2 we2Var = AbstractC0841wn.f38968a;
        int i = !z ? 262152 : 262144;
        this.f31155a = z4 ? i : i | 512;
        this.f31156b = true;
        this.f31157c = z2;
        this.f31158d = z3;
        this.f31159e = true;
        this.f31160f = (short) 1002;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ru6)) {
            return false;
        }
        ru6 ru6Var = (ru6) obj;
        return this.f31155a == ru6Var.f31155a && this.f31156b == ru6Var.f31156b && this.f31157c == ru6Var.f31157c && this.f31158d == ru6Var.f31158d && this.f31159e == ru6Var.f31159e && this.f31160f == ru6Var.f31160f;
    }

    public final int hashCode() {
        return (((((Boolean.hashCode(this.f31159e) + wv8.m11683b(wv8.m11683b(wv8.m11683b(this.f31155a * 31, 31, this.f31156b), 31, this.f31157c), 31, this.f31158d)) * 31) + 1237) * 31) + this.f31160f) * 31;
    }

    public ru6(int i, boolean z, boolean z2) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0, (i & 4) != 0 ? true : z2, (i & 8) != 0);
    }
}
