package p000;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tf5 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f33892a = new AtomicReference(null);

    /* JADX INFO: renamed from: b */
    public final xf5 f33893b = new xf5();

    /* JADX INFO: renamed from: a */
    public final void m10296a(qf5 qf5Var) {
        while (true) {
            AtomicReference atomicReference = this.f33892a;
            qf5 qf5Var2 = (qf5) atomicReference.get();
            if (qf5Var2 != null && qf5Var.f28708a.compareTo(qf5Var2.f28708a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(qf5Var2, qf5Var)) {
                    if (qf5Var2 != null) {
                        qf5Var2.f28709b.mo895i(new sw2("Mutation interrupted", (byte) 0));
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == qf5Var2);
        }
    }
}
