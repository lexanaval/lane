package p000;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.Rating;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x45 {

    /* JADX INFO: renamed from: a */
    public final Bundle f39710a;

    public x45(Bundle bundle) {
        if (bundle != null) {
            this.f39710a = new Bundle(bundle);
        } else {
            fr2.m3614m("data");
            throw null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m11815k(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    /* JADX INFO: renamed from: r */
    public static String m11816r(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11817a(String str) {
        String strM11825i = m11825i(str);
        return "1".equals(strM11825i) || Boolean.parseBoolean(strM11825i);
    }

    /* JADX INFO: renamed from: b */
    public final Integer m11818b(String str) {
        String strM11825i = m11825i(str);
        if (TextUtils.isEmpty(strM11825i)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strM11825i));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m11816r(str) + "(" + strM11825i + ") into an int");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final JSONArray m11819c(String str) {
        String strM11825i = m11825i(str);
        if (TextUtils.isEmpty(strM11825i)) {
            return null;
        }
        try {
            return new JSONArray(strM11825i);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + m11816r(str) + ": " + strM11825i + ", falling back to default");
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int[] m11820d() {
        JSONArray jSONArrayM11819c = m11819c("gcm.n.light_settings");
        if (jSONArrayM11819c == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayM11819c.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            int color = Color.parseColor(jSONArrayM11819c.optString(0));
            if (color == -16777216) {
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            iArr[0] = color;
            iArr[1] = jSONArrayM11819c.optInt(1);
            iArr[2] = jSONArrayM11819c.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM11819c + ". " + e.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM11819c + ". Skipping setting LightSettings");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object[] m11821e(String str) {
        JSONArray jSONArrayM11819c = m11819c(str.concat("_loc_args"));
        if (jSONArrayM11819c == null) {
            return null;
        }
        int length = jSONArrayM11819c.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArrayM11819c.optString(i);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: f */
    public final String m11822f(String str) {
        return m11825i(str.concat("_loc_key"));
    }

    /* JADX INFO: renamed from: g */
    public final Long m11823g() {
        String strM11825i = m11825i("gcm.n.event_time");
        if (TextUtils.isEmpty(strM11825i)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strM11825i));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m11816r("gcm.n.event_time") + "(" + strM11825i + ") into a long");
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m11824h(Resources resources, String str, String str2) {
        String strM11825i = m11825i(str2);
        if (!TextUtils.isEmpty(strM11825i)) {
            return strM11825i;
        }
        String strM11822f = m11822f(str2);
        if (TextUtils.isEmpty(strM11822f)) {
            return null;
        }
        int identifier = resources.getIdentifier(strM11822f, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", m11816r(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        Object[] objArrM11821e = m11821e(str2);
        if (objArrM11821e == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrM11821e);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + m11816r(str2) + ": " + Arrays.toString(objArrM11821e) + " Default value will be used.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final String m11825i(String str) {
        Bundle bundle = this.f39710a;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strReplace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(strReplace)) {
                str = strReplace;
            }
        }
        return bundle.getString(str);
    }

    /* JADX INFO: renamed from: j */
    public final long[] m11826j() {
        JSONArray jSONArrayM11819c = m11819c("gcm.n.vibrate_timings");
        if (jSONArrayM11819c == null) {
            return null;
        }
        try {
            if (jSONArrayM11819c.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayM11819c.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = jSONArrayM11819c.optLong(i);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayM11819c + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final Bundle m11827l() {
        Bundle bundle = this.f39710a;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: m */
    public final void m11828m(String str, Bitmap bitmap) {
        Integer num = (Integer) y45.f41292k.get(str);
        if (num == null || num.intValue() == 2) {
            this.f39710a.putParcelable(str, bitmap);
        } else {
            fr2.m3618q(ml1.m7224l("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m11829n(long j, String str) {
        Integer num = (Integer) y45.f41292k.get(str);
        if (num == null || num.intValue() == 0) {
            this.f39710a.putLong(str, j);
        } else {
            fr2.m3618q(ml1.m7224l("The ", str, " key cannot be used to put a long"));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m11830o(String str, fe7 fe7Var) {
        Parcelable parcelable;
        float f = fe7Var.f9286j;
        Integer num = (Integer) y45.f41292k.get(str);
        if (num != null && num.intValue() != 3) {
            fr2.m3618q(ml1.m7224l("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        if (fe7Var.f9287k == null) {
            boolean zM3482b = fe7Var.m3482b();
            int i = fe7Var.f9285i;
            if (zM3482b) {
                switch (i) {
                    case 1:
                        fe7Var.f9287k = Rating.newHeartRating(i == 1 && f == 1.0f);
                        break;
                    case 2:
                        fe7Var.f9287k = Rating.newThumbRating(i == 2 && f == 1.0f);
                        break;
                    case 3:
                    case 4:
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        fe7Var.f9287k = Rating.newStarRating(i, fe7Var.m3481a());
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        if (i != 6 || !fe7Var.m3482b()) {
                            f = -1.0f;
                        }
                        fe7Var.f9287k = Rating.newPercentageRating(f);
                        break;
                    default:
                        parcelable = null;
                        break;
                }
            } else {
                fe7Var.f9287k = Rating.newUnratedRating(i);
            }
            parcelable = fe7Var.f9287k;
        } else {
            parcelable = fe7Var.f9287k;
        }
        this.f39710a.putParcelable(str, parcelable);
    }

    /* JADX INFO: renamed from: p */
    public final void m11831p(String str, String str2) {
        Integer num = (Integer) y45.f41292k.get(str);
        if (num == null || num.intValue() == 1) {
            this.f39710a.putCharSequence(str, str2);
        } else {
            fr2.m3618q(ml1.m7224l("The ", str, " key cannot be used to put a String"));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m11832q(CharSequence charSequence, String str) {
        Integer num = (Integer) y45.f41292k.get(str);
        if (num == null || num.intValue() == 1) {
            this.f39710a.putCharSequence(str, charSequence);
        } else {
            fr2.m3618q(ml1.m7224l("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public x45() {
        this.f39710a = new Bundle();
    }
}
