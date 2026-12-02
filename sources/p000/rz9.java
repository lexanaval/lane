package p000;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rz9 implements Runnable {

    /* JADX INFO: renamed from: k */
    public static final C0950zl f31363k = new C0950zl("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: i */
    public final String f31364i;

    /* JADX INFO: renamed from: j */
    public final bh8 f31365j;

    public rz9(String str) {
        tt4.m10385k(str);
        this.f31364i = str;
        this.f31365j = new bh8(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0950zl c0950zl = f31363k;
        Status status = Status.f4788o;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=".concat(this.f31364i)).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f4786m;
            } else {
                Log.e((String) c0950zl.f43517k, ((String) c0950zl.f43518l).concat("Unable to revoke access!"));
            }
            String str = "Response Code: " + responseCode;
            if (c0950zl.f43516j <= 3) {
                Log.d((String) c0950zl.f43517k, ((String) c0950zl.f43518l).concat(str));
            }
        } catch (IOException e) {
            Log.e((String) c0950zl.f43517k, ((String) c0950zl.f43518l).concat("IOException when revoking access: ".concat(String.valueOf(e.toString()))));
        } catch (Exception e2) {
            Log.e((String) c0950zl.f43517k, ((String) c0950zl.f43518l).concat("Exception when revoking access: ".concat(String.valueOf(e2.toString()))));
        }
        this.f31365j.m1941e(status);
    }
}
