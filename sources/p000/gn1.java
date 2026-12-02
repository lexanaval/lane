package p000;

import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Icon;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gn1 {
    /* JADX INFO: renamed from: a */
    public static void m4177a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    /* JADX INFO: renamed from: b */
    public static Handler m4178b(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* JADX INFO: renamed from: c */
    public static Handler m4179c(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* JADX INFO: renamed from: d */
    public static TextClassifier m4180d(Context context, k28 k28Var) {
        String str;
        TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
        int iOrdinal = k28Var.ordinal();
        if (iOrdinal == 0) {
            str = "edittext";
        } else {
            if (iOrdinal != 1) {
                fr2.m3615n();
                return null;
            }
            str = "textview";
        }
        return textClassificationManager.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str).build());
    }

    /* JADX INFO: renamed from: e */
    public static List m4181e(DisplayCutout displayCutout) {
        return displayCutout.getBoundingRects();
    }

    /* JADX INFO: renamed from: f */
    public static String[] m4182f(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* JADX INFO: renamed from: g */
    public static long m4183g(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    /* JADX INFO: renamed from: h */
    public static Executor m4184h(Context context) {
        return context.getMainExecutor();
    }

    /* JADX INFO: renamed from: i */
    public static int m4185i(Object obj) {
        return ((Icon) obj).getResId();
    }

    /* JADX INFO: renamed from: j */
    public static String m4186j(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    /* JADX INFO: renamed from: k */
    public static int m4187k(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    /* JADX INFO: renamed from: l */
    public static int m4188l(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    /* JADX INFO: renamed from: m */
    public static int m4189m(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    /* JADX INFO: renamed from: n */
    public static int m4190n(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    /* JADX INFO: renamed from: o */
    public static PrecomputedText.Params m4191o(C0297hy c0297hy) {
        return c0297hy.getTextMetricsParams();
    }

    /* JADX INFO: renamed from: p */
    public static int m4192p(Object obj) {
        return ((Icon) obj).getType();
    }

    /* JADX INFO: renamed from: q */
    public static Uri m4193q(Object obj) {
        return ((Icon) obj).getUri();
    }

    /* JADX INFO: renamed from: r */
    public static void m4194r(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }

    /* JADX INFO: renamed from: s */
    public static void m4195s(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m4196t(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    /* JADX INFO: renamed from: u */
    public static Person m4197u(c26 c26Var) {
        Person.Builder name = new Person.Builder().setName(c26Var.f3571a);
        IconCompat iconCompat = c26Var.f3572b;
        return name.setIcon(iconCompat != null ? yb4.m12568B(iconCompat, null) : null).setUri(null).setKey(c26Var.f3573c).setBot(false).setImportant(false).build();
    }
}
