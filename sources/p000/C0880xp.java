package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: xp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0880xp implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: i */
    public final double f40715i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0917yp f40716j;

    public C0880xp(C0917yp c0917yp, ff7 ff7Var) {
        this.f40716j = c0917yp;
        df7 df7Var = ff7Var.f9312a;
        C0826w8 c0826w8 = wq3.f39138a;
        Object obj = df7Var.f6058b.f43759e.f39193a.get(wq3.f39141d);
        this.f40715i = ((Number) (obj == null ? Double.valueOf(1.0d) : obj)).doubleValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m12292a(Context context) {
        long j;
        double d = this.f40715i;
        if (d != 1.0d) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            C0917yp c0917yp = this.f40716j;
            ff7 ff7Var = (ff7) ((WeakReference) c0917yp.f42171b).get();
            if (ff7Var == null) {
                c0917yp.m12701h();
                return;
            }
            jf7 jf7VarM3495c = ff7Var.m3495c();
            if (jf7VarM3495c != null) {
                synchronized (jf7VarM3495c.f16166c) {
                    j = jf7VarM3495c.f16164a.f13375a;
                }
                jf7VarM3495c.m5689b((long) (d * j));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12293b(Context context) {
        long j;
        if (this.f40715i != 1.0d) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
            C0917yp c0917yp = this.f40716j;
            ff7 ff7Var = (ff7) ((WeakReference) c0917yp.f42171b).get();
            if (ff7Var == null) {
                c0917yp.m12701h();
                return;
            }
            jf7 jf7VarM3495c = ff7Var.m3495c();
            if (jf7VarM3495c != null) {
                synchronized (jf7VarM3495c.f16166c) {
                    j = jf7VarM3495c.f16164a.f13375a;
                }
                jf7VarM3495c.m5689b(j);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m12293b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
