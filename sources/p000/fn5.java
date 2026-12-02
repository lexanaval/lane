package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.skiy.lane.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fn5 {

    /* JADX INFO: renamed from: a */
    public final Context f9641a;

    /* JADX INFO: renamed from: e */
    public CharSequence f9645e;

    /* JADX INFO: renamed from: f */
    public CharSequence f9646f;

    /* JADX INFO: renamed from: g */
    public PendingIntent f9647g;

    /* JADX INFO: renamed from: h */
    public IconCompat f9648h;

    /* JADX INFO: renamed from: i */
    public int f9649i;

    /* JADX INFO: renamed from: j */
    public int f9650j;

    /* JADX INFO: renamed from: l */
    public boolean f9652l;

    /* JADX INFO: renamed from: m */
    public iv0 f9653m;

    /* JADX INFO: renamed from: n */
    public String f9654n;

    /* JADX INFO: renamed from: p */
    public String f9656p;

    /* JADX INFO: renamed from: q */
    public Bundle f9657q;

    /* JADX INFO: renamed from: t */
    public String f9660t;

    /* JADX INFO: renamed from: v */
    public final boolean f9662v;

    /* JADX INFO: renamed from: w */
    public final Notification f9663w;

    /* JADX INFO: renamed from: x */
    public final ArrayList f9664x;

    /* JADX INFO: renamed from: b */
    public final ArrayList f9642b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f9643c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f9644d = new ArrayList();

    /* JADX INFO: renamed from: k */
    public boolean f9651k = true;

    /* JADX INFO: renamed from: o */
    public boolean f9655o = false;

    /* JADX INFO: renamed from: r */
    public int f9658r = 0;

    /* JADX INFO: renamed from: s */
    public int f9659s = 0;

    /* JADX INFO: renamed from: u */
    public byte f9661u = 0;

    public fn5(Context context, String str) {
        Notification notification = new Notification();
        this.f9663w = notification;
        this.f9641a = context;
        this.f9660t = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f9650j = 0;
        this.f9664x = new ArrayList();
        this.f9662v = true;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m3587b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX INFO: renamed from: a */
    public final Notification m3588a() {
        String strMo2432g1;
        s58 s58Var = new s58(this);
        fn5 fn5Var = (fn5) s58Var.f31637l;
        iv0 iv0Var = fn5Var.f9653m;
        if (iv0Var != null) {
            iv0Var.mo2431W0(s58Var);
        }
        Notification notificationBuild = ((Notification.Builder) s58Var.f31636k).build();
        if (iv0Var != null) {
            fn5Var.f9653m.getClass();
            Bundle bundle = notificationBuild.extras;
            if (bundle != null && (strMo2432g1 = iv0Var.mo2432g1()) != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strMo2432g1);
            }
        }
        return notificationBuild;
    }

    /* JADX INFO: renamed from: c */
    public final void m3589c(int i, boolean z) {
        Notification notification = this.f9663w;
        if (z) {
            notification.flags |= i;
        } else {
            notification.flags &= ~i;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3590d(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f9641a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f1308k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f1310b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f9648h = iconCompat;
    }

    /* JADX INFO: renamed from: e */
    public final void m3591e(iv0 iv0Var) {
        if (this.f9653m != iv0Var) {
            this.f9653m = iv0Var;
            if (((fn5) iv0Var.f15247i) != this) {
                iv0Var.f15247i = this;
                m3591e(iv0Var);
            }
        }
    }
}
