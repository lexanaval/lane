package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ux5 {

    /* JADX INFO: renamed from: a */
    public final C0840wm f36254a;

    /* JADX INFO: renamed from: b */
    public final int f36255b;

    /* JADX INFO: renamed from: c */
    public final int f36256c;

    public ux5(C0840wm c0840wm, int i, int i2) {
        this.f36254a = c0840wm;
        this.f36255b = i;
        this.f36256c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ux5) {
            ux5 ux5Var = (ux5) obj;
            if (this.f36254a == ux5Var.f36254a && this.f36255b == ux5Var.f36255b && this.f36256c == ux5Var.f36256c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36256c) + tc5.m10160c(this.f36255b, this.f36254a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.f36254a);
        sb.append(", startIndex=");
        sb.append(this.f36255b);
        sb.append(", endIndex=");
        return tc5.m10171n(sb, this.f36256c, ")");
    }
}
