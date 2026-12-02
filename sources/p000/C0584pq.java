package p000;

import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: renamed from: pq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0584pq extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f27665a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f27665a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    C0659rq c0659rq = new C0659rq(choreographer, a25.m56j(looperMyLooper));
                    return x11.m11770E(c0659rq, c0659rq.f30999t);
                }
                fr2.m3619r("no Looper on this thread");
                return null;
            case 1:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(wx9.f39436a);
                return simpleDateFormat;
            case 2:
                return new Random();
            case 3:
                return Boolean.FALSE;
            default:
                return 0L;
        }
    }
}
