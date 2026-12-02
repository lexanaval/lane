package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g32 {

    /* JADX INFO: renamed from: i */
    public static final g32 f10424i;

    /* JADX INFO: renamed from: a */
    public final float f10425a;

    /* JADX INFO: renamed from: b */
    public final float f10426b;

    /* JADX INFO: renamed from: c */
    public final float f10427c;

    /* JADX INFO: renamed from: d */
    public final float f10428d;

    /* JADX INFO: renamed from: e */
    public final float f10429e;

    /* JADX INFO: renamed from: f */
    public final float f10430f;

    /* JADX INFO: renamed from: g */
    public final float f10431g;

    /* JADX INFO: renamed from: h */
    public final float f10432h;

    static {
        new g32(2.6f, 0.05f, 0.84f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f);
        f10424i = new g32(6.0f, 0.018f, 0.91f, 0.45f, 0.65f, 0.15f, 0.12f, 4096.0f);
    }

    public g32(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.f10425a = f;
        this.f10426b = f2;
        this.f10427c = f3;
        this.f10428d = f4;
        this.f10429e = f5;
        this.f10430f = f6;
        this.f10431g = f7;
        this.f10432h = f8;
        if (Math.abs(f) > Float.MAX_VALUE || f < 0.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (0.001f > f2 || f2 > 0.1f || 0.1f > f3 || f3 > 0.99f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (0.0f > f4 || f4 > 1.0f || 0.1f > f5 || f5 > 1.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (0.0f > f6 || f6 > 1.0f || 0.0f > f7 || f7 > 1.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
        if (Math.abs(f8) > Float.MAX_VALUE || f8 < 0.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g32)) {
            return false;
        }
        g32 g32Var = (g32) obj;
        return Float.compare(this.f10425a, g32Var.f10425a) == 0 && Float.compare(this.f10426b, g32Var.f10426b) == 0 && Float.compare(this.f10427c, g32Var.f10427c) == 0 && Float.compare(this.f10428d, g32Var.f10428d) == 0 && Float.compare(this.f10429e, g32Var.f10429e) == 0 && Float.compare(this.f10430f, g32Var.f10430f) == 0 && Float.compare(this.f10431g, g32Var.f10431g) == 0 && Float.compare(this.f10432h, g32Var.f10432h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f10432h) + ml1.m7213a(this.f10431g, ml1.m7213a(this.f10430f, ml1.m7213a(this.f10429e, ml1.m7213a(this.f10428d, ml1.m7213a(this.f10427c, ml1.m7213a(this.f10426b, Float.hashCode(this.f10425a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("DeformationIntensity(force=", this.f10425a, ", spring=", this.f10426b, ", damping=");
        ml1.m7234v(sbM7227o, this.f10427c, ", drag=", this.f10428d, ", footprintY=");
        ml1.m7234v(sbM7227o, this.f10429e, ", radialX=", this.f10430f, ", radialY=");
        sbM7227o.append(this.f10431g);
        sbM7227o.append(", referenceWidth=");
        sbM7227o.append(this.f10432h);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
