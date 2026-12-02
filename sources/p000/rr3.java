package p000;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rr3 {

    /* JADX INFO: renamed from: a */
    public final Resources.Theme f31053a;

    /* JADX INFO: renamed from: b */
    public final int f31054b;

    public rr3(Resources.Theme theme, int i) {
        this.f31053a = theme;
        this.f31054b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr3)) {
            return false;
        }
        rr3 rr3Var = (rr3) obj;
        return z14.m12812k(this.f31053a, rr3Var.f31053a) && this.f31054b == rr3Var.f31054b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31054b) + (this.f31053a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(theme=" + this.f31053a + ", id=" + this.f31054b + ")";
    }
}
