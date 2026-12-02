package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gy9 {

    /* JADX INFO: renamed from: a */
    public final C0590pw f11953a;

    /* JADX INFO: renamed from: b */
    public final kt2 f11954b;

    public /* synthetic */ gy9(C0590pw c0590pw, kt2 kt2Var) {
        this.f11953a = c0590pw;
        this.f11954b = kt2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gy9)) {
            return false;
        }
        gy9 gy9Var = (gy9) obj;
        return sd5.m9716B(this.f11953a, gy9Var.f11953a) && sd5.m9716B(this.f11954b, gy9Var.f11954b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11953a, this.f11954b});
    }

    public final String toString() {
        ep3 ep3Var = new ep3(this);
        ep3Var.m3121k(this.f11953a, "key");
        ep3Var.m3121k(this.f11954b, "feature");
        return ep3Var.toString();
    }
}
