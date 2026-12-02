package p000;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface tx0 {
    /* JADX INFO: renamed from: i */
    up4 mo3120i(Uri uri);

    /* JADX INFO: renamed from: l */
    default up4 mo3122l(w45 w45Var) {
        byte[] bArr = w45Var.f38173k;
        if (bArr != null) {
            return mo3125o(bArr);
        }
        Uri uri = w45Var.f38176n;
        if (uri != null) {
            return mo3120i(uri);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    up4 mo3125o(byte[] bArr);
}
