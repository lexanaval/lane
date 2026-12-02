package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l30 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19032i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yi4 f19033j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List f19034k;

    public /* synthetic */ l30(yi4 yi4Var, List list) {
        this.f19033j = yi4Var;
        this.f19034k = list;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        si4 si4Var;
        byte b = this.f19032i;
        boolean z = false;
        int i = 0;
        z = false;
        List list = this.f19034k;
        yi4 yi4Var = this.f19033j;
        switch (b) {
            case 0:
                if (list.isEmpty() || ((si4Var = (si4) xb1.m12068s0(yi4Var.m12646j().f30566l)) != null && si4Var.f32344a >= list.size() - 5)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                List list2 = yi4Var.m12646j().f30566l;
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    yp0 yp0Var = (yp0) xb1.m12061l0(((si4) it.next()).f32344a, list);
                    if (yp0Var != null) {
                        arrayList.add(yp0Var);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (hashSet.add(((yp0) obj).f42175a.f37402j)) {
                        arrayList2.add(obj);
                    }
                }
                return xb1.m12033M0(arrayList2, 2);
        }
    }

    public /* synthetic */ l30(List list, yi4 yi4Var) {
        this.f19034k = list;
        this.f19033j = yi4Var;
    }
}
