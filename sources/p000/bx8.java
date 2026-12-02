package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bx8 {

    /* JADX INFO: renamed from: c */
    public static final bx8 f3419c = new bx8(2, false);

    /* JADX INFO: renamed from: d */
    public static final bx8 f3420d = new bx8(1, true);

    /* JADX INFO: renamed from: a */
    public final int f3421a;

    /* JADX INFO: renamed from: b */
    public final boolean f3422b;

    public bx8(int i, boolean z) {
        this.f3421a = i;
        this.f3422b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx8)) {
            return false;
        }
        bx8 bx8Var = (bx8) obj;
        return this.f3421a == bx8Var.f3421a && this.f3422b == bx8Var.f3422b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3422b) + (Integer.hashCode(this.f3421a) * 31);
    }

    public final String toString() {
        if (equals(f3419c)) {
            return "TextMotion.Static";
        }
        return equals(f3420d) ? "TextMotion.Animated" : "Invalid";
    }
}
