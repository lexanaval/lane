package p000;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mn2 extends sm2 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final WeakReference f22504i;

    public mn2(AbstractC0591px abstractC0591px) {
        this.f22504i = new WeakReference(abstractC0591px);
    }

    @Override // p000.sm2
    /* JADX INFO: renamed from: b */
    public final void mo1821b() {
        Handler handler;
        EditText editText = (EditText) this.f22504i.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        nn2.m7675a((EditText) this.f22504i.get(), 1);
    }
}
