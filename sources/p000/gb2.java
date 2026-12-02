package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gb2 implements Comparable {

    /* JADX INFO: renamed from: i */
    public final float f10801i;

    public /* synthetic */ gb2(float f) {
        this.f10801i = f;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ gb2 m3989a(float f) {
        return new gb2(f);
    }

    /* JADX INFO: renamed from: b */
    public static int m3990b(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m3991c(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    /* JADX INFO: renamed from: d */
    public static String m3992d(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return m3990b(this.f10801i, ((gb2) obj).f10801i);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gb2) {
            return Float.compare(this.f10801i, ((gb2) obj).f10801i) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f10801i);
    }

    public final String toString() {
        return m3992d(this.f10801i);
    }
}
