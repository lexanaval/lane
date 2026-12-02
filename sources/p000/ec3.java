package p000;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ec3 extends fc3 {

    /* JADX INFO: renamed from: c */
    public static final Object f7503c = new Object();

    /* JADX INFO: renamed from: d */
    public static final ec3 f7504d = new ec3();

    /* JADX INFO: renamed from: b */
    public n14 f7505b;

    /* JADX INFO: renamed from: d */
    public static AlertDialog m2874d(Activity activity, int i, bz9 bz9Var, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(ty9.m10586b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i == 1) {
            string = resources.getString(com.skiy.lane.R.string.common_google_play_services_install_button);
        } else if (i != 2) {
            string = i != 3 ? resources.getString(R.string.ok) : resources.getString(com.skiy.lane.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.skiy.lane.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, bz9Var);
        }
        String strM10585a = ty9.m10585a(activity, i);
        if (strM10585a != null) {
            builder.setTitle(strM10585a);
        }
        Log.w("GoogleApiAvailability", ov6.m8185m(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX INFO: renamed from: g */
    public static void m2875g(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof SignInHubActivity) {
                w23 w23Var = ((l23) ((SignInHubActivity) activity).f4772C.f1944i).f18992y;
                go8 go8Var = new go8();
                tt4.m10388n(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                go8Var.f11576p0 = alertDialog;
                if (onCancelListener != null) {
                    go8Var.f11577q0 = onCancelListener;
                }
                go8Var.f12360m0 = false;
                go8Var.f12361n0 = true;
                ei0 ei0Var = new ei0(w23Var);
                ei0Var.f7721o = true;
                ei0Var.m2912f(0, go8Var, str);
                ei0Var.m2911e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        br2 br2Var = new br2();
        tt4.m10388n(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        br2Var.f3154i = alertDialog;
        if (onCancelListener != null) {
            br2Var.f3155j = onCancelListener;
        }
        br2Var.show(fragmentManager, str);
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: a */
    public final Intent mo2876a(int i, Context context, String str) {
        return super.mo2876a(i, context, str);
    }

    /* JADX INFO: renamed from: c */
    public final void m2877c(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogM2874d = m2874d(googleApiActivity, i, new uy9(super.mo2876a(i, googleApiActivity, "d"), googleApiActivity), googleApiActivity2);
        if (alertDialogM2874d == null) {
            return;
        }
        m2875g(googleApiActivity, alertDialogM2874d, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX INFO: renamed from: e */
    public final void m2878e(Activity activity, kn4 kn4Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogM2874d = m2874d(activity, i, new yy9(super.mo2876a(i, activity, "d"), kn4Var), onCancelListener);
        if (alertDialogM2874d == null) {
            return;
        }
        m2875g(activity, alertDialogM2874d, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    /* JADX INFO: renamed from: f */
    public final void m2879f(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", tc5.m10168k(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new oy9(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM10589e = i == 6 ? ty9.m10589e(context, "common_google_play_services_resolution_required_title") : ty9.m10585a(context, i);
        if (strM10589e == null) {
            strM10589e = context.getResources().getString(com.skiy.lane.R.string.common_google_play_services_notification_ticker);
        }
        String strM10588d = (i == 6 || i == 19) ? ty9.m10588d(context, "common_google_play_services_resolution_required_text", ty9.m10587c(context)) : ty9.m10586b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        tt4.m10387m(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        fn5 fn5Var = new fn5(context, null);
        fn5Var.f9655o = true;
        fn5Var.m3589c(16, true);
        fn5Var.f9645e = fn5.m3587b(strM10589e);
        en5 en5Var = new en5();
        en5Var.f8029j = fn5.m3587b(strM10588d);
        fn5Var.m3591e(en5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = b04.f1928z;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            b04.f1928z = boolValueOf;
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            fn5Var.f9663w.icon = i3;
            fn5Var.f9650j = 2;
            if (b04.m744H(context)) {
                fn5Var.f9642b.add(new bn5(IconCompat.m477a(null, "", com.skiy.lane.R.drawable.common_full_open_on_phone), resources.getString(com.skiy.lane.R.string.common_open_on_phone), pendingIntent));
            } else {
                fn5Var.f9647g = pendingIntent;
            }
        } else {
            fn5Var.f9663w.icon = R.drawable.stat_sys_warning;
            fn5Var.f9663w.tickerText = fn5.m3587b(resources.getString(com.skiy.lane.R.string.common_google_play_services_notification_ticker));
            fn5Var.f9663w.when = System.currentTimeMillis();
            fn5Var.f9647g = pendingIntent;
            fn5Var.f9646f = fn5.m3587b(strM10588d);
        }
        synchronized (f7503c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.skiy.lane.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        fn5Var.f9660t = "com.google.android.gms.availability";
        Notification notificationM3588a = fn5Var.m3588a();
        if (i == 1 || i == 2 || i == 3) {
            pc3.f27101a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationM3588a);
    }
}
