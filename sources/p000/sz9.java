package p000;

import android.os.AsyncTask;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sz9 {

    /* JADX INFO: renamed from: a */
    public sr4 f33144a;

    /* JADX INFO: renamed from: b */
    public boolean f33145b = false;

    /* JADX INFO: renamed from: c */
    public boolean f33146c = false;

    /* JADX INFO: renamed from: d */
    public boolean f33147d = true;

    /* JADX INFO: renamed from: e */
    public boolean f33148e = false;

    /* JADX INFO: renamed from: f */
    public Executor f33149f;

    /* JADX INFO: renamed from: g */
    public volatile n80 f33150g;

    /* JADX INFO: renamed from: h */
    public volatile n80 f33151h;

    /* JADX INFO: renamed from: i */
    public final Semaphore f33152i;

    /* JADX INFO: renamed from: j */
    public final Set f33153j;

    public sz9(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.f33152i = new Semaphore(0);
        this.f33153j = set;
    }

    /* JADX INFO: renamed from: a */
    public final void m9968a() {
        if (this.f33151h != null || this.f33150g == null) {
            return;
        }
        this.f33150g.getClass();
        if (this.f33149f == null) {
            this.f33149f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        n80 n80Var = this.f33150g;
        Executor executor = this.f33149f;
        if (n80Var.f23422j == 1) {
            n80Var.f23422j = 2;
            executor.execute(n80Var.f23421i);
            return;
        }
        int iM8171B = ov6.m8171B(n80Var.f23422j);
        if (iM8171B == 1) {
            fr2.m3619r("Cannot execute task: the task is already running.");
        } else if (iM8171B != 2) {
            fr2.m3619r("We should never reach this state");
        } else {
            fr2.m3619r("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9969b() {
        Iterator it = this.f33153j.iterator();
        if (it.hasNext()) {
            ((hy9) it.next()).getClass();
            fr2.m3607c();
            return;
        }
        try {
            this.f33152i.tryAcquire(0, 5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e);
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9970c() {
        if (this.f33150g == null) {
            return false;
        }
        boolean z = this.f33145b;
        if (!z) {
            if (z) {
                m9971d();
            } else {
                this.f33148e = true;
            }
        }
        n80 n80Var = this.f33151h;
        n80 n80Var2 = this.f33150g;
        if (n80Var != null) {
            n80Var2.getClass();
            this.f33150g = null;
            return false;
        }
        n80Var2.getClass();
        n80 n80Var3 = this.f33150g;
        n80Var3.f23423k.set(true);
        boolean zCancel = n80Var3.f23421i.cancel(false);
        if (zCancel) {
            this.f33151h = this.f33150g;
        }
        this.f33150g = null;
        return zCancel;
    }

    /* JADX INFO: renamed from: d */
    public final void m9971d() {
        m9970c();
        this.f33150g = new n80(this);
        m9968a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
