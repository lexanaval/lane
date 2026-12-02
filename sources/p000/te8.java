package p000;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class te8 extends o01 implements q14 {

    /* JADX INFO: renamed from: a */
    public final long f33868a;

    public te8(long j) {
        this.f33868a = j;
    }

    @Override // p000.o01
    /* JADX INFO: renamed from: a */
    public final void mo2272a(float f, long j, C0617qm c0617qm) {
        c0617qm.m8757h(1.0f);
        long jM1005c = this.f33868a;
        if (f != 1.0f) {
            jM1005c = bc1.m1005c(bc1.m1006d(jM1005c) * f, jM1005c);
        }
        c0617qm.m8759j(jM1005c);
        if (((Shader) c0617qm.f28971c) != null) {
            c0617qm.m8763n(null);
        }
    }

    @Override // p000.q14
    /* JADX INFO: renamed from: b */
    public final Object mo4656b(float f, Object obj) {
        if (obj == null) {
            int i = bc1.f2456j;
            obj = new te8(bc1.f2454h);
        }
        if (!(obj instanceof te8)) {
            return null;
        }
        return new te8(jo7.m5779B(this.f33868a, ((te8) obj).f33868a, f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te8)) {
            return false;
        }
        long j = ((te8) obj).f33868a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f33868a, j);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f33868a);
    }

    public final String toString() {
        return ml1.m7224l("SolidColor(value=", bc1.m1011i(this.f33868a), ")");
    }
}
