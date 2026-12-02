package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayDeque;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tq3 implements Closeable {

    /* JADX INFO: renamed from: i */
    public final URL f34531i;

    /* JADX INFO: renamed from: j */
    public volatile Future f34532j;

    /* JADX INFO: renamed from: k */
    public z3a f34533k;

    public tq3(URL url) {
        this.f34531i = url;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f34532j.cancel(true);
    }

    /* JADX INFO: renamed from: f */
    public final Bitmap m10359f() throws IOException {
        byte[] bArrM11860n;
        int i;
        boolean zIsLoggable = Log.isLoggable("FirebaseMessaging", 4);
        URL url = this.f34531i;
        if (zIsLoggable) {
            Log.i("FirebaseMessaging", "Starting download of: " + url);
        }
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            bf2.m1141l("Content-Length exceeds max size of 1048576");
            return null;
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            d41 d41Var = new d41(inputStream);
            ArrayDeque arrayDeque = new ArrayDeque(20);
            int i2 = 128;
            int i3 = 0;
            loop0: while (true) {
                if (i3 >= 2147483639) {
                    if (d41Var.read() != -1) {
                        throw new OutOfMemoryError("input is too large to fit in a byte array");
                    }
                    bArrM11860n = C0860x5.m11860n(arrayDeque, 2147483639);
                    break;
                }
                int iMin = Math.min(i2, 2147483639 - i3);
                byte[] bArr = new byte[iMin];
                arrayDeque.add(bArr);
                int i4 = 0;
                while (i4 < iMin) {
                    int i5 = d41Var.read(bArr, i4, iMin - i4);
                    if (i5 == -1) {
                        bArrM11860n = C0860x5.m11860n(arrayDeque, i3);
                        break loop0;
                    }
                    i4 += i5;
                    i3 += i5;
                }
                long j = ((long) i2) * ((long) (i2 < 4096 ? 4 : 2));
                if (j > 2147483647L) {
                    i = Integer.MAX_VALUE;
                } else {
                    i = j < -2147483648L ? Integer.MIN_VALUE : (int) j;
                }
                i2 = i;
            }
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrM11860n.length + " bytes from " + url);
            }
            if (bArrM11860n.length > 1048576) {
                bf2.m1141l("Image exceeds max size of 1048576");
                return null;
            }
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM11860n, 0, bArrM11860n.length);
            if (bitmapDecodeByteArray == null) {
                px7.m8570g(url, "Failed to decode image: ");
                return null;
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Successfully downloaded image: " + url);
            }
            return bitmapDecodeByteArray;
        } catch (Throwable th) {
            if (inputStream == null) {
                throw th;
            }
            try {
                inputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
