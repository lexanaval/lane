package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qz5 extends c06 {

    /* JADX INFO: renamed from: c */
    public final float f29603c;

    /* JADX INFO: renamed from: d */
    public final float f29604d;

    /* JADX INFO: renamed from: e */
    public final float f29605e;

    /* JADX INFO: renamed from: f */
    public final float f29606f;

    public qz5(float f, float f2, float f3, float f4) {
        super(2);
        this.f29603c = f;
        this.f29604d = f2;
        this.f29605e = f3;
        this.f29606f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz5)) {
            return false;
        }
        qz5 qz5Var = (qz5) obj;
        return Float.compare(this.f29603c, qz5Var.f29603c) == 0 && Float.compare(this.f29604d, qz5Var.f29604d) == 0 && Float.compare(this.f29605e, qz5Var.f29605e) == 0 && Float.compare(this.f29606f, qz5Var.f29606f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f29606f) + ml1.m7213a(this.f29605e, ml1.m7213a(this.f29604d, Float.hashCode(this.f29603c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("ReflectiveCurveTo(x1=", this.f29603c, ", y1=", this.f29604d, ", x2=");
        sbM7227o.append(this.f29605e);
        sbM7227o.append(", y2=");
        sbM7227o.append(this.f29606f);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }
}
