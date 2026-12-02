package p000;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wp9 extends Binder {

    /* JADX INFO: renamed from: d */
    public final ct7 f39121d;

    public wp9(ct7 ct7Var) {
        this.f39121d = ct7Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m11668a(xp9 xp9Var) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        Intent intent = xp9Var.f40754a;
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.f39121d.f5083j;
        vq8 vq8Var = new vq8();
        firebaseMessagingService.f4855i.execute(new RunnableC0065bo(firebaseMessagingService, intent, vq8Var, (byte) 5));
        vq8Var.f37466a.m12873a(new ExecutorC0779uz((byte) 1), new C0161e9(xp9Var, (byte) 24));
    }
}
