package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sr7 implements nx3 {

    /* JADX INFO: renamed from: a */
    public final boolean f32767a;

    /* JADX INFO: renamed from: b */
    public final float f32768b;

    /* JADX INFO: renamed from: c */
    public final long f32769c;

    public sr7(float f, long j, boolean z) {
        this.f32767a = z;
        this.f32768b = f;
        this.f32769c = j;
    }

    @Override // p000.nx3
    /* JADX INFO: renamed from: a */
    public final j32 mo3919a(ee5 ee5Var) {
        return new x32(ee5Var, this.f32767a, this.f32768b, new w32(this, (byte) 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr7)) {
            return false;
        }
        sr7 sr7Var = (sr7) obj;
        if (this.f32767a != sr7Var.f32767a || !gb2.m3991c(this.f32768b, sr7Var.f32768b)) {
            return false;
        }
        long j = sr7Var.f32769c;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f32769c, j);
    }

    @Override // p000.nx3
    public final int hashCode() {
        int iM7213a = ml1.m7213a(this.f32768b, Boolean.hashCode(this.f32767a) * 31, 961);
        int i = bc1.f2456j;
        return Long.hashCode(this.f32769c) + iM7213a;
    }
}
