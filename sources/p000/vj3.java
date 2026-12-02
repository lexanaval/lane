package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vj3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f37169m = 1;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f37170n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f37171o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f37172p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f37173q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f37174r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f37175s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f37176t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f37177u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ Object f37178v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj3(bi5 bi5Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, xi5 xi5Var, C0715t8 c0715t8, ef5 ef5Var6, nn1 nn1Var) {
        super(2, nn1Var);
        this.f37170n = bi5Var;
        this.f37171o = ef5Var;
        this.f37172p = ef5Var2;
        this.f37173q = ef5Var3;
        this.f37174r = ef5Var4;
        this.f37175s = ef5Var5;
        this.f37176t = xi5Var;
        this.f37177u = c0715t8;
        this.f37178v = ef5Var6;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37169m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((vj3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((vj3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f37169m;
        Object obj2 = this.f37178v;
        Object obj3 = this.f37177u;
        Object obj4 = this.f37176t;
        Object obj5 = this.f37175s;
        Object obj6 = this.f37174r;
        Object obj7 = this.f37173q;
        Object obj8 = this.f37172p;
        Object obj9 = this.f37171o;
        switch (b) {
            case 0:
                vj3 vj3Var = new vj3((List) obj9, (ArrayList) obj8, (Context) obj7, (ff7) obj6, (e42) obj5, (ce4) obj4, (x47) obj3, (bl9) obj2, nn1Var);
                vj3Var.f37170n = obj;
                return vj3Var;
            default:
                return new vj3((bi5) this.f37170n, (ef5) obj9, (ef5) obj8, (ef5) obj7, (ef5) obj6, (ef5) obj5, (xi5) obj4, (C0715t8) obj3, (ef5) obj2, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        ArrayList arrayList;
        C0668rz c0668rz;
        byte b = this.f37169m;
        dc9 dc9Var = dc9.f5870a;
        int i = 0;
        Object obj2 = this.f37178v;
        Object obj3 = this.f37177u;
        Object obj4 = this.f37176t;
        Object obj5 = this.f37174r;
        Object obj6 = this.f37173q;
        Object obj7 = this.f37172p;
        Object obj8 = this.f37171o;
        Object obj9 = this.f37175s;
        switch (b) {
            case 0:
                zo1 zo1Var = (zo1) this.f37170n;
                yy4.m12769w(obj);
                ArrayList arrayList2 = (ArrayList) obj7;
                Context context = (Context) obj6;
                ff7 ff7Var = (ff7) obj5;
                e42 e42Var = (e42) obj9;
                ce4 ce4Var = (ce4) obj4;
                x47 x47Var = (x47) obj3;
                bl9 bl9Var = (bl9) obj2;
                for (Object obj10 : (List) obj8) {
                    int i2 = i + 1;
                    if (i < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    String str = (String) obj10;
                    if (arrayList2.get(i) == null) {
                        arrayList = arrayList2;
                        e65.m2776G(zo1Var, null, null, new uj3(context, str, ff7Var, e42Var, ce4Var, arrayList, i, x47Var, bl9Var, null), 3);
                    } else {
                        arrayList = arrayList2;
                    }
                    i = i2;
                    arrayList2 = arrayList;
                }
                return dc9Var;
            default:
                ef5 ef5Var = (ef5) obj9;
                bi5 bi5Var = (bi5) this.f37170n;
                yy4.m12769w(obj);
                if (!((Boolean) ((ef5) obj8).getValue()).booleanValue() && !((Boolean) ((ef5) obj7).getValue()).booleanValue() && !((Boolean) ((ef5) obj6).getValue()).booleanValue()) {
                    bi5 bi5Var2 = (bi5) ((ef5) obj5).getValue();
                    if (z14.m12812k(bi5Var2 != null ? bi5Var2.f2695n : null, bi5Var.f2695n) && z14.m12812k(((pv3) ef5Var.getValue()).f27919a, ((ru3) i15.m4827E(bi5Var, fk7.m3566a(ru3.class))).f31151a) && (c0668rz = ((pv3) ef5Var.getValue()).f27941w) != null) {
                        String str2 = c0668rz.f31329b;
                        fy4.m3721G((C0715t8) obj3, (ef5) obj2, EnumC0527o6.f24869m, str2, new C0563p5(EnumC0309i9.f14079k), new fx4((xi5) obj4, str2, (byte) 0));
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj3(List list, ArrayList arrayList, Context context, ff7 ff7Var, e42 e42Var, ce4 ce4Var, x47 x47Var, bl9 bl9Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f37171o = list;
        this.f37172p = arrayList;
        this.f37173q = context;
        this.f37174r = ff7Var;
        this.f37175s = e42Var;
        this.f37176t = ce4Var;
        this.f37177u = x47Var;
        this.f37178v = bl9Var;
    }
}
