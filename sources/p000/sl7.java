package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sl7 extends y95 {

    /* JADX INFO: renamed from: c */
    public final y95 f32519c;

    /* JADX INFO: renamed from: d */
    public final int f32520d;

    public sl7(y95 y95Var, int i) {
        this.f32519c = y95Var;
        this.f32520d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sl7)) {
            return false;
        }
        sl7 sl7Var = (sl7) obj;
        return sl7Var.f32519c.equals(this.f32519c) && sl7Var.f32520d == this.f32520d;
    }

    public final int hashCode() {
        return this.f32519c.hashCode() + (this.f32520d * 31);
    }
}
