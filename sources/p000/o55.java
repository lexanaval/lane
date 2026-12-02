package p000;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o55 {

    /* JADX INFO: renamed from: a */
    public final i75 f24849a;

    /* JADX INFO: renamed from: b */
    public final int f24850b;

    /* JADX INFO: renamed from: c */
    public final int f24851c;

    /* JADX INFO: renamed from: d */
    public final boolean f24852d;

    /* JADX INFO: renamed from: e */
    public final n55 f24853e;

    /* JADX INFO: renamed from: f */
    public final Bundle f24854f;

    public o55(i75 i75Var, int i, int i2, boolean z, n55 n55Var, Bundle bundle) {
        this.f24849a = i75Var;
        this.f24850b = i;
        this.f24851c = i2;
        this.f24852d = z;
        this.f24853e = n55Var;
        this.f24854f = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o55)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        o55 o55Var = (o55) obj;
        n55 n55Var = o55Var.f24853e;
        n55 n55Var2 = this.f24853e;
        return (n55Var2 == null && n55Var == null) ? this.f24849a.equals(o55Var.f24849a) : Objects.equals(n55Var2, n55Var);
    }

    public final int hashCode() {
        return Objects.hash(this.f24853e, this.f24849a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        i75 i75Var = this.f24849a;
        sb.append(i75Var.f13995a.f17393a);
        sb.append(", uid=");
        return tc5.m10171n(sb, i75Var.f13995a.f17395c, "}");
    }
}
