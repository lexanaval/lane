package p000;

import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ho7 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public static final ho7 f13129p = new ho7(0, jo7.class, "getSystemEnvironment", "getSystemEnvironment()Lorg/jetbrains/compose/resources/ResourceEnvironment;", 1);

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        i42 i42Var;
        Locale locale = Locale.getDefault();
        Configuration configuration = Resources.getSystem().getConfiguration();
        boolean z = (configuration.uiMode & 48) == 32;
        int i = configuration.densityDpi;
        String language = locale.getLanguage();
        language.getClass();
        rd4 rd4Var = new rd4(language);
        String script = locale.getScript();
        script.getClass();
        tx7 tx7Var = new tx7(script);
        String country = locale.getCountry();
        country.getClass();
        zk7 zk7Var = new zk7(country);
        wx8.f39432i.getClass();
        wx8 wx8Var = z ? wx8.f39434k : wx8.f39433j;
        i42.f13707j.getClass();
        if (i <= 120) {
            i42Var = i42.f13708k;
        } else if (i <= 160) {
            i42Var = i42.f13709l;
        } else if (i <= 240) {
            i42Var = i42.f13710m;
        } else if (i <= 320) {
            i42Var = i42.f13711n;
        } else {
            i42Var = i <= 480 ? i42.f13712o : i42.f13713p;
        }
        return new fo7(rd4Var, tx7Var, zk7Var, wx8Var, i42Var);
    }
}
