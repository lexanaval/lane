package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hp4 implements g48 {

    /* JADX INFO: renamed from: a */
    public final g48 f13159a;

    public hp4(g48 g48Var) {
        this.f13159a = g48Var;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: d */
    public final int mo3926d(String str) {
        str.getClass();
        Integer numM10762Z = ul8.m10762Z(str);
        if (numM10762Z != null) {
            return numM10762Z.intValue();
        }
        fr2.m3618q(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: e */
    public final yy4 mo536e() {
        return wl8.f38940e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp4)) {
            return false;
        }
        hp4 hp4Var = (hp4) obj;
        return z14.m12812k(this.f13159a, hp4Var.f13159a) && z14.m12812k(mo3220a(), hp4Var.mo3220a());
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: f */
    public final int mo3927f() {
        return 1;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: g */
    public final String mo3928g(int i) {
        return String.valueOf(i);
    }

    public final int hashCode() {
        return mo3220a().hashCode() + (this.f13159a.hashCode() * 31);
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: i */
    public final List mo3930i(int i) {
        if (i >= 0) {
            return wn2.f38991i;
        }
        b85.m944n(tc5.m10175r(i, "Illegal index ", ", "), mo3220a(), " expects only non-negative indices");
        return null;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: j */
    public final g48 mo537j(int i) {
        if (i >= 0) {
            return this.f13159a;
        }
        b85.m944n(tc5.m10175r(i, "Illegal index ", ", "), mo3220a(), " expects only non-negative indices");
        return null;
    }

    @Override // p000.g48
    /* JADX INFO: renamed from: k */
    public final boolean mo3931k(int i) {
        if (i >= 0) {
            return false;
        }
        b85.m944n(tc5.m10175r(i, "Illegal index ", ", "), mo3220a(), " expects only non-negative indices");
        return false;
    }

    public final String toString() {
        return mo3220a() + '(' + this.f13159a + ')';
    }
}
