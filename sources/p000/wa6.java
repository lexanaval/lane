package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wa6 extends zo8 implements o83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ sa6 f38448m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f38449n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ boolean f38450o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ct7 f38451p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa6(ct7 ct7Var, nn1 nn1Var) {
        super(4, nn1Var);
        this.f38451p = ct7Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        wa6 wa6Var = new wa6(this.f38451p, (nn1) obj4);
        wa6Var.f38448m = (sa6) obj;
        wa6Var.f38449n = obj2;
        wa6Var.f38450o = zBooleanValue;
        return wa6Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        sa6 sa6Var = this.f38448m;
        Object obj2 = this.f38449n;
        boolean z = this.f38450o;
        yy4.m12769w(obj);
        List listM12040T0 = wn2.f38991i;
        if (obj2 != null && !z) {
            j39 j39VarM9709c = sa6Var.m9709c();
            List list = sa6Var.f32007a;
            int i = sa6Var.f32008b;
            if (j39VarM9709c != null) {
                s04 s04Var = new s04(i + 1, Math.min(zl5.m13046y(list), i + 3), 1);
                ArrayList arrayList = new ArrayList(yb1.m12566V(s04Var, 10));
                Iterator it = s04Var.iterator();
                while (((r04) it).f29677k) {
                    arrayList.add(((j39) list.get(((l04) it).nextInt())).f15651a);
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    String str = (String) obj3;
                    if (!nl8.m7654p0(str) && !str.equals(j39VarM9709c.f15651a)) {
                        arrayList2.add(obj3);
                    }
                }
                listM12040T0 = xb1.m12040T0(xb1.m12044X0(arrayList2));
            }
        }
        return new va6(obj2, listM12040T0);
    }
}
