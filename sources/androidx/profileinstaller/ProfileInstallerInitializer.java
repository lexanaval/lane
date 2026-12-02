package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import p000.C0431ll;
import p000.my3;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements my3 {
    @Override // p000.my3
    /* JADX INFO: renamed from: a */
    public final List mo499a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p000.my3
    /* JADX INFO: renamed from: b */
    public final Object mo500b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this) { // from class: m87
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new n87(applicationContext, (byte) 0), new Random().nextInt(1000) + 5000);
            }
        });
        return new C0431ll((byte) 29);
    }
}
