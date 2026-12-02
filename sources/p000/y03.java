package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y03 implements ul1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f41102a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41103b;

    public /* synthetic */ y03(Object obj, byte b) {
        this.f41102a = b;
        this.f41103b = obj;
    }

    @Override // p000.ul1
    public final void accept(Object obj) {
        switch (this.f41102a) {
            case 0:
                z03 z03Var = (z03) obj;
                if (z03Var == null) {
                    z03Var = new z03(-3);
                }
                ((d65) this.f41103b).m2264t(z03Var);
                return;
            default:
                z03 z03Var2 = (z03) obj;
                synchronized (a13.f36c) {
                    fa8 fa8Var = a13.f37d;
                    ArrayList arrayList = (ArrayList) fa8Var.get((String) this.f41103b);
                    if (arrayList == null) {
                        return;
                    }
                    fa8Var.remove((String) this.f41103b);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((ul1) arrayList.get(i)).accept(z03Var2);
                    }
                    return;
                }
        }
    }
}
