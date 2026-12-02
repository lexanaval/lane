package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ht2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: i */
    public final ArrayDeque f13302i = new ArrayDeque(10);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intent intent = activity.getIntent();
        if (intent != null) {
            ArrayDeque arrayDeque = this.f13302i;
            Bundle bundle2 = null;
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String string = extras.getString("google.message_id");
                    if (string == null) {
                        string = extras.getString("message_id");
                    }
                    if (!TextUtils.isEmpty(string)) {
                        if (arrayDeque.contains(string)) {
                            return;
                        } else {
                            arrayDeque.add(string);
                        }
                    }
                    bundle2 = extras.getBundle("gcm.n.analytics_data");
                }
            } catch (RuntimeException e) {
                Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e);
            }
            if (bundle2 == null ? false : "1".equals(bundle2.getString("google.c.a.e"))) {
                if (bundle2 != null) {
                    if ("1".equals(bundle2.getString("google.c.a.tc"))) {
                        iv2 iv2VarM5315b = iv2.m5315b();
                        iv2VarM5315b.m5318a();
                        if (iv2VarM5315b.f15256d.mo2304a(InterfaceC0057bg.class) != null) {
                            px7.m8567c();
                            return;
                        } else {
                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                                Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
                            }
                            Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                        }
                    } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                    }
                }
                y95.m12512I("_no", bundle2);
            }
        }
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
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
