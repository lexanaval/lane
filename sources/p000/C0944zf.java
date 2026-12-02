package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: zf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0944zf implements pm5 {

    /* JADX INFO: renamed from: a */
    public final rj1 f43266a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f43267b;

    public C0944zf(rj1 rj1Var, ArrayList arrayList) {
        this.f43266a = rj1Var;
        this.f43267b = arrayList;
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: a */
    public final sj1 mo43a() {
        return this.f43266a.mo43a();
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: b */
    public final vy5 mo44b() {
        bp4 bp4VarM13037p = zl5.m13037p();
        bp4VarM13037p.add(this.f43266a.mo44b());
        ArrayList arrayList = this.f43267b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bp4VarM13037p.add(((a23) obj).mo44b());
        }
        return new vy5(wn2.f38991i, zl5.m13034m(bp4VarM13037p));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0944zf)) {
            return false;
        }
        C0944zf c0944zf = (C0944zf) obj;
        return this.f43266a.equals(c0944zf.f43266a) && this.f43267b.equals(c0944zf.f43267b);
    }

    public final int hashCode() {
        return this.f43267b.hashCode() + (this.f43266a.hashCode() * 31);
    }

    public final String toString() {
        return "AlternativesParsing(" + this.f43267b + ')';
    }
}
