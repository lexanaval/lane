package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ds1 {

    /* JADX INFO: renamed from: a */
    public final long f6610a;

    /* JADX INFO: renamed from: b */
    public final float f6611b;

    /* JADX INFO: renamed from: c */
    public final boolean f6612c;

    public ds1(float f, long j, boolean z) {
        this.f6610a = j;
        this.f6611b = f;
        this.f6612c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ds1)) {
            return false;
        }
        ds1 ds1Var = (ds1) obj;
        return ib8.m4952a(this.f6610a, ds1Var.f6610a) && Float.compare(this.f6611b, ds1Var.f6611b) == 0 && this.f6612c == ds1Var.f6612c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f6612c) + ml1.m7213a(this.f6611b, Long.hashCode(this.f6610a) * 31, 31);
    }

    public final String toString() {
        String strM4958g = ib8.m4958g(this.f6610a);
        StringBuilder sb = new StringBuilder("CropImageMetadata(size=");
        sb.append(strM4958g);
        sb.append(", exifRotation=");
        sb.append(this.f6611b);
        sb.append(", isFlipped=");
        return tc5.m10174q(sb, this.f6612c, ")");
    }
}
