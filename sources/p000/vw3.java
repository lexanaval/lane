package p000;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vw3 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final qw3 f37702b;

    /* JADX INFO: renamed from: c */
    public final se7 f37703c;

    public vw3(id0 id0Var, rn5 rn5Var, ig9 ig9Var, t17 t17Var) {
        nn1 nn1Var = null;
        byte b = 29;
        qw3 qw3Var = new qw3(r00.m9066R(this), new C0868xd(ig9Var, nn1Var, (byte) 3), new uw3(id0Var, ig9Var, this, t17Var, null), new C0308i8(2, rn5Var, rn5.class, "markRead", "markRead(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 27), new C0850ww(id0Var, (byte) 28), new C0850ww(id0Var, b));
        this.f37702b = qw3Var;
        this.f37703c = (se7) qw3Var.f29459t;
        e65.m2776G(r00.m9066R(this), null, null, new eo1(id0Var, this, nn1Var, b), 3);
        e65.m2776G(r00.m9066R(this), null, null, new tw3(t17Var, this, nn1Var, (byte) 0), 3);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        qw3 qw3Var = this.f37702b;
        LinkedHashSet linkedHashSet = (LinkedHashSet) qw3Var.f29464y;
        if (qw3Var.f29443d) {
            return;
        }
        qw3Var.f29443d = true;
        qw3Var.m8977f();
        Iterator it = xb1.m12040T0(linkedHashSet).iterator();
        while (it.hasNext()) {
            ((p34) it.next()).mo895i(null);
        }
        linkedHashSet.clear();
        ((LinkedHashSet) qw3Var.f29463x).clear();
    }
}
