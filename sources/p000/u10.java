package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u10 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f34956m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ List f34957n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f34958o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u10(List list, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f34956m = b;
        this.f34957n = list;
        this.f34958o = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f34956m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((u10) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((u10) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f34956m;
        ef5 ef5Var = this.f34958o;
        List list = this.f34957n;
        switch (b) {
            case 0:
                return new u10(list, ef5Var, nn1Var, (byte) 0);
            default:
                return new u10(list, ef5Var, nn1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f34956m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f34958o;
        List list = this.f34957n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                if (((List) ef5Var.getValue()).isEmpty()) {
                    ef5Var.setValue(xb1.m12033M0(list, 4));
                } else if (((List) ef5Var.getValue()).size() < 4) {
                    List listM12033M0 = xb1.m12033M0(list, ((List) ef5Var.getValue()).size());
                    ArrayList arrayList = new ArrayList(yb1.m12566V(listM12033M0, 10));
                    Iterator it = listM12033M0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((w00) it.next()).f37886a);
                    }
                    List list2 = (List) ef5Var.getValue();
                    ArrayList arrayList2 = new ArrayList(yb1.m12566V(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((w00) it2.next()).f37886a);
                    }
                    if (arrayList.equals(arrayList2)) {
                        ef5Var.setValue(xb1.m12033M0(list, 4));
                    }
                }
                break;
            default:
                yy4.m12769w(obj);
                if (!list.isEmpty()) {
                    float f = k97.f17504c;
                    ef5Var.setValue(Boolean.TRUE);
                }
                break;
        }
        return dc9Var;
    }
}
