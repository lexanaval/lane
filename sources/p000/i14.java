package p000;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i14 {

    /* JADX INFO: renamed from: a */
    public static final Charset f13605a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f13606b;

    static {
        Charset.forName("US-ASCII");
        f13605a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f13606b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new lb1(bArr, 0, 0, false).mo6697j(0);
        } catch (k24 e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4821a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        fr2.m3614m(str);
    }

    /* JADX INFO: renamed from: b */
    public static int m4822b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
