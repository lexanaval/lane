package p000;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ea2 extends AbstractC0818w0 {

    /* JADX INFO: renamed from: k */
    public final Iterator f7383k;

    /* JADX INFO: renamed from: l */
    public final y73 f7384l;

    /* JADX INFO: renamed from: m */
    public final HashSet f7385m;

    public ea2(Iterator it, y73 y73Var) {
        it.getClass();
        this.f7383k = it;
        this.f7384l = y73Var;
        this.f7385m = new HashSet();
    }

    @Override // p000.AbstractC0818w0
    /* JADX INFO: renamed from: a */
    public final void mo2869a() {
        Object next;
        do {
            Iterator it = this.f7383k;
            if (!it.hasNext()) {
                this.f37883i = (byte) 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.f7385m.add(this.f7384l.mo37c(next)));
        this.f37884j = next;
        this.f37883i = (byte) 1;
    }
}
