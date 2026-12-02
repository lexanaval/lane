package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class io4 {

    /* JADX INFO: renamed from: b */
    public static final float f14934b;

    /* JADX INFO: renamed from: c */
    public static final float f14935c;

    /* JADX INFO: renamed from: d */
    public static final float f14936d;

    /* JADX INFO: renamed from: a */
    public final float f14937a;

    static {
        m5229a(0.0f);
        m5229a(0.5f);
        f14934b = 0.5f;
        m5229a(-1.0f);
        f14935c = -1.0f;
        m5229a(1.0f);
        f14936d = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public static void m5229a(float f) {
        if ((0.0f > f || f > 1.0f) && f != -1.0f) {
            ty3.m10582b("topRatio should be in [0..1] range or -1");
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m5230b(float f) {
        if (f == 0.0f) {
            return "LineHeightStyle.Alignment.Top";
        }
        if (f == f14934b) {
            return "LineHeightStyle.Alignment.Center";
        }
        if (f == f14935c) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        return f == f14936d ? "LineHeightStyle.Alignment.Bottom" : ov6.m8184l(f, "LineHeightStyle.Alignment(topPercentage = ", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof io4) {
            return Float.compare(this.f14937a, ((io4) obj).f14937a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14937a);
    }

    public final String toString() {
        return m5230b(this.f14937a);
    }
}
