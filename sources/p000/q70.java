package p000;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q70 extends fv0 {

    /* JADX INFO: renamed from: b */
    public final AssetManager f28449b;

    /* JADX INFO: renamed from: c */
    public InputStream f28450c;

    /* JADX INFO: renamed from: d */
    public long f28451d;

    /* JADX INFO: renamed from: e */
    public boolean f28452e;

    public q70(Context context) {
        super(false);
        this.f28449b = context.getAssets();
    }

    @Override // p000.dv1
    /* JADX INFO: renamed from: a */
    public final long mo630a(fv1 fv1Var) throws p70 {
        try {
            String path = fv1Var.f10059a.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            m3674e();
            InputStream inputStreamOpen = this.f28449b.open(path, 1);
            this.f28450c = inputStreamOpen;
            if (inputStreamOpen.skip(0L) < 0) {
                throw new p70(null);
            }
            long jAvailable = this.f28450c.available();
            this.f28451d = jAvailable;
            if (jAvailable == 2147483647L) {
                this.f28451d = -1L;
            }
            this.f28452e = true;
            m3675f(fv1Var);
            return this.f28451d;
        } catch (p70 e) {
            throw e;
        } catch (IOException e2) {
            throw new p70(e2);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x001c */
    @Override // p000.dv1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            java.io.InputStream r2 = r4.f28450c     // Catch: java.io.IOException -> L15 java.lang.Throwable -> L1c
            if (r2 == 0) goto L9
            r2.close()     // Catch: java.io.IOException -> L15 java.lang.Throwable -> L1c
        L9:
            r4.f28450c = r1
            boolean r1 = r4.f28452e
            if (r1 == 0) goto L14
            r4.f28452e = r0
            r4.m3673d()
        L14:
            return
        L15:
            r2 = move-exception
            p70 r3 = new p70     // Catch: java.lang.Throwable -> L1c
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L1c
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r2 = move-exception
            r4.f28450c = r1
            boolean r1 = r4.f28452e
            if (r1 == 0) goto L28
            r4.f28452e = r0
            r4.m3673d()
        L28:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.q70.close():void");
    }

    @Override // p000.dv1
    public final int read(byte[] bArr, int i, int i2) throws p70 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f28451d;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new p70(e);
                }
            }
            InputStream inputStream = this.f28450c;
            String str = fh9.f9454a;
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 != -1) {
                long j2 = this.f28451d;
                if (j2 != -1) {
                    this.f28451d = j2 - ((long) i3);
                }
                m3672c();
                return i3;
            }
        }
        return -1;
    }
}
