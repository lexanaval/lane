package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vc6 {

    /* JADX INFO: renamed from: a */
    public final long f36854a;

    /* JADX INFO: renamed from: b */
    public final Object f36855b;

    /* JADX INFO: renamed from: c */
    public final Object f36856c;

    /* JADX INFO: renamed from: d */
    public final float f36857d;

    /* JADX INFO: renamed from: e */
    public final float f36858e;

    /* JADX INFO: renamed from: f */
    public final float f36859f;

    /* JADX INFO: renamed from: g */
    public final float f36860g;

    public vc6(long j, Object obj, Object obj2, float f, float f2, float f3, float f4) {
        obj.getClass();
        this.f36854a = j;
        this.f36855b = obj;
        this.f36856c = obj2;
        this.f36857d = f;
        this.f36858e = f2;
        this.f36859f = f3;
        this.f36860g = f4;
    }

    /* JADX INFO: renamed from: a */
    public static vc6 m10999a(vc6 vc6Var, Object obj, float f, float f2, float f3, float f4, int i) {
        long j = vc6Var.f36854a;
        Object obj2 = vc6Var.f36855b;
        if ((i & 4) != 0) {
            obj = vc6Var.f36856c;
        }
        Object obj3 = obj;
        if ((i & 8) != 0) {
            f = vc6Var.f36857d;
        }
        float f5 = f;
        if ((i & 16) != 0) {
            f2 = vc6Var.f36858e;
        }
        float f6 = f2;
        if ((i & 32) != 0) {
            f3 = vc6Var.f36859f;
        }
        float f7 = f3;
        if ((i & 64) != 0) {
            f4 = vc6Var.f36860g;
        }
        vc6Var.getClass();
        obj2.getClass();
        return new vc6(j, obj2, obj3, f5, f6, f7, f4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vc6)) {
            return false;
        }
        vc6 vc6Var = (vc6) obj;
        return this.f36854a == vc6Var.f36854a && z14.m12812k(this.f36855b, vc6Var.f36855b) && z14.m12812k(this.f36856c, vc6Var.f36856c) && Float.compare(this.f36857d, vc6Var.f36857d) == 0 && Float.compare(this.f36858e, vc6Var.f36858e) == 0 && Float.compare(this.f36859f, vc6Var.f36859f) == 0 && Float.compare(this.f36860g, vc6Var.f36860g) == 0;
    }

    public final int hashCode() {
        int iHashCode = (this.f36855b.hashCode() + (Long.hashCode(this.f36854a) * 31)) * 31;
        Object obj = this.f36856c;
        return Float.hashCode(this.f36860g) + ml1.m7213a(this.f36859f, ml1.m7213a(this.f36858e, ml1.m7213a(this.f36857d, (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "PlayerContentLayer(id=" + this.f36854a + ", contentKey=" + this.f36855b + ", content=" + this.f36856c + ", startAlpha=" + this.f36857d + ", endAlpha=" + this.f36858e + ", startOffset=" + this.f36859f + ", endOffset=" + this.f36860g + ")";
    }
}
