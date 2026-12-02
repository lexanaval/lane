package p000;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v25 implements p35 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36455i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r35 f36456j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List f36457k;

    public /* synthetic */ v25(r35 r35Var, List list, byte b) {
        this.f36455i = b;
        this.f36456j = r35Var;
        this.f36457k = list;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f36455i;
        int i2 = 0;
        List list = this.f36457k;
        r35 r35Var = this.f36456j;
        switch (b) {
            case 0:
                a45 a45Var = r35Var.f29894c;
                js3 js3Var = ms3.f22705j;
                j15.m5454j(4, "initialCapacity");
                Object[] objArrCopyOf = new Object[4];
                int i3 = 0;
                while (i2 < list.size()) {
                    Bundle bundleM9584b = ((s45) list.get(i2)).m9584b(r35Var.m9177o(), true);
                    int i4 = i3 + 1;
                    int iM5258e = is3.m5258e(objArrCopyOf.length, i4);
                    if (iM5258e > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
                    }
                    objArrCopyOf[i3] = bundleM9584b;
                    i2++;
                    i3 = i4;
                }
                dq3Var.mo1258O(a45Var, i, new y11(ms3.m7320j(i3, objArrCopyOf)));
                break;
            default:
                a45 a45Var2 = r35Var.f29894c;
                js3 js3Var2 = ms3.f22705j;
                j15.m5454j(4, "initialCapacity");
                Object[] objArrCopyOf2 = new Object[4];
                int i5 = 0;
                while (i2 < list.size()) {
                    Bundle bundleM9584b2 = ((s45) list.get(i2)).m9584b(r35Var.m9177o(), true);
                    int i6 = i5 + 1;
                    int iM5258e2 = is3.m5258e(objArrCopyOf2.length, i6);
                    if (iM5258e2 > objArrCopyOf2.length) {
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iM5258e2);
                    }
                    objArrCopyOf2[i5] = bundleM9584b2;
                    i2++;
                    i5 = i6;
                }
                dq3Var.mo1251G(a45Var2, i, new y11(ms3.m7320j(i5, objArrCopyOf2)), true);
                break;
        }
    }
}
