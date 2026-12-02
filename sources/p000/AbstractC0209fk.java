package p000;

import android.app.Notification;
import android.content.Context;
import android.graphics.Path;
import android.util.LongSparseArray;
import android.view.DisplayCutout;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import android.widget.EdgeEffect;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: renamed from: fk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0209fk {
    /* JADX INFO: renamed from: a */
    public static EdgeEffect m3558a(Context context) {
        try {
            return new EdgeEffect(context, null);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3559b(ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        j38 j38Var;
        h38 h38Var;
        y73 y73Var;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponseM11555m = AbstractC0837wj.m11555m(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseM11555m != null && (value = viewTranslationResponseM11555m.getValue("android:text")) != null && (text = value.getText()) != null && (j38Var = (j38) viewOnAttachStateChangeListenerC0283hk.m4581c().m7396b((int) jKeyAt)) != null && (h38Var = j38Var.f15647a) != null) {
                Object objM12116g = h38Var.f12124d.f3627i.m12116g(b38.f2026l);
                if (objM12116g == null) {
                    objM12116g = null;
                }
                C0191f2 c0191f2 = (C0191f2) objM12116g;
                if (c0191f2 != null && (y73Var = (y73) c0191f2.f8732b) != null) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static Path m3560c(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }

    /* JADX INFO: renamed from: d */
    public static float m3561d(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m3562e(ViewOnAttachStateChangeListenerC0283hk viewOnAttachStateChangeListenerC0283hk, long[] jArr, Consumer consumer) {
        h38 h38Var;
        for (long j : jArr) {
            j38 j38Var = (j38) viewOnAttachStateChangeListenerC0283hk.m4581c().m7396b((int) j);
            if (j38Var != null && (h38Var = j38Var.f15647a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(viewOnAttachStateChangeListenerC0283hk.f12925i.getAutofillId(), h38Var.f12126f);
                Object objM12116g = h38Var.f12124d.f3627i.m12116g(l38.f19054C);
                if (objM12116g == null) {
                    objM12116g = null;
                }
                List list = (List) objM12116g;
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new C0699st(rp4.m9372a(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static float m3563f(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m3564g(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    /* JADX INFO: renamed from: h */
    public static void m3565h(Notification.Builder builder, int i) {
        builder.setForegroundServiceBehavior(i);
    }
}
