package p000;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aw2 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1740i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ FirebaseMessaging f1741j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ vq8 f1742k;

    public /* synthetic */ aw2(FirebaseMessaging firebaseMessaging, vq8 vq8Var, byte b) {
        this.f1740i = b;
        this.f1741j = firebaseMessaging;
        this.f1742k = vq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1740i) {
            case 0:
                FirebaseMessaging firebaseMessaging = this.f1741j;
                vq8 vq8Var = this.f1742k;
                try {
                    vq8Var.m11094b(firebaseMessaging.m1961a());
                    return;
                } catch (Exception e) {
                    vq8Var.m11093a(e);
                    return;
                }
            default:
                FirebaseMessaging firebaseMessaging2 = this.f1741j;
                vq8 vq8Var2 = this.f1742k;
                try {
                    C0953zo c0953zo = firebaseMessaging2.f4845c;
                    c0953zo.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("delete", "1");
                    du4.m2550j(c0953zo.m13089o(fa5.m3367b((iv2) c0953zo.f43661b), bundle, false).m12876d(new ExecutorC0779uz((byte) 1), new bf2(c0953zo, (byte) 18)));
                    b0a b0aVarM1960c = FirebaseMessaging.m1960c(firebaseMessaging2.f4844b);
                    String strM1962d = firebaseMessaging2.m1962d();
                    String strM3367b = fa5.m3367b(firebaseMessaging2.f4843a);
                    synchronized (b0aVarM1960c) {
                        String strM790j = b0a.m790j(strM1962d, strM3367b);
                        SharedPreferences.Editor editorEdit = ((SharedPreferences) b0aVarM1960c.f1944i).edit();
                        editorEdit.remove(strM790j);
                        editorEdit.commit();
                    }
                    vq8Var2.m11094b(null);
                    return;
                } catch (Exception e2) {
                    vq8Var2.m11093a(e2);
                    return;
                }
        }
    }
}
