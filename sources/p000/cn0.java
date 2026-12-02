package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cn0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f4663m;

    /* JADX INFO: renamed from: n */
    public boolean f4664n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ yi4 f4665o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Map f4666p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f4667q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cn0(yi4 yi4Var, Map map, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f4663m = b;
        this.f4665o = yi4Var;
        this.f4666p = map;
        this.f4667q = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f4663m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((cn0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f4663m) {
            case 0:
                return new cn0(this.f4665o, this.f4666p, this.f4667q, nn1Var, (byte) 0);
            default:
                return new cn0(this.f4665o, this.f4666p, this.f4667q, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f4663m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f4667q;
        final Map map = this.f4666p;
        final yi4 yi4Var = this.f4665o;
        ap1 ap1Var = ap1.f1423i;
        final byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.f4664n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                final byte b3 = 0;
                ex2 ex2VarM5373w = iz1.m5373w(s05.m9492G(new w73() { // from class: bn0
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b3;
                        wn2 wn2Var = wn2.f38991i;
                        Map map2 = map;
                        yi4 yi4Var2 = yi4Var;
                        switch (b4) {
                            case 0:
                                List list = yi4Var2.m12646j().f30566l;
                                ArrayList arrayList = new ArrayList();
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    List list2 = (List) map2.get(((si4) it.next()).f32354k);
                                    if (list2 == null) {
                                        list2 = wn2Var;
                                    }
                                    xb1.m12045Y(arrayList, list2);
                                }
                                return arrayList;
                            default:
                                List list3 = yi4Var2.m12646j().f30566l;
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    List list4 = (List) map2.get(((si4) it2.next()).f32354k);
                                    if (list4 == null) {
                                        list4 = wn2Var;
                                    }
                                    xb1.m12045Y(arrayList2, list4);
                                }
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int size = arrayList2.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj2 = arrayList2.get(i);
                                    i++;
                                    if (hashSet.add(((yp0) obj2).f42175a.f37402j)) {
                                        arrayList3.add(obj2);
                                    }
                                }
                                return xb1.m12033M0(arrayList3, 2);
                        }
                    }
                }));
                C0942zd c0942zd = new C0942zd(ef5Var, (byte) 1);
                this.f4664n = true;
                return ex2VarM5373w.mo418a(c0942zd, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z2 = this.f4664n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ex2 ex2VarM5373w2 = iz1.m5373w(s05.m9492G(new w73() { // from class: bn0
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        byte b4 = b2;
                        wn2 wn2Var = wn2.f38991i;
                        Map map2 = map;
                        yi4 yi4Var2 = yi4Var;
                        switch (b4) {
                            case 0:
                                List list = yi4Var2.m12646j().f30566l;
                                ArrayList arrayList = new ArrayList();
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    List list2 = (List) map2.get(((si4) it.next()).f32354k);
                                    if (list2 == null) {
                                        list2 = wn2Var;
                                    }
                                    xb1.m12045Y(arrayList, list2);
                                }
                                return arrayList;
                            default:
                                List list3 = yi4Var2.m12646j().f30566l;
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    List list4 = (List) map2.get(((si4) it2.next()).f32354k);
                                    if (list4 == null) {
                                        list4 = wn2Var;
                                    }
                                    xb1.m12045Y(arrayList2, list4);
                                }
                                HashSet hashSet = new HashSet();
                                ArrayList arrayList3 = new ArrayList();
                                int size = arrayList2.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj2 = arrayList2.get(i);
                                    i++;
                                    if (hashSet.add(((yp0) obj2).f42175a.f37402j)) {
                                        arrayList3.add(obj2);
                                    }
                                }
                                return xb1.m12033M0(arrayList3, 2);
                        }
                    }
                }));
                C0942zd c0942zd2 = new C0942zd(ef5Var, (byte) 9);
                this.f4664n = true;
                return ex2VarM5373w2.mo418a(c0942zd2, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
