package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tp2 {

    /* JADX INFO: renamed from: b */
    public static final tp2 f34482b = new tp2(new a89((zs2) null, (sb8) null, (r71) null, (ex7) null, (LinkedHashMap) null, 127));

    /* JADX INFO: renamed from: a */
    public final a89 f34483a;

    public tp2(a89 a89Var) {
        this.f34483a = a89Var;
    }

    /* JADX INFO: renamed from: a */
    public final tp2 m10355a(tp2 tp2Var) {
        a89 a89Var = tp2Var.f34483a;
        zs2 zs2Var = a89Var.f369a;
        a89 a89Var2 = this.f34483a;
        if (zs2Var == null) {
            zs2Var = a89Var2.f369a;
        }
        sb8 sb8Var = a89Var.f370b;
        if (sb8Var == null) {
            sb8Var = a89Var2.f370b;
        }
        r71 r71Var = a89Var.f371c;
        if (r71Var == null) {
            r71Var = a89Var2.f371c;
        }
        ex7 ex7Var = a89Var.f372d;
        if (ex7Var == null) {
            ex7Var = a89Var2.f372d;
        }
        return new tp2(new a89(zs2Var, sb8Var, r71Var, ex7Var, s05.m9527z(a89Var2.f374f, a89Var.f374f), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tp2) && ((tp2) obj).f34483a.equals(this.f34483a);
    }

    public final int hashCode() {
        return this.f34483a.hashCode();
    }

    public final String toString() {
        if (equals(f34482b)) {
            return "EnterTransition.None";
        }
        a89 a89Var = this.f34483a;
        zs2 zs2Var = a89Var.f369a;
        String string = zs2Var != null ? zs2Var.toString() : null;
        sb8 sb8Var = a89Var.f370b;
        String string2 = sb8Var != null ? sb8Var.toString() : null;
        r71 r71Var = a89Var.f371c;
        String string3 = r71Var != null ? r71Var.toString() : null;
        ex7 ex7Var = a89Var.f372d;
        return ml1.m7225m(ml1.m7228p("EnterTransition: Fade - ", string, ", Slide - ", string2, ", Shrink - "), string3, ", Scale - ", ex7Var != null ? ex7Var.toString() : null, ", Veil - null");
    }
}
