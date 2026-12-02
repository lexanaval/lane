package p000;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p71 {

    /* JADX INFO: renamed from: c */
    public static final p71 f26894c = new p71(xb1.m12046Y0(new ArrayList()), null);

    /* JADX INFO: renamed from: a */
    public final Set f26895a;

    /* JADX INFO: renamed from: b */
    public final e65 f26896b;

    public p71(Set set, e65 e65Var) {
        this.f26895a = set;
        this.f26896b = e65Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p71)) {
            return false;
        }
        p71 p71Var = (p71) obj;
        return p71Var.f26895a.equals(this.f26895a) && z14.m12812k(p71Var.f26896b, this.f26896b);
    }

    public final int hashCode() {
        int iM8175c = ov6.m8175c(this.f26895a, 1517, 41);
        e65 e65Var = this.f26896b;
        return iM8175c + (e65Var != null ? e65Var.hashCode() : 0);
    }
}
