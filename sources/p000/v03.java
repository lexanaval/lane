package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v03 implements um2 {

    /* JADX INFO: renamed from: a */
    public final Context f36355a;

    /* JADX INFO: renamed from: b */
    public final u03 f36356b;

    /* JADX INFO: renamed from: c */
    public final Object f36357c = new Object();

    /* JADX INFO: renamed from: d */
    public Handler f36358d;

    /* JADX INFO: renamed from: e */
    public ThreadPoolExecutor f36359e;

    /* JADX INFO: renamed from: f */
    public ThreadPoolExecutor f36360f;

    /* JADX INFO: renamed from: g */
    public mr9 f36361g;

    public v03(Context context, u03 u03Var) {
        bv4.m1343k(context, "Context cannot be null");
        this.f36355a = context.getApplicationContext();
        this.f36356b = u03Var;
    }

    @Override // p000.um2
    /* JADX INFO: renamed from: a */
    public final void mo5727a(mr9 mr9Var) {
        synchronized (this.f36357c) {
            this.f36361g = mr9Var;
        }
        synchronized (this.f36357c) {
            if (this.f36361g == null) {
                return;
            }
            ThreadPoolExecutor threadPoolExecutor = this.f36359e;
            if (threadPoolExecutor == null) {
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new tj1("emojiCompat"));
                threadPoolExecutor2.allowCoreThreadTimeOut(true);
                this.f36360f = threadPoolExecutor2;
                this.f36359e = threadPoolExecutor2;
                threadPoolExecutor = threadPoolExecutor2;
            }
            threadPoolExecutor.execute(new RunnableC0001a0(this, (byte) 13));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10862b() {
        synchronized (this.f36357c) {
            this.f36361g = null;
            Handler handler = this.f36358d;
            if (handler != null) {
                handler.removeCallbacks(null);
            }
            this.f36358d = null;
            ThreadPoolExecutor threadPoolExecutor = this.f36360f;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            this.f36359e = null;
            this.f36360f = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final r13 m10863c() {
        try {
            Context context = this.f36355a;
            Object[] objArr = {this.f36356b};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            xa1 xa1VarM9986a = t03.m9986a(context, Collections.unmodifiableList(arrayList));
            boolean z = xa1VarM9986a.f40003j;
            if (z) {
                throw new RuntimeException(tc5.m10168k(z ? 1 : 0, "fetchFonts failed (", ")"));
            }
            r13[] r13VarArr = (r13[]) ((List) xa1VarM9986a.f40004k).get(0);
            if (r13VarArr == null || r13VarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return r13VarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            b85.m943m("provider not found", e);
            return null;
        }
    }
}
