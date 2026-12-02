package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class rj1 implements a23 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f30629a;

    public rj1(ArrayList arrayList) {
        this.f30629a = arrayList;
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: a */
    public sj1 mo43a() {
        ArrayList arrayList = this.f30629a;
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((pm5) obj).mo43a());
        }
        return arrayList2.size() == 1 ? (sj1) xb1.m12029I0(arrayList2) : new sj1();
    }

    @Override // p000.a23
    /* JADX INFO: renamed from: b */
    public vy5 mo44b() {
        ArrayList arrayList = this.f30629a;
        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((pm5) obj).mo44b());
        }
        return vz4.m11196j(arrayList2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rj1) {
            return this.f30629a.equals(((rj1) obj).f30629a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f30629a.hashCode();
    }

    public final String toString() {
        return tc5.m10172o(new StringBuilder("ConcatenatedFormatStructure("), xb1.m12066q0(this.f30629a, ", ", null, null, null, 62), ')');
    }
}
