package p000;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wp7 {

    /* JADX INFO: renamed from: a */
    public final Resources f39118a;

    /* JADX INFO: renamed from: b */
    public final Resources.Theme f39119b;

    public wp7(Resources resources, Resources.Theme theme) {
        this.f39118a = resources;
        this.f39119b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wp7.class == obj.getClass()) {
            wp7 wp7Var = (wp7) obj;
            if (this.f39118a.equals(wp7Var.f39118a) && Objects.equals(this.f39119b, wp7Var.f39119b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f39118a, this.f39119b);
    }
}
