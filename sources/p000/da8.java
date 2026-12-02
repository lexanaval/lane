package p000;

import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class da8 implements pm5 {

    /* JADX INFO: renamed from: a */
    public final nv0 f5784a;

    /* JADX INFO: renamed from: b */
    public final Set f5785b;

    public da8(nv0 nv0Var) {
        this.f5784a = nv0Var;
        bp4 bp4VarM13037p = zl5.m13037p();
        a25.m52f(bp4VarM13037p, nv0Var);
        bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = bp4VarM13034m.listIterator(0);
        while (true) {
            ag3 ag3Var = (ag3) listIterator;
            if (!ag3Var.hasNext()) {
                break;
            }
            sq5 sq5VarMo4340d = ((qt2) ag3Var.next()).mo3284c().mo4340d();
            if (sq5VarMo4340d != null) {
                arrayList.add(sq5VarMo4340d);
            }
        }
        Set setM12046Y0 = xb1.m12046Y0(arrayList);
        this.f5785b = setM12046Y0;
        if (setM12046Y0.isEmpty()) {
            fr2.m3618q("Signed format must contain at least one field with a sign");
            throw null;
        }
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: a */
    public final sj1 mo43a() {
        this.f5784a.f24429a.mo3282a();
        return new sj1();
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: b */
    public final vy5 mo44b() {
        return vz4.m11196j(zl5.m13005E(new vy5(zl5.m13004D(new aa8(new pt3(this, (byte) 24), "sign for " + this.f5785b)), wn2.f38991i), this.f5784a.f24429a.mo3283b()));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof da8) {
            return this.f5784a.equals(((da8) obj).f5784a);
        }
        return false;
    }

    public final int hashCode() {
        return (this.f5784a.hashCode() * 31) + 1231;
    }

    public final String toString() {
        return "SignedFormatStructure(" + this.f5784a + ')';
    }
}
