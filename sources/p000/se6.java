package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class se6 {

    /* JADX INFO: renamed from: a */
    public final float f32181a;

    /* JADX INFO: renamed from: b */
    public final float f32182b;

    /* JADX INFO: renamed from: c */
    public final float f32183c;

    /* JADX INFO: renamed from: d */
    public final float f32184d;

    /* JADX INFO: renamed from: e */
    public final float f32185e;

    public se6(float f, float f2, float f3, float f4, float f5) {
        this.f32181a = f;
        this.f32182b = f2;
        this.f32183c = f3;
        this.f32184d = f4;
        this.f32185e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof se6)) {
            return false;
        }
        se6 se6Var = (se6) obj;
        return Float.compare(this.f32181a, se6Var.f32181a) == 0 && Float.compare(this.f32182b, se6Var.f32182b) == 0 && Float.compare(this.f32183c, se6Var.f32183c) == 0 && Float.compare(this.f32184d, se6Var.f32184d) == 0 && Float.compare(this.f32185e, se6Var.f32185e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f32185e) + ml1.m7213a(this.f32184d, ml1.m7213a(this.f32183c, ml1.m7213a(this.f32182b, Float.hashCode(this.f32181a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("PlayerLyricsInterludeFrame(opacity=", this.f32181a, ", scale=", this.f32182b, ", firstDotOpacity=");
        ml1.m7234v(sbM7227o, this.f32183c, ", secondDotOpacity=", this.f32184d, ", thirdDotOpacity=");
        sbM7227o.append(this.f32185e);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
