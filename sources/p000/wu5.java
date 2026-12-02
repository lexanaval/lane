package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wu5 implements pm5 {

    /* JADX INFO: renamed from: a */
    public final String f39312a;

    /* JADX INFO: renamed from: b */
    public final rj1 f39313b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f39314c;

    public wu5(String str, rj1 rj1Var) {
        this.f39312a = str;
        this.f39313b = rj1Var;
        bp4 bp4VarM13037p = zl5.m13037p();
        a25.m52f(bp4VarM13037p, rj1Var);
        bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
        ArrayList arrayList = new ArrayList(yb1.m12566V(bp4VarM13034m, 10));
        ListIterator listIterator = bp4VarM13034m.listIterator(0);
        while (true) {
            ag3 ag3Var = (ag3) listIterator;
            if (!ag3Var.hasNext()) {
                break;
            } else {
                arrayList.add(((qt2) ag3Var.next()).mo3284c());
            }
        }
        List<AbstractC0263h0> listM12040T0 = xb1.m12040T0(xb1.m12044X0(arrayList));
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM12040T0, 10));
        for (AbstractC0263h0 abstractC0263h0 : listM12040T0) {
            abstractC0263h0.getClass();
            Object objMo4338b = abstractC0263h0.mo4338b();
            if (objMo4338b == null) {
                b85.m950t(abstractC0263h0.mo4339c(), "' does not define a default value", "The field '");
                throw null;
            }
            arrayList2.add(new vu5(abstractC0263h0.mo4337a(), objMo4338b));
        }
        this.f39314c = arrayList2;
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: a */
    public final sj1 mo43a() {
        Object ak1Var;
        sj1 sj1VarMo43a = this.f39313b.mo43a();
        ArrayList arrayList = this.f39314c;
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vu5 vu5Var = (vu5) obj;
            arrayList2.add(new df1(vu5Var.f37594b, new bt5(1, vu5Var.f37593a, pa7.class, "getter", "getter(Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 3)));
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        i99 i99Var = i99.f14117a;
        if (zIsEmpty) {
            ak1Var = i99Var;
        } else {
            ak1Var = arrayList2.size() == 1 ? (bv6) xb1.m12029I0(arrayList2) : new ak1(arrayList2);
        }
        if (ak1Var instanceof i99) {
            return new sj1();
        }
        zl5.m13005E(new ox5(new bt5(1, ak1Var, bv6.class, "test", "test(Ljava/lang/Object;)Z", 0, (byte) 4), new sj1()), new ox5(new bt5(1, i99Var, i99.class, "test", "test(Ljava/lang/Object;)Z", 0, (byte) 5), sj1VarMo43a));
        return new sj1();
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: b */
    public final vy5 mo44b() {
        vy5 vy5VarMo44b = this.f39313b.mo44b();
        vy5 vy5VarMo44b2 = new jl1(this.f39312a).mo44b();
        boolean zIsEmpty = this.f39314c.isEmpty();
        wn2 wn2Var = wn2.f38991i;
        return new vy5(wn2Var, zl5.m13005E(vy5VarMo44b, vz4.m11196j(zl5.m13005E(vy5VarMo44b2, new vy5(zIsEmpty ? wn2Var : zl5.m13004D(new sb9(new oy4(this, (byte) 11))), wn2Var)))));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wu5)) {
            return false;
        }
        wu5 wu5Var = (wu5) obj;
        return this.f39312a.equals(wu5Var.f39312a) && this.f39313b.equals(wu5Var.f39313b);
    }

    public final int hashCode() {
        return this.f39313b.hashCode() + (this.f39312a.hashCode() * 31);
    }

    public final String toString() {
        return "Optional(" + this.f39312a + ", " + this.f39313b + ')';
    }
}
