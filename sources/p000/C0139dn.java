package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: dn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0139dn implements f99 {

    /* JADX INFO: renamed from: a */
    public final X509TrustManager f6388a;

    /* JADX INFO: renamed from: b */
    public final Method f6389b;

    public C0139dn(X509TrustManager x509TrustManager, Method method) {
        this.f6388a = x509TrustManager;
        this.f6389b = method;
    }

    @Override // p000.f99
    /* JADX INFO: renamed from: a */
    public final X509Certificate mo2427a(X509Certificate x509Certificate) {
        try {
            Object objInvoke = this.f6389b.invoke(this.f6388a, x509Certificate);
            objInvoke.getClass();
            return ((TrustAnchor) objInvoke).getTrustedCert();
        } catch (IllegalAccessException e) {
            throw new AssertionError("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0139dn)) {
            return false;
        }
        C0139dn c0139dn = (C0139dn) obj;
        return this.f6388a.equals(c0139dn.f6388a) && this.f6389b.equals(c0139dn.f6389b);
    }

    public final int hashCode() {
        return this.f6389b.hashCode() + (this.f6388a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f6388a + ", findByIssuerAndSignatureMethod=" + this.f6389b + ')';
    }
}
