package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class za5 {

    /* JADX INFO: renamed from: a */
    public final List f43086a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f43087b;

    /* JADX INFO: renamed from: c */
    public final List f43088c = zl5.m13005E(Float.valueOf(0.1f), Float.valueOf(0.08f), Float.valueOf(0.15f), Float.valueOf(0.06f));

    /* JADX INFO: renamed from: d */
    public final ArrayList f43089d;

    public za5(List list, LinkedHashMap linkedHashMap) {
        this.f43086a = list;
        this.f43087b = linkedHashMap;
        s04 s04VarM13045x = zl5.m13045x(list);
        ArrayList arrayList = new ArrayList(yb1.m12566V(s04VarM13045x, 10));
        Iterator it = s04VarM13045x.iterator();
        while (((r04) it).f29677k) {
            int iNextInt = ((l04) it).nextInt();
            float f = 0.0f;
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (List list2 : this.f43087b.values()) {
                f += ((na4) list2.get(iNextInt)).f23479a;
                f2 += ((na4) list2.get(iNextInt)).f23480b;
                f3 += ((na4) list2.get(iNextInt)).f23481c;
            }
            arrayList.add(new na4(f / this.f43087b.size(), f2 / this.f43087b.size(), f3 / this.f43087b.size()));
        }
        this.f43089d = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static na4 m12907a(na4 na4Var, na4 na4Var2, float f) {
        float f2 = na4Var.f23479a;
        float fM8174b = ov6.m8174b(na4Var2.f23479a, f2, f, f2);
        float f3 = na4Var.f23480b;
        float fM8174b2 = ov6.m8174b(na4Var2.f23480b, f3, f, f3);
        float f4 = na4Var.f23481c;
        return new na4(fM8174b, fM8174b2, ov6.m8174b(na4Var2.f23481c, f4, f, f4));
    }
}
