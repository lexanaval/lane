package p000;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ut2 extends eb1 {
    /* JADX INFO: renamed from: a */
    public static ut2 m10801a(IOException iOException) {
        String message = iOException.getMessage();
        return ((iOException instanceof SocketTimeoutException) || (iOException instanceof InterruptedIOException) || message == null || !dz0.m2652g0(message).matches("cleartext.*not permitted.*")) ? new ut2(iOException) : new bn3("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException);
    }
}
