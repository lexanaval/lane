package p000;

import android.graphics.LightingColorFilter;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bo4 extends fc1 {

    /* JADX INFO: renamed from: b */
    public final long f3024b;

    /* JADX INFO: renamed from: c */
    public final long f3025c;

    public bo4(long j, long j2) {
        super(new LightingColorFilter(jo7.m5793P(j), jo7.m5793P(j2)));
        this.f3024b = j;
        this.f3025c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bo4)) {
            return false;
        }
        bo4 bo4Var = (bo4) obj;
        long j = bo4Var.f3024b;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f3024b, j) && ua9.m10669a(this.f3025c, bo4Var.f3025c);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f3025c) + (Long.hashCode(this.f3024b) * 31);
    }

    public final String toString() {
        return tc5.m10170m("LightingColorFilter(multiply=", bc1.m1011i(this.f3024b), ", add=", bc1.m1011i(this.f3025c), ")");
    }
}
