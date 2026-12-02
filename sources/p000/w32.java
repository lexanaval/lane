package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w32 implements lc1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f38072a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f38073b;

    public /* synthetic */ w32(Object obj, byte b) {
        this.f38072a = b;
        this.f38073b = obj;
    }

    @Override // p000.lc1
    /* JADX INFO: renamed from: a */
    public final long mo4293a() {
        byte b = this.f38072a;
        Object obj = this.f38073b;
        switch (b) {
            case 0:
                x32 x32Var = (x32) obj;
                long j = ((sr7) x32Var.f39664B.f38073b).f32769c;
                if (j != 16) {
                    return j;
                }
                nr7 nr7Var = (nr7) z14.m12822v(x32Var, qr7.f29265a);
                if (nr7Var != null) {
                    long j2 = nr7Var.f24279a;
                    if (j2 != 16) {
                        return j2;
                    }
                }
                return ((bc1) z14.m12822v(x32Var, xl1.f40532a)).f2457a;
            default:
                return ((sr7) obj).f32769c;
        }
    }
}
