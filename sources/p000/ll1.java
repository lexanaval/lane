package p000;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ll1 implements a48 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f19998a;

    public ll1(a48 a48Var) {
        this.f19998a = new AtomicReference(a48Var);
    }

    @Override // p000.a48
    public final Iterator iterator() {
        a48 a48Var = (a48) this.f19998a.getAndSet(null);
        if (a48Var != null) {
            return a48Var.iterator();
        }
        fr2.m3619r("This sequence can be consumed only once.");
        return null;
    }
}
