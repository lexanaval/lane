package p000;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t25 implements p35, tl1, xp4, qp8 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33273i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f33274j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f33275k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f33276l;

    public /* synthetic */ t25(int i, ac6 ac6Var, ac6 ac6Var2) {
        this.f33273i = (byte) 4;
        this.f33275k = i;
        this.f33274j = ac6Var;
        this.f33276l = ac6Var2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    @Override // p000.tl1
    public final void accept(Object obj) {
        b68 b68Var;
        int i;
        n65 n65Var = (n65) this.f33274j;
        o55 o55Var = (o55) this.f33276l;
        try {
            b68Var = (b68) ((up4) obj).get();
            du4.m2557q(b68Var, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            C0863x8.m11954b0("MediaSessionStub", "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i = -6;
            } else {
                i = -1;
            }
            b68Var = new b68(i);
        } catch (CancellationException e2) {
            C0863x8.m11954b0("MediaSessionStub", "Session operation cancelled", e2);
            b68Var = new b68(1);
        } catch (ExecutionException e3) {
            e = e3;
            C0863x8.m11954b0("MediaSessionStub", "Session operation failed", e);
            if (e.getCause() instanceof UnsupportedOperationException) {
                i = -6;
            } else {
                i = -1;
            }
            b68Var = new b68(i);
        }
        q85.m8669J0(n65Var, o55Var, this.f33275k, b68Var);
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f33273i;
        Object obj = this.f33276l;
        int i2 = this.f33275k;
        r35 r35Var = (r35) this.f33274j;
        switch (b) {
            case 0:
                s45 s45Var = (s45) obj;
                int iM9177o = r35Var.m9177o();
                a45 a45Var = r35Var.f29894c;
                if (iM9177o < 2) {
                    dq3Var.mo1247A(a45Var, i, i2 + 1, s45Var.m9584b(r35Var.m9177o(), true));
                    dq3Var.mo1253I(a45Var, i, i2);
                } else {
                    dq3Var.mo1300v0(a45Var, i, i2, s45Var.m9584b(r35Var.m9177o(), true));
                }
                break;
            default:
                List list = (List) obj;
                a45 a45Var2 = r35Var.f29894c;
                js3 js3Var = ms3.f22705j;
                j15.m5454j(4, "initialCapacity");
                Object[] objArrCopyOf = new Object[4];
                int i3 = 0;
                int i4 = 0;
                while (i3 < list.size()) {
                    Bundle bundleM9584b = ((s45) list.get(i3)).m9584b(r35Var.m9177o(), true);
                    int i5 = i4 + 1;
                    int iM5258e = is3.m5258e(objArrCopyOf.length, i5);
                    if (iM5258e > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
                    }
                    objArrCopyOf[i4] = bundleM9584b;
                    i3++;
                    i4 = i5;
                }
                dq3Var.mo1260S(a45Var2, i, i2, new y11(ms3.m7320j(i4, objArrCopyOf)));
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        ac6 ac6Var = (ac6) this.f33274j;
        ac6 ac6Var2 = (ac6) this.f33276l;
        zb6 zb6Var = (zb6) obj;
        int i = this.f33275k;
        zb6Var.mo1462e(i);
        zb6Var.mo1479v(i, ac6Var, ac6Var2);
    }

    @Override // p000.qp8
    /* JADX INFO: renamed from: i */
    public final Object mo2735i() {
        sf0 sf0Var = (sf0) this.f33274j;
        ((oa1) sf0Var.f32193d).m7902T((fg0) this.f33276l, this.f33275k + 1, false);
        return null;
    }

    public /* synthetic */ t25(Object obj, int i, Object obj2, byte b) {
        this.f33273i = b;
        this.f33274j = obj;
        this.f33275k = i;
        this.f33276l = obj2;
    }

    public /* synthetic */ t25(Object obj, Object obj2, int i, byte b) {
        this.f33273i = b;
        this.f33274j = obj;
        this.f33276l = obj2;
        this.f33275k = i;
    }
}
