package p000;

import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r36 {

    /* JADX INFO: renamed from: a */
    public static volatile r36 f29918a;

    /* JADX INFO: renamed from: b */
    public static final Logger f29919b;

    static {
        try {
            for (Map.Entry entry : AbstractC0211fm.f9579b.entrySet()) {
                AbstractC0211fm.m3577b((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (RuntimeException e) {
            System.err.println("Possibly running android unit test without robolectric");
            e.printStackTrace();
        } catch (UnsatisfiedLinkError e2) {
            System.err.println("Possibly running android unit test without robolectric");
            e2.printStackTrace();
        }
        r36 c0834wg = C0834wg.f38646e ? new C0834wg() : null;
        if (c0834wg == null) {
            c0834wg = C0175en.f8006e ? new C0175en() : null;
        }
        if (c0834wg == null) {
            b85.m933a(Build.VERSION.SDK_INT, "Expected Android API level 21+ but was ");
        } else {
            f29918a = c0834wg;
            f29919b = Logger.getLogger(er5.class.getName());
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract e65 mo3031c(X509TrustManager x509TrustManager);

    /* JADX INFO: renamed from: d */
    public abstract void mo3032d(SSLSocket sSLSocket, String str, List list);

    /* JADX INFO: renamed from: e */
    public void mo3033e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        socket.connect(inetSocketAddress, i);
    }

    /* JADX INFO: renamed from: f */
    public abstract String mo3034f(SSLSocket sSLSocket);

    /* JADX INFO: renamed from: g */
    public Object mo9184g() {
        if (f29919b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public boolean mo3035h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    /* JADX INFO: renamed from: i */
    public void mo3036i(String str, int i, Throwable th) {
        if (i == 5) {
            boolean z = C0175en.f8006e;
            Log.w("OkHttp", str, th);
        } else {
            boolean z2 = C0175en.f8006e;
            Log.i("OkHttp", str, th);
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo9185j(Object obj, String str) {
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        mo3036i(str, 5, (Throwable) obj);
    }

    /* JADX INFO: renamed from: k */
    public SSLContext mo3037k() {
        StrictMode.noteSlowCall("newSSLContext");
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
