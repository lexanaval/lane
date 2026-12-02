package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y80 {

    /* JADX INFO: renamed from: i */
    public static final y80 f41497i = new y80(0.77f, 1.0f, 0.53f, 0.58f, 0.25f, 0.53f, 0.69f, 2400);

    /* JADX INFO: renamed from: a */
    public final float f41498a;

    /* JADX INFO: renamed from: b */
    public final float f41499b;

    /* JADX INFO: renamed from: c */
    public final float f41500c;

    /* JADX INFO: renamed from: d */
    public final float f41501d;

    /* JADX INFO: renamed from: e */
    public final float f41502e;

    /* JADX INFO: renamed from: f */
    public final float f41503f;

    /* JADX INFO: renamed from: g */
    public final float f41504g;

    /* JADX INFO: renamed from: h */
    public final short f41505h;

    static {
        new y80(0.46f, 0.78f, 0.3f, 0.82f, 0.13f, 0.7f, 0.6f, 2800);
        new y80(0.95f, 1.12f, 0.72f, 0.4f, 0.38f, 0.37f, 0.77f, 2600);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y80(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        this.f41498a = f;
        this.f41499b = f2;
        this.f41500c = f3;
        this.f41501d = f4;
        this.f41502e = f5;
        this.f41503f = f6;
        this.f41504g = f7;
        this.f41505h = i;
        if (0.0f > f || f > 1.0f || 0.0f > f2 || f2 > 2.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (0.0f > f3 || f3 > 1.0f || 0.0f > f4 || f4 > 1.0f || 0.0f > f5 || f5 > 1.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (0.0f > f6 || f6 > 1.0f || 0.25f > f7 || f7 > 1.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (i < 0 || i >= 6001) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static y80 m12502a(y80 y80Var, int i) {
        float f = y80Var.f41498a;
        float f2 = (i & 2) != 0 ? y80Var.f41499b : 0.8f;
        float f3 = y80Var.f41500c;
        float f4 = y80Var.f41501d;
        float f5 = y80Var.f41502e;
        float f6 = y80Var.f41503f;
        float f7 = y80Var.f41504g;
        short s = (i & 128) != 0 ? y80Var.f41505h : (short) 1200;
        y80Var.getClass();
        return new y80(f, f2, f3, f4, f5, f6, f7, s);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y80)) {
            return false;
        }
        y80 y80Var = (y80) obj;
        return Float.compare(this.f41498a, y80Var.f41498a) == 0 && Float.compare(this.f41499b, y80Var.f41499b) == 0 && Float.compare(this.f41500c, y80Var.f41500c) == 0 && Float.compare(this.f41501d, y80Var.f41501d) == 0 && Float.compare(this.f41502e, y80Var.f41502e) == 0 && Float.compare(this.f41503f, y80Var.f41503f) == 0 && Float.compare(this.f41504g, y80Var.f41504g) == 0 && this.f41505h == y80Var.f41505h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f41505h) + ml1.m7213a(this.f41504g, ml1.m7213a(this.f41503f, ml1.m7213a(this.f41502e, ml1.m7213a(this.f41501d, ml1.m7213a(this.f41500c, ml1.m7213a(this.f41499b, Float.hashCode(this.f41498a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("AtmosphereSettings(intensity=", this.f41498a, ", motionSpeed=", this.f41499b, ", warp=");
        ml1.m7234v(sbM7227o, this.f41500c, ", diffusion=", this.f41501d, ", grain=");
        ml1.m7234v(sbM7227o, this.f41502e, ", verticalFade=", this.f41503f, ", heightFraction=");
        sbM7227o.append(this.f41504g);
        sbM7227o.append(", transitionMillis=");
        sbM7227o.append((int) this.f41505h);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
