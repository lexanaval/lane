package p000;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class af7 extends sq8 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ byte f707e = 1;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f708f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af7(om2 om2Var, String str) {
        super(str, true);
        this.f708f = om2Var;
    }

    @Override // p000.sq8
    /* JADX INFO: renamed from: a */
    public final long mo283a() {
        switch (this.f707e) {
            case 0:
                om2 om2Var = (om2) this.f708f;
                long jNanoTime = System.nanoTime();
                long j = (jNanoTime - om2Var.f25883a) + 1;
                Iterator it = ((ConcurrentLinkedQueue) om2Var.f25886d).iterator();
                it.getClass();
                ze7 ze7Var = null;
                long j2 = Long.MAX_VALUE;
                int i = 0;
                ze7 ze7Var2 = null;
                ze7 ze7Var3 = null;
                int i2 = 0;
                while (it.hasNext()) {
                    ze7 ze7Var4 = (ze7) it.next();
                    ze7Var4.getClass();
                    synchronized (ze7Var4) {
                        if (om2Var.m8092a(ze7Var4, jNanoTime) > 0) {
                            i2++;
                        } else {
                            long j3 = ze7Var4.f43265q;
                            if (j3 < j) {
                                j = j3;
                                ze7Var2 = ze7Var4;
                            }
                            i++;
                            if (j3 < j2) {
                                j2 = j3;
                                ze7Var3 = ze7Var4;
                            }
                        }
                    }
                }
                if (ze7Var2 != null) {
                    ze7Var = ze7Var2;
                } else if (i > 5) {
                    j = j2;
                    ze7Var = ze7Var3;
                } else {
                    j = -1;
                }
                if (ze7Var == null) {
                    if (ze7Var3 != null) {
                        return (j2 + om2Var.f25883a) - jNanoTime;
                    }
                    if (i2 > 0) {
                        return om2Var.f25883a;
                    }
                    return -1L;
                }
                synchronized (ze7Var) {
                    if (!ze7Var.f43264p.isEmpty() || ze7Var.f43265q != j) {
                        return 0L;
                    }
                    ze7Var.f43258j = true;
                    ((ConcurrentLinkedQueue) om2Var.f25886d).remove(ze7Var);
                    wx9.m11717c(ze7Var.f43253e);
                    if (!((ConcurrentLinkedQueue) om2Var.f25886d).isEmpty()) {
                        return 0L;
                    }
                    ((yq8) om2Var.f25884b).m12712a();
                    return 0L;
                }
            default:
                ((w73) this.f708f).mo240b();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af7(String str, boolean z, w73 w73Var) {
        super(str, z);
        this.f708f = w73Var;
    }
}
