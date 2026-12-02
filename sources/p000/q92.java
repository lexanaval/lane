package p000;

import android.os.Build;
import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q92 {

    /* JADX INFO: renamed from: a */
    public final DisplayCutout f28538a;

    public q92(DisplayCutout displayCutout) {
        this.f28538a = displayCutout;
    }

    /* JADX INFO: renamed from: a */
    public final nz3 m8687a() {
        return Build.VERSION.SDK_INT >= 30 ? nz3.m7782c(AbstractC0783v2.m10931e(this.f28538a)) : nz3.f24591e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q92.class != obj.getClass()) {
            return false;
        }
        return this.f28538a.equals(((q92) obj).f28538a);
    }

    public final int hashCode() {
        return this.f28538a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f28538a + "}";
    }
}
