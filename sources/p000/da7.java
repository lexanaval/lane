package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class da7 {

    /* JADX INFO: renamed from: d */
    public static final da7 f5780d = new da7(0.0f, new fb1(0.0f, 0.0f), 0);

    /* JADX INFO: renamed from: a */
    public final float f5781a;

    /* JADX INFO: renamed from: b */
    public final fb1 f5782b;

    /* JADX INFO: renamed from: c */
    public final int f5783c;

    public da7(float f, fb1 fb1Var, int i) {
        this.f5781a = f;
        this.f5782b = fb1Var;
        this.f5783c = i;
        if (Float.isNaN(f)) {
            fr2.m3618q("current must not be NaN");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da7)) {
            return false;
        }
        da7 da7Var = (da7) obj;
        return this.f5781a == da7Var.f5781a && z14.m12812k(this.f5782b, da7Var.f5782b) && this.f5783c == da7Var.f5783c;
    }

    public final int hashCode() {
        return ((this.f5782b.hashCode() + (Float.hashCode(this.f5781a) * 31)) * 31) + this.f5783c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.f5781a);
        sb.append(", range=");
        sb.append(this.f5782b);
        sb.append(", steps=");
        return tc5.m10171n(sb, this.f5783c, ")");
    }
}
