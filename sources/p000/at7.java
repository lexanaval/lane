package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class at7 extends qe4 {

    /* JADX INFO: renamed from: c */
    public static final at7 f1644c = new at7("Undefined intrinsics block and it is required", 0);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte f1645b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at7(String str, byte b) {
        super(str);
        this.f1645b = b;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        switch (this.f1645b) {
            case 0:
                int size = list.size();
                xn2 xn2Var = xn2.f40641i;
                if (size == 0) {
                    return u15Var.mo7507T(nl1.m7605j(j), nl1.m7604i(j), xn2Var, new oa7((byte) 29));
                }
                if (size == 1) {
                    l36 l36VarMo30s = ((o15) list.get(0)).mo30s(j);
                    return u15Var.mo7507T(ol1.m8077g(l36VarMo30s.f19043i, j), ol1.m8076f(l36VarMo30s.f19044j, j), xn2Var, new C0077c0(l36VarMo30s, (byte) 17));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    l36 l36VarMo30s2 = ((o15) list.get(i)).mo30s(j);
                    iMax = Math.max(l36VarMo30s2.f19043i, iMax);
                    iMax2 = Math.max(l36VarMo30s2.f19044j, iMax2);
                    arrayList.add(l36VarMo30s2);
                }
                return u15Var.mo7507T(ol1.m8077g(iMax, j), ol1.m8076f(iMax2, j), xn2Var, new C0764uk(arrayList, (byte) 3));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
