package p000;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qm2 extends mr9 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ rm2 f28986p;

    public qm2(rm2 rm2Var) {
        this.f28986p = rm2Var;
    }

    @Override // p000.mr9
    /* JADX INFO: renamed from: s */
    public final void mo7317s(Throwable th) {
        this.f28986p.f30734a.m11073f(th);
    }

    @Override // p000.mr9
    /* JADX INFO: renamed from: t */
    public final void mo7318t(s58 s58Var) {
        rm2 rm2Var = this.f28986p;
        rm2Var.f30736c = s58Var;
        s58 s58Var2 = rm2Var.f30736c;
        vm2 vm2Var = rm2Var.f30734a;
        rm2Var.f30735b = new oa1(s58Var2, vm2Var.f37275g, vm2Var.f37277i, Build.VERSION.SDK_INT >= 34 ? an2.m422a() : AbstractC0021ak.m348q());
        vm2 vm2Var2 = rm2Var.f30734a;
        ArrayList arrayList = new ArrayList();
        vm2Var2.f37269a.writeLock().lock();
        try {
            vm2Var2.f37271c = (byte) 1;
            arrayList.addAll(vm2Var2.f37270b);
            vm2Var2.f37270b.clear();
            vm2Var2.f37269a.writeLock().unlock();
            vm2Var2.f37272d.post(new tm2(arrayList, vm2Var2.f37271c, null));
        } catch (Throwable th) {
            vm2Var2.f37269a.writeLock().unlock();
            throw th;
        }
    }
}
