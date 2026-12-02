package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uc1 implements dw8 {

    /* JADX INFO: renamed from: a */
    public final long f35408a;

    public uc1(long j) {
        this.f35408a = j;
        if (j != 16) {
            return;
        }
        ty3.m10581a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // p000.dw8
    /* JADX INFO: renamed from: a */
    public final float mo2153a() {
        return bc1.m1006d(this.f35408a);
    }

    @Override // p000.dw8
    /* JADX INFO: renamed from: b */
    public final long mo2154b() {
        return this.f35408a;
    }

    @Override // p000.dw8
    /* JADX INFO: renamed from: c */
    public final o01 mo2155c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc1)) {
            return false;
        }
        long j = ((uc1) obj).f35408a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f35408a, j);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f35408a);
    }

    public final String toString() {
        return ml1.m7224l("ColorStyle(value=", bc1.m1011i(this.f35408a), ")");
    }
}
