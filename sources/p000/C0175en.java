package p000;

import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: en */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0175en extends r36 implements fn1 {

    /* JADX INFO: renamed from: e */
    public static final boolean f8006e;

    /* JADX INFO: renamed from: c */
    public Context f8007c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f8008d;

    static {
        f8006e = Build.VERSION.SDK_INT < 29;
    }

    public C0175en() {
        yf8 yf8Var;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            Class.forName("com.android.org.conscrypt.OpenSSLSocketFactoryImpl");
            Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            yf8Var = new yf8(cls);
        } catch (Exception e) {
            CopyOnWriteArraySet copyOnWriteArraySet = AbstractC0211fm.f9578a;
            AbstractC0211fm.m3576a(er5.class.getName(), 5, "unable to load android socket classes", e);
            yf8Var = null;
        }
        int i = 0;
        ArrayList arrayListM9055G = r00.m9055G(new ke8[]{yf8Var, new f32(C0806vp.f37388e), new f32(il1.f14718a), new f32(ez0.f8606a)});
        ArrayList arrayList = new ArrayList();
        int size = arrayListM9055G.size();
        while (i < size) {
            Object obj = arrayListM9055G.get(i);
            i++;
            if (((ke8) obj).mo3208a()) {
                arrayList.add(obj);
            }
        }
        this.f8008d = arrayList;
    }

    @Override // p000.fn1
    /* JADX INFO: renamed from: a */
    public final void mo3029a(Context context) {
        this.f8007c = context;
    }

    @Override // p000.fn1
    /* JADX INFO: renamed from: b */
    public final Context mo3030b() {
        return this.f8007c;
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: c */
    public final e65 mo3031c(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        f99 yw0Var;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        C0799vi c0799vi = x509TrustManagerExtensions != null ? new C0799vi(x509TrustManager, x509TrustManagerExtensions) : null;
        if (c0799vi != null) {
            return c0799vi;
        }
        try {
            StrictMode.noteSlowCall("buildTrustRootIndex");
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            yw0Var = new C0139dn(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused2) {
            X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
            yw0Var = new yw0((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
        }
        return new mv0(yw0Var);
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: d */
    public final void mo3032d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        ArrayList arrayList = this.f8008d;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i);
                i++;
            }
        } while (!((ke8) obj).mo3209b(sSLSocket));
        ke8 ke8Var = (ke8) obj;
        if (ke8Var != null) {
            ke8Var.mo3211d(sSLSocket, str, list);
        }
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: e */
    public final void mo3033e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: f */
    public final String mo3034f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.f8008d;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!((ke8) obj).mo3209b(sSLSocket));
        ke8 ke8Var = (ke8) obj;
        if (ke8Var != null) {
            return ke8Var.mo3210c(sSLSocket);
        }
        return null;
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: h */
    public final boolean mo3035h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: i */
    public final void mo3036i(String str, int i, Throwable th) {
        if (i == 5) {
            Log.w("OkHttp", str, th);
        } else {
            Log.i("OkHttp", str, th);
        }
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: k */
    public final SSLContext mo3037k() throws NoSuchAlgorithmException {
        StrictMode.noteSlowCall("newSSLContext");
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }
}
