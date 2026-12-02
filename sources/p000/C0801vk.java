package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: vk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0801vk implements s15 {

    /* JADX INFO: renamed from: b */
    public static final C0801vk f37194b = new C0801vk(0);

    /* JADX INFO: renamed from: c */
    public static final C0801vk f37195c = new C0801vk(1);

    /* JADX INFO: renamed from: d */
    public static final C0801vk f37196d = new C0801vk(2);

    /* JADX INFO: renamed from: e */
    public static final C0801vk f37197e = new C0801vk(3);

    /* JADX INFO: renamed from: f */
    public static final C0801vk f37198f = new C0801vk(4);

    /* JADX INFO: renamed from: g */
    public static final yf2 f37199g = new yf2((byte) 27);

    /* JADX INFO: renamed from: h */
    public static final C0801vk f37200h = new C0801vk(5);

    /* JADX INFO: renamed from: i */
    public static final C0801vk f37201i = new C0801vk(6);

    /* JADX INFO: renamed from: j */
    public static final C0801vk f37202j = new C0801vk(7);

    /* JADX INFO: renamed from: k */
    public static final C0801vk f37203k = new C0801vk(8);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f37204a;

    public /* synthetic */ C0801vk(byte b) {
        this.f37204a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        byte b = this.f37204a;
        byte b2 = 0;
        xn2 xn2Var = xn2.f40641i;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int iM7605j = 0;
                int iM7604i = 0;
                for (int i = 0; i < size; i++) {
                    l36 l36VarMo30s = ((o15) list.get(i)).mo30s(j);
                    iM7605j = Math.max(iM7605j, l36VarMo30s.f19043i);
                    iM7604i = Math.max(iM7604i, l36VarMo30s.f19044j);
                    arrayList.add(l36VarMo30s);
                }
                if (list.isEmpty()) {
                    iM7605j = nl1.m7605j(j);
                    iM7604i = nl1.m7604i(j);
                }
                return u15Var.mo7507T(iM7605j, iM7604i, xn2Var, new C0764uk(arrayList, (byte) 0));
            case 1:
                int size2 = list.size();
                if (size2 == 0) {
                    return u15Var.mo7507T(0, 0, xn2Var, C0767un.f35895j);
                }
                if (size2 == 1) {
                    l36 l36VarMo30s2 = ((o15) list.get(0)).mo30s(j);
                    return u15Var.mo7507T(l36VarMo30s2.f19043i, l36VarMo30s2.f19044j, xn2Var, new C0804vn(l36VarMo30s2, b2));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                while (b2 < size3) {
                    l36 l36VarMo30s3 = ((o15) list.get(b2)).mo30s(j);
                    iMax = Math.max(iMax, l36VarMo30s3.f19043i);
                    iMax2 = Math.max(iMax2, l36VarMo30s3.f19044j);
                    arrayList2.add(l36VarMo30s3);
                    b2++;
                }
                return u15Var.mo7507T(iMax, iMax2, xn2Var, new C0273ha(arrayList2, (byte) 1));
            case 2:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i2 = 0; i2 < size4; i2++) {
                    arrayList3.add(((o15) list.get(i2)).mo30s(j));
                }
                return u15Var.mo7507T(nl1.m7603h(j), nl1.m7602g(j), xn2Var, new C0764uk(arrayList3, (byte) 1));
            case 3:
                return u15Var.mo7507T(nl1.m7605j(j), nl1.m7604i(j), xn2Var, new op0((byte) 21));
            case 4:
                return u15Var.mo7507T(nl1.m7603h(j), nl1.m7602g(j), xn2Var, f37199g);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return u15Var.mo7507T(nl1.m7605j(j), nl1.m7604i(j), xn2Var, new cn3((byte) 6));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ArrayList arrayList4 = new ArrayList(list.size());
                int size5 = list.size();
                int iMax3 = 0;
                int iMax4 = 0;
                for (int i3 = 0; i3 < size5; i3++) {
                    l36 l36VarMo30s4 = ((o15) list.get(i3)).mo30s(j);
                    iMax3 = Math.max(iMax3, l36VarMo30s4.f19043i);
                    iMax4 = Math.max(iMax4, l36VarMo30s4.f19044j);
                    arrayList4.add(l36VarMo30s4);
                }
                return u15Var.mo7507T(iMax3, iMax4, xn2Var, new C0764uk(arrayList4, (byte) 4));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return u15Var.mo7507T(nl1.m7601f(j) ? nl1.m7603h(j) : 0, nl1.m7600e(j) ? nl1.m7602g(j) : 0, xn2Var, new a78((byte) 2));
            default:
                return u15Var.mo7507T(nl1.m7605j(j), nl1.m7604i(j), xn2Var, new z59((byte) 25));
        }
    }
}
