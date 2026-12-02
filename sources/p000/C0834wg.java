package p000;

import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.StrictMode;
import android.util.CloseGuard;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: wg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0834wg extends r36 implements fn1 {

    /* JADX INFO: renamed from: e */
    public static final boolean f38646e;

    /* JADX INFO: renamed from: c */
    public Context f38647c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f38648d;

    static {
        f38646e = Build.VERSION.SDK_INT >= 29;
    }

    public C0834wg() {
        int i = 0;
        ArrayList arrayListM9055G = r00.m9055G(new ke8[]{Build.VERSION.SDK_INT >= 29 ? new C0871xg() : null, new f32(C0806vp.f37388e), new f32(il1.f14718a), new f32(ez0.f8606a)});
        ArrayList arrayList = new ArrayList();
        int size = arrayListM9055G.size();
        while (i < size) {
            Object obj = arrayListM9055G.get(i);
            i++;
            if (((ke8) obj).mo3208a()) {
                arrayList.add(obj);
            }
        }
        this.f38648d = arrayList;
    }

    @Override // p000.fn1
    /* JADX INFO: renamed from: a */
    public final void mo3029a(Context context) {
        this.f38647c = context;
    }

    @Override // p000.fn1
    /* JADX INFO: renamed from: b */
    public final Context mo3030b() {
        return this.f38647c;
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: c */
    public final e65 mo3031c(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        C0799vi c0799vi = x509TrustManagerExtensions != null ? new C0799vi(x509TrustManager, x509TrustManagerExtensions) : null;
        if (c0799vi != null) {
            return c0799vi;
        }
        StrictMode.noteSlowCall("buildTrustRootIndex");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new mv0(new yw0((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length)));
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: d */
    public final void mo3032d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        ArrayList arrayList = this.f38648d;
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
    /* JADX INFO: renamed from: f */
    public final String mo3034f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.f38648d;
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
    /* JADX INFO: renamed from: g */
    public final Object mo9184g() {
        if (Build.VERSION.SDK_INT < 30) {
            return super.mo9184g();
        }
        CloseGuard closeGuard = new CloseGuard();
        closeGuard.open("response.body().close()");
        return closeGuard;
    }

    @Override // p000.r36
    /* JADX INFO: renamed from: j */
    public final void mo9185j(Object obj, String str) {
        if (Build.VERSION.SDK_INT < 30) {
            super.mo9185j(obj, str);
        } else {
            obj.getClass();
            AbstractC0709t2.m10028g(obj).warnIfOpen();
        }
    }
}
