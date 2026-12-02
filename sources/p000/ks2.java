package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ks2 {

    /* JADX INFO: renamed from: b */
    public static final ks2 f18529b = new ks2(new a89((zs2) null, (sb8) null, (r71) null, (ex7) null, (LinkedHashMap) null, 127));

    /* JADX INFO: renamed from: c */
    public static final ks2 f18530c = new ks2(new a89((zs2) null, (sb8) null, (r71) null, (ex7) null, (LinkedHashMap) null, 95));

    /* JADX INFO: renamed from: a */
    public final a89 f18531a;

    public ks2(a89 a89Var) {
        this.f18531a = a89Var;
    }

    /* JADX INFO: renamed from: a */
    public final ks2 m6384a(ks2 ks2Var) {
        a89 a89Var = ks2Var.f18531a;
        zs2 zs2Var = a89Var.f369a;
        a89 a89Var2 = this.f18531a;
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
        return new ks2(new a89(zs2Var, sb8Var, r71Var, ex7Var, a89Var.f373e || a89Var2.f373e, s05.m9527z(a89Var2.f374f, a89Var.f374f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ks2) && ((ks2) obj).f18531a.equals(this.f18531a);
    }

    public final int hashCode() {
        return this.f18531a.hashCode();
    }

    public final String toString() {
        if (equals(f18529b)) {
            return "ExitTransition.None";
        }
        if (equals(f18530c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        a89 a89Var = this.f18531a;
        zs2 zs2Var = a89Var.f369a;
        String string = zs2Var != null ? zs2Var.toString() : null;
        sb8 sb8Var = a89Var.f370b;
        String string2 = sb8Var != null ? sb8Var.toString() : null;
        r71 r71Var = a89Var.f371c;
        String string3 = r71Var != null ? r71Var.toString() : null;
        ex7 ex7Var = a89Var.f372d;
        String string4 = ex7Var != null ? ex7Var.toString() : null;
        boolean z = a89Var.f373e;
        StringBuilder sbM7228p = ml1.m7228p("ExitTransition:  Fade - ", string, ",  Slide - ", string2, ",  Shrink - ");
        ml1.m7235w(sbM7228p, string3, ",  Scale - ", string4, ",  Veil - null,  KeepUntilTransitionsFinished - ");
        sbM7228p.append(z);
        return sbM7228p.toString();
    }
}
