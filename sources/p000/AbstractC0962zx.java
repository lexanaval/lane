package p000;

import android.os.LocaleList;
import android.widget.TextView;

/* JADX INFO: renamed from: zx */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0962zx {
    /* JADX INFO: renamed from: a */
    public static LocaleList m13151a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m13152b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
