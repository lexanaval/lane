package p000;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qz9 {

    /* JADX INFO: renamed from: a */
    public static final SecureRandom f29623a = new SecureRandom();

    /* JADX INFO: renamed from: a */
    public static String m9043a() {
        byte[] bArr = new byte[16];
        f29623a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
