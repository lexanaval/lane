package p000;

import android.text.TextUtils;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hv4 {

    /* JADX INFO: renamed from: a */
    public long f13375a;

    /* JADX INFO: renamed from: b */
    public final Object f13376b;

    /* JADX INFO: renamed from: c */
    public final Object f13377c;

    public hv4() {
        this.f13376b = new yi9();
        this.f13377c = new yi9();
    }

    /* JADX INFO: renamed from: b */
    public static String m4715b(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static hv4 m4716c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new hv4(0L, str, null);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new hv4(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4717a(long j, long j2) {
        ((yi9) this.f13376b).m12650a(Float.intBitsToFloat((int) (j2 >> 32)), j);
        ((yi9) this.f13377c).m12650a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
    }

    /* JADX INFO: renamed from: d */
    public final void m4718d(x85 x85Var, oq3 oq3Var, Map map, long j) {
        h66 h66Var = (h66) this.f13377c;
        long j2 = h66Var.f12246i;
        LinkedHashMap linkedHashMap = (LinkedHashMap) h66Var.f12248k;
        if (j > j2) {
            Object objRemove = linkedHashMap.remove(x85Var);
            if (objRemove != null) {
                h66Var.f12247j = h66Var.m4389c() - h66Var.m4392g(x85Var, objRemove);
                h66Var.m4388b(x85Var, objRemove, null);
            }
            ((tf1) this.f13376b).m10294y(x85Var, oq3Var, map, j);
            return;
        }
        of7 of7Var = new of7(oq3Var, map, j);
        Object objPut = linkedHashMap.put(x85Var, of7Var);
        h66Var.f12247j = h66Var.m4392g(x85Var, of7Var) + h66Var.m4389c();
        if (objPut != null) {
            h66Var.f12247j = h66Var.m4389c() - h66Var.m4392g(x85Var, objPut);
            h66Var.m4388b(x85Var, objPut, of7Var);
        }
        h66Var.m4393i(h66Var.f12246i);
    }

    public hv4(long j, tf1 tf1Var) {
        this.f13375a = j;
        this.f13376b = tf1Var;
        this.f13377c = new h66(this, j);
    }

    public hv4(long j, String str, String str2) {
        this.f13376b = str;
        this.f13377c = str2;
        this.f13375a = j;
    }
}
