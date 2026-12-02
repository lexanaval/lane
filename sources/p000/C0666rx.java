package p000;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: rx */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0666rx {

    /* JADX INFO: renamed from: b */
    public static final PorterDuff.Mode f31264b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    public static C0666rx f31265c;

    /* JADX INFO: renamed from: a */
    public qo7 f31266a;

    /* JADX INFO: renamed from: b */
    public static synchronized void m9437b() {
        if (f31265c == null) {
            C0666rx c0666rx = new C0666rx();
            f31265c = c0666rx;
            c0666rx.f31266a = qo7.m8814b();
            qo7 qo7Var = f31265c.f31266a;
            C0953zo c0953zo = new C0953zo((byte) 1);
            synchronized (qo7Var) {
                qo7Var.f29157e = c0953zo;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Drawable m9438a(Context context, int i) {
        return this.f31266a.m8818c(context, i);
    }
}
