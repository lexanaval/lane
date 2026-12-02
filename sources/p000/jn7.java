package p000;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class jn7 extends Fragment {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f16491j = 0;

    /* JADX INFO: renamed from: i */
    public jl9 f16492i;

    /* JADX INFO: renamed from: jn7$a */
    /* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
    public static final class C0359a implements Application.ActivityLifecycleCallbacks {
        public static final in7 Companion = new in7();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            activity.getClass();
            activity.registerActivityLifecycleCallbacks(new C0359a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            int i = jn7.f16491j;
            hn7.m4625a(activity, dn4.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            int i = jn7.f16491j;
            hn7.m4625a(activity, dn4.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            int i = jn7.f16491j;
            hn7.m4625a(activity, dn4.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            int i = jn7.f16491j;
            hn7.m4625a(activity, dn4.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            int i = jn7.f16491j;
            hn7.m4625a(activity, dn4.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            int i = jn7.f16491j;
            hn7.m4625a(activity, dn4.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            activity.getClass();
            bundle.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            activity.getClass();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5771a(dn4 dn4Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            activity.getClass();
            hn7.m4625a(activity, dn4Var);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m5771a(dn4.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m5771a(dn4.ON_DESTROY);
        this.f16492i = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m5771a(dn4.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        jl9 jl9Var = this.f16492i;
        if (jl9Var != null) {
            ((s47) jl9Var.f16407j).m9585a();
        }
        m5771a(dn4.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        jl9 jl9Var = this.f16492i;
        if (jl9Var != null) {
            s47 s47Var = (s47) jl9Var.f16407j;
            int i = s47Var.f31572i + 1;
            s47Var.f31572i = i;
            if (i == 1 && s47Var.f31575l) {
                s47Var.f31577n.m8803d(dn4.ON_START);
                s47Var.f31575l = false;
            }
        }
        m5771a(dn4.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m5771a(dn4.ON_STOP);
    }
}
