package p000;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mv0 extends e65 {

    /* JADX INFO: renamed from: v */
    public final f99 f22813v;

    public mv0(f99 f99Var) {
        f99Var.getClass();
        this.f22813v = f99Var;
    }

    /* JADX INFO: renamed from: P */
    public static boolean m7334P(X509Certificate x509Certificate, X509Certificate x509Certificate2, int i) {
        if (!z14.m12812k(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN()) || x509Certificate2.getBasicConstraints() < i) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof mv0) && z14.m12812k(((mv0) obj).f22813v, this.f22813v);
    }

    public final int hashCode() {
        return this.f22813v.hashCode();
    }

    @Override // p000.e65
    /* JADX INFO: renamed from: q */
    public final List mo2804q(String str, List list) throws SSLPeerUnverifiedException {
        X509Certificate x509Certificate;
        list.getClass();
        str.getClass();
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        objRemoveFirst.getClass();
        arrayList.add(objRemoveFirst);
        boolean z = false;
        for (int i = 0; i < 9; i++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            obj.getClass();
            X509Certificate x509Certificate2 = (X509Certificate) obj;
            X509Certificate x509CertificateMo2427a = this.f22813v.mo2427a(x509Certificate2);
            if (x509CertificateMo2427a != null) {
                if (arrayList.size() > 1 || !x509Certificate2.equals(x509CertificateMo2427a)) {
                    arrayList.add(x509CertificateMo2427a);
                }
                if (m7334P(x509CertificateMo2427a, x509CertificateMo2427a, arrayList.size() - 2)) {
                    return arrayList;
                }
                z = true;
            } else {
                Iterator it = arrayDeque.iterator();
                it.getClass();
                do {
                    if (!it.hasNext()) {
                        if (!z) {
                            throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate2);
                        }
                        return arrayList;
                    }
                    Object next = it.next();
                    next.getClass();
                    x509Certificate = (X509Certificate) next;
                } while (!m7334P(x509Certificate2, x509Certificate, arrayList.size() - 1));
                it.remove();
                arrayList.add(x509Certificate);
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }
}
