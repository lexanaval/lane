package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yv3 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42426i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ aw3 f42427j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ t07 f42428k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f42429l;

    public /* synthetic */ yv3(aw3 aw3Var, t07 t07Var, long j, byte b) {
        this.f42426i = b;
        this.f42427j = aw3Var;
        this.f42428k = t07Var;
        this.f42429l = j;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        Object value;
        byte b = this.f42426i;
        int i = 0;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f42429l;
        t07 t07Var = this.f42428k;
        aw3 aw3Var = this.f42427j;
        switch (b) {
            case 0:
                List list = (List) obj;
                if (aw3Var.m666x(j, t07Var)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (obj2 instanceof yu3) {
                            arrayList.add(obj2);
                        }
                    }
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        yu3 yu3Var = (yu3) obj3;
                        mg8 mg8Var = aw3Var.f1756l.f32186i;
                        x36 x36Var = ((pv3) mg8Var.getValue()).f27921c;
                        long j2 = x36Var != null ? x36Var.f39681j : -1L;
                        aw3Var.m662t(yu3Var.f42364a, t07Var, j);
                        x36 x36Var2 = ((pv3) mg8Var.getValue()).f27921c;
                        if (x36Var2 == null || x36Var2.f39681j != j2) {
                            if (z14.m12812k(((pv3) mg8Var.getValue()).f27921c, yu3Var.f42364a)) {
                                aw3Var.f1745C = (Long) aw3Var.f1754j.mo240b();
                            }
                        }
                    }
                }
                break;
            case 1:
                t48 t48Var = (t48) obj;
                if (aw3Var.m666x(j, t07Var)) {
                    mg8 mg8Var2 = aw3Var.f1755k;
                    do {
                        value = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value, pv3.m8512a((pv3) value, null, null, null, false, false, null, null, 0L, 0, null, 0, false, null, false, false, null, false, null, false, null, null, null, t48Var.f33359b && !t48Var.f33360c, 8388607)));
                }
                break;
            default:
                ((Number) obj).longValue();
                if (aw3Var.m666x(j, t07Var)) {
                    aw3Var.m658F();
                }
                break;
        }
        return dc9Var;
    }
}
