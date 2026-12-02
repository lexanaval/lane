package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hz4 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13541i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ rn5 f13542j;

    public /* synthetic */ hz4(rn5 rn5Var, byte b) {
        this.f13541i = b;
        this.f13542j = rn5Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f13541i;
        dc9 dc9Var = dc9.f5870a;
        rn5 rn5Var = this.f13542j;
        switch (b) {
            case 0:
                List list = (List) obj;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((r48) it.next()) instanceof ll5) {
                            rn5Var.m9357b();
                            break;
                        }
                    }
                }
                break;
            default:
                ((Number) obj).longValue();
                rn5Var.m9357b();
                break;
        }
        return dc9Var;
    }
}
