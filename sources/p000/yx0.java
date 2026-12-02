package p000;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yx0 extends fc1 {

    /* JADX INFO: renamed from: b */
    public final long f42487b;

    /* JADX INFO: renamed from: c */
    public final int f42488c;

    /* JADX WARN: Illegal instructions before constructor call */
    public yx0(long j, int i) {
        ColorFilter porterDuffColorFilter;
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0688si.m9808g();
            porterDuffColorFilter = AbstractC0688si.m9805d(jo7.m5793P(j), C0823w5.m11358U(i));
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(jo7.m5793P(j), C0823w5.m11361X(i));
        }
        super(porterDuffColorFilter);
        this.f42487b = j;
        this.f42488c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yx0)) {
            return false;
        }
        yx0 yx0Var = (yx0) obj;
        long j = yx0Var.f42487b;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f42487b, j) && this.f42488c == yx0Var.f42488c;
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Integer.hashCode(this.f42488c) + (Long.hashCode(this.f42487b) * 31);
    }

    public final String toString() {
        return tc5.m10170m("BlendModeColorFilter(color=", bc1.m1011i(this.f42487b), ", blendMode=", l14.m6452G(this.f42488c), ")");
    }
}
