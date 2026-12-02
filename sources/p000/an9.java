package p000;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class an9 extends zm9 {
    public an9(jn9 jn9Var, WindowInsets windowInsets) {
        super(jn9Var, windowInsets);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: a */
    public jn9 mo430a() {
        return jn9.m5773c(null, this.f42074c.consumeDisplayCutout());
    }

    @Override // p000.ym9, p000.gn9
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an9)) {
            return false;
        }
        an9 an9Var = (an9) obj;
        return Objects.equals(this.f42074c, an9Var.f42074c) && Objects.equals(this.f42078g, an9Var.f42078g) && ym9.m12682M(this.f42079h, an9Var.f42079h);
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: h */
    public q92 mo431h() {
        DisplayCutout displayCutout = this.f42074c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new q92(displayCutout);
    }

    @Override // p000.gn9
    public int hashCode() {
        return this.f42074c.hashCode();
    }

    public an9(jn9 jn9Var, an9 an9Var) {
        super(jn9Var, an9Var);
    }
}
