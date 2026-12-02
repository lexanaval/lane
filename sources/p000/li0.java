package p000;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class li0 implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: m */
    public static final li0 f19781m = new li0();

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f19782i = new AtomicBoolean();

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean f19783j = new AtomicBoolean();

    /* JADX INFO: renamed from: k */
    public final ArrayList f19784k = new ArrayList();

    /* JADX INFO: renamed from: l */
    public boolean f19785l = false;

    /* JADX INFO: renamed from: a */
    public static void m6823a(Application application) {
        li0 li0Var = f19781m;
        synchronized (li0Var) {
            if (!li0Var.f19785l) {
                application.registerActivityLifecycleCallbacks(li0Var);
                application.registerComponentCallbacks(li0Var);
                li0Var.f19785l = true;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6824b(boolean z) {
        synchronized (f19781m) {
            ArrayList arrayList = this.f19784k;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ki0) obj).mo2625a(z);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean zCompareAndSet = this.f19782i.compareAndSet(true, false);
        this.f19783j.set(true);
        if (zCompareAndSet) {
            m6824b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean zCompareAndSet = this.f19782i.compareAndSet(true, false);
        this.f19783j.set(true);
        if (zCompareAndSet) {
            m6824b(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.f19782i.compareAndSet(false, true)) {
            this.f19783j.set(true);
            m6824b(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
