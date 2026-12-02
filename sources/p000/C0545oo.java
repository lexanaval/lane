package p000;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: oo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0545oo extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public static final C0545oo f25971p = new C0545oo(1, AbstractC0657ro.class, "downloadAvatar", "downloadAvatar(Ljava/net/URL;)Landroid/graphics/Bitmap;", 1);

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws IOException {
        byte[] byteArray;
        URL url = (URL) obj;
        url.getClass();
        Set set = AbstractC0657ro.f30844a;
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        uRLConnectionOpenConnection.getClass();
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        try {
            httpsURLConnection.setInstanceFollowRedirects(false);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setConnectTimeout(800);
            httpsURLConnection.setReadTimeout(800);
            httpsURLConnection.setRequestProperty("Accept", "image/*");
            if (httpsURLConnection.getResponseCode() == 200 && httpsURLConnection.getContentLengthLong() <= 524288) {
                String contentType = httpsURLConnection.getContentType();
                if (contentType == null) {
                    contentType = "";
                }
                if (ul8.m10761Y(contentType, "image/", true)) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    try {
                        inputStream.getClass();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        while (true) {
                            if (!Thread.currentThread().isInterrupted()) {
                                int i = inputStream.read(bArr);
                                if (i == -1) {
                                    byteArray = byteArrayOutputStream.toByteArray();
                                    break;
                                }
                                if (byteArrayOutputStream.size() + i <= 524288) {
                                    byteArrayOutputStream.write(bArr, 0, i);
                                }
                            }
                            byteArray = null;
                            break;
                        }
                        inputStream.close();
                        if (byteArray != null) {
                            Bitmap bitmapM9371a = AbstractC0657ro.m9371a(byteArray);
                            httpsURLConnection.disconnect();
                            return bitmapM9371a;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            b04.m775m(inputStream, th);
                            throw th2;
                        }
                    }
                }
            }
            httpsURLConnection.disconnect();
            return null;
        } catch (Throwable th3) {
            httpsURLConnection.disconnect();
            throw th3;
        }
    }
}
