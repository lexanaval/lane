package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.skiy.lane.R;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ty9 {

    /* JADX INFO: renamed from: a */
    public static final fa8 f34872a = new fa8(0);

    /* JADX INFO: renamed from: b */
    public static Locale f34873b;

    /* JADX INFO: renamed from: a */
    public static String m10585a(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
            case 18:
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m10589e(context, "common_google_play_services_invalid_account_title");
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m10589e(context, "common_google_play_services_network_error_title");
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 22);
                sb.append("Unexpected error code ");
                sb.append(i);
                Log.e("GoogleApiAvailability", sb.toString());
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m10589e(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m10589e(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m10586b(Context context, int i) {
        Resources resources = context.getResources();
        String strM10587c = m10587c(context);
        if (i == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, strM10587c);
        }
        if (i == 2) {
            return b04.m744H(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, strM10587c);
        }
        if (i == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, strM10587c);
        }
        if (i == 5) {
            return m10588d(context, "common_google_play_services_invalid_account_text", strM10587c);
        }
        if (i == 7) {
            return m10588d(context, "common_google_play_services_network_error_text", strM10587c);
        }
        if (i == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, strM10587c);
        }
        if (i == 20) {
            return m10588d(context, "common_google_play_services_restricted_profile_text", strM10587c);
        }
        switch (i) {
            case 16:
                return m10588d(context, "common_google_play_services_api_unavailable_text", strM10587c);
            case 17:
                return m10588d(context, "common_google_play_services_sign_in_failed_text", strM10587c);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, strM10587c);
            default:
                return resources.getString(R.string.common_google_play_services_unknown_issue, strM10587c);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m10587c(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = lq9.m6968a(context).f36134a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m10588d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM10589e = m10589e(context, str);
        if (strM10589e == null) {
            strM10589e = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strM10589e, str2);
    }

    /* JADX INFO: renamed from: e */
    public static String m10589e(Context context, String str) {
        Resources resourcesForApplication;
        fa8 fa8Var = f34872a;
        synchronized (fa8Var) {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            if (!locale.equals(f34873b)) {
                fa8Var.clear();
                f34873b = locale;
            }
            String str2 = (String) fa8Var.get(str);
            if (str2 != null) {
                return str2;
            }
            int i = pc3.f27105e;
            try {
                resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
            } catch (PackageManager.NameNotFoundException unused) {
                resourcesForApplication = null;
            }
            if (resourcesForApplication != null) {
                int identifier = resourcesForApplication.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    StringBuilder sb = new StringBuilder(str.length() + 18);
                    sb.append("Missing resource: ");
                    sb.append(str);
                    Log.w("GoogleApiAvailability", sb.toString());
                } else {
                    String string = resourcesForApplication.getString(identifier);
                    if (!TextUtils.isEmpty(string)) {
                        fa8Var.put(str, string);
                        return string;
                    }
                    StringBuilder sb2 = new StringBuilder(str.length() + 20);
                    sb2.append("Got empty resource: ");
                    sb2.append(str);
                    Log.w("GoogleApiAvailability", sb2.toString());
                }
            }
            return null;
        }
    }
}
