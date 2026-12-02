package p000;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r47 extends qn2 {
    final /* synthetic */ s47 this$0;

    /* JADX INFO: renamed from: r47$a */
    /* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
    public static final class C0637a extends qn2 {
        final /* synthetic */ s47 this$0;

        public C0637a(s47 s47Var) {
            this.this$0 = s47Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.m9585a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            s47 s47Var = this.this$0;
            int i = s47Var.f31572i + 1;
            s47Var.f31572i = i;
            if (i == 1 && s47Var.f31575l) {
                s47Var.f31577n.m8803d(dn4.ON_START);
                s47Var.f31575l = false;
            }
        }
    }

    public r47(s47 s47Var) {
        this.this$0 = s47Var;
    }

    @Override // p000.qn2, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = jn7.f16491j;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((jn7) fragmentFindFragmentByTag).f16492i = this.this$0.f31579p;
        }
    }

    @Override // p000.qn2, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        s47 s47Var = this.this$0;
        int i = s47Var.f31573j - 1;
        s47Var.f31573j = i;
        if (i == 0) {
            Handler handler = s47Var.f31576m;
            handler.getClass();
            handler.postDelayed(s47Var.f31578o, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        AbstractC0109cu.m2142j(activity, new C0637a(this.this$0));
    }

    @Override // p000.qn2, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        s47 s47Var = this.this$0;
        int i = s47Var.f31572i - 1;
        s47Var.f31572i = i;
        if (i == 0 && s47Var.f31574k) {
            s47Var.f31577n.m8803d(dn4.ON_STOP);
            s47Var.f31575l = true;
        }
    }
}
