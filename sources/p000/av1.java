package p000;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class av1 extends fv0 {

    /* JADX INFO: renamed from: b */
    public byte[] f1718b;

    /* JADX INFO: renamed from: c */
    public int f1719c;

    /* JADX INFO: renamed from: d */
    public int f1720d;

    @Override // p000.dv1
    /* JADX INFO: renamed from: a */
    public final long mo630a(fv1 fv1Var) throws ty5, eb1 {
        byte[] bArrDecode;
        m3674e();
        Uri uriNormalizeScheme = fv1Var.f10059a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        if (!"data".equals(scheme)) {
            fr2.m3618q(m15.m7062w("Unsupported scheme: %s", scheme));
            return 0L;
        }
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        String str = fh9.f9454a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new ty5("Unexpected URI format: " + uriNormalizeScheme, null, 0);
        }
        String str2 = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                bArrDecode = Base64.decode(str2, 0);
                this.f1718b = bArrDecode;
            } catch (IllegalArgumentException e) {
                throw new ty5(wv8.m11686e("Error while parsing Base64 encoded string: ", str2), e, 0);
            }
        } else {
            bArrDecode = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
            this.f1718b = bArrDecode;
        }
        if (0 > bArrDecode.length) {
            this.f1718b = null;
            throw new eb1();
        }
        this.f1719c = 0;
        this.f1720d = bArrDecode.length;
        m3675f(fv1Var);
        return this.f1720d;
    }

    @Override // p000.dv1
    public final void close() {
        if (this.f1718b != null) {
            this.f1718b = null;
            m3673d();
        }
    }

    @Override // p000.dv1
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f1720d;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.f1718b;
        String str = fh9.f9454a;
        System.arraycopy(bArr2, this.f1719c, bArr, i, iMin);
        this.f1719c += iMin;
        this.f1720d -= iMin;
        m3672c();
        return iMin;
    }
}
