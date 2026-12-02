package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class eo9 {

    /* JADX INFO: renamed from: a */
    public final float f8142a;

    /* JADX INFO: renamed from: b */
    public final int f8143b;

    /* JADX INFO: renamed from: c */
    public final boolean f8144c;

    /* JADX INFO: renamed from: d */
    public final float f8145d;

    /* JADX INFO: renamed from: e */
    public final float f8146e;

    /* JADX INFO: renamed from: f */
    public final float f8147f;

    /* JADX INFO: renamed from: g */
    public final float f8148g;

    /* JADX INFO: renamed from: h */
    public final float f8149h;

    /* JADX INFO: renamed from: i */
    public final float f8150i;

    /* JADX INFO: renamed from: j */
    public final float f8151j;

    /* JADX INFO: renamed from: k */
    public final float f8152k;

    public eo9(float f, int i, boolean z, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f8142a = f;
        this.f8143b = i;
        this.f8144c = z;
        this.f8145d = f2;
        this.f8146e = f3;
        this.f8147f = f4;
        this.f8148g = f5;
        this.f8149h = f6;
        this.f8150i = f7;
        this.f8151j = f8;
        this.f8152k = f9;
    }

    /* JADX INFO: renamed from: a */
    public static eo9 m3060a(eo9 eo9Var, float f) {
        float f2 = eo9Var.f8142a;
        int i = eo9Var.f8143b;
        boolean z = eo9Var.f8144c;
        float f3 = eo9Var.f8146e;
        float f4 = eo9Var.f8147f;
        float f5 = eo9Var.f8148g;
        float f6 = eo9Var.f8149h;
        float f7 = eo9Var.f8150i;
        float f8 = eo9Var.f8151j;
        float f9 = eo9Var.f8152k;
        eo9Var.getClass();
        return new eo9(f2, i, z, f, f3, f4, f5, f6, f7, f8, f9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eo9)) {
            return false;
        }
        eo9 eo9Var = (eo9) obj;
        return Float.compare(this.f8142a, eo9Var.f8142a) == 0 && this.f8143b == eo9Var.f8143b && this.f8144c == eo9Var.f8144c && Float.compare(this.f8145d, eo9Var.f8145d) == 0 && Float.compare(this.f8146e, eo9Var.f8146e) == 0 && Float.compare(this.f8147f, eo9Var.f8147f) == 0 && Float.compare(this.f8148g, eo9Var.f8148g) == 0 && Float.compare(this.f8149h, eo9Var.f8149h) == 0 && Float.compare(this.f8150i, eo9Var.f8150i) == 0 && Float.compare(this.f8151j, eo9Var.f8151j) == 0 && Float.compare(this.f8152k, eo9Var.f8152k) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8152k) + ml1.m7213a(this.f8151j, ml1.m7213a(this.f8150i, ml1.m7213a(this.f8149h, ml1.m7213a(this.f8148g, ml1.m7213a(this.f8147f, ml1.m7213a(this.f8146e, ml1.m7213a(this.f8145d, wv8.m11683b(tc5.m10160c(this.f8143b, Float.hashCode(this.f8142a) * 31, 31), 31, this.f8144c), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WinterFrame(seconds=");
        sb.append(this.f8142a);
        sb.append(", variant=");
        sb.append(this.f8143b);
        sb.append(", reduced=");
        sb.append(this.f8144c);
        sb.append(", alpha=");
        sb.append(this.f8145d);
        sb.append(", reveal=");
        ml1.m7234v(sb, this.f8146e, ", lights=", this.f8147f, ", snow=");
        ml1.m7234v(sb, this.f8148g, ", x=", this.f8149h, ", ground=");
        ml1.m7234v(sb, this.f8150i, ", height=", this.f8151j, ", camera=");
        sb.append(this.f8152k);
        sb.append(")");
        return sb.toString();
    }
}
