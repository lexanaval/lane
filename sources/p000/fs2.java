package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fs2 extends bs2 {
    public fs2(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f3193i.mark(Integer.MAX_VALUE);
        } else {
            fr2.m3618q("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3647g(long j) throws IOException {
        int i = this.f3194j;
        if (i > j) {
            this.f3194j = 0;
            this.f3193i.reset();
        } else {
            j -= (long) i;
        }
        m1315f((int) j);
    }

    public fs2(byte[] bArr) {
        super(bArr);
        this.f3193i.mark(Integer.MAX_VALUE);
    }
}
