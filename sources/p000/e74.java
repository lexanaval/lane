package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e74 implements b74 {

    /* JADX INFO: renamed from: a */
    public final b74 f7268a;

    public e74(b74 b74Var) {
        b74Var.getClass();
        this.f7268a = b74Var;
    }

    @Override // p000.b74
    /* JADX INFO: renamed from: a */
    public final boolean mo926a() {
        return this.f7268a.mo926a();
    }

    @Override // p000.b74
    /* JADX INFO: renamed from: b */
    public final List mo927b() {
        return this.f7268a.mo927b();
    }

    @Override // p000.b74
    /* JADX INFO: renamed from: c */
    public final r64 mo928c() {
        return this.f7268a.mo928c();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        e74 e74Var = obj instanceof e74 ? (e74) obj : null;
        b74 b74Var = e74Var != null ? e74Var.f7268a : null;
        b74 b74Var2 = this.f7268a;
        if (!z14.m12812k(b74Var2, b74Var)) {
            return false;
        }
        r64 r64VarMo928c = b74Var2.mo928c();
        if (r64VarMo928c instanceof p91) {
            b74 b74Var3 = obj instanceof b74 ? (b74) obj : null;
            r64 r64VarMo928c2 = b74Var3 != null ? b74Var3.mo928c() : null;
            if (r64VarMo928c2 != null && (r64VarMo928c2 instanceof p91)) {
                return a25.m59m((p91) r64VarMo928c).equals(a25.m59m((p91) r64VarMo928c2));
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7268a.hashCode();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.f7268a;
    }
}
