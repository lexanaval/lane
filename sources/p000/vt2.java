package p000;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vt2 extends fv0 {

    /* JADX INFO: renamed from: b */
    public RandomAccessFile f37546b;

    /* JADX INFO: renamed from: c */
    public long f37547c;

    /* JADX INFO: renamed from: d */
    public boolean f37548d;

    @Override // p000.dv1
    /* JADX INFO: renamed from: a */
    public final long mo630a(fv1 fv1Var) throws ut2 {
        Uri uri = fv1Var.f10059a;
        m3674e();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f37546b = randomAccessFile;
            try {
                randomAccessFile.seek(0L);
                long length = this.f37546b.length();
                this.f37547c = length;
                if (length < 0) {
                    throw new ut2(null, null);
                }
                this.f37548d = true;
                m3675f(fv1Var);
                return this.f37547c;
            } catch (IOException e) {
                throw new ut2(e);
            }
        } catch (FileNotFoundException e2) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                if (e2.getCause() instanceof ErrnoException) {
                    int i = ((ErrnoException) e2.getCause()).errno;
                    int i2 = OsConstants.EACCES;
                }
                throw new ut2(e2);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder sbM7228p = ml1.m7228p("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            sbM7228p.append(fragment);
            throw new ut2(sbM7228p.toString(), e2);
        } catch (SecurityException e3) {
            throw new ut2(e3);
        } catch (RuntimeException e4) {
            throw new ut2(e4);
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
            java.io.RandomAccessFile r2 = r4.f37546b     // Catch: java.io.IOException -> L15 java.lang.Throwable -> L1c
            if (r2 == 0) goto L9
            r2.close()     // Catch: java.io.IOException -> L15 java.lang.Throwable -> L1c
        L9:
            r4.f37546b = r1
            boolean r1 = r4.f37548d
            if (r1 == 0) goto L14
            r4.f37548d = r0
            r4.m3673d()
        L14:
            return
        L15:
            r2 = move-exception
            ut2 r3 = new ut2     // Catch: java.lang.Throwable -> L1c
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L1c
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r2 = move-exception
            r4.f37546b = r1
            boolean r1 = r4.f37548d
            if (r1 == 0) goto L28
            r4.f37548d = r0
            r4.m3673d()
        L28:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.vt2.close():void");
    }

    @Override // p000.dv1
    public final int read(byte[] bArr, int i, int i2) throws ut2 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f37547c;
        if (j == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f37546b;
            String str = fh9.f9454a;
            int i3 = randomAccessFile.read(bArr, i, (int) Math.min(j, i2));
            if (i3 > 0) {
                this.f37547c -= (long) i3;
                m3672c();
            }
            return i3;
        } catch (IOException e) {
            throw new ut2(e);
        }
    }
}
