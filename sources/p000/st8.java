package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class st8 {

    /* JADX INFO: renamed from: f */
    public static final st8 f32858f = new st8(false, 9205357640488583168L, 0.0f, co7.f4706i, false);

    /* JADX INFO: renamed from: a */
    public final boolean f32859a;

    /* JADX INFO: renamed from: b */
    public final long f32860b;

    /* JADX INFO: renamed from: c */
    public final float f32861c;

    /* JADX INFO: renamed from: d */
    public final co7 f32862d;

    /* JADX INFO: renamed from: e */
    public final boolean f32863e;

    public st8(boolean z, long j, float f, co7 co7Var, boolean z2) {
        this.f32859a = z;
        this.f32860b = j;
        this.f32861c = f;
        this.f32862d = co7Var;
        this.f32863e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st8)) {
            return false;
        }
        st8 st8Var = (st8) obj;
        return this.f32859a == st8Var.f32859a && nq5.m7691c(this.f32860b, st8Var.f32860b) && Float.compare(this.f32861c, st8Var.f32861c) == 0 && this.f32862d == st8Var.f32862d && this.f32863e == st8Var.f32863e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f32863e) + ((this.f32862d.hashCode() + ml1.m7213a(this.f32861c, tc5.m10161d(Boolean.hashCode(this.f32859a) * 31, 31, this.f32860b), 31)) * 31);
    }

    public final String toString() {
        String strM7697i = nq5.m7697i(this.f32860b);
        StringBuilder sb = new StringBuilder("TextFieldHandleState(visible=");
        sb.append(this.f32859a);
        sb.append(", position=");
        sb.append(strM7697i);
        sb.append(", lineHeight=");
        sb.append(this.f32861c);
        sb.append(", direction=");
        sb.append(this.f32862d);
        sb.append(", handlesCrossed=");
        return tc5.m10174q(sb, this.f32863e, ")");
    }
}
