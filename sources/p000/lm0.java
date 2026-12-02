package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lm0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20040i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ un0 f20041j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f20042k;

    public /* synthetic */ lm0(un0 un0Var, ef5 ef5Var, byte b) {
        this.f20040i = b;
        this.f20041j = un0Var;
        this.f20042k = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f20040i;
        int i = 0;
        ef5 ef5Var = this.f20042k;
        un0 un0Var = this.f20041j;
        byte b2 = 1;
        switch (b) {
            case 0:
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                ef5Var.setValue(Boolean.TRUE);
                un0Var.m10770t(true);
                return new om0(sn4Var, un0Var, ef5Var, (byte) 0);
            default:
                List list = (List) obj;
                list.getClass();
                ef5Var.setValue(list);
                qn0 qn0Var = un0Var.f35913d;
                mg8 mg8Var = qn0Var.f29035b.f32186i;
                LinkedHashMap linkedHashMap = qn0Var.f29028I;
                if (qn0Var.f29049p && mg8Var.getValue() != null) {
                    List list2 = ((rn0) qn0Var.f29045l.getValue()).f30781e;
                    int iM9521t = s05.m9521t(yb1.m12566V(list2, 10));
                    if (iM9521t < 16) {
                        iM9521t = 16;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iM9521t);
                    for (Object obj2 : list2) {
                        linkedHashMap2.put(((lo0) obj2).f20106a, obj2);
                    }
                    byte b3 = 24;
                    qn0Var.f29030K = d48.m2230K0(d48.m2226G0(new zu2(new q00(list, b2), true, new m41(linkedHashMap2, b3)), new x50(b3)));
                    Set setKeySet = linkedHashMap.keySet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : setKeySet) {
                        if (!qn0Var.f29030K.contains((ij0) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        p34 p34Var = (p34) linkedHashMap.remove((ij0) obj4);
                        if (p34Var != null) {
                            p34Var.mo895i(null);
                        }
                    }
                    qn0Var.m8786c();
                    t07 t07Var = (t07) mg8Var.getValue();
                    if (t07Var != null) {
                        long j = qn0Var.f29050q;
                        for (ij0 ij0Var : qn0Var.f29030K) {
                            p34 p34Var2 = (p34) linkedHashMap.get(ij0Var);
                            if (p34Var2 == null || !p34Var2.mo892g()) {
                                if (!qn0Var.f29026G.containsKey(ij0Var)) {
                                    linkedHashMap.put(ij0Var, e65.m2776G(qn0Var.f29034a, null, null, new pn0(qn0Var, ij0Var, j, t07Var, null), 3));
                                }
                            }
                        }
                    }
                }
                return dc9.f5870a;
        }
    }
}
