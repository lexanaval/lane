package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zs2 {

    /* JADX INFO: renamed from: a */
    public final float f43855a;

    /* JADX INFO: renamed from: b */
    public final ev2 f43856b;

    public zs2(float f, ev2 ev2Var) {
        this.f43855a = f;
        this.f43856b = ev2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zs2)) {
            return false;
        }
        zs2 zs2Var = (zs2) obj;
        return Float.compare(this.f43855a, zs2Var.f43855a) == 0 && z14.m12812k(this.f43856b, zs2Var.f43856b);
    }

    public final int hashCode() {
        return this.f43856b.hashCode() + (Float.hashCode(this.f43855a) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.f43855a + ", animationSpec=" + this.f43856b + ")";
    }
}
