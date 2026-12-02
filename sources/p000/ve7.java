package p000;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ve7 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final dz3 f36983i;

    /* JADX INFO: renamed from: j */
    public volatile AtomicInteger f36984j = new AtomicInteger(0);

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ye7 f36985k;

    public ve7(ye7 ye7Var, dz3 dz3Var) {
        this.f36985k = ye7Var;
        this.f36983i = dz3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strConcat = "OkHttp ".concat(((mp3) this.f36985k.f41764j.f43661b).m7275f());
        ye7 ye7Var = this.f36985k;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            ye7Var.f41767m.m8334h();
            boolean z = false;
            try {
                try {
                    dq7 dq7VarM12627e = ye7Var.m12627e();
                    try {
                        dz3 dz3Var = this.f36983i;
                        if (!ye7Var.f41779y) {
                            ((t61) dz3Var.f6938k).mo913k(dq7VarM12627e);
                        }
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            r36 r36Var = r36.f29918a;
                            r36 r36Var2 = r36.f29918a;
                            StringBuilder sb = new StringBuilder("Callback failure for ");
                            StringBuilder sb2 = new StringBuilder(ye7Var.f41779y ? "canceled " : "");
                            sb2.append(ye7Var.f41765k ? "web socket" : "call");
                            sb2.append(" to ");
                            sb2.append(((mp3) ye7Var.f41764j.f43661b).m7275f());
                            sb.append(sb2.toString());
                            r36Var2.mo3036i(sb.toString(), 4, e);
                        } else {
                            this.f36983i.m2708v(ye7Var, e);
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        ye7Var.m12625c();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.initCause(th);
                            this.f36983i.m2708v(ye7Var, iOException);
                        }
                        if (!(th instanceof InterruptedException)) {
                            throw th;
                        }
                        Thread.currentThread().interrupt();
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
                s58 s58Var = ye7Var.f41763i.f8284a;
                s58Var.getClass();
                s58.m9590T(s58Var, null, this, 3);
                threadCurrentThread.setName(name);
            } catch (Throwable th3) {
                s58 s58Var2 = ye7Var.f41763i.f8284a;
                s58Var2.getClass();
                s58.m9590T(s58Var2, null, this, 3);
                throw th3;
            }
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
