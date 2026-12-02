package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jt7 {

    /* JADX INFO: renamed from: a */
    public final float f16770a;

    /* JADX INFO: renamed from: b */
    public final float f16771b;

    /* JADX INFO: renamed from: c */
    public final float f16772c;

    /* JADX INFO: renamed from: d */
    public final float f16773d;

    /* JADX INFO: renamed from: e */
    public final long f16774e;

    /* JADX INFO: renamed from: f */
    public final long f16775f;

    /* JADX INFO: renamed from: g */
    public final long f16776g;

    /* JADX INFO: renamed from: h */
    public final long f16777h;

    static {
        f95.m3336d(0.0f, 0.0f, 0.0f, 0.0f, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
    }

    public jt7(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.f16770a = f;
        this.f16771b = f2;
        this.f16772c = f3;
        this.f16773d = f4;
        this.f16774e = j;
        this.f16775f = j2;
        this.f16776g = j3;
        this.f16777h = j4;
    }

    /* JADX INFO: renamed from: a */
    public final float m5880a() {
        return this.f16773d - this.f16771b;
    }

    /* JADX INFO: renamed from: b */
    public final float m5881b() {
        return this.f16772c - this.f16770a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jt7)) {
            return false;
        }
        jt7 jt7Var = (jt7) obj;
        return Float.compare(this.f16770a, jt7Var.f16770a) == 0 && Float.compare(this.f16771b, jt7Var.f16771b) == 0 && Float.compare(this.f16772c, jt7Var.f16772c) == 0 && Float.compare(this.f16773d, jt7Var.f16773d) == 0 && hz0.m4780n0(this.f16774e, jt7Var.f16774e) && hz0.m4780n0(this.f16775f, jt7Var.f16775f) && hz0.m4780n0(this.f16776g, jt7Var.f16776g) && hz0.m4780n0(this.f16777h, jt7Var.f16777h);
    }

    public final int hashCode() {
        return Long.hashCode(this.f16777h) + tc5.m10161d(tc5.m10161d(tc5.m10161d(ml1.m7213a(this.f16773d, ml1.m7213a(this.f16772c, ml1.m7213a(this.f16771b, Float.hashCode(this.f16770a) * 31, 31), 31), 31), 31, this.f16774e), 31, this.f16775f), 31, this.f16776g);
    }

    public final String toString() {
        String strM7563n0 = ni0.m7563n0(this.f16770a);
        String strM7563n1 = ni0.m7563n0(this.f16771b);
        String strM7563n2 = ni0.m7563n0(this.f16772c);
        String strM7563n3 = ni0.m7563n0(this.f16773d);
        StringBuilder sb = new StringBuilder();
        sb.append(strM7563n0);
        sb.append(", ");
        sb.append(strM7563n1);
        sb.append(", ");
        sb.append(strM7563n2);
        String strM8187o = ov6.m8187o(sb, ", ", strM7563n3);
        long j = this.f16774e;
        long j2 = this.f16775f;
        boolean zM4780n0 = hz0.m4780n0(j, j2);
        long j3 = this.f16776g;
        long j4 = this.f16777h;
        if (zM4780n0 && hz0.m4780n0(j2, j3) && hz0.m4780n0(j3, j4)) {
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
                return tc5.m10170m("RoundRect(rect=", strM8187o, ", radius=", ni0.m7563n0(Float.intBitsToFloat(i)), ")");
            }
            String strM7563n4 = ni0.m7563n0(Float.intBitsToFloat(i));
            return ov6.m8187o(ml1.m7228p("RoundRect(rect=", strM8187o, ", x=", strM7563n4, ", y="), ni0.m7563n0(Float.intBitsToFloat(i2)), ")");
        }
        String strM4745F0 = hz0.m4745F0(j);
        String strM4745F1 = hz0.m4745F0(j2);
        String strM4745F2 = hz0.m4745F0(j3);
        String strM4745F3 = hz0.m4745F0(j4);
        StringBuilder sbM7228p = ml1.m7228p("RoundRect(rect=", strM8187o, ", topLeft=", strM4745F0, ", topRight=");
        ml1.m7235w(sbM7228p, strM4745F1, ", bottomRight=", strM4745F2, ", bottomLeft=");
        return ov6.m8187o(sbM7228p, strM4745F3, ")");
    }
}
