package p000;

import android.os.Bundle;
import android.view.Surface;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n35 implements p35, tl1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23173i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f23174j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f23175k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f23176l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f23177m;

    public /* synthetic */ n35(Object obj, Object obj2, int i, int i2, byte b) {
        this.f23173i = b;
        this.f23174j = obj;
        this.f23177m = obj2;
        this.f23175k = i;
        this.f23176l = i2;
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        q85 q85Var = (q85) this.f23174j;
        Surface surface = (Surface) this.f23177m;
        kh6 kh6Var = (kh6) obj;
        ((n65) q85Var.f28500d.get()).getClass();
        if (surface == null) {
            kh6Var.mo1078m(null);
            q85Var.f28511o = null;
        } else {
            o85 o85Var = new o85(surface, this.f23175k, this.f23176l);
            q85Var.f28511o = o85Var;
            kh6Var.mo1078m(o85Var);
        }
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f23173i;
        Object obj = this.f23177m;
        Object obj2 = this.f23174j;
        switch (b) {
            case 0:
                r35 r35Var = (r35) obj2;
                List list = (List) obj;
                r35Var.getClass();
                js3 js3Var = ms3.f22705j;
                j15.m5454j(4, "initialCapacity");
                Object[] objArrCopyOf = new Object[4];
                int i2 = 0;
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
                y11 y11Var = new y11(ms3.m7320j(i3, objArrCopyOf));
                int iM9177o = r35Var.m9177o();
                a45 a45Var = r35Var.f29894c;
                int i5 = this.f23175k;
                int i6 = this.f23176l;
                if (iM9177o < 2) {
                    dq3Var.mo1260S(a45Var, i, i6, y11Var);
                    dq3Var.mo1252H(r35Var.f29894c, i, i5, i6);
                } else {
                    dq3Var.mo1254K(a45Var, i, i5, i6, y11Var);
                }
                break;
            default:
                dq3Var.mo1286o0(((r35) obj2).f29894c, i, (Surface) obj, this.f23175k, this.f23176l);
                break;
        }
    }
}
